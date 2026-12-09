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

public final class Rusherhack$251
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$251 WHITELIST;
    private static final /* synthetic */ Rusherhack$251[] field621;
    public static final /* enum */ Rusherhack$251 BLACKLIST;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    private static /* synthetic */ Rusherhack$251[] field376() {
        long l = a ^ 0x3A12CCA14B8L;
        Rusherhack$251[] enum_A1CC37Array = new Rusherhack$251[2];
        enum_A1CC37Array[3 & 4] = BLACKLIST;
        enum_A1CC37Array[2 ^ 3] = WHITELIST;
        return enum_A1CC37Array;
    }

    public static Rusherhack$251[] values() {
        long l = a ^ 0x2BE7486AFB83L;
        return (Rusherhack$251[])field621.clone();
    }

    public static Rusherhack$251 valueOf(String string) {
        long l = a ^ 0x7F05605898CDL;
        return (Rusherhack$251)((Object)Rusherhack$251.a("S", Rusherhack$251.class, (Object)string, (long)-7393265058018412219L, (long)l));
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(-3808635502167165195L, -8078802995390838061L, MethodHandles.lookup().lookupClass()).a(218864772613418L);
        long l = a ^ 0x763D1ABE59CEL;
        b = new Object[16];
        c = new String[16];
        Rusherhack$251.a();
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
        String string = "\u008b#\u00c9Kyt>\u008f\u00f4H\u00a2\u00b6\u0002\u0081\u001f\u00f9\u0010\u00f2!\\)\u00df\u0084\u0001\u000b\u00a7\u00eb\u008c3\u0003\u0091\u00c3\u008c";
        int n2 = "\u008b#\u00c9Kyt>\u008f\u00f4H\u00a2\u00b6\u0002\u0081\u001f\u00f9\u0010\u00f2!\\)\u00df\u0084\u0001\u000b\u00a7\u00eb\u008c3\u0003\u0091\u00c3\u008c".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$251.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                BLACKLIST = new Rusherhack$251();
                WHITELIST = new Rusherhack$251();
                field621 = Rusherhack$251.field376();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    private Rusherhack$251() {
        int n2 = n;
        Rusherhack$251 enum_A1CC37 = this;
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
            case 0 -> 62;
            case 1 -> 23;
            case 2 -> 56;
            case 3 -> 37;
            case 4 -> 58;
            case 5 -> 2;
            case 6 -> 19;
            case 7 -> 35;
            case 8 -> 16;
            case 9 -> 39;
            case 10 -> 7;
            case 11 -> 46;
            case 12 -> 4;
            case 13 -> 22;
            case 14 -> 50;
            case 15 -> 25;
            case 16 -> 40;
            case 17 -> 36;
            case 18 -> 60;
            case 19 -> 31;
            case 20 -> 8;
            case 21 -> 44;
            case 22 -> 42;
            case 23 -> 59;
            case 24 -> 28;
            case 25 -> 38;
            case 26 -> 21;
            case 27 -> 24;
            case 28 -> 41;
            case 29 -> 26;
            case 30 -> 20;
            case 31 -> 47;
            case 32 -> 61;
            case 33 -> 33;
            case 34 -> 3;
            case 35 -> 13;
            case 36 -> 17;
            case 37 -> 30;
            case 38 -> 29;
            case 39 -> 53;
            case 40 -> 6;
            case 41 -> 15;
            case 42 -> 51;
            case 43 -> 48;
            case 44 -> 32;
            case 45 -> 63;
            case 46 -> 54;
            case 47 -> 49;
            case 48 -> 18;
            case 49 -> 14;
            case 50 -> 5;
            case 51 -> 43;
            case 52 -> 52;
            case 53 -> 34;
            case 54 -> 55;
            case 55 -> 12;
            case 56 -> 45;
            case 57 -> 0;
            case 58 -> 10;
            case 59 -> 1;
            case 60 -> 11;
            case 61 -> 9;
            case 62 -> 27;
            default -> 57;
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
        Rusherhack$251.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "E+$b\u0004hY1&>\u001e|I2m/\u001atO77b\u001fpZ5m\u0407";
        objectArray[1] = "\r\u0007PK8P$>LQ:\f>*\\Rq\u001d:\"ZW+P?&OUq\u0435m";
        objectArray[2] = "K\u0012,Bw\u001a@\u001d=\r\u001c\u0018T\u001e";
        objectArray[3] = ">n\nz\u0012)5a\u001b5\u007f)5|\u000f";
        objectArray[4] = "Xj\u001cWQmSe\r\u0018,u@b\u0004Q";
        objectArray[5] = "/,!io\u001836#5u\f#5h$q\u0004%02i|\u001d)p3.3\u001a)0\"(jC#1(3x\u00154p\u0005(s\u0019%&2\u0006~\u0019)1(";
        objectArray[6] = "?HO VN#RM|LZ3Q\u0006mKI5\u0014]zMW#\u0014~kVH9UF";
        objectArray[7] = "Cv&>$&jO:$&zp[*'mktS,\"7&qW9 m\u0443#";
        objectArray[8] = "@)D;m9K&Ut\f7@-Q.";
        objectArray[9] = "|UqmP1`ZrUy\u0017Y I\u0011r\bLkfkHks\tzdK";
        objectArray[10] = "A#&,\u001dA],%\u0014!clA\u0010P?xq\u001d1*\u0005\u001bN\u007f-%\u0006";
        objectArray[11] = "X\u0016pGOR\bGx\u001f7W\b\u001d<\u0010pGaC,\u0002FJ\u0003\u001c!\u0016W)Z\u0016{\u0004RQ\n\u0017=\u00187\u0010\u000eH{\u0005L@_@#}";
        objectArray[12] = "|\u001f3'WE\u007fN4 (\u0018@\u001f?fQQ8O> M4{Kj%ML+J,9(";
        objectArray[13] = "kDWc\t\u0004wKT[\u03daf:\u0011\u00161\u0004\b`A@fj";
        objectArray[14] = "=5Jl u!:IT\u0522\u0017l`\u000b>-y60]i";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "L\u0016G;9x\u0015\u0016\u001d>_,pBCg&e\b\u0012B!:\u0000K\u0016\u0016$:x\u001b\u0017P8_";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$251.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$251.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$251.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$251.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$251.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$251.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$251.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$251.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$251.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$251.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$251.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$251.b(586471989256919L, 0L);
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
        Method method = Rusherhack$251.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$251.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$251.a(l, l2);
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
                clazz3 = Rusherhack$251.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$251.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$251.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$251.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$251.b(586471989256919L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$251.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$251.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$251.b(586471989256919L, 0L);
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
            if (c == '\u00c8' || c == '\u00e0' || c == 'J' || c == 'Q') {
                field = Rusherhack$251.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c8' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e0' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'J' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$251.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e9' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'S' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$251.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$251" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$251.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

