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

public final class Rusherhack$270
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$270 ENTITY;
    private static final /* synthetic */ Rusherhack$270[] field407;
    public static final /* enum */ Rusherhack$270 VANILLA;
    public static final /* enum */ Rusherhack$270 STRAFE;
    public static final /* enum */ Rusherhack$270 GROUND_STRAFE;
    public static final /* enum */ Rusherhack$270 ON_GROUND;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    public static Rusherhack$270[] values() {
        long l = a ^ 0x143A3AF53BC6L;
        return (Rusherhack$270[])field407.clone();
    }

    private Rusherhack$270() {
        int n2 = n;
        Rusherhack$270 enum_BED472 = this;
    }

    private static /* synthetic */ Rusherhack$270[] method12() {
        long l = a ^ 0x23A0C4A7632L;
        Rusherhack$270[] enum_BED472Array = new Rusherhack$270[5];
        enum_BED472Array[5 >> 3] = STRAFE;
        enum_BED472Array[3 & 5] = ON_GROUND;
        enum_BED472Array[2] = GROUND_STRAFE;
        enum_BED472Array[3] = VANILLA;
        enum_BED472Array[4] = ENTITY;
        return enum_BED472Array;
    }

    public static Rusherhack$270 valueOf(String string) {
        long l = a ^ 0xE68923CFC8EL;
        return (Rusherhack$270)((Object)Rusherhack$270.a("\u00d2", Rusherhack$270.class, (Object)string, (long)-6258210817977819861L, (long)l));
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
            case 0 -> 9;
            case 1 -> 28;
            case 2 -> 29;
            case 3 -> 58;
            case 4 -> 53;
            case 5 -> 31;
            case 6 -> 63;
            case 7 -> 18;
            case 8 -> 11;
            case 9 -> 32;
            case 10 -> 60;
            case 11 -> 25;
            case 12 -> 26;
            case 13 -> 1;
            case 14 -> 38;
            case 15 -> 23;
            case 16 -> 5;
            case 17 -> 39;
            case 18 -> 49;
            case 19 -> 8;
            case 20 -> 46;
            case 21 -> 41;
            case 22 -> 42;
            case 23 -> 13;
            case 24 -> 48;
            case 25 -> 3;
            case 26 -> 50;
            case 27 -> 15;
            case 28 -> 35;
            case 29 -> 62;
            case 30 -> 20;
            case 31 -> 36;
            case 32 -> 0;
            case 33 -> 14;
            case 34 -> 47;
            case 35 -> 54;
            case 36 -> 16;
            case 37 -> 22;
            case 38 -> 33;
            case 39 -> 21;
            case 40 -> 51;
            case 41 -> 4;
            case 42 -> 55;
            case 43 -> 7;
            case 44 -> 57;
            case 45 -> 10;
            case 46 -> 17;
            case 47 -> 37;
            case 48 -> 40;
            case 49 -> 30;
            case 50 -> 6;
            case 51 -> 2;
            case 52 -> 61;
            case 53 -> 12;
            case 54 -> 52;
            case 55 -> 24;
            case 56 -> 27;
            case 57 -> 34;
            case 58 -> 45;
            case 59 -> 44;
            case 60 -> 19;
            case 61 -> 43;
            case 62 -> 56;
            default -> 59;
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
        Rusherhack$270.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "i/\u000e\u001a\u0005\bu5\fF\u001f\u001ce6GW\u001b\u0014c3\u001d\u001a\u001e\u0010v1G\u021e";
        objectArray[1] = "]mF+zstTZ1x/n@J23>jHL7isoLY53\u0277=";
        objectArray[2] = "bP0m6W~J21,CnIy (KhL#m-O}Ny\u03cb";
        objectArray[3] = "?N?\u0005\nT4A.JwL'F'\u0003";
        objectArray[4] = ".\u000438t|2\u001e1dnh\"\u001dzui{$X!boe2X\u0019wra\u0014\u0002=zu";
        objectArray[5] = "\u001e+%Fj]7\u00129\\h\u0001-\u0006)_#\u0010)\u000e/Zy],\n:X#\u0259~";
        objectArray[6] = "\u0010q5\"xO\u001b~$m\u0013M\u000f}";
        objectArray[7] = "Y0\u0003!-nR?\u0012n@nR\"\u0006";
        objectArray[8] = "`k\u0016da+kd\u0007+\u0000%`o\u0003q";
        objectArray[9] = "\u0005T(O/\u0004UR*#\u0102d\u0005Ju\u0013l\u000fRX*YT";
        objectArray[10] = "M\b\u0002\bML\u001d\u000e\u0000dmp,\"t)6\u0017\u0015SV\u001fVG\u0013Q";
        objectArray[11] = "\u00107MU9\u0001Qa\u001f\u0015U\t)`\u0015E5AN9\u0015J$q\u0013;\u001eOe\u0016J;\u0011^U";
        objectArray[12] = "\u0015}\n\u007f\u0018'U{X$!9@}G#f))$\u0001pJ=BzH\u007fXG\u0013xP.\u0011 Jx_?!{M)\u000bwA;K{PN";
        objectArray[13] = "{2\u0006\u001d8%+4\u0004q\u03acE{,[A{.,>\u0004\u000b";
        objectArray[14] = "@B\r\u0002K\f\u0010D\u000fn\u007f6<|s\"g7'{| }l@B\r\u0002K\f\u0010D\u000f";
        objectArray[15] = "uu-xo\u000b%s/\u0014S-\u0019YOSI-\u0002\u0016.w,\u00075v~q.";
        objectArray[16] = "o5VS?Q?3T?\tw\b\u00172nD\n7n\u0002D$Z1l";
        objectArray[17] = "o\u007fw\u0004]]?yuhxt\u0012]\u000b,o=o\u007fw\u0004]]?yu";
        Object[] objectArray2 = objectArray;
        objectArray[18] = "\u0003h\u0019YUd_-H\u001a'#8kDHG?_2DGV\u000f\u00020OB\u0017h[0@S'";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$270.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$270.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$270.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$270.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$270.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$270.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$270.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$270.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$270.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$270.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$270.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$270.b(582723759407740L, 0L);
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
        Method method = Rusherhack$270.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$270.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$270.a(l, l2);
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
                clazz3 = Rusherhack$270.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$270.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$270.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$270.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$270.b(582723759407740L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$270.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$270.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$270.b(582723759407740L, 0L);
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
            if (c == '\u00c7' || c == 'd' || c == '\u00da' || c == 'M') {
                field = Rusherhack$270.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c7' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'd' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00da' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$270.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'R' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d2' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$270.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$270" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$270.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

