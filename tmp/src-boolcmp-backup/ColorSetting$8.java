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
import org.rusherhack.client.impl.ListHudElementImpl2;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ColorSetting$8
extends ColorSetting {
    private static final long a = RusherhackImpl47.a(-1424872095230496765L, -4458989285124094328L, MethodHandles.lookup().lookupClass()).a(228252061373697L);
    private static final Object[] m = new Object[21];
    private static final String[] n = new String[21];

    public ColorSetting$8(ListHudElementImpl2 c_87C01E, String string, Color object) {
        ColorSetting$8 c_95B89F = object2;
        Object object2 = object;
        object = c_95B89F;
    }

    @Override
    public boolean isThemeSync() {
        boolean bl;
        block5: {
            block6: {
                long l = a ^ 0x41EF91F417EEL;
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
                        throw ColorSetting$8.a(class_1512);
                    }
                    return (3 >> 1) != 0;
                }
                catch (class_151 class_1513) {
                    throw ColorSetting$8.a(class_1513);
                }
            }
            bl = super.isThemeSync();
        }
        return bl;
    }

    @Override
    public Color getValue() {
        block5: {
            CallSite callSite;
            long l;
            block4: {
                l = a ^ 0x4B783A55B5FFL;
                CallSite callSite2 = ColorSetting$8.d("I", (long)5845200064416840008L, (long)l);
                try {
                    try {
                        callSite = RusherHackAPI.getHudManager();
                        if (callSite2 != null) break block4;
                        if (ColorSetting$8.d("W", (Object)callSite, (long)5845569398249035756L, (long)l) == false) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw (Throwable)ColorSetting$8.d("I", (Object)class_1512, (long)5843528128026166820L, (long)l);
                    }
                    callSite = RusherHackAPI.getHudManager();
                }
                catch (class_151 class_1513) {
                    throw (Throwable)ColorSetting$8.d("I", (Object)class_1513, (long)5843528128026166820L, (long)l);
                }
            }
            return ColorUtils.transparency(ColorSetting$8.d("W", (Object)callSite, (long)5845617874269842750L, (long)l), this.getAlpha());
        }
        return super.getValue();
    }

    static {
        ColorSetting$8.c();
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int i(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (ColorSetting$8.n[n3] != null) {
            return n3;
        }
        Object object = m[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 38;
            case 1 -> 1;
            case 2 -> 41;
            case 3 -> 23;
            case 4 -> 55;
            case 5 -> 26;
            case 6 -> 14;
            case 7 -> 52;
            case 8 -> 2;
            case 9 -> 42;
            case 10 -> 46;
            case 11 -> 47;
            case 12 -> 7;
            case 13 -> 36;
            case 14 -> 28;
            case 15 -> 25;
            case 16 -> 50;
            case 17 -> 22;
            case 18 -> 9;
            case 19 -> 17;
            case 20 -> 44;
            case 21 -> 35;
            case 22 -> 39;
            case 23 -> 58;
            case 24 -> 5;
            case 25 -> 19;
            case 26 -> 43;
            case 27 -> 37;
            case 28 -> 49;
            case 29 -> 45;
            case 30 -> 11;
            case 31 -> 59;
            case 32 -> 8;
            case 33 -> 27;
            case 34 -> 10;
            case 35 -> 33;
            case 36 -> 40;
            case 37 -> 4;
            case 38 -> 18;
            case 39 -> 32;
            case 40 -> 31;
            case 41 -> 34;
            case 42 -> 63;
            case 43 -> 12;
            case 44 -> 0;
            case 45 -> 30;
            case 46 -> 61;
            case 47 -> 16;
            case 48 -> 21;
            case 49 -> 20;
            case 50 -> 53;
            case 51 -> 15;
            case 52 -> 62;
            case 53 -> 3;
            case 54 -> 48;
            case 55 -> 29;
            case 56 -> 56;
            case 57 -> 6;
            case 58 -> 57;
            case 59 -> 13;
            case 60 -> 51;
            case 61 -> 24;
            case 62 -> 54;
            default -> 60;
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
        ColorSetting$8.n[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = m;
        m[0] = "*JA34c6PCo.w&S\b~*\u007f VR3/{5T\b\u029b";
        objectArray[1] = "\u0007\\ 3U\u001d\u0007\\7oY\u0012\u001d\u00177qY\u0007\u001afe(\t";
        objectArray[2] = "S'H,H7O=JpR#_>\u0001aV+Y;[,[2U{}wI*Y'gcY)}\u0005f";
        objectArray[3] = "[TN\nh\bGNLVr\u001cWM\u0007Gv\u0014QH]\n{\r]\bZ]i\tQK\u0007mR\bPkHJ{\u001aQT";
        objectArray[4] = Boolean.TYPE;
        ColorSetting$8.n[4] = "java/lang/Boolean";
        objectArray[5] = "\"sz-pf>ixqjr.j3`nz(oi-k~=m3\u0426";
        objectArray[6] = "6(\u001a\u001cAD\u001f\u0011\u0006\u0006C\u0018\u0005\u0005\u0016\u0005\b\t\u0002\u0016\u0010@U\u000f\u0019\u0010\u001c\u0000AD>\u0001\u0001\u001aO\u0004\n_";
        objectArray[7] = "\u0005cMq\u0018f\u0018v\u0015SYk\u0000p";
        objectArray[8] = "AOJb\u0017&]UH>\r2MV\u0003/\t:KSYb\u0004#G\u0013^)\u0011'GSJb&<BR_\u001f\u0000'ZTC+";
        objectArray[9] = Integer.TYPE;
        ColorSetting$8.n[9] = "java/lang/Integer";
        objectArray[10] = "M\u0010.O%4Q\n,\u0013? A\tg\u000283GL<\u0015>-QL\n\u000e;.P7=\b;2";
        objectArray[11] = "JJ}h\u0006\u0004AEl'g\nJNh}";
        objectArray[12] = "L\u007f\u001c?rx\u001cy_\u0000e\u001d\u0001qZ:kf\u001bj\u000e\u0000}|J*\u0007{gg\u001e\u0010";
        objectArray[13] = "9#tQ,Lh3-THOi X\r0@m\\/\u000f:Idf \r/@\u0004";
        objectArray[14] = "\u0015\u007fDNCfBmF\f(8A~v\rD\u0012Ed_\u001fE-,8\u0006\u001aU=RbM\u001a\u0010W";
        objectArray[15] = "\u001d\tD\u0012R[E\u001f\u0017\u0007hEX\u000e\u001f\f\u0010PX\n\u001f\u001c\u00199\u001f\u000bH\u0014\u000fY_\u0001E\u0014h\u0007D\u0015\u0010\u0017R\bF\u0000\u0019wUU\u0013\u0004\u001e\u0017\u0015_\u001e\u0004y";
        objectArray[16] = "\u0006< \t<\u001c\\w LV\u0003GP*\u00193\u000fwk.\u0013,9Mj!\u0019:b\u0006|/\u001a)\u0004Y~t\u0004V";
        objectArray[17] = "`\u00195;6!0\u001fv\u0004') ( `5)\\K%5+#<\u000b/8+D";
        objectArray[18] = "~S^V\fm$\u0018^\u0013f|)\u001flQ\u0007v-\u0019E`\u0001w#\u00194\u0016\n\"'\u0004TV\u0000/'c";
        objectArray[19] = "}PBRe\u0007'\u001bB\u0017\u000f\u0018</LHe\u0010#+OKh\u0003\u001c\u0011NDb\u0015GZXJa\u0006!\u0005Z\u0011\u007fy";
        Object[] objectArray2 = objectArray;
        objectArray[20] = "\u000f0_aDO\fpC&>\u02b34|]dPNF?\u0019`[1";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ColorSetting$8.i(l, l2);
            object = m[n];
            try {
                if (!(object instanceof String)) break block2;
                ColorSetting$8.m[n] = clazz = Class.forName(ColorSetting$8.n[n]);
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
        Field field = ColorSetting$8.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ColorSetting$8.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = ColorSetting$8.i(l, l2);
        Object object = m[n];
        if (object instanceof String) {
            String string = ColorSetting$8.n[n];
            int n2 = string.indexOf(8);
            Class clazz = ColorSetting$8.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ColorSetting$8.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ColorSetting$8.e(clazz3, string2, clazz2)) != null) {
                    ColorSetting$8.m[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ColorSetting$8.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ColorSetting$8.m[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ColorSetting$8.j(823995968887541L, 0L);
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
        Method method = ColorSetting$8.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ColorSetting$8.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = ColorSetting$8.i(l, l2);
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
                String string2 = ColorSetting$8.n[n];
                int n3 = string2.indexOf(8);
                clazz3 = ColorSetting$8.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ColorSetting$8.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ColorSetting$8.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        ColorSetting$8.m[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ColorSetting$8.j(823995968887541L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ColorSetting$8.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ColorSetting$8.m[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ColorSetting$8.j(823995968887541L, 0L);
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
            if (c == '\u00da' || c == 'F' || c == '\u00ec' || c == '\u00f3') {
                field = ColorSetting$8.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00da' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'F' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ec' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ColorSetting$8.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'W' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'I' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ColorSetting$8.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ColorSetting$8" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ColorSetting$8.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
}

