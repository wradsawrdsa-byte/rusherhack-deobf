/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.interfaces;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.window.ResizeableWindow;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public interface INamed {
    public static final long cb = RusherhackImpl47.a(-354638378735595398L, -2169952997939256122L, MethodHandles.lookup().lookupClass()).a(127077816187685L);
    public static final Object[] tb = new Object[11];
    public static final String[] ub = new String[11];

    default public String getDisplayName() {
        long l = cb ^ 0x6592C3841596L;
        return this.getName();
    }

    public String getName();

    default public String[] getAliases() {
        int n = 0;
        String string = null;
        String string2 = null;
        block5: {
            block6: {
                long l = cb ^ 0x30990E105677L;
                INamed iNamed = string2;
                INamed iNamed2 = iNamed;
                string2 = iNamed2.getName();
                string = iNamed2.getDisplayName();
                String string3 = ResizeableWindow.field204();
                try {
                    try {
                        n = string2.equals(string);
                        if (string3 != null) break block5;
                        if (n != 0) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw INamed.g(class_1512);
                    }
                    String[] stringArray = new String[2 ^ 3];
                    stringArray[3 ^ 3] = string2;
                    return stringArray = null;
                }
                catch (class_151 class_1513) {
                    throw INamed.g(class_1513);
                }
            }
            n = 2;
        }
        String[] stringArray = new String[n];
        stringArray[2 & 5] = string2;
        stringArray[2 ^ 3] = string;
        return stringArray = null;
    }

    // [decompilation] static initialiser removed: illegal in interfaces

    private static class_151 g(class_151 class_1512) {
        return class_1512 = null;
    }

    private static int y(long l, long l2) {
        int n = 0;
        int n2 = 0;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (ub[n3] != null) {
            return n3 = null;
        }
        Object object = tb[n3];
        if (!(object instanceof String)) {
            return n3 = null;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 44;
            case 1 -> 12;
            case 2 -> 21;
            case 3 -> 57;
            case 4 -> 38;
            case 5 -> 45;
            case 6 -> 15;
            case 7 -> 18;
            case 8 -> 46;
            case 9 -> 56;
            case 10 -> 22;
            case 11 -> 7;
            case 12 -> 52;
            case 13 -> 55;
            case 14 -> 17;
            case 15 -> 20;
            case 16 -> 31;
            case 17 -> 32;
            case 18 -> 29;
            case 19 -> 42;
            case 20 -> 0;
            case 21 -> 60;
            case 22 -> 53;
            case 23 -> 27;
            case 24 -> 62;
            case 25 -> 39;
            case 26 -> 9;
            case 27 -> 36;
            case 28 -> 43;
            case 29 -> 49;
            case 30 -> 4;
            case 31 -> 50;
            case 32 -> 59;
            case 33 -> 54;
            case 34 -> 6;
            case 35 -> 40;
            case 36 -> 63;
            case 37 -> 30;
            case 38 -> 51;
            case 39 -> 5;
            case 40 -> 16;
            case 41 -> 14;
            case 42 -> 11;
            case 43 -> 2;
            case 44 -> 48;
            case 45 -> 13;
            case 46 -> 24;
            case 47 -> 19;
            case 48 -> 1;
            case 49 -> 8;
            case 50 -> 33;
            case 51 -> 47;
            case 52 -> 41;
            case 53 -> 10;
            case 54 -> 3;
            case 55 -> 23;
            case 56 -> 37;
            case 57 -> 26;
            case 58 -> 25;
            case 59 -> 35;
            case 60 -> 34;
            case 61 -> 58;
            case 62 -> 28;
            default -> 61;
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
        INamed.ub[n3] = new String(cArray);
        return n3 = null;
    }

    private static void g() {
        Object[] objectArray = tb;
        tb[0] = "EE\u0019ZV\\Y_\u001b\u0006LHI\\P\u0017K[O\u0019\u0017\u001aPLXQ\u001f\u0017AZ\u0004~0\u0015ILN";
        objectArray[1] = "\u001fHj\u0002\u0010V\u0014G{MmN\u0007@r\u0004";
        objectArray[2] = "mSG\u001csHmSP@\u007fGw\u0018P^\u007fRpi\u0002\u0007/";
        objectArray[3] = "_\u0002}]\fnC\u0018\u007f\u0001\u0016zS\u001b4\u0010\u0012rU\u001en]\u001fkY^|\u0016\u001foE\u0002\u007f]\tr^\u0014u\u0004PIU\u0003s\t\u001bzR\u001c\u007f$\u0017uT\u001fm";
        objectArray[4] = "\u0016#\u0012\u0013Hk\u001d,\u0003\\)e\u0016'\u0007\u0006";
        objectArray[5] = Boolean.TYPE;
        INamed.ub[5] = "java/lang/Boolean";
        objectArray[6] = "\u0003_\u0004$G&J]\u0000]\u0018J\u0003\u0007\u0006=\u00126\u0006\u001a[1wsX^]8\u000bvE\u0003Q]";
        objectArray[7] = "\fb\u0014f)p\u0006?Pk\u0015\u01fe6;UmpeS:\u000bnm\u001f";
        objectArray[8] = "}\n\u001e.\"D|T\u001d3XL=L\u001d/#!\u007f\r\u000e,b^?T\u000ezX\u001a8ZLp$C}\u000f\u001eK";
        objectArray[9] = "\u007fx0x\u001f;6z4\u0001@::\u000ehzW3/3OhJ:F{2kJ-#zlhWW";
        Object[] objectArray2 = objectArray;
        objectArray[10] = "@X~\u0015\"b\tZzl}c\u0005$.\t\u007f\u000e@Y-\thkA\u0007.\u0014\u0012";
    }

    private static Class z(long l, long l2) {
        Object object = null;
        Class<?> clazz = null;
        block2: {
            clazz = null;
            int n = INamed.y(l, l2);
            object = tb[n];
            try {
                if (!(object instanceof String)) break block2;
                INamed.tb[n] = clazz = Class.forName(ub[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz = null;
    }

    private static Field m(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field = null;
        }
        return null;
    }

    private static Field n(Class clazz, String string, Class clazz2) {
        Field field = INamed.m(clazz, string, clazz2);
        if (field != null) {
            return field = null;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = INamed.n(classArray[i], string, clazz2);
                if (field == null) continue;
                return field = null;
            }
        }
        return null;
    }

    private static Field A(long l, long l2) {
        int n = INamed.y(l, l2);
        Object object = tb[n];
        if (object instanceof String) {
            String string = ub[n];
            int n2 = string.indexOf(8);
            Class clazz = INamed.z(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = INamed.z(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field = null;
                if ((field = INamed.m(clazz3, string2, clazz2)) != null) {
                    INamed.tb[n] = field;
                    return field = null;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = INamed.n(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        INamed.tb[n] = field;
                        return field = null;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = INamed.z(318132560857653L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method m(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method n(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = INamed.m(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method = null;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = INamed.n(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method = null;
            }
        }
        return null;
    }

    private static Method B(long l, long l2) {
        int n = INamed.y(l, l2);
        Object object = tb[n];
        if (object instanceof String) {
            Class<?>[] classArray = null;
            Class clazz = null;
            Class clazz2 = null;
            Class[] classArray2 = null;
            int n2 = 0;
            String string = null;
            Class clazz3 = null;
            block10: {
                String string2 = ub[n];
                int n3 = string2.indexOf(8);
                clazz3 = INamed.z(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = INamed.z(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = INamed.m(clazz, string, clazz2, n2, classArray2)) != null) {
                        INamed.tb[n] = classArray;
                        return classArray = null;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = INamed.z(318132560857653L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = INamed.n(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        INamed.tb[n] = method;
                        return method = null;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = INamed.z(318132560857653L, 0L);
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

    private static MethodHandle g(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'F' || c == '\u00e3' || c == '\u00d9' || c == '\u00d1') {
                field = INamed.A(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'F' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e3' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d9' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = INamed.B(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'V' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'o' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object g(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = INamed.g(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite l(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/interfaces/INamed" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite = null;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(INamed.class, "g", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T g(Object... args) { return null; }
    static <T> T l(Object... args) { return null; }
}

