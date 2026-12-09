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

public final class Rusherhack$190
/* [decompilation] original superclass was java.lang.Enum */ {
    private static final /* synthetic */ Rusherhack$190[] field382;
    public static final /* enum */ Rusherhack$190 NORMAL;
    public static final /* enum */ Rusherhack$190 NUMBER;
    public static final /* enum */ Rusherhack$190 OFF;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(-2765480828280181081L, -4802271858429501370L, MethodHandles.lookup().lookupClass()).a(193888725343270L);
        long l = a ^ 0x481390AEA5C9L;
        b = new Object[17];
        c = new String[17];
        Rusherhack$190.a();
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
        String string = "\u0004\u00fa\u00bd\u000f\u00f7\u00b3\u00b5\u00b2\b\u00ec3\u00e9\u00c5g\u00dbt\u00de\b\u00bc|\u00c5>|\u0003\u00c4\u0010";
        int n2 = "\u0004\u00fa\u00bd\u000f\u00f7\u00b3\u00b5\u00b2\b\u00ec3\u00e9\u00c5g\u00dbt\u00de\b\u00bc|\u00c5>|\u0003\u00c4\u0010".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$190.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                NORMAL = new Rusherhack$190();
                NUMBER = new Rusherhack$190();
                OFF = new Rusherhack$190();
                field382 = Rusherhack$190.r();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    private Rusherhack$190() {
        int n2 = n;
        Rusherhack$190 enum_3B2FE6 = this;
    }

    public static Rusherhack$190[] values() {
        long l = a ^ 0x2948EEB772F1L;
        return (Rusherhack$190[])field382.clone();
    }

    public static Rusherhack$190 valueOf(String string) {
        long l = a ^ 0xFAEC97FA0B2L;
        return (Rusherhack$190)((Object)Rusherhack$190.a("\u00d3", Rusherhack$190.class, (Object)string, (long)-3109146414200802990L, (long)l));
    }

    private static /* synthetic */ Rusherhack$190[] r() {
        long l = a ^ 0x6DE83B226BE3L;
        Rusherhack$190[] enum_3B2FE6Array = new Rusherhack$190[3];
        enum_3B2FE6Array[2 & 5] = NORMAL;
        enum_3B2FE6Array[2 ^ 3] = NUMBER;
        enum_3B2FE6Array[2] = OFF;
        return enum_3B2FE6Array;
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
            case 1 -> 4;
            case 2 -> 25;
            case 3 -> 34;
            case 4 -> 19;
            case 5 -> 17;
            case 6 -> 57;
            case 7 -> 46;
            case 8 -> 61;
            case 9 -> 9;
            case 10 -> 31;
            case 11 -> 59;
            case 12 -> 54;
            case 13 -> 5;
            case 14 -> 7;
            case 15 -> 52;
            case 16 -> 53;
            case 17 -> 11;
            case 18 -> 62;
            case 19 -> 32;
            case 20 -> 43;
            case 21 -> 56;
            case 22 -> 20;
            case 23 -> 30;
            case 24 -> 50;
            case 25 -> 15;
            case 26 -> 45;
            case 27 -> 23;
            case 28 -> 12;
            case 29 -> 63;
            case 30 -> 47;
            case 31 -> 41;
            case 32 -> 36;
            case 33 -> 1;
            case 34 -> 22;
            case 35 -> 48;
            case 36 -> 49;
            case 37 -> 44;
            case 38 -> 16;
            case 39 -> 58;
            case 40 -> 33;
            case 41 -> 21;
            case 42 -> 24;
            case 43 -> 40;
            case 44 -> 55;
            case 45 -> 39;
            case 46 -> 26;
            case 47 -> 3;
            case 48 -> 27;
            case 49 -> 37;
            case 50 -> 28;
            case 51 -> 6;
            case 52 -> 60;
            case 53 -> 0;
            case 54 -> 8;
            case 55 -> 13;
            case 56 -> 14;
            case 57 -> 2;
            case 58 -> 29;
            case 59 -> 38;
            case 60 -> 51;
            case 61 -> 10;
            case 62 -> 18;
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
        Rusherhack$190.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "uk\u0001\u001cTJ~d\u0010S?Hjg";
        objectArray[1] = "\u0000o0\u0002:%\u000b`!MW%\u000b}5";
        objectArray[2] = "T\u0000|Xjm_\u000fm\u0017\u0017uL\bd^";
        objectArray[3] = "K\u001dOR&JW\u0007M\u000e<^G\u0004\u0006\u001f8VA\u0001\\R=RT\u0003\u0006\u054e";
        objectArray[4] = "\u0004D})[$-}a3Yx7iq0\u0012i3aw5H$6eb7\u0012\u0538d";
        objectArray[5] = "'B25Sk\u000e{./Q7\u0014o>,\u001a&\u0010g8)@k\u0015c-+\u001a\u0577G";
        objectArray[6] = "!>\u0004CJ3=$\u0006\u001fP'-'M\u000eT/+\"\u0017CY6'b\u0005\bY2;>\u0006C[)#!\u0002\u0003\\h/>\u0004Cq2+!1\b^#<)\r\u000e]";
        objectArray[7] = "w\u0000\u0006<Qfk\u001a\u0004`Kr{\u0019OqLa}\\\u0002}N~y\u001c\u0005<Saw\u0011\u0004aPzv\u0015OQL~u\u0013\u000fvsaw\u0011\u0004aPzv\u00152{Mx";
        objectArray[8] = "q\u0006W\u001clpz\tFS\r~q\u0002B\t";
        objectArray[9] = "$GUkbWdIPe\u000e~P7,`0@/\u0015B >E!";
        objectArray[10] = "f\u001b\u0011[Ch&\u0015\u0014U/|\\\u001e\u0011[V68I\f\u0013_\u0006";
        objectArray[11] = "qacqUU1of\u007f9}\f\u0005_\t};qacqUU1of\u007f";
        objectArray[12] = "\u007f\u0016+\np\u001c(\u0011)\u0013APCH'\u0014%\u001b.\u001a \u00001|z\u0013:\u000f&\u0011(\u0014.\u001bA";
        objectArray[13] = "uNcoQ\u001evB6\u0005]\nv^aBMc`^6}B\u000fl\u001a=\u0005\u001a\u0001mGkhH\u0006yS\fbN\fxQqaBY\u0012";
        objectArray[14] = "'|<cfngr9m\nF@\u0007\u000f\u001fP\u0000'|<cfngr9m";
        objectArray[15] = "4nrJkwt`wD\u0007\u03d0\u000ekrJ~)j<o\u0002w";
        Object[] objectArray2 = objectArray;
        objectArray[16] = ";Y\r6Y\u001e<@M$%U\u0007\u001f\u00100A\u001ejM\u0017$Uy>D\r+B\u0014lC\u0019?%";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$190.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$190.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$190.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$190.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$190.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$190.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$190.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$190.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$190.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$190.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$190.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$190.b(596250343438410L, 0L);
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
        Method method = Rusherhack$190.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$190.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$190.a(l, l2);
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
                clazz3 = Rusherhack$190.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$190.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$190.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$190.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$190.b(596250343438410L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$190.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$190.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$190.b(596250343438410L, 0L);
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
            if (c == 'i' || c == '\u00e9' || c == 'f' || c == '\u00e4') {
                field = Rusherhack$190.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'i' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e9' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'f' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$190.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'o' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d3' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$190.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$190" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$190.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

