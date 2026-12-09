/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.codec.binary.Base64
 */
package org.rusherhack.client;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.security.MessageDigest;
import java.security.spec.KeySpec;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.DESedeKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.apache.commons.codec.binary.Base64;
import org.rusherhack.client.GlobalsImpl11;
import org.rusherhack.client.impl.RusherhackImpl25;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class RusherhackImpl45 {
    private static Cipher field553;
    private static KeySpec field522;
    public static final String field513;
    private static final String field71;
    private static final String field21;
    private static byte[] field570;
    private static final String field376;
    private static SecretKey decrypt5;
    private static SecretKeyFactory field568;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;
    private static final Object[] h;
    private static final String[] i;

    public static String string131(String string) {
        long l = a ^ 0x5180170AC124L;
        long unused0 = 0x3DB583B77E3EB169L ^ l;
        MessageDigest messageDigest = MessageDigest.getInstance(RusherhackImpl25.field83("<enc:549d1a11>"));
        RusherhackImpl45.c("v", (Object)messageDigest, (Object)string.getBytes(StandardCharsets.ISO_8859_1), (int)(3 ^ 3), (int)string.length(), (long)2653004217417388873L, (long)l);
        return RusherhackImpl45.c("\u00d9", (Object)messageDigest.digest(), (long)2653776683201812981L, (long)l);
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    public static String string114(byte[] byArray) {
        int n;
        long l = a ^ 0x1494966C95BBL;
        byte[] byArray2 = byArray;
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = GlobalsImpl11.invoke132();
        byte[] byArray3 = byArray2;
        int n3 = byArray2.length;
        int n4 = n = 2 & 5;
        while (n4 < n3) {
            int n5 = byArray3[n];
            int n6 = n5 >>> 2 & 15;
            int n7 = 3 >> 2;
            block1: while (true) {
                int n8;
                if (n6 <= 9) {
                    n8 = n5;
                    stringBuilder.append((char)(48 + n6));
                } else {
                    stringBuilder.append((char)(97 + (n6 - 10)));
                    n8 = n5;
                }
                do {
                    n6 = n8 & 15;
                    int n9 = n7++;
                    if (n9 < 5 >> 2) continue block1;
                    n8 = ++n;
                } while (n2 != 0);
                break;
            }
        }
        return stringBuilder.toString();
    }

    public static String Y(String string) {
        long l = a ^ 0x25CE2D71B4CFL;
        String string2 = string;
        string = null;
        try {
            field553.init(2, decrypt5);
            byte[] byArray = Base64.decodeBase64((String)string2);
            CallSite callSite = RusherhackImpl45.c("v", (Object)field553, (Object)byArray, (long)5854158339614398320L, (long)l);
            string = new String((byte[])callSite);
            return string;
        }
        catch (Exception exception) {
            return string;
        }
    }

    public static String method48(String string) {
        long l = a ^ 0x5B287C01E936L;
        String string2 = string;
        string = null;
        try {
            field553.init(3 >> 1, decrypt5);
            long unused0 = 0x5F95F0C8C1C5D87AL ^ l;
            byte[] byArray = string2.getBytes("UTF8");
            CallSite callSite = RusherhackImpl45.c("v", (Object)field553, (Object)byArray, (long)920804807775292041L, (long)l);
            string = new String((byte[])RusherhackImpl45.c("\u00d9", (Object)callSite, (long)919769440775967099L, (long)l));
            return string;
        }
        catch (Exception exception) {
            return string;
        }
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

    private static String a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7000;
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])d.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    d.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/RusherhackImpl45", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = b[n2].getBytes("ISO-8859-1");
            RusherhackImpl45.c[n2] = RusherhackImpl45.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = RusherhackImpl45.a(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/RusherhackImpl45" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3897;
        if (f[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = e[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])g.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    g.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/RusherhackImpl45", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            RusherhackImpl45.f[n2] = n3;
        }
        return f[n2];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = RusherhackImpl45.b(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/RusherhackImpl45" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (i[n3] != null) {
            return n3;
        }
        Object object = h[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 57;
            case 1 -> 35;
            case 2 -> 62;
            case 3 -> 38;
            case 4 -> 8;
            case 5 -> 46;
            case 6 -> 12;
            case 7 -> 34;
            case 8 -> 40;
            case 9 -> 27;
            case 10 -> 21;
            case 11 -> 11;
            case 12 -> 10;
            case 13 -> 47;
            case 14 -> 59;
            case 15 -> 24;
            case 16 -> 16;
            case 17 -> 28;
            case 18 -> 19;
            case 19 -> 13;
            case 20 -> 26;
            case 21 -> 15;
            case 22 -> 1;
            case 23 -> 4;
            case 24 -> 58;
            case 25 -> 54;
            case 26 -> 0;
            case 27 -> 17;
            case 28 -> 56;
            case 29 -> 14;
            case 30 -> 30;
            case 31 -> 61;
            case 32 -> 3;
            case 33 -> 9;
            case 34 -> 63;
            case 35 -> 39;
            case 36 -> 6;
            case 37 -> 44;
            case 38 -> 29;
            case 39 -> 55;
            case 40 -> 20;
            case 41 -> 32;
            case 42 -> 53;
            case 43 -> 41;
            case 44 -> 25;
            case 45 -> 60;
            case 46 -> 22;
            case 47 -> 51;
            case 48 -> 7;
            case 49 -> 31;
            case 50 -> 18;
            case 51 -> 43;
            case 52 -> 48;
            case 53 -> 49;
            case 54 -> 33;
            case 55 -> 5;
            case 56 -> 2;
            case 57 -> 45;
            case 58 -> 37;
            case 59 -> 23;
            case 60 -> 42;
            case 61 -> 52;
            case 62 -> 50;
            default -> 36;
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
        RusherhackImpl45.i[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = h;
        h[0] = "\u001bHI`\u0019/\u0015YF+V<\u001bWC!\u0016,ZYA*\u001d<ZXG \u0019-\r\u0014l/\u000b:B\u000e";
        objectArray[1] = "\u001d\u0004^h^H\u0016\u000bO'#P\u0005\fFn";
        objectArray[2] = ",z";
        objectArray[3] = "^9;Kw?B#9\u0017m+R r\u0006i#T%(K\u024f";
        objectArray[4] = "\\\u0006eSVFU\u0015jBZ\u0007\u0018$zBF\rD";
        objectArray[5] = Integer.TYPE;
        RusherhackImpl45.i[5] = "java/lang/Integer";
        objectArray[6] = "9\u0000@\n`C6\u0002C\u0019'D*O}\u000e7";
        objectArray[7] = Void.TYPE;
        RusherhackImpl45.i[7] = "java/lang/Void";
        objectArray[8] = "R:}y\bn[)rh\u0004/\u0016\bn{\u0002%L\u0010na";
        objectArray[9] = "\u001c\u0013";
        objectArray[10] = "R.";
        objectArray[11] = "\fJ";
        objectArray[12] = "_a";
        objectArray[13] = ",\u0017";
        objectArray[14] = "@k-*\u0003\u001eIx\";\u000f_\u0004Y>(\tU^A>2=QI~49\u0002";
        objectArray[15] = "),@kp`&.Cx7g:cEz;pm\u0006Ss\rc&.";
        objectArray[16] = " \\";
        objectArray[17] = "\u001fgNdie\u0010eMw.b\f(u`4e\u0014a]A.q\u0010uL";
        objectArray[18] = "!z";
        objectArray[19] = "a\u0015";
        objectArray[20] = "INp\n\nxJ@(\bLwQ\\c\u001f\nEWNh\u000fEdGln\nVeF[u";
        objectArray[21] = "2gUy%-1i\r{c\"*uFl%\u00000gQkn7";
        objectArray[22] = "=\u0000";
        objectArray[23] = "_\u000e\u0006Jv\rC\u0014\u0004\u0016l\u0019S\u0017O\u0007h\u0011U\u0012\u0015Jm\u0015@\u0010O\u0118";
        objectArray[24] = "6T";
        objectArray[25] = "jN\u0013\u0007S\\vT\u0011[IHfWZJM@`R\u0000\u0007\u0467";
        objectArray[26] = "40\u0010\u0000\u0010H??\u0001OmP,8\b\u0006|Q7=\u0002\u0004L";
        objectArray[27] = Character.TYPE;
        RusherhackImpl45.i[27] = "java/lang/Character";
        objectArray[28] = "5ZC?\u000en>URpo`5^V*";
        objectArray[29] = "(\u0017\"\n;]qV\u007f\u0010\u0003\u04c3\u0012Es\t`Q`V(\u001b{";
        objectArray[30] = "\u0018U}\u0011\u000b\u001a\u0012\u0005yHi\u0522x\u000f<K\u0013[A\n#\u0017\u0018d";
        objectArray[31] = "EM/u\u000b;M\u0019#\u001c\u0000.\u001fA1q&*\u000fKc lzEO`f\u0003sJEg\u001c\u0003>\u000eT$|P!\u0014\u001a]";
        objectArray[32] = "(a\u000f\u00153d;:\u001d\u000ePy,7\u001b\f9j,\n\u001b\u001d*{=Q\u001f\u000e!\u007fxi\u0017\u0017=.Al\u0011M-&3-G\u001c!\u0016";
        objectArray[33] = "\u001ec\u0011tg*\n,\u0014/\u001d$\u0015}\u0013haH\u001bo\u0004ad(Hp\u001e/\u001d";
        objectArray[34] = "I\nATNw\u0010K\u001cNv\u04a3sXX_\u001f!KPACN";
        objectArray[35] = "5/0]uI8/=\u0019\u001c\u00053O'Z}\u001f;\u0014b\u0011uD.{k\u001e\u007fCT";
        objectArray[36] = "Y\u00066UD2MI3\u000e>-K\u001b0NSP\\\n#@G0\u000f\u00159\u000e>kMK#\r\u0007nR\u0017(2\u0005.\u000f\rf\u000b\u00001S\u0006Y\u000f\u0004)]L7\u000fDjCw";
        objectArray[37] = "\u007fq%+qY&0x1I\u04c5E%9+;O%v&1u";
        objectArray[38] = "\u0004e\b~tD]$UdL\u04fd>d\u0019g)ZAo\u000e>r";
        objectArray[39] = "K\u0015U\u000bf\u000fCAYbl\u0011\u0011\u0019K\u000fK\u001e\u0001\u0013\u0019^\u0001\u0018\u0007\u0004U\u001baK\u0018\u001e\u001bbn\n\u0000\f^\u0002=\u0015\u001aB'";
        objectArray[40] = " #\u0010Z\u0016_ 5\u001b^+$\u0016\u000f#W\u001bX|\u001fMgF\u0018|v\u0019^T\t*+";
        objectArray[41] = "MT\t4\u0019\u001aD[\u00033c\u001a\u0019\u0019*x\u001f\u0018\u000fe\rtRK\u0019\\\u001fe\u0004\u0016t\n\u001ds\u0011\f\u0014Y\u0002i_u";
        objectArray[42] = "F-\u0002K\u0005\u0011Rb\u0007\u0010\u007f\u001cA ,J\u0004\u000fE:\u0006A\u007fJ\u001d5PV\u0010C\u0012?W,\u0015\u0002C;\u0017N\u0001MF`m";
        objectArray[43] = "\u0012QUd}\u001b\u0019F\f?\f\u0005N@J\u00017\u001a\u0014[\t82\u0005HP6=c\u001c\u0015FUs7\u0016B!\u000b;u\n\u0013O\u000b{6\u0014(";
        objectArray[44] = "ZvD\u001dNrSyN\u001a4y\u000e!B\\T\u001dX9\u0011Z\u000b$]&MQ4";
        objectArray[45] = "\\N\u001bD(\u0019WYB\u001fY\t\u000bB9G\"\u001a\u000fX\u0013LY_WWE[6VX]B!c\u0016\u0005[\t^h\u0001\\\u0000x";
        objectArray[46] = "\u0007\t+<Y\u0010\n\t&x0I\u001eJ-'\\ \u0004\u000f#/MGZQ)!0A]Y=(\u0000L]TyA";
        objectArray[47] = "W\u007fzoZe\u000e>'ub\u0243my|.\u001f:\u001f8*\u007f\u0013";
        objectArray[48] = "y6r\u001c!\u0012h2(]\u0019\u0159\u0016m}\u0004$\nydr\u000e#p/e%Pc\u001f&j/W\u0019";
        objectArray[49] = "8K\"Snva\n\u007fIV\u0449\u0002\u001f>S$`bL!Ij\u0019;A*\u0014,v2N \u0013V";
        objectArray[50] = "n\r\u0000\r\u0000_}V\u0012\u0016cBjA8\b\u0018Qn[\u0012\u0003c\u00146TD\u0014\f\u001d9^Cn\n\u001d~^\u001a\u001c\u0019FlEy";
        objectArray[51] = "^xB%15WwH\"K5\n5ai77\u001cI\u0012)\"g\u001d&\u001b&(`g&Vb9#\u0007uIxwZ";
        Object[] objectArray2 = objectArray;
        objectArray[52] = "vYf/\u001fj}N?tny+gd,\u0007qLFx0\u001cl,\u0015g*R\u0015#T\u007f8\u0017upKevn";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RusherhackImpl45.a(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                RusherhackImpl45.h[n] = clazz = Class.forName(i[n]);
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
        Field field = RusherhackImpl45.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RusherhackImpl45.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = RusherhackImpl45.a(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = RusherhackImpl45.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RusherhackImpl45.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RusherhackImpl45.a(clazz3, string2, clazz2)) != null) {
                    RusherhackImpl45.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RusherhackImpl45.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RusherhackImpl45.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RusherhackImpl45.b(2022364407289229L, 0L);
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
        Method method = RusherhackImpl45.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RusherhackImpl45.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = RusherhackImpl45.a(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = i[n];
                int n3 = string2.indexOf(8);
                clazz3 = RusherhackImpl45.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RusherhackImpl45.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RusherhackImpl45.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        RusherhackImpl45.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RusherhackImpl45.b(2022364407289229L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RusherhackImpl45.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RusherhackImpl45.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RusherhackImpl45.b(2022364407289229L, 0L);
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
            if (c == 't' || c == '\u00df' || c == 'c' || c == '\u00ca') {
                field = RusherhackImpl45.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 't' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00df' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'c' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RusherhackImpl45.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'v' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d9' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = RusherhackImpl45.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/RusherhackImpl45" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RusherhackImpl45.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(RusherhackImpl45.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle2() {
        try {
            return MethodHandles.lookup().findStatic(RusherhackImpl45.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T c(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}

