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

public final class Rusherhack$250
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$250 CUSTOM;
    public static final /* enum */ Rusherhack$250 TWELVE;
    public static final /* enum */ Rusherhack$250 TWENTY_FOUR;
    private static final /* synthetic */ Rusherhack$250[] string107;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public static Rusherhack$250 valueOf(String string) {
        long l = a ^ 0x7E7D7AC2006AL;
        return (Rusherhack$250)((Object)Rusherhack$250.a("\u00f5", Rusherhack$250.class, (Object)string, (long)6314635700264615270L, (long)l));
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(1892006643151959419L, -3031994124481973726L, MethodHandles.lookup().lookupClass()).a(200511959925660L);
        long l = a ^ 0x4B753973BFFL;
        b = new Object[17];
        c = new String[17];
        Rusherhack$250.a();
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
        String[] stringArray = new String[3];
        int n = 0;
        String string = "\u00c3\u00d1L`\u00a3e\u00ff!\u0010\u00e8K\u00915\u0081\u00f8\u00aeG\u00c6\u00b15\u00f6sWBe\b\u00fb\u00a9\u00cb1\u00dd\u00d0\u00ebQ";
        int n2 = "\u00c3\u00d1L`\u00a3e\u00ff!\u0010\u00e8K\u00915\u0081\u00f8\u00aeG\u00c6\u00b15\u00f6sWBe\b\u00fb\u00a9\u00cb1\u00dd\u00d0\u00ebQ".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$250.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                TWELVE = new Rusherhack$250();
                TWENTY_FOUR = new Rusherhack$250();
                CUSTOM = new Rusherhack$250();
                string107 = Rusherhack$250.field310();
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    private Rusherhack$250() {
        int n2 = n;
        Rusherhack$250 enum_A150BB = this;
    }

    private static /* synthetic */ Rusherhack$250[] field310() {
        long l = a ^ 0x5EDA8A123FDEL;
        Rusherhack$250[] enum_A150BBArray = new Rusherhack$250[3];
        enum_A150BBArray[3 >> 2] = TWELVE;
        enum_A150BBArray[5 >> 2] = TWENTY_FOUR;
        enum_A150BBArray[2] = CUSTOM;
        return enum_A150BBArray;
    }

    public static Rusherhack$250[] values() {
        long l = a ^ 0xF7D9E34308EL;
        return (Rusherhack$250[])string107.clone();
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
            case 0 -> 17;
            case 1 -> 33;
            case 2 -> 29;
            case 3 -> 5;
            case 4 -> 14;
            case 5 -> 23;
            case 6 -> 10;
            case 7 -> 49;
            case 8 -> 34;
            case 9 -> 54;
            case 10 -> 36;
            case 11 -> 39;
            case 12 -> 28;
            case 13 -> 55;
            case 14 -> 38;
            case 15 -> 15;
            case 16 -> 31;
            case 17 -> 27;
            case 18 -> 57;
            case 19 -> 47;
            case 20 -> 41;
            case 21 -> 35;
            case 22 -> 40;
            case 23 -> 16;
            case 24 -> 0;
            case 25 -> 19;
            case 26 -> 43;
            case 27 -> 13;
            case 28 -> 58;
            case 29 -> 60;
            case 30 -> 18;
            case 31 -> 11;
            case 32 -> 6;
            case 33 -> 62;
            case 34 -> 20;
            case 35 -> 37;
            case 36 -> 42;
            case 37 -> 8;
            case 38 -> 9;
            case 39 -> 53;
            case 40 -> 25;
            case 41 -> 51;
            case 42 -> 32;
            case 43 -> 26;
            case 44 -> 61;
            case 45 -> 2;
            case 46 -> 52;
            case 47 -> 22;
            case 48 -> 56;
            case 49 -> 45;
            case 50 -> 3;
            case 51 -> 30;
            case 52 -> 12;
            case 53 -> 48;
            case 54 -> 44;
            case 55 -> 4;
            case 56 -> 59;
            case 57 -> 24;
            case 58 -> 7;
            case 59 -> 63;
            case 60 -> 46;
            case 61 -> 1;
            case 62 -> 50;
            default -> 21;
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
        Rusherhack$250.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "\u0016\u001df+sx\n\u0007dwil\u001a\u0004/fmd\u001c\u0001u+h`\t\u0003/\u04b7";
        objectArray[1] = "1'_\u0002\u0007@\u0018\u001eC\u0018\u0005\u001c\u0002\nS\u001bN\r\u0006\u0002U\u001e\u0014@\u0003\u0006@\u001cN\u04dcQ";
        objectArray[2] = "4\u001eM\u001f\u000e \u001d'Q\u0005\f|\u00073A\u0006Gm\u0003;G\u0003\u001d \u0006?R\u0001G\u04bcT";
        objectArray[3] = "6\u00026D`H*\u00184\u0018z\\:\u001b\u007f\t}O<^$\u001e{Q*^\u0007\u000f`N0\u001f?";
        objectArray[4] = "\u0013\u0019qK}v\u0018\u0016`\u0004\u0000n\u000b\u0011iM";
        objectArray[5] = "f\u000bD(uiz\u0011Fto}j\u0012\rekul\u0017W(fl`WEcfh|\u000bF(dsd\u0014Bhc2h\u000bD(Wph\u0000FtUyo\u001cQci\u007fl";
        objectArray[6] = "oIJ-%TdF[bNVpE";
        objectArray[7] = "\u001c\u0018\u007f^\u001f\u0019\u0017\u0017n\u0011r\u0019\u0017\nz";
        objectArray[8] = "BPzh\u0001`I_k'`nBTo}";
        objectArray[9] = "f-W\u001f*.`\u007f)x\rR\u001e\u001fd$ns$zQ\u0015h!";
        objectArray[10] = "g5A\u0005$kag?\u0404\\c53]Z&525@";
        objectArray[11] = ")I\u0007/U5/\u001byHrISy(CcCH\u007fy(Az.]H.\u0013";
        objectArray[12] = "\u001cnv\u0000=I]~*EOOIq5\u0010\b_ (p\u0003qTF)(Fr1\u001b$\"\u0011,K^.y\u0011O\r[+5\u000f7LKwp}";
        objectArray[13] = "\"yi>`x$+\u0017\u029e\u0018pp\u007fuab&wyh\u0005";
        objectArray[14] = "\u0015lV.\u001bDE`S)c\u0004/k\b>\u000fKU.\u0002e\u000f(\u0014aS8\u0000RQk\b8c";
        objectArray[15] = "A\u001dk%}yGO\u0015UX\u0013!6P\u001e9$\u0003Jm/?v";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "\u0018k\u001c\u000e\u0003O],A\u0015=\u0019#.\u0016\rQVYk\u001cVQ5\u0018$M\u000b^O].\u0016\u000b=";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$250.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$250.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$250.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$250.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$250.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$250.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$250.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$250.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$250.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$250.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$250.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$250.b(591072103554198L, 0L);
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
        Method method = Rusherhack$250.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$250.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$250.a(l, l2);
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
                clazz3 = Rusherhack$250.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$250.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$250.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$250.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$250.b(591072103554198L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$250.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$250.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$250.b(591072103554198L, 0L);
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
            if (c == '\u00e4' || c == 'b' || c == '\u00a5' || c == '\u00e5') {
                field = Rusherhack$250.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e4' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'b' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00a5' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$250.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'P' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$250.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$250" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$250.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

