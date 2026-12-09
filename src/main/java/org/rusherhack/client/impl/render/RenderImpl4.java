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
import java.util.Objects;
import net.minecraft.class_151;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.render.RenderImpl3;
import org.rusherhack.local.LocalAccess;

public final class RenderImpl4
/* [decompilation] original superclass was java.lang.Record */ {
    private final class_243 string42;
    private final class_2350[] field629;
    private final class_243 method30;
    private static int[] string5;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public RenderImpl4(class_243 class_2432, class_243 class_2433, class_2350 ... class_2350Array) {
        class_2350[] class_2350Array2 = class_2350Array3;
        class_2350[] class_2350Array3 = class_2350Array;
        class_2350Array = class_2350Array2;
        class_2350Array.string42 = class_2432;
        class_2350Array.method30 = class_2433;
        class_2350Array.field629 = class_2350Array3;
    }

    public static String invoke117(String string) {
        long l = a ^ 0x7682DF7597C2L;
        String string2 = string;
        int n = string2.length();
        int n2 = n - (3 >> 1);
        char[] cArray = new char[n];
        int n3 = (2 ^ 5) << 4 ^ 5;
        int unused0 = (3 ^ 5) << 4 ^ (3 ^ 5) << (2 ^ 3);
        int n4 = n2;
        int n5 = 3 << 3;
        try {
            while (true) {
                try {
                    if (n4 < 0) break;
                    int n6 = n2--;
                    cArray[n6] = (char)(string2.charAt(n6) ^ n5);
                    if (n2 < 0) break;
                }
                catch (class_151 class_1512) {
                    throw RenderImpl4.a(class_1512);
                }
                int n7 = n2--;
                cArray[n7] = (char)(string2.charAt(n7) ^ n3);
                n4 = n2;
            }
        }
        catch (class_151 class_1513) {
            throw RenderImpl4.a(class_1513);
        }
        return new String(cArray);
    }

    public class_2350[] invoke126() {
        long l = a ^ 0x47BC7960A5A5L;
        return this.field629;
    }

    @Override
    public int hashCode() {
        long l = a ^ 0x4F49C09020E5L;
        Object[] objectArray = new Object[2];
        objectArray[3 >> 2] = this.string42;
        objectArray[3 >> 1] = this.method30;
        return (int)RenderImpl4.a("c", (Object)objectArray, (long)6094134357823370217L, (long)l);
    }

    public class_243 field414() {
        long l = a ^ 0x1113FE1F3199L;
        return this.method30;
    }

    @Override
    public final String toString() {
        return org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("toString", new Object[]{RenderImpl4.class, "\u01b6;\u0268;\u0575", "\u01b6", "\u0268", "\u0575"}, this);
    }

    public class_243 field270() {
        long l = a ^ 0x596191A9B982L;
        return this.string42;
    }

    @Override
    public boolean equals(Object object) {
        boolean bl;
        block22: {
            block23: {
                boolean bl2;
                RenderImpl4 c_1F2043;
                String[] stringArray;
                block20: {
                    Object object2;
                    block18: {
                        block19: {
                            long l = a ^ 0x28382DC6A8E5L;
                            stringArray = RenderImpl3.field48();
                            c_1F2043 = c_1F20432;
                            try {
                                try {
                                    object2 = c_1F2043;
                                    if (stringArray != null) break block18;
                                    if (object2 == object) {
                                    }
                                    break block19;
                                }
                                catch (class_151 class_1512) {
                                    throw RenderImpl4.a(class_1512);
                                }
                                return (5 >> 2) != 0;
                            }
                            catch (class_151 class_1513) {
                                throw RenderImpl4.a(class_1513);
                            }
                        }
                        object2 = object;
                    }
                    try {
                        bl2 = object2 instanceof RenderImpl4;
                        if (stringArray != null) break block20;
                        if (bl2) {
                        }
                    }
                    catch (class_151 class_1514) {
                        throw RenderImpl4.a(class_1514);
                    }
                    bl2 = false;
                }
                return bl2;
                RenderImpl4 c_1F20432 = (RenderImpl4)object;
                try {
                    try {
                        try {
                            try {
                                bl = Objects.equals(c_1F2043.method30, c_1F20432.method30);
                                if (stringArray != null) break block22;
                                if (bl) {
                                }
                                break block23;
                            }
                            catch (class_151 class_1515) {
                                throw RenderImpl4.a(class_1515);
                            }
                            bl = Objects.equals(c_1F2043.string42, c_1F20432.string42);
                            if (stringArray != null) break block22;
                        }
                        catch (class_151 class_1516) {
                            throw RenderImpl4.a(class_1516);
                        }
                        if (bl) {
                        }
                        break block23;
                    }
                    catch (class_151 class_1517) {
                        throw RenderImpl4.a(class_1517);
                    }
                    return (3 >> 1) != 0;
                }
                catch (class_151 class_1518) {
                    throw RenderImpl4.a(class_1518);
                }
            }
            bl = false;
        }
        return bl;
    }

    public static void field159(int[] nArray) {
        string5 = nArray;
    }

    public static int[] field613() {
        return string5;
    }

    static {
        a = RusherhackImpl47.a(-3370563725580516608L, -552898584244663833L, MethodHandles.lookup().lookupClass()).a(104440389883885L);
        long l = a ^ 0x25AAF9C52F53L;
        b = new Object[27];
        c = new String[27];
        RenderImpl4.a();
        if (RenderImpl4.field613() != null) {
            RenderImpl4.a("c", (Object)new int[5], (long)6567407920135151102L, (long)l);
        }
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
            case 0 -> 24;
            case 1 -> 25;
            case 2 -> 11;
            case 3 -> 19;
            case 4 -> 35;
            case 5 -> 6;
            case 6 -> 26;
            case 7 -> 51;
            case 8 -> 21;
            case 9 -> 18;
            case 10 -> 43;
            case 11 -> 60;
            case 12 -> 30;
            case 13 -> 27;
            case 14 -> 28;
            case 15 -> 29;
            case 16 -> 0;
            case 17 -> 49;
            case 18 -> 59;
            case 19 -> 7;
            case 20 -> 20;
            case 21 -> 42;
            case 22 -> 15;
            case 23 -> 58;
            case 24 -> 52;
            case 25 -> 63;
            case 26 -> 8;
            case 27 -> 1;
            case 28 -> 22;
            case 29 -> 50;
            case 30 -> 53;
            case 31 -> 36;
            case 32 -> 45;
            case 33 -> 57;
            case 34 -> 4;
            case 35 -> 47;
            case 36 -> 48;
            case 37 -> 54;
            case 38 -> 3;
            case 39 -> 2;
            case 40 -> 32;
            case 41 -> 61;
            case 42 -> 40;
            case 43 -> 38;
            case 44 -> 34;
            case 45 -> 12;
            case 46 -> 13;
            case 47 -> 31;
            case 48 -> 14;
            case 49 -> 16;
            case 50 -> 33;
            case 51 -> 17;
            case 52 -> 44;
            case 53 -> 56;
            case 54 -> 46;
            case 55 -> 37;
            case 56 -> 41;
            case 57 -> 39;
            case 58 -> 55;
            case 59 -> 5;
            case 60 -> 9;
            case 61 -> 23;
            case 62 -> 62;
            default -> 10;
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
        RenderImpl4.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "#cY98\u0017(lHvE\u000f;kA?";
        objectArray[1] = Integer.TYPE;
        RenderImpl4.c[1] = "java/lang/Integer";
        objectArray[2] = Character.TYPE;
        RenderImpl4.c[2] = "java/lang/Character";
        objectArray[3] = "@n&D&.\\t$\u0018<:Lwo\t82Jr5D=6_po\u001815Ky3D\u014d";
        objectArray[4] = ".Z\u0002\\|\u0016.Z\u0015\u0000p\u00194\u0011\u0015\u001ep\f3`GG ";
        objectArray[5] = "#\bF7){#\bQk%t9CQu%a>2\u0000-w";
        objectArray[6] = "9tGUu:%nE\to.5m\u000e\u0018k&3hTUn\"&j\u000e\tb!2cRU\u0526";
        objectArray[7] = "\fI\u001e?\n4yi\u00150\u001b{\u0004q\u00067\u00122l";
        objectArray[8] = "Ho`Yg\u0013Vgz\u0016\u0006\u0004HkuL:";
        objectArray[9] = "A>\f1C6J1\u001d~\"8A:\u0019$";
        objectArray[10] = Boolean.TYPE;
        RenderImpl4.c[10] = "java/lang/Boolean";
        objectArray[11] = "m?";
        objectArray[12] = "b\u0019";
        objectArray[13] = Void.TYPE;
        RenderImpl4.c[13] = "java/lang/Void";
        objectArray[14] = "_e\r\u001c\u000fhi@\r\u001c\u00184eO\u0017W\u0018*eZ\u0010&Iu1\u0019X";
        objectArray[15] = "5\u0015W%~\u0013@5\\*o\\!;W!k\u0006U";
        objectArray[16] = "$\u001cB=8;|\u0001\u0018k_\u052a\u001eAX\".,p\u001aD=4";
        objectArray[17] = "WQltR_^Vp\u001bSB^\u0014_g8\u001b[\u0013m'DCY\u0014-\u001b\u0001G\u000e\f*i\u0000R\bS\u0016";
        objectArray[18] = "J8\u000e\n=BC?\u0012e3RLh\b\u0005W\u0006Fz\u000fY+^D}Oe";
        objectArray[19] = "@y,zrI\u001d !`\u0011\u00c2|-~#aXDt$g+&";
        objectArray[20] = "\u0010Q[-\rPHL\u0001{j\u01a2*\rN/\u0005U\u0017\u0007[%\b<\u001bYQ4\u0000V\u0010YO+j";
        objectArray[21] = "Wqt\u0014L/\u000fl.B+\u0223m&dL@3\\#b\u000eS";
        objectArray[22] = ":\u001ekP\u0001]b\u00031\u0006fX\u0000Im\n\u0001CcLoGX1;\u001e<P\u0014R>\u001cq\tf";
        objectArray[23] = "V6$;/wZ\"6&\u001f/\u0002)8Dv)\u00166&{n \n5X}s2\u0010n$%q5PR";
        objectArray[24] = "LSk\u001f\u001c\u0014\u0014N1I{\u01c6v\u0004{G\u0010\bG\u0001}\u0005\u0003";
        objectArray[25] = "t$C\bCux0Q\u0015s 0=V\u0013\bMw U\u0011\u00170+8C\bss)*Y\u0013\u000e/1<@wM?;.\\\t\fpv0?";
        Object[] objectArray2 = objectArray;
        objectArray[26] = "hC\u0004w\u0006j0^^!a\u055fR\u001f\u0011u\u000eoo\u0015\u0004\u007f\u0003\u0006";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RenderImpl4.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                RenderImpl4.b[n] = clazz = Class.forName(c[n]);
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
        Field field = RenderImpl4.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RenderImpl4.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = RenderImpl4.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = RenderImpl4.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RenderImpl4.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RenderImpl4.a(clazz3, string2, clazz2)) != null) {
                    RenderImpl4.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RenderImpl4.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RenderImpl4.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RenderImpl4.b(658232001334148L, 0L);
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
        Method method = RenderImpl4.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RenderImpl4.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = RenderImpl4.a(l, l2);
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
                clazz3 = RenderImpl4.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RenderImpl4.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RenderImpl4.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        RenderImpl4.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RenderImpl4.b(658232001334148L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RenderImpl4.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RenderImpl4.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RenderImpl4.b(658232001334148L, 0L);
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
            if (c == '\u00cc' || c == '\u00f8' || c == 'd' || c == '\u00e0') {
                field = RenderImpl4.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cc' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f8' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'd' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RenderImpl4.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e9' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'c' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = RenderImpl4.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/render/RenderImpl4" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RenderImpl4.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

