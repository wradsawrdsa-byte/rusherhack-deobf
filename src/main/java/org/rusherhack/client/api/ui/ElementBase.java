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
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public abstract class ElementBase {
    private double invoke14;
    private double field25;
    private static String field592;
    private static final long h;
    private static final Object[] z;
    private static final String[] B;

    public static String $(String string) {
        long l = h ^ 0x1370D3C4DFC3L;
        String string2 = string;
        int n = string2.length();
        int n2 = n - (5 >> 2);
        char[] cArray = new char[n];
        int n3 = 4 << 4 ^ 5;
        int unused0 = (3 ^ 5) << 4 ^ (2 ^ 5) << (4 ^ 5);
        int n4 = n2;
        int n5 = 2 << 3 ^ 4;
        try {
            while (true) {
                try {
                    if (n4 < 0) break;
                    int n6 = n2--;
                    cArray[n6] = (char)(string2.charAt(n6) ^ n5);
                    if (n2 < 0) break;
                }
                catch (class_151 class_1512) {
                    throw ElementBase.d(class_1512);
                }
                int n7 = n2--;
                cArray[n7] = (char)(string2.charAt(n7) ^ n3);
                n4 = n2;
            }
        }
        catch (class_151 class_1513) {
            throw ElementBase.d(class_1513);
        }
        return new String(cArray);
    }

    public double getY() {
        long l = h ^ 0x784600935EBDL;
        return this.invoke14;
    }

    public void setX(double d) {
        long l = h ^ 0x40D27E7619DCL;
        this.field25 = d;
    }

    public abstract double getWidth();

    public void setY(double d) {
        long l = h ^ 0x99BA3145B2FL;
        this.invoke14 = d;
    }

    public double getX() {
        long l = h ^ 0x75E857BD32FDL;
        return this.field25;
    }

    public abstract double getHeight();

    public static void string142(String string) {
        field592 = string;
    }

    public static String decrypt8() {
        return field592;
    }

    static {
        h = RusherhackImpl47.a(6770903347420458751L, -2127536992745889591L, MethodHandles.lookup().lookupClass()).a(133879488607595L);
        long l = h ^ 0x39F05A209AFAL;
        z = new Object[15];
        B = new String[15];
        ElementBase.h();
        if (ElementBase.decrypt8() == null) {
            ElementBase.string142("eWlEt");
        }
    }

    private static class_151 d(class_151 class_1512) {
        return class_1512;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (B[n3] != null) {
            return n3;
        }
        Object object = z[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 3;
            case 1 -> 59;
            case 2 -> 14;
            case 3 -> 23;
            case 4 -> 1;
            case 5 -> 24;
            case 6 -> 42;
            case 7 -> 28;
            case 8 -> 34;
            case 9 -> 10;
            case 10 -> 60;
            case 11 -> 4;
            case 12 -> 32;
            case 13 -> 15;
            case 14 -> 30;
            case 15 -> 45;
            case 16 -> 8;
            case 17 -> 38;
            case 18 -> 12;
            case 19 -> 58;
            case 20 -> 31;
            case 21 -> 50;
            case 22 -> 5;
            case 23 -> 52;
            case 24 -> 20;
            case 25 -> 13;
            case 26 -> 47;
            case 27 -> 6;
            case 28 -> 53;
            case 29 -> 48;
            case 30 -> 17;
            case 31 -> 40;
            case 32 -> 16;
            case 33 -> 2;
            case 34 -> 22;
            case 35 -> 46;
            case 36 -> 43;
            case 37 -> 29;
            case 38 -> 7;
            case 39 -> 51;
            case 40 -> 26;
            case 41 -> 36;
            case 42 -> 37;
            case 43 -> 19;
            case 44 -> 56;
            case 45 -> 35;
            case 46 -> 61;
            case 47 -> 39;
            case 48 -> 55;
            case 49 -> 63;
            case 50 -> 44;
            case 51 -> 25;
            case 52 -> 57;
            case 53 -> 33;
            case 54 -> 11;
            case 55 -> 27;
            case 56 -> 18;
            case 57 -> 9;
            case 58 -> 21;
            case 59 -> 62;
            case 60 -> 49;
            case 61 -> 0;
            case 62 -> 54;
            default -> 41;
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
        ElementBase.B[n3] = new String(cArray);
        return n3;
    }

    private static void h() {
        Object[] objectArray = z;
        z[0] = "\bO\u0006Tf\u0015\u0014U\u0004\b|\u0001\u0004VO\u0019x\t\u0002S\u0015Tu\u0010\u000e\u0013\u0014\u0013:%\u000bX\f\u001fz\u0014%\\\u0012\u001f";
        objectArray[1] = "`\u0019/\u000ej\u0012k\u0016>A\u0017\nx\u00117\b";
        objectArray[2] = Void.TYPE;
        ElementBase.B[2] = "java/lang/Void";
        objectArray[3] = Integer.TYPE;
        ElementBase.B[3] = "java/lang/Integer";
        objectArray[4] = Character.TYPE;
        ElementBase.B[4] = "java/lang/Character";
        objectArray[5] = "\u0015A\"\u0017\u000e\u0016\u0015A5K\u0002\u0019\u000f\n5U\u0002\f\b{g\fR";
        objectArray[6] = Double.TYPE;
        ElementBase.B[6] = "java/lang/Double";
        objectArray[7] = "~}X(4iurIgUg~yM=";
        objectArray[8] = "~|.\b\u001aU:9 H\u007fX'.e\u007f\u00033}$'H\u0006\\7+%T\u007f\b($\"\fD^(%f6";
        objectArray[9] = "\u001aSoZS,^\u0016a\u001a6.N\u000e1\u0018VJ\u0019\u000bf\u001aO%S\u0004d\u00066";
        objectArray[10] = "WL^Pu,F@\u0002-\u050dU\u000f\u0018\u000f\u0013w3K]\u0001S\u0012lKHE\u0014l7K\u001f\u0007-";
        objectArray[11] = "]l@hX8L`\u001c\u0015SA\u0000:Aq]{X?\\o?}\u0005bDw\u0005%\u0000\u007fZ\u0015";
        objectArray[12] = "Ko\u001f}l7ZcC\u0000\u03c7N\u0013;N>n(W~@~\u000b";
        objectArray[13] = "nj7If\u001a\u007ffk4\u00cfc3o3N:Sjj2\t";
        Object[] objectArray2 = objectArray;
        objectArray[14] = "e)x\u0016l#t%$k\u0112Z8,|\u00110ja)}V";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ElementBase.C(l, l2);
            object = z[n];
            try {
                if (!(object instanceof String)) break block2;
                ElementBase.z[n] = clazz = Class.forName(B[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field o(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field p(Class clazz, String string, Class clazz2) {
        Field field = ElementBase.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ElementBase.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = ElementBase.C(l, l2);
        Object object = z[n];
        if (object instanceof String) {
            String string = B[n];
            int n2 = string.indexOf(8);
            Class clazz = ElementBase.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ElementBase.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ElementBase.o(clazz3, string2, clazz2)) != null) {
                    ElementBase.z[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ElementBase.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ElementBase.z[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ElementBase.D(529083735135767L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method o(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method p(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = ElementBase.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ElementBase.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = ElementBase.C(l, l2);
        Object object = z[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = B[n];
                int n3 = string2.indexOf(8);
                clazz3 = ElementBase.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ElementBase.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ElementBase.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        ElementBase.z[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ElementBase.D(529083735135767L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ElementBase.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ElementBase.z[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ElementBase.D(529083735135767L, 0L);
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

    private static MethodHandle h(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 't' || c == '\u00f9' || c == '\u00dc' || c == '\u00ef') {
                field = ElementBase.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 't' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f9' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00dc' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ElementBase.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'Y' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'w' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object h(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ElementBase.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite m(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/ui/ElementBase" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ElementBase.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T h(Object... args) { return null; }
    static <T> T m(Object... args) { return null; }
}

