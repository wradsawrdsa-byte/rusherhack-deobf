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
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.impl.Rusherhack$6;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.RichPresence;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$153
extends Rusherhack$6 {
    private static final long a = RusherhackImpl47.a(-7271291237476321667L, -7979917723459273561L, MethodHandles.lookup().lookupClass()).a(15974880163366L);
    private static final String c;
    private static final Object[] d;
    private static final String[] e;

    public Rusherhack$153(RichPresence module_17DEAA, String object) {
        Rusherhack$153 c_E16623 = object2;
        Object object2 = object;
        object = c_E16623;
    }

    @Override
    public String field275() {
        class_746 class_7462;
        block5: {
            block6: {
                long l = a ^ 0x6289ECBB5EA1L;
                Setting[] settingArray = Rusherhack$6.invoke63();
                try {
                    try {
                        class_7462 = Globals.mc.field_1724;
                        if (settingArray == null) break block5;
                        if (class_7462 == null) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw Rusherhack$153.a(class_1512);
                    }
                    return BlockReference.$(c);
                }
                catch (class_151 class_1513) {
                    throw Rusherhack$153.a(class_1513);
                }
            }
            class_7462 = Globals.mc.field_1724;
        }
        return String.valueOf((int)class_7462.method_6032());
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        d = new Object[19];
        e = new String[19];
        Rusherhack$153.b();
        long l = a ^ 0x2293FD39CCDEL;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("v\u00ac<\u00d6\u00cbT`\u00e5\u0098\u00a1\u00dd\u00db\u0097*\u008f\u0017".getBytes("ISO-8859-1"));
                c = Rusherhack$153.a(byArray3).intern();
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
            case 0 -> 41;
            case 1 -> 43;
            case 2 -> 10;
            case 3 -> 28;
            case 4 -> 47;
            case 5 -> 60;
            case 6 -> 52;
            case 7 -> 6;
            case 8 -> 40;
            case 9 -> 14;
            case 10 -> 27;
            case 11 -> 50;
            case 12 -> 19;
            case 13 -> 62;
            case 14 -> 34;
            case 15 -> 57;
            case 16 -> 44;
            case 17 -> 21;
            case 18 -> 51;
            case 19 -> 22;
            case 20 -> 31;
            case 21 -> 53;
            case 22 -> 11;
            case 23 -> 2;
            case 24 -> 30;
            case 25 -> 42;
            case 26 -> 16;
            case 27 -> 4;
            case 28 -> 9;
            case 29 -> 37;
            case 30 -> 25;
            case 31 -> 61;
            case 32 -> 49;
            case 33 -> 24;
            case 34 -> 56;
            case 35 -> 29;
            case 36 -> 3;
            case 37 -> 18;
            case 38 -> 55;
            case 39 -> 1;
            case 40 -> 36;
            case 41 -> 63;
            case 42 -> 46;
            case 43 -> 13;
            case 44 -> 12;
            case 45 -> 7;
            case 46 -> 5;
            case 47 -> 54;
            case 48 -> 17;
            case 49 -> 35;
            case 50 -> 20;
            case 51 -> 15;
            case 52 -> 45;
            case 53 -> 48;
            case 54 -> 58;
            case 55 -> 59;
            case 56 -> 0;
            case 57 -> 8;
            case 58 -> 38;
            case 59 -> 23;
            case 60 -> 26;
            case 61 -> 32;
            case 62 -> 33;
            default -> 39;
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
        Rusherhack$153.e[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = d;
        d[0] = "-p2N#\\&\u007f#\u0001^D5x*H";
        objectArray[1] = Integer.TYPE;
        Rusherhack$153.e[1] = "java/lang/Integer";
        objectArray[2] = "^)\u0016Pg'^)\u0001\fk(Db\u0001\u0012k=C\u0013UJ<";
        objectArray[3] = Float.TYPE;
        Rusherhack$153.e[3] = "java/lang/Float";
        objectArray[4] = "\u0005\u000b\u0003 \u001aa\u0005\u000b\u0014|\u0016n\u001f@\u0014b\u0016{\u00181D?G";
        objectArray[5] = "\r4\u0019-km\u0011.\u001bqqy\u0001-P`uq\u0007(\n-pu\u0012*P\u0574";
        objectArray[6] = "\u0001o\bB.\b\u0001o\u001f\u001e\"\u0007\u001b$\u001f\u0000\"\u0012\u001cUMYr";
        objectArray[7] = "uW.e:$iM,9 0yNg($8\u007fK=e)!s\u000b/.)%oW,e+>wH(%,\u007f{W.e\n=uF\"\u0019-7\u007fW,%+4";
        objectArray[8] = "\u001a8M\t:y\u0006\"OU m\u0016!\u0004D$e\u0010$^\t!a\u0005&\u0004\u027e";
        objectArray[9] = "S\u0012\u00059%zz+\u0019#'&`?\t l7g,\u000fe11|*\u0003%%z[;\u001e?+:oe";
        objectArray[10] = "\u001d(Q\u0011pR\u00012SMjF\u00111\u0018\\nN\u00174B\u0011cW\u001btqSmE\u00136E";
        objectArray[11] = "\u0004\u001aE*:k\u000f\u0015Te[e\u0004\u001eP?";
        objectArray[12] = "y\u000e0Y$3#\b(%%#!H b5J=D1\u001b?{}E4%gq8I2\\=w 5";
        objectArray[13] = "]@nu=RXI6$E^\t^o|)lZ\u001a4!E\u0001\u0005Kdc=^ZSs\u001b";
        objectArray[14] = "Yot[7q\u001c*$\u000eF`\u0003=yX\u00117]j!4\u007fl\u0003>e]ze[o";
        objectArray[15] = "\fN\u00123C9QH\u001c}8k7\u0017Q>UnEL\u0011qD\u0002\u000b\u001aQbTpPZ\u001es8";
        objectArray[16] = "9'Mz1n?+\u000fw\nnm\u0016\f/cdwiIj31";
        objectArray[17] = ",?h\f:~j;y\nW1\u0011h8\f+bh2>\u0014W!*)\u007f\u000e.{,1\u0003";
        Object[] objectArray2 = objectArray;
        objectArray[18] = "\u0006XFLPwAKRMh\u029d;\u0019UJ\u0018{PXR@\f\u001e";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$153.e(l, l2);
            object = d[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$153.d[n] = clazz = Class.forName(e[n]);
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
        Field field = Rusherhack$153.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$153.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = Rusherhack$153.e(l, l2);
        Object object = d[n];
        if (object instanceof String) {
            String string = e[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$153.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$153.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$153.c(clazz3, string2, clazz2)) != null) {
                    Rusherhack$153.d[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$153.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$153.d[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$153.f(831719250516519L, 0L);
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
        Method method = Rusherhack$153.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$153.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = Rusherhack$153.e(l, l2);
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
                clazz3 = Rusherhack$153.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$153.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$153.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$153.d[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$153.f(831719250516519L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$153.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$153.d[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$153.f(831719250516519L, 0L);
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
            if (c == 'k' || c == 'B' || c == '$' || c == 'J') {
                field = Rusherhack$153.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'k' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'B' ? lookup.findSetter(clazz, string2, clazz2) : (c == '$' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$153.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'y' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'C' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$153.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$153" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$153.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}

