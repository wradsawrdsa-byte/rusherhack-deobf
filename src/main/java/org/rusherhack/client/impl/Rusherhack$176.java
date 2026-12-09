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

public final class Rusherhack$176
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$176 GRIM;
    public static final /* enum */ Rusherhack$176 LEGIT;
    public static final /* enum */ Rusherhack$176 ANTI;
    public static final /* enum */ Rusherhack$176 TP;
    public static final /* enum */ Rusherhack$176 PACKET;
    public static final /* enum */ Rusherhack$176 NEW_GRIM;
    private static final /* synthetic */ Rusherhack$176[] field394;
    private static final long a;
    private static final long b;
    private static final Object[] c;
    private static final String[] d;

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    public static Rusherhack$176 valueOf(String string) {
        long l = a ^ 0xCF9819A9982L;
        return (Rusherhack$176)((Object)Rusherhack$176.a("\u00d3", Rusherhack$176.class, (Object)string, (long)-4690068039930830426L, (long)l));
    }

    private static /* synthetic */ Rusherhack$176[] invoke139() {
        long l = a ^ 0x71E859EEE9F4L;
        Rusherhack$176[] enum_1B0193Array = new Rusherhack$176[(int)b];
        enum_1B0193Array[2 & 5] = PACKET;
        enum_1B0193Array[5 >> 2] = GRIM;
        enum_1B0193Array[2] = NEW_GRIM;
        enum_1B0193Array[3] = ANTI;
        enum_1B0193Array[4] = TP;
        enum_1B0193Array[5] = LEGIT;
        return enum_1B0193Array;
    }

    private Rusherhack$176() {
        int n2 = n;
        Rusherhack$176 enum_1B0193 = this;
    }

    public static Rusherhack$176[] values() {
        long l = a ^ 0x4B9B7F3A00DCL;
        return (Rusherhack$176[])field394.clone();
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
        if (d[n3] != null) {
            return n3;
        }
        Object object = c[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 48;
            case 1 -> 15;
            case 2 -> 0;
            case 3 -> 51;
            case 4 -> 42;
            case 5 -> 32;
            case 6 -> 17;
            case 7 -> 16;
            case 8 -> 46;
            case 9 -> 28;
            case 10 -> 8;
            case 11 -> 61;
            case 12 -> 20;
            case 13 -> 21;
            case 14 -> 45;
            case 15 -> 11;
            case 16 -> 47;
            case 17 -> 56;
            case 18 -> 22;
            case 19 -> 10;
            case 20 -> 23;
            case 21 -> 7;
            case 22 -> 49;
            case 23 -> 26;
            case 24 -> 29;
            case 25 -> 52;
            case 26 -> 43;
            case 27 -> 30;
            case 28 -> 14;
            case 29 -> 50;
            case 30 -> 62;
            case 31 -> 6;
            case 32 -> 53;
            case 33 -> 2;
            case 34 -> 35;
            case 35 -> 63;
            case 36 -> 31;
            case 37 -> 40;
            case 38 -> 9;
            case 39 -> 54;
            case 40 -> 44;
            case 41 -> 33;
            case 42 -> 58;
            case 43 -> 55;
            case 44 -> 59;
            case 45 -> 4;
            case 46 -> 18;
            case 47 -> 37;
            case 48 -> 13;
            case 49 -> 57;
            case 50 -> 36;
            case 51 -> 60;
            case 52 -> 12;
            case 53 -> 1;
            case 54 -> 5;
            case 55 -> 27;
            case 56 -> 38;
            case 57 -> 34;
            case 58 -> 3;
            case 59 -> 24;
            case 60 -> 25;
            case 61 -> 41;
            case 62 -> 19;
            default -> 39;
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
        Rusherhack$176.d[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = c;
        c[0] = "*\bZ-\u0002{!\u0007Kbiy5\u0004";
        objectArray[1] = "W\u0000l%R.\\\u000f}j?.\\\u0012i";
        objectArray[2] = "\r?=}}'\u00060,2\u0000?\u00157%{";
        objectArray[3] = "\u00105\r~8J\f/\u000f\"\"^\u001c,D3&V\u001a)\u001e~#R\u000f+D\u0171";
        objectArray[4] = "@hYM^\u0018iQEW\\DsEUT\u0017UwMSQM\u0018rIFS\u0017\u0117 ";
        objectArray[5] = "1D\nRH\u001e\u0018}\u0016HJB\u0002i\u0006K\u0001S\u0006a\u0000N[\u001e\u0003e\u0015L\u0001\u0111Q";
        objectArray[6] = ":!4Cv\u000b&;6\u001fl\u001f68}\u000ek\f0}2\u0003m\u00134':\u0002jP\u0014=:\u0000e\n<<=";
        objectArray[7] = "]Xc\u0002\u0014 ABa^\u000e4QA*O\t'W\u0004jC\u0012<TCgM\u0012<]D*X\u001f%W\u0004JC\u0012<TCgM\u0012<]D";
        objectArray[8] = "2:KCr\\95Z\f\u0013R2>^V";
        objectArray[9] = "\u00015:\t\"H\u0007u'\u001bY8a\r\u0018rc\u000e\\7&MeNA%";
        objectArray[10] = "#\u0007I+KS%GT900A~\u0014)W\u0017bA\u0012iJ\u0005";
        objectArray[11] = "Pl3B\r9V,.Pv\u0573j)mS\u0006e\u000bo-Y\u000b\u0006";
        objectArray[12] = "=\u0001\u001eIJ\u0011;A\u0003[1gA$82\u000bW`\u0003\u0002\r\r\u0017}\u0011";
        objectArray[13] = ")R\u000b\u0014/{-\u0003OIU(\u0015\t\u000f\u001donsT\u000e\u0014:\u0004/\nXI?br\u000bQ\u001cU";
        objectArray[14] = "B\u0006\f\rO\u0005DF\u0011\u001f4~50**4\u0000\u0001\u0018\u0010\r\u000b\u0006A\u0005\u0002";
        objectArray[15] = "\u001508!MuQ.1\u001bO&J22\\_O\u0017r$f^~Js8w1u\u0017!eqW(\u0016(0\u001b\n0Iu#!N.@O";
        objectArray[16] = "\u007fy?r\fhy9\"`w\u0011\b_\u000fF-\u0016\u0000\u0000bp\u0010,>?d0\r>";
        objectArray[17] = "c\u000ejBwi.\bl\u0019\u000e9^\r7J4\u007f8P6Ca\u0015d\u000e`\u001eds9\u000fiK\u000e";
        objectArray[18] = "_3q,8UYsl>C2,\u0001U\u001a\u001fj_3q,8UYsl>";
        Object[] objectArray2 = objectArray;
        objectArray[19] = "sp.\u0005z|u03\u0017\u0001\u039dI5p\u0014q (s0\u001e|";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$176.a(l, l2);
            object = c[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$176.c[n] = clazz = Class.forName(d[n]);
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
        Field field = Rusherhack$176.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$176.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$176.a(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            String string = d[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$176.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$176.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$176.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$176.c[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$176.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$176.c[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$176.b(632349797348283L, 0L);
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
        Method method = Rusherhack$176.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$176.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$176.a(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = d[n];
                int n3 = string2.indexOf(8);
                clazz3 = Rusherhack$176.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$176.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$176.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$176.c[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$176.b(632349797348283L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$176.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$176.c[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$176.b(632349797348283L, 0L);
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
            if (c == 'P' || c == '\u00f5' || c == '\u00c8' || c == '\u00dd') {
                field = Rusherhack$176.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'P' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f5' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c8' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$176.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e4' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d3' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$176.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$176" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$176.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

