import jdk.internal.org.objectweb.asm.ClassReader;
import jdk.internal.org.objectweb.asm.Opcodes;
import jdk.internal.org.objectweb.asm.tree.*;

import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/**
 * Resolves RusherHack's ZKM string/int decryptor sites by running the class's own helper.
 *
 * Every method that decrypts starts with
 *
 *     getstatic <seed>:J
 *     ldc2_w    C
 *     lxor
 *     lstore    <slot>          // l = seed ^ C
 *
 * and every site is
 *
 *     sipush n
 *     ldc2_w K
 *     lload  <slot>
 *     lxor
 *     invokedynamic (IJ)I | (IJ)Ljava/lang/String;
 *
 * so the effective dynamic arguments are (n, K ^ (seed ^ C)). With the seed read from the
 * live class, both are constants and the class's own "(IJ)…" helper returns the plaintext.
 *
 * Output TSV:  binaryClassName \t methodName \t methodDesc \t ordinal \t n \t K \t kind \t value
 */
public final class ZkmResolve {

    private static final class Site {
        String method, desc;
        int ordinal, n;
        long k;
        int slot;
        Long c;              // per-method constant XORed into the seed, null when unknown
        String seedOwner;    // internal name of the class that owns the seed field
        String seedName;     // field name, exactly as the method's prologue reads it
        String kind;         // "S" string, "I" int
        String value;
    }

    private static long intPush(AbstractInsnNode n) {
        if (n instanceof InsnNode) {
            int op = n.getOpcode();
            if (op >= Opcodes.ICONST_M1 && op <= Opcodes.ICONST_5) return op - Opcodes.ICONST_0;
        }
        if (n instanceof IntInsnNode iin && iin.getOpcode() != Opcodes.NEWARRAY) return iin.operand;
        if (n instanceof LdcInsnNode ldc && ldc.cst instanceof Integer i) return i;
        return Long.MIN_VALUE;
    }

    /**
     * Some module initialisers read the client singleton and its path. Install a benign proxy so
     * their static initialisers can finish and their decryptor helpers become callable.
     */
    private static String prepare(URLClassLoader loader) {
        StringBuilder log = new StringBuilder();
        Class<?> api;
        try {
            api = Class.forName("org.rusherhack.client.api.RusherHackAPI", true, loader);
        } catch (Throwable t) {
            return "api-init-failed:" + t;
        }
        int set = 0;
        for (Field f : api.getDeclaredFields()) {
            if (!Modifier.isStatic(f.getModifiers())) continue;
            String type = f.getType().getName();
            if (!type.contains("RusherHack") || !f.getType().isInterface()) continue;
            try {
                f.setAccessible(true);
                if (f.get(null) != null) continue;
                Object proxy = Proxy.newProxyInstance(loader, new Class<?>[]{f.getType()}, (p, m, a) -> {
                    Class<?> r = m.getReturnType();
                    if (r == boolean.class) return false;
                    if (r == int.class || r == long.class || r == short.class || r == byte.class) return 0;
                    if (r == double.class || r == float.class) return 0.0;
                    if (r == char.class) return ' ';
                    if (r == String.class) return m.getName().toLowerCase().contains("path") ? "." : "";
                    if (r == java.nio.file.Path.class) return java.nio.file.Paths.get(".");
                    if (r == java.util.List.class) return new ArrayList<>();
                    if (r == java.util.Set.class) return new LinkedHashSet<>();
                    if (r == java.util.Map.class) return new HashMap<>();
                    if (r.isInterface()) {
                        try {
                            return Proxy.newProxyInstance(loader, new Class<?>[]{r}, (p2, m2, a2) -> defaultFor(m2.getReturnType()));
                        } catch (Throwable ignored) {
                        }
                    }
                    return defaultFor(r);
                });
                f.set(null, proxy);
                set++;
            } catch (Throwable ignored) {
            }
        }
        return "api=ok proxies=" + set;
    }

    private static Object defaultFor(Class<?> r) {
        if (r == boolean.class) return false;
        if (r == int.class || r == long.class || r == short.class || r == byte.class) return 0;
        if (r == double.class || r == float.class) return 0.0;
        if (r == char.class) return ' ';
        return null;
    }

    /** Seeds are read once per (owner, field); a null entry means the field is unreachable. */
    private static final Map<String, Long> SEEDS = new HashMap<>();
    private static final Set<String> SEED_MISS = new HashSet<>();
    private static ClassLoader LOADER;
    private static ZipFile ZIP;

    /**
     * The seed of a site is the exact static field its own prologue reads. Falls back to the
     * constant written by the owner's {@code <clinit>} when that class cannot initialise, which is
     * what happens to most of the obfuscated module classes offline.
     */
    private static Long seedFor(String ownerInternal, String name) {
        if (ownerInternal == null || name == null) return null;
        String key = ownerInternal + "." + name;
        if (SEEDS.containsKey(key)) return SEEDS.get(key);
        if (SEED_MISS.contains(key)) return null;
        Long v = null;
        try {
            Class<?> c = Class.forName(ownerInternal.replace('/', '.'), true, LOADER);
            Field f = c.getDeclaredField(name);
            f.setAccessible(true);
            if (f.getType() == long.class) v = f.getLong(null);
        } catch (Throwable ignored) {
        }
        if (v == null) v = constantSeed(ownerInternal, name);
        if (v == null) SEED_MISS.add(key);
        else SEEDS.put(key, v);
        return v;
    }

    private static Long constantSeed(String ownerInternal, String name) {
        try {
            ZipEntry e = ZIP.getEntry(ownerInternal + ".class");
            if (e == null) return null;
            byte[] b;
            try (var in = ZIP.getInputStream(e)) {
                b = in.readAllBytes();
            }
            ClassNode cn = new ClassNode();
            new ClassReader(b).accept(cn, 0);
            for (MethodNode mn : cn.methods) {
                if (!mn.name.equals("<clinit>")) continue;
                AbstractInsnNode[] ins = mn.instructions.toArray();
                for (int i = 1; i < ins.length; i++) {
                    if (!(ins[i] instanceof FieldInsnNode f) || f.getOpcode() != Opcodes.PUTSTATIC) continue;
                    if (!f.name.equals(name) || !f.desc.equals("J")) continue;
                    if (ins[i - 1] instanceof LdcInsnNode ld && ld.cst instanceof Long l) return l;
                }
            }
        } catch (Throwable ignored) {
        }
        return null;
    }

    /**
     * The decryptor caches plaintext per table index in a static String[] that still has empty
     * slots after initialisation. Two sites whose keys collide on an index would otherwise see each
     * other's plaintext, so the cache is emptied before every call.
     */
    private static List<Field> cacheFields(Class<?> clazz) {
        List<Field> out = new ArrayList<>();
        for (Field f : clazz.getDeclaredFields()) {
            if (f.getType() != String[].class || !Modifier.isStatic(f.getModifiers())) continue;
            try {
                f.setAccessible(true);
                String[] arr = (String[]) f.get(null);
                if (arr == null) continue;
                for (String s : arr) {
                    if (s == null) {
                        out.add(f);
                        break;
                    }
                }
            } catch (Throwable ignored) {
            }
        }
        return out;
    }

    private static void clearCaches(List<Field> fields) {
        for (Field f : fields) {
            try {
                String[] arr = (String[]) f.get(null);
                if (arr != null) Arrays.fill(arr, null);
            } catch (Throwable ignored) {
            }
        }
    }

    public static void main(String[] args) throws Exception {
        Path jar = Paths.get(args[0]);
        Path out = Paths.get(args[1]);
        List<URL> urls = new ArrayList<>();
        urls.add(jar.toUri().toURL());
        for (String lib : args[2].split(File.pathSeparator)) {
            if (!lib.isBlank()) urls.add(Paths.get(lib).toUri().toURL());
        }
        URLClassLoader loader = new URLClassLoader(urls.toArray(new URL[0]), ClassLoader.getPlatformClassLoader());
        LOADER = loader;

        String prepared = prepare(loader);
        System.out.println("prepare: " + prepared);

        List<String> rows = new ArrayList<>();
        List<String> diag = new ArrayList<>();
        diag.add("class\tsites\twithC\tinitOk\tseed\thelperS\thelperI\tresolved\terror");
        int classes = 0, initOk = 0, sites = 0, resolved = 0;

        try (ZipFile zip = new ZipFile(jar.toFile())) {
            ZIP = zip;
            Enumeration<? extends ZipEntry> en = zip.entries();
            List<String> names = new ArrayList<>();
            while (en.hasMoreElements()) {
                String n = en.nextElement().getName();
                if (n.endsWith(".class")) names.add(n);
            }
            Collections.sort(names);

            for (String entry : names) {
                byte[] bytes;
                try (var in = zip.getInputStream(zip.getEntry(entry))) {
                    bytes = in.readAllBytes();
                }
                ClassNode cn = new ClassNode();
                try {
                    new ClassReader(bytes).accept(cn, 0);
                } catch (Throwable t) {
                    continue;
                }
                if ((cn.access & Opcodes.ACC_MODULE) != 0) continue;
                classes++;

                Map<String, Integer> seedUse = new HashMap<>();
                List<Site> sitesOfClass = new ArrayList<>();
                for (MethodNode mn : cn.methods) {
                    Map<Integer, Long> slotC = new HashMap<>();
                    Map<Integer, String[]> slotSeed = new HashMap<>();
                    int ordinal = 0;
                    AbstractInsnNode[] ins = mn.instructions.toArray();
                    for (int i = 0; i < ins.length; i++) {
                        AbstractInsnNode cur = ins[i];
                        // l = seed ^ C
                        if (cur instanceof FieldInsnNode f && f.getOpcode() == Opcodes.GETSTATIC
                                && f.desc.equals("J")
                                && i + 3 < ins.length
                                && ins[i + 1] instanceof LdcInsnNode ldc && ldc.cst instanceof Long
                                && ins[i + 2].getOpcode() == Opcodes.LXOR
                                && ins[i + 3] instanceof VarInsnNode st && st.getOpcode() == Opcodes.LSTORE) {
                            slotC.put(st.var, (Long) ldc.cst);
                            slotSeed.put(st.var, new String[]{f.owner, f.name});
                            seedUse.merge(f.owner + "." + f.name, 1, Integer::sum);
                        }
                        if (!(cur instanceof InvokeDynamicInsnNode indy)) continue;
                        ordinal++;
                        String kind;
                        if (indy.desc.equals("(IJ)Ljava/lang/String;")) kind = "S";
                        else if (indy.desc.equals("(IJ)I")) kind = "I";
                        else continue;

                        AbstractInsnNode p1 = cur.getPrevious();
                        AbstractInsnNode p2 = p1 == null ? null : p1.getPrevious();
                        AbstractInsnNode p3 = p2 == null ? null : p2.getPrevious();
                        AbstractInsnNode p4 = p3 == null ? null : p3.getPrevious();
                        if (p1 == null || p2 == null || p3 == null || p4 == null) continue;
                        if (p1.getOpcode() != Opcodes.LXOR) continue;
                        if (!(p2 instanceof VarInsnNode ld) || ld.getOpcode() != Opcodes.LLOAD) continue;
                        if (!(p3 instanceof LdcInsnNode kl) || !(kl.cst instanceof Long)) continue;
                        long n = intPush(p4);
                        if (n == Long.MIN_VALUE) continue;
                        Site s = new Site();
                        s.method = mn.name;
                        s.desc = mn.desc;
                        s.ordinal = ordinal;
                        s.n = (int) n;
                        s.k = (Long) kl.cst;
                        s.slot = ld.var;
                        s.c = slotC.get(ld.var);
                        String[] seedRef = slotSeed.get(ld.var);
                        if (seedRef != null) {
                            s.seedOwner = seedRef[0];
                            s.seedName = seedRef[1];
                        }
                        s.kind = kind;
                        sitesOfClass.add(s);
                        sites++;
                    }
                }
                if (sitesOfClass.isEmpty()) continue;

                String seedKey = seedUse.entrySet().stream().max(Map.Entry.comparingByValue()).map(Map.Entry::getKey).orElse(null);
                String binary = cn.name.replace('/', '.');
                int withC = 0;
                for (Site s : sitesOfClass) if (s.c != null) withC++;
                String err = "";
                Class<?> clazz;
                try {
                    clazz = Class.forName(binary, true, loader);
                    initOk++;
                } catch (Throwable t) {
                    Throwable c = t;
                    while (c.getCause() != null && c.getCause() != c) c = c.getCause();
                    err = c.getClass().getSimpleName() + ":" + String.valueOf(c.getMessage()).replace('\t', ' ').replace('\n', ' ');
                    if (err.length() > 120) err = err.substring(0, 120);
                    diag.add(binary + "\t" + sitesOfClass.size() + "\t" + withC + "\t0\t0\t0\t0\t0\t" + err);
                    continue;
                }

                Long seed = null;
                if (seedKey != null) {
                    String fieldName = seedKey.substring(seedKey.indexOf('.') + 1);
                    try {
                        var f = clazz.getDeclaredField(fieldName);
                        f.setAccessible(true);
                        seed = f.getLong(null);
                    } catch (Throwable ignored) {
                    }
                }
                if (seed == null) {
                    boolean anySeed = false;
                    for (Site s : sitesOfClass) if (s.c != null && seedFor(s.seedOwner, s.seedName) != null) anySeed = true;
                    if (!anySeed) {
                        diag.add(binary + "\t" + sitesOfClass.size() + "\t" + withC + "\t1\t0\t0\t0\t0\tno-seed-field:" + seedKey);
                        continue;
                    }
                }

                Method str = null, num = null;
                for (Method m : clazz.getDeclaredMethods()) {
                    if (!java.lang.reflect.Modifier.isStatic(m.getModifiers())) continue;
                    Class<?>[] p = m.getParameterTypes();
                    if (p.length != 2 || p[0] != int.class || p[1] != long.class) continue;
                    if (m.getReturnType() == String.class && str == null) str = m;
                    if (m.getReturnType() == int.class && num == null) num = m;
                }
                if (str != null) str.setAccessible(true);
                if (num != null) num.setAccessible(true);

                List<Field> caches = cacheFields(clazz);
                for (Site s : sitesOfClass) {
                    if (s.c == null) continue;
                    Long own = seedFor(s.seedOwner, s.seedName);
                    Long base = own != null ? own : seed;
                    if (base == null) continue;
                    clearCaches(caches);
                    long l = base ^ s.c;
                    long arg = s.k ^ l;
                    try {
                        if (s.kind.equals("S")) {
                            if (str == null) continue;
                            Object v = str.invoke(null, s.n, arg);
                            if (v != null) {
                                s.value = (String) v;
                                resolved++;
                            }
                        } else {
                            if (num == null) continue;
                            Object v = num.invoke(null, s.n, arg);
                            s.value = String.valueOf(((Number) v).intValue());
                            resolved++;
                        }
                    } catch (Throwable ignored) {
                    }
                }
                int classResolved = 0;
                for (Site s : sitesOfClass) {
                    if (s.value == null) continue;
                    classResolved++;
                    rows.add(binary + "\t" + s.method + "\t" + s.desc + "\t" + s.ordinal + "\t"
                            + s.n + "\t" + s.k + "\t" + s.kind + "\t" + s.value.replace("\t", "\\t").replace("\n", "\\n").replace("\r", "\\r"));
                }
                diag.add(binary + "\t" + sitesOfClass.size() + "\t" + withC + "\t1\t1\t"
                        + (str != null ? 1 : 0) + "\t" + (num != null ? 1 : 0) + "\t" + classResolved + "\t");
            }
        }

        loader.close();
        Files.write(out, rows, StandardCharsets.UTF_8);
        Files.write(out.resolveSibling("zkm-diag.tsv"), diag, StandardCharsets.UTF_8);
        System.out.println("classes=" + classes + " initOk=" + initOk + " sites=" + sites
                + " resolved=" + resolved + " rows=" + rows.size());
    }
}
