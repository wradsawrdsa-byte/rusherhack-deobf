/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class ϳ
extends Enum<ϳ> {
    public static final /* enum */ ϳ WHITELIST = new ϳ();
    private static final /* synthetic */ ϳ[] Ԏ;
    public static final /* enum */ ϳ ALL;
    public static final /* enum */ ϳ SELECTIVE;

    public static ϳ[] values() {
        return (ϳ[])Ԏ.clone();
    }

    private static ϳ[] ҳ() {
        ϳ[] ϳArray = new ϳ[3];
        ϳArray[3 >> 2] = WHITELIST;
        ϳArray[2 ^ 3] = SELECTIVE;
        ϳArray[2] = ALL;
        return ϳArray;
    }

    private ϳ() {
        int n2 = n;
        ϳ ϳ2 = this;
    }

    public static ϳ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ϳ.class, string2);
    }

    static {
        SELECTIVE = new ϳ();
        ALL = new ϳ();
        Ԏ = ϳ.ҳ();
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

