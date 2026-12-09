/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.ui.window.view;

public final class SimpleView$Alignment
extends Enum<SimpleView$Alignment> {
    public static final /* enum */ SimpleView$Alignment LEFT = new SimpleView$Alignment();
    public static final /* enum */ SimpleView$Alignment CENTER = new SimpleView$Alignment();
    private static final /* synthetic */ SimpleView$Alignment[] ǆ;
    public static final /* enum */ SimpleView$Alignment RIGHT = new SimpleView$Alignment();

    public static SimpleView$Alignment[] values() {
        return (SimpleView$Alignment[])ǆ.clone();
    }

    public static SimpleView$Alignment valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(SimpleView$Alignment.class, string2);
    }

    private static SimpleView$Alignment[] է() {
        SimpleView$Alignment[] simpleView$AlignmentArray = new SimpleView$Alignment[3];
        simpleView$AlignmentArray[3 ^ 3] = LEFT;
        simpleView$AlignmentArray[5 >> 2] = CENTER;
        simpleView$AlignmentArray[2] = RIGHT;
        return simpleView$AlignmentArray;
    }

    private SimpleView$Alignment() {
        int n2 = n;
        SimpleView$Alignment simpleView$Alignment = this;
    }

    static {
        ǆ = SimpleView$Alignment.է();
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

