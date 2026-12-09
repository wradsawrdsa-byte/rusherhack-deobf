/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.AutoDisconnect;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.local.LocalAccess;

public final class ModuleCommand$2
extends ModuleCommand {
    public final /* synthetic */ AutoDisconnect field589;
    private static final long d = RusherhackImpl47.a(-4845603704627889283L, -380888571029383197L, MethodHandles.lookup().lookupClass()).a(271997067538792L);
    private static final String[] m;
    private static final String[] n;
    private static final Map o;
    private static final Object[] p;
    private static final String[] q;

    @CommandExecutor(subCommand={"coordinates", "coords", "position"})
    @CommandExecutor$Argument(value={"x", "y", "z"})
    public String field220(double d, double d2, double d3) {
        long l = ModuleCommand$2.d ^ 0x2C034218FF61L;
        return this.field276(d, d3);
    }

    @CommandExecutor(subCommand={"coordinates", "coords", "position"})
    @CommandExecutor$Argument(value={"x", "z"})
    public String field276(double d, double d2) {
        long l = ModuleCommand$2.d ^ 0x7751B3E7B849L;
        this.field589.string75 = d;
        this.field589.a = d2;
        double d3 = d2;
        double d4 = this.field589.string75;
        long unused0 = 0x3172532E2458F0F4L ^ l;
        long unused1 = 0x3BC739097B54528CL ^ l;
        return "Coordinates set to " + d4 + ", " + d3;
    }

    public ModuleCommand$2(AutoDisconnect module_20654F, IModule iFeature) {
        super((IModule)iFeature2);
        ModuleCommand$2 c_140861 = iFeature2;
        IFeature iFeature2 = iFeature;
        iFeature = c_140861;
        ((ModuleCommand$2)iFeature).field589 = module_20654F;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        p = new Object[9];
        q = new String[9];
        ModuleCommand$2.h();
        o = new HashMap(13);
        long l = d ^ 0x45E09C90A83EL;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        String[] stringArray = new String[2];
        int n = 0;
        String string = "*\u000f\u00f4\u00b3\u008f\u00d9S\u00e48n\u00dbec\u00ec\u00c2\u00c8(\u000bW\u00deE9\u00e6iT\u00f9}$8\u001a\u00e7\u0080;n\u0004cG\u00b5\u0005\u0085\u00cd\u008c\tw?\u00e8U\u00e5\u00ca\u001fI<\u0005\u00aek\u00b3\u00ba";
        int n2 = "*\u000f\u00f4\u00b3\u008f\u00d9S\u00e48n\u00dbec\u00ec\u00c2\u00c8(\u000bW\u00deE9\u00e6iT\u00f9}$8\u001a\u00e7\u0080;n\u0004cG\u00b5\u0005\u0085\u00cd\u008c\tw?\u00e8U\u00e5\u00ca\u001fI<\u0005\u00aek\u00b3\u00ba".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = ModuleCommand$2.d(byArray3).intern();
            if ((n4 += n3) >= n2) {
                m = stringArray;
                ModuleCommand$2.n = new String[2];
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    private static String d(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c = (char)(c | (char)(n3 & 0x3F));
                cArray[n++] = c;
                continue;
            }
            if (i >= n2 - 2) continue;
            c = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F));
            cArray[n++] = c;
        }
        return new String(cArray, 0, n);
    }

    private static String c(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2E07;
        if (ModuleCommand$2.n[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])o.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    o.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/ModuleCommand$2", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = m[n2].getBytes("ISO-8859-1");
            ModuleCommand$2.n[n2] = ModuleCommand$2.d(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return ModuleCommand$2.n[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ModuleCommand$2.c(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ModuleCommand$2" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (q[n3] != null) {
            return n3;
        }
        Object object = p[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 12;
            case 1 -> 27;
            case 2 -> 36;
            case 3 -> 25;
            case 4 -> 43;
            case 5 -> 57;
            case 6 -> 15;
            case 7 -> 7;
            case 8 -> 10;
            case 9 -> 8;
            case 10 -> 41;
            case 11 -> 0;
            case 12 -> 60;
            case 13 -> 62;
            case 14 -> 13;
            case 15 -> 11;
            case 16 -> 37;
            case 17 -> 4;
            case 18 -> 14;
            case 19 -> 58;
            case 20 -> 24;
            case 21 -> 38;
            case 22 -> 56;
            case 23 -> 53;
            case 24 -> 22;
            case 25 -> 42;
            case 26 -> 1;
            case 27 -> 55;
            case 28 -> 3;
            case 29 -> 29;
            case 30 -> 34;
            case 31 -> 52;
            case 32 -> 19;
            case 33 -> 26;
            case 34 -> 21;
            case 35 -> 32;
            case 36 -> 39;
            case 37 -> 54;
            case 38 -> 61;
            case 39 -> 2;
            case 40 -> 9;
            case 41 -> 28;
            case 42 -> 45;
            case 43 -> 30;
            case 44 -> 35;
            case 45 -> 44;
            case 46 -> 5;
            case 47 -> 49;
            case 48 -> 23;
            case 49 -> 18;
            case 50 -> 50;
            case 51 -> 31;
            case 52 -> 20;
            case 53 -> 51;
            case 54 -> 47;
            case 55 -> 33;
            case 56 -> 46;
            case 57 -> 6;
            case 58 -> 16;
            case 59 -> 63;
            case 60 -> 17;
            case 61 -> 40;
            case 62 -> 48;
            default -> 59;
        };
        int[] nArray = new int[6];
        int n5 = 0;
        while (n5 < 6) {
            n2 = 7 * (5 - n5);
            n = (int)(l >>> n2 & 0x7FL);
            if ((n -= n4) < 0) {
                n += 128;
            }
            nArray[n5] = n;
            ++n5;
        }
        char[] cArray = ((String)object).toCharArray();
        n2 = 0;
        while (n2 < cArray.length) {
            n = nArray[n2 % nArray.length];
            if (n == 0) break;
            cArray[n2] = (char)(cArray[n2] ^ n);
            ++n2;
        }
        ModuleCommand$2.q[n3] = new String(cArray);
        return n3;
    }

    private static void h() {
        Object[] objectArray = p;
        p[0] = "\u001e8\u0014L21\u0002\"\u0016\u0010(%\u0012!]\u0001,-\u0014$\u0007L))\u0001&]\u021b";
        objectArray[1] = Double.TYPE;
        ModuleCommand$2.q[1] = "java/lang/Double";
        objectArray[2] = "UQ,;2CIK.g(WYHev,__M?;)[JOe\u0534";
        objectArray[3] = "\u0003CmT0C\bL|\u001bM[\u001bKuR";
        objectArray[4] = "P%\u001eK\u0002\u001b[*\u000f\u0004c\u0015P!\u000b^";
        objectArray[5] = "=A5\u001br;hGbR\u0002\u056c\u0004\u001et\u0013h'a^n\b";
        objectArray[6] = "\u001d;\u0013|n;H=D5\u001e\u0214$d\u0015}d \u001d%O\u007fsF\u001dbZwx\u007f\\8X`\u001e|\u001a4CffvUmZ\r";
        objectArray[7] = "\u0006x,lQ7Fb7\u0006YR\u0006?%|VkGe'k";
        Object[] objectArray2 = objectArray;
        objectArray[8] = "KX?@d\u0004\u000bB$*\u037caK\u001f6PcX\nE4G";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ModuleCommand$2.C(l, l2);
            object = p[n];
            try {
                if (!(object instanceof String)) break block2;
                ModuleCommand$2.p[n] = clazz = Class.forName(q[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field o(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field p(Class clazz, String string, Class clazz2) {
        Field field = ModuleCommand$2.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ModuleCommand$2.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = ModuleCommand$2.C(l, l2);
        Object object = p[n];
        if (object instanceof String) {
            String string = q[n];
            int n2 = string.indexOf(8);
            Class clazz = ModuleCommand$2.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ModuleCommand$2.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ModuleCommand$2.o(clazz3, string2, clazz2)) != null) {
                    ModuleCommand$2.p[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ModuleCommand$2.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ModuleCommand$2.p[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ModuleCommand$2.D(310394047323526L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method o(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        block0: for (Method method : clazz.getDeclaredMethods()) {
            Class<?>[] classArray2;
            if (!method.getName().equals(string) || method.getReturnType() != clazz2 || (classArray2 = method.getParameterTypes()).length != n) continue;
            for (int i = 0; i < n; ++i) {
                if (classArray2[i] != classArray[i]) continue block0;
            }
            return method;
        }
        return null;
    }

    private static Method p(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = ModuleCommand$2.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ModuleCommand$2.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = ModuleCommand$2.C(l, l2);
        Object object = p[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = q[n];
                int n3 = string2.indexOf(8);
                clazz3 = ModuleCommand$2.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
                int n4 = string2.indexOf(8, ++n3);
                string = string2.substring(n3, n4);
                int n5 = -1;
                int n6 = n4;
                do {
                    ++n5;
                    ++n6;
                } while ((n6 = string2.indexOf(8, n6)) > -1);
                n2 = n5 - 1;
                classArray2 = new Class[n2];
                clazz2 = null;
                n6 = n4 + 1;
                for (int i = 0; i < n5; ++i) {
                    int n7 = string2.indexOf(8, n6);
                    clazz2 = ModuleCommand$2.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ModuleCommand$2.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        ModuleCommand$2.p[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ModuleCommand$2.D(310394047323526L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ModuleCommand$2.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ModuleCommand$2.p[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ModuleCommand$2.D(310394047323526L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchMethodException in ").append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append(", ");
            }
            stringBuffer.append(')');
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Method)object;
    }

    private static MethodHandle h(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ed' || c == '\u00d9' || c == '\u00aa' || c == 'f') {
                field = ModuleCommand$2.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ed' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d9' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00aa' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ModuleCommand$2.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c2' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'Z' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object h(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ModuleCommand$2.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ModuleCommand$2" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ModuleCommand$2.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle1() {
        try {
            return MethodHandles.lookup().findStatic(ModuleCommand$2.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
    static <T> T h(Object... args) { return null; }
}

