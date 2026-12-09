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
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$221
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$221 MD5;
    public static final /* enum */ Rusherhack$221 DERP;
    public static final /* enum */ Rusherhack$221 MORSE_CODE;
    private static final /* synthetic */ Rusherhack$221[] d;
    public static final /* enum */ Rusherhack$221 NHACK;
    public static final /* enum */ Rusherhack$221 REVERSE;
    public static final /* enum */ Rusherhack$221 CLASSIC;
    public static final /* enum */ Rusherhack$221 L33T;
    public static final /* enum */ Rusherhack$221 UWU;
    public static final /* enum */ Rusherhack$221 BRAILLE;
    private static final long a;
    private static final long[] b;
    private static final Integer[] c;
    private static final Map e;
    private static final Object[] f;
    private static final String[] g;

    private Rusherhack$221() {
        int n2 = n;
        Rusherhack$221 enum_792E51 = this;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    public static Rusherhack$221 valueOf(String string) {
        long l = a ^ 0x7C18DDD87F73L;
        return (Rusherhack$221)((Object)Rusherhack$221.b("\u00f3", Rusherhack$221.class, (Object)string, (long)4356044670191330454L, (long)l));
    }

    public static Rusherhack$221[] values() {
        long l = a ^ 0x6FFDA8A1C755L;
        return (Rusherhack$221[])d.clone();
    }

    private static String a(byte[] byArray) {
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

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x127C;
        if (c[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = b[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])e.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    e.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$221", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Rusherhack$221.c[n2] = n3;
        }
        return c[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = Rusherhack$221.a(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$221" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (g[n3] != null) {
            return n3;
        }
        Object object = f[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 30;
            case 1 -> 43;
            case 2 -> 21;
            case 3 -> 20;
            case 4 -> 13;
            case 5 -> 1;
            case 6 -> 2;
            case 7 -> 56;
            case 8 -> 0;
            case 9 -> 8;
            case 10 -> 55;
            case 11 -> 16;
            case 12 -> 45;
            case 13 -> 41;
            case 14 -> 40;
            case 15 -> 33;
            case 16 -> 4;
            case 17 -> 26;
            case 18 -> 3;
            case 19 -> 47;
            case 20 -> 5;
            case 21 -> 24;
            case 22 -> 17;
            case 23 -> 63;
            case 24 -> 52;
            case 25 -> 18;
            case 26 -> 49;
            case 27 -> 36;
            case 28 -> 39;
            case 29 -> 50;
            case 30 -> 10;
            case 31 -> 25;
            case 32 -> 58;
            case 33 -> 28;
            case 34 -> 35;
            case 35 -> 46;
            case 36 -> 61;
            case 37 -> 22;
            case 38 -> 53;
            case 39 -> 37;
            case 40 -> 44;
            case 41 -> 59;
            case 42 -> 38;
            case 43 -> 14;
            case 44 -> 48;
            case 45 -> 11;
            case 46 -> 62;
            case 47 -> 32;
            case 48 -> 23;
            case 49 -> 19;
            case 50 -> 57;
            case 51 -> 51;
            case 52 -> 29;
            case 53 -> 9;
            case 54 -> 12;
            case 55 -> 60;
            case 56 -> 7;
            case 57 -> 15;
            case 58 -> 27;
            case 59 -> 54;
            case 60 -> 6;
            case 61 -> 42;
            case 62 -> 31;
            default -> 34;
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
        Rusherhack$221.g[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = f;
        f[0] = "X\fS'\u00171D\u0016Q{\r%T\u0015\u001aj\t-R\u0010@'\u00044^PFl\u000b R\f\u001a[\u0000*S\u001bFJ\n*C\u001bL}";
        objectArray[1] = "r+{N\u0001_y$j\u0001|Gj#cH";
        objectArray[2] = "\u0015`Ej\u001c/\tzG6\u0006;\u0019y\f'\u00023\u001f|Vj\u00077\n~\f\u03cc";
        objectArray[3] = "na`d9\u001cr{b8#\bbx))'\u0000d}sd\"\u0004q\u007f)\u012d";
        objectArray[4] = "l\u0004d[sDE=xAq\u0018_)hB:\t[!nG`D^%{E:\u010d\f";
        objectArray[5] = "B3;5nPk\n'/l\fq\u001e7,'\u001du\u00161)}Pp\u0012$+'\u0119\"";
        objectArray[6] = "\u0003\u001f\u001ai7t\b\u0010\u000b&\\v\u001c\u0013";
        objectArray[7] = "|4DwOMw;U8\"Mw&A";
        objectArray[8] = "N2m\b\b\u001cE=|Gi\u0012N6x\u001d";
        objectArray[9] = ",a\u0017He\u0005.i\r\u0013\u001b)I]m\u0011z\u000eu~\u001c\u0013r\u0014.";
        objectArray[10] = "NO~{\u000e\u0018\u001eK<\u001b\u001dt\f\\/x\u000f\u001d\r_$\u001bI\u001d\u0015VprH\u001e\u001e5";
        objectArray[11] = "h\fsl?lj\u0004i7AQ\u001f7Q\u000f{|(\u000ew~yt2U";
        objectArray[12] = "Q$j\u0011}\u0010\u000bpu\n\u0002Ukdn\u0010a\u0013\u0002em\u001b\u0002U\u0002}dOkT\u0001v\u0007";
        objectArray[13] = "w\u001ds%omu\u0015i~\u0011W\t5R\u001dPWMFh<rb<D`&)";
        objectArray[14] = "R\u000ev\u001a\ttP\u0006lAwC(&G:w?\t\u0015o\u0007\u0006=\u0001\u000f4";
        objectArray[15] = "\u000b\u00019\u0010M6\t\t#K3\u0003\n[\u001fs\t&K\u0003=\u0002\u000b.QX";
        objectArray[16] = "z>MGz\u0019x6W\u001c\u0004-\fb7\u001ee\u0012#!F\u001cm\bx";
        objectArray[17] = "E\u001bRuJAG\u0013H.4\\\u007fAX)L\u000b\u000f\u0005Hx\u000f";
        objectArray[18] = "u%\u0002$w+w-\u0018\u007f\t\u03baO\u007f\bxqa?;\u0018)2Z";
        objectArray[19] = "\n]pNF\u0012K\tc\u0006}S_VtR:C6\u000exX\u0004A\\We[\u0018-N[h\\CDOXc?ABOC2\u0000\u0000\u0016\\\u000b\t";
        objectArray[20] = "WXE\u0005\u0011oUP_^oD gr<4Sm\u0003^\u001c\f`\u001c\u0001V\u0006W";
        objectArray[21] = "oa@\u000f\u0018fmiZTfR\u0012Za!1\\\u0012Lwl\\v/cD\u001d^~58";
        Object[] objectArray2 = objectArray;
        objectArray[22] = "@z0\u001c\u0010LBr*Gnw R\u000b;*pz!+\u0005\rC\u000b##\u001fV";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$221.a(l, l2);
            object = f[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$221.f[n] = clazz = Class.forName(g[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field a(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field b(Class clazz, String string, Class clazz2) {
        Field field = Rusherhack$221.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$221.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$221.a(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$221.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$221.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$221.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$221.f[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$221.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$221.f[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$221.b(604068703393656L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method a(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method b(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = Rusherhack$221.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$221.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$221.a(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = g[n];
                int n3 = string2.indexOf(8);
                clazz3 = Rusherhack$221.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$221.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$221.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$221.f[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$221.b(604068703393656L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$221.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$221.f[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$221.b(604068703393656L, 0L);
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

    private static MethodHandle a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c4' || c == '\u00a3' || c == 'S' || c == '\u00a2') {
                field = Rusherhack$221.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c4' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00a3' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'S' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$221.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f3' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Rusherhack$221.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$221" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$221.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(Rusherhack$221.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}

