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
import net.minecraft.class_151;
import net.minecraft.class_746;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.ElytraFly;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$33 {
    private long field267;
    private int field127;
    private float invoke11;
    private int field543;
    private int field454;
    private float invoke30;
    private boolean string83;
    public final /* synthetic */ ElytraFly field89;
    private static final long a = RusherhackImpl47.a(-6263437056319018209L, 2954514137439532348L, MethodHandles.lookup().lookupClass()).a(249357511427723L);
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;
    private static final long[] h;
    private static final Long[] i;
    private static final Map j;
    private static final Object[] k;
    private static final String[] l;

// [decompilation] body replaced: obfuscated control flow
    public void field199(class_746 var1_1) {

    }
    public Rusherhack$33(ElytraFly object) {
        long l = a ^ 0x50A89C83A573L;
        Rusherhack$33 c_391545 = object2;
        Object object2 = object;
        Object object3 = object = c_391545;
        Object object4 = object;
        ((Rusherhack$33)object).field89 = object2;
        object();
        ((Rusherhack$33)object).string83 = 3 >> 2;
        ((Rusherhack$33)object).field454 = 5 >> 3;
        ((Rusherhack$33)object4).field127 = ((Rusherhack$33)object).field454;
        ((Rusherhack$33)object4).field543 = 2 & 5;
        ((Rusherhack$33)object3).invoke11 = 0.0f;
        ((Rusherhack$33)object3).invoke30 = 0.0f;
        ((Rusherhack$33)object3).field267 = System.currentTimeMillis();
    }

    public void field439(boolean bl) {
        Rusherhack$33 c_391545;
        long l = a ^ 0x77377BF9DE92L;
        boolean bl2 = bl;
        Rusherhack$33 c_3915452 = c_391545 = this;
        Rusherhack$33 c_3915453 = c_391545;
        c_3915453.string83 = (5 >> 3) != 0;
        c_3915452.field543 = 3 & 4;
        c_3915453.field127 = c_3915452.field543;
        c_3915452.field454 = c_3915452.field543;
        Rusherhack$33 c_3915454 = c_391545;
        c_3915454.invoke30 = 0.0f;
        c_3915454.invoke11 = 0.0f;
        c_391545.field267 = System.currentTimeMillis();
    }

    public float field139() {
        long l = a ^ 0x32DB1BA2CF96L;
        return this.invoke11;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        k = new Object[82];
        l = new String[82];
        Rusherhack$33.a();
        d = new HashMap(13);
        long l = a ^ 0x12CF5FDFD3D2L;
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
        String string = "\u00f7b\u00988\fn\u0088\u00edcc:Z\u00ce>\u00bc\u00f1F\u00be|j\u00b0\u00dbLq \u008f\u00f2\u00e8\u00f0\u00a5M\u00c0F\u0097\u00b6v=\u00d5\u00cca\u00a6n\u00fa?j/yI\u00d4Q\u000e\u00e3\u00ae\u00b8?\u00e7\u001a\u0018VYl\u00eaWsuB\u00fb\u00d8C0\u00ab\u0019\u00a8\u00a4\u00d9\u00c5\u00acy\u00a91\u00c2\u0083";
        int n2 = "\u00f7b\u00988\fn\u0088\u00edcc:Z\u00ce>\u00bc\u00f1F\u00be|j\u00b0\u00dbLq \u008f\u00f2\u00e8\u00f0\u00a5M\u00c0F\u0097\u00b6v=\u00d5\u00cca\u00a6n\u00fa?j/yI\u00d4Q\u000e\u00e3\u00ae\u00b8?\u00e7\u001a\u0018VYl\u00eaWsuB\u00fb\u00d8C0\u00ab\u0019\u00a8\u00a4\u00d9\u00c5\u00acy\u00a91\u00c2\u0083".length();
        int n3 = 24;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$33.a(byArray3).intern();
            if ((n4 += n3) >= n2) break;
            n3 = string.charAt(n4);
        }
        b = stringArray;
        c = new String[3];
        g = new HashMap(13);
        Cipher cipher2 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance("DES");
        byte[] byArray4 = new byte[8];
        byte[] byArray5 = byArray4;
        byArray4[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray5 = byArray5;
            byArray5[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher2.init(2, (Key)secretKeyFactory2.generateSecret(new DESKeySpec(byArray5)), new IvParameterSpec(new byte[8]));
        long[] lArray = new long[2];
        int n6 = 0;
        String string2 = "\u00c0FyW\u009a)y,x\u00f7\u0015a\u0093\u00c5Nq";
        int n7 = "\u00c0FyW\u009a)y,x\u00f7\u0015a\u0093\u00c5Nq".length();
        int n8 = 0;
        do {
            byte[] byArray6 = string2.substring(n8, n8 += 8).getBytes("ISO-8859-1");
            int n9 = n6++;
            long l2 = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[2] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
            byte[] byArray7 = cipher2.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
            lArray[n9] = ((long)byArray7[0] & 0xFFL) << 56 | ((long)byArray7[1] & 0xFFL) << 48 | ((long)byArray7[2] & 0xFFL) << 40 | ((long)byArray7[3] & 0xFFL) << 32 | ((long)byArray7[4] & 0xFFL) << 24 | ((long)byArray7[5] & 0xFFL) << 16 | ((long)byArray7[6] & 0xFFL) << 8 | (long)byArray7[7] & 0xFFL;
        } while (n8 < n7);
        e = lArray;
        f = new Integer[2];
        j = new HashMap(13);
        Cipher cipher3 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory3 = SecretKeyFactory.getInstance("DES");
        byte[] byArray8 = new byte[8];
        byte[] byArray9 = byArray8;
        byArray8[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray9 = byArray9;
            byArray9[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher3.init(2, (Key)secretKeyFactory3.generateSecret(new DESKeySpec(byArray9)), new IvParameterSpec(new byte[8]));
        long[] lArray2 = new long[2];
        int n10 = 0;
        String string3 = "\u00d2Ri\u00d7,\u00b8\u009c\u0091\u0005\u00ed\u0099\u00a5\u00c0]\u00bd\u00ea";
        int n11 = "\u00d2Ri\u00d7,\u00b8\u009c\u0091\u0005\u00ed\u0099\u00a5\u00c0]\u00bd\u00ea".length();
        int n12 = 0;
        do {
            byte[] byArray10 = string3.substring(n12, n12 += 8).getBytes("ISO-8859-1");
            int n13 = n10++;
            long l3 = ((long)byArray10[0] & 0xFFL) << 56 | ((long)byArray10[1] & 0xFFL) << 48 | ((long)byArray10[2] & 0xFFL) << 40 | ((long)byArray10[3] & 0xFFL) << 32 | ((long)byArray10[4] & 0xFFL) << 24 | ((long)byArray10[5] & 0xFFL) << 16 | ((long)byArray10[6] & 0xFFL) << 8 | (long)byArray10[7] & 0xFFL;
            byte[] byArray11 = cipher3.doFinal(new byte[]{(byte)(l3 >>> 56), (byte)(l3 >>> 48), (byte)(l3 >>> 40), (byte)(l3 >>> 32), (byte)(l3 >>> 24), (byte)(l3 >>> 16), (byte)(l3 >>> 8), (byte)l3});
            lArray2[n13] = ((long)byArray11[0] & 0xFFL) << 56 | ((long)byArray11[1] & 0xFFL) << 48 | ((long)byArray11[2] & 0xFFL) << 40 | ((long)byArray11[3] & 0xFFL) << 32 | ((long)byArray11[4] & 0xFFL) << 24 | ((long)byArray11[5] & 0xFFL) << 16 | ((long)byArray11[6] & 0xFFL) << 8 | (long)byArray11[7] & 0xFFL;
        } while (n12 < n11);
        h = lArray2;
        i = new Long[2];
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

    private static String a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4CD9;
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
                throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$33", exception);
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
            Rusherhack$33.c[n2] = Rusherhack$33.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Rusherhack$33.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$33" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x19D8;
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
                throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$33", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Rusherhack$33.f[n2] = n3;
        }
        return f[n2];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = Rusherhack$33.b(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$33" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static long c(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3790;
        if (i[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = h[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])j.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    j.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$33", exception);
            }
            long l4 = ((long)byArray[0] & 0xFFL) << 56 | ((long)byArray[1] & 0xFFL) << 48 | ((long)byArray[2] & 0xFFL) << 40 | ((long)byArray[3] & 0xFFL) << 32 | ((long)byArray[4] & 0xFFL) << 24 | ((long)byArray[5] & 0xFFL) << 16 | ((long)byArray[6] & 0xFFL) << 8 | (long)byArray[7] & 0xFFL;
            Rusherhack$33.i[n2] = l4;
        }
        return i[n2];
    }

    private static long c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = Rusherhack$33.c(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Long.TYPE, l2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return l2;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$33" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (Rusherhack$33.l[n3] != null) {
            return n3;
        }
        Object object = k[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 58;
            case 1 -> 22;
            case 2 -> 18;
            case 3 -> 17;
            case 4 -> 52;
            case 5 -> 10;
            case 6 -> 42;
            case 7 -> 0;
            case 8 -> 56;
            case 9 -> 62;
            case 10 -> 60;
            case 11 -> 11;
            case 12 -> 2;
            case 13 -> 47;
            case 14 -> 37;
            case 15 -> 1;
            case 16 -> 5;
            case 17 -> 4;
            case 18 -> 54;
            case 19 -> 32;
            case 20 -> 38;
            case 21 -> 43;
            case 22 -> 16;
            case 23 -> 23;
            case 24 -> 45;
            case 25 -> 34;
            case 26 -> 44;
            case 27 -> 13;
            case 28 -> 20;
            case 29 -> 33;
            case 30 -> 39;
            case 31 -> 35;
            case 32 -> 19;
            case 33 -> 51;
            case 34 -> 36;
            case 35 -> 15;
            case 36 -> 12;
            case 37 -> 48;
            case 38 -> 6;
            case 39 -> 26;
            case 40 -> 59;
            case 41 -> 57;
            case 42 -> 3;
            case 43 -> 29;
            case 44 -> 21;
            case 45 -> 53;
            case 46 -> 61;
            case 47 -> 28;
            case 48 -> 55;
            case 49 -> 41;
            case 50 -> 24;
            case 51 -> 46;
            case 52 -> 30;
            case 53 -> 50;
            case 54 -> 40;
            case 55 -> 31;
            case 56 -> 49;
            case 57 -> 27;
            case 58 -> 25;
            case 59 -> 14;
            case 60 -> 7;
            case 61 -> 63;
            case 62 -> 8;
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
        Rusherhack$33.l[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = k;
        k[0] = "_6 \u001b'cC,\"G=wS/iV9\u007fU*3\u001b<{@(i\u03e1";
        objectArray[1] = Float.TYPE;
        Rusherhack$33.l[1] = "java/lang/Float";
        objectArray[2] = ":\"\u0002\u001ash1-\u0013U\u000e}#7\u0011\u0016";
        objectArray[3] = Long.TYPE;
        Rusherhack$33.l[3] = "java/lang/Long";
        objectArray[4] = Integer.TYPE;
        Rusherhack$33.l[4] = "java/lang/Integer";
        objectArray[5] = Boolean.TYPE;
        Rusherhack$33.l[5] = "java/lang/Boolean";
        objectArray[6] = "}^P\u001c\u0002\u0005}^G@\u000e\ng\u0015G^\u000e\u001f`d\u0016\u0006\\";
        objectArray[7] = Double.TYPE;
        Rusherhack$33.l[7] = "java/lang/Double";
        objectArray[8] = "2\u0007z7O82\u0007mkC7(LmuC\"/=9-\u0014";
        objectArray[9] = "%4Z}\u0001b%4M!\rm?\u007fM?\rx8\u000e\u001ff]";
        objectArray[10] = "G\r\u001c\u001cB2[\u0017\u001e@X&K\u0014UQ_5MQ\u000eFY+[Q6SD/}\u000b\u0012^C";
        objectArray[11] = "l\u0003\u0013_L`p\u0019\u0011\u0003Vt`\u001aZ\u0012R|f\u001f\u0000_Wxs\u001dZ\u0101";
        objectArray[12] = "r\u0007L\u000e\u0014Rn\u001dNR\u000eF~\u001e\u0005C\tUx[XE\u0012St\u001bL\u000e(Rp\u0017NR5Bi\u0001BN\u0001";
        objectArray[13] = "8\u0016n#]7$\fl\u007fG#4\u000f'n@02Jzh[6>\nn#|'#\u0010`cH";
        objectArray[14] = "\u0002\u0017k\u0016k,\t\u0018zY\n\"\u0002\u0013~\u0003";
        objectArray[15] = "8/@?^G$5BcDS46\trC@2sReE^$ssxAW%";
        objectArray[16] = "UrP*lz^}Ae\u0000yP\u007fC*,";
        objectArray[17] = "t*T0\u001a\u0014j\"N\u007fW\u000ep(W#F\u0004p?\f\u0005]\f{\u001eL8@";
        objectArray[18] = "{v*H{\bpy;\u0007\u0011\u000bdu0L";
        objectArray[19] = "#)`\u0010H\u0016(&q_+\u001b= ";
        objectArray[20] = "9vcb\u0005\u000f%la>\u001f\u001b5o*/\u0018\b3*w)\u0003\u000e?jcb5\u00159ha-\u0019)3pp%\u0019\u001d";
        objectArray[21] = "9x.\u001dSJ2w?R.R!p6\u001b";
        objectArray[22] = Void.TYPE;
        Rusherhack$33.l[22] = "java/lang/Void";
        objectArray[23] = "z}\u0006\u0013pdqr\u0017\\\u0018d\u007f}\u0004";
        objectArray[24] = "\"\u0007\n|_n>\u001d\b Ez.\u001eC1Bi([\b$Hu9[\u001e'Oh.\u0007\u00040H5\u001e\u0000\u000f!Ni$\u0017\b oz>\u0010";
        objectArray[25] = "\u0016\u001d\u0003\"eH\u001d\u0012\u0012m\u0002J\b\u0019\u0012&9";
        objectArray[26] = "f\u00025\u00041#z\u00187X+7j\u001b|I/?l\u001e&\u0004\"&`^'^*:z^=H)3j\u0004!\u0004\u0013:h\t7X\n8y\u0005&";
        objectArray[27] = "*g&zS46}$&I &~o7M( {5zH,5yo\u03fd";
        objectArray[28] = "#\u001b\nHEA\n\"\u0016RG\u001d\u00106\u0006Q\f\f\u0017%\u0000\u0014Q\n\f#\fTEA+2\u0011NK\u0001\u001fl";
        objectArray[29] = "\u001b\u0015Z|\u0004M\u0007\u000fX \u001eY\u0017\f\u00131\u001aQ\u0011\tI|\u0017H\u001dIH&\u001fT\u0007Im>\u0017A\u0011\u0015h&\u001fT\u0007";
        objectArray[30] = "G$\u000f6\\\t\u001a(\u000278\u0000\u00163\u0006lT2B\u007fV3\u0005eFu\u001e3T\n\u000b2\u000ft8XA7^gW\u0015\u0006&\u0019\u000b\u0005_\u0003w\ndH\u0018\u00120f7S\fF+\nj_\u0001GO";
        objectArray[31] = "jXh-Y$4\\h9d\":C0,\b\u0010n\u000fozTGkT9v\u0000+6X4wd";
        objectArray[32] = "\fpp4'\u0005\\>\u007f_/j\t1pc~\u0012J\u007f}8FT\u0006`,g>\u0017Hmw_";
        objectArray[33] = "(t\u001d\u0015+@w~\u0007\u001cJSqc\u0016\r2Usv\u0007\u001aJ\u000f-gC\u001b%Bjv\u0004ww\bo'\u0017\u0018:O~`{JpJ/s\u0014\u00077[h\u001fFM2\n{p\u000b\n#M\u0017";
        objectArray[34] = "\u001cl\"]\u0018\rG:eDw\u01d2,d:K\fA\u00145f\u001e\u001b";
        objectArray[35] = "y't8\u007f\n+tq'F\u001c%5P-\"\u000e%Igu(\u0003r)5/7\u001fH";
        objectArray[36] = "sRn\rRb(\u0004)\u0014=\u054eCZv\u001bF.{\u000b*NQ";
        objectArray[37] = "vAR~-\u000f-\u0017\u0015gB\u0433FE\u0011b'\u000e6\u0004Xg>2{CP4.]6\u0004AsB";
        objectArray[38] = "w_@Y&\u0011\"ZK\bF\u0013wA\u0001\n*k#\u0000\u0002_*\u0004nG\u0013\u0018FW'T\u001f[6\u0016nQ\u0006g";
        objectArray[39] = "(6Fmq\\xxI\u0006\u03a33/\u007fHc,Cn6Mz";
        objectArray[40] = ";pr;N\u001cf|\u007f:*\u0015jg{aF'># ?*M=c#jE\u0000zrd\u0006\u0017J\u007f#wiZ\rnd\u001b;\u0010\b?wtvW\u0019x\u001b'mCMcwzaNL\u0007";
        objectArray[41] = "T3@\u0011R\u0007\u000e,H\u00123\nY.\u0015\u001dZ\u0006` \u0015\r^`\u0002p\u001f\u0015\u000f\u0010C9\u001a\f3";
        objectArray[42] = "fl(\u000f\u001bEl6)\u001a$Rj\u00108\u0012@OvUc\u001b\u0018\u0017p4:\u0006J\u0012\ro4J\u001dSl6)\u0018\u0018.";
        objectArray[43] = "\u007f)2B<//g=)\u0484@~(hK;z#97\u0019";
        objectArray[44] = ")Pckpv+\u0001p4\u001e'\"\u0011y?s\u0015,\bn6\u001ev\u007f\u0014+7q;8\u0005l[";
        objectArray[45] = "S|W\u0003\u0013\u0002\u000epZ\u0002w\u0000\u000ezZR WT*\u0007>JT\u0017/RQ\u0007\u0013\u0006h";
        objectArray[46] = "G4c+Rn\u001cb$2=\u02f7we|c\u00033\r0yhR";
        objectArray[47] = "\u0015~U(\fb\u0004kFgkt\u0018c,dQwAiC)\u0016f\u0006\u0005\u0011c\u00137\u0015j\\$\u0002py";
        objectArray[48] = "#jq\u001f'\f~f|\u001eC\u000e~l|N\u0014Y$<\"\"~Zg9tM3\u001dv~";
        objectArray[49] = "{iF\u007f\\} ?\u0001f3\u0538K<QkR{6/\u0004=H";
        objectArray[50] = "\u0003|t=\u00190X*3$v\u03b63)c)\u00176N:6\u007f\r";
        objectArray[51] = "\u0015^\u001avV^\u0004K\t91H\u0000_\u001f\u0007\f\t\u0001\u001d\u000fhAN\u0010Zc:\u000bKAI\fwLZ\u0006%";
        objectArray[52] = "\u0002v0\u0002=RY w\u001bR\u01bd2 q\u000bl\u0016V.8Jho\\33Ab\u0001\u000e-3\nR";
        objectArray[53] = "sl\u0014Z*0tb\u001b\u0000L?yy\fA\u00128yc\b=un{o\fQ3 ~'e";
        objectArray[54] = "Xjk\u0015i`\\0i\u0014\u0012!8<,\u0003,t\\2eB(\rVilFkiX -B\u0012";
        objectArray[55] = "q:M\u0015'h*l\n\fH\u0475A2U\u00033$yc\tV$";
        objectArray[56] = "\b|{S5-X2t8\u00a0B\n3}I=.L}x\u0001";
        objectArray[57] = "sE)\u0013\u0007T#\u000b&x\u0108;rDs\u001a\u0000\u0001/U,H";
        objectArray[58] = "\u0002<\u001be}4\u0013)\b*\u001a0\u0004<b) !V+\rdg0\u0011G_.ba\u0002(\u0012is&n";
        objectArray[59] = "@\tb-y\u007fJSc8FOf{T\u0012\nO+[*%?+@Qp$*";
        objectArray[60] = "(f\u0017\fu\u00039s\u0004C\u0012\u0005#fn@(\u0016|q\u0001\ro\u0007;\u001dSGjV(r\u001e\u0000{\u0011D";
        objectArray[61] = "wNw;o$,\u00180\"\u0000\u0206GFo-{h\u007f\u00173xl";
        objectArray[62] = "|A\nSlegQ\fQ\u000f:zO?Fk&q3[^59z\t\u0006Ojk\u001c";
        objectArray[63] = "\u0002R\u0004\u000felR\u001c\u000bd\u0122\u0003\t\u001a\u001e\u0016k>RLY\u000f";
        objectArray[64] = "~b\fk\bz f\f\u007f5|.yTjYNz5\u000b<\u0004\u0019\u007fn]0Qu\"bP15w>|\u0005=[% |N\r";
        objectArray[65] = "#y!\u0011;s~u,\u0010_q~\u007f,@\b&$/p,b%g*$C/bvm";
        objectArray[66] = "rne\u001eC^\" ju\u027a1ss9L_P*nkI";
        objectArray[67] = "\u001a8\u0010Z\u0019EJv\u001f1\u01eb*\u0018w\u0016@\u0011F^9\u0013\b";
        objectArray[68] = "k\u0010&D\u0001B0Fa]n\u03be[\u0018>R\u0015\u000ecIb\u0007\u0002";
        objectArray[69] = "\u001boPKTk@9\u0017R;\u018e+gH]@'\u00136\u0014\bW";
        objectArray[70] = "ln{)\u0000>78<0o\u0403\\7=d\u0006gd4a>\u000e\u0003alyc\u0003l,+h$o>f.97\u0000s!?~[";
        objectArray[71] = "S\u0019\u000e%g\u000f\u0004\u0003\u0012mW\u0004\u0017\u0013\tp1\u00136\b\u0016p\u0012\u000e\u000e\r\u0012fWU\u0007UJ`6\f\u001a\u0007O\u001d";
        objectArray[72] = "C\u001d>cH7R\b-,/&H<.~N3I\u001dG/\u0015\"\u0017\n(bR3Pfz(WbC\t7oF%/";
        objectArray[73] = "0\u001c\f3u=`R\u0003X\u0425R1\u001dV:rhl\f\th";
        objectArray[74] = "yY\f(#\u0016'I\u0002i@\"\u0018NE.~\u0006|@\foz\u007fv\u001b\u0005k9\u001bxRDo@";
        objectArray[75] = "fGN/\u0004\u001f8CN;9\u00196\\\u0016.U+a\u001bMp\t|f\u001a\u000eqU\u0013+]\u001f69";
        objectArray[76] = "R,\u0005S\u000fz\tzBJ`\u011aby\u0012G\u0001|\u001fjG\u0011\u001b";
        objectArray[77] = "\u001b2D\b\"0E6D\u001c\u001f6K)\u001c\ts\u0004\u001dk@S#S\u001fj\u001a\u001fv?Y$\u001fW\u001f";
        objectArray[78] = "@<\u001b\u001cli\u001bj\\\u0005\u0003\u02bdp4\u0003\nx%He__o";
        objectArray[79] = "W&jkrq\fp-r\u001d\u0087g|p~#-\u0007fbaqL";
        objectArray[80] = "'E~@Br~E7C!o)C\u0006\u001aY}8?&@\u001ei \u0007%\u001cDaD";
        Object[] objectArray2 = objectArray;
        objectArray[81] = "B\u001fK\u0001>M\u0019I\f\u0018Q\u01f8r\u0017S\u0017*\u0001JF\u000fB=";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$33.a(l, l2);
            object = k[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$33.k[n] = clazz = Class.forName(Rusherhack$33.l[n]);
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
        Field field = Rusherhack$33.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$33.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$33.a(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            String string = Rusherhack$33.l[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$33.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$33.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$33.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$33.k[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$33.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$33.k[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$33.b(1042237001772373L, 0L);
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
        Method method = Rusherhack$33.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$33.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$33.a(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = Rusherhack$33.l[n];
                int n3 = string2.indexOf(8);
                clazz3 = Rusherhack$33.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$33.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$33.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$33.k[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$33.b(1042237001772373L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$33.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$33.k[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$33.b(1042237001772373L, 0L);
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
            if (c == '\u00d5' || c == '\u00aa' || c == '\u00e1' || c == 'q') {
                field = Rusherhack$33.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d5' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00aa' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e1' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$33.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00a3' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 's' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$33.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle3().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$33" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$33.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Rusherhack$33.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(Rusherhack$33.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle3() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$33.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
}

