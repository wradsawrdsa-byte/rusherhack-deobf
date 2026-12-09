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
import org.rusherhack.client.impl.ShortListHudElementImpl2;
import org.rusherhack.client.impl.ResizeableHudElementImpl3;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ColorSetting$11
extends ColorSetting {
    private static final long a = RusherhackImpl47.a(400625354099830844L, 4567390529059383895L, MethodHandles.lookup().lookupClass()).a(133988061483235L);
    private static final Object[] m = new Object[21];
    private static final String[] n = new String[21];

    @Override
    public boolean isThemeSync() {
        boolean bl;
        block5: {
            block6: {
                long l = a ^ 0x6AA23B0C39A3L;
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
                        throw ColorSetting$11.a(class_1512);
                    }
                    return 3 >> 1;
                }
                catch (class_151 class_1513) {
                    throw ColorSetting$11.a(class_1513);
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
                l = a ^ 0x603590AD9BB2L;
                CallSite callSite2 = ColorSetting$11.d("\u00d0", (long)5845209852499113457L, (long)l);
                try {
                    try {
                        callSite = ColorSetting$11.d("\u00d0", (long)5843639897981562115L, (long)l);
                        if (callSite2 != null) break block4;
                        if (ColorSetting$11.d("E", (Object)callSite, (long)5845566447409412027L, (long)l) == false) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw ColorSetting$11.d("\u00d0", (Object)class_1512, (long)5845455534102311494L, (long)l);
                    }
                    callSite = ColorSetting$11.d("\u00d0", (long)5843639897981562115L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw ColorSetting$11.d("\u00d0", (Object)class_1513, (long)5845455534102311494L, (long)l);
                }
            }
            return ColorSetting$11.d("\u00d0", (Object)ColorSetting$11.d("E", (Object)callSite, (long)5843594264875672715L, (long)l), (int)ColorSetting$11.d("E", (Object)this, (long)5843470156934136835L, (long)l), (long)5845476271755549109L, (long)l);
        }
        return super.getValue();
    }

    public ColorSetting$11(ShortListHudElementImpl2 c_6126B4, String string, Color object) {
        ColorSetting$11 c_FC5306 = object2;
        Object object2 = object;
        object = c_FC5306;
    }

    static {
        ColorSetting$11.c();
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int i(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (ColorSetting$11.n[n3] != null) {
            return n3;
        }
        Object object = m[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 59;
            case 1 -> 18;
            case 2 -> 51;
            case 3 -> 47;
            case 4 -> 54;
            case 5 -> 16;
            case 6 -> 0;
            case 7 -> 50;
            case 8 -> 19;
            case 9 -> 43;
            case 10 -> 23;
            case 11 -> 31;
            case 12 -> 36;
            case 13 -> 45;
            case 14 -> 24;
            case 15 -> 6;
            case 16 -> 17;
            case 17 -> 62;
            case 18 -> 5;
            case 19 -> 33;
            case 20 -> 14;
            case 21 -> 3;
            case 22 -> 52;
            case 23 -> 39;
            case 24 -> 15;
            case 25 -> 29;
            case 26 -> 38;
            case 27 -> 55;
            case 28 -> 44;
            case 29 -> 56;
            case 30 -> 48;
            case 31 -> 49;
            case 32 -> 7;
            case 33 -> 35;
            case 34 -> 57;
            case 35 -> 30;
            case 36 -> 53;
            case 37 -> 12;
            case 38 -> 37;
            case 39 -> 20;
            case 40 -> 60;
            case 41 -> 40;
            case 42 -> 25;
            case 43 -> 26;
            case 44 -> 28;
            case 45 -> 46;
            case 46 -> 9;
            case 47 -> 1;
            case 48 -> 13;
            case 49 -> 8;
            case 50 -> 4;
            case 51 -> 34;
            case 52 -> 61;
            case 53 -> 41;
            case 54 -> 58;
            case 55 -> 42;
            case 56 -> 2;
            case 57 -> 22;
            case 58 -> 21;
            case 59 -> 63;
            case 60 -> 32;
            case 61 -> 27;
            case 62 -> 10;
            default -> 11;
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
        ColorSetting$11.n[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = m;
        m[0] = " by\nN\u001a<x{VT\u000e,{0GP\u0006*~j\nU\u0002?|0\u02ac";
        objectArray[1] = "$:\u0002u6\u00059/ZWw\b!)";
        objectArray[2] = "WC=\u001e}DKY?BgP[ZtScX]_.\u001enAQ\u001f)U{EQ_=\u001eL^T^(cjELX4W";
        objectArray[3] = Integer.TYPE;
        ColorSetting$11.n[3] = "java/lang/Integer";
        objectArray[4] = "\u0019w0^;+\u0005m2\u0002!?\u0015ny\u0013%7\u0013k#^(.\u001f+\u0005\u0005:6\u0013w\u001f\u0011*57U\u001e";
        objectArray[5] = "LP\u0018j3\u000ePJ\u001a6)\u001a@IQ'-\u0012FL\u000bj \u000bJ\f\f=2\u000fFOQ\r\t\u000eGo\u001e* \u001cFP";
        objectArray[6] = "\u0002QEyU\u0002\u0002QR%Y\r\u0018\u001aR;Y\u0018\u001fk\u0000b\t";
        objectArray[7] = ")+Fhq\u000e51D4k\u001a%2\u000f%l\t#wT2j\u00175wb)o\u00144\fU/o\b";
        objectArray[8] = Boolean.TYPE;
        ColorSetting$11.n[8] = "java/lang/Boolean";
        objectArray[9] = "\u0003*0}[\u0018\u001f02!A\f\u000f3y0E\u0004\t6#}@\u0000\u001c4y\u0476";
        objectArray[10] = "\u0016:X4c8?\u0003D.ad%\u0017T-*u\"\u0004Rhws9\u0002^(c8\u001e\u0013C2mx*M";
        objectArray[11] = "*!\u000eZ7\u001c!.\u001f\u0015V\u0012*%\u001bO";
        objectArray[12] = "E\u001b@\u0011\u0019KC\u001a\u0007`J\u0018X%P\u0004X\u0018$B\b\t\u0014\r\u001a\u001bPP^u";
        objectArray[13] = "&+=z3\u0007}6om\f\u0015r0\u0018dt\u001avLkz`\u001a 3<dr\u0016\u001f";
        objectArray[14] = "Qd!$\u0001b\u0017>$)yv\u0007\"\u00025\u0015\\\u00038+'\u0014cjby+H$W;=4\u001f\u0019";
        objectArray[15] = "+\u001c$p\u0004crX;'91z[\u001c,R9qK.;H\u0015pC ;9g&Nv9\u0007>~\u0017<A";
        objectArray[16] = "I\u0001(^j\u000e\u0012\u001dkNV\u000f\u000e\t<D.\u001a\u000e\r<T'sMQ3\u000e.M\u0014\tjDVI\u000e\f:\u0000)\u001e\u0010\u001e6?oB\u001dQ\"\u00016\u001aD\u001bZ";
        objectArray[17] = "{H\u0004~!\u001a}IC\u000ft$&M\u00025b^sY\u001a2\u001d\u0018\u007fWGpgMkO@\u000f";
        objectArray[18] = "l.L%Pu5jSrm)+IOy\b%\u001brKs\u0017\u0013!sDy\u0001Hn*\u001fi\u0001$,pEfm";
        objectArray[19] = "\u0001$aL&SX`~\u001b\u001b\u000fFPf\u001aq\u0007YTe\u0019|\u0014fnd\u0016v\u0002=!=Mf\u0002Qcg\u0017in";
        Object[] objectArray2 = objectArray;
        objectArray[20] = "u\"!*gK 20?\u001f\u02b2Kt)>/\t942xv0";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ColorSetting$11.i(l, l2);
            object = m[n];
            try {
                if (!(object instanceof String)) break block2;
                ColorSetting$11.m[n] = clazz = Class.forName(ColorSetting$11.n[n]);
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
        Field field = ColorSetting$11.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ColorSetting$11.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = ColorSetting$11.i(l, l2);
        Object object = m[n];
        if (object instanceof String) {
            String string = ColorSetting$11.n[n];
            int n2 = string.indexOf(8);
            Class clazz = ColorSetting$11.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ColorSetting$11.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ColorSetting$11.e(clazz3, string2, clazz2)) != null) {
                    ColorSetting$11.m[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ColorSetting$11.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ColorSetting$11.m[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ColorSetting$11.j(795977006852909L, 0L);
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
        Method method = ColorSetting$11.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ColorSetting$11.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = ColorSetting$11.i(l, l2);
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
                String string2 = ColorSetting$11.n[n];
                int n3 = string2.indexOf(8);
                clazz3 = ColorSetting$11.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ColorSetting$11.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ColorSetting$11.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        ColorSetting$11.m[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ColorSetting$11.j(795977006852909L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ColorSetting$11.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ColorSetting$11.m[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ColorSetting$11.j(795977006852909L, 0L);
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
            if (c == '\u00c0' || c == 'H' || c == '\u00d5' || c == '\u00ed') {
                field = ColorSetting$11.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c0' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'H' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d5' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ColorSetting$11.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'E' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d0' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ColorSetting$11.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ColorSetting$11" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ColorSetting$11.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

