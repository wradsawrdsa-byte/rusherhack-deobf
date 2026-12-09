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
import org.rusherhack.client.impl.ShortListHudElementImpl5;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ColorSetting$2
extends ColorSetting {
    private static final long a = RusherhackImpl47.a(-2177728604438758044L, 6527090734188295350L, MethodHandles.lookup().lookupClass()).a(210625379428446L);
    private static final Object[] m = new Object[21];
    private static final String[] n = new String[21];

    @Override
    public boolean isThemeSync() {
        boolean bl;
        block5: {
            block6: {
                long l = a ^ 0x3FFB7DA94335L;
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
                        throw ColorSetting$2.a(class_1512);
                    }
                    return (2 ^ 3) != 0;
                }
                catch (class_151 class_1513) {
                    throw ColorSetting$2.a(class_1513);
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
                l = a ^ 0x356CD608E124L;
                CallSite callSite2 = ColorSetting$2.d("\u00c5", (long)5845227332754659451L, (long)l);
                try {
                    try {
                        callSite = ColorSetting$2.d("\u00c5", (long)5843422047249736740L, (long)l);
                        if (callSite2 != null) break block4;
                        if (ColorSetting$2.d("h", (Object)callSite, (long)5845393012266412764L, (long)l) == false) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw ColorSetting$2.d("\u00c5", (Object)class_1512, (long)5845596183386102072L, (long)l);
                    }
                    callSite = ColorSetting$2.d("\u00c5", (long)5843422047249736740L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw ColorSetting$2.d("\u00c5", (Object)class_1513, (long)5845596183386102072L, (long)l);
                }
            }
            return ColorSetting$2.d("\u00c5", (Object)ColorSetting$2.d("h", (Object)callSite, (long)5843694670636106919L, (long)l), (int)ColorSetting$2.d("h", (Object)this, (long)5843500030916893736L, (long)l), (long)5843612461267602074L, (long)l);
        }
        return super.getValue();
    }

    public ColorSetting$2(ShortListHudElementImpl5 c_E8093B, String string, Color object) {
        ColorSetting$2 c_1665A6 = object2;
        Object object2 = object;
        object = c_1665A6;
    }

    static {
        ColorSetting$2.c();
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int i(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (ColorSetting$2.n[n3] != null) {
            return n3;
        }
        Object object = m[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 61;
            case 1 -> 40;
            case 2 -> 6;
            case 3 -> 53;
            case 4 -> 12;
            case 5 -> 35;
            case 6 -> 20;
            case 7 -> 49;
            case 8 -> 41;
            case 9 -> 43;
            case 10 -> 34;
            case 11 -> 50;
            case 12 -> 8;
            case 13 -> 55;
            case 14 -> 52;
            case 15 -> 21;
            case 16 -> 39;
            case 17 -> 30;
            case 18 -> 10;
            case 19 -> 63;
            case 20 -> 24;
            case 21 -> 7;
            case 22 -> 60;
            case 23 -> 1;
            case 24 -> 45;
            case 25 -> 37;
            case 26 -> 33;
            case 27 -> 38;
            case 28 -> 58;
            case 29 -> 11;
            case 30 -> 18;
            case 31 -> 15;
            case 32 -> 29;
            case 33 -> 51;
            case 34 -> 26;
            case 35 -> 25;
            case 36 -> 5;
            case 37 -> 4;
            case 38 -> 28;
            case 39 -> 54;
            case 40 -> 48;
            case 41 -> 9;
            case 42 -> 14;
            case 43 -> 31;
            case 44 -> 3;
            case 45 -> 57;
            case 46 -> 0;
            case 47 -> 23;
            case 48 -> 42;
            case 49 -> 13;
            case 50 -> 56;
            case 51 -> 17;
            case 52 -> 2;
            case 53 -> 19;
            case 54 -> 22;
            case 55 -> 16;
            case 56 -> 27;
            case 57 -> 47;
            case 58 -> 32;
            case 59 -> 44;
            case 60 -> 62;
            case 61 -> 36;
            case 62 -> 59;
            default -> 46;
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
        ColorSetting$2.n[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = m;
        m[0] = "Y$\u0010}g\u0012E>\u0012!}\u0006U=Y0y\u000eS8\u0003}|\nF:Y\u0487";
        objectArray[1] = "b-\u0014[{N\u007f8Ly:Cg>";
        objectArray[2] = ")\u000fh6\u0012@5\u0015jj\bT%\u0016!{\f\\#\u0013{6\u0001E/S]m\u0013]#\u000fGy\u0003^\u0007-F";
        objectArray[3] = "\u0010M\u000b:\nd\fW\tf\u0010p\u001cTBw\u0014x\u001aQ\u0018:\u0019a\u0016\u0011\u001fm\u000be\u001aRB]0d\u001br\rz\u0019v\u001aM";
        objectArray[4] = Boolean.TYPE;
        ColorSetting$2.n[4] = "java/lang/Boolean";
        objectArray[5] = "~\u0011G\f\f ~\u0011PP\u0000/dZPN\u0000:c+\u0002\u0017P";
        objectArray[6] = "\u001cfD\u0010\u000bf\u0000|FL\u0011r\u0010\u007f\r]\u0015z\u0016zW\u0010\u0010~\u0003x\r\u041b";
        objectArray[7] = "\u0003BR\u0002+\u000b*{N\u0018)W0o^\u001bbF7|X^?@,zT\u001e+\u000b\u000bkI\u0004%K?5";
        objectArray[8] = ")5\u001e\u001aE\u00055/\u001cF_\u0011%,WW[\u0019#)\r\u001aV\u0000/i\nQC\u0004/)\u001e\u001at\u001f*(\u000bgR\u00042.\u0017S";
        objectArray[9] = Integer.TYPE;
        ColorSetting$2.n[9] = "java/lang/Integer";
        objectArray[10] = "@mOb}!\\wM>g5Lt\u0006/`&J1]8f8\\1k#c;]J\\%c'";
        objectArray[11] = "\u0004N\\Wn\f\u000fAM\u0018\u000f\u0002\u0004JIB";
        objectArray[12] = "k\u0012\u001e\u0014\u0007J7\b\u0015\u0006m\u0019;\u001f&\f\u0015\u0016?cQ\u0001\u0003\u000b)\b\u0012\r\t\u0019V";
        objectArray[13] = "&=zh&Baf. DFr&Tl(lv<}~)S\u001f`*t#M|\"x\u007f8)";
        objectArray[14] = ".\u001c.(xNlN%3\u001cBy^\u0010\"wJrN\"5mfsF,5\u001c\u0014*D50-\\%@3O";
        objectArray[15] = "\u001c\u0019?b/\u0017D\u00184h\u001f\u0015Y\u001e;yg\u0000Y\u001a;ini\u001aI;|`XRF?z\u001fWJ\u0019 }t\u0014F\u00132\u0002&WE\t\"3nXA\u000f]";
        objectArray[16] = "8-_Gx!z\u007fT\\\u001c#yOZMy/It^Gf\u0019suQMpB9\u007fG\\u dqQ]\u001c";
        objectArray[17] = ":5d:5Bxgo!Q@{De:;Hd@f96[[zg6<M\u00000m -Hbmc6,!";
        objectArray[18] = "D~}\u000er\u0003J?yt#\u0004Q\u0011v\u00101\u0004-v!\u00122\u0016\u001c>.\u00164i";
        objectArray[19] = "rCFCT\u0017|\u0002B9\u0003}'KN@\u0000\raI\u0015FjA\"\u0018]S\u001a\u0007 C[9";
        Object[] objectArray2 = objectArray;
        objectArray[20] = "\n\u00126b\bBQ\fdwh\u02a46W)}\u0001\\NS4-\u0015&";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ColorSetting$2.i(l, l2);
            object = m[n];
            try {
                if (!(object instanceof String)) break block2;
                ColorSetting$2.m[n] = clazz = Class.forName(ColorSetting$2.n[n]);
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
        Field field = ColorSetting$2.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ColorSetting$2.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = ColorSetting$2.i(l, l2);
        Object object = m[n];
        if (object instanceof String) {
            String string = ColorSetting$2.n[n];
            int n2 = string.indexOf(8);
            Class clazz = ColorSetting$2.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ColorSetting$2.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ColorSetting$2.e(clazz3, string2, clazz2)) != null) {
                    ColorSetting$2.m[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ColorSetting$2.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ColorSetting$2.m[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ColorSetting$2.j(823352660375052L, 0L);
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
        Method method = ColorSetting$2.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ColorSetting$2.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = ColorSetting$2.i(l, l2);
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
                String string2 = ColorSetting$2.n[n];
                int n3 = string2.indexOf(8);
                clazz3 = ColorSetting$2.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ColorSetting$2.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ColorSetting$2.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        ColorSetting$2.m[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ColorSetting$2.j(823352660375052L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ColorSetting$2.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ColorSetting$2.m[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ColorSetting$2.j(823352660375052L, 0L);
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
            if (c == 'd' || c == '\u00c1' || c == 'b' || c == '\u00fe') {
                field = ColorSetting$2.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'd' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c1' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'b' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ColorSetting$2.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'h' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ColorSetting$2.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ColorSetting$2" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ColorSetting$2.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

