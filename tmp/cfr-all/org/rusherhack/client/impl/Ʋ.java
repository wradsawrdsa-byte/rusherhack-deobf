/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public final class Ʋ
extends Enum<Ʋ> {
    public static final /* enum */ Ʋ OUT_OF_RANGE;
    private static final /* synthetic */ Ʋ[] ȸ;
    public static final /* enum */ Ʋ EMPTY_WHITELIST;
    public static final /* enum */ Ʋ NO_PROFESSION;
    public static final /* enum */ Ʋ EMPTY_TRADE_LIST;
    public static final /* enum */ Ʋ ALREADY_CHECKED;
    public static final /* enum */ Ʋ EMPTY_TRADE_MAP;
    private static final long a;
    private static final long b;

    public static Ʋ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Ʋ.class, string2);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = 95348748034680L;
        long l = a ^ 0x7EDEBAF873D4L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -4405164404273943378L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                b = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                ALREADY_CHECKED = new Ʋ();
                NO_PROFESSION = new Ʋ();
                OUT_OF_RANGE = new Ʋ();
                EMPTY_TRADE_MAP = new Ʋ();
                EMPTY_TRADE_LIST = new Ʋ();
                EMPTY_WHITELIST = new Ʋ();
                ȸ = Ʋ.ɤ();
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static Ʋ[] ɤ() {
        Ʋ[] ʋArray = new Ʋ[(int)b];
        ʋArray[3 >> 2] = ALREADY_CHECKED;
        ʋArray[3 & 5] = NO_PROFESSION;
        ʋArray[2] = OUT_OF_RANGE;
        ʋArray[3] = EMPTY_TRADE_MAP;
        ʋArray[4] = EMPTY_TRADE_LIST;
        ʋArray[5] = EMPTY_WHITELIST;
        return ʋArray;
    }

    public static Ʋ[] values() {
        return (Ʋ[])ȸ.clone();
    }

    private Ʋ() {
        int n2 = n;
        Ʋ ʋ = this;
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

