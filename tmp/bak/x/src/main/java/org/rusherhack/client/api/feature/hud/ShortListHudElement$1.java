/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.feature.hud;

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
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.ShortListHudElement;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class ShortListHudElement$1
extends ColorSetting {
    private static final long a = RusherhackImpl47.a(-8804329553114459093L, 4987238203384543002L, MethodHandles.lookup().lookupClass()).a(176308302206694L);
    private static final Object[] m = new Object[21];
    private static final String[] n = new String[21];

    public ShortListHudElement$1(ShortListHudElement shortListHudElement, String string, Color object) {
        ShortListHudElement$1 shortListHudElement$1 = object2;
        Object object2 = object;
        object = shortListHudElement$1;
    }

    @Override
    public Color getValue() {
        block5: {
            CallSite callSite;
            long l;
            block4: {
                l = a ^ 0x274BB4992007L;
                CallSite callSite2 = ShortListHudElement$1.d("\u00d6", (long)5845237483344431202L, (long)l);
                try {
                    try {
                        callSite = ShortListHudElement$1.d("\u00d6", (long)5843654398789157625L, (long)l);
                        if (callSite2 != null) break block4;
                        if (ShortListHudElement$1.d("\u00ff", (Object)callSite, (long)5845626145799094233L, (long)l) == false) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw ShortListHudElement$1.d("\u00d6", (Object)class_1512, (long)5843528167336349264L, (long)l);
                    }
                    callSite = ShortListHudElement$1.d("\u00d6", (long)5843654398789157625L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw ShortListHudElement$1.d("\u00d6", (Object)class_1513, (long)5843528167336349264L, (long)l);
                }
            }
            return ShortListHudElement$1.d("\u00d6", (Object)ShortListHudElement$1.d("\u00ff", (Object)callSite, (long)5845428677877576303L, (long)l), (int)ShortListHudElement$1.d("\u00ff", (Object)this, (long)5843452339445373751L, (long)l), (long)5843584092634832552L, (long)l);
        }
        return super.getValue();
    }

    @Override
    public boolean isThemeSync() {
        boolean bl;
        block5: {
            block6: {
                long l = a ^ 0x2DDC1F388216L;
                int[] nArray = HudElement.invoke23();
                try {
                    try {
                        bl = RusherHackAPI.getHudManager().isThemeColorSynced();
                        if (nArray != null) break block5;
                        if (bl) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw ShortListHudElement$1.a(class_1512);
                    }
                    return (3 & 5) != 0;
                }
                catch (class_151 class_1513) {
                    throw ShortListHudElement$1.a(class_1513);
                }
            }
            bl = super.isThemeSync();
        }
        return bl;
    }

    static {
        ShortListHudElement$1.c();
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int i(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (ShortListHudElement$1.n[n3] != null) {
            return n3;
        }
        Object object = m[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 14;
            case 1 -> 8;
            case 2 -> 53;
            case 3 -> 19;
            case 4 -> 44;
            case 5 -> 46;
            case 6 -> 4;
            case 7 -> 7;
            case 8 -> 48;
            case 9 -> 20;
            case 10 -> 24;
            case 11 -> 30;
            case 12 -> 5;
            case 13 -> 28;
            case 14 -> 52;
            case 15 -> 51;
            case 16 -> 6;
            case 17 -> 54;
            case 18 -> 62;
            case 19 -> 25;
            case 20 -> 41;
            case 21 -> 34;
            case 22 -> 39;
            case 23 -> 0;
            case 24 -> 35;
            case 25 -> 60;
            case 26 -> 63;
            case 27 -> 57;
            case 28 -> 49;
            case 29 -> 13;
            case 30 -> 22;
            case 31 -> 21;
            case 32 -> 9;
            case 33 -> 38;
            case 34 -> 42;
            case 35 -> 32;
            case 36 -> 1;
            case 37 -> 31;
            case 38 -> 26;
            case 39 -> 29;
            case 40 -> 47;
            case 41 -> 37;
            case 42 -> 3;
            case 43 -> 59;
            case 44 -> 40;
            case 45 -> 11;
            case 46 -> 61;
            case 47 -> 55;
            case 48 -> 33;
            case 49 -> 58;
            case 50 -> 17;
            case 51 -> 2;
            case 52 -> 45;
            case 53 -> 18;
            case 54 -> 27;
            case 55 -> 50;
            case 56 -> 23;
            case 57 -> 36;
            case 58 -> 15;
            case 59 -> 43;
            case 60 -> 12;
            case 61 -> 16;
            case 62 -> 10;
            default -> 56;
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
        ShortListHudElement$1.n[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = m;
        m[0] = "}/vk6 a5t7,4q6?&(<w3ek%%{sw %!g/tk, vsB-+'f\u0011x60\u001dg9T)!8w3eau";
        objectArray[1] = "!p<ES\u0012!p+\u0019_\u001d;;+\u0007_\b<Jy^\u000f";
        objectArray[2] = "Dw\u001czz\u0011Xm\u001e&`\u0005HnU7d\rNk\u000fzi\u0014B+\b1|\u0010Bk\u001czK\u000bGj\t\u0007m\u0010_l\u00153";
        objectArray[3] = Integer.TYPE;
        ShortListHudElement$1.n[3] = "java/lang/Integer";
        objectArray[4] = "U:\u001f1\u000eBI \u001dm\u0014VY#V|\u0010^_&\f1\u001dGSf*j\u000f__:0~\u001f\\{\u00181";
        objectArray[5] = ">g\u0011&\u001f\u0015\"}\u0013z\u0005\u00012~Xk\u0001\t4{\u0002&\f\u00108;\u0005q\u001e\u00144xXA%\u00155X\u0017f\f\u00074g";
        objectArray[6] = "-7\u0012SR00\"Jq\u0013=($";
        objectArray[7] = "\"\u0004fA\u001d,>\u001ed\u001d\u00078.\u001d/\f\u00030(\u0018uA\u000e)$Xg\n\u000e-8\u0004dA\u0007,)XI\u001a\u000b\u001c!\u0013l\n\u0001-";
        objectArray[8] = "3\n";
        objectArray[9] = "s!\u001f\u0014a\u0005o;\u001dH{\u0011\u007f8VY|\u0002y}\rNz\u001co};U\u007f\u001fn\u0006\fS\u007f\u0003";
        objectArray[10] = Boolean.TYPE;
        ShortListHudElement$1.n[10] = "java/lang/Boolean";
        objectArray[11] = "Kp'=\u0011\u0016@\u007f6rp\u0018Kt2(";
        objectArray[12] = "uu\u0003\u0017\u001cNf*NoK?!+X\bR\u0003'{]\u0014\"\u0006'rY\u001f\u001e\u0000wwEo";
        objectArray[13] = "Q\u0013\u001c\u007f\u00047\u0011\u0012\u001c7eb\u0005\bn\"\u001dm\u0001t\u001d<\bh\n\u0016Y(\u0001jh";
        objectArray[14] = "=<\u001f2G\u0014<`\u0015>.\u0006k,d-B,o6M?C\u0013\u0006l\u0019;M\b`1\u0015.\u001fi";
        objectArray[15] = "b4an\u0004`!2(fzr& wl\u0002g&$w|\u000b\u000e`4rf\u0003u=v{|z4&$tu\u0018p2-v\u0017Fs?8hl\u001b16\"\u0011";
        objectArray[16] = "\u000f\u0010.\u0013=!R\u001c;A\\&Hq%\u001d9*xJ!\u0017&\u001cBK.\u001d0G\fL:\u0001'|P\u0010%\u000e\\";
        objectArray[17] = ",G+\u0006cVqK>T\u0002_}\u0006\u0018\u001fcUy\u00001.eTw\u0000@Y\u007fSa\u0003;\u0004=Z{z";
        objectArray[18] = "l#R\u00075/1/GUT(+Q]\u0003> 4U^\u000033\u000bo_\u000f9%P!X\u001b%2k}\u0004\u0004*I";
        objectArray[19] = ",Xy@um?\u000748$q=g-\\6qA\u00059[:e:X{R \u001c";
        Object[] objectArray2 = objectArray;
        objectArray[20] = "0\u001f\b+[Gl\u0019Ei%\u0123\f\\\u0006zBL4\u0007\u0003a\u0015|";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ShortListHudElement$1.i(l, l2);
            object = m[n];
            try {
                if (!(object instanceof String)) break block2;
                ShortListHudElement$1.m[n] = clazz = Class.forName(ShortListHudElement$1.n[n]);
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
        Field field = ShortListHudElement$1.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ShortListHudElement$1.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = ShortListHudElement$1.i(l, l2);
        Object object = m[n];
        if (object instanceof String) {
            String string = ShortListHudElement$1.n[n];
            int n2 = string.indexOf(8);
            Class clazz = ShortListHudElement$1.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ShortListHudElement$1.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ShortListHudElement$1.e(clazz3, string2, clazz2)) != null) {
                    ShortListHudElement$1.m[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ShortListHudElement$1.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ShortListHudElement$1.m[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ShortListHudElement$1.j(825062403994917L, 0L);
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
        Method method = ShortListHudElement$1.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ShortListHudElement$1.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = ShortListHudElement$1.i(l, l2);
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
                String string2 = ShortListHudElement$1.n[n];
                int n3 = string2.indexOf(8);
                clazz3 = ShortListHudElement$1.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ShortListHudElement$1.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ShortListHudElement$1.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        ShortListHudElement$1.m[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ShortListHudElement$1.j(825062403994917L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ShortListHudElement$1.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ShortListHudElement$1.m[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ShortListHudElement$1.j(825062403994917L, 0L);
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
            if (c == '\u00a4' || c == 'V' || c == '\u00cd' || c == '\u00e2') {
                field = ShortListHudElement$1.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a4' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'V' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00cd' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ShortListHudElement$1.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ff' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d6' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ShortListHudElement$1.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/feature/hud/ShortListHudElement$1" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ShortListHudElement$1.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

