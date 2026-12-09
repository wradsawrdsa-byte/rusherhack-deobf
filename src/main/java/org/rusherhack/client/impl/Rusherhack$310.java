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

public final class Rusherhack$310
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$310 OUT;
    public static final /* enum */ Rusherhack$310 IN;
    public static final /* enum */ Rusherhack$310 STATIC;
    private static final /* synthetic */ Rusherhack$310[] string55;
    public static final /* enum */ Rusherhack$310 IN_OUT;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public static Rusherhack$310[] values() {
        long l = a ^ 0x723177A1F1F4L;
        return (Rusherhack$310[])string55.clone();
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    public static Rusherhack$310 valueOf(String string) {
        long l = a ^ 0x6B68D8B9BDE7L;
        return (Rusherhack$310)((Object)Rusherhack$310.a("\u00ef", Rusherhack$310.class, (Object)string, (long)8072419588582119798L, (long)l));
    }

    private Rusherhack$310() {
        int n2 = n;
        Rusherhack$310 enum_F4E89D = this;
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
            case 0 -> 40;
            case 1 -> 48;
            case 2 -> 57;
            case 3 -> 9;
            case 4 -> 8;
            case 5 -> 36;
            case 6 -> 42;
            case 7 -> 17;
            case 8 -> 62;
            case 9 -> 23;
            case 10 -> 2;
            case 11 -> 12;
            case 12 -> 33;
            case 13 -> 30;
            case 14 -> 1;
            case 15 -> 59;
            case 16 -> 38;
            case 17 -> 55;
            case 18 -> 43;
            case 19 -> 60;
            case 20 -> 10;
            case 21 -> 6;
            case 22 -> 34;
            case 23 -> 37;
            case 24 -> 39;
            case 25 -> 29;
            case 26 -> 32;
            case 27 -> 4;
            case 28 -> 3;
            case 29 -> 51;
            case 30 -> 52;
            case 31 -> 47;
            case 32 -> 13;
            case 33 -> 41;
            case 34 -> 46;
            case 35 -> 58;
            case 36 -> 50;
            case 37 -> 24;
            case 38 -> 27;
            case 39 -> 28;
            case 40 -> 16;
            case 41 -> 25;
            case 42 -> 5;
            case 43 -> 45;
            case 44 -> 49;
            case 45 -> 21;
            case 46 -> 35;
            case 47 -> 0;
            case 48 -> 31;
            case 49 -> 14;
            case 50 -> 18;
            case 51 -> 54;
            case 52 -> 53;
            case 53 -> 19;
            case 54 -> 61;
            case 55 -> 11;
            case 56 -> 26;
            case 57 -> 20;
            case 58 -> 7;
            case 59 -> 63;
            case 60 -> 22;
            case 61 -> 44;
            case 62 -> 15;
            default -> 56;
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
        Rusherhack$310.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = " hY\u0006|n<r[Zfz,q\u0010Kbr*tJ\u0006gv?v\u0010\u04ba";
        objectArray[1] = "L\u0006O`!ee?Sz#9\u007f+Cyh({#E|2e~'P~h\u04d9,";
        objectArray[2] = "\u0017FZzh\r\u000b\\X&r\u0019\u001b_\u00137u\n\u001d\u001a^;w\u0015\u0019ZYzY\u0017\u0015Y\\:~-\f]Q'";
        objectArray[3] = "n>\u001e75Ie1\u000fxHQv6\u00061";
        objectArray[4] = "O\u001e1+Z\u001cS\u00043w@\bC\u0007xfG\u001bEB#qA\u0005SB\u001bd\\\u0001u\u0018?i[";
        objectArray[5] = "G\u0012&,[ln+:6Y0t?*5\u0012!p7,0Hlu392\u0012\u04d0'";
        objectArray[6] = "X2VzsdS=G5\u0018fG>";
        objectArray[7] = ">0D/f\u00175?U`\u000b\u00175\"A";
        objectArray[8] = "#x\u007f\tw\u0015(wnF\u0016\u001b#|j\u001c";
        objectArray[9] = "K!zwYg\u001cv+Mz_r\u000f\u001f\u0011;wLpx/E \u001b!";
        objectArray[10] = "\u000f\u001f0K5\u000b\u0002I<\nE\u001bZK&\u0017\u0002\u000b3\u0013)\u0017&\u001eKL&K)e\tC+\u00028\u0014QM4BEY\u0003Dj\n+TUH+z";
        objectArray[11] = "P\u001e\u0011;X5\u0007I@\u0001}\u0016bwGh\u0002q\\\t\u0010?S";
        objectArray[12] = "T~\u0015\u0019}T\u0003)D#^l:yD\u001b%HD.\u0013J";
        objectArray[13] = "K(R:SU\u001c\u007f\u0003\u0000\u057b+\u001e:\u00040XO[y\u0004j1";
        objectArray[14] = "{2h\u0016R\u0004,e9,k&\\\u0007\u0011g0\u0014|cjNNC+2";
        objectArray[15] = "\r-\u001e104ZzO\u000b\u0246JX?H;;.\u001d|Ha";
        objectArray[16] = "pAJr:lz\u0013\u001fh\u0002{JC\u001f~z*;\u001b\u0011a:Wp\u0015\u0003v\u007f&(\u001b\u001c6\u0002";
        Object[] objectArray2 = objectArray;
        objectArray[17] = "@7\u001cmNr\u0011c\u0004*!9{f\u000beYh\n>\u0005z\u0019\u0015A0\u0017m\\d\u0019>\b-!";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$310.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$310.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$310.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$310.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$310.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$310.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$310.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$310.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$310.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$310.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$310.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$310.b(566850155184289L, 0L);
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
        Method method = Rusherhack$310.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$310.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$310.a(l, l2);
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
                clazz3 = Rusherhack$310.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$310.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$310.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$310.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$310.b(566850155184289L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$310.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$310.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$310.b(566850155184289L, 0L);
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
            if (c == 'C' || c == '\u00e1' || c == '\u00f0' || c == 'v') {
                field = Rusherhack$310.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'C' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e1' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f0' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$310.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'D' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ef' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$310.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$310" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$310.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

