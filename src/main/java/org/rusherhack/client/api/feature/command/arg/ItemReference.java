/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.feature.command.arg;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.runtime.ObjectMethods;
import net.minecraft.class_151;
import net.minecraft.class_1792;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class ItemReference
/* [decompilation] original superclass was java.lang.Record */ {
    private final String D;
    private final class_1792[] field46;
    private static final long a = RusherhackImpl47.a(8109755582562217131L, 2120121677978887514L, MethodHandles.lookup().lookupClass()).a(226797828194610L);
    private static final Object[] b = new Object[12];
    private static final String[] c = new String[12];

    public ItemReference(class_1792[] class_1792Array, String object) {
        ItemReference itemReference = object2;
        Object object2 = object;
        Object object3 = object = itemReference;
        ((ItemReference)object3).field46 = class_1792Array;
        ((ItemReference)object3).D = object2;
    }

    public ItemReference(class_1792 object) {
        ItemReference itemReference = object2;
        Object object2 = object;
        object = itemReference;
        class_1792[] class_1792Array = new class_1792[4 ^ 5];
        class_1792Array[3 >> 2] = object2;
    }

    public class_1792[] items() {
        long l = a ^ 0x79195F317145L;
        return this.field46;
    }

    @Override
    public final boolean equals(Object object) {
        ItemReference itemReference = object2;
        Object object2 = object;
        object = itemReference;
        return (boolean)(Boolean)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("equals", new Object[]{ItemReference.class, "\u00ea;D", "\u00ea", "D"}, object, object2);
    }

    public static String $(String string) {
        long l = a ^ 0x6E6BA4E4FD5L;
        String string2 = string;
        int n = string2.length();
        int n2 = n - (3 & 5);
        char[] cArray = new char[n];
        int n3 = 5 << 3;
        int unused0 = (3 ^ 5) << 4 ^ (2 ^ 5) << (3 >> 1);
        int n4 = n2;
        int n5 = (2 ^ 5) << 4 ^ 3 << (2 ^ 3);
        try {
            while (true) {
                try {
                    if (n4 < 0) break;
                    int n6 = n2--;
                    cArray[n6] = (char)(string2.charAt(n6) ^ n5);
                    if (n2 < 0) break;
                }
                catch (class_151 class_1512) {
                    throw ItemReference.a(class_1512);
                }
                int n7 = n2--;
                cArray[n7] = (char)(string2.charAt(n7) ^ n3);
                n4 = n2;
            }
        }
        catch (class_151 class_1513) {
            throw ItemReference.a(class_1513);
        }
        return new String(cArray);
    }

    @Override
    public final int hashCode() {
        return (int)(Integer)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("hashCode", new Object[]{ItemReference.class, "\u00ea;D", "\u00ea", "D"}, this);
    }

    @Override
    public final String toString() {
        return org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("toString", new Object[]{ItemReference.class, "\u00ea;D", "\u00ea", "D"}, this);
    }

    public String description() {
        long l = a ^ 0x2F1520774429L;
        return this.D;
    }

    static {
        ItemReference.a();
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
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
            case 0 -> 60;
            case 1 -> 34;
            case 2 -> 47;
            case 3 -> 52;
            case 4 -> 58;
            case 5 -> 29;
            case 6 -> 25;
            case 7 -> 10;
            case 8 -> 11;
            case 9 -> 46;
            case 10 -> 53;
            case 11 -> 27;
            case 12 -> 26;
            case 13 -> 38;
            case 14 -> 35;
            case 15 -> 20;
            case 16 -> 45;
            case 17 -> 13;
            case 18 -> 1;
            case 19 -> 49;
            case 20 -> 62;
            case 21 -> 63;
            case 22 -> 59;
            case 23 -> 51;
            case 24 -> 16;
            case 25 -> 30;
            case 26 -> 44;
            case 27 -> 41;
            case 28 -> 7;
            case 29 -> 14;
            case 30 -> 36;
            case 31 -> 56;
            case 32 -> 12;
            case 33 -> 0;
            case 34 -> 50;
            case 35 -> 55;
            case 36 -> 40;
            case 37 -> 2;
            case 38 -> 43;
            case 39 -> 61;
            case 40 -> 57;
            case 41 -> 33;
            case 42 -> 32;
            case 43 -> 28;
            case 44 -> 22;
            case 45 -> 18;
            case 46 -> 23;
            case 47 -> 15;
            case 48 -> 3;
            case 49 -> 6;
            case 50 -> 21;
            case 51 -> 24;
            case 52 -> 39;
            case 53 -> 54;
            case 54 -> 31;
            case 55 -> 48;
            case 56 -> 37;
            case 57 -> 5;
            case 58 -> 17;
            case 59 -> 4;
            case 60 -> 42;
            case 61 -> 8;
            case 62 -> 9;
            default -> 19;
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
        ItemReference.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "X2\tFXoD(\u000b\u001aB{T+@\u000bFsR.\u001aFKj^n\b\rKnB2\u000bFIuZ-\u000f\u0006N4V2\tFcnR-<\rL\u007fE%\u0000\u000bO";
        objectArray[1] = "2cTUZ_2cC\tVP((C\u0017VE/Y\u0011N\u0006";
        objectArray[2] = "^<h\u0004ZcU3yK'{F4p\u0002";
        objectArray[3] = Integer.TYPE;
        ItemReference.c[3] = "java/lang/Integer";
        objectArray[4] = Character.TYPE;
        ItemReference.c[4] = "java/lang/Character";
        objectArray[5] = "s\"\f&T@E\u0007\f&C\u001cI\b\u0016mC\u0002I\u001d\u0011\u001c\u0011Y\u0011\\Y";
        objectArray[6] = "\u001a\nr;h5\u0011\u0005ct\t;\u001a\u000eg.";
        objectArray[7] = ";m)<\u0016&3t-_NKzuk'@/hcn_V/3i4;D96\u0011";
        objectArray[8] = "j\nuAA=iWg\u00129)3\u0001qaEBi\u0005eIR+o\u001ajE9y9\u000e4\u0013X>c\u0013h(";
        objectArray[9] = "4+iRI]7v{\u00011F`/xGQ\"7$yZZK1;vV1";
        objectArray[10] = "w`&5*\u0019\u007fy\"V\u00f9t{%:5$M*pl=";
        Object[] objectArray2 = objectArray;
        objectArray[11] = "<\u0017E61<4\u000eAULQ5\tA<x.6TSo";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ItemReference.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                ItemReference.b[n] = clazz = Class.forName(c[n]);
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
        Field field = ItemReference.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ItemReference.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = ItemReference.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = ItemReference.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ItemReference.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ItemReference.a(clazz3, string2, clazz2)) != null) {
                    ItemReference.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ItemReference.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ItemReference.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ItemReference.b(492579640208104L, 0L);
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
        Method method = ItemReference.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ItemReference.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = ItemReference.a(l, l2);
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
                clazz3 = ItemReference.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ItemReference.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ItemReference.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        ItemReference.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ItemReference.b(492579640208104L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ItemReference.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ItemReference.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ItemReference.b(492579640208104L, 0L);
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
            if (c == '\u00c5' || c == '\u00a2' || c == 'H' || c == '\u00e6') {
                field = ItemReference.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c5' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00a2' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'H' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ItemReference.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'G' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ItemReference.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/feature/command/arg/ItemReference" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ItemReference.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}

