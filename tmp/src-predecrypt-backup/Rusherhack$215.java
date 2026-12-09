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

public final class Rusherhack$215
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$215 CUSTOM;
    public static final /* enum */ Rusherhack$215 LONG;
    public static final /* enum */ Rusherhack$215 LOGO;
    private static final /* synthetic */ Rusherhack$215[] field188;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    private static /* synthetic */ Rusherhack$215[] field50() {
        long l = a ^ 0x6EB574BBC1FEL;
        Rusherhack$215[] enum_6A8984Array = new Rusherhack$215[3];
        enum_6A8984Array[3 >> 2] = LOGO;
        enum_6A8984Array[5 >> 2] = LONG;
        enum_6A8984Array[2] = CUSTOM;
        return enum_6A8984Array;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(-1690030638978592806L, -7020432017297206652L, MethodHandles.lookup().lookupClass()).a(111864146956510L);
        long l = a ^ 0x6E67F63BA9DCL;
        b = new Object[17];
        c = new String[17];
        Rusherhack$215.a();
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
        String[] stringArray = new String[3];
        int n = 0;
        String string = "\u00f0\u00bb\u00f3\u00d7\u0087\u0012\u0097\u0016\bc'\u00e6FJ\u00b8\u00e3\u0094\b\u00d1\u00daD*\u00d3\u001a7\u0000";
        int n2 = "\u00f0\u00bb\u00f3\u00d7\u0087\u0012\u0097\u0016\bc'\u00e6FJ\u00b8\u00e3\u0094\b\u00d1\u00daD*\u00d3\u001a7\u0000".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$215.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                LOGO = new Rusherhack$215();
                LONG = new Rusherhack$215();
                CUSTOM = new Rusherhack$215();
                field188 = Rusherhack$215.field50();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    public static Rusherhack$215[] values() {
        long l = a ^ 0x1E43A67AC908L;
        return (Rusherhack$215[])field188.clone();
    }

    public static Rusherhack$215 valueOf(String string) {
        long l = a ^ 0x60696F49E01CL;
        return (Rusherhack$215)((Object)Rusherhack$215.a("\u00ee", Rusherhack$215.class, (Object)string, (long)8061522097091836750L, (long)l));
    }

    private Rusherhack$215() {
        int n2 = n;
        Rusherhack$215 enum_6A8984 = this;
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
            case 0 -> 17;
            case 1 -> 27;
            case 2 -> 43;
            case 3 -> 26;
            case 4 -> 34;
            case 5 -> 61;
            case 6 -> 60;
            case 7 -> 30;
            case 8 -> 56;
            case 9 -> 52;
            case 10 -> 24;
            case 11 -> 50;
            case 12 -> 16;
            case 13 -> 49;
            case 14 -> 25;
            case 15 -> 11;
            case 16 -> 14;
            case 17 -> 7;
            case 18 -> 20;
            case 19 -> 47;
            case 20 -> 19;
            case 21 -> 9;
            case 22 -> 35;
            case 23 -> 2;
            case 24 -> 32;
            case 25 -> 10;
            case 26 -> 33;
            case 27 -> 42;
            case 28 -> 29;
            case 29 -> 0;
            case 30 -> 57;
            case 31 -> 63;
            case 32 -> 48;
            case 33 -> 36;
            case 34 -> 44;
            case 35 -> 46;
            case 36 -> 62;
            case 37 -> 39;
            case 38 -> 31;
            case 39 -> 21;
            case 40 -> 37;
            case 41 -> 4;
            case 42 -> 41;
            case 43 -> 38;
            case 44 -> 6;
            case 45 -> 18;
            case 46 -> 1;
            case 47 -> 58;
            case 48 -> 28;
            case 49 -> 40;
            case 50 -> 55;
            case 51 -> 5;
            case 52 -> 15;
            case 53 -> 45;
            case 54 -> 13;
            case 55 -> 12;
            case 56 -> 59;
            case 57 -> 3;
            case 58 -> 53;
            case 59 -> 22;
            case 60 -> 23;
            case 61 -> 51;
            case 62 -> 54;
            default -> 8;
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
        Rusherhack$215.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "~x6VW\u0011bb4\nM\u0005ra\u007f\u001bI\rtd%VL\taf\u007f\u024c";
        objectArray[1] = "\u0002`\u0005N\u007f1+Y\u0019T}m1M\tW6|5E\u000fRl10A\u001aP6\u022bb";
        objectArray[2] = "i7|7bQu-~kxEe.5z|Mc+o7yIv)5\u03b0";
        objectArray[3] = "m\u0015&J#hf\u001a7\u0005^pu\u001d>L";
        objectArray[4] = "s\u0011\u001dG{so\u000b\u001f\u001bag\u007f\bT\nftyM\u0019\u0006dk}\r\u001eGht{\u0016\u0017\fgr20\u000e\u001b`h{ \u001b\u0019}sn\u0006";
        objectArray[5] = ";8bZ,P07s\u0015GR$4";
        objectArray[6] = "\nl|M`,\u0001cm\u0002\r,\u0001~y";
        objectArray[7] = "UP?3U/|i#)Wsf}3*\u001cbbu5/F/gq -\u001c\u02355";
        objectArray[8] = "y\u0002$ut\u0016r\r5:\u0015\u0018y\u00061`";
        objectArray[9] = "H\u001aYHk#\u0010JO,\u00b0\u001aH\u0019[M2t\u000fNVUW";
        objectArray[10] = "F\u007f\u001ad9S\u001e/\f\u0000A-4\u0007q=:\u0001\u001f|Hej\u0017";
        objectArray[11] = "\u0015SHr\u001ayGW\r*`o.\u0003O3\u0000$Q@\u001f2\u0012C\u0014\u0007\t+\u0007<WW\b9`";
        objectArray[12] = "=1S\u0003|?;k\u0002\u0012\u0003yhiG\u0015Di\u00011V\u001adzz1\u0000\u0001}\u0007;3B\u0018dxxcC\n\u0003;=dA\u0007;=g5Px";
        objectArray[13] = "LB-C>m\u0014\u0012;'I\t*!\u0001b\u0002iN\u0016\"\u001b;1\u001e\u0000";
        objectArray[14] = "\\Ms\u0003\u001bs\u0004\u001deg\u01fdJ\\Nq\u0006B$\u001b\u0019|\u001e";
        objectArray[15] = "\br+\u0001XcP\"=e \u001ds\u0002@X[1Qqy\u0000\u000b'";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "<A@ht\u007fb\u0006Cx\u0019\u0018\u0006ADyy\"y\u0002\u0014xkE<E\u0002a~:\u007f\u0015\u0003s\u0019";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$215.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$215.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$215.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$215.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$215.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$215.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$215.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$215.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$215.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$215.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$215.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$215.b(616960178599178L, 0L);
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
        Method method = Rusherhack$215.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$215.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$215.a(l, l2);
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
                clazz3 = Rusherhack$215.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$215.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$215.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$215.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$215.b(616960178599178L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$215.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$215.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$215.b(616960178599178L, 0L);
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
            if (c == '\u00fa' || c == 'H' || c == '\u00fc' || c == 'e') {
                field = Rusherhack$215.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fa' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'H' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00fc' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$215.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e9' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ee' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$215.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$215" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$215.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

