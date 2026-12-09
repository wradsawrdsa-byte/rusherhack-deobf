/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class ҧ
extends Enum<ҧ> {
    private static final /* synthetic */ ҧ[] ѷ;
    public static final /* enum */ ҧ GRIM3_OLD;
    public static final /* enum */ ҧ GRIM3;
    public static final /* enum */ ҧ MULTIPLIER;

    public static ҧ[] values() {
        return (ҧ[])ѷ.clone();
    }

    private ҧ() {
        int n2 = n;
        ҧ ҧ2 = this;
    }

    static {
        MULTIPLIER = new ҧ();
        GRIM3 = new ҧ();
        GRIM3_OLD = new ҧ();
        ѷ = ҧ.і();
    }

    public static ҧ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ҧ.class, string2);
    }

    private static ҧ[] і() {
        ҧ[] ҧArray = new ҧ[3];
        ҧArray[3 >> 2] = MULTIPLIER;
        ҧArray[4 ^ 5] = GRIM3;
        ҧArray[2] = GRIM3_OLD;
        return ҧArray;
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

