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
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$108 {
    public static final /* synthetic */ int[] invoke66;
    public static final /* synthetic */ int[] invoke73;
    public static final /* synthetic */ int[] field562;
    private static final Object[] a;
    private static final String[] b;

    static {
        long l = RusherhackImpl47.a(6421655821100683234L, -8525275781952261376L, MethodHandles.lookup().lookupClass()).a(261232275712621L) ^ 0x32A9CA7E8AF0L;
        a = new Object[29];
        b = new String[29];
        Rusherhack$108.a();
        invoke66 = new int[((CallSite)Rusherhack$108.a("\u00c6", (long)-7637659352608815406L, (long)l)).length];
        try {
            Rusherhack$108.a("\u00de", (long)-7638093856161967930L, (long)l)[Rusherhack$108.a("W", (Object)Rusherhack$108.a("\u00de", (long)-7637168676835763965L, (long)l), (long)-7636731416288043749L, (long)l)] = (CallSite)(3 >> 1);
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            Rusherhack$108.a("\u00de", (long)-7638093856161967930L, (long)l)[Rusherhack$108.a("W", (Object)Rusherhack$108.a("\u00de", (long)-7637213939033319499L, (long)l), (long)-7636731416288043749L, (long)l)] = (CallSite)2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        field562 = new int[((CallSite)Rusherhack$108.a("\u00c6", (long)-7636777998293932863L, (long)l)).length];
        try {
            Rusherhack$108.a("\u00de", (long)-7636983140569482568L, (long)l)[Rusherhack$108.a("W", (Object)Rusherhack$108.a("\u00de", (long)-7636891481364358344L, (long)l), (long)-7637499632984139078L, (long)l)] = (CallSite)(5 >> 2);
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            Rusherhack$108.a("\u00de", (long)-7636983140569482568L, (long)l)[Rusherhack$108.a("W", (Object)Rusherhack$108.a("\u00de", (long)-7637084023589950574L, (long)l), (long)-7637499632984139078L, (long)l)] = (CallSite)2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        invoke73 = new int[((CallSite)Rusherhack$108.a("\u00c6", (long)-7636951814593217917L, (long)l)).length];
        try {
            Rusherhack$108.a("\u00de", (long)-7637567291570457464L, (long)l)[Rusherhack$108.a("W", (Object)Rusherhack$108.a("\u00de", (long)-7637312099947409681L, (long)l), (long)-7637457031132224321L, (long)l)] = (CallSite)(4 ^ 5);
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            Rusherhack$108.a("\u00de", (long)-7637567291570457464L, (long)l)[Rusherhack$108.a("W", (Object)Rusherhack$108.a("\u00de", (long)-7637725504906182735L, (long)l), (long)-7637457031132224321L, (long)l)] = (CallSite)2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            Rusherhack$108.a("\u00de", (long)-7637567291570457464L, (long)l)[Rusherhack$108.a("W", (Object)Rusherhack$108.a("\u00de", (long)-7637383055913929728L, (long)l), (long)-7637457031132224321L, (long)l)] = (CallSite)3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            Rusherhack$108.a("\u00de", (long)-7637567291570457464L, (long)l)[Rusherhack$108.a("W", (Object)Rusherhack$108.a("\u00de", (long)-7637805329902875831L, (long)l), (long)-7637457031132224321L, (long)l)] = (CallSite)4;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (b[n3] != null) {
            return n3;
        }
        Object object = a[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 15;
            case 1 -> 38;
            case 2 -> 7;
            case 3 -> 63;
            case 4 -> 30;
            case 5 -> 8;
            case 6 -> 50;
            case 7 -> 16;
            case 8 -> 10;
            case 9 -> 2;
            case 10 -> 44;
            case 11 -> 27;
            case 12 -> 26;
            case 13 -> 52;
            case 14 -> 39;
            case 15 -> 12;
            case 16 -> 14;
            case 17 -> 59;
            case 18 -> 3;
            case 19 -> 6;
            case 20 -> 35;
            case 21 -> 24;
            case 22 -> 21;
            case 23 -> 37;
            case 24 -> 29;
            case 25 -> 51;
            case 26 -> 13;
            case 27 -> 49;
            case 28 -> 48;
            case 29 -> 58;
            case 30 -> 43;
            case 31 -> 60;
            case 32 -> 22;
            case 33 -> 61;
            case 34 -> 62;
            case 35 -> 19;
            case 36 -> 23;
            case 37 -> 57;
            case 38 -> 34;
            case 39 -> 41;
            case 40 -> 9;
            case 41 -> 5;
            case 42 -> 42;
            case 43 -> 28;
            case 44 -> 17;
            case 45 -> 53;
            case 46 -> 31;
            case 47 -> 36;
            case 48 -> 40;
            case 49 -> 32;
            case 50 -> 47;
            case 51 -> 25;
            case 52 -> 1;
            case 53 -> 56;
            case 54 -> 4;
            case 55 -> 11;
            case 56 -> 55;
            case 57 -> 45;
            case 58 -> 20;
            case 59 -> 33;
            case 60 -> 18;
            case 61 -> 54;
            case 62 -> 46;
            default -> 0;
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
        Rusherhack$108.b[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = a;
        a[0] = "_u)>#v_u>b/yE>>|/lBOo#{/";
        objectArray[1] = "q\u0000\u0013!\rwG%\u0013!\u001a+K*\tj\u001a5K?\u000e\u001bKj\u001f|F";
        objectArray[2] = "S~wPKBS~`\fGMI5`\u0012GXND1M\u0013\u001b\u0019xo\u001fUXb)0K\u0017";
        objectArray[3] = "B\u0006\u0010KF1t#\u0010KQmx,\n\u0000Qsx9\rq\u0000,,zZM^~j9!\u001c\u0001*(q";
        objectArray[4] = ";\u0016\u001bc&P;\u0016\f?*_!]\f!*J&,]~~\tq\u0010\u0003,8J\nA\\xy";
        objectArray[5] = Integer.TYPE;
        Rusherhack$108.b[5] = "java/lang/Integer";
        objectArray[6] = "\u0016\u001cU+\u0007O\n\u0006Ww\u001d[\u001a\u0005\u001cf\u0019S\u001c\u0000F+\u001cW\t\u0002\u001c\u01b0";
        objectArray[7] = "jJ";
        objectArray[8] = "@RX\u001a0 vwX\u001a'|zxBQ'bzmE v=..\u0012\u001c(ohmiMw;)%";
        objectArray[9] = ".6";
        objectArray[10] = "|\u0011";
        objectArray[11] = "](\u001f>sfV'\u000eq\u0012h],\n+";
        objectArray[12] = "D=X\u00188\u0011M?Mh<\u0014G|R\u0013BDOb\\\n>A^<\u0006h";
        objectArray[13] = "\u000f\u001c$qoK\u000b\u001b:/\nAW\f9~]\u0016\u000fY`+\n\u0016K\u0018>wn\u0012L\u0006`";
        objectArray[14] = "m\u00151R$Fi\u0012/\fA\\=\f5\\:\"n\u0010*\u000f \u001bi\b%\fA";
        objectArray[15] = "d`\u0015\u000e\u0006\u00068#\\\f`\u0001$w\u0006\u0011\t\u0002^'_\nY\u0019!j]\u0006\tf";
        objectArray[16] = "g{g\u0012\u0007p;8.\u0010a~<mq\u00076)d8+Sa*&rl\r\u0001ve;n";
        objectArray[17] = "}+!oui!hhm\u0013g&=7zD0~hn(\u00133<\"*pso\u007fk(";
        objectArray[18] = "\"kG\u00001\u001a&lY^T\u0010z{Z\u000f\u0003G\".\u0002STGfo]\u00060Caq\u0003";
        objectArray[19] = "Ir\u0006eN#Ej\u0013c$\u04fcu1TmZ{H\u007fW5K";
        objectArray[20] = "WN^*`]SI@t\u0005^\u0014_F/l]n\u000f\u001f4<F\u0011B\u001d8l9";
        objectArray[21] = "\u001d*\"M?D\u0014(7=\"R\u0016w#T!(F.8\u0004:W\u000b,4TE";
        objectArray[22] = "\u001cI]ft-\u0015KH\u0016` \u0016\u0011VA7xCI\u0001\u0016i}\u001c\u0005@z`\u007f\t";
        objectArray[23] = ">5c\rp]77v}dP4mh*3\ba25}m\r>y~\u0011d\u000f+";
        objectArray[24] = "C\u000e}>A#J\fhNU.IVv\u0019\u0002v\u001c\t'N\\sCB`\"UqV";
        objectArray[25] = "\u001dcY\u00147L\u0014aLd#A\u0017;R3t\u0019Bd\u0002d*\u001c\u001d/D\b#\u001e\b";
        objectArray[26] = "E\u001d\u000eC`*\u0019^GA\u00064\u0016\u0002\u0001W}JB\u0000G\u0003zp@^\u0006\u000b\u0006";
        objectArray[27] = "EQ\u001cPQLII\tV;\u03edy\u0012NXE\u0014D\\M\u0000T";
        Object[] objectArray2 = objectArray;
        objectArray[28] = "vk\u001c\u000e\r\u0012zs\t\bg\u02b9J(N\u0006\u0019JwfM^\b";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$108.a(l, l2);
            object = a[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$108.a[n] = clazz = Class.forName(b[n]);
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
        Field field = Rusherhack$108.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$108.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$108.a(l, l2);
        Object object = a[n];
        if (object instanceof String) {
            String string = b[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$108.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$108.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$108.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$108.a[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$108.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$108.a[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$108.b(790025417407267L, 0L);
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
        Method method = Rusherhack$108.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$108.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$108.a(l, l2);
        Object object = a[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = b[n];
                int n3 = string2.indexOf(8);
                clazz3 = Rusherhack$108.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$108.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$108.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$108.a[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$108.b(790025417407267L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$108.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$108.a[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$108.b(790025417407267L, 0L);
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
            if (c == 'c' || c == '\u00f2' || c == '\u00de' || c == '\u00e6') {
                field = Rusherhack$108.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'c' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f2' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00de' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$108.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'W' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c6' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$108.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$108" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$108.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

