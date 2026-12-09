/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.ResizeableHudElementImpl3;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.ResizeableHudElementImpl6;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ColorSetting$7
extends ColorSetting {
    private static final long a = RusherhackImpl47.a(456421205125906969L, -9132455197599390017L, MethodHandles.lookup().lookupClass()).a(111458505259271L);
    private static final Object[] m = new Object[21];
    private static final String[] n = new String[21];

    @Override
    public boolean isThemeSync() {
        boolean bl;
        block5: {
            block6: {
                long l = a ^ 0x4DE5AAFCCFDDL;
                Setting[] settingArray = ResizeableHudElementImpl3.invoke62();
                try {
                    try {
                        bl = RusherHackAPI.getHudManager().isThemeColorSynced();
                        if (settingArray != null) break block5;
                        if (bl) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw ColorSetting$7.a(class_1512);
                    }
                    return (4 ^ 5) != 0;
                }
                catch (class_151 class_1513) {
                    throw ColorSetting$7.a(class_1513);
                }
            }
            bl = super.isThemeSync();
        }
        return bl;
    }

    public ColorSetting$7(ResizeableHudElementImpl6 c_DAE861, String string, Color object) {
        ColorSetting$7 c_8A9AA8 = object2;
        Object object2 = object;
        object = c_8A9AA8;
    }

    @Override
    public Color getValue() {
        block5: {
            CallSite callSite;
            long l;
            block4: {
                l = a ^ 0x4772015D6DCCL;
                CallSite callSite2 = ColorSetting$7.d("M", (long)5845211936197381571L, (long)l);
                try {
                    try {
                        callSite = ColorSetting$7.d("M", (long)5843644281352160387L, (long)l);
                        if (callSite2 != null) break block4;
                        if (ColorSetting$7.d("o", (Object)callSite, (long)5845642953028310508L, (long)l) == false) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw ColorSetting$7.d("M", (Object)class_1512, (long)5845551113109270780L, (long)l);
                    }
                    callSite = ColorSetting$7.d("M", (long)5843644281352160387L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw ColorSetting$7.d("M", (Object)class_1513, (long)5845551113109270780L, (long)l);
                }
            }
            return ColorSetting$7.d("M", (Object)ColorSetting$7.d("o", (Object)callSite, (long)5845421199447612984L, (long)l), (int)ColorSetting$7.d("o", (Object)this, (long)5843462994293292648L, (long)l), (long)5843624654763403667L, (long)l);
        }
        return super.getValue();
    }

    static {
        ColorSetting$7.c();
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int i(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (ColorSetting$7.n[n3] != null) {
            return n3;
        }
        Object object = m[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 59;
            case 1 -> 8;
            case 2 -> 14;
            case 3 -> 21;
            case 4 -> 54;
            case 5 -> 15;
            case 6 -> 41;
            case 7 -> 23;
            case 8 -> 5;
            case 9 -> 40;
            case 10 -> 6;
            case 11 -> 48;
            case 12 -> 30;
            case 13 -> 33;
            case 14 -> 28;
            case 15 -> 20;
            case 16 -> 25;
            case 17 -> 44;
            case 18 -> 26;
            case 19 -> 57;
            case 20 -> 1;
            case 21 -> 58;
            case 22 -> 18;
            case 23 -> 27;
            case 24 -> 62;
            case 25 -> 51;
            case 26 -> 56;
            case 27 -> 32;
            case 28 -> 12;
            case 29 -> 22;
            case 30 -> 37;
            case 31 -> 43;
            case 32 -> 19;
            case 33 -> 34;
            case 34 -> 11;
            case 35 -> 46;
            case 36 -> 4;
            case 37 -> 3;
            case 38 -> 35;
            case 39 -> 50;
            case 40 -> 36;
            case 41 -> 31;
            case 42 -> 0;
            case 43 -> 42;
            case 44 -> 16;
            case 45 -> 9;
            case 46 -> 55;
            case 47 -> 24;
            case 48 -> 47;
            case 49 -> 38;
            case 50 -> 10;
            case 51 -> 2;
            case 52 -> 17;
            case 53 -> 60;
            case 54 -> 52;
            case 55 -> 53;
            case 56 -> 39;
            case 57 -> 49;
            case 58 -> 13;
            case 59 -> 29;
            case 60 -> 7;
            case 61 -> 45;
            case 62 -> 61;
            default -> 63;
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
        ColorSetting$7.n[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = m;
        m[0] = "d1dKIcx+f\u0017Swh(-\u0006W\u007fn-wKR{{/-\u008f";
        objectArray[1] = "\u0018o\u0018\u0018)r\u0005z@:h\u007f\u001d|";
        objectArray[2] = "?x:\u0017$e#b8K>q3asZ:y5d)\u00177`9$.\\\"d9d:\u0017\u0015\u007f<e/j3d$c3^";
        objectArray[3] = Integer.TYPE;
        ColorSetting$7.n[3] = "java/lang/Integer";
        objectArray[4] = "yC\\_\u0018\u001deY^\u0003\u0002\tuZ\u0015\u0012\u0006\u0001s_O_\u000b\u0018\u007f\u001fi\u0004\u0019\u0000sCs\u0010\t\u0003War";
        objectArray[5] = "S\u000e%p5\u001fO\u0014',/\u000b_\u0017l=+\u0003Y\u00126p&\u001aUR1'4\u001eY\u0011l\u0017\u000f\u001fX1#0&\rY\u000e";
        objectArray[6] = "^hyT\u0002\u0017Br{\b\u0018\u0003Rq0\u0019\u001f\u0010T4k\u000e\u0019\u000eB4]\u0015\u001c\rCOj\u0013\u001c\u0011";
        objectArray[7] = Boolean.TYPE;
        ColorSetting$7.n[7] = "java/lang/Boolean";
        objectArray[8] = "l\u000bAbz\\l\u000bV>vSv@V vFq1\u0004y&";
        objectArray[9] = "=|\"DQ+!f \u0018K?1ek\tO77`1DJ3\"bk\u044f";
        objectArray[10] = "FQ|fj\u0013oh`|hOu|p\u007f#^rov:~Xiizzj\u0013Nxg`dSz&";
        objectArray[11] = "JYgy\u0016\u0004AVv6w\nJ]rl";
        objectArray[12] = "\u0006\u0019\u00145!\\\u0016\fO_w\t\u001a9\u0018;e\tf\u001fK/u\u0004Y\u0006Kc\u0018";
        objectArray[13] = "=d-aC\u0002k5!k(Rj\"\u0006dP]n^uiG@be3;FC\u0007";
        objectArray[14] = "\t\"2#\u000f\u0012Ofazu\r^ \u0019b\u0019'Z:0p\u0018\u00183g(m\u0013\u000bSmap\u001cb";
        objectArray[15] = "Y\u000f7M[0\b\u0002-\t:=\u001f\f0\rB(\u001f\b0\u001dKA\u001d_&\u001bZ~\u0004_jv\u0000(\n\u00183MFz\u000b\u001bV\u000e\u00001\b\u0005i\u0017\u0000}e";
        objectArray[16] = "\b9]\u0010J`\u0002p@\u001f#aH\u0014O\u001bFmx/K\u0011Y[B.D\u001bO\u0000\u000f8U\u0012\u00181MqB\u0018#";
        objectArray[17] = "|.9Ib`vg$F\u000bo*#\u0013Uje.%:dld %KW1p*?tN1<G";
        objectArray[18] = "?&\f\u0011\u0004;5o\u0011\u001em:\u007f\u0018\u001a\u0010\u00072`\u001c\u0019\u0013\n!_&\u0018\u001c\u00007\u0004k\u000e\r\t`5)G\u001a\u0003[";
        objectArray[19] = "\rNA\u00066\u001b\u001d[\u001alf#PB\u0014\u0013jC\u0002RM\u001e\u000f\u001e\u001f\u0000[\toL\u000fYVl";
        Object[] objectArray2 = objectArray;
        objectArray[20] = "1\u001d6\u0012`\u001d~No\u0013\u0018\u02a5\u000f@b\u0013vZv\u0003jEz'";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ColorSetting$7.i(l, l2);
            object = m[n];
            try {
                if (!(object instanceof String)) break block2;
                ColorSetting$7.m[n] = clazz = Class.forName(ColorSetting$7.n[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field e(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field f(Class clazz, String string, Class clazz2) {
        Field field = ColorSetting$7.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ColorSetting$7.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = ColorSetting$7.i(l, l2);
        Object object = m[n];
        if (object instanceof String) {
            String string = ColorSetting$7.n[n];
            int n2 = string.indexOf(8);
            Class clazz = ColorSetting$7.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ColorSetting$7.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ColorSetting$7.e(clazz3, string2, clazz2)) != null) {
                    ColorSetting$7.m[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ColorSetting$7.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ColorSetting$7.m[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ColorSetting$7.j(793351666951417L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method e(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method f(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = ColorSetting$7.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ColorSetting$7.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = ColorSetting$7.i(l, l2);
        Object object = m[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = ColorSetting$7.n[n];
                int n3 = string2.indexOf(8);
                clazz3 = ColorSetting$7.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ColorSetting$7.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ColorSetting$7.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        ColorSetting$7.m[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ColorSetting$7.j(793351666951417L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ColorSetting$7.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ColorSetting$7.m[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ColorSetting$7.j(793351666951417L, 0L);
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

    private static MethodHandle c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'V' || c == 'W' || c == 'L' || c == 'K') {
                field = ColorSetting$7.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'V' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'W' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'L' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ColorSetting$7.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'o' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'M' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ColorSetting$7.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ColorSetting$7" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ColorSetting$7.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

