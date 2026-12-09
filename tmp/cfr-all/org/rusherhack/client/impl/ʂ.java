/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class ʂ
extends Enum<ʂ> {
    public static final /* enum */ ʂ COPY;
    public static final /* enum */ ʂ UPLOAD;
    private static final /* synthetic */ ʂ[] ĸ;

    static {
        UPLOAD = new ʂ();
        COPY = new ʂ();
        ĸ = ʂ.Ԑ();
    }

    public static ʂ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ʂ.class, string2);
    }

    public static ʂ[] values() {
        return (ʂ[])ĸ.clone();
    }

    private ʂ() {
        int n2 = n;
        ʂ ʂ2 = this;
    }

    private static ʂ[] Ԑ() {
        ʂ[] ʂArray = new ʂ[2];
        ʂArray[5 >> 3] = UPLOAD;
        ʂArray[3 & 5] = COPY;
        return ʂArray;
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

