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
import net.minecraft.class_241;
import org.rusherhack.client.impl.Rusherhack$6;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$103 {
    public double field293;
    public double field508;
    private static final long a = RusherhackImpl47.a(-8623195977027374203L, 2273793168362943557L, MethodHandles.lookup().lookupClass()).a(235116051047451L);
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long e;
    private static final long[] f;
    private static final Long[] g;
    private static final Map h;
    private static final Object[] i;
    private static final String[] j;

    public void field99(Rusherhack$103 c_942C49) {
        long l = a ^ 0x1138F2CFA9F9L;
        Rusherhack$103 c_942C492 = c_942C493;
        Rusherhack$103 c_942C493 = c_942C49;
        Rusherhack$103 c_942C494 = c_942C49 = c_942C492;
        c_942C494.field508 = c_942C493.field508;
        c_942C494.field293 = c_942C493.field293;
    }

    public String toString() {
        long l = a ^ 0x11712A289BDBL;
        double d = this.field293;
        double d2 = this.field508;
        long unused0 = 0x291EF09B5DBBDC1CL ^ l;
        long unused1 = 0x66675BEBF1B2BA39L ^ l;
        return "Vec2d[" + d2 + ", " + d + "]";
    }

    public Rusherhack$103(Rusherhack$103 c_942C49) {
        long l = a ^ 0x6A5E0179C29EL;
        Rusherhack$103 c_942C492 = c_942C493;
        Rusherhack$103 c_942C493 = c_942C49;
        Rusherhack$103 c_942C494 = c_942C49 = c_942C492;
        c_942C494.field99(c_942C493);
    }

    public Rusherhack$103() {
    }

    public Rusherhack$103 string155(Rusherhack$103 c_942C49) {
        long l = a ^ 0x54D5B6DD9AEDL;
        Rusherhack$103 c_942C492 = c_942C493;
        Rusherhack$103 c_942C493 = c_942C49;
        c_942C49 = c_942C492;
        return new Rusherhack$103(c_942C49.field508 * c_942C493.field508, c_942C49.field293 * c_942C493.field293);
    }

    public void field300(class_241 object) {
        long l = a ^ 0x10091D0F8C42L;
        Rusherhack$103 c_942C49 = object2;
        Object object2 = object;
        Object object3 = object = c_942C49;
        ((Rusherhack$103)object3).field508 = ((class_241)object2).field_1343;
        ((Rusherhack$103)object3).field293 = ((class_241)object2).field_1342;
    }

    public Rusherhack$103 N(Rusherhack$103 c_942C49) {
        long l = a ^ 0x44F00F4DA17AL;
        Rusherhack$103 c_942C492 = c_942C493;
        Rusherhack$103 c_942C493 = c_942C49;
        c_942C49 = c_942C492;
        return new Rusherhack$103(c_942C49.field508 + c_942C493.field508, c_942C49.field293 + c_942C493.field293);
    }

    public double string153(Rusherhack$103 c_942C49) {
        long l = a ^ 0x4D2842A7965DL;
        Rusherhack$103 c_942C492 = c_942C493;
        Rusherhack$103 c_942C493 = c_942C49;
        c_942C49 = c_942C492;
        Rusherhack$103 c_942C494 = c_942C493;
        double d = c_942C494.field508 - c_942C49.field508;
        double d2 = c_942C494.field293 - c_942C49.field293;
        double d3 = d;
        double d4 = d2;
        return Math.sqrt(d3 * d3 + d4 * d4);
    }

    public boolean equals(Object object) {
        boolean bl;
        block19: {
            block20: {
                double d;
                block21: {
                    block22: {
                        Object object2;
                        Object object3;
                        Setting[] settingArray;
                        block17: {
                            block18: {
                                long l = a ^ 0x4A924BE215F1L;
                                settingArray = Rusherhack$6.invoke63();
                                Rusherhack$103 c_942C49 = object3;
                                object3 = object;
                                object = c_942C49;
                                try {
                                    try {
                                        object2 = object3;
                                        if (settingArray == null) break block17;
                                        if (object2 == object) {
                                        }
                                        break block18;
                                    }
                                    catch (class_151 class_1512) {
                                        throw Rusherhack$103.a(class_1512);
                                    }
                                    return (3 & 5) != 0;
                                }
                                catch (class_151 class_1513) {
                                    throw Rusherhack$103.a(class_1513);
                                }
                            }
                            object2 = object3;
                        }
                        try {
                            bl = object2 instanceof Rusherhack$103;
                            if (settingArray == null) break block19;
                            if (!bl) break block20;
                        }
                        catch (class_151 class_1514) {
                            throw Rusherhack$103.a(class_1514);
                        }
                        object3 = (Rusherhack$103)object3;
                        try {
                            try {
                                try {
                                    try {
                                        double d2 = ((Rusherhack$103)object).field508 - ((Rusherhack$103)object3).field508;
                                        d = d2 == 0.0 ? 0 : (d2 > 0.0 ? 1 : -1);
                                        if (settingArray == null) break block21;
                                        if (d == false) {
                                        }
                                        break block22;
                                    }
                                    catch (class_151 class_1515) {
                                        throw Rusherhack$103.a(class_1515);
                                    }
                                    double d3 = ((Rusherhack$103)object).field293 - ((Rusherhack$103)object3).field293;
                                    d = d3 == 0.0 ? 0 : (d3 > 0.0 ? 1 : -1);
                                    if (settingArray == null) break block21;
                                }
                                catch (class_151 class_1516) {
                                    throw Rusherhack$103.a(class_1516);
                                }
                                if (d == false) {
                                }
                                break block22;
                            }
                            catch (class_151 class_1517) {
                                throw Rusherhack$103.a(class_1517);
                            }
                            return (3 >> 1) != 0;
                        }
                        catch (class_151 class_1518) {
                            throw Rusherhack$103.a(class_1518);
                        }
                    }
                    d = 0.0;
                }
                return (boolean)d;
            }
            bl = false;
        }
        return bl;
    }

    public Rusherhack$103 field311(double d) {
        long l = a ^ 0x3A7E439AD8AL;
        double d2 = d;
        return this.field442(new Rusherhack$103(d2, d2));
    }

    public double field72(Rusherhack$103 c_942C49) {
        long l = a ^ 0x5AF42E395E92L;
        Rusherhack$103 c_942C492 = c_942C493;
        Rusherhack$103 c_942C493 = c_942C49;
        c_942C49 = c_942C492;
        Rusherhack$103 c_942C494 = c_942C493;
        double d = c_942C494.field508 - c_942C49.field508;
        double d2 = c_942C494.field293 - c_942C49.field293;
        double d3 = d;
        double d4 = d2;
        return d3 * d3 + d4 * d4;
    }

    public double field470(double d, double d2) {
        long l = a ^ 0x116A5B5C2C42L;
        double d3 = d -= this.field508;
        double d4 = d2 -= this.field293;
        return Math.sqrt(d3 * d3 + d4 * d4);
    }

    public static double invoke109(double d, double d2, double d3, double d4) {
        double d5 = d -= d3;
        double d6 = d2 -= d4;
        return d5 * d5 + d6 * d6;
    }

    public int hashCode() {
        long l = a ^ 0x647350DE2BD2L;
        reference var3_2 = Rusherhack$103.b("e", (int)14676, (long)(0x21D9487F3614F8A6L ^ l));
        var3_2 = Rusherhack$103.b("e", (int)2323, (long)(0x257363ED8E1C48E2L ^ l)) * var3_2 + Double.doubleToLongBits(this.field508);
        var3_2 = Rusherhack$103.b("e", (int)8690, (long)(0xE9EF2E6EC096002L ^ l)) * var3_2 + Double.doubleToLongBits(this.field293);
        return (int)(var3_2 ^ var3_2 >> (int)e);
    }

    public Rusherhack$103 field314(double d, double d2) {
        long l = a ^ 0x2A58CAE65B00L;
        return this.N(new Rusherhack$103(d, d2));
    }

    public static double field99(double d, double d2, double d3, double d4) {
        long l = a ^ 0x7B2DBE93230FL;
        double d5 = d -= d3;
        double d6 = d2 -= d4;
        return Math.sqrt(d5 * d5 + d6 * d6);
    }

    public Rusherhack$103(double d, double d2) {
        long l = a ^ 0x42963E23CEDEL;
        Rusherhack$103 c_942C49 = this;
        c_942C49.field508 = d;
        c_942C49.field293 = d2;
    }

    public Rusherhack$103 field442(Rusherhack$103 c_942C49) {
        long l = a ^ 0x4BDFB31515B2L;
        Rusherhack$103 c_942C492 = c_942C493;
        Rusherhack$103 c_942C493 = c_942C49;
        c_942C49 = c_942C492;
        return new Rusherhack$103(c_942C49.field508 / c_942C493.field508, c_942C49.field293 / c_942C493.field293);
    }

    public Rusherhack$103 invoke63(double d) {
        long l = a ^ 0x112D3817493AL;
        double d2 = d;
        return this.string155(new Rusherhack$103(d2, d2));
    }

    public double field244(double d, double d2) {
        long l = a ^ 0x58D4AE4013AEL;
        double d3 = d -= this.field508;
        double d4 = d2 -= this.field293;
        return d3 * d3 + d4 * d4;
    }

    public void string87(double d, double d2) {
        long l = a ^ 0xDDB41E7E8BEL;
        Rusherhack$103 c_942C49 = this;
        c_942C49.field508 = d;
        c_942C49.field293 = d2;
    }

    public Rusherhack$103(class_241 object) {
        long l = a ^ 0xF01A6B41FB6L;
        Rusherhack$103 c_942C49 = object2;
        Object object2 = object;
        Object object3 = object = c_942C49;
        object3();
        ((Rusherhack$103)object3).field300((class_241)object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        i = new Object[25];
        j = new String[25];
        Rusherhack$103.a();
        d = new HashMap(13);
        long l = a ^ 0x777EBB8E73AEL;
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
        String string = "\u00b7\u0097\u00f2Y\u00fb\u00af0\u00c1O\u008fD\u00ef\u0019\u00beF\u00ad\u0010\u00ed\u0014\u00a0\u0086Q\u00f5qv\u008cs\u0019?\u00cc \u0093`";
        int n2 = "\u00b7\u0097\u00f2Y\u00fb\u00af0\u00c1O\u008fD\u00ef\u0019\u00beF\u00ad\u0010\u00ed\u0014\u00a0\u0086Q\u00f5qv\u008cs\u0019?\u00cc \u0093`".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$103.a(byArray3).intern();
            if ((n4 += n3) >= n2) break;
            n3 = string.charAt(n4);
        }
        b = stringArray;
        c = new String[2];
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
        long l2 = -2270136219334017889L;
        byte[] byArray6 = cipher2.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
        e = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[2] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
        h = new HashMap(13);
        Cipher cipher3 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory3 = SecretKeyFactory.getInstance("DES");
        byte[] byArray7 = new byte[8];
        byte[] byArray8 = byArray7;
        byArray7[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray8 = byArray8;
            byArray8[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher3.init(2, (Key)secretKeyFactory3.generateSecret(new DESKeySpec(byArray8)), new IvParameterSpec(new byte[8]));
        long[] lArray = new long[3];
        int n6 = 0;
        String string2 = "\u009b\u00b3\u009b\u0001\u00ae\u0083\u00ca\u00a1\u009d\u00e8Q}\u0093\u0092\u00ae\u00e5\u00d1\u00e8h\u001e\u009cb\u00ef\u009f";
        int n7 = "\u009b\u00b3\u009b\u0001\u00ae\u0083\u00ca\u00a1\u009d\u00e8Q}\u0093\u0092\u00ae\u00e5\u00d1\u00e8h\u001e\u009cb\u00ef\u009f".length();
        int n8 = 0;
        do {
            byte[] byArray9 = string2.substring(n8, n8 += 8).getBytes("ISO-8859-1");
            int n9 = n6++;
            long l3 = ((long)byArray9[0] & 0xFFL) << 56 | ((long)byArray9[1] & 0xFFL) << 48 | ((long)byArray9[2] & 0xFFL) << 40 | ((long)byArray9[3] & 0xFFL) << 32 | ((long)byArray9[4] & 0xFFL) << 24 | ((long)byArray9[5] & 0xFFL) << 16 | ((long)byArray9[6] & 0xFFL) << 8 | (long)byArray9[7] & 0xFFL;
            byte[] byArray10 = cipher3.doFinal(new byte[]{(byte)(l3 >>> 56), (byte)(l3 >>> 48), (byte)(l3 >>> 40), (byte)(l3 >>> 32), (byte)(l3 >>> 24), (byte)(l3 >>> 16), (byte)(l3 >>> 8), (byte)l3});
            lArray[n9] = ((long)byArray10[0] & 0xFFL) << 56 | ((long)byArray10[1] & 0xFFL) << 48 | ((long)byArray10[2] & 0xFFL) << 40 | ((long)byArray10[3] & 0xFFL) << 32 | ((long)byArray10[4] & 0xFFL) << 24 | ((long)byArray10[5] & 0xFFL) << 16 | ((long)byArray10[6] & 0xFFL) << 8 | (long)byArray10[7] & 0xFFL;
        } while (n8 < n7);
        f = lArray;
        g = new Long[3];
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x79F5;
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
                throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$103", exception);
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
            Rusherhack$103.c[n2] = Rusherhack$103.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Rusherhack$103.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$103" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static long b(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x45FE;
        if (g[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = f[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])h.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    h.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$103", exception);
            }
            long l4 = ((long)byArray[0] & 0xFFL) << 56 | ((long)byArray[1] & 0xFFL) << 48 | ((long)byArray[2] & 0xFFL) << 40 | ((long)byArray[3] & 0xFFL) << 32 | ((long)byArray[4] & 0xFFL) << 24 | ((long)byArray[5] & 0xFFL) << 16 | ((long)byArray[6] & 0xFFL) << 8 | (long)byArray[7] & 0xFFL;
            Rusherhack$103.g[n2] = l4;
        }
        return g[n2];
    }

    private static long b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = Rusherhack$103.b(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Long.TYPE, l2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return l2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$103" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (j[n3] != null) {
            return n3;
        }
        Object object = i[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 14;
            case 1 -> 31;
            case 2 -> 58;
            case 3 -> 57;
            case 4 -> 48;
            case 5 -> 55;
            case 6 -> 63;
            case 7 -> 12;
            case 8 -> 44;
            case 9 -> 53;
            case 10 -> 38;
            case 11 -> 35;
            case 12 -> 19;
            case 13 -> 43;
            case 14 -> 39;
            case 15 -> 25;
            case 16 -> 50;
            case 17 -> 34;
            case 18 -> 7;
            case 19 -> 11;
            case 20 -> 3;
            case 21 -> 40;
            case 22 -> 28;
            case 23 -> 45;
            case 24 -> 32;
            case 25 -> 20;
            case 26 -> 2;
            case 27 -> 61;
            case 28 -> 1;
            case 29 -> 42;
            case 30 -> 54;
            case 31 -> 26;
            case 32 -> 5;
            case 33 -> 51;
            case 34 -> 60;
            case 35 -> 4;
            case 36 -> 56;
            case 37 -> 62;
            case 38 -> 37;
            case 39 -> 59;
            case 40 -> 33;
            case 41 -> 29;
            case 42 -> 10;
            case 43 -> 46;
            case 44 -> 47;
            case 45 -> 17;
            case 46 -> 6;
            case 47 -> 16;
            case 48 -> 22;
            case 49 -> 9;
            case 50 -> 15;
            case 51 -> 36;
            case 52 -> 8;
            case 53 -> 52;
            case 54 -> 21;
            case 55 -> 23;
            case 56 -> 27;
            case 57 -> 0;
            case 58 -> 30;
            case 59 -> 41;
            case 60 -> 18;
            case 61 -> 49;
            case 62 -> 13;
            default -> 24;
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
        Rusherhack$103.j[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = i;
        i[0] = "\u00128IDm}\u000e\"K\u0018wi\u001e!\u0000\tsa\u0018$ZDve\r&\u0000\u050e";
        objectArray[1] = Void.TYPE;
        Rusherhack$103.j[1] = "java/lang/Void";
        objectArray[2] = Double.TYPE;
        Rusherhack$103.j[2] = "java/lang/Double";
        objectArray[3] = ",\u0005/^i\u0011'\n>\u0011\u0003\u00123\u00065Z";
        objectArray[4] = Long.TYPE;
        Rusherhack$103.j[4] = "java/lang/Long";
        objectArray[5] = "'lU/v\f'lBsz\u0003='Bmz\u0016:V\u00104*";
        objectArray[6] = "\r\u001em\"\u0016\u0005\u0011\u0004o~\f\u0011\u0001\u0007$o\b\u0019\u0007\u0002~\"\r\u001d\u0012\u0000$\u0255";
        objectArray[7] = "?#=FNO\u0016\u001a!\\L\u0013\f\u000e1_\u0007\u0002\u000b\u001d7\u001aZ\u0004\u0010\u001b;ZNO7\n&@@\u000f\u0003T";
        objectArray[8] = ".7\u001b\u0007*|.7\f[&s4|\fE&f3\r]\u001dv";
        objectArray[9] = Float.TYPE;
        Rusherhack$103.j[9] = "java/lang/Float";
        objectArray[10] = "=0=%K\u001a6?,j(\u0017#9";
        objectArray[11] = " @\u000bZ[q+O\u001a\u0015:\u007f D\u001eO";
        objectArray[12] = "\u001d\b\u0002\r\r|\u0019\u0015\u0002`\u0209AD\u0018\n]\u0018*\u001c\nB\u0005";
        objectArray[13] = "\u0014[\u0007l$S\u0010F\u0007\u0001\u0534n\u0014[\u0007l$S\u0010F\u0007\u0001>\f\u000eT\u0007<:\u0011\u000e9";
        objectArray[14] = ":CPo,n>^P\u0002\u04c0ScSX?98;A\u0010g";
        objectArray[15] = "g\u0002g\u0002jhc\u001fgo\u0127Ug\u0002g\u0002jhc\u001fgoa0a\u000er\u000fb(<`";
        objectArray[16] = ":'\u0011w\f\u0019>:\u0011\u001a\u001f$a&\u0017*\u0018O(.\u0007}v\u001f99[t\u001dV1)\f\u001a";
        objectArray[17] = "p!\u0015e\u001b\u0007+?Af$\u02e8L|T`NW(!V:Jk";
        objectArray[18] = "]EQ>(&YXQS\u02dc\u001b\u0003\u0019Mi2{TX@8RjXAE<2i@\u001c+";
        objectArray[19] = "AgHo\u0011:\u0019i\u000b',~\u0007vKU\u0015w\f1X>MeDi7l^wCc\\4L?\u001b\f";
        objectArray[20] = "7\u001a\t\fkS`[\u0004]\u000b]hI\u000bZ\\\n2\u0018T65R4H^\fq^wJ";
        objectArray[21] = "\"\"[\u001eo\u0010&?[s\u0402-\"\"[\u001eo\u0010&?[suO8-[NqR8@";
        objectArray[22] = "|Mt\rB\u0016xPt`~+|Mt\rB\u0016xPt`XIfBt]\\Tf/";
        objectArray[23] = "9M\u0005h/&`FKi\u0010!d\u000b\u001ek}\u0011d2\u0013i\u007f\u0007b\n\u000f\u000f)?qK\u001bdq-9\u0013t4{29\u0018E0v4;v";
        Object[] objectArray2 = objectArray;
        objectArray[24] = "[O\u0005v\u00124\f\u000e\b'r:\u0004\u001c\u0007 %m^MYLL5X\u001dRv\b9\u001b\u001f";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$103.a(l, l2);
            object = i[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$103.i[n] = clazz = Class.forName(j[n]);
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
        Field field = Rusherhack$103.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$103.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$103.a(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            String string = j[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$103.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$103.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$103.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$103.i[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$103.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$103.i[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$103.b(821627033373115L, 0L);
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
        Method method = Rusherhack$103.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$103.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$103.a(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = j[n];
                int n3 = string2.indexOf(8);
                clazz3 = Rusherhack$103.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$103.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$103.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$103.i[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$103.b(821627033373115L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$103.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$103.i[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$103.b(821627033373115L, 0L);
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
            if (c == '\u00a4' || c == '$' || c == '\u00cb' || c == 'i') {
                field = Rusherhack$103.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a4' ? lookup.findGetter(clazz, string2, clazz2) : (c == '$' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00cb' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$103.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fa' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ff' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$103.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$103" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$103.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Rusherhack$103.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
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
            return MethodHandles.lookup().findStatic(Rusherhack$103.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T b(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T c(Object... args) { return null; }
}

