/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.runtime.ObjectMethods;
import java.util.List;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.render.Render$3;
import org.rusherhack.local.LocalAccess;

public final class Render$10
/* [decompilation] original superclass was java.lang.Record */ {
    private final List<Render$3> field78;
    private final double decode3;
    private static final long a = RusherhackImpl47.a(2598033587976488033L, -7407925058935850493L, MethodHandles.lookup().lookupClass()).a(96607849496618L);
    private static final Object[] b = new Object[6];
    private static final String[] c = new String[6];

    @Override
    public final int hashCode() {
        return (int)(Integer)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("hashCode", new Object[]{Render$10.class, "\u011a;\u0150", "\u011a", "\u0150"}, this);
    }

    private Render$10(List<Render$3> object, double d) {
        Render$10 c_39997F = object2;
        Object object2 = object;
        Object object3 = object = c_39997F;
        ((Render$10)object3).field78 = object2;
        ((Render$10)object3).decode3 = d;
    }

    public List<Render$3> string88() {
        long l = a ^ 0x206EE1247C63L;
        return this.field78;
    }

    @Override
    public final String toString() {
        return org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("toString", new Object[]{Render$10.class, "\u011a;\u0150", "\u011a", "\u0150"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        Render$10 c_39997F = object2;
        Object object2 = object;
        object = c_39997F;
        return (boolean)(Boolean)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("equals", new Object[]{Render$10.class, "\u011a;\u0150", "\u011a", "\u0150"}, object, object2);
    }

    public double field179() {
        long l = a ^ 0x40EEAFC2073L;
        return this.decode3;
    }

    static {
        Render$10.a();
    }

    private static int a(long l, long l2) {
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
            case 0 -> 31;
            case 1 -> 56;
            case 2 -> 41;
            case 3 -> 49;
            case 4 -> 30;
            case 5 -> 16;
            case 6 -> 61;
            case 7 -> 53;
            case 8 -> 40;
            case 9 -> 26;
            case 10 -> 27;
            case 11 -> 62;
            case 12 -> 44;
            case 13 -> 42;
            case 14 -> 8;
            case 15 -> 12;
            case 16 -> 18;
            case 17 -> 14;
            case 18 -> 59;
            case 19 -> 63;
            case 20 -> 34;
            case 21 -> 50;
            case 22 -> 46;
            case 23 -> 19;
            case 24 -> 25;
            case 25 -> 45;
            case 26 -> 9;
            case 27 -> 23;
            case 28 -> 10;
            case 29 -> 47;
            case 30 -> 17;
            case 31 -> 36;
            case 32 -> 13;
            case 33 -> 37;
            case 34 -> 7;
            case 35 -> 55;
            case 36 -> 2;
            case 37 -> 0;
            case 38 -> 32;
            case 39 -> 54;
            case 40 -> 24;
            case 41 -> 6;
            case 42 -> 20;
            case 43 -> 15;
            case 44 -> 29;
            case 45 -> 5;
            case 46 -> 51;
            case 47 -> 28;
            case 48 -> 3;
            case 49 -> 43;
            case 50 -> 22;
            case 51 -> 38;
            case 52 -> 33;
            case 53 -> 57;
            case 54 -> 35;
            case 55 -> 60;
            case 56 -> 52;
            case 57 -> 1;
            case 58 -> 21;
            case 59 -> 58;
            case 60 -> 48;
            case 61 -> 39;
            case 62 -> 11;
            default -> 4;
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
        Render$10.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = ")m/65=5w-j/)%tf{+!#q<6.%6sfj\"&\"z:6\u04d5";
        objectArray[1] = Double.TYPE;
        Render$10.c[1] = "java/lang/Double";
        objectArray[2] = "2\u0018,< b,\u00106sB~+\r";
        objectArray[3] = "iIf) \u0015bFwfA\u001biMs<";
        objectArray[4] = "$Fcq\u0013),\u001duI\u013aS7\u001b\"qXj9\u0010w";
        Object[] objectArray2 = objectArray;
        objectArray[5] = "#65*x\u000f+m#\u0012\u011buz7+k4\u0014}s(|";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Render$10.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Render$10.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Render$10.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Render$10.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Render$10.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Render$10.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Render$10.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Render$10.a(clazz3, string2, clazz2)) != null) {
                    Render$10.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Render$10.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Render$10.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Render$10.b(261607150101555L, 0L);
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
        Method method = Render$10.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Render$10.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Render$10.a(l, l2);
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
                clazz3 = Render$10.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Render$10.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Render$10.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Render$10.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Render$10.b(261607150101555L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Render$10.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Render$10.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Render$10.b(261607150101555L, 0L);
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
            if (c == '\u00a3' || c == '$' || c == '\u00fd' || c == 'M') {
                field = Render$10.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a3' ? lookup.findGetter(clazz, string2, clazz2) : (c == '$' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00fd' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Render$10.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'p' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Render$10.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/render/Render$10" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Render$10.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}

