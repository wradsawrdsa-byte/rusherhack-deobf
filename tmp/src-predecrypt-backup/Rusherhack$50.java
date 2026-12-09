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

public final class Rusherhack$50 {
    public static final /* synthetic */ int[] field517;
    private static final Object[] a;
    private static final String[] b;

    static {
        long l = RusherhackImpl47.a(7288166994859798914L, -1523241149802734676L, MethodHandles.lookup().lookupClass()).a(157806133607054L) ^ 0x2B80308B02B1L;
        a = new Object[11];
        b = new String[11];
        Rusherhack$50.a();
        field517 = new int[((CallSite)Rusherhack$50.a("D", (long)-5402972057534522519L, (long)l)).length];
        try {
            Rusherhack$50.a("S", (long)-5402993724668145708L, (long)l)[Rusherhack$50.a("\u00f6", (Object)Rusherhack$50.a("S", (long)-5402266332521360136L, (long)l), (long)-5402346318541022666L, (long)l)] = (CallSite)(3 >> 1);
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            Rusherhack$50.a("S", (long)-5402993724668145708L, (long)l)[Rusherhack$50.a("\u00f6", (Object)Rusherhack$50.a("S", (long)-5402115899743408973L, (long)l), (long)-5402346318541022666L, (long)l)] = (CallSite)2;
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
            case 0 -> 7;
            case 1 -> 58;
            case 2 -> 8;
            case 3 -> 60;
            case 4 -> 32;
            case 5 -> 6;
            case 6 -> 22;
            case 7 -> 43;
            case 8 -> 62;
            case 9 -> 25;
            case 10 -> 35;
            case 11 -> 51;
            case 12 -> 50;
            case 13 -> 1;
            case 14 -> 47;
            case 15 -> 17;
            case 16 -> 41;
            case 17 -> 46;
            case 18 -> 31;
            case 19 -> 16;
            case 20 -> 36;
            case 21 -> 15;
            case 22 -> 38;
            case 23 -> 61;
            case 24 -> 55;
            case 25 -> 44;
            case 26 -> 54;
            case 27 -> 57;
            case 28 -> 11;
            case 29 -> 0;
            case 30 -> 14;
            case 31 -> 21;
            case 32 -> 56;
            case 33 -> 30;
            case 34 -> 3;
            case 35 -> 13;
            case 36 -> 19;
            case 37 -> 45;
            case 38 -> 42;
            case 39 -> 39;
            case 40 -> 52;
            case 41 -> 12;
            case 42 -> 23;
            case 43 -> 2;
            case 44 -> 29;
            case 45 -> 49;
            case 46 -> 40;
            case 47 -> 18;
            case 48 -> 5;
            case 49 -> 33;
            case 50 -> 53;
            case 51 -> 28;
            case 52 -> 27;
            case 53 -> 10;
            case 54 -> 59;
            case 55 -> 20;
            case 56 -> 34;
            case 57 -> 4;
            case 58 -> 48;
            case 59 -> 37;
            case 60 -> 63;
            case 61 -> 24;
            case 62 -> 26;
            default -> 9;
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
        Rusherhack$50.b[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = a;
        a[0] = "$\\4RQ|8F6\u000eKh(E}\u001fL{.\u00006\nFg?\u0000 \bBn.\u0000\u0000\bBn.";
        objectArray[1] = Integer.TYPE;
        Rusherhack$50.b[1] = "java/lang/Integer";
        objectArray[2] = "T4\u007f\u000f+m}\rc\u0015)1g\u0019s\u0016b `\nuS)5j\u0016dS?7n\u001fuS\u001f7n\u001fuF";
        objectArray[3] = " qK\u00053`<kIY)t,h\u0002H-|*mX\u0005(x?o\u0002\u01df";
        objectArray[4] = "w%";
        objectArray[5] = "#NK\u000f!\u001d(AZ@@\u0013#J^\u001a";
        objectArray[6] = "F\u0001EcW%\u0015\u001dV\\D#K\u001eI':sB\u0019\u00148E)\u001e\u0019Z\\";
        objectArray[7] = "d,[R\u000b.1jMJy\u04e6^nPE\u001f\u007f.9\u0017Y\u0013";
        objectArray[8] = "\u0017\u0003\u007f\u007fH\u0000D\u001fl@}53aw\"DP\u0013\u000e$>W";
        objectArray[9] = "qV4%_h\"J'\u001aU}tU3sV\u0007!_>aJy\u007fJ)s2";
        Object[] objectArray2 = objectArray;
        objectArray[10] = ")!\u0019pp\u007fz=\nOEW\u001b\u001fx&\u007fq\u007f.\u0017ucb";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$50.a(l, l2);
            object = a[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$50.a[n] = clazz = Class.forName(b[n]);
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
        Field field = Rusherhack$50.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$50.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$50.a(l, l2);
        Object object = a[n];
        if (object instanceof String) {
            String string = b[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$50.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$50.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$50.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$50.a[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$50.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$50.a[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$50.b(421062659592710L, 0L);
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
        Method method = Rusherhack$50.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$50.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$50.a(l, l2);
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
                clazz3 = Rusherhack$50.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$50.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$50.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$50.a[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$50.b(421062659592710L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$50.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$50.a[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$50.b(421062659592710L, 0L);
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
            if (c == '\u00f9' || c == '\u00ca' || c == 'S' || c == 'B') {
                field = Rusherhack$50.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f9' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ca' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'S' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$50.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'D' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$50.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$50" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$50.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

