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

public final class Rusherhack$38 {
    public static final /* synthetic */ int[] field490;
    private static final Object[] a;
    private static final String[] b;

    static {
        long l = RusherhackImpl47.a(8690034905920745587L, -1236663831994774704L, MethodHandles.lookup().lookupClass()).a(24489922677453L) ^ 0x788C098E43E3L;
        a = new Object[12];
        b = new String[12];
        Rusherhack$38.a();
        field490 = new int[((CallSite)Rusherhack$38.a("n", (long)7825549706659262046L, (long)l)).length];
        try {
            Rusherhack$38.a("z", (long)7825831147592782079L, (long)l)[Rusherhack$38.a("L", (Object)Rusherhack$38.a("z", (long)7825358034845307783L, (long)l), (long)7825771846962496378L, (long)l)] = (CallSite)(3 >> 1);
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            Rusherhack$38.a("z", (long)7825831147592782079L, (long)l)[Rusherhack$38.a("L", (Object)Rusherhack$38.a("z", (long)7825305213195548416L, (long)l), (long)7825771846962496378L, (long)l)] = (CallSite)2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            Rusherhack$38.a("z", (long)7825831147592782079L, (long)l)[Rusherhack$38.a("L", (Object)Rusherhack$38.a("z", (long)7825464827001491350L, (long)l), (long)7825771846962496378L, (long)l)] = (CallSite)3;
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
            case 0 -> 33;
            case 1 -> 36;
            case 2 -> 38;
            case 3 -> 63;
            case 4 -> 39;
            case 5 -> 28;
            case 6 -> 60;
            case 7 -> 27;
            case 8 -> 17;
            case 9 -> 35;
            case 10 -> 6;
            case 11 -> 23;
            case 12 -> 52;
            case 13 -> 9;
            case 14 -> 54;
            case 15 -> 41;
            case 16 -> 14;
            case 17 -> 24;
            case 18 -> 58;
            case 19 -> 50;
            case 20 -> 21;
            case 21 -> 48;
            case 22 -> 57;
            case 23 -> 15;
            case 24 -> 25;
            case 25 -> 61;
            case 26 -> 62;
            case 27 -> 56;
            case 28 -> 46;
            case 29 -> 8;
            case 30 -> 20;
            case 31 -> 18;
            case 32 -> 55;
            case 33 -> 3;
            case 34 -> 51;
            case 35 -> 12;
            case 36 -> 53;
            case 37 -> 16;
            case 38 -> 4;
            case 39 -> 13;
            case 40 -> 1;
            case 41 -> 47;
            case 42 -> 40;
            case 43 -> 19;
            case 44 -> 10;
            case 45 -> 37;
            case 46 -> 26;
            case 47 -> 32;
            case 48 -> 45;
            case 49 -> 7;
            case 50 -> 2;
            case 51 -> 5;
            case 52 -> 11;
            case 53 -> 31;
            case 54 -> 29;
            case 55 -> 30;
            case 56 -> 42;
            case 57 -> 34;
            case 58 -> 0;
            case 59 -> 22;
            case 60 -> 44;
            case 61 -> 59;
            case 62 -> 43;
            default -> 49;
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
        Rusherhack$38.b[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = a;
        a[0] = "VY\u0017\u000fy#VY\u0000Su,L\u0012\u0000Mu9KcQ\u0012-n[P\u0002Rg\u0015\n\bS";
        objectArray[1] = "ig\u0003Z\u0007H_B\u0003Z\u0010\u0014SM\u0019\u0011\u0010\nSX\u001e`AU\u000b\u000f\u000eS\u0012\u0015At_\u000bC]";
        objectArray[2] = Integer.TYPE;
        Rusherhack$38.b[2] = "java/lang/Integer";
        objectArray[3] = "\u0005\u0000(\u0015={\u0019\u001a*I'o\t\u0019aX#g\u000f\u001c;\u0015&c\u001a\u001ea\u0531";
        objectArray[4] = "\u0011\u000e";
        objectArray[5] = "\u0018\u000f&N90\u0013\u00007\u0001X>\u0018\u000b3[";
        objectArray[6] = "\f\u0017ToHZVUYSC\\\u0001J[:@&TKP(G\u001a\u0002ZLo$";
        objectArray[7] = ";b\u0003E3(zgB\u0010R\u0430\u0001:\b\u0010;3~;\u001d\u001c;";
        objectArray[8] = "5\u000f_{B~oMRG@c9WZ\u0010\u00179o\n6&\u0012kh_J|Pf";
        objectArray[9] = "WR}W4\u001a\r\u0010pk6\u0007[\nx<a]\rU\u0014\nd\u000f\n\u0002hP&\u0002";
        objectArray[10] = "\"\\\u0018Iu,x\u001e\u0015uw1.\u0004\u001d\" kxZq\u0014%9\u007f\f\rNg4";
        Object[] objectArray2 = objectArray;
        objectArray[11] = "a=\u0000N\u0003S;\u007f\rr\u0011Fd|\u0004\to\u00161qW\u0013\nI~gSr";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$38.a(l, l2);
            object = a[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$38.a[n] = clazz = Class.forName(b[n]);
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
        Field field = Rusherhack$38.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$38.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$38.a(l, l2);
        Object object = a[n];
        if (object instanceof String) {
            String string = b[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$38.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$38.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$38.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$38.a[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$38.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$38.a[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$38.b(351877205021418L, 0L);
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
        Method method = Rusherhack$38.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$38.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$38.a(l, l2);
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
                clazz3 = Rusherhack$38.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$38.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$38.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$38.a[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$38.b(351877205021418L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$38.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$38.a[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$38.b(351877205021418L, 0L);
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
            if (c == '\u00ed' || c == '\u00f0' || c == 'z' || c == '\u00f1') {
                field = Rusherhack$38.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ed' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f0' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'z' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$38.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'L' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'n' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$38.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$38" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$38.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

