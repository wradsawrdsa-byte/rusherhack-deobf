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
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$206
/* [decompilation] original superclass was java.lang.Enum */ {
    private static final /* synthetic */ Rusherhack$206[] field103;
    public static final /* enum */ Rusherhack$206 BASIC;
    public static final /* enum */ Rusherhack$206 ADVANCED;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    private Rusherhack$206() {
        int n2 = n;
        Rusherhack$206 enum_5C15C2 = this;
    }

    private static /* synthetic */ Rusherhack$206[] field168() {
        long l = a ^ 0x3CD13E4A6D2L;
        Rusherhack$206[] enum_5C15C2Array = new Rusherhack$206[2];
        enum_5C15C2Array[3 ^ 3] = BASIC;
        enum_5C15C2Array[4 ^ 5] = ADVANCED;
        return enum_5C15C2Array;
    }

    public static Rusherhack$206[] values() {
        long l = a ^ 0x3329E7635023L;
        return (Rusherhack$206[])field103.clone();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(3130063472120580086L, -1106174588700210628L, MethodHandles.lookup().lookupClass()).a(25532912044122L);
        long l = a ^ 0x1C2165EB8D9L;
        b = new Object[16];
        c = new String[16];
        Rusherhack$206.a();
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
        String string = "\u00c71i\u00e2\u009de(R\u0010<aK\u00d2\u0017\u00a0\u009d\u00da/\u00f5\u00f3\u00c3yDO\u00a0";
        int n2 = "\u00c71i\u00e2\u009de(R\u0010<aK\u00d2\u0017\u00a0\u009d\u00da/\u00f5\u00f3\u00c3yDO\u00a0".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$206.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                BASIC = new Rusherhack$206();
                ADVANCED = new Rusherhack$206();
                field103 = Rusherhack$206.field168();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    public static Rusherhack$206 valueOf(String string) {
        long l = a ^ 0x3316D9505434L;
        return (Rusherhack$206)((Object)Rusherhack$206.a("B", Rusherhack$206.class, (Object)string, (long)1272680364088131751L, (long)l));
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

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (c[n3] != null) {
            return n3;
        }
        Object object = b[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 14;
            case 1 -> 28;
            case 2 -> 49;
            case 3 -> 10;
            case 4 -> 23;
            case 5 -> 38;
            case 6 -> 50;
            case 7 -> 9;
            case 8 -> 11;
            case 9 -> 18;
            case 10 -> 42;
            case 11 -> 26;
            case 12 -> 3;
            case 13 -> 5;
            case 14 -> 39;
            case 15 -> 55;
            case 16 -> 59;
            case 17 -> 20;
            case 18 -> 43;
            case 19 -> 36;
            case 20 -> 29;
            case 21 -> 31;
            case 22 -> 41;
            case 23 -> 47;
            case 24 -> 54;
            case 25 -> 13;
            case 26 -> 6;
            case 27 -> 40;
            case 28 -> 48;
            case 29 -> 15;
            case 30 -> 62;
            case 31 -> 2;
            case 32 -> 63;
            case 33 -> 17;
            case 34 -> 12;
            case 35 -> 25;
            case 36 -> 61;
            case 37 -> 34;
            case 38 -> 44;
            case 39 -> 51;
            case 40 -> 30;
            case 41 -> 46;
            case 42 -> 52;
            case 43 -> 45;
            case 44 -> 56;
            case 45 -> 57;
            case 46 -> 22;
            case 47 -> 24;
            case 48 -> 8;
            case 49 -> 27;
            case 50 -> 0;
            case 51 -> 33;
            case 52 -> 32;
            case 53 -> 37;
            case 54 -> 19;
            case 55 -> 21;
            case 56 -> 53;
            case 57 -> 58;
            case 58 -> 60;
            case 59 -> 1;
            case 60 -> 7;
            case 61 -> 16;
            case 62 -> 4;
            default -> 35;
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
        Rusherhack$206.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "P'@!5hL=B}/|\\>\tl+tZ;S!.pO9\t\u03d7";
        objectArray[1] = "s$\u0006\u001d'|x+\u0017RL~l(";
        objectArray[2] = "x\u001a@wjrs\u0015Q8\u0007rs\bE";
        objectArray[3] = "\u0016\u0012mm5e\u001d\u001d|\"H}\u000e\u001auk";
        objectArray[4] = "+\u0019@[n\r7\u0003B\u0007t\u0019'\u0000\t\u0016p\u0011!\u0005S[}\b-EU\u0010r\u001c!\u0019\t'y\u0016 \u000eU6s\u00160\u000e_\u0001";
        objectArray[5] = " WPz\u001a(<MR&\u0000<,N\u00197\u0007/*\u000bU=\u00069ag^:\f\u0010.KV3\r/\rDD1";
        objectArray[6] = "I\u0002rX\u007f\u0014`;nB}Hz/~A6Y~'xDl\u0014{#mF6\u03e2)";
        objectArray[7] = "\u001dG\u0002c\u001fG4~\u001ey\u001d\u001b.j\u000ezV\n*b\b\u007f\fG/f\u001d}V\u03b1}";
        objectArray[8] = ".z\u001a\u001e\u0001|%u\u000bQ`r.~\u000f\u000b";
        objectArray[9] = "M\u001a\u0000<\tv\u0007\u0011\u0010\"h9vR\u0013>\u0006u\u001dU\u001b P\u0015L\u0011\u000e4\b~K\u0019\u0010bh";
        objectArray[10] = ")H\u00128C[&\u0000\u0002^{)F8>\u0015\u007f)\u0018@A4T\u0014&O\t$";
        objectArray[11] = "6\u0018c8\u0000A|\td3<\u0017\fYamR[g^is\u0004;6\u001a|g\\P1\u0012b1<";
        objectArray[12] = " ;pf\f\u0017{6p's\u0010poov4\u0000\u00192rw\u001f^d3ot\u001an#rvu\u0013\u0005$zh#sW)iod\n\f$i.\u001b";
        objectArray[13] = "Xpy\u0003k#W8iePT2\bXe+$\u0003/b[$l\u0013";
        objectArray[14] = "7eNu*p8-^\u0013\u01faN:\"G)0$=>Do[";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "(9n\n\u0000J'q~l\u013at%~gV\u001a\u001e\"bd\u0010";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$206.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$206.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$206.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$206.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$206.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$206.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$206.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$206.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$206.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$206.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$206.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$206.b(628216853801783L, 0L);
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
        Method method = Rusherhack$206.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$206.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$206.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = c[n];
                int n3 = string2.indexOf(8);
                clazz3 = Rusherhack$206.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$206.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$206.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$206.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$206.b(628216853801783L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$206.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$206.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$206.b(628216853801783L, 0L);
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
            if (c == '\u00e5' || c == 'Z' || c == '\u00fa' || c == 'C') {
                field = Rusherhack$206.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e5' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'Z' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00fa' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$206.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'H' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'B' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$206.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$206" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$206.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

