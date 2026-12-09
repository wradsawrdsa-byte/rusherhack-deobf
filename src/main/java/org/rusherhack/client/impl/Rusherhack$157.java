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

public final class Rusherhack$157 {
    public static final /* synthetic */ int[] method46;
    public static final /* synthetic */ int[] field583;
    private static final Object[] a;
    private static final String[] b;

    static {
        long l = RusherhackImpl47.a(5744096025837501903L, 5404757185900287823L, MethodHandles.lookup().lookupClass()).a(263571885882805L) ^ 0x269DDF3D4DF3L;
        a = new Object[19];
        b = new String[19];
        Rusherhack$157.a();
        field583 = new int[((CallSite)Rusherhack$157.a("Y", (long)2196599713617956735L, (long)l)).length];
        try {
            Rusherhack$157.a("s", (long)2196316097789596284L, (long)l)[Rusherhack$157.a("\u00da", (Object)Rusherhack$157.a("s", (long)2196226033408588505L, (long)l), (long)2196173311472316906L, (long)l)] = (CallSite)(3 & 5);
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            Rusherhack$157.a("s", (long)2196316097789596284L, (long)l)[Rusherhack$157.a("\u00da", (Object)Rusherhack$157.a("s", (long)2196528980908835490L, (long)l), (long)2196173311472316906L, (long)l)] = (CallSite)2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        method46 = new int[((CallSite)Rusherhack$157.a("Y", (long)2196422189741090035L, (long)l)).length];
        try {
            Rusherhack$157.a("s", (long)2196655889791440425L, (long)l)[Rusherhack$157.a("\u00da", (Object)Rusherhack$157.a("s", (long)2196776212850228561L, (long)l), (long)2196389994393765485L, (long)l)] = (CallSite)(5 >> 2);
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            Rusherhack$157.a("s", (long)2196655889791440425L, (long)l)[Rusherhack$157.a("\u00da", (Object)Rusherhack$157.a("s", (long)2196749532553773407L, (long)l), (long)2196389994393765485L, (long)l)] = (CallSite)2;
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
            case 0 -> 53;
            case 1 -> 25;
            case 2 -> 51;
            case 3 -> 6;
            case 4 -> 21;
            case 5 -> 36;
            case 6 -> 49;
            case 7 -> 10;
            case 8 -> 41;
            case 9 -> 63;
            case 10 -> 28;
            case 11 -> 57;
            case 12 -> 2;
            case 13 -> 11;
            case 14 -> 13;
            case 15 -> 20;
            case 16 -> 22;
            case 17 -> 14;
            case 18 -> 7;
            case 19 -> 16;
            case 20 -> 23;
            case 21 -> 1;
            case 22 -> 55;
            case 23 -> 39;
            case 24 -> 12;
            case 25 -> 33;
            case 26 -> 9;
            case 27 -> 34;
            case 28 -> 38;
            case 29 -> 43;
            case 30 -> 32;
            case 31 -> 3;
            case 32 -> 40;
            case 33 -> 26;
            case 34 -> 27;
            case 35 -> 35;
            case 36 -> 15;
            case 37 -> 59;
            case 38 -> 60;
            case 39 -> 45;
            case 40 -> 30;
            case 41 -> 48;
            case 42 -> 24;
            case 43 -> 62;
            case 44 -> 56;
            case 45 -> 17;
            case 46 -> 4;
            case 47 -> 31;
            case 48 -> 50;
            case 49 -> 8;
            case 50 -> 47;
            case 51 -> 52;
            case 52 -> 58;
            case 53 -> 19;
            case 54 -> 61;
            case 55 -> 29;
            case 56 -> 42;
            case 57 -> 5;
            case 58 -> 37;
            case 59 -> 44;
            case 60 -> 54;
            case 61 -> 18;
            case 62 -> 0;
            default -> 46;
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
        Rusherhack$157.b[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = a;
        a[0] = "\u000bLD\u001cd3\u000bLS@h<\u0011\u0007S^h)\u0016v\u0001\u0000?b";
        objectArray[1] = Integer.TYPE;
        Rusherhack$157.b[1] = "java/lang/Integer";
        objectArray[2] = "/I6J=03S4\u0016'$#P\u007f\u0007#,%U%J&(0W\u007f\u03f4";
        objectArray[3] = "\u0016D";
        objectArray[4] = "\tVZs\t\t\tVM/\u0005\u0006\u0013\u001dM1\u0005\u0013\u0014l\u001cePXCPB<\u0017\u00138\u0001\u0016i]";
        objectArray[5] = "\u0019Um\u0011b^/pm\u0011u\u0002#\u007fwZu\u001c#jp+$Hv!'\u0017z\u00111j\\F.D{\"";
        objectArray[6] = "EijMOXsLjMX\u0004\u007fCp\u0006X\u001a\u007fVww\nD(\u001d?";
        objectArray[7] = "\u001a\u000f";
        objectArray[8] = "Dw2\u0000Q%Ox#O0+Ds'\u0015";
        objectArray[9] = "4\u0006\u0005]21&\tG<<t8\u0006\u001eU?\u000em\u000bC[ hi\u001f\u0004^[";
        objectArray[10] = "Y\u001fsCp^K\u00101\"w\u0000T\u001abu$Q\u0001N\u000eBx\u001cX\u00171Pw^";
        objectArray[11] = ">\u0001/g\u000e\u0015?\u000b.vs\u0574\u0007Yk5\u0016\u0013\u007f^xm\b";
        objectArray[12] = "7YN~\u000f\bv\\\u001b9w\u000bv\u000bF!\u001e\b\f^K|\u0010\u0017jZ_;\u0015l";
        objectArray[13] = "j\u0016>B\u0002d+\u0013k\u0005z~8L*\u0016\u0001\u0000m\u0014&B\u0005>!N*\u0011z";
        objectArray[14] = "#\u00137*m\u001a1\u001cuKjD.\u0016&\u001c9\u0015zJJ+eX\"\u001bu9j\u001a";
        objectArray[15] = "9?7=d]+0u\\s\u000b=#''\r^21zcm\u000bdg*\\";
        objectArray[16] = "\u001e\"9)\u0001G\u001f(88|\u047d'z}{\u0019A_}n#\u0007";
        objectArray[17] = "Lw*\u0016W|\rr\u007fQ/v\u0016$'Cx!Mxs\u0012/#I zWKbLu=";
        Object[] objectArray2 = objectArray;
        objectArray[18] = "*\"*)2Ik'\u007fnJCpq'|\u001d\u0014+-s)J\u0016/uzh.W* =";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$157.a(l, l2);
            object = a[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$157.a[n] = clazz = Class.forName(b[n]);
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
        Field field = Rusherhack$157.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$157.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$157.a(l, l2);
        Object object = a[n];
        if (object instanceof String) {
            String string = b[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$157.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$157.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$157.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$157.a[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$157.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$157.a[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$157.b(631199854578141L, 0L);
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
        Method method = Rusherhack$157.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$157.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$157.a(l, l2);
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
                clazz3 = Rusherhack$157.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$157.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$157.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$157.a[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$157.b(631199854578141L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$157.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$157.a[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$157.b(631199854578141L, 0L);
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
            if (c == 'p' || c == 'A' || c == 's' || c == 'i') {
                field = Rusherhack$157.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'p' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'A' ? lookup.findSetter(clazz, string2, clazz2) : (c == 's' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$157.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00da' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'Y' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$157.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$157" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$157.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

