/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import org.rusherhack.client.impl.RusherhackImpl33;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.AntiPacket;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.local.LocalAccess;

public final class BooleanSetting$7
extends BooleanSetting {
    public final /* synthetic */ AntiPacket field598;
    private static final long a = RusherhackImpl47.a(2786162016626023075L, -5198961366951355612L, MethodHandles.lookup().lookupClass()).a(279310717489309L);
    private static final Object[] b = new Object[30];
    private static final String[] h = new String[30];

    public BooleanSetting$7(AntiPacket module_B31D24, String string, Boolean object) {
        BooleanSetting$7 booleanSetting_C65744 = object2;
        Object object2 = object;
        object = booleanSetting_C65744;
        ((BooleanSetting$7)object).field598 = module_B31D24;
    }

    public void string141(Boolean bl) {
        long l = a ^ 0x7D20A4FA669FL;
        BooleanSetting$7 booleanSetting_C65744 = this;
        boolean bl2 = booleanSetting_C65744.field598.invoke79.values().stream().anyMatch(booleanSetting -> {
            boolean bl;
            block5: {
                block6: {
                    long l = a ^ 0x2AC347B6B61BL;
                    int n = RusherhackImpl33.field535();
                    try {
                        try {
                            bl = (Boolean)booleanSetting.getValue();
                            if (n == 0) break block5;
                            if (!bl) {
                            }
                            break block6;
                        }
                        catch (class_151 class_1512) {
                            throw BooleanSetting$7.c(class_1512);
                        }
                        return (3 >> 1) != 0;
                    }
                    catch (class_151 class_1513) {
                        throw BooleanSetting$7.c(class_1513);
                    }
                }
                bl = false;
            }
            return bl;
        });
        Object object = this = booleanSetting_C65744.field598.invoke79.values().iterator();
        try {
            while (true) {
                if (object.hasNext()) {
                    ((BooleanSetting)this.next()).setValue(bl2);
                    object = this;
                    continue;
                }
                break;
            }
        }
        catch (class_151 class_1512) {
            throw BooleanSetting$7.c(class_1512);
        }
    }

    static {
        BooleanSetting$7.c();
    }

    private static class_151 c(class_151 class_1512) {
        return class_1512;
    }

    private static int i(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (h[n3] != null) {
            return n3;
        }
        Object object = b[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 40;
            case 1 -> 2;
            case 2 -> 46;
            case 3 -> 4;
            case 4 -> 17;
            case 5 -> 30;
            case 6 -> 6;
            case 7 -> 49;
            case 8 -> 0;
            case 9 -> 37;
            case 10 -> 20;
            case 11 -> 18;
            case 12 -> 28;
            case 13 -> 45;
            case 14 -> 8;
            case 15 -> 16;
            case 16 -> 60;
            case 17 -> 41;
            case 18 -> 61;
            case 19 -> 25;
            case 20 -> 53;
            case 21 -> 59;
            case 22 -> 15;
            case 23 -> 14;
            case 24 -> 7;
            case 25 -> 27;
            case 26 -> 3;
            case 27 -> 24;
            case 28 -> 1;
            case 29 -> 11;
            case 30 -> 42;
            case 31 -> 19;
            case 32 -> 44;
            case 33 -> 62;
            case 34 -> 29;
            case 35 -> 57;
            case 36 -> 26;
            case 37 -> 5;
            case 38 -> 31;
            case 39 -> 48;
            case 40 -> 33;
            case 41 -> 23;
            case 42 -> 51;
            case 43 -> 63;
            case 44 -> 22;
            case 45 -> 36;
            case 46 -> 54;
            case 47 -> 34;
            case 48 -> 13;
            case 49 -> 38;
            case 50 -> 32;
            case 51 -> 47;
            case 52 -> 55;
            case 53 -> 43;
            case 54 -> 9;
            case 55 -> 35;
            case 56 -> 56;
            case 57 -> 58;
            case 58 -> 39;
            case 59 -> 50;
            case 60 -> 52;
            case 61 -> 21;
            case 62 -> 10;
            default -> 12;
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
        BooleanSetting$7.h[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = b;
        b[0] = "q-v2qYm7tnkM}4?\u007foE{1e2jAn3?\u0360";
        objectArray[1] = Integer.TYPE;
        BooleanSetting$7.h[1] = "java/lang/Integer";
        objectArray[2] = "&;\u0000pKe:!\u0002,Qq*\"I=Vb,g\u0014;Md '\u0000pju==\u000e0^";
        objectArray[3] = "mF+'YNfI:h8@mB>2";
        objectArray[4] = "?AAVp##[C\nj73X\b\u001bn?5]RVk; _\b\u041a";
        objectArray[5] = "c\u000bU8}\u0007c\u000bBdq\by@Bzq\u001d~1\u0010#!";
        objectArray[6] = "\u001b\u001eKty`\u0010\u0011Z;\u0015c\u001e\u0013Xt9";
        objectArray[7] = Boolean.TYPE;
        BooleanSetting$7.h[7] = "java/lang/Boolean";
        objectArray[8] = Void.TYPE;
        BooleanSetting$7.h[8] = "java/lang/Void";
        objectArray[9] = "\\'I\"K\u001cB/Sm\u0016\u001dD#^.K:B4Z\"\b";
        objectArray[10] = "@%qjCF^-k%\u000bFD'sb\u0002]\u0004\u0014un\tZI%sn";
        objectArray[11] = "}\u000e4\u0006\t8c\u0006.In9r\u001d#\u0013H?";
        objectArray[12] = "\"q 8<\u001b>k\"d&\u000f.hiu\"\u0007(m38'\u0003=oie";
        objectArray[13] = "\u0004n{&~s\u001afai\u0013i\u0002ch$$o\u0001a";
        objectArray[14] = "Z #\"3pD(9mUdC)\u0018\"m";
        objectArray[15] = "b]o\u0005[)|\u001cin\u04af\u0015z\u0011}\u0002\u001aw;Ffn";
        objectArray[16] = "$\u0007\u001f\u0019L\u000e\u007f\u0014\u001c].\u0018p\t!\bJ\u001epuE]_Z&\u000bF\u0000N_\u001dH\u0000\u0005\u0013\u001ar\f@\u0002Oc";
        objectArray[17] = "\u00107xXa1K${\u001c\u00033D9FIg!DE\"\u001cre\u0012;!Ac`)";
        objectArray[18] = "\u0013\u0012hoO!G\u0001)e,)K\f\u0014eP+M}neP0AM5oO|-@a4H \u0012\u001b#~P@";
        objectArray[19] = "M\fFI\r\b\u000eYKXn\u001a\u0018\u0007IN)\nq^\u0004\u001b\n\u0004N\u0005FQ\u0012dM\fFI\r\b\u000eYKXn";
        objectArray[20] = "`^\"\"Qc=\u001b~=j42Qb\\Pn.\u0018%\"S3?\u001d\u001e";
        objectArray[21] = "x\u000f32[\u0002/\u0003i94\u0016CX,8\f\u00108\u0013::X}x\u001f?oY\u00063\t=;4";
        objectArray[22] = "}\bZnL\">]W\u007f/$&\u0000LiF(\u001f\u000eLyBN|W\u0010`Oq'\u0015Zx/";
        objectArray[23] = "g\u001bf!K<0\u0017<*$\u0573\\Gd<J\"a\u000fi6\u001f";
        objectArray[24] = "kq\\\u0005\u000f`*%\u000f\t?n&y\u001e\u0000Ch \u0014[\u0016\u0003qa%\u0006S_nZ";
        objectArray[25] = "\u0001s\u0017\u0007\u0005^@'D\u000b5JLlB\u0002P1\u000ey\u0016\bVPZjW\u00025";
        objectArray[26] = "dX?0},3Te;\u0012\u054d_\b3'x03Kf*iSbK8hk<&\u000b?4\u0012";
        objectArray[27] = "z:\u0014*\u0005e27\u001e\u007fd\u038dJ2\u0007-\u000bfu+\\?\u000e";
        objectArray[28] = "[\u0004=>I}\u0006Aa!r,\r\u0000G-\u00020dF1x\u0016,[\u001ds2\u000eL";
        Object[] objectArray2 = objectArray;
        objectArray[29] = "\u0005,p\u000fXE\u001cwb\nf\u0004\u0005#d\r\u001dz]\"!\fV\u0015\u001cvr\u0000f";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = BooleanSetting$7.i(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                BooleanSetting$7.b[n] = clazz = Class.forName(h[n]);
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
        Field field = BooleanSetting$7.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = BooleanSetting$7.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = BooleanSetting$7.i(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = h[n];
            int n2 = string.indexOf(8);
            Class clazz = BooleanSetting$7.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BooleanSetting$7.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BooleanSetting$7.e(clazz3, string2, clazz2)) != null) {
                    BooleanSetting$7.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BooleanSetting$7.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BooleanSetting$7.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BooleanSetting$7.j(217071144865480L, 0L);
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
        Method method = BooleanSetting$7.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = BooleanSetting$7.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = BooleanSetting$7.i(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = h[n];
                int n3 = string2.indexOf(8);
                clazz3 = BooleanSetting$7.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BooleanSetting$7.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BooleanSetting$7.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        BooleanSetting$7.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BooleanSetting$7.j(217071144865480L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BooleanSetting$7.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BooleanSetting$7.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BooleanSetting$7.j(217071144865480L, 0L);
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
            if (c == '\u00d8' || c == '\u00db' || c == '\u00fb' || c == 'b') {
                field = BooleanSetting$7.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d8' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00db' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00fb' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = BooleanSetting$7.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00df' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d1' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = BooleanSetting$7.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/BooleanSetting$7" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(BooleanSetting$7.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T b(Object... args) { return null; }
    static <T> T c(Object... args) { return null; }
}

