/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.ui.window.content;

public final class ComboContent$AnchorSide
extends Enum<ComboContent$AnchorSide> {
    public static final /* enum */ ComboContent$AnchorSide LEFT = new ComboContent$AnchorSide();
    private static final /* synthetic */ ComboContent$AnchorSide[] Ճ;
    public static final /* enum */ ComboContent$AnchorSide RIGHT = new ComboContent$AnchorSide();

    static {
        Ճ = ComboContent$AnchorSide.ͺ();
    }

    private static ComboContent$AnchorSide[] ͺ() {
        ComboContent$AnchorSide[] comboContent$AnchorSideArray = new ComboContent$AnchorSide[2];
        comboContent$AnchorSideArray[3 >> 2] = LEFT;
        comboContent$AnchorSideArray[3 & 5] = RIGHT;
        return comboContent$AnchorSideArray;
    }

    public static ComboContent$AnchorSide[] values() {
        return (ComboContent$AnchorSide[])Ճ.clone();
    }

    private ComboContent$AnchorSide() {
        int n2 = n;
        ComboContent$AnchorSide comboContent$AnchorSide = this;
    }

    public static ComboContent$AnchorSide valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ComboContent$AnchorSide.class, string2);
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

