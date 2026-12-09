/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 */
package org.rusherhack.client.impl;

import com.mojang.authlib.GameProfile;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.runtime.ObjectMethods;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$14
/* [decompilation] original superclass was java.lang.Record */ {
    private final long invoke72;
    private final class_243 string92;
    private final class_1657 method41;
    private final GameProfile field338;
    private static final long a = RusherhackImpl47.a(8779707243617271810L, 3114538564646939125L, MethodHandles.lookup().lookupClass()).a(244549538417248L);
    private static final Object[] b = new Object[10];
    private static final String[] c = new String[10];

    public long field271() {
        long l = a ^ 0x6AEBC911E98AL;
        return this.invoke72;
    }

    public Rusherhack$14(GameProfile gameProfile, class_243 class_2432, class_1657 object, long l) {
        Rusherhack$14 c_135045 = object2;
        Object object2 = object;
        Object object3 = object = c_135045;
        Object object4 = object;
        ((Rusherhack$14)object4).field338 = gameProfile;
        ((Rusherhack$14)object4).string92 = class_2432;
        ((Rusherhack$14)object3).method41 = object2;
        ((Rusherhack$14)object3).invoke72 = l;
    }

    @Override
    public final int hashCode() {
        return (int)(Integer)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("hashCode", new Object[]{Rusherhack$14.class, "\u0372;\u03fa;\u0401;\u0389", "\u0372", "\u03fa", "\u0401", "\u0389"}, this);
    }

    @Override
    public final String toString() {
        return org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("toString", new Object[]{Rusherhack$14.class, "\u0372;\u03fa;\u0401;\u0389", "\u0372", "\u03fa", "\u0401", "\u0389"}, this);
    }

    public class_243 field628() {
        long l = a ^ 0x6AB9AC9D77AFL;
        return this.string92;
    }

    @Override
    public final boolean equals(Object object) {
        Rusherhack$14 c_135045 = object2;
        Object object2 = object;
        object = c_135045;
        return (boolean)(Boolean)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("equals", new Object[]{Rusherhack$14.class, "\u0372;\u03fa;\u0401;\u0389", "\u0372", "\u03fa", "\u0401", "\u0389"}, object, object2);
    }

    public class_1657 Y() {
        long l = a ^ 0x7A7531E40F86L;
        return this.method41;
    }

    public GameProfile decrypt5() {
        long l = a ^ 0x3CF8A5787E4AL;
        return this.field338;
    }

    static {
        Rusherhack$14.a();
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
            case 0 -> 16;
            case 1 -> 22;
            case 2 -> 39;
            case 3 -> 2;
            case 4 -> 8;
            case 5 -> 58;
            case 6 -> 42;
            case 7 -> 33;
            case 8 -> 7;
            case 9 -> 49;
            case 10 -> 57;
            case 11 -> 11;
            case 12 -> 10;
            case 13 -> 37;
            case 14 -> 24;
            case 15 -> 56;
            case 16 -> 51;
            case 17 -> 50;
            case 18 -> 55;
            case 19 -> 21;
            case 20 -> 31;
            case 21 -> 60;
            case 22 -> 26;
            case 23 -> 15;
            case 24 -> 35;
            case 25 -> 43;
            case 26 -> 45;
            case 27 -> 27;
            case 28 -> 41;
            case 29 -> 13;
            case 30 -> 6;
            case 31 -> 30;
            case 32 -> 48;
            case 33 -> 46;
            case 34 -> 61;
            case 35 -> 23;
            case 36 -> 28;
            case 37 -> 40;
            case 38 -> 59;
            case 39 -> 54;
            case 40 -> 25;
            case 41 -> 14;
            case 42 -> 32;
            case 43 -> 34;
            case 44 -> 9;
            case 45 -> 44;
            case 46 -> 17;
            case 47 -> 29;
            case 48 -> 63;
            case 49 -> 18;
            case 50 -> 20;
            case 51 -> 38;
            case 52 -> 53;
            case 53 -> 52;
            case 54 -> 5;
            case 55 -> 3;
            case 56 -> 62;
            case 57 -> 36;
            case 58 -> 19;
            case 59 -> 1;
            case 60 -> 47;
            case 61 -> 12;
            case 62 -> 0;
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
        Rusherhack$14.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = ">\u0007Gh 4\"\u001dE4: 2\u001e\u000e%>(4\u001bTh;,!\u0019\u000e\u04e8";
        objectArray[1] = "\u0007oZ`\tY\u0007oM<\u0005V\u001d$M\"\u0005C\u001aU\u001fxQ\u0007";
        objectArray[2] = "\u00161!A,\u0014\u001f?\"\bo\u001a\u0000*$\u0003(\u0019[\u0019-\u0002$+\u00071*\u0006-\u001e";
        objectArray[3] = Long.TYPE;
        Rusherhack$14.c[3] = "java/lang/Long";
        objectArray[4] = "IN \u0019&\u0003IN7E*\fS\u00057[*\u0019Ttf\u0003x";
        objectArray[5] = "c\u001d\u0007\u0014M\u0015h\u0012\u0016[,\u001bc\u0019\u0012\u0001";
        objectArray[6] = ":\u00135@|Z3Ur*\u039e6b\u00167K#X=\r$E";
        objectArray[7] = "c\u0010\u001fa\u0016sjVX\u000b\u0387\u001f;\u001d\u00076\tug\u000b\b1";
        objectArray[8] = "\f ?F9O\u0005fx,\u0453#We)N3[\u000e2\"\u0013";
        Object[] objectArray2 = objectArray;
        objectArray[9] = "Hmn`u=A+)\n\u036cQ\u0013kcsu!Mojn";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$14.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$14.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$14.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$14.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$14.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$14.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$14.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$14.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$14.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$14.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$14.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$14.b(376219902955445L, 0L);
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
        Method method = Rusherhack$14.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$14.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$14.a(l, l2);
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
                clazz3 = Rusherhack$14.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$14.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$14.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$14.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$14.b(376219902955445L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$14.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$14.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$14.b(376219902955445L, 0L);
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
            if (c == 'R' || c == 'H' || c == '\u00e7' || c == 'C') {
                field = Rusherhack$14.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'R' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'H' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e7' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$14.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'c' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$14.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$14" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$14.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}

