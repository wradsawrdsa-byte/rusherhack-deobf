/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class å
extends Enum<å> {
    private static final /* synthetic */ å[] ñ;
    public static final /* enum */ å OFF = new å();
    public static final /* enum */ å BACKGROUND;
    public static final /* enum */ å TEXT;

    private static å[] Ƶ() {
        å[] åArray = new å[3];
        åArray[5 >> 3] = OFF;
        åArray[2 ^ 3] = TEXT;
        åArray[2] = BACKGROUND;
        return åArray;
    }

    public static å valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(å.class, string2);
    }

    private å() {
        int n2 = n;
        å å2 = this;
    }

    static {
        TEXT = new å();
        BACKGROUND = new å();
        ñ = å.Ƶ();
    }

    public static å[] values() {
        return (å[])ñ.clone();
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

