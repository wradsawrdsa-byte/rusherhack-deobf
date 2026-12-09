/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class ʓ
extends Enum<ʓ> {
    public static final /* enum */ ʓ PAYLOAD;
    public static final /* enum */ ʓ ELYTRA;
    public static final /* enum */ ʓ TEST;
    public static final /* enum */ ʓ HAND;
    public static final /* enum */ ʓ BREAK;
    public static final /* enum */ ʓ USE;
    public static final /* enum */ ʓ SWITCH;
    public static final /* enum */ ʓ SWAP;
    public static final /* enum */ ʓ BOAT;
    private static final /* synthetic */ ʓ[] Ѷ;
    public static final /* enum */ ʓ ARMOR;
    public static final /* enum */ ʓ SPRINT;
    public static final /* enum */ ʓ SIGN;

    public static ʓ[] values() {
        return (ʓ[])Ѷ.clone();
    }

    public static ʓ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ʓ.class, string2);
    }

    static {
        SWAP = new ʓ();
        TEST = new ʓ();
        HAND = new ʓ();
        ARMOR = new ʓ();
        SIGN = new ʓ();
        SWITCH = new ʓ();
        PAYLOAD = new ʓ();
        USE = new ʓ();
        SPRINT = new ʓ();
        BREAK = new ʓ();
        ELYTRA = new ʓ();
        BOAT = new ʓ();
        Ѷ = ʓ.Ӗ();
    }

    private static ʓ[] Ӗ() {
        ʓ[] ʓArray = new ʓ[12];
        ʓArray[2 & 5] = SWAP;
        ʓArray[3 >> 1] = TEST;
        ʓArray[2] = HAND;
        ʓArray[3] = ARMOR;
        ʓArray[4] = SIGN;
        ʓArray[5] = SWITCH;
        ʓArray[6] = PAYLOAD;
        ʓArray[7] = USE;
        ʓArray[8] = SPRINT;
        ʓArray[9] = BREAK;
        ʓArray[10] = ELYTRA;
        ʓArray[11] = BOAT;
        return ʓArray;
    }

    private ʓ() {
        int n2 = n;
        ʓ ʓ2 = this;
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

