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

public final class Rusherhack$288
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$288 WHITELIST;
    private static final /* synthetic */ Rusherhack$288[] I;
    public static final /* enum */ Rusherhack$288 ALL;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public static Rusherhack$288 valueOf(String string) {
        long l = a ^ 0x5EFF9BB292F2L;
        return (Rusherhack$288)((Object)Rusherhack$288.a("I", Rusherhack$288.class, (Object)string, (long)-2147006899473606879L, (long)l));
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(-7938615117874048598L, -1681489144928370823L, MethodHandles.lookup().lookupClass()).a(121305724984301L);
        long l = a ^ 0x2D6ABDD1BE3BL;
        b = new Object[16];
        c = new String[16];
        Rusherhack$288.a();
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
        String string = "M\u00d6F1c\u001fm\u0081\u0010\u00f4\u00b1\u0088?\u001f\tF\u00ee\u001e\u00dfX\u001e5aYI";
        int n2 = "M\u00d6F1c\u001fm\u0081\u0010\u00f4\u00b1\u0088?\u001f\tF\u00ee\u001e\u00dfX\u001e5aYI".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$288.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                ALL = new Rusherhack$288();
                WHITELIST = new Rusherhack$288();
                I = Rusherhack$288.method49();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    private static /* synthetic */ Rusherhack$288[] method49() {
        long l = a ^ 0x61FDA087E70CL;
        Rusherhack$288[] enum_D62B59Array = new Rusherhack$288[2];
        enum_D62B59Array[3 & 4] = ALL;
        enum_D62B59Array[2 ^ 3] = WHITELIST;
        return enum_D62B59Array;
    }

    private Rusherhack$288() {
        int n2 = n;
        Rusherhack$288 enum_D62B59 = this;
    }

    public static Rusherhack$288[] values() {
        long l = a ^ 0x76D186E4D6E9L;
        return (Rusherhack$288[])I.clone();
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
            case 0 -> 52;
            case 1 -> 32;
            case 2 -> 40;
            case 3 -> 17;
            case 4 -> 14;
            case 5 -> 29;
            case 6 -> 28;
            case 7 -> 34;
            case 8 -> 47;
            case 9 -> 6;
            case 10 -> 33;
            case 11 -> 43;
            case 12 -> 19;
            case 13 -> 26;
            case 14 -> 24;
            case 15 -> 51;
            case 16 -> 1;
            case 17 -> 59;
            case 18 -> 2;
            case 19 -> 56;
            case 20 -> 35;
            case 21 -> 63;
            case 22 -> 5;
            case 23 -> 3;
            case 24 -> 0;
            case 25 -> 41;
            case 26 -> 18;
            case 27 -> 30;
            case 28 -> 9;
            case 29 -> 22;
            case 30 -> 61;
            case 31 -> 23;
            case 32 -> 45;
            case 33 -> 10;
            case 34 -> 39;
            case 35 -> 12;
            case 36 -> 25;
            case 37 -> 15;
            case 38 -> 57;
            case 39 -> 58;
            case 40 -> 7;
            case 41 -> 54;
            case 42 -> 20;
            case 43 -> 55;
            case 44 -> 4;
            case 45 -> 37;
            case 46 -> 8;
            case 47 -> 50;
            case 48 -> 27;
            case 49 -> 44;
            case 50 -> 49;
            case 51 -> 31;
            case 52 -> 46;
            case 53 -> 11;
            case 54 -> 38;
            case 55 -> 60;
            case 56 -> 62;
            case 57 -> 53;
            case 58 -> 36;
            case 59 -> 21;
            case 60 -> 16;
            case 61 -> 13;
            case 62 -> 48;
            default -> 42;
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
        Rusherhack$288.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "?xy\u0011\u0003\u0018#b{M\u0019\f3a0\\\u001d\u00045dj\u0011\u0018\u0000 f0Y";
        objectArray[1] = "!>U\u0005i9\b\u0007I\u001fke\u0012\u0013Y\u001c t\u0016\u001b_\u0019z9\u0013\u001fJ\u001b qA";
        objectArray[2] = "\u0002\u001d ,o7\u001e\u0007\"pu#\u000e\u0004iar0\bA$mp/\f\u0001#,m0\u0002\f\"qn+\u0003\biAr/\u0000\u000e)fM0\u0002\f\"qn+\u0003\b\u0014ks)";
        objectArray[3] = "^TWD\u000b1U[F\u000bv)F\\OB";
        objectArray[4] = "x1n\u0017\bSd+lK\u0012Gt('Z\u0016Or-}\u0017\u001bV~mo\\\u001bRb1l\u0017\u0019Iz.hW\u001e\bv1n\u0017*Jv:lK(Cq&{\\\u0014Er";
        objectArray[5] = "._=E\u001cH\u0007f!_\u001e\u0014\u001dr1\\U\u0005\u0019z7Y\u000fH\u001c~\"[U\u0000N";
        objectArray[6] = "\b~(\ts\u001b\u0003q9F\u0018\u0019\u0017r";
        objectArray[7] = "#uHfO\u0003(zY)\"\u0003(gM";
        objectArray[8] = "Y7H\"4\rR8YmU\u0003Y3]7";
        objectArray[9] = "\u001by\u001b~\u001d=Dv\u00103'*Nx\u0001a`:'!\u001eaNjBf\u0017aWT\u001dv\u0011`J0D}\u001ag'hB{\u000e6N7MpC\f";
        objectArray[10] = "P7\u000e\u0004Y\u0002Wc\u0016vr:\u0000?\u0002\u001fR\u0006K/\f\n";
        objectArray[11] = "+ 0@Td,t(2w\u0018\u0004I)[L.*q.\u000fT";
        objectArray[12] = "V`#*5CQ4;X\u04ca{\u0006h/1>GMx!$_";
        objectArray[13] = "Q\u0007\u0015.]\u0018VS\r\\h`{2*\u0018v{fn\f5ERPV\u000ba]";
        objectArray[14] = "l7dTay9rrJ\u0010(UveX|i1/nS{\u0004o&bY}`6-i^\u0010";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "\u0011RiTynQD(F\u001f%+\u0015;VsdOL0]t\t\u0011E<WrmHN7P\u001f";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$288.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$288.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$288.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$288.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$288.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$288.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$288.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$288.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$288.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$288.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$288.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$288.b(566491931862805L, 0L);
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
        Method method = Rusherhack$288.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$288.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$288.a(l, l2);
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
                clazz3 = Rusherhack$288.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$288.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$288.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$288.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$288.b(566491931862805L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$288.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$288.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$288.b(566491931862805L, 0L);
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
            if (c == '\u00c4' || c == '\u00d8' || c == 'q' || c == 'R') {
                field = Rusherhack$288.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c4' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d8' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'q' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$288.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c7' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'I' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$288.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$288" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$288.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

