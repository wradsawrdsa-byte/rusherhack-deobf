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
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$228
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ Rusherhack$228 PAYLOAD;
    public static final /* enum */ Rusherhack$228 ELYTRA;
    public static final /* enum */ Rusherhack$228 TEST;
    public static final /* enum */ Rusherhack$228 HAND;
    public static final /* enum */ Rusherhack$228 BREAK;
    public static final /* enum */ Rusherhack$228 USE;
    public static final /* enum */ Rusherhack$228 SWITCH;
    public static final /* enum */ Rusherhack$228 SWAP;
    public static final /* enum */ Rusherhack$228 BOAT;
    private static final /* synthetic */ Rusherhack$228[] field490;
    public static final /* enum */ Rusherhack$228 ARMOR;
    public static final /* enum */ Rusherhack$228 SPRINT;
    public static final /* enum */ Rusherhack$228 SIGN;
    private static final long a;
    private static final long[] b;
    private static final Integer[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;

    public static Rusherhack$228[] values() {
        long l = a ^ 0x78155529669DL;
        return (Rusherhack$228[])field490.clone();
    }

    public static Rusherhack$228 valueOf(String string) {
        long l = a ^ 0x2DC8660DC51BL;
        return (Rusherhack$228)((Object)Rusherhack$228.b("\u00cf", Rusherhack$228.class, (Object)string, (long)7683264567270094015L, (long)l));
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private Rusherhack$228() {
        int n2 = n;
        Rusherhack$228 enum_853368 = this;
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

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x358;
        if (c[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = b[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])d.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    d.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$228", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Rusherhack$228.c[n2] = n3;
        }
        return c[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = Rusherhack$228.a(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$228" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (f[n3] != null) {
            return n3;
        }
        Object object = e[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 21;
            case 1 -> 52;
            case 2 -> 35;
            case 3 -> 8;
            case 4 -> 37;
            case 5 -> 20;
            case 6 -> 42;
            case 7 -> 62;
            case 8 -> 6;
            case 9 -> 0;
            case 10 -> 10;
            case 11 -> 61;
            case 12 -> 29;
            case 13 -> 56;
            case 14 -> 13;
            case 15 -> 4;
            case 16 -> 22;
            case 17 -> 57;
            case 18 -> 47;
            case 19 -> 58;
            case 20 -> 17;
            case 21 -> 63;
            case 22 -> 32;
            case 23 -> 3;
            case 24 -> 60;
            case 25 -> 27;
            case 26 -> 45;
            case 27 -> 34;
            case 28 -> 2;
            case 29 -> 23;
            case 30 -> 5;
            case 31 -> 38;
            case 32 -> 19;
            case 33 -> 15;
            case 34 -> 25;
            case 35 -> 36;
            case 36 -> 24;
            case 37 -> 12;
            case 38 -> 33;
            case 39 -> 55;
            case 40 -> 59;
            case 41 -> 40;
            case 42 -> 30;
            case 43 -> 11;
            case 44 -> 54;
            case 45 -> 26;
            case 46 -> 44;
            case 47 -> 1;
            case 48 -> 28;
            case 49 -> 18;
            case 50 -> 48;
            case 51 -> 43;
            case 52 -> 50;
            case 53 -> 16;
            case 54 -> 46;
            case 55 -> 53;
            case 56 -> 51;
            case 57 -> 39;
            case 58 -> 7;
            case 59 -> 9;
            case 60 -> 41;
            case 61 -> 31;
            case 62 -> 49;
            default -> 14;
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
        Rusherhack$228.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] = "\u0011\u0012i\u0007_X\r\bk[EL\u001d\u000b JAD\u001b\u000ez\u0007D@\u000e\f [HC\u001a\u0005|\u0007\u0134";
        objectArray[1] = "$\u001d\",\u00010/\u00123c|(<\u0015:*";
        objectArray[2] = "/P\u0000(WD3J\u0002tMP#IIeIX%L\u0013(L\\0NI\u0295";
        objectArray[3] = "r\u0007\r6\\\u0005[>\u0011,^YA*\u0001/\u0015HE\"\u0007*O\u0005@&\u0012(\u0015\u02b8\u0012";
        objectArray[4] = "S\u001f62:\u0011O\u00054n \u0005_\u0006\u007f\u007f'\u0016YC$h!\bOC\u0005u%\u0001N";
        objectArray[5] = "\u0003'\"\u001a\u00064\b(3Um6\u001c+";
        objectArray[6] = "F0\f99\rM?\u001dvT\rM\"\t";
        objectArray[7] = "5c\t\nt \u001cZ\u0015\u0010v|\u0006N\u0005\u0013=m\u0002F\u0003\u0016g \u0007B\u0016\u0014=\u029dU";
        objectArray[8] = "C\r\u001cCH>H\u0002\r\f)0C\t\tV";
        objectArray[9] = "H@V\ts$C\u0005Ql\u04e8\u001dA@T\u0017dfI\u001cK\u001e\r$@\u0005R\u0005v,\u001c\u001a[l";
        objectArray[10] = "@ih\u00149!\u00191(HS\b>BOyj \u0002fy\u001a3xB:";
        objectArray[11] = "GI]\f\u0006;\u001e\u0011\u001dPl\u0486~\u0017Y_Qh\fDL\u001aTX";
        objectArray[12] = ";K0w:\u0010b\u0013p+P9Xd\u0002YPJ`R&p3\u00138\u0012z";
        objectArray[13] = "x\u0001|-)#!Y<qC\u001b\u001e\"[\u000b\u0003@x\u0001|-)#!Y<q";
        objectArray[14] = "\u0011D\"\u00044,H\u001cbX^\u0013e}\u0005ig-SK3\n>u\u0013\u0017";
        objectArray[15] = "b\u0003\u007f\u0011\u0017~;[?M}F\u001a.B|D\u007f \fn\u001f\u001d'`P";
        objectArray[16] = "O\u007fc\u001a9\"\u0016'#FS\u043fv!gInq\u0004rr\fk";
        objectArray[17] = "\fm\u0005tJ\u0014U5E( 7|I2\u0019\u0019\u0015Nb\u0014z@M\u000e>";
        objectArray[18] = "wFzI$j.\u001e:\u0015N@\u0014aF~N0,_lN-it\u001f0";
        objectArray[19] = "+`L\u0002YIr8\f^3r[Ss(zf\u0012;U\u0014^@qb\rT\u0002";
        objectArray[20] = "\u0010kD?Y&Uw\u0002-:fBnA8}v+6D6SaYmP,D\u0018\u00122A.Sc\u001an^':#JrV6\u0004fV4DU";
        objectArray[21] = ":(o7_\u0007cp/k5?[\u0010U\u001cid:(o7_\u0007cp/k";
        objectArray[22] = "\u0003{\b?S\u0010Z#Hc9>~H/\bps\u0003{\b?S\u0010Z#Hc";
        objectArray[23] = "v4\\\u001fo2/l\u001cC\u0005\f\u0014\u001b'Kg*\"<D\u0012?j~";
        objectArray[24] = "\n\u001dG\u00078\u001b\f\u001dS\u0016@F0_\u0005\u0017;\u0003KWY\b2j\t^@\u0011)\u0011\u0001\u0002_\u0018@";
        Object[] objectArray2 = objectArray;
        objectArray[25] = "pbQx~`):\u0011$\u0014X\u0016Ir\u0015-a2m@vt9r1";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$228.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$228.e[n] = clazz = Class.forName(f[n]);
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
        Field field = Rusherhack$228.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$228.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$228.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$228.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$228.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$228.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$228.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$228.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$228.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$228.b(608714684577884L, 0L);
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
        Method method = Rusherhack$228.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$228.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$228.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = f[n];
                int n3 = string2.indexOf(8);
                clazz3 = Rusherhack$228.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$228.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$228.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$228.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$228.b(608714684577884L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$228.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$228.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$228.b(608714684577884L, 0L);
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
            if (c == '\u00f5' || c == '\u00ea' || c == 'Z' || c == '\u00a2') {
                field = Rusherhack$228.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f5' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ea' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'Z' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$228.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'o' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00cf' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$228.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$228" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$228.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle1() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$228.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}

