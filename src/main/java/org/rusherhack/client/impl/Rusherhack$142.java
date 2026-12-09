/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.runtime.ObjectMethods;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$271;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$142
/* [decompilation] original superclass was java.lang.Record */ {
    private final float decrypt8;
    private final class_2338 field476;
    private final class_2350 invoke92;
    private final Rusherhack$271 field598;
    private final float field442;
    private static final long a = RusherhackImpl47.a(439744875396104594L, 2666013539978495271L, MethodHandles.lookup().lookupClass()).a(63636617337669L);
    private static final Object[] b = new Object[11];
    private static final String[] c = new String[11];

    @Override
    public final String toString() {
        return org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("toString", new Object[]{Rusherhack$142.class, "\u0459;\u044f;\u03c4;\u041f;\u0538", "\u0459", "\u044f", "\u03c4", "\u041f", "\u0538"}, this);
    }

    public float method24() {
        long l = a ^ 0x5AB714BE09B7L;
        return this.field442;
    }

    public class_2350 decrypt10() {
        long l = a ^ 0x1AE72CE64C8AL;
        return this.invoke92;
    }

    @Override
    public final int hashCode() {
        return (int)(Integer)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("hashCode", new Object[]{Rusherhack$142.class, "\u0459;\u044f;\u03c4;\u041f;\u0538", "\u0459", "\u044f", "\u03c4", "\u041f", "\u0538"}, this);
    }

    public float field559() {
        long l = a ^ 0x306F7047845CL;
        return this.decrypt8;
    }

    public class_2338 field299() {
        long l = a ^ 0x29FB945180EEL;
        return this.field476;
    }

    @Override
    public final boolean equals(Object object) {
        Rusherhack$142 c_D08120 = object2;
        Object object2 = object;
        object = c_D08120;
        return (boolean)(Boolean)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("equals", new Object[]{Rusherhack$142.class, "\u0459;\u044f;\u03c4;\u041f;\u0538", "\u0459", "\u044f", "\u03c4", "\u041f", "\u0538"}, object, object2);
    }

    private Rusherhack$142(class_2338 class_23382, class_2350 class_23502, float f, float f2, Rusherhack$271 object) {
        Rusherhack$142 c_D08120 = object2;
        Object object2 = object;
        Object object3 = object = c_D08120;
        Object object4 = object;
        ((Rusherhack$142)object).field476 = class_23382;
        ((Rusherhack$142)object4).invoke92 = class_23502;
        ((Rusherhack$142)object4).decrypt8 = f;
        ((Rusherhack$142)object3).field442 = f2;
        ((Rusherhack$142)object3).field598 = object2;
    }

    public Rusherhack$271 string138() {
        long l = a ^ 0x49D1B3BCFDC7L;
        return this.field598;
    }

    static {
        Rusherhack$142.a();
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
            case 0 -> 27;
            case 1 -> 50;
            case 2 -> 41;
            case 3 -> 17;
            case 4 -> 37;
            case 5 -> 9;
            case 6 -> 2;
            case 7 -> 51;
            case 8 -> 19;
            case 9 -> 3;
            case 10 -> 6;
            case 11 -> 54;
            case 12 -> 59;
            case 13 -> 32;
            case 14 -> 20;
            case 15 -> 48;
            case 16 -> 60;
            case 17 -> 18;
            case 18 -> 44;
            case 19 -> 45;
            case 20 -> 23;
            case 21 -> 58;
            case 22 -> 13;
            case 23 -> 7;
            case 24 -> 10;
            case 25 -> 22;
            case 26 -> 25;
            case 27 -> 34;
            case 28 -> 11;
            case 29 -> 5;
            case 30 -> 28;
            case 31 -> 62;
            case 32 -> 47;
            case 33 -> 43;
            case 34 -> 52;
            case 35 -> 15;
            case 36 -> 8;
            case 37 -> 1;
            case 38 -> 39;
            case 39 -> 30;
            case 40 -> 29;
            case 41 -> 40;
            case 42 -> 42;
            case 43 -> 53;
            case 44 -> 4;
            case 45 -> 63;
            case 46 -> 0;
            case 47 -> 49;
            case 48 -> 35;
            case 49 -> 21;
            case 50 -> 55;
            case 51 -> 61;
            case 52 -> 26;
            case 53 -> 46;
            case 54 -> 14;
            case 55 -> 16;
            case 56 -> 56;
            case 57 -> 38;
            case 58 -> 31;
            case 59 -> 33;
            case 60 -> 57;
            case 61 -> 36;
            case 62 -> 24;
            default -> 12;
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
        Rusherhack$142.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "]\reO#[A\u0017g\u00139OQ\u0014,\u0002=GW\u0011vO8CB\u0013,\u025a";
        objectArray[1] = Float.TYPE;
        Rusherhack$142.c[1] = "java/lang/Float";
        objectArray[2] = "^T\"\u001e&G^T5B*HD\u001f5\\*]Cnd\u0003x\u0016";
        objectArray[3] = "-u\u001a\u0012U\u0003-u\rNY\f7>\rPY\u00190O\\\u000f\rZ";
        objectArray[4] = "Ps\u000f/T6Li\rsN\"\\jFbJ*Zo\u001c/O.OmF\u04cd";
        objectArray[5] = "\u001b\u001d\u0007W\u0014)\u0010\u0012\u0016\u0018u'\u001b\u0019\u0012B";
        objectArray[6] = "st/O<v2l|=\u0403\u000esi)\u0005*61trG";
        objectArray[7] = "R\f\u0015'2t\u0013\u0014FU\u041b\fQ\nJ$ql\u0013MY6";
        objectArray[8] = "hSdoD})K7\u001d\u050c\u0005hU d\fh6\u0018:,";
        objectArray[9] = "&Is,rNgQ ^\u03c66%\t cv\u000e\"X)d";
        Object[] objectArray2 = objectArray;
        objectArray[10] = "gt\u0015':%&lFU\u0455]d4Fh>eceOo";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$142.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$142.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$142.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$142.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$142.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$142.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$142.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$142.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$142.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$142.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$142.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$142.b(400883161902695L, 0L);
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
        Method method = Rusherhack$142.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$142.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$142.a(l, l2);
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
                clazz3 = Rusherhack$142.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$142.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$142.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$142.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$142.b(400883161902695L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$142.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$142.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$142.b(400883161902695L, 0L);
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
            if (c == '\u00c5' || c == 'Y' || c == '\u00e0' || c == 'd') {
                field = Rusherhack$142.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c5' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'Y' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e0' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$142.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f1' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$142.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$142" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$142.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}

