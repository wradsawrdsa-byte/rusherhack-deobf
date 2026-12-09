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

public final class Rusherhack$272
/* [decompilation] original superclass was java.lang.Enum */ {
    private static final /* synthetic */ Rusherhack$272[] invoke130;
    public static final /* enum */ Rusherhack$272 SEQUENTIAL;
    public static final /* enum */ Rusherhack$272 VANILLA;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    private static /* synthetic */ Rusherhack$272[] field126() {
        long l = a ^ 0x1A5EC83F801DL;
        Rusherhack$272[] enum_C1E452Array = new Rusherhack$272[2];
        enum_C1E452Array[3 ^ 3] = VANILLA;
        enum_C1E452Array[3 >> 1] = SEQUENTIAL;
        return enum_C1E452Array;
    }

    public static Rusherhack$272[] values() {
        long l = a ^ 0x126ED558E14EL;
        return (Rusherhack$272[])invoke130.clone();
    }

    public static Rusherhack$272 valueOf(String string) {
        long l = a ^ 0xA831A4CCE5CL;
        return (Rusherhack$272)((Object)Rusherhack$272.a("\u00f4", Rusherhack$272.class, (Object)string, (long)-5067083055736113248L, (long)l));
    }

    private Rusherhack$272() {
        int n2 = n;
        Rusherhack$272 enum_C1E452 = this;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(7418033370966865452L, -2713118487263333567L, MethodHandles.lookup().lookupClass()).a(224281784825279L);
        long l = a ^ 0x10793E813A5FL;
        b = new Object[16];
        c = new String[16];
        Rusherhack$272.a();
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
        String string = "\u00b2\u00c3'.(\u009f\tf\u00f5\u00f5k\u008a\u0019A\u0099\u0005\b\u00a1\u001f^\u00bfx:L/";
        int n2 = "\u00b2\u00c3'.(\u009f\tf\u00f5\u00f5k\u008a\u0019A\u0099\u0005\b\u00a1\u001f^\u00bfx:L/".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$272.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                VANILLA = new Rusherhack$272();
                SEQUENTIAL = new Rusherhack$272();
                invoke130 = Rusherhack$272.field126();
                break;
            }
            n3 = string.charAt(n4);
        }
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
            case 0 -> 27;
            case 1 -> 10;
            case 2 -> 13;
            case 3 -> 48;
            case 4 -> 1;
            case 5 -> 41;
            case 6 -> 39;
            case 7 -> 24;
            case 8 -> 62;
            case 9 -> 57;
            case 10 -> 50;
            case 11 -> 34;
            case 12 -> 12;
            case 13 -> 14;
            case 14 -> 5;
            case 15 -> 15;
            case 16 -> 58;
            case 17 -> 8;
            case 18 -> 43;
            case 19 -> 3;
            case 20 -> 53;
            case 21 -> 11;
            case 22 -> 31;
            case 23 -> 26;
            case 24 -> 33;
            case 25 -> 6;
            case 26 -> 19;
            case 27 -> 42;
            case 28 -> 0;
            case 29 -> 28;
            case 30 -> 60;
            case 31 -> 35;
            case 32 -> 36;
            case 33 -> 29;
            case 34 -> 21;
            case 35 -> 23;
            case 36 -> 17;
            case 37 -> 30;
            case 38 -> 7;
            case 39 -> 9;
            case 40 -> 4;
            case 41 -> 46;
            case 42 -> 16;
            case 43 -> 32;
            case 44 -> 18;
            case 45 -> 20;
            case 46 -> 61;
            case 47 -> 63;
            case 48 -> 55;
            case 49 -> 56;
            case 50 -> 45;
            case 51 -> 2;
            case 52 -> 40;
            case 53 -> 47;
            case 54 -> 59;
            case 55 -> 44;
            case 56 -> 37;
            case 57 -> 22;
            case 58 -> 52;
            case 59 -> 54;
            case 60 -> 51;
            case 61 -> 38;
            case 62 -> 49;
            default -> 25;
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
        Rusherhack$272.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "0\\%gZs,F';@g<El*Do:@6gAk/Bl\u04ec";
        objectArray[1] = "SP3qw\u0006zi/kuZ`}?h>Kdu9md\u0006aq,o>\u048d3";
        objectArray[2] = "\u007f\u0006s*\rCt\tbefA`\n";
        objectArray[3] = "q;!\u000bW\u001az40D:\u001az)$";
        objectArray[4] = "@sSH`\u001dK|B\u0007\u001d\u0005X{KN";
        objectArray[5] = "R5P|2GN/R (S^,\u00191/@XiT=-_\\)S|%J^\"G&)]S4\u0019\u0016)AM&C1(wE$R\"4[R)";
        objectArray[6] = "]\u001c\\0C\u0018A\u0006^lY\fQ\u0005\u0015}]\u0004W\u0000O0P\u001d[@NjX\u0001A@T|[\bQ\u001aH0a\u0001S\u0017^l|\bA\u001dZyT";
        objectArray[7] = "{,1B8\u001dR\u0015-X:AH\u0001=[qPL\t;^+\u001dI\r.\\q\u0496\u001b";
        objectArray[8] = "Xx|]\u0002ISwm\u0012cGX|iH";
        objectArray[9] = "j\u000e\"+Dc*\u0000'ZxR\u000f=\u0014\u001c\u007f^\u001f$YfMd'\u0007%&Ca";
        objectArray[10] = "\u0006*\u001f-\u0014ZF$\u001a\\\u011e&\u0007{\u0014e\u0003\u0018U;\u000b;s";
        objectArray[11] = ",%\f6iul+\tG\u0531\t-t\u0007~~7\u007f4\u0018 ";
        objectArray[12] = "jR'=2&*\\\"L\u000b\u0013\u0010}\u0018\b\u001cZjR'=2&*\\\"";
        objectArray[13] = "ao!\u0016\u0013\u00042n|My\u00141sb\u0010>\u0004X-!\u0001\u0003Q6mq\u001a\u001bjc('\u001b\u0003S wb\fyS )t\u0017\u0017\u0000!t/}";
        objectArray[14] = "6uU|KHhqDc7T\r0\t Q\u00024sVeFx64\u000e~MAukKi7";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "b8I\u0005Ih\"/_\u0000y!^n\u0018^\u001fwg-G\u001b\b\rej\u001f\u0000\u00034&5Z\u0017y";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$272.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$272.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$272.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$272.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$272.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$272.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$272.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$272.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$272.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$272.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$272.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$272.b(610386652671831L, 0L);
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
        Method method = Rusherhack$272.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$272.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$272.a(l, l2);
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
                clazz3 = Rusherhack$272.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$272.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$272.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$272.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$272.b(610386652671831L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$272.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$272.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$272.b(610386652671831L, 0L);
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
            if (c == 'k' || c == '\u00b5' || c == 'S' || c == 'B') {
                field = Rusherhack$272.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'k' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00b5' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'S' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$272.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e3' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$272.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$272" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$272.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

