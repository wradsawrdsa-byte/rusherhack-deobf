/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.command.exceptions;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.exceptions.CommandException;
import org.rusherhack.local.LocalAccess;

public class ArgumentException
extends CommandException {
    private static final long a = RusherhackImpl47.a(-8301310164363696188L, -7114449478711389209L, MethodHandles.lookup().lookupClass()).a(43852690410939L);
    private static final Object[] c = new Object[7];
    private static final String[] d = new String[7];

    @Override
    public boolean shouldPrintSyntax() {
        long l = a ^ 0x50EEF700245AL;
        try {
            if (this.getContext() != null) {
                return (4 ^ 5) != 0;
            }
        }
        catch (class_151 class_1512) {
            throw ArgumentException.a(class_1512);
        }
        return false;
    }

    public ArgumentException(String string, Throwable throwable) {
        super(string, throwable2);
        ArgumentException argumentException = throwable2;
        Throwable throwable2 = throwable;
        throwable = argumentException;
    }

    public ArgumentException(String object) {
        ArgumentException argumentException = object2;
        Object object2 = object;
        object = argumentException;
    }

    static {
        ArgumentException.b();
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int e(long l, long l2) {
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
            case 0 -> 10;
            case 1 -> 13;
            case 2 -> 32;
            case 3 -> 7;
            case 4 -> 62;
            case 5 -> 0;
            case 6 -> 59;
            case 7 -> 20;
            case 8 -> 40;
            case 9 -> 34;
            case 10 -> 15;
            case 11 -> 1;
            case 12 -> 42;
            case 13 -> 25;
            case 14 -> 41;
            case 15 -> 51;
            case 16 -> 27;
            case 17 -> 39;
            case 18 -> 28;
            case 19 -> 6;
            case 20 -> 47;
            case 21 -> 61;
            case 22 -> 37;
            case 23 -> 4;
            case 24 -> 56;
            case 25 -> 43;
            case 26 -> 60;
            case 27 -> 57;
            case 28 -> 35;
            case 29 -> 36;
            case 30 -> 16;
            case 31 -> 21;
            case 32 -> 24;
            case 33 -> 55;
            case 34 -> 63;
            case 35 -> 22;
            case 36 -> 30;
            case 37 -> 44;
            case 38 -> 46;
            case 39 -> 2;
            case 40 -> 8;
            case 41 -> 23;
            case 42 -> 50;
            case 43 -> 5;
            case 44 -> 29;
            case 45 -> 33;
            case 46 -> 9;
            case 47 -> 58;
            case 48 -> 19;
            case 49 -> 52;
            case 50 -> 11;
            case 51 -> 18;
            case 52 -> 17;
            case 53 -> 48;
            case 54 -> 3;
            case 55 -> 38;
            case 56 -> 45;
            case 57 -> 54;
            case 58 -> 53;
            case 59 -> 31;
            case 60 -> 26;
            case 61 -> 14;
            case 62 -> 12;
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
        ArgumentException.d[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = c;
        c[0] = "f\u0012m\u001f$\u0016z\boC>\u0002j\u000b$R9\u0011lNi^;\u000eh\u000en\u001f3\u001bj\u0005zE?\fg\u0013$p$\u0004|\ro_\"&q\u0003oA\"\nf\u000e";
        objectArray[1] = "\u0007^r\u0015\u000e@\u0007^eI\u0002O\u001d\u0015eW\u0002Z\u001ad7\u000eR";
        objectArray[2] = "NG1>VvR]3bLbB^xsKqD\u001b5\u007fIn@[2>A{BP&dMlOFxSKnLT8ta{BP&dMlO";
        objectArray[3] = "(bi5Zx4xki@l${ xG\u007f\">mtE`&~j5X\u007f(skh[d)w XG`*q`\u007fx\u007f(skh[d)w]rFf";
        objectArray[4] = "\u001fRN)\u0019m\u0014]_fxc\u001fV[<";
        objectArray[5] = "C-\u0000\u000f\u0005d\u0013.\u001fd\u001e\u0002\u0013*\u001a\u0018\u0014lL-[\bw;\u0013o\u001a\u0007\u0019d\u0014.\nd";
        Object[] objectArray2 = objectArray;
        objectArray[6] = "\u0014\u0014,\u001fo^R\u001c Z\u0016\u000b@\u0007\u0005@p\u0018@\u000b2',\u0005@A,Ud\u0016P\u0001N";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ArgumentException.e(l, l2);
            object = c[n];
            try {
                if (!(object instanceof String)) break block2;
                ArgumentException.c[n] = clazz = Class.forName(d[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field c(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field d(Class clazz, String string, Class clazz2) {
        Field field = ArgumentException.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ArgumentException.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = ArgumentException.e(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            String string = d[n];
            int n2 = string.indexOf(8);
            Class clazz = ArgumentException.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ArgumentException.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ArgumentException.c(clazz3, string2, clazz2)) != null) {
                    ArgumentException.c[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ArgumentException.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ArgumentException.c[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ArgumentException.f(339151190255642L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method c(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method d(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = ArgumentException.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ArgumentException.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = ArgumentException.e(l, l2);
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
                clazz3 = ArgumentException.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ArgumentException.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ArgumentException.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        ArgumentException.c[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ArgumentException.f(339151190255642L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ArgumentException.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ArgumentException.c[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ArgumentException.f(339151190255642L, 0L);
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

    private static MethodHandle b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00e8' || c == 'B' || c == '\u00e5' || c == 'K') {
                field = ArgumentException.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e8' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'B' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e5' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ArgumentException.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00dc' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00a5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ArgumentException.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/command/exceptions/ArgumentException" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ArgumentException.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}

