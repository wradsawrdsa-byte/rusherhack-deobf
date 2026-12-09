/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.ui.window.view;

public final class SimpleView$VerticalAlignment
extends Enum<SimpleView$VerticalAlignment> {
    public static final /* enum */ SimpleView$VerticalAlignment BOTTOM;
    public static final /* enum */ SimpleView$VerticalAlignment TOP;
    private static final /* synthetic */ SimpleView$VerticalAlignment[] ʆ;
    public static final /* enum */ SimpleView$VerticalAlignment CENTER;

    private static SimpleView$VerticalAlignment[] Ϊ() {
        SimpleView$VerticalAlignment[] simpleView$VerticalAlignmentArray = new SimpleView$VerticalAlignment[3];
        simpleView$VerticalAlignmentArray[3 & 4] = TOP;
        simpleView$VerticalAlignmentArray[3 >> 1] = CENTER;
        simpleView$VerticalAlignmentArray[2] = BOTTOM;
        return simpleView$VerticalAlignmentArray;
    }

    public static SimpleView$VerticalAlignment valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(SimpleView$VerticalAlignment.class, string2);
    }

    private SimpleView$VerticalAlignment() {
        int n2 = n;
        SimpleView$VerticalAlignment simpleView$VerticalAlignment = this;
    }

    static {
        TOP = new SimpleView$VerticalAlignment();
        CENTER = new SimpleView$VerticalAlignment();
        BOTTOM = new SimpleView$VerticalAlignment();
        ʆ = SimpleView$VerticalAlignment.Ϊ();
    }

    public static SimpleView$VerticalAlignment[] values() {
        return (SimpleView$VerticalAlignment[])ʆ.clone();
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

