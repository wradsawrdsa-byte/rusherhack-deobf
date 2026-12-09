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
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.client.impl.Rusherhack$6;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.RichPresence;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$18
extends Rusherhack$6 {
    public final /* synthetic */ RichPresence field265;
    private static final long a = RusherhackImpl47.a(1053839097701782171L, -6060199574580670635L, MethodHandles.lookup().lookupClass()).a(264758937085671L);
    private static final String c;
    private static final Object[] d;
    private static final String[] e;

    public Rusherhack$18(RichPresence module_17DEAA, String object) {
        Rusherhack$18 c_1950E7 = object2;
        Object object2 = object;
        object = c_1950E7;
        ((Rusherhack$18)object).field265 = module_17DEAA;
    }

    @Override
    public String field275() {
        int n;
        block5: {
            block6: {
                long l = a ^ 0x529343FC6B99L;
                Setting[] settingArray = Rusherhack$6.invoke63();
                try {
                    try {
                        n = this.field265.field409;
                        if (settingArray == null) break block5;
                        if (n == -1) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw Rusherhack$18.a(class_1512);
                    }
                    return WindowViewHandlerBase.$(c);
                }
                catch (class_151 class_1513) {
                    throw Rusherhack$18.a(class_1513);
                }
            }
            n = this.field265.field409;
        }
        return String.valueOf(n);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        d = new Object[15];
        e = new String[15];
        Rusherhack$18.b();
        long l = a ^ 0x300D852C5FE1L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("h\u008c\u007ft\u00ce\u00e7\u00a9\u009a".getBytes("ISO-8859-1"));
                c = Rusherhack$18.a(byArray3).intern();
                break;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c = (char)(c | (char)(n3 & 0x3F));
                cArray[n++] = c;
                continue;
            }
            if (i >= n2 - 2) continue;
            c = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F));
            cArray[n++] = c;
        }
        return new String(cArray, 0, n);
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (e[n3] != null) {
            return n3;
        }
        Object object = d[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 11;
            case 1 -> 17;
            case 2 -> 45;
            case 3 -> 63;
            case 4 -> 8;
            case 5 -> 51;
            case 6 -> 2;
            case 7 -> 19;
            case 8 -> 54;
            case 9 -> 9;
            case 10 -> 24;
            case 11 -> 36;
            case 12 -> 48;
            case 13 -> 6;
            case 14 -> 44;
            case 15 -> 55;
            case 16 -> 62;
            case 17 -> 18;
            case 18 -> 43;
            case 19 -> 15;
            case 20 -> 46;
            case 21 -> 33;
            case 22 -> 60;
            case 23 -> 50;
            case 24 -> 52;
            case 25 -> 58;
            case 26 -> 39;
            case 27 -> 27;
            case 28 -> 41;
            case 29 -> 34;
            case 30 -> 7;
            case 31 -> 4;
            case 32 -> 32;
            case 33 -> 14;
            case 34 -> 37;
            case 35 -> 28;
            case 36 -> 56;
            case 37 -> 22;
            case 38 -> 25;
            case 39 -> 0;
            case 40 -> 59;
            case 41 -> 21;
            case 42 -> 12;
            case 43 -> 47;
            case 44 -> 10;
            case 45 -> 1;
            case 46 -> 3;
            case 47 -> 38;
            case 48 -> 23;
            case 49 -> 53;
            case 50 -> 20;
            case 51 -> 35;
            case 52 -> 61;
            case 53 -> 29;
            case 54 -> 5;
            case 55 -> 40;
            case 56 -> 30;
            case 57 -> 16;
            case 58 -> 42;
            case 59 -> 49;
            case 60 -> 13;
            case 61 -> 57;
            case 62 -> 31;
            default -> 26;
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
        Rusherhack$18.e[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = d;
        d[0] = "8%uH/f$?w\u00145r4<<\u00051z29fH4~';<\u031b";
        objectArray[1] = Integer.TYPE;
        Rusherhack$18.e[1] = "java/lang/Integer";
        objectArray[2] = "\u001e./16[\u0015!>~KC\u0006&77";
        objectArray[3] = "k~QF\u0004\u0004wdS\u001a\u001e\u0010gg\u0018\u000b\u001a\u0018abBF\u0017\u0001m\"C\u0001X\u0006mbR\u0007\u0001_SeX\f\u0019\u0006ReS\u001f>\u0010jhZ\r\u00043e\u007fS";
        objectArray[4] = "Su\u0006&\u0018\rOo\u0004z\u0002\u0019_lOk\u0006\u0011Yi\u0015&\u0003\u0015LkO\u0251";
        objectArray[5] = "j+~q\u000b/C\u0012bk\tsY\u0006rhBb^\u0015t-\u001fdE\u0013xm\u000b/b\u0002ew\u0005oV\\";
        objectArray[6] = ")Gy@(P5]{\u001c2D%^0\r6L#[j@3H6Y0\u01d9";
        objectArray[7] = ">\u001aS>0\u0013>\u001aDb<\u001c$QD|<\t# \u0016%l";
        objectArray[8] = "k=\u0006=;E`2\u0017rZKk9\u0013(";
        objectArray[9] = "MAS4&A]WP\n\u03f8x\u001bY\u0005v}\u0011R@U`";
        objectArray[10] = "Y0]#\u0019P\u0004qS`a\u0011\t*@t&\u0001`wT&\u001d\u000b\t>Mv\u000boY0]#\u0019P\u0004qS`a";
        objectArray[11] = "cUkYH|1\t'\f6\u0248_['U\b1fK1V";
        objectArray[12] = "F\u001a{\u0016j&\u0014F7C\u0014=zFx\u0001y.\u0002\u0018x\u001c.TGE4\u001en,\u0019E)I\u0014";
        objectArray[13] = "rm+]\u000e\u0017$(vJj\u0003HjeFPWw7$H\u0013/q-{\u001c\u0012\u0010,lu_j";
        Object[] objectArray2 = objectArray;
        objectArray[14] = "s,a\t]289z\u0007,\u02d0H|c_^(y;c\u0002\u0013S";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$18.e(l, l2);
            object = d[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$18.d[n] = clazz = Class.forName(e[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field c(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field d(Class clazz, String string, Class clazz2) {
        Field field = Rusherhack$18.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$18.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = Rusherhack$18.e(l, l2);
        Object object = d[n];
        if (object instanceof String) {
            String string = e[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$18.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$18.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$18.c(clazz3, string2, clazz2)) != null) {
                    Rusherhack$18.d[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$18.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$18.d[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$18.f(612599817313485L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method c(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method d(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = Rusherhack$18.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$18.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = Rusherhack$18.e(l, l2);
        Object object = d[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = e[n];
                int n3 = string2.indexOf(8);
                clazz3 = Rusherhack$18.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$18.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$18.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$18.d[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$18.f(612599817313485L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$18.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$18.d[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$18.f(612599817313485L, 0L);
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

    private static MethodHandle b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00f4' || c == '\u00a3' || c == '\u00dc' || c == '\u00e7') {
                field = Rusherhack$18.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f4' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00a3' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00dc' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$18.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ec' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'R' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Rusherhack$18.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$18" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$18.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}

