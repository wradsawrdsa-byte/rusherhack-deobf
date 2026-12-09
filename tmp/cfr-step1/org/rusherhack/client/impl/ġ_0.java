/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

/*
 * Renamed from org.rusherhack.client.impl.ġ
 */
public final class ġ_0
extends Enum<ġ_0> {
    public static final /* enum */ ġ_0 GRIM;
    public static final /* enum */ ġ_0 LEGIT;
    public static final /* enum */ ġ_0 ANTI;
    public static final /* enum */ ġ_0 TP;
    public static final /* enum */ ġ_0 PACKET;
    public static final /* enum */ ġ_0 NEW_GRIM;
    private static final /* synthetic */ ġ_0[] ϖ;
    private static final long a;
    private static final long b;

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = 90512973244264L;
        long l = a ^ 0x718B4A9A9AC5L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 2073303342643465672L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                b = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                PACKET = new ġ_0();
                GRIM = new ġ_0();
                NEW_GRIM = new ġ_0();
                ANTI = new ġ_0();
                TP = new ġ_0();
                LEGIT = new ġ_0();
                ϖ = ġ_0.ս();
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    public static ġ_0 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ġ_0.class, string2);
    }

    private static ġ_0[] ս() {
        ġ_0[] ġ_0Array = new ġ_0[(int)b];
        ġ_0Array[2 & 5] = PACKET;
        ġ_0Array[5 >> 2] = GRIM;
        ġ_0Array[2] = NEW_GRIM;
        ġ_0Array[3] = ANTI;
        ġ_0Array[4] = TP;
        ġ_0Array[5] = LEGIT;
        return ġ_0Array;
    }

    private ġ_0() {
        int n2 = n;
        ġ_0 ġ_02 = this;
    }

    public static ġ_0[] values() {
        return (ġ_0[])ϖ.clone();
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c2;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c2 = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c2 = (char)(c2 | (char)(n3 & 0x3F));
                cArray[n++] = c2;
                continue;
            }
            if (i >= n2 - 2) continue;
            c2 = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c2 = (char)(c2 | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c2 = (char)(c2 | (char)(n3 & 0x3F));
            cArray[n++] = c2;
        }
        return new String(cArray, 0, n);
    }
}

