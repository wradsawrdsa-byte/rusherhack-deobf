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

public final class Rusherhack$218
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$218 THREE_DIMENSIONAL;
    private static final /* synthetic */ Rusherhack$218[] field479;
    public static final /* enum */ Rusherhack$218 TWO_DIMENSIONAL;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    private static /* synthetic */ Rusherhack$218[] field465() {
        long l = a ^ 0x7BD704C8C3D2L;
        Rusherhack$218[] enum_742A29Array = new Rusherhack$218[2];
        enum_742A29Array[5 >> 3] = THREE_DIMENSIONAL;
        enum_742A29Array[5 >> 2] = TWO_DIMENSIONAL;
        return enum_742A29Array;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(-5161216842182160075L, 1394568582954583669L, MethodHandles.lookup().lookupClass()).a(213253976321215L);
        long l = a ^ 0x6C842C39FEDFL;
        b = new Object[16];
        c = new String[16];
        Rusherhack$218.a();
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
        String string = "&\u00d6\u000ez\u00bdt+\u00e7\u00b8'F\u00db\u00c5m\u00b2\u00f1\u0018\u00ec\u0016\u00cb\u00f0j\u00cf\u00ac\u00d5A\u00b8\b\u00a9;@\u00b6\u00ccp\u00cd\u00bc\u00aaV\u00cc\u0010\u00fd";
        int n2 = "&\u00d6\u000ez\u00bdt+\u00e7\u00b8'F\u00db\u00c5m\u00b2\u00f1\u0018\u00ec\u0016\u00cb\u00f0j\u00cf\u00ac\u00d5A\u00b8\b\u00a9;@\u00b6\u00ccp\u00cd\u00bc\u00aaV\u00cc\u0010\u00fd".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$218.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                THREE_DIMENSIONAL = new Rusherhack$218();
                TWO_DIMENSIONAL = new Rusherhack$218();
                field479 = Rusherhack$218.field465();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    public static Rusherhack$218 valueOf(String string) {
        long l = a ^ 0x5EB37C531EC6L;
        return (Rusherhack$218)((Object)Rusherhack$218.a("\u00c4", Rusherhack$218.class, (Object)string, (long)-355689578164210319L, (long)l));
    }

    private Rusherhack$218() {
        int n2 = n;
        Rusherhack$218 enum_742A29 = this;
    }

    public static Rusherhack$218[] values() {
        long l = a ^ 0x4B8279389E68L;
        return (Rusherhack$218[])field479.clone();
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
            case 0 -> 24;
            case 1 -> 46;
            case 2 -> 44;
            case 3 -> 29;
            case 4 -> 27;
            case 5 -> 50;
            case 6 -> 62;
            case 7 -> 41;
            case 8 -> 52;
            case 9 -> 37;
            case 10 -> 18;
            case 11 -> 36;
            case 12 -> 14;
            case 13 -> 31;
            case 14 -> 4;
            case 15 -> 16;
            case 16 -> 45;
            case 17 -> 1;
            case 18 -> 7;
            case 19 -> 55;
            case 20 -> 30;
            case 21 -> 34;
            case 22 -> 35;
            case 23 -> 51;
            case 24 -> 40;
            case 25 -> 26;
            case 26 -> 8;
            case 27 -> 58;
            case 28 -> 49;
            case 29 -> 25;
            case 30 -> 32;
            case 31 -> 15;
            case 32 -> 59;
            case 33 -> 33;
            case 34 -> 5;
            case 35 -> 57;
            case 36 -> 47;
            case 37 -> 11;
            case 38 -> 28;
            case 39 -> 12;
            case 40 -> 61;
            case 41 -> 54;
            case 42 -> 19;
            case 43 -> 13;
            case 44 -> 53;
            case 45 -> 23;
            case 46 -> 21;
            case 47 -> 38;
            case 48 -> 39;
            case 49 -> 43;
            case 50 -> 48;
            case 51 -> 56;
            case 52 -> 9;
            case 53 -> 2;
            case 54 -> 42;
            case 55 -> 0;
            case 56 -> 3;
            case 57 -> 17;
            case 58 -> 22;
            case 59 -> 63;
            case 60 -> 60;
            case 61 -> 20;
            case 62 -> 6;
            default -> 10;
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
        Rusherhack$218.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "h\u0001V{sKt\u001bT'i_d\u0018\u001f6nLb]S<oZ)1X;esf\u001dP2dLE\u0012B0";
        objectArray[1] = "'Y'\u0014e=,V6[\u0018%?Q?\u0012";
        objectArray[2] = "h'\u0004noLt=\u00062uXd>M#qPb;\u0017n\u03d9";
        objectArray[3] = "t\u0015[\u0018-'h\u000fYD73x\f\u0012U3;~\tH\u00186?k\u000b\u0012\u0247";
        objectArray[4] = "|v0!\u0012\u001dUO,;\u0010AO[<8[PKS:=\u0001\u001dNW/?[\u0242\u001c";
        objectArray[5] = "Ci\u0012p90Hf\u0003?R2\\e";
        objectArray[6] = "NmqrR\u0010Eb`=?\u0010E\u007ft";
        objectArray[7] = "\u001fs\u0011%-]6J\r?/\u0001,^\u001d<d\u0010(V\u001b9>]-R\u000e;d\u0202\u007f";
        objectArray[8] = "6\u0012\u0013CfB=\u001d\u0002\f\u0007L6\u0016\u0006V";
        objectArray[9] = "M\u0018`COR\u0007\u001f;\fun7&\u0017p\"~69\u0017{.s0:\u0013yu\b\u0013F$\u0007\u0015B\u0014\u001dk";
        objectArray[10] = "QrUTkF\u001bu\u000e\u001bQ\u0471k+WQ \u001e\u0007l\u0005S3";
        objectArray[11] = "Fpg\u0003\u001b\u0014AgrxM*D8 A\u0013K\r{#Ba\u0013L6&\n\u0000Z\u000f5%x";
        objectArray[12] = "5T\"\u001c\u0000NoS8\u0005\u007fKgV#\u00158[\u000e\u000e`\u0004\u0006\u000e>]<\u0000D57\u0003aA\rT~@bB\u007f\u000ehN:\u0007\u0004ToT#x";
        objectArray[13] = "-^Mle\u0011gY\u0016#_-H} ^\u001e4Z|,S\u00187^~w(;Ki\u0000\u0017b<\u0010&";
        objectArray[14] = "V\u001d\u001d*1S\u0007\u0019\\=\f\u02del\u001c\u0016\u007f5@\rUU|62U\u0014\u0018y~S\u001cW\u001bz\f";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "\u007f\u0015?\t\u0014w5\u0012dF.\u0456EL=\f_/)\u000bo\u000eL\u0017";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$218.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$218.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$218.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$218.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$218.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$218.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$218.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$218.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$218.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$218.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$218.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$218.b(611334659094098L, 0L);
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
        Method method = Rusherhack$218.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$218.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$218.a(l, l2);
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
                clazz3 = Rusherhack$218.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$218.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$218.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$218.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$218.b(611334659094098L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$218.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$218.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$218.b(611334659094098L, 0L);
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
            if (c == '\u00e2' || c == 'U' || c == '\u00ed' || c == 'E') {
                field = Rusherhack$218.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e2' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'U' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ed' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$218.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'Y' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$218.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$218" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$218.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

