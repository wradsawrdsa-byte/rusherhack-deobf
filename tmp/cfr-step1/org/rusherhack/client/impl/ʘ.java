/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class ʘ
extends Enum<ʘ> {
    public static final /* enum */ ʘ ACTIVE = new ʘ();
    public static final /* enum */ ʘ MACRO = new ʘ();
    private static final /* synthetic */ ʘ[] ı;

    private static ʘ[] ţ() {
        ʘ[] ʘArray = new ʘ[2];
        ʘArray[3 & 4] = ACTIVE;
        ʘArray[4 ^ 5] = MACRO;
        return ʘArray;
    }

    public static ʘ[] values() {
        return (ʘ[])ı.clone();
    }

    static {
        ı = ʘ.ţ();
    }

    private ʘ() {
        int n2 = n;
        ʘ ʘ2 = this;
    }

    public static ʘ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ʘ.class, string2);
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

