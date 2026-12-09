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
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.client.impl.RusherhackImpl38;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$290
/* [decompilation] original superclass was java.lang.Enum */ {
    private static final /* synthetic */ Rusherhack$290[] field243;
    public static final /* enum */ Rusherhack$290 BRACKETS;
    private final String field358;
    private final String string24;
    public static final /* enum */ Rusherhack$290 ARROW;
    public static final /* enum */ Rusherhack$290 PARENTHESES;
    public static final /* enum */ Rusherhack$290 CURLY_BRACKETS;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    private static /* synthetic */ Rusherhack$290[] P() {
        long l = a ^ 0x5278F65E428CL;
        Rusherhack$290[] enum_D8E7D2Array = new Rusherhack$290[4];
        enum_D8E7D2Array[3 & 4] = BRACKETS;
        enum_D8E7D2Array[3 >> 1] = PARENTHESES;
        enum_D8E7D2Array[2] = CURLY_BRACKETS;
        enum_D8E7D2Array[3] = ARROW;
        return enum_D8E7D2Array;
    }

    private Rusherhack$290(String string2, String object) {
        Rusherhack$290 enum_D8E7D2 = object2;
        Object object2 = object;
        Object object3 = object = enum_D8E7D2;
        ((Rusherhack$290)((Object)object3)).string24 = string2;
        ((Rusherhack$290)((Object)object3)).field358 = object2;
    }

    public static Rusherhack$290[] values() {
        long l = a ^ 0x2769A2CE1E97L;
        return (Rusherhack$290[])field243.clone();
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    public String string63() {
        long l = a ^ 0x5A8D50E68F0BL;
        return this.string24;
    }

    public static Rusherhack$290 valueOf(String string) {
        long l = a ^ 0x3CC50C7F1F96L;
        return (Rusherhack$290)((Object)Rusherhack$290.a("g", Rusherhack$290.class, (Object)string, (long)-7996501068951333161L, (long)l));
    }

    public String field94() {
        long l = a ^ 0x3B1CD97C70AL;
        return this.field358;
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
            case 0 -> 5;
            case 1 -> 57;
            case 2 -> 50;
            case 3 -> 24;
            case 4 -> 2;
            case 5 -> 45;
            case 6 -> 20;
            case 7 -> 0;
            case 8 -> 34;
            case 9 -> 42;
            case 10 -> 47;
            case 11 -> 13;
            case 12 -> 39;
            case 13 -> 54;
            case 14 -> 51;
            case 15 -> 3;
            case 16 -> 8;
            case 17 -> 37;
            case 18 -> 43;
            case 19 -> 22;
            case 20 -> 28;
            case 21 -> 29;
            case 22 -> 30;
            case 23 -> 58;
            case 24 -> 6;
            case 25 -> 38;
            case 26 -> 4;
            case 27 -> 44;
            case 28 -> 63;
            case 29 -> 49;
            case 30 -> 48;
            case 31 -> 32;
            case 32 -> 56;
            case 33 -> 15;
            case 34 -> 61;
            case 35 -> 7;
            case 36 -> 18;
            case 37 -> 25;
            case 38 -> 55;
            case 39 -> 36;
            case 40 -> 11;
            case 41 -> 53;
            case 42 -> 19;
            case 43 -> 16;
            case 44 -> 10;
            case 45 -> 40;
            case 46 -> 26;
            case 47 -> 14;
            case 48 -> 27;
            case 49 -> 41;
            case 50 -> 17;
            case 51 -> 46;
            case 52 -> 21;
            case 53 -> 60;
            case 54 -> 35;
            case 55 -> 33;
            case 56 -> 62;
            case 57 -> 31;
            case 58 -> 9;
            case 59 -> 59;
            case 60 -> 1;
            case 61 -> 52;
            case 62 -> 23;
            default -> 12;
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
        Rusherhack$290.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "D\u0007d6 )O\buyK+[\u000b";
        objectArray[1] = "H3rbscC<c-\u001ecC!w";
        objectArray[2] = "\u0017]8\u0015j%\u001cR)Z\u0017=\u000fU \u0013";
        objectArray[3] = "^9yr\u0006[B#{.\u001cOR 0?\u0018GT%jr\u001dCA'0\u0527";
        objectArray[4] = "@tK\u0019Nv\\nIETbLm\u0002TPjJhX\u0019Un_j\u0002\u039e";
        objectArray[5] = "\u0004E:NGm-|&TE17h6W\u000e 3`0RTm6d%P\u000e\u0538d";
        objectArray[6] = "7\u0011.W\u001b'+\u000b,\u000b\u00013;\bg\u001a\u0005;=\r=W\b\"1M<\r\u0000>+M&\u001b\u00037;\u0017:W:1*\f%\u0015\u000b3*";
        objectArray[7] = "]jV\u00107\u001atSJ\n5FnGZ\t~WjO\\\f$\u001aoKI\u000e~\u054f=";
        objectArray[8] = "\u0014?\u0013\u000bT%\u001f0\u0002D5+\u0014;\u0006\u001e";
        objectArray[9] = "C\t\u000b\\R^EF\u0018\t<\u03f0y\u0001\u0018XUZ\u001f[B]V";
        objectArray[10] = "U/\r\r4tS`\u001eXZ\u0014&D0%\u0006\f\"E08Zv^n\u0013\rbp\u0011}F";
        objectArray[11] = "h\u000e\fgbc2S\u001c\u001b't1\u0011\u0001\\7\u001d(\u0006]\"#`d\u0006]\u001b`~?\u0005P}:$:\u0006l&;})W\u0012|fmU";
        objectArray[12] = "\u001cf3*.t\u001a) \u007f@\u0006|\u001e\b\u0007\r\u0010}Wyu0\"Ho\u007f:#w";
        objectArray[13] = ".@\fY\u0007*(\u000f\u001f\fiYI+8f>XN87t$NOqF\u0006\u0019|zI@I\n)";
        objectArray[14] = "V8=+H?Pw.~&N6S\n\u001a&=]y#+\u001e;\u0012jv";
        objectArray[15] = "r1@}W$*sAz4\u0017I6\\)]v/l\u0006,^JplU*\b,*6P)4";
        objectArray[16] = "O\u0010DIUpI_W\u001c;\u0010u\u001cZC\u0006q\rG]CXH";
        objectArray[17] = "\u001fXz`S\u0012\u0019\u0017i5=\u016f%PidT\u0016C\n3aW";
        objectArray[18] = ",v4Iylkr;\u000e\u0010=\u00102>Xy-vhd]z\u0011)h7[,ws22X\u0010";
        Object[] objectArray2 = objectArray;
        objectArray[19] = "&\u0005S\r\nM J@Xd\u0254\u001c\tM\u0007YLdRJ\u0007\u0007";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$290.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$290.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$290.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$290.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$290.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$290.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$290.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$290.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$290.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$290.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$290.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$290.b(611735385785302L, 0L);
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
        Method method = Rusherhack$290.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$290.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$290.a(l, l2);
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
                clazz3 = Rusherhack$290.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$290.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$290.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$290.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$290.b(611735385785302L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$290.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$290.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$290.b(611735385785302L, 0L);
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
            if (c == '\u00c0' || c == 'M' || c == 'c' || c == '\u00dc') {
                field = Rusherhack$290.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c0' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'M' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'c' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$290.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'Y' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'g' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$290.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$290" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$290.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

