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
import org.rusherhack.client.impl.Rusherhack$6;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.RichPresence;
import org.rusherhack.core.command.CommandUtils;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$24
extends Rusherhack$6 {
    private static final long a = RusherhackImpl47.a(9011657913115130276L, -6194115011571012028L, MethodHandles.lookup().lookupClass()).a(159155322649217L);
    private static final String c;
    private static final Object[] d;
    private static final String[] e;

    @Override
    public String field275() {
        class_746 class_7462;
        block5: {
            block6: {
                long l = a ^ 0xB5A7238397EL;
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
                        throw Rusherhack$24.a(class_1512);
                    }
                    return CommandUtils.$(c);
                }
                catch (class_151 class_1513) {
                    throw Rusherhack$24.a(class_1513);
                }
            }
            class_7462 = Globals.mc.field_1724;
        }
        return String.valueOf(class_7462.method_7344().method_7586());
    }

    public Rusherhack$24(RichPresence module_17DEAA, String object) {
        Rusherhack$24 c_2E933F = object2;
        Object object2 = object;
        object = c_2E933F;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        d = new Object[20];
        e = new String[20];
        Rusherhack$24.b();
        long l = a ^ 0x2086BBB92901L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u00cc\u0005'R\u0084#ax".getBytes("ISO-8859-1"));
                c = Rusherhack$24.a(byArray3).intern();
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
            case 0 -> 28;
            case 1 -> 45;
            case 2 -> 56;
            case 3 -> 54;
            case 4 -> 37;
            case 5 -> 5;
            case 6 -> 1;
            case 7 -> 22;
            case 8 -> 61;
            case 9 -> 44;
            case 10 -> 8;
            case 11 -> 16;
            case 12 -> 20;
            case 13 -> 43;
            case 14 -> 49;
            case 15 -> 10;
            case 16 -> 60;
            case 17 -> 48;
            case 18 -> 7;
            case 19 -> 24;
            case 20 -> 26;
            case 21 -> 59;
            case 22 -> 27;
            case 23 -> 46;
            case 24 -> 0;
            case 25 -> 13;
            case 26 -> 39;
            case 27 -> 30;
            case 28 -> 17;
            case 29 -> 25;
            case 30 -> 32;
            case 31 -> 29;
            case 32 -> 15;
            case 33 -> 19;
            case 34 -> 2;
            case 35 -> 41;
            case 36 -> 4;
            case 37 -> 21;
            case 38 -> 38;
            case 39 -> 35;
            case 40 -> 31;
            case 41 -> 34;
            case 42 -> 50;
            case 43 -> 62;
            case 44 -> 53;
            case 45 -> 14;
            case 46 -> 55;
            case 47 -> 63;
            case 48 -> 40;
            case 49 -> 47;
            case 50 -> 42;
            case 51 -> 23;
            case 52 -> 58;
            case 53 -> 6;
            case 54 -> 18;
            case 55 -> 57;
            case 56 -> 11;
            case 57 -> 36;
            case 58 -> 3;
            case 59 -> 12;
            case 60 -> 52;
            case 61 -> 51;
            case 62 -> 33;
            default -> 9;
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
        Rusherhack$24.e[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = d;
        d[0] = "\rD>8\u0010k\rD)d\u001cd\u0017\u000f)z\u001cq\u0010~{!M0";
        objectArray[1] = Integer.TYPE;
        Rusherhack$24.e[1] = "java/lang/Integer";
        objectArray[2] = "J-eiQrA\"t&,jR%}o";
        objectArray[3] = "Q\u001c099+Q\u001c'e5$KW'{51L&w&d";
        objectArray[4] = "\u00185SCz\"\u00185D\u001fv-\u0002~D\u0001v8\u0005\u000f\u0010Y!";
        objectArray[5] = "L\u0017\r{?MP\r\u000f'%Y@\u000eD6!QF\u000b\u001e{$US\tD\u020c";
        objectArray[6] = "uJ\"g|\u0017\\s>}~KFg.~5ZAt(;h\\Zr${|\u0017}c9arWI=";
        objectArray[7] = "\u0013h|P4\u0014\u000fr~\f.\u0000\u001fq5\u001d)\u0013\u00194x\u0011+\f\u001dt\u007fP\u0005\u000e\u0011wz\u0010\"4\bsw\r";
        objectArray[8] = "\u0018Ya$%_\u0004Ccx?K\u0014@(i;C\u0012Er$>G\u0007G(\u0130";
        objectArray[9] = "\u0003J8q\u0016b\u0003J/-\u001am\u0019\u0001/3\u001ax\u001ep}jJ";
        objectArray[10] = "$2b\u0007\ry8(`[\u0017m(++J\u0013e..q\u0007\u001e|\"nBE\u0010n*,v";
        objectArray[11] = "w\u0011}_\u0015/|\u001el\u0010t!w\u0015hJ";
        objectArray[12] = "x,C`W\u0003>(MQH_=.[=z\r|~\u0002Q\u0014\u0003}u\f!\\\t+0<";
        objectArray[13] = "\u001dc\u001d|hb\u001b\u007f]xWaJc\u0007`;S\u0018$[;W=E`V}f{Ang";
        objectArray[14] = "-y;Yd.sd9\u001aXj}r|N\u001fz\u0014/0\u001fc$dg:I&\u0014-y;Yd.sd9\u001aX";
        objectArray[15] = "\t\u000e\u0001A1'\\\u0010\u001a_R7R\u001b\u0019Q\u0005`\fLA=h%I\rB[n9\t\t";
        objectArray[16] = "W\nz[\n\u0015\f\u000bs\u0018z\u0006i\fr]K_\u0003Y{\u001b\u000boW]f\u0017J\u0005\u0002T Wz";
        objectArray[17] = "Zys\u000fTf\u00178z\u0002*8\u000eB+\u001eV!\u0006<~\u0000M?";
        objectArray[18] = "\u00151+%\u0007wD-98>\u029d.ti3X/W7<?\u0006\u001e";
        Object[] objectArray2 = objectArray;
        objectArray[19] = "\u0019\u0003\u0019\u001em\u0013@L\u001dS\u0000D$\u000bO\u0019zT\u001eUR\u001b9h\u001d]\u001aY<RC@\u0018\u001a\u0000";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$24.e(l, l2);
            object = d[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$24.d[n] = clazz = Class.forName(e[n]);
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
        Field field = Rusherhack$24.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$24.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = Rusherhack$24.e(l, l2);
        Object object = d[n];
        if (object instanceof String) {
            String string = e[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$24.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$24.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$24.c(clazz3, string2, clazz2)) != null) {
                    Rusherhack$24.d[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$24.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$24.d[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$24.f(807808599456380L, 0L);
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
        Method method = Rusherhack$24.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$24.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = Rusherhack$24.e(l, l2);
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
                clazz3 = Rusherhack$24.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$24.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$24.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$24.d[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$24.f(807808599456380L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$24.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$24.d[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$24.f(807808599456380L, 0L);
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
            if (c == '\u00cc' || c == 'j' || c == 'S' || c == '\u00d6') {
                field = Rusherhack$24.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cc' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'j' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'S' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$24.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'O' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'U' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$24.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$24" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$24.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}

