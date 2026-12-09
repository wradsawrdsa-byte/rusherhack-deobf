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
import org.rusherhack.client.impl.ListHudElementImpl;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class ColorSetting$10
extends ColorSetting {
    private static final long a = RusherhackImpl47.a(4695078811143809236L, 4703873515106127776L, MethodHandles.lookup().lookupClass()).a(130670961252976L);
    private static final Object[] m = new Object[21];
    private static final String[] n = new String[21];

    @Override
    public boolean isThemeSync() {
        boolean bl;
        block5: {
            block6: {
                long l = a ^ 0x27AC35050EB4L;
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
                        throw ColorSetting$10.a(class_1512);
                    }
                    return 5 >> 2;
                }
                catch (class_151 class_1513) {
                    throw ColorSetting$10.a(class_1513);
                }
            }
            bl = super.isThemeSync();
        }
        return bl;
    }

    public ColorSetting$10(ListHudElementImpl c_3677EA, String string, Color object) {
        ColorSetting$10 c_F2F71F = object2;
        Object object2 = object;
        object = c_F2F71F;
    }

    @Override
    public Color getValue() {
        block5: {
            CallSite callSite;
            long l;
            block4: {
                l = a ^ 0x2D3B9EA4ACA5L;
                CallSite callSite2 = ColorSetting$10.d("e", (long)5843532132374570677L, (long)l);
                try {
                    try {
                        callSite = ColorSetting$10.d("e", (long)5843688004710524992L, (long)l);
                        if (callSite2 != null) break block4;
                        if (ColorSetting$10.d("\u00dd", (Object)callSite, (long)5845578434864875344L, (long)l) == false) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw ColorSetting$10.d("e", (Object)class_1512, (long)5845437960234622523L, (long)l);
                    }
                    callSite = ColorSetting$10.d("e", (long)5843688004710524992L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw ColorSetting$10.d("e", (Object)class_1513, (long)5845437960234622523L, (long)l);
                }
            }
            return ColorSetting$10.d("e", (Object)ColorSetting$10.d("\u00dd", (Object)callSite, (long)5845620440823424630L, (long)l), (int)ColorSetting$10.d("\u00dd", (Object)this, (long)5843421660734664966L, (long)l), (long)5843627735872979473L, (long)l);
        }
        return super.getValue();
    }

    static {
        ColorSetting$10.c();
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int i(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (ColorSetting$10.n[n3] != null) {
            return n3;
        }
        Object object = m[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 19;
            case 1 -> 34;
            case 2 -> 24;
            case 3 -> 12;
            case 4 -> 59;
            case 5 -> 61;
            case 6 -> 2;
            case 7 -> 44;
            case 8 -> 26;
            case 9 -> 56;
            case 10 -> 41;
            case 11 -> 58;
            case 12 -> 47;
            case 13 -> 37;
            case 14 -> 0;
            case 15 -> 6;
            case 16 -> 9;
            case 17 -> 38;
            case 18 -> 39;
            case 19 -> 1;
            case 20 -> 31;
            case 21 -> 63;
            case 22 -> 18;
            case 23 -> 32;
            case 24 -> 42;
            case 25 -> 50;
            case 26 -> 4;
            case 27 -> 52;
            case 28 -> 30;
            case 29 -> 17;
            case 30 -> 29;
            case 31 -> 22;
            case 32 -> 3;
            case 33 -> 57;
            case 34 -> 7;
            case 35 -> 8;
            case 36 -> 51;
            case 37 -> 55;
            case 38 -> 21;
            case 39 -> 25;
            case 40 -> 16;
            case 41 -> 36;
            case 42 -> 33;
            case 43 -> 35;
            case 44 -> 15;
            case 45 -> 10;
            case 46 -> 53;
            case 47 -> 46;
            case 48 -> 20;
            case 49 -> 45;
            case 50 -> 5;
            case 51 -> 23;
            case 52 -> 54;
            case 53 -> 60;
            case 54 -> 43;
            case 55 -> 27;
            case 56 -> 48;
            case 57 -> 28;
            case 58 -> 40;
            case 59 -> 13;
            case 60 -> 11;
            case 61 -> 14;
            case 62 -> 49;
            default -> 62;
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
        ColorSetting$10.n[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = m;
        m[0] = "\u001e&YQ0 \u0002<[\r*4\u0012?\u0010\u001c.<\u0014:JQ#%\u0018zl\n1=\u0014&v\u001e!>0\u0004w";
        objectArray[1] = "\nw\u0016uK\n\u0016m\u0014)Q\u001e\u0006n_8U\u0016\u0000k\u0005uX\u000f\f+\u0002\"J\u000b\u0000h_\u0012q\n\u0001H\u00105X\u0018\u0000w";
        objectArray[2] = "[i\u0004wOqGs\u0006+UeWpM:QmQu\u0017wTiDwM\u02e8";
        objectArray[3] = "\u001er\u000fbp{\u001er\u0018>|t\u00049\u0018 |a\u0003HJy,";
        objectArray[4] = "B\u007f\u0012~\u0015g^e\u0010\"\u000fsNf[3\u000b{Hc\u0001~\u000e\u007f]a[\u048e";
        objectArray[5] = "o7R\u00057b\u001a\u0017Y\n&-g\u000fJ\r/d\u000f";
        objectArray[6] = Boolean.TYPE;
        ColorSetting$10.n[6] = "java/lang/Boolean";
        objectArray[7] = "#9\u0002?\n\u0002?#\u0000c\u0010\u0016/ Kr\u0014\u001e)%\u0011?\u0019\u0007%e\u0016t\f\u0003%%\u0002?;\u0018 $\u0017B\u001d\u00038\"\u000bv";
        objectArray[8] = Integer.TYPE;
        ColorSetting$10.n[8] = "java/lang/Integer";
        objectArray[9] = "\u0012\u0010\u0013@y@\u000f\u0005Kb8M\u0017\u0003";
        objectArray[10] = "\u0017e\u0015\u00125y\u000b\u007f\u0017N/m\u001b|\\_(~\u001d9\u0007H.`\u000b91S+c\nB\u0006U+\u007f";
        objectArray[11] = "Q\n K\u0011MZ\u00051\u0004pCQ\u000e5^";
        objectArray[12] = "=\u0006I7/{f\u0000\u0017n]\u03e3\u0007A\u0011lcsh\u0018Eq\"\u001c";
        objectArray[13] = "'\\lG.\u0010&Ss\u0014\u0012\u0010w\u001e^\u001dj\u001fsb*\u001c~\u0016q\\q\u0016n\u001e\u001a";
        objectArray[14] = "T\u000f`0\u0011&\t[2Z\u000f4\u0013\u007f~6%0\tVl7\u001aYV\u000421\u00190T]>6`";
        objectArray[15] = "Qw\u001bN\u0004nQp\u001cX}-\u0014t\u0001\\\u00058\u0014p\u0001L\fQPr\u0016B\u00032^$\u001a@}l\u000bq\u000eLC7\u0001a\u0006'C>\u001fx\u0019DMh\u0013zg";
        objectArray[16] = "\u0011\u0000TY\nd\u0013YX^slSg\u0005_\u0016`c\\\u0001U\tVY]\u000e_\u001f\r\u0014G\u0003R\u000e7I\u0004\u001c\rs";
        objectArray[17] = "?\u0004vf\\\b|\u001b}nb\r\u0006[n\"Y\u0019c\r4n\u0013d<\u000b:'\u001f\u0001jQvmb";
        objectArray[18] = "}@\u001a\u0000FW\u007f\u0019\u0016\u0007?Q)\u0007s\u0011^[-\u0001Z XZ#\u0001+UPO!\u0005H[\u0006C#{";
        objectArray[19] = "\fR.\u001fn_\u000e\u000b\"\u0018\u0017WN&{\u0013}_Q\"x\u0010pLn\u0018y\u001fzZ5Uc\u0012wK\u000f\b \r(6";
        Object[] objectArray2 = objectArray;
        objectArray[20] = "/K|\n\n\u0002lTw\u00024\u0001{RP\u0019P\u0013{.0\u001fE\u000bhM>II\t\u0016";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ColorSetting$10.i(l, l2);
            object = m[n];
            try {
                if (!(object instanceof String)) break block2;
                ColorSetting$10.m[n] = clazz = Class.forName(ColorSetting$10.n[n]);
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
        Field field = ColorSetting$10.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ColorSetting$10.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = ColorSetting$10.i(l, l2);
        Object object = m[n];
        if (object instanceof String) {
            String string = ColorSetting$10.n[n];
            int n2 = string.indexOf(8);
            Class clazz = ColorSetting$10.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ColorSetting$10.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ColorSetting$10.e(clazz3, string2, clazz2)) != null) {
                    ColorSetting$10.m[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ColorSetting$10.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ColorSetting$10.m[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ColorSetting$10.j(824941019522606L, 0L);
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
        Method method = ColorSetting$10.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ColorSetting$10.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = ColorSetting$10.i(l, l2);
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
                String string2 = ColorSetting$10.n[n];
                int n3 = string2.indexOf(8);
                clazz3 = ColorSetting$10.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ColorSetting$10.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ColorSetting$10.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        ColorSetting$10.m[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ColorSetting$10.j(824941019522606L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ColorSetting$10.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ColorSetting$10.m[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ColorSetting$10.j(824941019522606L, 0L);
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
            if (c == 'a' || c == '\u00ee' || c == '\u00d0' || c == 'y') {
                field = ColorSetting$10.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'a' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ee' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d0' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ColorSetting$10.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00dd' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'e' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ColorSetting$10.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ColorSetting$10" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ColorSetting$10.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

