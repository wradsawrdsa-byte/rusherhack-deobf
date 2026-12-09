/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class ɺ
extends Enum<ɺ> {
    private static final /* synthetic */ ɺ[] Ć;
    public static final /* enum */ ɺ FADE;
    public static final /* enum */ ɺ SLIDE;
    public static final /* enum */ ɺ STATIC;

    private ɺ() {
        int n2 = n;
        ɺ ɺ2 = this;
    }

    public static ɺ[] values() {
        return (ɺ[])Ć.clone();
    }

    private static ɺ[] Ż() {
        ɺ[] ɺArray = new ɺ[3];
        ɺArray[3 >> 2] = STATIC;
        ɺArray[5 >> 2] = SLIDE;
        ɺArray[2] = FADE;
        return ɺArray;
    }

    static {
        STATIC = new ɺ();
        SLIDE = new ɺ();
        FADE = new ɺ();
        Ć = ɺ.Ż();
    }

    public static ɺ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ɺ.class, string2);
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

