import jdk.internal.org.objectweb.asm.ClassReader;
import jdk.internal.org.objectweb.asm.ClassWriter;
import jdk.internal.org.objectweb.asm.Opcodes;
import jdk.internal.org.objectweb.asm.tree.*;

import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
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
 * Second-generation member resolver.
 *
 * The first pass gave up on a class in two cases: it carried no `(long,long) -> Field/Method`
 * helper of its own (1,039 classes), or it refused to initialise (29 more). Sites in those classes
 * still name a member, the lookup just happens somewhere else, so this pass runs twice:
 *
 *   phase A -- exactly what the first pass did, one class at a time in the same order, so the
 *              resolver state that made it work is reproduced bit for bit;
 *   phase B -- only the classes that produced nothing in phase A, resolved through the donor
 *              helpers collected during phase A.
 *
 * Keeping the phases apart matters: the resolver keeps per-class state, and probing a class through
 * a foreign helper perturbs the lookups that follow it. That alone cost ~950 sites when both paths
 * ran in one loop.
 *
 * Output columns match the first pass:
 *   class \t method \t desc \t ordinal \t indyName \t indyDesc \t kind \t owner \t name \t type \t static \t k \t c
 *
 * Args: jar  out.tsv
 */
public final class MemberResolve2 {

    private static ClassLoader LOADER;
    private static ZipFile ZIP;

    private static final List<Method> DONOR_F = new ArrayList<>();
    private static final List<Method> DONOR_M = new ArrayList<>();
    private static final Map<String, Long> SEED_CONST = new HashMap<>();
    private static int COLLISION = 0;
    private static final List<String> COLLISION_DBG = new ArrayList<>();

    private static final Map<String, Method> PREFERRED_F = new HashMap<>();
    private static final Map<String, Method> PREFERRED_M = new HashMap<>();

    private static final int[] WHY_A = new int[7];
    private static final int[] WHY_B = new int[7];
    private static final int[] SIG = new int[4];
    private static final int[] WHY_D = new int[7];
    private static final List<String> MISMATCH = new ArrayList<>();
    /** invokedynamic sites that are lambdas, string concat or the string decryptor -- not members. */
    private static int NON_MEMBER = 0;

    /** Does the call site carry the two trailing key longs that make it a member site? */
    private static boolean hasKeys(String desc) {
        if (desc == null || !desc.startsWith("(")) return false;
        int close = desc.indexOf(')');
        if (close < 0) return false;
        List<String> toks = new ArrayList<>();
        String params = desc.substring(1, close);
        for (int i = 0; i < params.length(); ) {
            char c = params.charAt(i);
            if (c == '[') {
                i++;
                continue;
            }
            if (c == 'L') {
                int semi = params.indexOf(';', i);
                if (semi < 0) return false;
                toks.add(params.substring(i, semi + 1));
                i = semi + 1;
            } else {
                toks.add(String.valueOf(c));
                i++;
            }
        }
        int n = toks.size();
        return n >= 2 && toks.get(n - 1).equals("J") && toks.get(n - 2).equals("J");
    }

    /** `lload` has four short encodings that the first pass never accepted. */
    private static boolean isLLoad(int op) {
        return op == Opcodes.LLOAD || (op >= 30 && op <= 33);   // lload_0 .. lload_3
    }

    /**
     * Does the call site's descriptor agree with the member the table answered with?
     *
     * `stripKeys` turns the helper's own descriptor into the signature the original call had:
     * receiver (for instance members) plus the declared parameters, and the member's type as the
     * result.  Arity alone is not enough to decide it -- an instance field read and a no-argument
     * instance method have the same argument count -- so the result type has to be compared too.
     * That is what rejects the field table answering a method key with whichever field the number
     * happens to land on.
     */
    private static final Map<Character, String> BOXED = Map.of(
            'Z', "java/lang/Boolean", 'B', "java/lang/Byte", 'C', "java/lang/Character",
            'S', "java/lang/Short", 'I', "java/lang/Integer", 'J', "java/lang/Long",
            'F', "java/lang/Float", 'D', "java/lang/Double");

    /**
     * Can the value the call site pushes be the parameter the member declares?
     *
     * Reference arguments are always acceptable -- the helper casts them.  A primitive is the
     * useful case: it reaches the member either as the same primitive or boxed into its wrapper
     * (or a supertype of that wrapper), and never as something like `Predicate` or `Setting[]`.
     */
    private static boolean paramOk(String siteParam, String memberParam) {
        if (siteParam.length() != 1) return true;
        if (siteParam.equals(memberParam)) return true;
        if (!memberParam.startsWith("L") || !memberParam.endsWith(";")) return false;
        String boxed = BOXED.get(siteParam.charAt(0));
        if (boxed == null) return false;
        String target = memberParam.substring(1, memberParam.length() - 1);
        if (target.equals(boxed)) return true;
        if (boxed.equals("java/lang/Character")) return false;   // not a Number
        return target.equals("java/lang/Object") || target.equals("java/lang/Number")
                || target.equals("java/lang/Comparable") || target.equals("java/io/Serializable")
                || target.equals("java/lang/constant/Constable");
    }

    /** Parameter descriptors of a method descriptor, in declaration order. */
    private static List<String> descParams(String desc) {
        List<String> out = new ArrayList<>();
        if (desc == null || !desc.startsWith("(")) return out;
        for (int i = 1; i < desc.length(); i++) {
            char c = desc.charAt(i);
            if (c == ')') break;
            if (c == '[') {
                int j = i;
                while (desc.charAt(j) == '[') j++;
                if (desc.charAt(j) == 'L') {
                    int semi = desc.indexOf(';', j);
                    out.add(desc.substring(i, semi + 1));
                    i = semi;
                } else {
                    out.add(desc.substring(i, j + 1));
                    i = j;
                }
            } else if (c == 'L') {
                int semi = desc.indexOf(';', i);
                out.add(desc.substring(i, semi + 1));
                i = semi;
            } else {
                out.add(String.valueOf(c));
            }
        }
        return out;
    }

    private static boolean fits(String indyDesc, String[] hit) {
        String derived = stripKeys(indyDesc);
        if (derived == null) return false;
        int close = derived.indexOf(')');
        if (close < 0) return false;
        String siteRet = derived.substring(close + 1);
        int arity = argCount(derived);
        if (arity < 0) return false;
        boolean isField = hit[0].equals("F");
        boolean isStatic = hit[4].equals("1");
        if (isField) return arity == (isStatic ? 0 : 1) && siteRet.equals(hit[5]);
        int closeMember = hit[5].indexOf(')');
        if (closeMember < 0) return false;
        List<String> memberParams = descParams(hit[5]);
        List<String> siteParams = descParams(derived);
        int offset = isStatic ? 0 : 1;      // the receiver is the first real argument
        if (arity != memberParams.size() + offset) return false;
        if (!siteRet.equals(hit[5].substring(closeMember + 1))) return false;
        for (int i = 0; i < memberParams.size(); i++)
            if (!paramOk(siteParams.get(i + offset), memberParams.get(i))) return false;
        return true;
    }

    /** `(Ljava/lang/Object;JJ)Lfoo;` -> `(Ljava/lang/Object;)Lfoo;`, or null when not a member site. */
    private static String stripKeys(String desc) {
        int close = desc.indexOf(')');
        if (close < 0) return null;
        List<String> toks = new ArrayList<>();
        String params = desc.substring(1, close);
        for (int i = 0; i < params.length(); ) {
            char c = params.charAt(i);
            if (c == '[') {
                i++;
                continue;
            }
            if (c == 'L') {
                int semi = params.indexOf(';', i);
                if (semi < 0) return null;
                toks.add(params.substring(i, semi + 1));
                i = semi + 1;
            } else {
                toks.add(String.valueOf(c));
                i++;
            }
        }
        int n = toks.size();
        if (n < 2 || !toks.get(n - 1).equals("J") || !toks.get(n - 2).equals("J")) return null;
        StringBuilder sb = new StringBuilder("(");
        for (int i = 0; i < n - 2; i++) sb.append(toks.get(i));
        return sb.append(desc, close, desc.length()).toString();
    }

    private static int argCount(String desc) {
        if (desc == null || !desc.startsWith("(")) return -1;
        int depth = 0, args = 0;
        for (int i = 1; i < desc.length(); i++) {
            char c = desc.charAt(i);
            if (c == ')') break;
            if (c == '[') continue;
            if (c == 'L') {
                int semi = desc.indexOf(';', i);
                if (semi < 0) return -1;
                i = semi;
                args++;
                continue;
            }
            args++;
        }
        return args;
    }

    /** Parameter count of a `ret(a,b,c)` signature, or -1 when it is not one. */
    private static int paramCount(String sig) {
        if (sig == null) return -1;
        int open = sig.indexOf('(');
        int close = sig.lastIndexOf(')');
        if (open < 0 || close < open) return -1;
        String inner = sig.substring(open + 1, close).trim();
        if (inner.isEmpty()) return 0;
        int depth = 0, count = 1;
        for (char c : inner.toCharArray()) {
            if (c == '<' || c == '[' || c == '(') depth++;
            else if (c == '>' || c == ']' || c == ')') depth--;
            else if (c == ',' && depth == 0) count++;
        }
        return count;
    }
    private static final Set<String> PHANTOM_KEYS = new HashSet<>();
    private static List<String> ROWS = new ArrayList<>();
    private static List<String> DIAG = new ArrayList<>();

    public static void main(String[] args) throws Exception {
        Path jar = Paths.get(args[0]);
        Path out = Paths.get(args[1]);

        List<URL> urls = new ArrayList<>();
        urls.add(jar.toUri().toURL());
        for (String lib : System.getProperty("libs", "").split(File.pathSeparator)) {
            if (!lib.isBlank()) urls.add(Paths.get(lib).toUri().toURL());
        }
        URLS = urls.toArray(new URL[0]);
        LOADER = new URLClassLoader(URLS, ClassLoader.getPlatformClassLoader());

        List<String> entries = new ArrayList<>();
        try (ZipFile zip = new ZipFile(jar.toFile())) {
            ZIP = zip;
            Enumeration<? extends ZipEntry> en = zip.entries();
            while (en.hasMoreElements()) {
                ZipEntry e = en.nextElement();
                if (!e.getName().endsWith(".class")) continue;
                entries.add(e.getName().substring(0, e.getName().length() - 6).replace('/', '.'));
            }
            Collections.sort(entries);

            DIAG.add("class\tsites\tresolved\terror");
            List<String> pending = new ArrayList<>();
            Map<String, String> pendingWhy = new HashMap<>();
            List<String[]> deferred = new ArrayList<>();
            int classes = 0, sites = 0, resolved = 0, initFail = 0;

            // ---- phase A: own helper first, same order and same loading as the first pass ----
            for (String name : entries) {
                ClassNode cn = read(name);
                if (cn == null) continue;
                classes++;
                List<Method> ownF = new ArrayList<>();
                List<Method> ownM = new ArrayList<>();
                String initError = "";
                boolean patched = false;
                try {
                    Class<?> c = Class.forName(name, true, LOADER);
                    collect(c, ownF, ownM);
                } catch (Throwable t) {
                    initError = "init:" + root(t).getClass().getSimpleName();
                    initFail++;
                }
                if (ownF.isEmpty() && ownM.isEmpty()) {
                    // the class has helpers but its initialiser died before filling their tables
                    Class<?> p = patchedLoad(name, cn);
                    if (p != null) {
                        collect(p, ownF, ownM);
                        patched = !ownF.isEmpty() || !ownM.isEmpty();
                        if (patched) PATCHED_CLASSES++;
                        else PATCH_DBG.add(name + "\tloaded-no-helper\t" + p.getDeclaredMethods().length + " methods");
                    }
                }
                DONOR_F.addAll(ownF);
                DONOR_M.addAll(ownM);
                if (ownF.isEmpty() && ownM.isEmpty()) {
                    pending.add(name);
                    pendingWhy.put(name, initError.isEmpty() ? "no-helper" : initError);
                    continue;
                }
                int[] counts = resolveClass(cn, name, ownF, ownM, deferred, WHY_A, false);
                sites += counts[0];
                resolved += counts[1];
                if (counts[0] > 0)
                    DIAG.add(name + "\t" + counts[0] + "\t" + counts[1] + "\t"
                            + (counts[0] == counts[1] ? "" : initError));
            }
            System.out.println("phase A: donor helpers=" + DONOR_F.size() + "/" + DONOR_M.size()
                    + " pending classes=" + pending.size());
            Files.write(out.resolveSibling("phaseb-classes.txt"), pending, StandardCharsets.UTF_8);

            // ---- phase B: classes that carry no helper of their own ----
            int bSites = 0, bResolved = 0;
            for (String name : pending) {
                ClassNode cn = read(name);
                if (cn == null) continue;
                int[] counts = resolveClass(cn, name, List.of(), List.of(), null, WHY_B, true);
                if (counts[0] == 0) continue;
                bSites += counts[0];
                bResolved += counts[1];
                DIAG.add(name + "\t" + counts[0] + "\t" + counts[1] + "\t"
                        + pendingWhy.getOrDefault(name, ""));
            }
            System.out.println("phase B: sites=" + bSites + " resolved=" + bResolved);

            // ---- phase D: classes that cannot load at all because an optional dependency is
            //      absent (Baritone) -- stub the missing supertypes and load them anyway ----
            int dSites = 0, dResolved = 0, dClasses = 0;
            for (String name : pending) {
                ClassNode cn = read(name);
                if (cn == null) continue;
                Class<?> c = stubbedLoad(name, cn, true);
                if (c == null) c = stubbedLoad(name, cn, false);
                if (c == null) {
                    PATCH_DBG.add(name + "\tphaseD-null-load\t");
                    continue;
                }
                List<Method> f = new ArrayList<>(), m = new ArrayList<>();
                collect(c, f, m);
                if (f.isEmpty() && m.isEmpty()) {
                    PATCH_DBG.add(name + "\tphaseD-no-helper\t");
                    continue;
                }
                int[] counts = resolveClass(cn, name, f, m, null, WHY_D, false);
                if (counts[0] == 0) continue;
                dClasses++;
                dSites += counts[0];
                dResolved += counts[1];
                DIAG.add(name + "\t" + counts[0] + "\t" + counts[1] + "\tstubbed");
            }
            System.out.println("phase D: classes=" + dClasses + " sites=" + dSites + " resolved=" + dResolved
                    + " why: no-prologue-slot=" + WHY_D[2] + " no-seed=" + WHY_D[3]
                    + " resolver-null=" + WHY_D[4] + " arity-rejected=" + WHY_D[6]);

            // ---- phase C: retry the phase-A misses through the donor pool ----
            int cResolved = 0;
            for (String[] d : deferred) {
                long k = Long.parseLong(d[6]);
                long l = Long.parseLong(d[7]);
                String[] hit = donorLookup(d[0], k, l, d[5]);
                if (hit == null || !fits(d[5], hit)) continue;
                cResolved++;
                ROWS.add(d[0] + "\t" + d[1] + "\t" + d[2] + "\t" + d[3] + "\t" + d[4]
                        + "\t" + d[5] + "\t" + hit[0] + "\t" + hit[1] + "\t" + hit[2]
                        + "\t" + hit[3] + "\t" + hit[4] + "\t" + k + "\t" + d[8]);
            }
            System.out.println("phase C: deferred=" + deferred.size() + " resolved=" + cResolved);
            System.out.println("classes=" + classes + " memberSites=" + (sites + bSites + dSites)
                    + " resolved=" + (resolved + bResolved + cResolved + dResolved) + " initFail=" + initFail);
            System.out.println("patched classes loaded: " + PATCHED_CLASSES);
            Files.write(out.resolveSibling("patch-diag.tsv"), PATCH_DBG, StandardCharsets.UTF_8);
            if (System.getProperty("dbg.patch") != null)
                for (String d : PATCH_DBG) System.out.println("PATCH " + d);
            System.out.println("replay stages: " + java.util.Arrays.toString(RS));
            System.out.println("prologue: calls=" + PST[0] + " no-clinit=" + PST[1]
                    + " shape-null=" + PST[2] + " threw=" + PST[3] + " folded=" + PST[4]
                    + " cache-hit=" + PST[5]);
            NO_SEED.entrySet().stream().sorted((a, b) -> b.getValue() - a.getValue()).limit(4)
                    .forEach(x -> System.out.println("no-seed " + x.getValue() + "\t" + x.getKey()));
            System.out.println("non-member indy sites skipped: " + NON_MEMBER);
            System.out.println("key answered by both tables: " + COLLISION);
            System.out.println("borrowed keys: signature-agrees=" + SIG[0] + " signature-disagrees="
                    + SIG[1] + " not-comparable=" + SIG[2] + " no-table-entry=" + SIG[3]);
            for (String m : MISMATCH) System.out.println("MISMATCH " + m);
            for (int p = 0; p < 2; p++) {
                int[] w = p == 0 ? WHY_A : WHY_B;
                System.out.println((p == 0 ? "phase A" : "phase B") + " why: no-lload=" + w[0]
                        + " no-ldc=" + w[1] + " no-prologue-slot=" + w[2] + " no-seed=" + w[3]
                        + " resolver-null=" + w[4] + " arity-rejected=" + w[6]);
            }
        }

        Files.write(out, ROWS, StandardCharsets.UTF_8);
        Files.write(out.resolveSibling("members2-diag.tsv"), DIAG, StandardCharsets.UTF_8);
    }

    private static ClassNode read(String name) {
        ZipEntry entry = ZIP.getEntry(name.replace('.', '/') + ".class");
        if (entry == null) return null;
        try (var in = ZIP.getInputStream(entry)) {
            ClassNode cn = new ClassNode();
            new ClassReader(in.readAllBytes()).accept(cn, 0);
            return cn;
        } catch (Throwable t) {
            return null;
        }
    }

    private static void collect(Class<?> c, List<Method> fields, List<Method> methods) {
        try {
            for (Method m : c.getDeclaredMethods()) {
                if (!Modifier.isStatic(m.getModifiers())) continue;
                Class<?>[] p = m.getParameterTypes();
                if (p.length != 2 || p[0] != long.class || p[1] != long.class) continue;
                m.setAccessible(true);
                if (m.getReturnType() == Field.class) fields.add(m);
                if (m.getReturnType() == Method.class) methods.add(m);
            }
        } catch (Throwable ignored) {
        }
    }

    /** Returns {sites, resolved}; appends rows for every site it can name. */
    private static int[] resolveClass(ClassNode cn, String name, List<Method> ownF, List<Method> ownM,
                                      List<String[]> deferred, int[] why, boolean donor) {
        int sites = 0, resolved = 0;
        for (MethodNode mn : cn.methods) {
            Map<Integer, Long> slotC = new HashMap<>();
            Map<Integer, String[]> slotSeed = new HashMap<>();
            int ordinal = 0;
            for (AbstractInsnNode cur : mn.instructions.toArray()) {
                if (cur instanceof FieldInsnNode f && f.getOpcode() == Opcodes.GETSTATIC
                        && f.desc.equals("J")) {
                    AbstractInsnNode a1 = cur.getNext();
                    if (a1 instanceof LdcInsnNode ld && ld.cst instanceof Long
                            && a1.getNext() != null && a1.getNext().getOpcode() == Opcodes.LXOR
                            && a1.getNext().getNext() instanceof VarInsnNode st
                            && st.getOpcode() == Opcodes.LSTORE) {
                        slotC.put(st.var, (Long) ld.cst);
                        slotSeed.put(st.var, new String[]{f.owner, f.name});
                    }
                }
                if (!(cur instanceof InvokeDynamicInsnNode indy)) continue;
                ordinal++;
                if (indy.desc.startsWith("(IJ)")) continue;
                if (!hasKeys(indy.desc)) {
                    // a lambda, a string concat or a fluent filter: nothing to resolve
                    NON_MEMBER++;
                    continue;
                }
                sites++;

                AbstractInsnNode p1 = cur.getPrevious();
                AbstractInsnNode p2 = p1 == null ? null : p1.getPrevious();
                if (p1 instanceof LdcInsnNode lit && lit.cst instanceof Long
                        && p2 instanceof LdcInsnNode lit2 && lit2.cst instanceof Long) {
                    // both halves were folded to literals, so no seed is needed at all
                    String[] hit = ownLookup(ownF, ownM, (Long) lit2.cst, (Long) lit.cst, indy.desc);
                    if (hit == null && donor) hit = borrow(name, indy.desc, (Long) lit2.cst, (Long) lit.cst);
                    if (hit == null || !fits(indy.desc, hit)) {
                        why[4]++;
                        continue;
                    }
                    resolved++;
                    ROWS.add(name + "\t" + mn.name + "\t" + mn.desc + "\t" + ordinal + "\t" + indy.name
                            + "\t" + indy.desc + "\t" + hit[0] + "\t" + hit[1] + "\t" + hit[2]
                            + "\t" + hit[3] + "\t" + hit[4] + "\t" + lit2.cst + "\t0");
                    continue;
                }
                if (!(p1 instanceof VarInsnNode l2) || !isLLoad(l2.getOpcode())) {
                    why[0]++;
                    continue;
                }
                if (!(p2 instanceof LdcInsnNode kl) || !(kl.cst instanceof Long)) {
                    why[1]++;
                    continue;
                }
                Long c = slotC.get(l2.var);
                String[] seedRef = slotSeed.get(l2.var);
                if (c == null || seedRef == null) {
                    why[2]++;
                    continue;
                }
                Long seed = seed(seedRef[0], seedRef[1]);
                if (seed == null) {
                    why[3]++;
                    continue;
                }
                long l = seed ^ c;
                long k = (Long) kl.cst;

                String[] hit = ownLookup(ownF, ownM, k, l, indy.desc);
                if (hit == null && donor) hit = borrow(name, indy.desc, k, l);
                if (hit != null && !fits(indy.desc, hit)) {
                    // a borrowed table can collide on (k,l) and answer with a different member;
                    // the call site's own argument list is the cheapest way to reject that
                    why[6]++;
                    hit = null;
                }
                if (hit == null) {
                    why[4]++;
                    // A class with its own helper can still delegate single keys elsewhere, so the
                    // miss is retried through the donor pool once phase A is finished -- doing it
                    // inline would perturb the per-class resolver state that phase A depends on.
                    if (deferred != null)
                        deferred.add(new String[]{name, mn.name, mn.desc, String.valueOf(ordinal),
                                indy.name, indy.desc, String.valueOf(k), String.valueOf(l),
                                String.valueOf(c)});
                    continue;
                }
                resolved++;
                ROWS.add(name + "\t" + mn.name + "\t" + mn.desc + "\t" + ordinal + "\t" + indy.name
                        + "\t" + indy.desc + "\t" + hit[0] + "\t" + hit[1] + "\t" + hit[2]
                        + "\t" + hit[3] + "\t" + hit[4] + "\t" + k + "\t" + c);
            }
        }
        return new int[]{sites, resolved};
    }

    /**
     * Looks a key pair up in the class's own tables, preferring the answer the call site supports.
     *
     * The field and method tables share the key space, so asking the field table first and taking
     * whatever comes back is how a method key ends up named as an unrelated field.  Every candidate
     * is therefore checked against the call site, and a table that cannot explain the call site is
     * skipped -- including when that means reporting a miss and letting the donor pass try.
     */
    private static String[] ownLookup(List<Method> fields, List<Method> methods, long k, long l,
                                      String siteDesc) {
        String[] fieldHit = null;
        for (Method m : fields) {
            String[] hit = asField(m, k, l);
            if (hit != null && fits(siteDesc, hit)) {
                fieldHit = hit;
                break;
            }
        }
        String[] methodHit = null;
        for (Method m : methods) {
            String[] hit = asMethod(m, k, l);
            if (hit != null && fits(siteDesc, hit)) {
                methodHit = hit;
                break;
            }
        }
        if (fieldHit != null && methodHit != null) {
            // Both tables claim the key and both explain the call site.  The field table is the one
            // that answers out of range (its entries are indexed by a masked hash), so a field that
            // merely shares the key space is the accident here, not the method.
            COLLISION++;
            if (COLLISION <= 40) COLLISION_DBG.add(siteDesc + " field=" + fieldHit[1] + "."
                    + fieldHit[2] + " method=" + methodHit[1] + "." + methodHit[2]);
            return methodHit;
        }
        return methodHit != null ? methodHit : fieldHit;
    }

    /**
     * Looks a key pair up in the donor pool on behalf of a class that has no table of its own.
     *
     * The (k,l) pair is a global identifier, so any class's table answers for it -- but a table can
     * also answer with a member that merely shares the key space, which is why the call site's own
     * signature (`stripKeys`) has to agree before the row is accepted.
     */
    private static String[] borrow(String owner, String siteDesc, long k, long l) {
        String[] hit = donorLookup(owner, k, l, siteDesc);
        if (hit == null) {
            SIG[3]++;
            return null;
        }
        if (fits(siteDesc, hit)) {
            SIG[0]++;
            return hit;
        }
        SIG[1]++;
        if (SIG[1] <= 60) MISMATCH.add(owner + " site=" + siteDesc
                + " got=" + hit[0] + ":" + hit[1] + "." + hit[2] + hit[5]);
        return null;
    }

    /**
     * Looks a key pair up in the donor pool, preferring a member the call site can actually be.
     *
     * A cached preference is only trusted when it explains this call site; otherwise it is the
     * same shared-key-space lottery as an own table.  A disagreeing hit is still returned when
     * nothing agrees, so the caller's counter can tell "no table entry" from "wrong answer" --
     * it is never accepted as a resolution.
     */
    private static String[] donorLookup(String owner, long k, long l, String siteDesc) {
        Method pf = PREFERRED_F.get(owner);
        if (pf != null) {
            String[] hit = asField(pf, k, l);
            if (hit != null && fits(siteDesc, hit)) return hit;
        }
        Method pm = PREFERRED_M.get(owner);
        if (pm != null) {
            String[] hit = asMethod(pm, k, l);
            if (hit != null && fits(siteDesc, hit)) return hit;
        }
        String[] loose = null;
        for (Method m : DONOR_F) {
            String[] hit = asField(m, k, l);
            if (hit == null) continue;
            if (fits(siteDesc, hit)) {
                PREFERRED_F.put(owner, m);
                return hit;
            }
            if (loose == null) loose = hit;
        }
        for (Method m : DONOR_M) {
            String[] hit = asMethod(m, k, l);
            if (hit == null) continue;
            if (fits(siteDesc, hit)) {
                PREFERRED_M.put(owner, m);
                return hit;
            }
            if (loose == null) loose = hit;
        }
        return loose;
    }

    private static String[] asField(Method m, long k, long l) {
        try {
            Field f = (Field) m.invoke(null, k, l);
            if (f == null) return null;
            return new String[]{"F", f.getDeclaringClass().getName(), f.getName(),
                    f.getType().getName(), Modifier.isStatic(f.getModifiers()) ? "1" : "0",
                    jvmDesc(f.getType())};
        } catch (Throwable ignored) {
            return null;
        }
    }

    /** JVM descriptor of a reflected type, so a row can be checked against a call site. */
    private static String jvmDesc(Class<?> c) {
        if (c.isArray()) return c.getName().replace('.', '/');
        if (!c.isPrimitive()) return "L" + c.getName().replace('.', '/') + ";";
        if (c == void.class) return "V";
        if (c == int.class) return "I";
        if (c == long.class) return "J";
        if (c == boolean.class) return "Z";
        if (c == byte.class) return "B";
        if (c == char.class) return "C";
        if (c == short.class) return "S";
        if (c == float.class) return "F";
        return "D";
    }

    private static String[] asMethod(Method m, long k, long l) {
        try {
            Method mm = (Method) m.invoke(null, k, l);
            if (mm == null) return null;
            StringBuilder sig = new StringBuilder(mm.getReturnType().getName()).append('(');
            Class<?>[] ps = mm.getParameterTypes();
            for (int i = 0; i < ps.length; i++) {
                if (i > 0) sig.append(',');
                sig.append(ps[i].getName());
            }
            StringBuilder jvm = new StringBuilder("(");
            for (Class<?> p : ps) jvm.append(jvmDesc(p));
            jvm.append(')').append(jvmDesc(mm.getReturnType()));
            return new String[]{"M", mm.getDeclaringClass().getName(), mm.getName(),
                    sig.append(')').toString(), Modifier.isStatic(mm.getModifiers()) ? "1" : "0",
                    jvm.toString()};
        } catch (Throwable ignored) {
            return null;
        }
    }

    private static Long seed(String ownerInternal, String fieldName) {
        String owner = ownerInternal.replace('/', '.');
        try {
            Class<?> c = Class.forName(owner, true, LOADER);
            Field f = c.getDeclaredField(fieldName);
            f.setAccessible(true);
            if (f.getType() == long.class) return f.getLong(null);
        } catch (Throwable ignored) {
        }
        Long c = constantSeed(ownerInternal, fieldName);
        if (c == null) c = prologueSeed(ownerInternal, fieldName);
        if (c == null) NO_SEED.merge(owner + "#" + fieldName, 1, Integer::sum);
        return c;
    }

    private static final Map<String, Integer> NO_SEED = new HashMap<>();
    private static int SEED_DBG = 0;
    private static final int[] PST = new int[6];
    private static final int[] RS = new int[11];
    private static int PATCHED_CLASSES = 0;

    /**
     * Loads a copy of the class whose `<clinit>` stops right after the table filler.
     *
     * ZKM initialisers are laid out as: seed prologue, allocate the member tables, call a static
     * `()V` filler that writes every entry, then whatever else the class needs at startup -- often
     * Minecraft registry bootstrap, which cannot run outside the game. Cutting the initialiser after
     * the filler keeps the tables populated and drops only the part that fails.
     */
    /**
     * Loads a class the sandbox cannot resolve, by inventing empty stand-ins for whatever is missing.
     *
     * Three classes implement Baritone interfaces that are not shipped in the jar; the JVM resolves
     * supertypes eagerly, so the whole class is unloadable and its member table never exists. An
     * empty interface of the same name is enough to get `<clinit>` running: the cut initialiser stops
     * before any of it would be called.
     */
    /** True when the jar ships a class with this (dotted) name. */
    private static boolean inJar(String dotted) {
        return ZIP.getEntry(dotted.replace('.', '/') + ".class") != null;
    }

    /** The type named by a lookup failure or a linkage error, in internal form. */
    private static String absentType(Throwable t) {
        String m = t.getMessage();
        if (m == null) return null;
        int space = m.indexOf(' ');
        if (space >= 0) m = m.substring(space + 1);
        m = m.trim();
        if (m.isEmpty() || !m.matches("[\\w$./]+")) return null;   // "Could not initialize class X"
        return m.contains("/") ? m : m.replace('.', '/');
    }

    private static RuntimeException uncheck(Throwable t) {
        return t instanceof RuntimeException r ? r : new RuntimeException(t);
    }

    private static Class<?> stubbedLoad(String name, ClassNode cn, boolean patch) {
        try {
            if (!patch) return Class.forName(name, true, stubLoader(name, cn, null));
            for (int which = fillerCount(cn); which >= 1; which--) {
                byte[] bytes = patchedBytes(name, which);
                if (bytes == null) continue;
                try {
                    return Class.forName(name, true, stubLoader(name, cn, bytes));
                } catch (Throwable t) {
                    PATCH_DBG.add(name + "\tstub-cut" + which + ":"
                            + root(t).getClass().getSimpleName() + "\t" + root(t).getMessage());
                    if (STUB_DBG-- > 0) t.printStackTrace();
                }
            }
            return null;
        } catch (Throwable t) {
            PATCH_DBG.add(name + "\tstub:" + root(t).getClass().getSimpleName() + "\t" + root(t).getMessage());
            return null;
        }
    }

    private static int fillerCount(ClassNode cn) {
        MethodNode init = clinitOf(cn);
        if (init == null) return 0;
        int n = 0;
        for (AbstractInsnNode i : init.instructions.toArray()) {
            if (isFiller(i, cn.name)) n++;
        }
        return n;
    }

    /** Top-level types referenced by the class's own fields and methods. */
    private static void descriptorTypes(ClassNode cn, Set<String> out) {
        for (FieldNode f : cn.fields) addDescTypes(f.desc, out);
        for (MethodNode m : cn.methods) {
            addDescTypes(m.desc, out);
            if (m.signature != null) addDescTypes(m.signature, out);
        }
    }

    private static void addDescTypes(String desc, Set<String> out) {
        if (desc == null) return;
        for (int i = 0; i < desc.length(); i++) {
            if (desc.charAt(i) != 'L') continue;
            int semi = desc.indexOf(';', i);
            if (semi < 0) return;
            String n = desc.substring(i + 1, semi);
            if (!n.startsWith("java/") && !n.startsWith("javax/")) out.add(n.replace('/', '.'));
            i = semi;
        }
    }

    private static byte[] stubBytes(String internal, boolean iface) {
        ClassWriter cw = new ClassWriter(0);
        cw.visit(Opcodes.V1_8,
                Opcodes.ACC_PUBLIC | Opcodes.ACC_ABSTRACT | (iface ? Opcodes.ACC_INTERFACE : 0),
                internal, null, "java/lang/Object", null);
        cw.visitEnd();
        return cw.toByteArray();
    }

    private static ClassLoader stubLoader(String name, ClassNode cn, byte[] overrideBytes) {
        final String binary = name.replace('.', '/');
        Set<String> ifaces = new HashSet<>();
        Set<String> plain = new HashSet<>();
        if (cn != null) {
            for (String i : cn.interfaces) ifaces.add(i.replace('/', '.'));
            if (cn.superName != null && !cn.superName.startsWith("java/"))
                plain.add(cn.superName.replace('/', '.'));
            descriptorTypes(cn, plain);
        }
        // the parent must NOT be the main loader: it holds the same jar, would define the class
        // itself, and would then resolve the absent supertype on its own (without the stubs)
        return new URLClassLoader(URLS, ClassLoader.getPlatformClassLoader()) {
            @Override
            protected Class<?> loadClass(String n, boolean resolve) throws ClassNotFoundException {
                if (overrideBytes != null && n.equals(binary)) {
                    Class<?> c = findLoadedClass(n);
                    if (c == null) c = defineClass(n, overrideBytes, 0, overrideBytes.length);
                    return c;
                }
                try {
                    return super.loadClass(n, resolve);
                } catch (ClassNotFoundException e) {
                    return retryWithStub(n, resolve, e);
                } catch (NoClassDefFoundError e) {
                    // defining `n` resolves its supertypes eagerly, and the JVM reports the absent
                    // one as a linkage error raised while defining `n`, not as a lookup failure
                    return retryWithStub(n, resolve, e);
                }
            }

            /** Invent the absent type, then load `n` once more. */
            private Class<?> retryWithStub(String n, boolean resolve, Throwable e) {
                String missing;
                if (inJar(n)) {
                    // one of ours failed to link: the absent type is the one named by the cause
                    missing = absentType(e);
                    if (missing == null || missing.equals(n.replace('.', '/'))) throw uncheck(e);
                } else {
                    // the lookup itself failed, so `n` is the absent type
                    missing = n.replace('.', '/');
                }
                String dotted = missing.replace('/', '.');
                Class<?> c = findLoadedClass(dotted);
                if (c == null) {
                    byte[] b = stubBytes(missing, ifaces.contains(dotted));
                    c = defineClass(dotted, b, 0, b.length);
                }
                if (resolve) resolveClass(c);
                try {
                    return super.loadClass(n, resolve);
                } catch (ClassNotFoundException | NoClassDefFoundError again) {
                    throw uncheck(again);
                }
            }
        };
    }

    private static Class<?> patchedLoad(String name, ClassNode ignored) {
        ClassNode probe = read(name);
        if (probe == null) return null;
        MethodNode init = clinitOf(probe);
        if (init == null) {
            PATCH_DBG.add(name + "\tno-clinit\t");
            return null;
        }
        int fillers = 0;
        for (AbstractInsnNode n : init.instructions.toArray()) {
            if (isFiller(n, probe.name)) fillers++;
        }
        if (fillers == 0) {
            PATCH_DBG.add(name + "\tno-filler\t");
            return null;
        }
        // last filler first: it keeps the longest initialiser that still runs, and a class whose
        // only filler is followed by more work simply fails and retries one filler earlier
        for (int which = fillers; which >= 1; which--) {
            Class<?> c = tryPatched(name, which);
            if (c != null) return c;
        }
        return null;
    }

    private static MethodNode clinitOf(ClassNode cn) {
        for (MethodNode mn : cn.methods) {
            if (mn.name.equals("<clinit>")) return mn;
        }
        return null;
    }

    private static boolean isFiller(AbstractInsnNode n, String ownerInternal) {
        return n instanceof MethodInsnNode m && m.getOpcode() == Opcodes.INVOKESTATIC
                && m.owner.equals(ownerInternal) && m.desc.equals("()V");
    }

    /**
     * One attempt at a truncated initialiser: cut after filler number `which`, then repair what the
     * cut invalidated.
     *
     * Deleting instructions is not enough on its own. The verifier reads the exception table as
     * (start, end, handler) label triples, so every range that reached into the deleted code has to
     * be clamped to the new tail or dropped; otherwise the class is rejected with
     * `Illegal exception table range` before its initialiser ever runs. Frames are recomputed for
     * the same reason -- the surviving prefix is no longer what the original stack map describes.
     */
    private static Class<?> tryPatched(String name, int which) {
        try {
            byte[] bytes = patchedBytes(name, which);
            if (bytes == null) return null;
            final String binary = name;
            ClassLoader loader = new URLClassLoader(URLS, LOADER) {
                @Override
                protected Class<?> loadClass(String n, boolean resolve) throws ClassNotFoundException {
                    if (n.equals(binary)) {
                        Class<?> c = findLoadedClass(n);
                        if (c == null) c = defineClass(n, bytes, 0, bytes.length);
                        return c;
                    }
                    return super.loadClass(n, resolve);
                }
            };
            return Class.forName(binary, true, loader);
        } catch (Throwable t) {
            PATCH_DBG.add(name + "\t" + root(t).getClass().getSimpleName() + "\t" + root(t).getMessage());
            return null;
        }
    }

    /** The bytes of a class whose initialiser is cut after filler number `which`. */
    private static byte[] patchedBytes(String name, int which) {
        try {
            ClassNode cn = read(name);
            if (cn == null) return null;
            MethodNode init = clinitOf(cn);
            if (init == null) return null;

            AbstractInsnNode cut = null;
            int seen = 0;
            for (AbstractInsnNode n : init.instructions.toArray()) {
                if (isFiller(n, cn.name) && ++seen == which) {
                    cut = n;
                    break;
                }
            }
            if (cut == null) return null;

            for (AbstractInsnNode n = cut.getNext(); n != null; ) {
                AbstractInsnNode next = n.getNext();
                init.instructions.remove(n);
                n = next;
            }
            LabelNode tail = new LabelNode();
            init.instructions.add(tail);
            init.instructions.add(new InsnNode(Opcodes.RETURN));

            Set<AbstractInsnNode> kept = Collections.newSetFromMap(new IdentityHashMap<>());
            for (AbstractInsnNode n = init.instructions.getFirst(); n != null; n = n.getNext()) kept.add(n);
            if (init.tryCatchBlocks != null && !init.tryCatchBlocks.isEmpty()) {
                List<TryCatchBlockNode> alive = new ArrayList<>();
                for (TryCatchBlockNode tcb : init.tryCatchBlocks) {
                    // a range that starts after the cut covers nothing, and a handler that was
                    // removed has nowhere to jump to
                    if (!kept.contains(tcb.start) || !kept.contains(tcb.handler)) continue;
                    if (!kept.contains(tcb.end)) tcb.end = tail;
                    alive.add(tcb);
                }
                init.tryCatchBlocks.clear();
                init.tryCatchBlocks.addAll(alive);
            }
            init.localVariables = null;

            ClassWriter cw = new ClassWriter(ClassWriter.COMPUTE_FRAMES | ClassWriter.COMPUTE_MAXS) {
                @Override
                protected String getCommonSuperClass(String a, String b) {
                    try {
                        Class<?> ca = Class.forName(a.replace('/', '.'), false, LOADER);
                        Class<?> cb = Class.forName(b.replace('/', '.'), false, LOADER);
                        if (ca.isAssignableFrom(cb)) return a;
                        if (cb.isAssignableFrom(ca)) return b;
                        if (ca.isInterface() || cb.isInterface()) return "java/lang/Object";
                        do {
                            ca = ca.getSuperclass();
                        } while (ca != null && !ca.isAssignableFrom(cb));
                        return ca == null ? "java/lang/Object" : ca.getName().replace('.', '/');
                    } catch (Throwable t) {
                        return "java/lang/Object";
                    }
                }
            };
            cn.accept(cw);
            return cw.toByteArray();
        } catch (Throwable t) {
            PATCH_DBG.add(name + "\tbytes:" + root(t).getClass().getSimpleName() + "\t" + root(t).getMessage());
            return null;
        }
    }

    private static final List<String> PATCH_DBG = new ArrayList<>();
    private static int STUB_DBG = Integer.getInteger("dbg.stub", 0);
    private static final Map<String, Long> PROLOGUE_SEED = new HashMap<>();
    private static URL[] URLS;
    private static ClassLoader SEED_LOADER;

    /**
     * Replays just the seed expression at the top of `<clinit>`.
     *
     * The prologue is always
     *
     *     ldc2_w k1; ldc2_w k2; MethodHandles.lookup().lookupClass(); factory(JJObject)w;
     *     ldc2_w k3; w.a(J)J; putstatic seed:J
     *
     * so the seed is `factory(k1, k2, <thisClass>).a(k3)`. That runs *before* whatever later kills
     * the initialiser (Minecraft registry bootstrap, in most cases), which is why it recovers seeds
     * from classes that cannot be initialised at all. Verified against `org.rusherhack.client.B`,
     * whose real seed is 88994541047033 and whose replay returns exactly that.
     */
    private static Long prologueSeed(String ownerInternal, String fieldName) {
        String key = ownerInternal + "#" + fieldName;
        if (PROLOGUE_SEED.containsKey(key)) { PST[5]++; return PROLOGUE_SEED.get(key); }
        PST[0]++;
        Long result = null;
        try {
            ClassNode cn = read(ownerInternal.replace('/', '.'));
            MethodNode clinit = null;
            if (cn != null) {
                for (MethodNode mn : cn.methods) {
                    if (mn.name.equals("<clinit>")) {
                        clinit = mn;
                        break;
                    }
                }
            }
            if (clinit == null) PST[1]++;
            else {
                result = replay(cn.name, clinit, fieldName);
                if (result == null) PST[2]++;
            }
        } catch (Throwable t) {
            PST[3]++;
            if (SEED_DBG-- > 0)
                System.out.println("prologue-fail " + ownerInternal + "#" + fieldName + ": " + t);
        }
        if (result != null) {
            PST[4]++;
            PROLOGUE_SEED.put(key, result);
        }
        return result;
    }

    private static Long replay(String className, MethodNode clinit, String fieldName) throws Exception {
        // labels, line numbers and frames sit between real instructions and would shift every
        // index in this expression walk
        List<AbstractInsnNode> real = new ArrayList<>();
        for (AbstractInsnNode n : clinit.instructions.toArray()) {
            if (n instanceof LabelNode || n instanceof LineNumberNode || n instanceof FrameNode)
                continue;
            real.add(n);
        }
        AbstractInsnNode[] ins = real.toArray(new AbstractInsnNode[0]);
        int put = -1;
        for (int i = 0; i < ins.length; i++) {
            if (ins[i] instanceof FieldInsnNode f && f.getOpcode() == Opcodes.PUTSTATIC
                    && f.name.equals(fieldName) && f.desc.equals("J")) {
                put = i;
                break;
            }
        }
        if (put < 0) { RS[0]++; return null; }
        if (put < 3) { RS[1]++; return null; }
        if (!(ins[put - 1] instanceof MethodInsnNode call) || !call.desc.endsWith("J)J")) { RS[2]++; return null; }
        if (!(ins[put - 2] instanceof LdcInsnNode k3) || !(k3.cst instanceof Long)) { RS[3]++; return null; }

        int factoryAt = -1;
        for (int i = put - 3; i >= 0; i--) {
            if (ins[i] instanceof MethodInsnNode m && m.getOpcode() == Opcodes.INVOKESTATIC
                    && m.desc.startsWith("(JJ")) {
                factoryAt = i;
                break;
            }
        }
        if (factoryAt < 0) { RS[4]++; return null; }
        // the two key literals are separated from the factory call by the
        // MethodHandles.lookup().lookupClass() pair, so collect them rather than assume adjacency
        List<Long> keys = new ArrayList<>();
        for (int i = factoryAt - 1; i >= 0 && keys.size() < 2; i--) {
            if (ins[i] instanceof LdcInsnNode ld && ld.cst instanceof Long v) keys.add(v);
        }
        if (keys.size() < 2) { RS[6]++; return null; }
        long k1 = keys.get(1);
        long k2 = keys.get(0);
        MethodInsnNode factory = (MethodInsnNode) ins[factoryAt];

        // the seed only needs the Class object, but defining it still resolves supertypes -- and
        // for the classes that reach this path those supertypes may be optional dependencies, so
        // the stub loader is what makes the replay work at all
        String dotted = className.replace('/', '.');
        Class<?> target = Class.forName(dotted, false, stubLoader(dotted, read(dotted), null));
        // the factory lives in the main loader: it is already initialised there, and reloading it
        // beside the target would build a second, differently-fed resolver table
        Class<?> owner = Class.forName(factory.owner.replace('/', '.'), true, LOADER);
        Method f = null;
        for (Method m : owner.getDeclaredMethods()) {
            Class<?>[] p = m.getParameterTypes();
            if (Modifier.isStatic(m.getModifiers()) && m.getName().equals(factory.name)
                    && p.length == 3 && p[0] == long.class && p[1] == long.class) {
                f = m;
                break;
            }
        }
        if (f == null) { RS[8]++; return null; }
        f.setAccessible(true);
        Object wrapper = f.invoke(null, k1, k2, target);
        if (wrapper == null) { RS[9]++; return null; }
        for (Method m : wrapper.getClass().getMethods()) {
            Class<?>[] p = m.getParameterTypes();
            if (p.length == 1 && p[0] == long.class && m.getReturnType() == long.class) {
                m.setAccessible(true);
                Object v = m.invoke(wrapper, k3.cst);
                return v instanceof Long l ? l : null;
            }
        }
        return null;
    }

    /**
     * Seeds are replayed in a loader of their own: the main loader has already tried to initialise
     * every class, so a class whose initialiser threw is marked erroneous there and cannot even be
     * named afterwards.
     */
    private static ClassLoader seedLoader() {
        if (SEED_LOADER == null)
            SEED_LOADER = new URLClassLoader(URLS, ClassLoader.getPlatformClassLoader());
        return SEED_LOADER;
    }

    /** Evaluate the seed the way `<clinit>` would when the class itself refuses to initialise. */
    private static Long constantSeed(String ownerInternal, String fieldName) {
        String key = ownerInternal + "#" + fieldName;
        if (SEED_CONST.containsKey(key)) return SEED_CONST.get(key);
        Long result = null;
        ClassNode cn = read(ownerInternal.replace('/', '.'));
        if (cn != null) {
            for (MethodNode mn : cn.methods) {
                if (!mn.name.equals("<clinit>")) continue;
                result = evaluate(mn, fieldName);
                if (result != null) break;
            }
        }
        if (result != null) SEED_CONST.put(key, result);
        return result;
    }

    /** Tiny constant evaluator: long literals and the bit/arith ops ZKM folds seeds with. */
    private static Long evaluate(MethodNode mn, String fieldName) {
        Deque<Object> stack = new ArrayDeque<>();
        AbstractInsnNode[] ins = mn.instructions.toArray();
        for (AbstractInsnNode cur : ins) {
            if (cur instanceof LdcInsnNode ld) {
                if (ld.cst instanceof Long v) stack.push(v);
                else if (ld.cst instanceof Integer v) stack.push((long) v);
                else stack.push(new Object());
            } else if (cur instanceof IntInsnNode ii) {
                stack.push((long) ii.operand);
            } else if (cur instanceof InsnNode op) {
                switch (op.getOpcode()) {
                    case Opcodes.LXOR, Opcodes.LAND, Opcodes.LOR, Opcodes.LADD, Opcodes.LSUB,
                         Opcodes.LMUL, Opcodes.LSHL, Opcodes.LSHR, Opcodes.LUSHR -> {
                        Object b = stack.isEmpty() ? null : stack.pop();
                        Object a = stack.isEmpty() ? null : stack.pop();
                        if (!(a instanceof Long x) || !(b instanceof Long y)) {
                            stack.push(new Object());
                            break;
                        }
                        stack.push(switch (op.getOpcode()) {
                            case Opcodes.LXOR -> x ^ y;
                            case Opcodes.LAND -> x & y;
                            case Opcodes.LOR -> x | y;
                            case Opcodes.LADD -> x + y;
                            case Opcodes.LSUB -> x - y;
                            case Opcodes.LMUL -> x * y;
                            case Opcodes.LSHL -> x << y;
                            case Opcodes.LSHR -> x >> y;
                            default -> x >>> y;
                        });
                    }
                    case Opcodes.LNEG -> {
                        Object a = stack.isEmpty() ? null : stack.pop();
                        stack.push(a instanceof Long x ? -x : new Object());
                    }
                    case Opcodes.DUP2 -> {
                        Object a = stack.isEmpty() ? null : stack.peek();
                        stack.push(a == null ? new Object() : a);
                    }
                    case Opcodes.POP2 -> {
                        if (!stack.isEmpty()) stack.pop();
                    }
                    default -> {
                    }
                }
            } else if (cur instanceof FieldInsnNode f && f.getOpcode() == Opcodes.PUTSTATIC
                    && f.name.equals(fieldName) && f.desc.equals("J")) {
                Object top = stack.peek();
                return top instanceof Long v ? v : null;
            } else if (cur instanceof MethodInsnNode || cur instanceof TypeInsnNode) {
                stack.push(new Object());
            }
        }
        return null;
    }

    private static Throwable root(Throwable t) {
        Throwable c = t;
        while (c.getCause() != null && c.getCause() != c) c = c.getCause();
        return c;
    }
}
