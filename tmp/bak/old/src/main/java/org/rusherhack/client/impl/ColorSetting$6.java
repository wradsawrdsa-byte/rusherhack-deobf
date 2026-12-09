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
import org.rusherhack.client.impl.ShortListHudElementImpl;
import org.rusherhack.client.impl.ListHudElementImpl;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class ColorSetting$6
extends ColorSetting {
    private static final long a = RusherhackImpl47.a(5691575693701298142L, -2837336174011136748L, MethodHandles.lookup().lookupClass()).a(130897343173945L);
    private static final Object[] m = new Object[21];
    private static final String[] n = new String[21];

    @Override
    public Color getValue() {
        block5: {
            CallSite callSite;
            long l;
            block4: {
                l = a ^ 0x4DC7704FE73AL;
                CallSite callSite2 = ColorSetting$6.d("\u00c0", (long)5843638124673411832L, (long)l);
                try {
                    try {
                        callSite = ColorSetting$6.d("\u00c0", (long)5845488834016178446L, (long)l);
                        if (callSite2 != null) break block4;
                        if (ColorSetting$6.d("r", (Object)callSite, (long)5845228140699357544L, (long)l) == false) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw ColorSetting$6.d("\u00c0", (Object)class_1512, (long)5843511468537573867L, (long)l);
                    }
                    callSite = ColorSetting$6.d("\u00c0", (long)5845488834016178446L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw ColorSetting$6.d("\u00c0", (Object)class_1513, (long)5843511468537573867L, (long)l);
                }
            }
            return ColorSetting$6.d("\u00c0", (Object)ColorSetting$6.d("r", (Object)callSite, (long)5845438209279547492L, (long)l), (int)ColorSetting$6.d("r", (Object)this, (long)5843610353791136718L, (long)l), (long)5845647703101686083L, (long)l);
        }
        return super.getValue();
    }

    @Override
    public boolean isThemeSync() {
        boolean bl;
        block5: {
            block6: {
                long l = a ^ 0x4750DBEE452BL;
                String[] stringArray = ListHudElementImpl.field419();
                try {
                    try {
                        bl = RusherHackAPI.getHudManager().isThemeColorSynced();
                        if (stringArray != null) break block5;
                        if (bl) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw ColorSetting$6.a(class_1512);
                    }
                    return (4 ^ 5) != 0;
                }
                catch (class_151 class_1513) {
                    throw ColorSetting$6.a(class_1513);
                }
            }
            bl = super.isThemeSync();
        }
        return bl;
    }

    public ColorSetting$6(ShortListHudElementImpl c_161EFF, String string, Color object) {
        ColorSetting$6 c_8A95F6 = object2;
        Object object2 = object;
        object = c_8A95F6;
    }

    static {
        ColorSetting$6.c();
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int i(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (ColorSetting$6.n[n3] != null) {
            return n3;
        }
        Object object = m[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 49;
            case 1 -> 50;
            case 2 -> 32;
            case 3 -> 60;
            case 4 -> 5;
            case 5 -> 42;
            case 6 -> 37;
            case 7 -> 7;
            case 8 -> 22;
            case 9 -> 61;
            case 10 -> 17;
            case 11 -> 41;
            case 12 -> 1;
            case 13 -> 46;
            case 14 -> 24;
            case 15 -> 14;
            case 16 -> 15;
            case 17 -> 40;
            case 18 -> 38;
            case 19 -> 44;
            case 20 -> 63;
            case 21 -> 23;
            case 22 -> 8;
            case 23 -> 19;
            case 24 -> 0;
            case 25 -> 28;
            case 26 -> 9;
            case 27 -> 57;
            case 28 -> 18;
            case 29 -> 53;
            case 30 -> 48;
            case 31 -> 16;
            case 32 -> 45;
            case 33 -> 31;
            case 34 -> 34;
            case 35 -> 62;
            case 36 -> 33;
            case 37 -> 25;
            case 38 -> 4;
            case 39 -> 47;
            case 40 -> 54;
            case 41 -> 59;
            case 42 -> 39;
            case 43 -> 30;
            case 44 -> 58;
            case 45 -> 51;
            case 46 -> 10;
            case 47 -> 13;
            case 48 -> 27;
            case 49 -> 29;
            case 50 -> 55;
            case 51 -> 56;
            case 52 -> 35;
            case 53 -> 2;
            case 54 -> 6;
            case 55 -> 36;
            case 56 -> 26;
            case 57 -> 21;
            case 58 -> 43;
            case 59 -> 3;
            case 60 -> 52;
            case 61 -> 11;
            case 62 -> 12;
            default -> 20;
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
        ColorSetting$6.n[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = m;
        m[0] = "\u001e}\u0003\u0004\u0019}\u0002g\u0001X\u0003i\u0012dJI\u0007a\u0014a\u0010\u0004\u0002e\u0001cJ\u00e9";
        objectArray[1] = "1\u0002@r\u001061\u0002W.\u001c9+IW0\u001c,,8\u0005iL";
        objectArray[2] = "ytq\u0015\u0007)ensI\u001d=um8X\u00195shb\u0015\u0014,\u007f(DN\u00064st^Z\u00167WV_";
        objectArray[3] = "s85jIvo\"76Sb\u007f!|'Wjy$&jZsud!=Hwy'|\rsvx\u00073*Zdy8";
        objectArray[4] = "`\u0013r\nta|\tpVnul\n;Gj}j\u000fa\noy\u007f\r;\u04fa";
        objectArray[5] = "YT\u000fw(+,t\u0004x9dQl\u0017\u007f0-9";
        objectArray[6] = Boolean.TYPE;
        ColorSetting$6.n[6] = "java/lang/Boolean";
        objectArray[7] = ">)i-Y\u001f\"3kqC\u000b20 `G\u000345z-J\u001a8u}f_\u001e85i-h\u0005=4|PN\u001e%2`d";
        objectArray[8] = Integer.TYPE;
        ColorSetting$6.n[8] = "java/lang/Integer";
        objectArray[9] = "\u001aEux\u001c(\u0007P-Z]%\u001fV";
        objectArray[10] = "wn\u0001H\r\u001dkt\u0003\u0014\u0017\t{wH\u0005\u0010\u001a}2\u0013\u0012\u0016\u0004k2%\t\u0013\u0007jI\u0012\u000f\u0013\u001b";
        objectArray[11] = "_\u0001\nM=pT\u000e\u001b\u0002\\~_\u0005\u001fX";
        objectArray[12] = "Gm\u0006@q'L1Y&vN\u0015gIMf7M6CX\u001fwE\u007fS_f/\u0014uF&";
        objectArray[13] = "lQ}Nc>g\r\"(b:{l*Lp:\u0007\f*\u0011i5|O'LnW";
        objectArray[14] = "DIoT.TN\u0004pJB\u03c1\u007fJ.\u000b;L\u0018\r|Z|>";
        objectArray[15] = "Wzc .BWh=c\u0012M\u0007i\u0012\u007fjB\u0003\u0015fdcS\u000exb'\"^j";
        objectArray[16] = "\u00020d CjC(9%1iV2Cb]CR(jp\\|;tavViK(xoX\u0006";
        objectArray[17] = "p.\fp>>,7\u0015~Q!'0>z:), \fm \u0005-(\u0002mQp#u\u0001u*3.(\u0006\u0017";
        objectArray[18] = "; X1nU`w\\4\nN~%E1r[~!E!{2:%\u001a.hIy(G)\n\u000f{=R.g\u000b8|_J4[=(A1wV`/#";
        objectArray[19] = "\u007f\u0005#(v!#\u001c:&\u00190>;*\"|<\u000e\u0000.(c\n4\u0001!\"uQy\u001aquk8$_w!\u0019";
        Object[] objectArray2 = objectArray;
        objectArray[20] = ":+<M\b\u001af2%Cg\u000b{\u00061M\r\u0003d\u00022N\u0000\u0010[83A\n\u0006\u0000u(\u0011]\u0018i(m\u0017\tj";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ColorSetting$6.i(l, l2);
            object = m[n];
            try {
                if (!(object instanceof String)) break block2;
                ColorSetting$6.m[n] = clazz = Class.forName(ColorSetting$6.n[n]);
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
        Field field = ColorSetting$6.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ColorSetting$6.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = ColorSetting$6.i(l, l2);
        Object object = m[n];
        if (object instanceof String) {
            String string = ColorSetting$6.n[n];
            int n2 = string.indexOf(8);
            Class clazz = ColorSetting$6.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ColorSetting$6.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ColorSetting$6.e(clazz3, string2, clazz2)) != null) {
                    ColorSetting$6.m[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ColorSetting$6.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ColorSetting$6.m[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ColorSetting$6.j(842566317642672L, 0L);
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
        Method method = ColorSetting$6.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ColorSetting$6.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = ColorSetting$6.i(l, l2);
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
                String string2 = ColorSetting$6.n[n];
                int n3 = string2.indexOf(8);
                clazz3 = ColorSetting$6.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ColorSetting$6.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ColorSetting$6.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        ColorSetting$6.m[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ColorSetting$6.j(842566317642672L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ColorSetting$6.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ColorSetting$6.m[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ColorSetting$6.j(842566317642672L, 0L);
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
            if (c == '\u00e1' || c == 'D' || c == '\u00fe' || c == 'c') {
                field = ColorSetting$6.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e1' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'D' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00fe' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ColorSetting$6.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'r' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c0' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ColorSetting$6.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ColorSetting$6" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ColorSetting$6.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

