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
import org.rusherhack.client.impl.ShortListHudElementImpl6;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ColorSetting$5
extends ColorSetting {
    private static final long a = RusherhackImpl47.a(1017057753564117302L, -7481998160152901907L, MethodHandles.lookup().lookupClass()).a(53186386115731L);
    private static final Object[] m = new Object[21];
    private static final String[] n = new String[21];

    @Override
    public boolean isThemeSync() {
        boolean bl;
        block5: {
            block6: {
                long l = a ^ 0x467EAFA15110L;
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
                        throw ColorSetting$5.a(class_1512);
                    }
                    return (3 & 5) != 0;
                }
                catch (class_151 class_1513) {
                    throw ColorSetting$5.a(class_1513);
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
                l = a ^ 0x4CE90400F301L;
                CallSite callSite2 = ColorSetting$5.d("\u00e4", (long)5845180938116146691L, (long)l);
                try {
                    try {
                        callSite = ColorSetting$5.d("\u00e4", (long)5843609450689303289L, (long)l);
                        if (callSite2 != null) break block4;
                        if (ColorSetting$5.d("\u00e6", (Object)callSite, (long)5845601530026911740L, (long)l) == false) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw ColorSetting$5.d("\u00e4", (Object)class_1512, (long)5843470420200532942L, (long)l);
                    }
                    callSite = ColorSetting$5.d("\u00e4", (long)5843609450689303289L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw ColorSetting$5.d("\u00e4", (Object)class_1513, (long)5843470420200532942L, (long)l);
                }
            }
            return ColorSetting$5.d("\u00e4", (Object)ColorSetting$5.d("\u00e6", (Object)callSite, (long)5845494276696196704L, (long)l), (int)ColorSetting$5.d("\u00e6", (Object)this, (long)5843691302841618757L, (long)l), (long)5845434556535301213L, (long)l);
        }
        return super.getValue();
    }

    public ColorSetting$5(ShortListHudElementImpl6 c_FB1C4B, String string, Color object) {
        ColorSetting$5 c_5C5275 = object2;
        Object object2 = object;
        object = c_5C5275;
    }

    static {
        ColorSetting$5.c();
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int i(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (ColorSetting$5.n[n3] != null) {
            return n3;
        }
        Object object = m[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 63;
            case 1 -> 35;
            case 2 -> 8;
            case 3 -> 41;
            case 4 -> 20;
            case 5 -> 1;
            case 6 -> 14;
            case 7 -> 59;
            case 8 -> 33;
            case 9 -> 0;
            case 10 -> 37;
            case 11 -> 31;
            case 12 -> 11;
            case 13 -> 36;
            case 14 -> 38;
            case 15 -> 32;
            case 16 -> 43;
            case 17 -> 22;
            case 18 -> 58;
            case 19 -> 13;
            case 20 -> 39;
            case 21 -> 19;
            case 22 -> 2;
            case 23 -> 18;
            case 24 -> 7;
            case 25 -> 9;
            case 26 -> 47;
            case 27 -> 62;
            case 28 -> 26;
            case 29 -> 42;
            case 30 -> 5;
            case 31 -> 12;
            case 32 -> 60;
            case 33 -> 53;
            case 34 -> 28;
            case 35 -> 25;
            case 36 -> 6;
            case 37 -> 50;
            case 38 -> 15;
            case 39 -> 46;
            case 40 -> 16;
            case 41 -> 61;
            case 42 -> 17;
            case 43 -> 55;
            case 44 -> 45;
            case 45 -> 3;
            case 46 -> 27;
            case 47 -> 54;
            case 48 -> 48;
            case 49 -> 10;
            case 50 -> 49;
            case 51 -> 4;
            case 52 -> 40;
            case 53 -> 30;
            case 54 -> 23;
            case 55 -> 56;
            case 56 -> 51;
            case 57 -> 29;
            case 58 -> 52;
            case 59 -> 34;
            case 60 -> 44;
            case 61 -> 57;
            case 62 -> 24;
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
        ColorSetting$5.n[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = m;
        m[0] = "j\bhO\u0014\u0011v\u0012j\u0013\u000e\u0005f\u0011!\u0002\n\r`\u0014{O\u000f\tu\u0016!\u04a7";
        objectArray[1] = "\u0005m\u001c(@:\u0005m\u000btL5\u001f&\u000bjL \u0018WY3\u001c";
        objectArray[2] = "\u0003\u0017\u0017\u0019\u0004-\u001f\r\u0015E\u001e9\u000f\u000e^T\u001a1\t\u000b\u0004\u0019\u0017(\u0005K\"B\u00050\t\u00178V\u00153-59";
        objectArray[3] = "K^\t\f\u0017vWD\u000bP\rbGG@A\tjAB\u001a\f\u0004sM\u0002\u001d[\u0016wAA@k-v@a\u000fL\u0004dA^";
        objectArray[4] = Boolean.TYPE;
        ColorSetting$5.n[4] = "java/lang/Boolean";
        objectArray[5] = "\u0002\t\u0018;#\u001e\u001e\u0013\u001ag9\n\u000e\u0010Qv=\u0002\b\u0015\u000b;8\u0006\u001d\u0017Q\u0430";
        objectArray[6] = "\u0014-\u001dU?\u0004=\u0014\u0001O=X'\u0000\u0011LvI \u0013\u0017\t+O;\u0015\u001bI?\u0004\u001c\u0004\u0006S1D(Z";
        objectArray[7] = "gD\u0003o\u0012_{^\u00013\bKk]J\"\fCmX\u0010o\u0001Za\u0018\u0017$\u0014^aX\u0003o#EdY\u0016\u0012\u0005^|_\n&";
        objectArray[8] = Integer.TYPE;
        ColorSetting$5.n[8] = "java/lang/Integer";
        objectArray[9] = "\u001d\u0000-s\u001d\u0016\u0000\u0015uQ\\\u001b\u0018\u0013";
        objectArray[10] = "i\rk|Kju\u0017i Q~e\u0014\"1VmcQy&PsuQO=Upt*x;Ul";
        objectArray[11] = "|\tZ\u00058?w\u0006KJY1|\rO\u0010";
        objectArray[12] = "~P>pIKiWQ|CG]\u00015nC;=\n;m@D2\u0004 c.";
        objectArray[13] = "shH1)^do';N\u00177<^?.Gh+\u001aRw\u0017b)J2'Hum'";
        objectArray[14] = "\u0010lN\u0001=\\P#J\u0005[VAbi\u0000#YE\u001e\u001e_\"AHgG\u0006<W,";
        objectArray[15] = "p9Ih]yq)]dm'$>g(\u0001\r $N:\u00002IxD(]w$'\u001ck\u0011H";
        objectArray[16] = "\u007fa9B\u0017\b 9z\u000e(\n(~\u001f\u001fC\u0002#n-\bY.\"f#\b(['h:\u001cWT)s4r";
        objectArray[17] = "mh9#\u0014E/v1(kK(o5*\u0013^(k5:\u001a7ld9/\u0005Hcj\"!k\ti\u007f+5\u0012P0a=QUU8x=.Z[#vS";
        objectArray[18] = "\u0018\u001d\u0012_N*GEQ\u0013q&Y\"\u000f\u0002\u0014*i\u0019\u000b\b\u000b\u001cS\u0018\u0004\u0002\u001dG\u0019DU\u000e\u0017x\u001d\f\nTq";
        objectArray[19] = "`)R~b*?q\u00112]&!\u0005K)7.>\u0001H*:=\u0001;I%0+Zq\u0015t<!eu]+fG";
        Object[] objectArray2 = objectArray;
        objectArray[20] = "$c+.9\r'gwfC\u02ff\u001f p(<Bbqs:?}";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ColorSetting$5.i(l, l2);
            object = m[n];
            try {
                if (!(object instanceof String)) break block2;
                ColorSetting$5.m[n] = clazz = Class.forName(ColorSetting$5.n[n]);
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
        Field field = ColorSetting$5.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ColorSetting$5.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = ColorSetting$5.i(l, l2);
        Object object = m[n];
        if (object instanceof String) {
            String string = ColorSetting$5.n[n];
            int n2 = string.indexOf(8);
            Class clazz = ColorSetting$5.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ColorSetting$5.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ColorSetting$5.e(clazz3, string2, clazz2)) != null) {
                    ColorSetting$5.m[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ColorSetting$5.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ColorSetting$5.m[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ColorSetting$5.j(824361690963061L, 0L);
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
        Method method = ColorSetting$5.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ColorSetting$5.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = ColorSetting$5.i(l, l2);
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
                String string2 = ColorSetting$5.n[n];
                int n3 = string2.indexOf(8);
                clazz3 = ColorSetting$5.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ColorSetting$5.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ColorSetting$5.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        ColorSetting$5.m[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ColorSetting$5.j(824361690963061L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ColorSetting$5.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ColorSetting$5.m[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ColorSetting$5.j(824361690963061L, 0L);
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
            if (c == 'K' || c == '\u00d3' || c == '\u00b5' || c == '\u00eb') {
                field = ColorSetting$5.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'K' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d3' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00b5' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ColorSetting$5.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ColorSetting$5.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ColorSetting$5" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ColorSetting$5.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

