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
import org.rusherhack.client.impl.ListHudElementImpl4;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class ColorSetting$4
extends ColorSetting {
    private static final long a = RusherhackImpl47.a(-4789223090176923736L, -835203176318364186L, MethodHandles.lookup().lookupClass()).a(39641540477370L);
    private static final Object[] m = new Object[20];
    private static final String[] n = new String[20];

    public ColorSetting$4(ListHudElementImpl4 c_C38417, String string, Color object) {
        ColorSetting$4 c_52019D = object2;
        Object object2 = object;
        object = c_52019D;
    }

    @Override
    public Color getValue() {
        block5: {
            CallSite callSite;
            long l;
            block4: {
                l = a ^ 0x1B39CD0CF464L;
                CallSite callSite2 = ColorSetting$4.d("x", (long)5843869279281604020L, (long)l);
                try {
                    try {
                        callSite = ColorSetting$4.d("x", (long)5843677071192881495L, (long)l);
                        if (callSite2 == false) break block4;
                        if (ColorSetting$4.d("\u00c4", (Object)callSite, (long)5845549819637871048L, (long)l) == false) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw ColorSetting$4.d("x", (Object)class_1512, (long)5843622370655130307L, (long)l);
                    }
                    callSite = ColorSetting$4.d("x", (long)5843677071192881495L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw ColorSetting$4.d("x", (Object)class_1513, (long)5843622370655130307L, (long)l);
                }
            }
            return ColorSetting$4.d("x", (Object)ColorSetting$4.d("\u00c4", (Object)callSite, (long)5845603985426062328L, (long)l), (int)ColorSetting$4.d("\u00c4", (Object)this, (long)5843448827065370664L, (long)l), (long)5845471812563262658L, (long)l);
        }
        return super.getValue();
    }

    @Override
    public boolean isThemeSync() {
        boolean bl;
        block5: {
            block6: {
                long l = a ^ 0x11AE66AD5675L;
                boolean bl2 = ListHudElementImpl4.invoke129();
                try {
                    try {
                        bl = RusherHackAPI.getHudManager().isThemeColorSynced();
                        if (!bl2) break block5;
                        if (bl) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw ColorSetting$4.a(class_1512);
                    }
                    return (2 ^ 3) != 0;
                }
                catch (class_151 class_1513) {
                    throw ColorSetting$4.a(class_1513);
                }
            }
            bl = super.isThemeSync();
        }
        return bl;
    }

    static {
        ColorSetting$4.c();
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int i(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (ColorSetting$4.n[n3] != null) {
            return n3;
        }
        Object object = m[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 46;
            case 1 -> 14;
            case 2 -> 48;
            case 3 -> 18;
            case 4 -> 33;
            case 5 -> 63;
            case 6 -> 9;
            case 7 -> 30;
            case 8 -> 23;
            case 9 -> 42;
            case 10 -> 56;
            case 11 -> 41;
            case 12 -> 19;
            case 13 -> 10;
            case 14 -> 44;
            case 15 -> 31;
            case 16 -> 7;
            case 17 -> 38;
            case 18 -> 2;
            case 19 -> 25;
            case 20 -> 22;
            case 21 -> 52;
            case 22 -> 27;
            case 23 -> 0;
            case 24 -> 4;
            case 25 -> 26;
            case 26 -> 35;
            case 27 -> 62;
            case 28 -> 50;
            case 29 -> 29;
            case 30 -> 37;
            case 31 -> 17;
            case 32 -> 3;
            case 33 -> 36;
            case 34 -> 49;
            case 35 -> 8;
            case 36 -> 47;
            case 37 -> 15;
            case 38 -> 57;
            case 39 -> 45;
            case 40 -> 16;
            case 41 -> 55;
            case 42 -> 21;
            case 43 -> 11;
            case 44 -> 39;
            case 45 -> 6;
            case 46 -> 12;
            case 47 -> 51;
            case 48 -> 5;
            case 49 -> 20;
            case 50 -> 40;
            case 51 -> 61;
            case 52 -> 32;
            case 53 -> 1;
            case 54 -> 59;
            case 55 -> 58;
            case 56 -> 60;
            case 57 -> 54;
            case 58 -> 24;
            case 59 -> 28;
            case 60 -> 34;
            case 61 -> 53;
            case 62 -> 43;
            default -> 13;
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
        ColorSetting$4.n[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = m;
        m[0] = "1VLM4T-LN\u0011.@=O\u0005\u0000*H;J_M'Q7\nX\u00062U7JLM\u0005N2KY0#U*ME\u0004";
        objectArray[1] = Integer.TYPE;
        ColorSetting$4.n[1] = "java/lang/Integer";
        objectArray[2] = "9\\\n\u001b[`%F\bGAt5ECVE|3@\u0019\u001bHe?\u0000?@Z}3\\%TJ~\u0017~$";
        objectArray[3] = "JY\u000400?VC\u0006l*+F@M}.#@E\u00170#:L\u0005\u0010g1>@FMW\n?Af\u0002p#-@Y";
        objectArray[4] = "eM6o\u001fTxXnM^Y`^";
        objectArray[5] = "cf C\u000ea\u007f|\"\u001f\u0014uo\u007fi\u000e\u0010}iz3C\u0015y|xi\u0163";
        objectArray[6] = Boolean.TYPE;
        ColorSetting$4.n[6] = "java/lang/Boolean";
        objectArray[7] = "2\u0004V\u0000\u0006\u0016.\u001eT\\\u001c\u0002>\u001d\u001fM\u0018\n8\u0018E\u0000\u001d\u000e-\u001a\u001f\u0234";
        objectArray[8] = "x`-\t+Qx`:U'^b+:K'KeZh\u0012w";
        objectArray[9] = "f\u0004c7T8z\u001eakN,j\u001d*zI?lXqmO!zXGvJ\"{#ppJ>";
        objectArray[10] = "$iVb\u001d\u001d/fG-|\u0013$mCw";
        objectArray[11] = "W\u0007h\u0006_F\u0013D6\u0014'\u056bk\u0007~\u0003_\u0016R\u0007iTN}";
        objectArray[12] = "\u0005^2CBR\t\n\"Y{GU\u001d\u0000Z\u001fUUadH\u001aXF\u00104I\u0005N8";
        objectArray[13] = "J8iBV\u0000O:v'UVZ\u000em_ZR&<9JB\u0000Z(rY:";
        objectArray[14] = "\u001an.!-&@/*tM&M+\u0003f!\fI1*t 3 m) &%C:;b/I";
        objectArray[15] = "|~\u001b\u0018TDp*\u000b\u0002mWA\u007fIV\t]z;\u001cV\u0006>\u007f\u007fI\f\u000e\u0005;*I\u0003m";
        objectArray[16] = "-\u0004nlb7\u007fZby\u00013i\fa}y&i\bampO)\u001efv\u007f>y\u001fy`\u00014#\b\u007f=} h\u001b\u0007<z.c\u001bvl{1ue";
        objectArray[17] = "#21>u\u0018t s7\u0019\u001ab\u0004j8|\u0016R?n2c h>a8u{%!m-rB%6:<\u0019";
        objectArray[18] = "L\u000f\u0012\u0000\u0015T\u001b\u001dP\tyX\u001b\u0019q\u0011\u0018R\u001f\u001fX \u001eS\u0011\u001f)Q\u0002V\u0006\u001bX\u0001\u0003I\u0010e";
        Object[] objectArray2 = objectArray;
        objectArray[19] = "8','$9o5n.H;y\u0002s+\"3f\u0006p(/ Y<q'%6\u0002qn+01;qy|!Z";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ColorSetting$4.i(l, l2);
            object = m[n];
            try {
                if (!(object instanceof String)) break block2;
                ColorSetting$4.m[n] = clazz = Class.forName(ColorSetting$4.n[n]);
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
        Field field = ColorSetting$4.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ColorSetting$4.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = ColorSetting$4.i(l, l2);
        Object object = m[n];
        if (object instanceof String) {
            String string = ColorSetting$4.n[n];
            int n2 = string.indexOf(8);
            Class clazz = ColorSetting$4.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ColorSetting$4.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ColorSetting$4.e(clazz3, string2, clazz2)) != null) {
                    ColorSetting$4.m[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ColorSetting$4.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ColorSetting$4.m[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ColorSetting$4.j(751077417165830L, 0L);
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
        Method method = ColorSetting$4.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ColorSetting$4.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = ColorSetting$4.i(l, l2);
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
                String string2 = ColorSetting$4.n[n];
                int n3 = string2.indexOf(8);
                clazz3 = ColorSetting$4.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ColorSetting$4.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ColorSetting$4.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        ColorSetting$4.m[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ColorSetting$4.j(751077417165830L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ColorSetting$4.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ColorSetting$4.m[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ColorSetting$4.j(751077417165830L, 0L);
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
            if (c == 'O' || c == 'd' || c == 'F' || c == '\u00a5') {
                field = ColorSetting$4.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'O' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'd' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'F' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ColorSetting$4.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c4' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'x' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ColorSetting$4.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ColorSetting$4" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ColorSetting$4.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

