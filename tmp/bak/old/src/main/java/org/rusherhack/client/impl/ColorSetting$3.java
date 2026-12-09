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
import org.rusherhack.client.impl.ShortListHudElementImpl3;
import org.rusherhack.client.impl.ResizeableHudElementImpl3;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ColorSetting$3
extends ColorSetting {
    private static final long a = RusherhackImpl47.a(-1028844836156634759L, 3328793712582531044L, MethodHandles.lookup().lookupClass()).a(74625343041605L);
    private static final Object[] m = new Object[21];
    private static final String[] n = new String[21];

    @Override
    public Color getValue() {
        block5: {
            CallSite callSite;
            long l;
            block4: {
                l = a ^ 0x2A4656081856L;
                CallSite callSite2 = ColorSetting$3.d("\u00c9", (long)5845214848329107421L, (long)l);
                try {
                    try {
                        callSite = ColorSetting$3.d("\u00c9", (long)5843647421631125924L, (long)l);
                        if (callSite2 != null) break block4;
                        if (ColorSetting$3.d("\u00ef", (Object)callSite, (long)5845613756472387340L, (long)l) == false) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw ColorSetting$3.d("\u00c9", (Object)class_1512, (long)5843500765286950217L, (long)l);
                    }
                    callSite = ColorSetting$3.d("\u00c9", (long)5843647421631125924L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw ColorSetting$3.d("\u00c9", (Object)class_1513, (long)5843500765286950217L, (long)l);
                }
            }
            return ColorSetting$3.d("\u00c9", (Object)ColorSetting$3.d("\u00ef", (Object)callSite, (long)5843581051815454085L, (long)l), (int)ColorSetting$3.d("\u00ef", (Object)this, (long)5843452531677721393L, (long)l), (long)5845521931674502312L, (long)l);
        }
        return super.getValue();
    }

    public ColorSetting$3(ShortListHudElementImpl3 c_76FD5C, String string, Color object) {
        ColorSetting$3 c_2C48FA = object2;
        Object object2 = object;
        object = c_2C48FA;
    }

    @Override
    public boolean isThemeSync() {
        boolean bl;
        block5: {
            block6: {
                long l = a ^ 0x20D1FDA9BA47L;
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
                        throw ColorSetting$3.a(class_1512);
                    }
                    return 3 >> 1;
                }
                catch (class_151 class_1513) {
                    throw ColorSetting$3.a(class_1513);
                }
            }
            bl = super.isThemeSync();
        }
        return bl;
    }

    static {
        ColorSetting$3.c();
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int i(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (ColorSetting$3.n[n3] != null) {
            return n3;
        }
        Object object = m[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 3;
            case 1 -> 32;
            case 2 -> 41;
            case 3 -> 47;
            case 4 -> 43;
            case 5 -> 53;
            case 6 -> 1;
            case 7 -> 60;
            case 8 -> 55;
            case 9 -> 39;
            case 10 -> 46;
            case 11 -> 23;
            case 12 -> 4;
            case 13 -> 17;
            case 14 -> 6;
            case 15 -> 31;
            case 16 -> 10;
            case 17 -> 18;
            case 18 -> 26;
            case 19 -> 29;
            case 20 -> 45;
            case 21 -> 52;
            case 22 -> 57;
            case 23 -> 30;
            case 24 -> 54;
            case 25 -> 14;
            case 26 -> 24;
            case 27 -> 35;
            case 28 -> 16;
            case 29 -> 8;
            case 30 -> 9;
            case 31 -> 12;
            case 32 -> 34;
            case 33 -> 15;
            case 34 -> 38;
            case 35 -> 48;
            case 36 -> 5;
            case 37 -> 50;
            case 38 -> 22;
            case 39 -> 61;
            case 40 -> 0;
            case 41 -> 40;
            case 42 -> 21;
            case 43 -> 25;
            case 44 -> 2;
            case 45 -> 19;
            case 46 -> 63;
            case 47 -> 28;
            case 48 -> 20;
            case 49 -> 59;
            case 50 -> 49;
            case 51 -> 13;
            case 52 -> 36;
            case 53 -> 11;
            case 54 -> 42;
            case 55 -> 44;
            case 56 -> 27;
            case 57 -> 62;
            case 58 -> 37;
            case 59 -> 7;
            case 60 -> 33;
            case 61 -> 56;
            case 62 -> 51;
            default -> 58;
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
        ColorSetting$3.n[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = m;
        m[0] = "'\u0019G\u0019Y%;\u0003EEC1+\u0000\u000eTG9-\u0005T\u0019B=8\u0007\u000e\u017f";
        objectArray[1] = "\"\u000fzP^x?\u001a\"r\u001fu'\u001c";
        objectArray[2] = "\u0017W}FI1\u0017Wj\u001aE>\r\u001cj\u0004E+\nm8]\u0015";
        objectArray[3] = "\u0017\"[\t>r\u000b8YU$f\u001b;\u0012D n\u001d>H\t-w\u0011~OB8s\u0011>[\t\u000fh\u0014?Nt)s\f9R@";
        objectArray[4] = Integer.TYPE;
        ColorSetting$3.n[4] = "java/lang/Integer";
        objectArray[5] = "(\u0004p}PT4\u001er!J@$\u001d90NH\"\u0018c}CQ.XE&QI\"\u0004_2AJ\u0006&^";
        objectArray[6] = "\u0002H\u00072\u0011\r\u001eR\u0005n\u000b\u0019\u000eQN\u007f\u000f\u0011\bT\u00142\u0002\b\u0004\u0014\u0013e\u0010\f\bWNU+\r\tw\u0001r\u0002\u001f\bH";
        objectArray[7] = "kM-r}qwW/.gegTd?`va\u0011?(fhw\u0011\t3ckvj>5cw";
        objectArray[8] = Boolean.TYPE;
        ColorSetting$3.n[8] = "java/lang/Boolean";
        objectArray[9] = "I7/)b.U--ux:E.fd|2C+<)y6V)f\u0422";
        objectArray[10] = "E\u0014M#D6l-Q9Fjv9A:\r{q*G\u007fP}j,K?D6M=V%Jvyc";
        objectArray[11] = "`OEMqnk@T\u0002\u0010``KPX";
        objectArray[12] = "=*f\u0010T\u0012>whsX+f\":\bWP$w!\u001d1\u00121.#\u0015JPd56s";
        objectArray[13] = "3xG\u0011aC0n\u0018\b\u0003\u0016djl\u0011{\u0019`\u0016\u001f\b8\tl-H\u0018m\u0003\t";
        objectArray[14] = "\u001fSh%\rw\u0015]u\"c~I_G#\u000fTMEn1\u000ek$\u001fe/\u0003.AMa7S\u0011";
        objectArray[15] = "zI=ci~(M%3Vt+W\u0017n=| G%y'P!O+yVgw\u00145yjfwEL";
        objectArray[16] = "OARR\u0014\u0017\u0016HS^/[\bFQ\u0015WN\bBQ\u0005^'\u000e\u001e\b\u0017U\u001b\u000f\u001eYn\u0015ZI_RUBJ\u001cU7\u0012\u001e\u0018\u000bU\u000b\u0013\u001eIr";
        objectArray[17] = ":1'y(\fh5?)\u0017\b}\u000f6tr\u0004M42~m2w5=t{i;#'d-\u0016d,&~\u0017";
        objectArray[18] = "*[n8\u000b\nx_vh4\u000emv{?^\u0006rrx<S\u0015MHy3Y\u0003\u0016\u0004o)IUi[`(So";
        objectArray[19] = "A3\u0005\u000f{@Bn\u000blq\u0014_\u000bR\bc\u0014#)\nSg\u0003\u001f(\n\u0002\u001e";
        Object[] objectArray2 = objectArray;
        objectArray[20] = "UQE1A,Z\u0007\b|$\u02cfk\bF~J1Q\u000e\t!\u001aM";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ColorSetting$3.i(l, l2);
            object = m[n];
            try {
                if (!(object instanceof String)) break block2;
                ColorSetting$3.m[n] = clazz = Class.forName(ColorSetting$3.n[n]);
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
        Field field = ColorSetting$3.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ColorSetting$3.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = ColorSetting$3.i(l, l2);
        Object object = m[n];
        if (object instanceof String) {
            String string = ColorSetting$3.n[n];
            int n2 = string.indexOf(8);
            Class clazz = ColorSetting$3.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ColorSetting$3.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ColorSetting$3.e(clazz3, string2, clazz2)) != null) {
                    ColorSetting$3.m[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ColorSetting$3.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ColorSetting$3.m[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ColorSetting$3.j(828331596660771L, 0L);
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
        Method method = ColorSetting$3.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ColorSetting$3.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = ColorSetting$3.i(l, l2);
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
                String string2 = ColorSetting$3.n[n];
                int n3 = string2.indexOf(8);
                clazz3 = ColorSetting$3.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ColorSetting$3.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ColorSetting$3.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        ColorSetting$3.m[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ColorSetting$3.j(828331596660771L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ColorSetting$3.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ColorSetting$3.m[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ColorSetting$3.j(828331596660771L, 0L);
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
            if (c == 'F' || c == 'N' || c == 'i' || c == 'H') {
                field = ColorSetting$3.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'F' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'N' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'i' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ColorSetting$3.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ef' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c9' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ColorSetting$3.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ColorSetting$3" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ColorSetting$3.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

