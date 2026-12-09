/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.utils;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class InputUtils
implements Globals {
    private static final long a = RusherhackImpl47.a(4882340600849835827L, 8183620397088498841L, MethodHandles.lookup().lookupClass()).a(156575667345614L);
    private static final Object[] b = new Object[16];
    private static final String[] c = new String[16];

    public static double getMouseY() {
        long l = a ^ 0x113FCEF50576L;
        return Globals.mc.field_1729.method_1604() * (double)Globals.mc.method_22683().method_4502() / (double)Globals.mc.method_22683().method_4507();
    }

    public static double getMouseX() {
        long l = a ^ 0x6AA101E7AC6CL;
        return Globals.mc.field_1729.method_1603() * (double)Globals.mc.method_22683().method_4486() / (double)Globals.mc.method_22683().method_4480();
    }

    static {
        InputUtils.b();
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (c[n3] != null) {
            return n3;
        }
        Object object = b[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 7;
            case 1 -> 48;
            case 2 -> 4;
            case 3 -> 0;
            case 4 -> 35;
            case 5 -> 40;
            case 6 -> 36;
            case 7 -> 47;
            case 8 -> 24;
            case 9 -> 59;
            case 10 -> 61;
            case 11 -> 46;
            case 12 -> 50;
            case 13 -> 34;
            case 14 -> 58;
            case 15 -> 29;
            case 16 -> 37;
            case 17 -> 41;
            case 18 -> 56;
            case 19 -> 44;
            case 20 -> 43;
            case 21 -> 17;
            case 22 -> 9;
            case 23 -> 51;
            case 24 -> 19;
            case 25 -> 57;
            case 26 -> 10;
            case 27 -> 27;
            case 28 -> 15;
            case 29 -> 13;
            case 30 -> 11;
            case 31 -> 26;
            case 32 -> 45;
            case 33 -> 28;
            case 34 -> 63;
            case 35 -> 3;
            case 36 -> 20;
            case 37 -> 32;
            case 38 -> 39;
            case 39 -> 12;
            case 40 -> 1;
            case 41 -> 55;
            case 42 -> 52;
            case 43 -> 38;
            case 44 -> 22;
            case 45 -> 6;
            case 46 -> 49;
            case 47 -> 62;
            case 48 -> 33;
            case 49 -> 42;
            case 50 -> 16;
            case 51 -> 60;
            case 52 -> 21;
            case 53 -> 2;
            case 54 -> 54;
            case 55 -> 5;
            case 56 -> 18;
            case 57 -> 14;
            case 58 -> 23;
            case 59 -> 25;
            case 60 -> 8;
            case 61 -> 53;
            case 62 -> 31;
            default -> 30;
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
        InputUtils.c[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = b;
        b[0] = "\u001b= j`d\u001b=76lk\u0001v7(l~\u0006\u0007gu=";
        objectArray[1] = "\u0005\u0017\u0011\f5\u0010\u0005\u0017\u0006P9\u001f\u001f\\\u0006N9\n\u0018-V\u0013j";
        objectArray[2] = ":\u001e\u0019\"?\u0011:\u001e\u000e~3\u001e U\u000e`3\u000b'$\\<fI";
        objectArray[3] = Integer.TYPE;
        InputUtils.c[3] = "java/lang/Integer";
        objectArray[4] = Double.TYPE;
        InputUtils.c[4] = "java/lang/Double";
        objectArray[5] = "bT^>\"P~N\\b8DnM\u0017s<LhHM>1Ud\b~|?GlJJ";
        objectArray[6] = "U9LC;J^6]\fZDU=YV";
        objectArray[7] = "kMjrGobZ{*';?KgpK\tn\n?-'d*Ef(Ka\"]7\u0017";
        objectArray[8] = "\u0002*>\u0004 O\\hh=7V_s9j`\b\b&U\u0004bY\nxo]=Y\f";
        objectArray[9] = "Z\u0005\u0000V?\u001fS\u0012\u0011\u000e_K\u000e\u0003\rT3y_C]\u000b_\u0014\u001b\r\f\f3\u0011\u0013\u0015]3";
        objectArray[10] = "\u0018h$>d2F*r\u0007x'T5(kJp\u0012k\u007f<\u001dsR8*g,zE)r\u0007";
        objectArray[11] = "\bP1d.F\u0001G <N\u0012\\V<f\" \r\u0017d>NMIX=>\"HA@l\u0001";
        objectArray[12] = "\rF|_YA\u0004Qm\u00079\u0015Y@q]U'\b\u0000!\u00049JLNp\u0005UODV!:";
        objectArray[13] = "[G{/\u0015O\u0002\u0018{)z\u0010\u000f\u0000up\u0016\"[B-+zN\t\u000e,xG\r\u0010L+\u0017";
        objectArray[14] = "r\u000b`}P\u0005+T`{?Z&Ln\"Shr\u000e6~?\u0004 B7*\u0002G9\u00000E";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "7H4E(s0\b5II+g1o\u0015\"wuI1Wt";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = InputUtils.e(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                InputUtils.b[n] = clazz = Class.forName(c[n]);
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
        Field field = InputUtils.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = InputUtils.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = InputUtils.e(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = InputUtils.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = InputUtils.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = InputUtils.c(clazz3, string2, clazz2)) != null) {
                    InputUtils.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = InputUtils.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        InputUtils.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = InputUtils.f(437698903493673L, 0L);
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
        Method method = InputUtils.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = InputUtils.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = InputUtils.e(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = c[n];
                int n3 = string2.indexOf(8);
                clazz3 = InputUtils.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = InputUtils.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = InputUtils.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        InputUtils.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = InputUtils.f(437698903493673L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = InputUtils.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        InputUtils.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = InputUtils.f(437698903493673L, 0L);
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
            if (c == 's' || c == '\u00fa' || c == '\u00ca' || c == '\u00df') {
                field = InputUtils.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 's' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00fa' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ca' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = InputUtils.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00dd' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'L' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = InputUtils.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/utils/InputUtils" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(InputUtils.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}

