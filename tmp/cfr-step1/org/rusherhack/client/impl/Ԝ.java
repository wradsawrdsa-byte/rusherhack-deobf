/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public final class Ԝ
extends Enum<Ԝ> {
    private static final /* synthetic */ Ԝ[] խ;
    public static final /* enum */ Ԝ CRYSTAL_DISTANCE;
    public static final /* enum */ Ԝ DAMAGE;
    public static final /* enum */ Ԝ HEALTH;
    public static final /* enum */ Ԝ DAMAGE_RATIO;
    public static final /* enum */ Ԝ ANGLE;
    public static final /* enum */ Ԝ DISTANCE;
    private static final long a;
    private static final long b;

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = 30958611718491L;
        long l = a ^ 0x39E4FA3F52FL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -8265881184925464445L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                b = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                ANGLE = new Ԝ();
                DAMAGE = new Ԝ();
                DAMAGE_RATIO = new Ԝ();
                CRYSTAL_DISTANCE = new Ԝ();
                DISTANCE = new Ԝ();
                HEALTH = new Ԝ();
                խ = Ԝ.Ң();
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    public static Ԝ[] values() {
        return (Ԝ[])խ.clone();
    }

    private static Ԝ[] Ң() {
        Ԝ[] ԝArray = new Ԝ[(int)b];
        ԝArray[3 >> 2] = ANGLE;
        ԝArray[2 ^ 3] = DAMAGE;
        ԝArray[2] = DAMAGE_RATIO;
        ԝArray[3] = CRYSTAL_DISTANCE;
        ԝArray[4] = DISTANCE;
        ԝArray[5] = HEALTH;
        return ԝArray;
    }

    public static Ԝ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Ԝ.class, string2);
    }

    private Ԝ() {
        int n2 = n;
        Ԝ ԝ = this;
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

