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
import org.rusherhack.client.impl.render.Render$18;
import org.rusherhack.local.LocalAccess;

public final class Render$4
/* [decompilation] original superclass was java.lang.Record */ {
    private final double string139;
    private final double field458;
    private final double string152;
    private final double field175;
    private final List<Render$18> invoke55;
    private final double field369;
    private static final long a = RusherhackImpl47.a(-2530086043326776011L, -4557687186347353251L, MethodHandles.lookup().lookupClass()).a(217551777230485L);
    private static final Object[] b = new Object[10];
    private static final String[] c = new String[10];

    public double field633() {
        long l = a ^ 0x37C0DD7D3DB3L;
        return this.string139;
    }

    public double field289() {
        long l = a ^ 0x728B4010AD46L;
        return this.field369;
    }

    public List<Render$18> field45() {
        long l = a ^ 0x53F0A1E3C83EL;
        return this.invoke55;
    }

    public double field390() {
        long l = a ^ 0x172B58DA1A82L;
        return this.field458;
    }

    @Override
    public final boolean equals(Object object) {
        Render$4 c_0946A5 = object2;
        Object object2 = object;
        object = c_0946A5;
        return (boolean)(Boolean)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("equals", new Object[]{Render$4.class, "\u025d;\u043d;\u0502;\u0545;\u01b7;\u03ae", "\u025d", "\u043d", "\u0502", "\u0545", "\u01b7", "\u03ae"}, object, object2);
    }

    private Render$4(List<Render$18> object, double d, double d2, double d3, double d4, double d5) {
        Render$4 c_0946A5 = object2;
        Object object2 = object;
        Object object3 = object = c_0946A5;
        Object object4 = object;
        Object object5 = object;
        ((Render$4)object5).invoke55 = object2;
        ((Render$4)object5).field458 = d;
        ((Render$4)object4).string139 = d2;
        ((Render$4)object4).string152 = d3;
        ((Render$4)object3).field175 = d4;
        ((Render$4)object3).field369 = d5;
    }

    public double invoke13() {
        long l = a ^ 0x65CCFB82F41BL;
        return this.field175;
    }

    @Override
    public final String toString() {
        return org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("toString", new Object[]{Render$4.class, "\u025d;\u043d;\u0502;\u0545;\u01b7;\u03ae", "\u025d", "\u043d", "\u0502", "\u0545", "\u01b7", "\u03ae"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)(Integer)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("hashCode", new Object[]{Render$4.class, "\u025d;\u043d;\u0502;\u0545;\u01b7;\u03ae", "\u025d", "\u043d", "\u0502", "\u0545", "\u01b7", "\u03ae"}, this);
    }

    public double invoke16() {
        long l = a ^ 0x750465AA401BL;
        return this.string152;
    }

    static {
        Render$4.a();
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
            case 0 -> 4;
            case 1 -> 36;
            case 2 -> 60;
            case 3 -> 35;
            case 4 -> 56;
            case 5 -> 26;
            case 6 -> 41;
            case 7 -> 44;
            case 8 -> 31;
            case 9 -> 33;
            case 10 -> 32;
            case 11 -> 34;
            case 12 -> 38;
            case 13 -> 28;
            case 14 -> 8;
            case 15 -> 13;
            case 16 -> 14;
            case 17 -> 42;
            case 18 -> 63;
            case 19 -> 7;
            case 20 -> 30;
            case 21 -> 20;
            case 22 -> 55;
            case 23 -> 3;
            case 24 -> 59;
            case 25 -> 22;
            case 26 -> 15;
            case 27 -> 61;
            case 28 -> 62;
            case 29 -> 19;
            case 30 -> 49;
            case 31 -> 37;
            case 32 -> 40;
            case 33 -> 11;
            case 34 -> 27;
            case 35 -> 58;
            case 36 -> 2;
            case 37 -> 52;
            case 38 -> 23;
            case 39 -> 29;
            case 40 -> 6;
            case 41 -> 47;
            case 42 -> 12;
            case 43 -> 43;
            case 44 -> 21;
            case 45 -> 1;
            case 46 -> 24;
            case 47 -> 5;
            case 48 -> 39;
            case 49 -> 17;
            case 50 -> 25;
            case 51 -> 54;
            case 52 -> 16;
            case 53 -> 45;
            case 54 -> 18;
            case 55 -> 48;
            case 56 -> 50;
            case 57 -> 46;
            case 58 -> 57;
            case 59 -> 10;
            case 60 -> 9;
            case 61 -> 51;
            case 62 -> 53;
            default -> 0;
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
        Render$4.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "vj}\u0003\u0016Zjp\u007f_\fNzs4N\bF|vn\u0003\rBit4_\u0001A}}h\u0003\u019b";
        objectArray[1] = Double.TYPE;
        Render$4.c[1] = "java/lang/Double";
        objectArray[2] = "]A\u0017ta CI\r;\u0003<DT";
        objectArray[3] = "Tk~HL(_do\u0007-&Tok]";
        objectArray[4] = "\u0007\u000f\u0010F.\u0007\u000b\u0011 \u0411\u0016E\\\u001f\u001cBwE\u000e\r\u001d";
        objectArray[5] = "8\"@R8E4<p\u0265\u0000\u0007=g\r[?Wl:\b";
        objectArray[6] = "Y23Y\u0006WU,\u0003\u039d>\u0015\u0002\"?]_\u0015P0>";
        objectArray[7] = "\u0012\u00181'oX\u001e\u0006\u0001\u01faW\u001aI\b=#6\u001a\u001b\u001a<";
        objectArray[8] = "&(\u000eTk}*6>\u053cS?}8\u0002P2?/*\u0003";
        Object[] objectArray2 = objectArray;
        objectArray[9] = "A*\u0017]\u0002\u0006M4'\u0572:D\u001a:\u001bY[DH(\u001a";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Render$4.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Render$4.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Render$4.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Render$4.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Render$4.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Render$4.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Render$4.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Render$4.a(clazz3, string2, clazz2)) != null) {
                    Render$4.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Render$4.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Render$4.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Render$4.b(279209935794500L, 0L);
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
        Method method = Render$4.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Render$4.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Render$4.a(l, l2);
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
                clazz3 = Render$4.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Render$4.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Render$4.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Render$4.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Render$4.b(279209935794500L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Render$4.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Render$4.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Render$4.b(279209935794500L, 0L);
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
            if (c == '\u00ba' || c == '\u00cb' || c == '\u00db' || c == 'y') {
                field = Render$4.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ba' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00cb' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00db' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Render$4.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'u' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ff' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Render$4.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/render/Render$4" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Render$4.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}

