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

public final class Rusherhack$211
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$211 IGNORE;
    private static final /* synthetic */ Rusherhack$211[] string82;
    public static final /* enum */ Rusherhack$211 HIDE;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    private Rusherhack$211() {
        int n2 = n;
        Rusherhack$211 enum_6239D1 = this;
    }

    public static Rusherhack$211[] values() {
        long l = a ^ 0x723662F7BCD5L;
        return (Rusherhack$211[])string82.clone();
    }

    public static Rusherhack$211 valueOf(String string) {
        long l = a ^ 0x40C583D6497AL;
        return (Rusherhack$211)((Object)Rusherhack$211.a("R", Rusherhack$211.class, (Object)string, (long)1087583747014254676L, (long)l));
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(8205792341014275812L, 8704896851286981818L, MethodHandles.lookup().lookupClass()).a(79759638084398L);
        long l = a ^ 0x202D6152F4CDL;
        b = new Object[16];
        c = new String[16];
        Rusherhack$211.a();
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
        String string = "\u00f63w\u00c7\u00c0\u00ec\u00d9$\b\u0001^L\u00d7\u00d0\u0006\u0093\u00ae";
        int n2 = "\u00f63w\u00c7\u00c0\u00ec\u00d9$\b\u0001^L\u00d7\u00d0\u0006\u0093\u00ae".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$211.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                IGNORE = new Rusherhack$211();
                HIDE = new Rusherhack$211();
                string82 = Rusherhack$211.string11();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    private static /* synthetic */ Rusherhack$211[] string11() {
        long l = a ^ 0x5B2E5450C824L;
        Rusherhack$211[] enum_6239D1Array = new Rusherhack$211[2];
        enum_6239D1Array[2 & 5] = IGNORE;
        enum_6239D1Array[3 & 5] = HIDE;
        return enum_6239D1Array;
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
            case 0 -> 42;
            case 1 -> 9;
            case 2 -> 55;
            case 3 -> 39;
            case 4 -> 21;
            case 5 -> 38;
            case 6 -> 14;
            case 7 -> 12;
            case 8 -> 49;
            case 9 -> 25;
            case 10 -> 27;
            case 11 -> 4;
            case 12 -> 41;
            case 13 -> 44;
            case 14 -> 59;
            case 15 -> 11;
            case 16 -> 32;
            case 17 -> 61;
            case 18 -> 31;
            case 19 -> 8;
            case 20 -> 45;
            case 21 -> 10;
            case 22 -> 51;
            case 23 -> 63;
            case 24 -> 23;
            case 25 -> 1;
            case 26 -> 15;
            case 27 -> 33;
            case 28 -> 34;
            case 29 -> 17;
            case 30 -> 13;
            case 31 -> 22;
            case 32 -> 7;
            case 33 -> 16;
            case 34 -> 28;
            case 35 -> 50;
            case 36 -> 3;
            case 37 -> 40;
            case 38 -> 46;
            case 39 -> 62;
            case 40 -> 6;
            case 41 -> 24;
            case 42 -> 26;
            case 43 -> 37;
            case 44 -> 5;
            case 45 -> 35;
            case 46 -> 52;
            case 47 -> 60;
            case 48 -> 48;
            case 49 -> 36;
            case 50 -> 56;
            case 51 -> 53;
            case 52 -> 18;
            case 53 -> 57;
            case 54 -> 58;
            case 55 -> 0;
            case 56 -> 30;
            case 57 -> 29;
            case 58 -> 2;
            case 59 -> 20;
            case 60 -> 19;
            case 61 -> 54;
            case 62 -> 47;
            default -> 43;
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
        Rusherhack$211.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "1u\b^Me-o\n\u0002Wq=lA\u0013Sy;i\u001b^V}.kA\u0508";
        objectArray[1] = "\u0003#\u0007\u0015\u0016H*\u001a\u001b\u000f\u0014\u00140\u000e\u000b\f_\u00054\u0006\r\t\u0005H1\u0002\u0018\u000b_\u051ec";
        objectArray[2] = "%V\u0018Y\u0000W\fo\u0004C\u0002\u000b\u0016{\u0014@I\u001a\u0012s\u0012E\u0013W\u0017w\u0007GI\u0501E";
        objectArray[3] = "\u0001t\u000fl-\r\u001dn\r07\u0019\rmF!3\u0011\u000bh\u001cl>\b\u0007(\u001d+q\u000f\u0007h\f-(V9o\u0006&0\u000f-i\u00066:\u0016\u001aN\t,;\u0014\u000bt*#,\u001d";
        objectArray[4] = "OQn4%zD^\u007f{XbWYv2";
        objectArray[5] = "^S!,K?BI#pQ+RJhaU#TO2,X:X\u000f4gW.TShFK+Fl)f\\";
        objectArray[6] = "$*X\u000e\\C/%IA7A;&";
        objectArray[7] = "\u0010MJ4\u000f\n\u001bB[{b\n\u001b_O";
        objectArray[8] = ".Q\u00007\u007f*%^\u0011x\u001e$.U\u0015\"";
        objectArray[9] = "_\u00169e\u0011#\tWf\u001b\u03d6FY\u0007)*P8_[!|";
        objectArray[10] = "\n^^9_~\\\u001f\u0001G\u0127\u001b\fONv\u001ee\n\u0013F &";
        objectArray[11] = ")ikR/Q+w9\u0003HU|w|T\u000fE\u0015.kA+\u0011)a|_#+/cmG*L~.?]H\u0017oyj^2\u0015q+;9";
        objectArray[12] = "%2S\u000e\russ\fp5_\\\bh=t/g.L\t\u0011y&q";
        objectArray[13] = "a\u00154\u0010lW#\u001fd\u0010S\u0011[A+\u0015-_<\u0010fG7=a\u000b7\u00071Z0Fe\u001dS";
        objectArray[14] = "&o?f\u0003\u0001p.`\u0018:%U_^'\u0007\u0005gk;qFZ";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "\u0001)_h*WJ0\u0007hH\u0014:o\u001796Z]>Zk,8\u0000%\u000b+*_QhY1H";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$211.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$211.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$211.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$211.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$211.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$211.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$211.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$211.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$211.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$211.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$211.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$211.b(583618703061851L, 0L);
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
        Method method = Rusherhack$211.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$211.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$211.a(l, l2);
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
                clazz3 = Rusherhack$211.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$211.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$211.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$211.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$211.b(583618703061851L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$211.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$211.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$211.b(583618703061851L, 0L);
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
            if (c == '\u00d5' || c == '\u00f6' || c == '\u00ea' || c == 'u') {
                field = Rusherhack$211.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d5' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f6' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ea' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$211.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'R' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$211.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$211" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$211.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

