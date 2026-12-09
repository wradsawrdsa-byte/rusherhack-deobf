/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.feature.hud;

public final class HudElement$Alignment
extends Enum<HudElement$Alignment> {
    public static final /* enum */ HudElement$Alignment TOP_RIGHT;
    public static final /* enum */ HudElement$Alignment BOTTOM_LEFT;
    public static final /* enum */ HudElement$Alignment BOTTOM_RIGHT;
    public static final /* enum */ HudElement$Alignment TOP_LEFT;
    public static final /* enum */ HudElement$Alignment TOP_CENTER;
    private static final /* synthetic */ HudElement$Alignment[] Ɏ;

    public static HudElement$Alignment valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(HudElement$Alignment.class, string2);
    }

    static {
        TOP_LEFT = new HudElement$Alignment();
        TOP_CENTER = new HudElement$Alignment();
        TOP_RIGHT = new HudElement$Alignment();
        BOTTOM_LEFT = new HudElement$Alignment();
        BOTTOM_RIGHT = new HudElement$Alignment();
        Ɏ = HudElement$Alignment.ϭ();
    }

    public static HudElement$Alignment[] values() {
        return (HudElement$Alignment[])Ɏ.clone();
    }

    private HudElement$Alignment() {
        int n2 = n;
        HudElement$Alignment hudElement$Alignment = this;
    }

    private static HudElement$Alignment[] ϭ() {
        HudElement$Alignment[] hudElement$AlignmentArray = new HudElement$Alignment[5];
        hudElement$AlignmentArray[2 & 5] = TOP_LEFT;
        hudElement$AlignmentArray[3 >> 1] = TOP_CENTER;
        hudElement$AlignmentArray[2] = TOP_RIGHT;
        hudElement$AlignmentArray[3] = BOTTOM_LEFT;
        hudElement$AlignmentArray[4] = BOTTOM_RIGHT;
        return hudElement$AlignmentArray;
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

