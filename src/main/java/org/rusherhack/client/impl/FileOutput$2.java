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
import java.nio.file.Path;
import java.text.SimpleDateFormat;
import org.rusherhack.client.impl.Logger$2;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.logging.output.FileOutput;
import org.rusherhack.local.LocalAccess;

public final class FileOutput$2
extends FileOutput {
    private static final long a = RusherhackImpl47.a(-8286865850815145506L, 5560366497674266518L, MethodHandles.lookup().lookupClass()).a(211299580865345L);
    private static final Object[] m = new Object[4];
    private static final String[] n = new String[4];

    public FileOutput$2(Logger$2 c_CEA48F, Path object) {
        FileOutput$2 c_A36F44 = object2;
        Object object2 = object;
        object = c_A36F44;
    }

    @Override
    public SimpleDateFormat getTimestampFormat() {
        long l = a ^ 0x5E1DFA682642L;
        return Logger$2.field543;
    }

    static {
        FileOutput$2.b();
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (FileOutput$2.n[n3] != null) {
            return n3;
        }
        Object object = m[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 40;
            case 1 -> 36;
            case 2 -> 43;
            case 3 -> 48;
            case 4 -> 11;
            case 5 -> 57;
            case 6 -> 42;
            case 7 -> 27;
            case 8 -> 59;
            case 9 -> 61;
            case 10 -> 53;
            case 11 -> 38;
            case 12 -> 18;
            case 13 -> 37;
            case 14 -> 9;
            case 15 -> 41;
            case 16 -> 1;
            case 17 -> 2;
            case 18 -> 50;
            case 19 -> 14;
            case 20 -> 44;
            case 21 -> 55;
            case 22 -> 0;
            case 23 -> 34;
            case 24 -> 16;
            case 25 -> 7;
            case 26 -> 39;
            case 27 -> 4;
            case 28 -> 25;
            case 29 -> 63;
            case 30 -> 24;
            case 31 -> 58;
            case 32 -> 26;
            case 33 -> 33;
            case 34 -> 35;
            case 35 -> 56;
            case 36 -> 32;
            case 37 -> 62;
            case 38 -> 22;
            case 39 -> 52;
            case 40 -> 20;
            case 41 -> 47;
            case 42 -> 3;
            case 43 -> 30;
            case 44 -> 49;
            case 45 -> 10;
            case 46 -> 8;
            case 47 -> 15;
            case 48 -> 21;
            case 49 -> 6;
            case 50 -> 45;
            case 51 -> 23;
            case 52 -> 31;
            case 53 -> 28;
            case 54 -> 19;
            case 55 -> 12;
            case 56 -> 60;
            case 57 -> 13;
            case 58 -> 54;
            case 59 -> 17;
            case 60 -> 46;
            case 61 -> 29;
            case 62 -> 51;
            default -> 5;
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
        FileOutput$2.n[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = m;
        m[0] = "\u001b8z\u000fc\u000b\u0007\"xSy\u001f\u0017!3B}\u0017\u0011$i\u000fx\u0013\u0004&3\u0157";
        objectArray[1] = "Xb>\u0018_.W{<W\"3_s$\u001c5;Ff\u000e\u0016\u00037Sw";
        objectArray[2] = "\u00009\u0005^<\u0006\u000b6\u0014\u0011]\b\u0000=\u0010K";
        Object[] objectArray2 = objectArray;
        objectArray[3] = "C\u000f\u0013gDXB\u0003M\r\u04a3h_\u0015\u0010=\u001aQV\u000e\u0013";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = FileOutput$2.e(l, l2);
            object = m[n];
            try {
                if (!(object instanceof String)) break block2;
                FileOutput$2.m[n] = clazz = Class.forName(FileOutput$2.n[n]);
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
        Field field = FileOutput$2.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = FileOutput$2.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = FileOutput$2.e(l, l2);
        Object object = m[n];
        if (object instanceof String) {
            String string = FileOutput$2.n[n];
            int n2 = string.indexOf(8);
            Class clazz = FileOutput$2.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = FileOutput$2.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = FileOutput$2.c(clazz3, string2, clazz2)) != null) {
                    FileOutput$2.m[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = FileOutput$2.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        FileOutput$2.m[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = FileOutput$2.f(155104246097186L, 0L);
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
        Method method = FileOutput$2.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = FileOutput$2.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = FileOutput$2.e(l, l2);
        Object object = m[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = FileOutput$2.n[n];
                int n3 = string2.indexOf(8);
                clazz3 = FileOutput$2.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = FileOutput$2.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = FileOutput$2.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        FileOutput$2.m[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = FileOutput$2.f(155104246097186L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = FileOutput$2.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        FileOutput$2.m[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = FileOutput$2.f(155104246097186L, 0L);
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
            if (c == 'y' || c == '\u00e6' || c == 'W' || c == '\u00d1') {
                field = FileOutput$2.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'y' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e6' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'W' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = FileOutput$2.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fc' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'k' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = FileOutput$2.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/FileOutput$2" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(FileOutput$2.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T b(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
}

