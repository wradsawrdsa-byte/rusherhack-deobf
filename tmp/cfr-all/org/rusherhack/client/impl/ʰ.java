/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public final class ʰ
extends Enum<ʰ> {
    public static final /* enum */ ʰ JITTER;
    public static final /* enum */ ʰ SIDEWAYS;
    public static final /* enum */ ʰ CUSTOM;
    public static final /* enum */ ʰ SPIN;
    public static final /* enum */ ʰ OFF;
    private static final /* synthetic */ ʰ[] ƹ;
    public static final /* enum */ ʰ REVERSE;
    private static final long a;
    private static final long b;

    public static ʰ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ʰ.class, string2);
    }

    private static ʰ[] ʮ() {
        ʰ[] ʰArray = new ʰ[(int)b];
        ʰArray[3 >> 2] = REVERSE;
        ʰArray[5 >> 2] = CUSTOM;
        ʰArray[2] = SPIN;
        ʰArray[3] = JITTER;
        ʰArray[4] = SIDEWAYS;
        ʰArray[5] = OFF;
        return ʰArray;
    }

    public static ʰ[] values() {
        return (ʰ[])ƹ.clone();
    }

    private ʰ() {
        int n2 = n;
        ʰ ʰ2 = this;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = 108427286300543L;
        long l = a ^ 0x502CC0FFC034L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -4701931580342764436L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                b = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                REVERSE = new ʰ();
                CUSTOM = new ʰ();
                SPIN = new ʰ();
                JITTER = new ʰ();
                SIDEWAYS = new ʰ();
                OFF = new ʰ();
                ƹ = ʰ.ʮ();
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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

