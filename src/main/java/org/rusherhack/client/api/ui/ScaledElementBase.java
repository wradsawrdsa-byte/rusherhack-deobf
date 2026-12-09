/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.ui;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public abstract class ScaledElementBase
extends ElementBase {
    private static boolean field259;
    private static final long i;
    private static final Object[] D;
    private static final String[] E;

    public double getScaledHeight() {
        long l = i ^ 0x476E727206E7L;
        return this.getHeight() * this.getScale();
    }

    public double getScaledWidth() {
        long l = i ^ 0x207B0DB039FBL;
        return this.getWidth() * this.getScale();
    }

    public double getScale() {
        return 1.0;
    }

    public static void field633(boolean bl) {
        field259 = bl;
    }

    public static boolean field84() {
        return field259;
    }

    public static boolean invoke96() {
        boolean bl = ScaledElementBase.field84();
        try {
            if (!bl) {
                return true;
            }
        }
        catch (class_151 class_1512) {
            throw ScaledElementBase.c(class_1512);
        }
        return false;
    }

    static {
        i = RusherhackImpl47.a(6996241656033701684L, -3443657332895927196L, MethodHandles.lookup().lookupClass()).a(151857562238671L);
        long l = i ^ 0x5D152F33E394L;
        D = new Object[11];
        E = new String[11];
        ScaledElementBase.i();
        if (!ScaledElementBase.field84()) {
            ScaledElementBase.field633(true);
        }
    }

    private static class_151 c(class_151 class_1512) {
        return class_1512;
    }

    private static int G(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (E[n3] != null) {
            return n3;
        }
        Object object = D[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 37;
            case 1 -> 23;
            case 2 -> 56;
            case 3 -> 54;
            case 4 -> 61;
            case 5 -> 45;
            case 6 -> 46;
            case 7 -> 1;
            case 8 -> 39;
            case 9 -> 0;
            case 10 -> 10;
            case 11 -> 63;
            case 12 -> 21;
            case 13 -> 26;
            case 14 -> 25;
            case 15 -> 35;
            case 16 -> 32;
            case 17 -> 30;
            case 18 -> 44;
            case 19 -> 8;
            case 20 -> 6;
            case 21 -> 14;
            case 22 -> 12;
            case 23 -> 50;
            case 24 -> 2;
            case 25 -> 43;
            case 26 -> 60;
            case 27 -> 62;
            case 28 -> 42;
            case 29 -> 15;
            case 30 -> 49;
            case 31 -> 57;
            case 32 -> 9;
            case 33 -> 24;
            case 34 -> 48;
            case 35 -> 16;
            case 36 -> 31;
            case 37 -> 5;
            case 38 -> 27;
            case 39 -> 34;
            case 40 -> 29;
            case 41 -> 52;
            case 42 -> 41;
            case 43 -> 22;
            case 44 -> 18;
            case 45 -> 40;
            case 46 -> 3;
            case 47 -> 13;
            case 48 -> 19;
            case 49 -> 20;
            case 50 -> 4;
            case 51 -> 36;
            case 52 -> 58;
            case 53 -> 7;
            case 54 -> 55;
            case 55 -> 11;
            case 56 -> 38;
            case 57 -> 33;
            case 58 -> 47;
            case 59 -> 53;
            case 60 -> 51;
            case 61 -> 17;
            case 62 -> 28;
            default -> 59;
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
        ScaledElementBase.E[n3] = new String(cArray);
        return n3;
    }

    private static void i() {
        Object[] objectArray = D;
        D[0] = "Q\"O\u001dZ\u001fM8MA@\u000b];\u0006PD\u0003[>\\\u001dI\u001aW~]Z\u00069]1DVL/R5EVF\u001e|1[V";
        objectArray[1] = Double.TYPE;
        ScaledElementBase.E[1] = "java/lang/Double";
        objectArray[2] = "mm84Okqw:hU\u007fatqyQwgq+4\\nk1*s\u0013[nz2\u007fSj@~,\u007f";
        objectArray[3] = Boolean.TYPE;
        ScaledElementBase.E[3] = "java/lang/Boolean";
        objectArray[4] = Void.TYPE;
        ScaledElementBase.E[4] = "java/lang/Void";
        objectArray[5] = "\rG\u001d;v>\u0006H\ft\u00170\rC\b.";
        objectArray[6] = "#\"T0SPs#Z_\u055d t J!MCu0E8+\u001bvi\f$T[*+\u000f_";
        objectArray[7] = "@mV\u000f|R\u0010lX`kOQM^\t`O-jTYdFV/H\u001e\u0004";
        objectArray[8] = "k-52\u0003\b()m7y\u0001?1\u000f?\u0015\u00122M,?@\u000e66i#\u0007n";
        objectArray[9] = "\bZD6<gK^\u001c3Fn\\Fa7'nQF!&'8Q^Zc;\u007f1";
        Object[] objectArray2 = objectArray;
        objectArray[10] = "\u0013O6\u0007n\u001bCN8h\u013ckDM(\u0016p\bE]'\u000f\u0016";
    }

    private static Class H(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ScaledElementBase.G(l, l2);
            object = D[n];
            try {
                if (!(object instanceof String)) break block2;
                ScaledElementBase.D[n] = clazz = Class.forName(E[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field q(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field r(Class clazz, String string, Class clazz2) {
        Field field = ScaledElementBase.q(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ScaledElementBase.r(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field I(long l, long l2) {
        int n = ScaledElementBase.G(l, l2);
        Object object = D[n];
        if (object instanceof String) {
            String string = E[n];
            int n2 = string.indexOf(8);
            Class clazz = ScaledElementBase.H(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ScaledElementBase.H(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ScaledElementBase.q(clazz3, string2, clazz2)) != null) {
                    ScaledElementBase.D[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ScaledElementBase.r(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ScaledElementBase.D[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ScaledElementBase.H(397053165668878L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method q(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method r(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = ScaledElementBase.q(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ScaledElementBase.r(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method J(long l, long l2) {
        int n = ScaledElementBase.G(l, l2);
        Object object = D[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = E[n];
                int n3 = string2.indexOf(8);
                clazz3 = ScaledElementBase.H(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ScaledElementBase.H(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ScaledElementBase.q(clazz, string, clazz2, n2, classArray2)) != null) {
                        ScaledElementBase.D[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ScaledElementBase.H(397053165668878L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ScaledElementBase.r(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ScaledElementBase.D[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ScaledElementBase.H(397053165668878L, 0L);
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

    private static MethodHandle i(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00f4' || c == 'n' || c == 'V' || c == '\u00e2') {
                field = ScaledElementBase.I(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f4' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'n' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'V' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ScaledElementBase.J(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'y' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c2' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object i(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ScaledElementBase.i(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite n(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/ui/ScaledElementBase" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ScaledElementBase.class, "i", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T i(Object... args) { return null; }
    static <T> T n(Object... args) { return null; }
}

