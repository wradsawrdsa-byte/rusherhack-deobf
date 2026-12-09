/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.command.argument.parser;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.local.LocalAccess;

public interface IArg<T> {
    public static final List<String> EMPTY_SUGGESTIONS = null;
    public static final long b = 0L;
    public static final Object[] f = null;
    public static final String[] g = null;

    public T parse(CommandProcessingSink var1, String var2);

    default public boolean captureRemaining() {
        return (3 & 4) != 0;
    }

    // [decompilation] static initialiser removed: illegal in interfaces

    default public List<String> getSuggestions(CommandProcessingSink commandProcessingSink, CommandData$ArgumentData commandData$ArgumentData, String object) {
        long l = b ^ 0xC1582E9C74L;
        IArg iArg = object2;
        Object object2 = object;
        object = iArg;
        return EMPTY_SUGGESTIONS = null;
    }

    private static int a(long l, long l2) {
        int n = 0;
        int n2 = 0;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (g[n3] != null) {
            return n3 = null;
        }
        Object object = f[n3];
        if (!(object instanceof String)) {
            return n3 = null;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 25;
            case 1 -> 20;
            case 2 -> 41;
            case 3 -> 14;
            case 4 -> 58;
            case 5 -> 45;
            case 6 -> 27;
            case 7 -> 9;
            case 8 -> 63;
            case 9 -> 61;
            case 10 -> 10;
            case 11 -> 7;
            case 12 -> 8;
            case 13 -> 36;
            case 14 -> 4;
            case 15 -> 38;
            case 16 -> 28;
            case 17 -> 31;
            case 18 -> 42;
            case 19 -> 57;
            case 20 -> 46;
            case 21 -> 51;
            case 22 -> 21;
            case 23 -> 3;
            case 24 -> 60;
            case 25 -> 50;
            case 26 -> 16;
            case 27 -> 13;
            case 28 -> 43;
            case 29 -> 29;
            case 30 -> 22;
            case 31 -> 62;
            case 32 -> 39;
            case 33 -> 0;
            case 34 -> 54;
            case 35 -> 19;
            case 36 -> 48;
            case 37 -> 37;
            case 38 -> 52;
            case 39 -> 1;
            case 40 -> 34;
            case 41 -> 26;
            case 42 -> 5;
            case 43 -> 11;
            case 44 -> 2;
            case 45 -> 49;
            case 46 -> 55;
            case 47 -> 17;
            case 48 -> 12;
            case 49 -> 30;
            case 50 -> 44;
            case 51 -> 15;
            case 52 -> 23;
            case 53 -> 56;
            case 54 -> 35;
            case 55 -> 47;
            case 56 -> 33;
            case 57 -> 59;
            case 58 -> 18;
            case 59 -> 24;
            case 60 -> 6;
            case 61 -> 32;
            case 62 -> 53;
            default -> 40;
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
        IArg.g[n3] = new String(cArray);
        return n3 = null;
    }

    private static void a() {
        Object[] objectArray = f;
        f[0] = "\u001e\u000b\t\u0006\u0015\t\u0002\u0011\u000bZ\u000f\u001d\u0012\u0012@K\b\u000e\u0014W\rG\n\u0011\u0010\u0017\n\u0006\u0006\u000e\u0016\f\u0003M\t\b_\t\u000fZ\u0014\u0019\u0003W'i\u0015\u001b";
        objectArray[1] = "T\u0005XsU)J\rB<75M\u0010";
        objectArray[2] = "y\u0001\u0015_\u0013\u001fr\u000e\u0004\u0010r\u0011y\u0005\u0000J";
        Object[] objectArray2 = objectArray;
        objectArray[3] = "\u0015L=\"\u0002\u0000OW~[w/.q\u0013\fa79b\u000f\u0000f+1k\u0019[\u0003Z\u0006O\"'\u0001\u0014\u0019K";
    }

    private static Class b(long l, long l2) {
        Object object = null;
        Class<?> clazz = null;
        block2: {
            clazz = null;
            int n = IArg.a(l, l2);
            object = f[n];
            try {
                if (!(object instanceof String)) break block2;
                IArg.f[n] = clazz = Class.forName(g[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz = null;
    }

    private static Field a(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field = null;
        }
        return null;
    }

    private static Field b(Class clazz, String string, Class clazz2) {
        Field field = IArg.a(clazz, string, clazz2);
        if (field != null) {
            return field = null;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = IArg.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field = null;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = IArg.a(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = IArg.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = IArg.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field = null;
                if ((field = IArg.a(clazz3, string2, clazz2)) != null) {
                    IArg.f[n] = field;
                    return field = null;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = IArg.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        IArg.f[n] = field;
                        return field = null;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = IArg.b(204858990623274L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method a(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        block0: for (Method method : clazz.getDeclaredMethods()) {
            Class<?>[] classArray2 = null;
            if (!method.getName().equals(string) || method.getReturnType() != clazz2 || (classArray2 = method.getParameterTypes()).length != n) continue;
            for (int i = 0; i < n; ++i) {
                if (classArray2[i] != classArray[i]) continue block0;
            }
            return method = null;
        }
        return null;
    }

    private static Method b(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = IArg.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method = null;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = IArg.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method = null;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = IArg.a(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            Class<?>[] classArray = null;
            Class clazz = null;
            Class clazz2 = null;
            Class[] classArray2 = null;
            int n2 = 0;
            String string = null;
            Class clazz3 = null;
            block10: {
                String string2 = g[n];
                int n3 = string2.indexOf(8);
                clazz3 = IArg.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = IArg.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = IArg.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        IArg.f[n] = classArray;
                        return classArray = null;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = IArg.b(204858990623274L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = IArg.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        IArg.f[n] = method;
                        return method = null;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = IArg.b(204858990623274L, 0L);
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
            if (c == '\u00aa' || c == '\u00c3' || c == '\u00c1' || c == '\u00c2') {
                field = IArg.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00aa' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c3' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c1' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = IArg.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00dd' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e0' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = IArg.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/command/argument/parser/IArg" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite = null;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(IArg.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}

