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
import net.minecraft.class_11603;
import net.minecraft.class_11719;
import net.minecraft.class_11769;
import net.minecraft.class_327;
import net.minecraft.class_377;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class Render$26
/* [decompilation] original superclass was java.lang.Record */ 
implements class_327.class_11602 {
    private final class_377 field353;
    private static final long a = RusherhackImpl47.a(6392210119668706642L, 6584580715950430337L, MethodHandles.lookup().lookupClass()).a(118837935047590L);
    private static final Object[] b = new Object[9];
    private static final String[] c = new String[9];

    public class_377 field600() {
        long l = a ^ 0x55415636583EL;
        return this.field353;
    }

    @Override
    public final int hashCode() {
        return (int)(Integer)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("hashCode", new Object[]{Render$26.class, "\u0398", "\u0398"}, this);
    }

    @Override
    public class_11769 method_73366() {
        long l = a ^ 0x61342A63D8AL;
        return this.field353.method_22943();
    }

    @Override
    public final String toString() {
        return org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("toString", new Object[]{Render$26.class, "\u0398", "\u0398"}, this);
    }

    @Override
    public class_11603 method_72735(class_11719 object) {
        long l = a ^ 0x61A55E7993F2L;
        Render$26 c_E4ED64 = object2;
        Object object2 = object;
        object = c_E4ED64;
        return ((Render$26)object).field353.method_72788(3 >> 2);
    }

    private Render$26(class_377 object) {
        Render$26 c_E4ED64 = object2;
        Object object2 = object;
        object = c_E4ED64;
        ((Render$26)object).field353 = object2;
    }

    @Override
    public final boolean equals(Object object) {
        Render$26 c_E4ED64 = object2;
        Object object2 = object;
        object = c_E4ED64;
        return (boolean)(Boolean)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("equals", new Object[]{Render$26.class, "\u0398", "\u0398"}, object, object2);
    }

    static {
        Render$26.a();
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
            case 0 -> 15;
            case 1 -> 53;
            case 2 -> 62;
            case 3 -> 41;
            case 4 -> 43;
            case 5 -> 45;
            case 6 -> 27;
            case 7 -> 57;
            case 8 -> 23;
            case 9 -> 29;
            case 10 -> 17;
            case 11 -> 40;
            case 12 -> 8;
            case 13 -> 32;
            case 14 -> 30;
            case 15 -> 59;
            case 16 -> 28;
            case 17 -> 61;
            case 18 -> 46;
            case 19 -> 20;
            case 20 -> 52;
            case 21 -> 33;
            case 22 -> 11;
            case 23 -> 22;
            case 24 -> 36;
            case 25 -> 9;
            case 26 -> 16;
            case 27 -> 14;
            case 28 -> 47;
            case 29 -> 55;
            case 30 -> 19;
            case 31 -> 10;
            case 32 -> 48;
            case 33 -> 44;
            case 34 -> 37;
            case 35 -> 3;
            case 36 -> 24;
            case 37 -> 63;
            case 38 -> 35;
            case 39 -> 0;
            case 40 -> 50;
            case 41 -> 34;
            case 42 -> 4;
            case 43 -> 51;
            case 44 -> 7;
            case 45 -> 31;
            case 46 -> 49;
            case 47 -> 60;
            case 48 -> 6;
            case 49 -> 12;
            case 50 -> 38;
            case 51 -> 54;
            case 52 -> 21;
            case 53 -> 26;
            case 54 -> 13;
            case 55 -> 25;
            case 56 -> 39;
            case 57 -> 1;
            case 58 -> 5;
            case 59 -> 18;
            case 60 -> 58;
            case 61 -> 56;
            case 62 -> 42;
            default -> 2;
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
        Render$26.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "\u000e3\nK\f1\u0012)\b\u0017\u0016%\u0002*C\u0006\u0012-\u0004/\u0019K\u0017)\u0011-C\u0017\u001b*\u0005$\u001fK\u04f2";
        objectArray[1] = "1\u0003`\nHo1\u0003wVD`+HwHDu,9'\u0013\u0012";
        objectArray[2] = ":\u0006*\u0013LR:\u0006=O@] M=Q@H'<o\f\u0016\rm";
        objectArray[3] = Boolean.TYPE;
        Render$26.c[3] = "java/lang/Boolean";
        objectArray[4] = "\u0011\u001b\u0001cyd\u0011\u001b\u0016?uk\u000bP\u0016!u~\f!D|\"=L";
        objectArray[5] = "V-,\u0000d;]\"=O\u00055V)9\u0015";
        objectArray[6] = "\u0001+\u0007?o/@;\u001c\u0006h:\u00022\u0005jZmDc^=\rn\u00031^=k'O(\u0010\u0006";
        objectArray[7] = "V+$*\u001e,\u001f\u007fsT\u03b0B\u0010>-mB:Q.6";
        Object[] objectArray2 = objectArray;
        objectArray[8] = "[0+F\u0004N\u001a 0\u007f\u0003[X))\u00131\t\u001ev~Of\fBu1\u0005\u0018YF\" \u007f]ZU'r\u0006W\nE;N";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Render$26.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Render$26.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Render$26.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Render$26.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Render$26.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Render$26.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Render$26.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Render$26.a(clazz3, string2, clazz2)) != null) {
                    Render$26.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Render$26.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Render$26.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Render$26.b(393819987814880L, 0L);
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
        Method method = Render$26.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Render$26.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Render$26.a(l, l2);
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
                clazz3 = Render$26.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Render$26.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Render$26.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Render$26.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Render$26.b(393819987814880L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Render$26.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Render$26.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Render$26.b(393819987814880L, 0L);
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
            if (c == '\u00e6' || c == '\u00ce' || c == '\u00e9' || c == '\u00f0') {
                field = Render$26.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e6' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ce' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e9' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Render$26.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f9' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Render$26.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/render/Render$26" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Render$26.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}

