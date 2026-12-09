/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.io.PrintWriter;
import java.io.UnsupportedEncodingException;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.math.BigInteger;
import java.security.Key;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.impl.RusherhackImpl47;

public class RusherhackImpl29 {
    private static int k;
    private static String a;
    private static String j;
    private static MessageDigest b;
    private static ConcurrentHashMap c;
    private static ConcurrentHashMap d;
    private static final boolean e = false;
    private static String f;
    private static ConcurrentHashMap g;
    private static ConcurrentHashMap h;
    private static final String x = "";
    private static PrintWriter writer;
    private static final long i;
    private static final String[] l;
    private static final String[] m;
    private static final Map n;

    private static void a(ConcurrentHashMap concurrentHashMap) {
        long l = i ^ 0x38776720B052L;
        ConcurrentHashMap concurrentHashMap2 = concurrentHashMap;
        long unused0 = 0x407C02686313FD33L ^ l;
        RusherhackImpl29.a(concurrentHashMap2, "<enc:731ccdfc>");
        long unused1 = 0x670ED14695111566L ^ l;
        RusherhackImpl29.a(concurrentHashMap2, "<enc:734fcb45>");
        long unused2 = 0x253FC46E43EE9182L ^ l;
        RusherhackImpl29.a(concurrentHashMap2, "<enc:566c6b91>");
        long unused3 = 0x261F45AEFA29266AL ^ l;
        RusherhackImpl29.a(concurrentHashMap2, "<enc:5e0e97b6>");
        long unused4 = 0xA4F641B43A6F228L ^ l;
        RusherhackImpl29.a(concurrentHashMap2, "<enc:4b68d2a6>");
        long unused5 = 0x2E12A38CC2063CDBL ^ l;
        RusherhackImpl29.a(concurrentHashMap2, "<enc:46f03d6d>");
        long unused6 = 0x6FDA16F2A19D572FL ^ l;
        RusherhackImpl29.a(concurrentHashMap2, "<enc:7375e6c1>");
        long unused7 = 0x322F256F39056096L ^ l;
        RusherhackImpl29.a(concurrentHashMap2, "<enc:596c6c3e>");
        long unused8 = 0x5C3FA9D2C65E8E68L ^ l;
        RusherhackImpl29.a(concurrentHashMap2, "<enc:541c7857>");
        long unused9 = 0x18828A537C3535B7L ^ l;
        RusherhackImpl29.a(concurrentHashMap2, "<enc:13c02cec>");
        long unused10 = 0x5C4FA64E172FF29EL ^ l;
        RusherhackImpl29.a(concurrentHashMap2, "<enc:4fdf83bb>");
        long unused11 = 0x2AC71B7DEDE8008BL ^ l;
        RusherhackImpl29.a(concurrentHashMap2, "<enc:75e81be2>");
        long unused12 = 0x207CAA2E7B764B6CL ^ l;
        RusherhackImpl29.a(concurrentHashMap2, "<enc:42010bc8>");
        long unused13 = 0x198A396C4A1A830DL ^ l;
        RusherhackImpl29.a(concurrentHashMap2, "<enc:50b4e828>");
        long unused14 = 0x66800C6877B340F6L ^ l;
        RusherhackImpl29.a(concurrentHashMap2, "<enc:63c57bde>");
        long unused15 = 0x5D032460B5264025L ^ l;
        RusherhackImpl29.a(concurrentHashMap2, "<enc:56c75b4f>");
        long unused16 = 0x1F62098618751040L ^ l;
        RusherhackImpl29.a(concurrentHashMap2, "<enc:1cd25514>");
        long unused17 = 0x6E9852409F358F59L ^ l;
        RusherhackImpl29.a(concurrentHashMap2, "<enc:6bd01b0e>");
        long unused18 = 0x68ACC5DBD30A07D6L ^ l;
        RusherhackImpl29.a(concurrentHashMap2, "<enc:23038621>");
        long unused19 = 0x2A269B9F62B2C7DDL ^ l;
        RusherhackImpl29.a(concurrentHashMap2, "<enc:4ff2ac2d>");
        long unused20 = 0x719FE4CF462ED951L ^ l;
        RusherhackImpl29.a(concurrentHashMap2, "<enc:41862a32>");
        long unused21 = 0x5ED60246DA8B084FL ^ l;
        RusherhackImpl29.a(concurrentHashMap2, "<enc:2a654167>");
        long unused22 = 0x65CB64F0A4514CDL ^ l;
        RusherhackImpl29.a(concurrentHashMap2, "<enc:15e8e884>");
        long unused23 = 0x2673CDC6AAB8F716L ^ l;
        RusherhackImpl29.a(concurrentHashMap2, "<enc:4fa1bdd0>");
        long unused24 = 0x2F01763BFC694BFBL ^ l;
        RusherhackImpl29.a(concurrentHashMap2, "<enc:3f06c9ac>");
        long unused25 = 0x52443BB81BDBAF00L ^ l;
        RusherhackImpl29.a(concurrentHashMap2, "<enc:3fe8c952>");
        long unused26 = 0x4B501D0F3499E63AL ^ l;
        RusherhackImpl29.a(concurrentHashMap2, "<enc:6d16aae3>");
    }

    private static void b(ConcurrentHashMap concurrentHashMap) {
    }

    private static void c(ConcurrentHashMap concurrentHashMap) {
    }

    private static void d(ConcurrentHashMap concurrentHashMap) {
    }

    private static void e(ConcurrentHashMap concurrentHashMap) {
    }

    private static void f(ConcurrentHashMap concurrentHashMap) {
    }

    private static void g(ConcurrentHashMap concurrentHashMap) {
    }

    private static void h(ConcurrentHashMap concurrentHashMap) {
    }

    private static void i(ConcurrentHashMap concurrentHashMap) {
    }

    private static void j(ConcurrentHashMap concurrentHashMap) {
    }

    private static void k(ConcurrentHashMap concurrentHashMap) {
    }

    private static void a(ConcurrentHashMap concurrentHashMap, String string) {
        String string2;
        int n = string.length();
        int n2 = 0;
        do {
            char c = string.charAt(n2++);
            String string3 = string.substring(n2, n2 + c);
            n2 += string3.length();
            c = string.charAt(n2++);
            string2 = string.substring(n2, n2 + c);
            concurrentHashMap.put(new BigInteger(string2, 36), string3);
        } while ((n2 += string2.length()) < n);
    }

    public static String a(String string) {
        if (b == null) {
            return string;
        }
        try {
            String string2;
            boolean bl;
            int n = string.lastIndexOf("[") + 1;
            String string3 = string.substring(n);
            if (n > 0 && string3.length() == 1) {
                return string;
            }
            boolean bl2 = false;
            if (string3.charAt(0) == 'L' && string3.charAt(string3.length() - 1) == ';') {
                bl2 = true;
                string3 = string3.substring(1, string3.length() - 1);
            }
            boolean bl3 = bl = string3.indexOf(46) > -1;
            if (bl) {
                string3 = string3.replace('.', '/');
            }
            if ((string2 = RusherhackImpl29.b(string3 = string3 + f)) != null) {
                if (bl) {
                    string2 = string2.replace('/', '.');
                }
                StringBuilder stringBuilder = new StringBuilder();
                for (int i = 0; i < n; ++i) {
                    stringBuilder.append('[');
                }
                if (bl2) {
                    stringBuilder.append('L');
                }
                stringBuilder.append(string2);
                if (bl2) {
                    stringBuilder.append(';');
                }
                return stringBuilder.toString();
            }
            return string;
        }
        catch (Throwable throwable) {
            return string;
        }
    }

    public static String b(String string, Class clazz, Class[] classArray) {
        if (b == null || clazz == null) {
            return string;
        }
        try {
            Object object;
            String string2 = clazz.getName();
            String string3 = string2.replace('.', '/');
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(f);
            stringBuilder.append(string);
            stringBuilder.append(f);
            if (classArray != null && classArray.length > 0) {
                for (int i = 0; i < classArray.length; ++i) {
                    object = classArray[i];
                    stringBuilder.append(RusherhackImpl29.a((Class)object));
                    stringBuilder.append(f);
                }
            }
            String string4 = stringBuilder.toString();
            object = string3 + string4;
            String string5 = RusherhackImpl29.b((String)object);
            if (string5 != null) {
                return string5;
            }
            string5 = RusherhackImpl29.a(clazz, string4);
            if (string5 != null) {
                return string5;
            }
            return string;
        }
        catch (Throwable throwable) {
            return string;
        }
    }

    public static String c(Class clazz, String string) {
        if (b == null || clazz == null) {
            return string;
        }
        try {
            String string2 = clazz.getName();
            String string3 = string2.replace('.', '/');
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(f);
            stringBuilder.append(string);
            String string4 = stringBuilder.toString();
            String string5 = string3 + string4;
            String string6 = RusherhackImpl29.b(string5);
            if (string6 != null) {
                return string6;
            }
            string6 = RusherhackImpl29.a(clazz, string4);
            if (string6 != null) {
                return string6;
            }
            return string;
        }
        catch (Throwable throwable) {
            return string;
        }
    }

    private static String b(String string) {
        String string2 = (String)g.get(string);
        if (string2 == null && string2 != x) {
            b.reset();
            try {
                b.update(string.getBytes(j));
            }
            catch (UnsupportedEncodingException unsupportedEncodingException) {
                // empty catch block
            }
            byte[] byArray = b.digest();
            BigInteger bigInteger = new BigInteger(byArray);
            string2 = (String)c.get(bigInteger);
            if (string2 != null) {
                string2 = RusherhackImpl29.a(string, string2);
                g.put(string, string2);
            } else {
                g.put(string, x);
            }
        }
        if (string2 == x) {
            return null;
        }
        return string2;
    }

    private static String a(String string, String string2) {
        b.reset();
        byte[] byArray = null;
        try {
            byArray = (string + a).getBytes(j);
        }
        catch (UnsupportedEncodingException unsupportedEncodingException) {
            // empty catch block
        }
        b.update(byArray);
        byte[] byArray2 = b.digest();
        char[] cArray = string2.toCharArray();
        StringBuilder stringBuilder = new StringBuilder(cArray.length);
        for (int i = 0; i < cArray.length; ++i) {
            char c = cArray[i];
            byte by = i < byArray2.length - 1 ? byArray2[i] : byArray2[i % byArray2.length];
            stringBuilder.append((char)(c ^ (char)by));
        }
        String string3 = stringBuilder.toString();
        return string3;
    }

    private static String a(Class clazz, String string) {
        ArrayList arrayList = RusherhackImpl29.b(clazz);
        int n = arrayList.size();
        for (int i = 0; i < n; ++i) {
            String string2 = (String)arrayList.get(i);
            String string3 = string2 + string;
            String string4 = RusherhackImpl29.b(string3);
            if (string4 == null) continue;
            return string4;
        }
        return null;
    }

    private static String a(Class clazz) {
        if (d.containsKey(clazz)) {
            return (String)d.get(clazz);
        }
        return clazz.getName().replace('.', '/');
    }

    private static ArrayList b(Class clazz) {
        String string = clazz.getName();
        ArrayList arrayList = (ArrayList)h.get(string);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        RusherhackImpl29.b(clazz, arrayList2, concurrentHashMap);
        h.put(string, arrayList2);
        return arrayList2;
    }

    private static void b(Class clazz, ArrayList arrayList, ConcurrentHashMap concurrentHashMap) {
        Class clazz2 = clazz.getSuperclass();
        if (clazz2 != null && !concurrentHashMap.containsKey(clazz2)) {
            arrayList.add(RusherhackImpl29.c(clazz2));
            concurrentHashMap.put(clazz2, clazz2);
            RusherhackImpl29.b(clazz2, arrayList, concurrentHashMap);
        }
        Class<?>[] classArray = clazz.getInterfaces();
        for (int i = 0; i < classArray.length; ++i) {
            Class<?> clazz3 = classArray[i];
            if (concurrentHashMap.containsKey(clazz3)) continue;
            arrayList.add(RusherhackImpl29.c(clazz3));
            concurrentHashMap.put(clazz3, clazz3);
            RusherhackImpl29.b(clazz3, arrayList, concurrentHashMap);
        }
    }

    private static String c(Class clazz) {
        return clazz.getName().replace('.', '/');
    }

// [decompilation] body replaced: obfuscated control flow
    static {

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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1468;
        if (m[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().getId();
                objectArray = (Object[])RusherhackImpl29.n.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    RusherhackImpl29.n.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl29", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = RusherhackImpl29.l[n2].getBytes("ISO-8859-1");
            RusherhackImpl29.m[n2] = RusherhackImpl29.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return m[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = RusherhackImpl29.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl29" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RusherhackImpl29.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}

