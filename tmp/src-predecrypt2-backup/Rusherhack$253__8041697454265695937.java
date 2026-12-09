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

public final class Rusherhack$253
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$253 INFINITE;
    public static final /* enum */ Rusherhack$253 NORMAL;
    private static final /* synthetic */ Rusherhack$253[] invoke125;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    private Rusherhack$253() {
        int n2 = n;
        Rusherhack$253 enum_A8B4FB = this;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(3967934162215175116L, 7246283589364696908L, MethodHandles.lookup().lookupClass()).a(107141170478821L);
        long l = a ^ 0x73B5685213DFL;
        b = new Object[16];
        c = new String[16];
        Rusherhack$253.a();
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
        String string = "1o`8\u00a4V\u008ck\u0010-\u00a2)\u0000\u009bfF6\u00f4\u00fc\u00adt\u000e/\u0019\u0098";
        int n2 = "1o`8\u00a4V\u008ck\u0010-\u00a2)\u0000\u009bfF6\u00f4\u00fc\u00adt\u000e/\u0019\u0098".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$253.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                NORMAL = new Rusherhack$253();
                INFINITE = new Rusherhack$253();
                invoke125 = Rusherhack$253.string29();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    public static Rusherhack$253[] values() {
        long l = a ^ 0x4CBAAFFE529AL;
        return (Rusherhack$253[])invoke125.clone();
    }

    public static Rusherhack$253 valueOf(String string) {
        long l = a ^ 0x450A1CF6AE99L;
        return (Rusherhack$253)((Object)Rusherhack$253.a("N", Rusherhack$253.class, (Object)string, (long)172242011293969949L, (long)l));
    }

    private static /* synthetic */ Rusherhack$253[] string29() {
        long l = a ^ 0x18D750F1CA74L;
        Rusherhack$253[] enum_A8B4FBArray = new Rusherhack$253[2];
        enum_A8B4FBArray[5 >> 3] = NORMAL;
        enum_A8B4FBArray[2 ^ 3] = INFINITE;
        return enum_A8B4FBArray;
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
            case 0 -> 35;
            case 1 -> 61;
            case 2 -> 51;
            case 3 -> 17;
            case 4 -> 54;
            case 5 -> 37;
            case 6 -> 50;
            case 7 -> 22;
            case 8 -> 44;
            case 9 -> 21;
            case 10 -> 23;
            case 11 -> 3;
            case 12 -> 6;
            case 13 -> 27;
            case 14 -> 58;
            case 15 -> 7;
            case 16 -> 29;
            case 17 -> 12;
            case 18 -> 53;
            case 19 -> 5;
            case 20 -> 49;
            case 21 -> 24;
            case 22 -> 48;
            case 23 -> 1;
            case 24 -> 16;
            case 25 -> 28;
            case 26 -> 18;
            case 27 -> 33;
            case 28 -> 45;
            case 29 -> 36;
            case 30 -> 26;
            case 31 -> 11;
            case 32 -> 19;
            case 33 -> 41;
            case 34 -> 63;
            case 35 -> 56;
            case 36 -> 57;
            case 37 -> 38;
            case 38 -> 40;
            case 39 -> 42;
            case 40 -> 4;
            case 41 -> 47;
            case 42 -> 55;
            case 43 -> 30;
            case 44 -> 43;
            case 45 -> 32;
            case 46 -> 34;
            case 47 -> 13;
            case 48 -> 52;
            case 49 -> 2;
            case 50 -> 14;
            case 51 -> 9;
            case 52 -> 60;
            case 53 -> 0;
            case 54 -> 62;
            case 55 -> 25;
            case 56 -> 59;
            case 57 -> 20;
            case 58 -> 10;
            case 59 -> 39;
            case 60 -> 15;
            case 61 -> 8;
            case 62 -> 46;
            default -> 31;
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
        Rusherhack$253.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "G\u001ex\u0013T:L\u0011i\\?8X\u0012";
        objectArray[1] = "\u001a#n15}\u0011,\u007f~X}\u00111k";
        objectArray[2] = "t2QD+u\u007f=@\u000bVml:IB";
        objectArray[3] = "c T=\bY\u007f:Va\u0012Mo9\u001dp\u0016Ei<G=\u0013A|>\u001d\u0190";
        objectArray[4] = "N0\u001e53Eg\t\u0002/1\u0019}\u001d\u0012,z\by\u0015\u0014) E|\u0011\u0001+z\u01e8.";
        objectArray[5] = "\u0004k-J7)-R1P5u7F!S~d3N'V$)6J2T~\u0184d";
        objectArray[6] = "\u001d\u0019\u0006'\u0011P\u0001\u0003\u0004{\u000bD\u0011\u0000Oj\u000fL\u0017\u0005\u0015'\u0002U\u001bE\u0014}\nI\u0001E\u000ek\t@\u0011\u001f\u0012'3I\u0013\u0012\u0004{.@\u0001\u0018\u0000n\u0006";
        objectArray[7] = "7wl\u0007\"\u0016+mn[8\u0002;n%J<\n=k\u007f\u00071\u00131+~@~\u00141koF'M\u000fleM?\u0014\u001bje]5\r,MjG4\u000f=wIH#\u0006";
        objectArray[8] = "o\n*=\\ud\u0005;r={o\u000e?(";
        objectArray[9] = "B\u000f\u00071>6\u001a\u0004\u00116\u0002\u0002?,8@FDB\u000f\u00071>6\u001a\u0004\u00116";
        objectArray[10] = "\u0013\r.\u007f\u00152K\u00068x)\u0001o:\u0015\u0001h\u001cdtn>Sx\u0015\u000665E\u007f";
        objectArray[11] = "J\tK-z\u0018Y\n\u000bJ?\fB\u0017\u001b\r/eW\u0012J1;\u0000\u001d\u0007\u000eJx\nL\u000f\u0018z/ZK\u0013v&\"XAQ\u000b5!\u0018&";
        objectArray[12] = "\u001eGif yFL\u007fa\u001c\u0182$\u0005k/b5OEv5r\u000b";
        objectArray[13] = "1}nVDOivxQx\u0539\u000b?l\u001f\u0006\u0003`\u007fq\u0005\u0016";
        objectArray[14] = "d ('u\u001fh5.zN\u0003Xw,t+Ah |s7/a!){ \u001f6q.gN";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "\u0014<uX6cW/tNJ,)j{X/n\u0019=+_3\u0000\u0010<~W$0GlyKJ";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$253.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$253.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$253.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$253.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$253.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$253.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$253.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$253.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$253.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$253.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$253.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$253.b(594664501314607L, 0L);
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
        Method method = Rusherhack$253.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$253.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$253.a(l, l2);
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
                clazz3 = Rusherhack$253.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$253.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$253.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$253.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$253.b(594664501314607L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$253.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$253.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$253.b(594664501314607L, 0L);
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
            if (c == '\u00e9' || c == '\u00cb' || c == '\u00c6' || c == '\u00e8') {
                field = Rusherhack$253.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e9' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00cb' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c6' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$253.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'r' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'N' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$253.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$253" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$253.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

