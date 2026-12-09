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
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$225
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$225 WHITELIST;
    private static final /* synthetic */ Rusherhack$225[] invoke115;
    public static final /* enum */ Rusherhack$225 BLACKLIST;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(-7855577663899017256L, 4782177814229781599L, MethodHandles.lookup().lookupClass()).a(136452786688542L);
        long l = a ^ 0x7F6EB2951EC4L;
        b = new Object[16];
        c = new String[16];
        Rusherhack$225.a();
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        String[] stringArray = new String[2];
        int n = 0;
        String string = "\u00101\u0082b'\u00b2\u008c\u0089\u00f0\u008bCX\u00cf\u00a7J\u00f1\u0010\u0098\u00f9j\u00b2\u0091E\u00b3\u008e-\u008d!g\u008c\u009c0\u00ac";
        int n2 = "\u00101\u0082b'\u00b2\u008c\u0089\u00f0\u008bCX\u00cf\u00a7J\u00f1\u0010\u0098\u00f9j\u00b2\u0091E\u00b3\u008e-\u008d!g\u008c\u009c0\u00ac".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$225.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                WHITELIST = new Rusherhack$225();
                BLACKLIST = new Rusherhack$225();
                invoke115 = Rusherhack$225.field633();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    private static /* synthetic */ Rusherhack$225[] field633() {
        long l = a ^ 0x4D8A7E8F3E8EL;
        Rusherhack$225[] enum_7EDEACArray = new Rusherhack$225[2];
        enum_7EDEACArray[2 & 5] = WHITELIST;
        enum_7EDEACArray[5 >> 2] = BLACKLIST;
        return enum_7EDEACArray;
    }

    public static Rusherhack$225 valueOf(String string) {
        long l = a ^ 0x1604106AC4D7L;
        return (Rusherhack$225)((Object)Rusherhack$225.a("\u00dd", Rusherhack$225.class, (Object)string, (long)-4070792408615255767L, (long)l));
    }

    private Rusherhack$225() {
        int n2 = n;
        Rusherhack$225 enum_7EDEAC = this;
    }

    public static Rusherhack$225[] values() {
        long l = a ^ 0x2B10420BC182L;
        return (Rusherhack$225[])invoke115.clone();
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

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (c[n3] != null) {
            return n3;
        }
        Object object = b[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 35;
            case 1 -> 47;
            case 2 -> 46;
            case 3 -> 53;
            case 4 -> 7;
            case 5 -> 17;
            case 6 -> 22;
            case 7 -> 30;
            case 8 -> 63;
            case 9 -> 3;
            case 10 -> 2;
            case 11 -> 33;
            case 12 -> 37;
            case 13 -> 21;
            case 14 -> 59;
            case 15 -> 44;
            case 16 -> 55;
            case 17 -> 12;
            case 18 -> 41;
            case 19 -> 19;
            case 20 -> 8;
            case 21 -> 14;
            case 22 -> 60;
            case 23 -> 57;
            case 24 -> 50;
            case 25 -> 42;
            case 26 -> 29;
            case 27 -> 27;
            case 28 -> 13;
            case 29 -> 5;
            case 30 -> 61;
            case 31 -> 56;
            case 32 -> 45;
            case 33 -> 1;
            case 34 -> 40;
            case 35 -> 26;
            case 36 -> 4;
            case 37 -> 18;
            case 38 -> 9;
            case 39 -> 0;
            case 40 -> 38;
            case 41 -> 6;
            case 42 -> 24;
            case 43 -> 11;
            case 44 -> 48;
            case 45 -> 16;
            case 46 -> 39;
            case 47 -> 51;
            case 48 -> 43;
            case 49 -> 28;
            case 50 -> 52;
            case 51 -> 20;
            case 52 -> 10;
            case 53 -> 36;
            case 54 -> 25;
            case 55 -> 58;
            case 56 -> 32;
            case 57 -> 62;
            case 58 -> 31;
            case 59 -> 15;
            case 60 -> 54;
            case 61 -> 49;
            case 62 -> 23;
            default -> 34;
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
        Rusherhack$225.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "\u0011>\rJ4:\r$\u000f\u0016..\u001d'D\u0007*&\u001b\"\u001eJ/\"\u000e D\u03df";
        objectArray[1] = "|PVYs>`JT\u0005i*pI\u001f\u0014m\"vLEYh&cN\u001f\u0005d%wGCY\u0520";
        objectArray[2] = "]~Uuw\u0006VqD:\n\u001eEvMs";
        objectArray[3] = "mk@uA\u0001DR\\oC]^FLl\bLZNJiR\u0001_J_k\b\u0394\r";
        objectArray[4] = "!>Y8,\u001b=$[d6\u000f-'\u0010u2\u0007+\"J8?\u001e'bKb7\u0002=bQt4\u000b-8M8\r\r<#Rz<\u000f<";
        objectArray[5] = "UW\u0010L2\u0014^X\u0001\u0003Y\u0016J[";
        objectArray[6] = "\u0014V*\u0000Hw\u001fY;O%w\u001fD/";
        objectArray[7] = "A_rW(shfnM*/rr~Na>vzxK;ss~mIa\u03e6!";
        objectArray[8] = "+\u0017\u001718B \u0018\u0006~YL+\u0013\u0002$";
        objectArray[9] = "@\u0005r~\u0011J\u000f\u0016;\u001eaw4'HZjh!l6wRSG\u0015yd\u001b";
        objectArray[10] = "\u000e6d!U\n\u0005!%kh\u000b\\#h=/\u001b5{+oP\t\t$sj\u0007u\f%vh\u0015\n\u000bzw`hND6dm\u0017ESw.P";
        objectArray[11] = ":b\u001aaDje\"\u0003:z\u01fb\u0003`\u00019Bj|g^8J\u0017:;\u0000b\u0007h=d\u0001jz";
        objectArray[12] = "XQ\rD\u0003=\u0017BD$\u054fDX\u0004\u0010\u001dB.\u0017F\u001fA9";
        objectArray[13] = "{6d&,E4%-FI|\u0007\u0003P\u0002Wg\u001a_ /o\\|&o<&";
        objectArray[14] = "{\u0012\u007f`SU\"\tyko\u0005ATpsWT>S/r_)x\u000fq(\u0012V\u007fPp o";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "|C(\\U_3Pa<\u0481&|\u00165\u0005\u0014L3T:Y";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$225.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$225.b[n] = clazz = Class.forName(c[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field a(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field b(Class clazz, String string, Class clazz2) {
        Field field = Rusherhack$225.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$225.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$225.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$225.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$225.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$225.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$225.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$225.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$225.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$225.b(575569674609244L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method a(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method b(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = Rusherhack$225.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$225.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$225.a(l, l2);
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
                String string2 = c[n];
                int n3 = string2.indexOf(8);
                clazz3 = Rusherhack$225.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$225.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$225.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$225.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$225.b(575569674609244L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$225.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$225.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$225.b(575569674609244L, 0L);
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

    private static MethodHandle a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00d5' || c == 'H' || c == 'I' || c == '\u00ca') {
                field = Rusherhack$225.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d5' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'H' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'I' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$225.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00eb' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00dd' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Rusherhack$225.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$225" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$225.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

