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

public final class Rusherhack$220
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$220 DELAY;
    public static final /* enum */ Rusherhack$220 SPOOF;
    private static final /* synthetic */ Rusherhack$220[] Q;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public static Rusherhack$220[] values() {
        long l = a ^ 0x4C0BDE492C99L;
        return (Rusherhack$220[])Q.clone();
    }

    public static Rusherhack$220 valueOf(String string) {
        long l = a ^ 0x6F099CF4C134L;
        return (Rusherhack$220)((Object)Rusherhack$220.a("\u00f8", Rusherhack$220.class, (Object)string, (long)1615997591010363562L, (long)l));
    }

    private Rusherhack$220() {
        int n2 = n;
        Rusherhack$220 enum_771C08 = this;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(-4732230235471986714L, 1359749162824413493L, MethodHandles.lookup().lookupClass()).a(146613301671701L);
        long l = a ^ 0x641A1606ED73L;
        b = new Object[16];
        c = new String[16];
        Rusherhack$220.a();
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
        String string = "f\u0006!\u0082\u0086[\u0003/\b\u001a\u00ff+\t\u0094\u009e\u00b7\u001f";
        int n2 = "f\u0006!\u0082\u0086[\u0003/\b\u001a\u00ff+\t\u0094\u009e\u00b7\u001f".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$220.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                SPOOF = new Rusherhack$220();
                DELAY = new Rusherhack$220();
                Q = Rusherhack$220.field359();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    private static /* synthetic */ Rusherhack$220[] field359() {
        long l = a ^ 0x6B6DB7EF62EFL;
        Rusherhack$220[] enum_771C08Array = new Rusherhack$220[2];
        enum_771C08Array[2 & 5] = SPOOF;
        enum_771C08Array[4 ^ 5] = DELAY;
        return enum_771C08Array;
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
            case 0 -> 28;
            case 1 -> 46;
            case 2 -> 23;
            case 3 -> 19;
            case 4 -> 44;
            case 5 -> 3;
            case 6 -> 54;
            case 7 -> 39;
            case 8 -> 60;
            case 9 -> 35;
            case 10 -> 14;
            case 11 -> 56;
            case 12 -> 9;
            case 13 -> 31;
            case 14 -> 26;
            case 15 -> 17;
            case 16 -> 6;
            case 17 -> 51;
            case 18 -> 41;
            case 19 -> 25;
            case 20 -> 38;
            case 21 -> 45;
            case 22 -> 57;
            case 23 -> 32;
            case 24 -> 11;
            case 25 -> 37;
            case 26 -> 13;
            case 27 -> 59;
            case 28 -> 16;
            case 29 -> 21;
            case 30 -> 18;
            case 31 -> 43;
            case 32 -> 15;
            case 33 -> 8;
            case 34 -> 10;
            case 35 -> 55;
            case 36 -> 63;
            case 37 -> 29;
            case 38 -> 36;
            case 39 -> 5;
            case 40 -> 61;
            case 41 -> 2;
            case 42 -> 62;
            case 43 -> 4;
            case 44 -> 58;
            case 45 -> 53;
            case 46 -> 34;
            case 47 -> 0;
            case 48 -> 1;
            case 49 -> 27;
            case 50 -> 22;
            case 51 -> 12;
            case 52 -> 33;
            case 53 -> 20;
            case 54 -> 24;
            case 55 -> 42;
            case 56 -> 49;
            case 57 -> 30;
            case 58 -> 40;
            case 59 -> 7;
            case 60 -> 48;
            case 61 -> 47;
            case 62 -> 50;
            default -> 52;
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
        Rusherhack$220.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "\u0002eUpT\u0005\tjD??\u0007\u001di";
        objectArray[1] = ";\u001fdP!G0\u0010u\u001fLG0\ra";
        objectArray[2] = "\u0006\u001fA\u0007\u00073\r\u0010PHz+\u001e\u0017Y\u0001";
        objectArray[3] = "@cY-\n`\\y[q\u0010tLz\u0010`\u0014|J\u007fJ-\u0019eF?Kw\u0011y\\?Qa\u0012pLeM-(yNh[q1{_dJ";
        objectArray[4] = "!Wb\u0011;\u001c=M`M!\b-N+\\%\u0000+Kq\u0011(\u0019'\u000bpVg\u001e'KaP>G\u0019Lk[&\u001e\u0018L`H\u0001\b AiZ;+/V`";
        objectArray[5] = "F\u007f|$\u0001wZe~x\u001bcJf5i\u001fkLco$\u001aoYa5\u020b";
        objectArray[6] = "\u0017 8%Ii>\u0019$?K5$\r4<\u0000$ \u000529Zi%\u0001';\u0000\u0246w";
        objectArray[7] = "'7J#P0\u000e\u000eV9Rl\u0014\u001aF:\u0019}\u0010\u0012@?C0\u0015\u0016U=\u0019\u021fG";
        objectArray[8] = "p!CC\u0004s{.R\fe}p%VV";
        objectArray[9] = "Un\u0011mYx^t\u0000c?\u03bfn*\u0000mG*\u0004g\u000fnV\u0014";
        objectArray[10] = ">\u000e>\u001c\f>5\u0014/\u0012j\t]1\u001a>ji}\u00151\u0016\u0006bg\u0004?";
        objectArray[11] = "(\u001c\u0007S<\b#\u0006\u0016]Z=\u0013X\u0016S\"Zy\u0015\u0019P3";
        objectArray[12] = "Xw!FY)\\(.>L \u00024 y\\I_u NN.\u0014,1E2p\u0000'1UU7\rqv>\fw\n1&^\b(\u0005I";
        objectArray[13] = "\u0000\u0005\u0007kh3[\u001f\u001bs\fg:^\u0001ep ]\u0019\f37K\u0003\u0001\twg,D\f_0\f";
        objectArray[14] = "iS02X+bI!<>\u000b\u001fo\u001a\u000f>|*H?8Rw0Y1";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "CmZV7\u001c\u0012~OJ]\nx9BV!M\u001f~O\u0000f&AfJD6A\u0006k\u001c\u0003]";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$220.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$220.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$220.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$220.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$220.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$220.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$220.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$220.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$220.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$220.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$220.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$220.b(630420010753456L, 0L);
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
        Method method = Rusherhack$220.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$220.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$220.a(l, l2);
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
                clazz3 = Rusherhack$220.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$220.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$220.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$220.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$220.b(630420010753456L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$220.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$220.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$220.b(630420010753456L, 0L);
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
            if (c == 'i' || c == 'X' || c == 'p' || c == '\u00d6') {
                field = Rusherhack$220.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'i' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'X' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'p' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$220.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'A' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f8' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$220.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$220" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$220.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

