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
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.render.Render$29;
import org.rusherhack.local.LocalAccess;

public final class Render$3
/* [decompilation] original superclass was java.lang.Record */ {
    private final Render$29 Z;
    private final int field306;
    private final double field468;
    private final double field480;
    private static final long a = RusherhackImpl47.a(3360683224694966233L, 3241826180811441491L, MethodHandles.lookup().lookupClass()).a(243220945726249L);
    private static final Object[] b = new Object[9];
    private static final String[] c = new String[9];

    private Render$3(Render$29 c_FA591D, double d, double d2, int n) {
        Render$3 c_06B19D;
        int n2 = n;
        Render$3 c_06B19D2 = c_06B19D = this;
        Render$3 c_06B19D3 = c_06B19D;
        c_06B19D3.Z = c_FA591D;
        c_06B19D3.field468 = d;
        c_06B19D2.field480 = d2;
        c_06B19D2.field306 = n2;
    }

    public double string89() {
        long l = a ^ 0x386C17F99597L;
        return this.field468;
    }

    public Render$29 string122() {
        long l = a ^ 0x3B24EB7B7530L;
        return this.Z;
    }

    @Override
    public final int hashCode() {
        return (int)(Integer)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("hashCode", new Object[]{Render$3.class, "Z;\u044e;\u0460;\u028f", "Z", "\u044e", "\u0460", "\u028f"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        Render$3 c_06B19D = object2;
        Object object2 = object;
        object = c_06B19D;
        return (boolean)(Boolean)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("equals", new Object[]{Render$3.class, "Z;\u044e;\u0460;\u028f", "Z", "\u044e", "\u0460", "\u028f"}, object, object2);
    }

    public double field224() {
        long l = a ^ 0x26A459F71955L;
        return this.field480;
    }

    @Override
    public final String toString() {
        return org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("toString", new Object[]{Render$3.class, "Z;\u044e;\u0460;\u028f", "Z", "\u044e", "\u0460", "\u028f"}, this);
    }

    public int field148() {
        long l = a ^ 0x6BF5F53AB1B3L;
        return this.field306;
    }

    static {
        Render$3.a();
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
            case 0 -> 9;
            case 1 -> 8;
            case 2 -> 0;
            case 3 -> 54;
            case 4 -> 27;
            case 5 -> 30;
            case 6 -> 34;
            case 7 -> 39;
            case 8 -> 19;
            case 9 -> 49;
            case 10 -> 62;
            case 11 -> 22;
            case 12 -> 58;
            case 13 -> 53;
            case 14 -> 2;
            case 15 -> 61;
            case 16 -> 1;
            case 17 -> 6;
            case 18 -> 32;
            case 19 -> 28;
            case 20 -> 20;
            case 21 -> 57;
            case 22 -> 48;
            case 23 -> 12;
            case 24 -> 3;
            case 25 -> 4;
            case 26 -> 15;
            case 27 -> 56;
            case 28 -> 17;
            case 29 -> 50;
            case 30 -> 24;
            case 31 -> 37;
            case 32 -> 18;
            case 33 -> 59;
            case 34 -> 5;
            case 35 -> 43;
            case 36 -> 42;
            case 37 -> 51;
            case 38 -> 44;
            case 39 -> 29;
            case 40 -> 36;
            case 41 -> 40;
            case 42 -> 60;
            case 43 -> 55;
            case 44 -> 10;
            case 45 -> 33;
            case 46 -> 35;
            case 47 -> 38;
            case 48 -> 46;
            case 49 -> 45;
            case 50 -> 52;
            case 51 -> 41;
            case 52 -> 14;
            case 53 -> 11;
            case 54 -> 25;
            case 55 -> 26;
            case 56 -> 13;
            case 57 -> 47;
            case 58 -> 63;
            case 59 -> 31;
            case 60 -> 16;
            case 61 -> 23;
            case 62 -> 7;
            default -> 21;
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
        Render$3.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = ".f\u00199X\u007f2|\u001beBk\"\u007fPtFc$z\n9Cg1xPeOd%q\f9\u0422";
        objectArray[1] = Integer.TYPE;
        Render$3.c[1] = "java/lang/Integer";
        objectArray[2] = Double.TYPE;
        Render$3.c[2] = "java/lang/Double";
        objectArray[3] = "r[\u001f\u001c;4nA\u001d@! ~BVQ%(xG\f\u001c ,mEV@,/yL\n\u001c\u0276";
        objectArray[4] = " dwP\\K+kf\u001f=E `bE";
        objectArray[5] = "B3vr.LL\"5\u000b\u02d7,Diel>P\u0016!}j";
        objectArray[6] = "el\u00038y)k}@A\u0441Icy\u0001(au%<O-";
        objectArray[7] = "G|'Kz\u007fImd2\u046c\u001fAi%[b#\u0007,k^";
        Object[] objectArray2 = objectArray;
        objectArray[8] = "\u0000\u0005rN5F\u000e\u001417\u0019&\u0005\u0000|W:BOPjF";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Render$3.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Render$3.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Render$3.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Render$3.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Render$3.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Render$3.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Render$3.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Render$3.a(clazz3, string2, clazz2)) != null) {
                    Render$3.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Render$3.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Render$3.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Render$3.b(345660854172201L, 0L);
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
        Method method = Render$3.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Render$3.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Render$3.a(l, l2);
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
                clazz3 = Render$3.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Render$3.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Render$3.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Render$3.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Render$3.b(345660854172201L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Render$3.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Render$3.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Render$3.b(345660854172201L, 0L);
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
            if (c == '\u00fd' || c == '\u00c1' || c == 'P' || c == '\u00a5') {
                field = Render$3.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fd' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c1' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'P' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Render$3.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'A' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00cf' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Render$3.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/render/Render$3" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Render$3.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}

