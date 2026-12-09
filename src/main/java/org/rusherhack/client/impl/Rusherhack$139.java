/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Quaternionf
 *  org.joml.Vector3f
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
import net.minecraft.class_10017;
import net.minecraft.class_11256;
import net.minecraft.class_8030;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$139
/* [decompilation] original superclass was java.lang.Record */ 
implements class_11256 {
    private final Quaternionf string125;
    private final class_8030 field20;
    private final int field165;
    private final Vector3f field382;
    private final int string131;
    private final class_10017 field135;
    private final int decode4;
    private final float field264;
    private final Quaternionf field373;
    private final class_8030 field175;
    private final int invoke67;
    private static final long a = RusherhackImpl47.a(3703300564569059705L, 4808670802218499225L, MethodHandles.lookup().lookupClass()).a(195798775033571L);
    private static final Object[] b = new Object[19];
    private static final String[] c = new String[19];

    public Quaternionf field498() {
        long l = a ^ 0x411157434F52L;
        return this.string125;
    }

    public Vector3f field65() {
        long l = a ^ 0x4916BB00C241L;
        return this.field382;
    }

    @Override
    public final boolean equals(Object object) {
        Rusherhack$139 c_C80A42 = object2;
        Object object2 = object;
        object = c_C80A42;
        return (boolean)(Boolean)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("equals", new Object[]{Rusherhack$139.class, "\u0172;\u03c1;\u03b3;\u049f;\u0184;\u029c;\u01a0;\u04cb;\u024d;\u01b7;\u00ba", "\u0172", "\u03c1", "\u03b3", "\u049f", "\u0184", "\u029c", "\u01a0", "\u04cb", "\u024d", "\u01b7", "\u00ba"}, object, object2);
    }

    @Override
    public final String toString() {
        return org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("toString", new Object[]{Rusherhack$139.class, "\u0172;\u03c1;\u03b3;\u049f;\u0184;\u029c;\u01a0;\u04cb;\u024d;\u01b7;\u00ba", "\u0172", "\u03c1", "\u03b3", "\u049f", "\u0184", "\u029c", "\u01a0", "\u04cb", "\u024d", "\u01b7", "\u00ba"}, this);
    }

    @Override
    public class_8030 comp_4274() {
        long l = a ^ 0x3A2477B0F3E2L;
        return this.field20;
    }

    @Override
    public int comp_4125() {
        long l = a ^ 0x10272FE864C4L;
        return this.string131;
    }

    public Rusherhack$139(class_10017 class_100172, Vector3f vector3f, Quaternionf quaternionf, Quaternionf quaternionf2, int n, int n2, int n3, int n4, float f, class_8030 record) {
        super(class_100172, vector3f, quaternionf, quaternionf2, n, n2, n3, n4, f, (class_8030)record2, class_11256.method_71535(n, n2, n3, n4, (class_8030)record2));
        Rusherhack$139 c_C80A42 = record2;
        Record record2 = record;
        record = c_C80A42;
    }

    public Quaternionf field538() {
        long l = a ^ 0x103478B719D6L;
        return this.field373;
    }

    @Override
    public int comp_4123() {
        long l = a ^ 0x49672757EFF2L;
        return this.invoke67;
    }

    public Rusherhack$139(class_10017 class_100172, Vector3f vector3f, Quaternionf quaternionf, Quaternionf quaternionf2, int n, int n2, int n3, int n4, float f, class_8030 class_80302, class_8030 record) {
        Rusherhack$139 c_C80A42 = record2;
        Record record2 = record;
        Record record3 = record = c_C80A42;
        Record record4 = record;
        Record record5 = record;
        Record record6 = record;
        Record record7 = record;
        ((Rusherhack$139)record).field135 = class_100172;
        ((Rusherhack$139)record7).field382 = vector3f;
        ((Rusherhack$139)record7).field373 = quaternionf;
        ((Rusherhack$139)record6).string125 = quaternionf2;
        ((Rusherhack$139)record6).decode4 = n;
        ((Rusherhack$139)record5).invoke67 = n2;
        ((Rusherhack$139)record5).field165 = n3;
        ((Rusherhack$139)record4).string131 = n4;
        ((Rusherhack$139)record4).field264 = f;
        ((Rusherhack$139)record3).field175 = class_80302;
        ((Rusherhack$139)record3).field20 = record2;
    }

    @Override
    public int comp_4124() {
        long l = a ^ 0x1E588E8BBDF5L;
        return this.field165;
    }

    @Override
    public int comp_4122() {
        long l = a ^ 0x3CD8A4109DEAL;
        return this.decode4;
    }

    public class_10017 field195() {
        long l = a ^ 0x11AEC9FF4B39L;
        return this.field135;
    }

    @Override
    public float comp_4133() {
        long l = a ^ 0xC142914DCA2L;
        return this.field264;
    }

    @Override
    public final int hashCode() {
        return (int)(Integer)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("hashCode", new Object[]{Rusherhack$139.class, "\u0172;\u03c1;\u03b3;\u049f;\u0184;\u029c;\u01a0;\u04cb;\u024d;\u01b7;\u00ba", "\u0172", "\u03c1", "\u03b3", "\u049f", "\u0184", "\u029c", "\u01a0", "\u04cb", "\u024d", "\u01b7", "\u00ba"}, this);
    }

    @Override
    public class_8030 comp_4128() {
        long l = a ^ 0x30DAFEACD7AL;
        return this.field175;
    }

    static {
        Rusherhack$139.a();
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
            case 0 -> 24;
            case 1 -> 48;
            case 2 -> 23;
            case 3 -> 26;
            case 4 -> 6;
            case 5 -> 33;
            case 6 -> 19;
            case 7 -> 61;
            case 8 -> 2;
            case 9 -> 4;
            case 10 -> 41;
            case 11 -> 8;
            case 12 -> 1;
            case 13 -> 60;
            case 14 -> 59;
            case 15 -> 14;
            case 16 -> 5;
            case 17 -> 53;
            case 18 -> 62;
            case 19 -> 12;
            case 20 -> 46;
            case 21 -> 36;
            case 22 -> 45;
            case 23 -> 10;
            case 24 -> 21;
            case 25 -> 25;
            case 26 -> 15;
            case 27 -> 7;
            case 28 -> 63;
            case 29 -> 3;
            case 30 -> 38;
            case 31 -> 51;
            case 32 -> 43;
            case 33 -> 49;
            case 34 -> 34;
            case 35 -> 17;
            case 36 -> 37;
            case 37 -> 58;
            case 38 -> 50;
            case 39 -> 44;
            case 40 -> 55;
            case 41 -> 11;
            case 42 -> 57;
            case 43 -> 27;
            case 44 -> 40;
            case 45 -> 56;
            case 46 -> 42;
            case 47 -> 16;
            case 48 -> 31;
            case 49 -> 20;
            case 50 -> 29;
            case 51 -> 22;
            case 52 -> 18;
            case 53 -> 54;
            case 54 -> 35;
            case 55 -> 13;
            case 56 -> 39;
            case 57 -> 47;
            case 58 -> 32;
            case 59 -> 28;
            case 60 -> 52;
            case 61 -> 30;
            case 62 -> 9;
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
        Rusherhack$139.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "T$'v=\u0004H>%*'\u0010X=n;#\u0018^84v&\u001cK:n/";
        objectArray[1] = Integer.TYPE;
        Rusherhack$139.c[1] = "java/lang/Integer";
        objectArray[2] = "b@y!\u0000\u0004`^0Y\u000f\by]l<\f";
        objectArray[3] = "{Dcsd\\{Dt/hSa\u000ft1hFf~&m9\u0004\"";
        objectArray[4] = "\u0001\u0002U\\\u0003]\u0003\u001c\u001c#\u001cS\u001a\u0015@\u001c\u0000]\u0000\u0016";
        objectArray[5] = "l\u000eda\u0001Sl\u000es=\r\\vEs#\rIq4(\u007f_\n";
        objectArray[6] = Float.TYPE;
        Rusherhack$139.c[6] = "java/lang/Float";
        objectArray[7] = "JT9&U[A[(i4UJP,3";
        objectArray[8] = "Jv('$\u0015\u0011<#\u001f\u04d2g\u0011ku}u\bLcrd";
        objectArray[9] = "aQoe4\r:\u001bd]\u02c1\u007f8\u001c%:6\u0002h]'6";
        objectArray[10] = "]jJ\u001c2H\u0006 A$\u0490:\u0004'\u0000C0GTf\u0002O";
        objectArray[11] = "\u0002|j{n\u0004Y6aC\u0175vXlj'qI\u00016!/";
        objectArray[12] = "9g6\u000f\bxb-=7\u03a0\n`n3LVs($oR";
        objectArray[13] = "\u0018u\tN-\u0013C?\u0002v\u01e4aA8C\u0011/\u001c\u0011yA\u001d";
        objectArray[14] = "^Br1Yu\u0005\by\t\u008a\u0007\u0005L'yS>YJw{";
        objectArray[15] = "\"\u0001yj\u0005LyKrR\u01e8>{L35\u0007C+\r19";
        objectArray[16] = "n2u5\\\u00065x~\r\u0386t5/(o\r\u001bh'/v";
        objectArray[17] = ">T:!;?e\u001e1\u0019\u021fMbBm'&vo\u0019=|";
        Object[] objectArray2 = objectArray;
        objectArray[18] = "\u007fgrmWF$-yU\u01894$i'%]\rxow'";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$139.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$139.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$139.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$139.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$139.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$139.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$139.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$139.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$139.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$139.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$139.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$139.b(548272179435499L, 0L);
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
        Method method = Rusherhack$139.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$139.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$139.a(l, l2);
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
                clazz3 = Rusherhack$139.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$139.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$139.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$139.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$139.b(548272179435499L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$139.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$139.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$139.b(548272179435499L, 0L);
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
            if (c == 'V' || c == 'o' || c == 'f' || c == '\u00e7') {
                field = Rusherhack$139.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'V' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'o' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'f' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$139.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d3' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c0' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$139.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$139" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$139.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}

