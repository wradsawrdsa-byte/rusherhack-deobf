/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class ɱ
extends Enum<ɱ> {
    public static final /* enum */ ɱ THREE_DIMENSIONAL = new ɱ();
    private static final /* synthetic */ ɱ[] џ;
    public static final /* enum */ ɱ TWO_DIMENSIONAL = new ɱ();

    private static ɱ[] щ() {
        ɱ[] ɱArray = new ɱ[2];
        ɱArray[5 >> 3] = THREE_DIMENSIONAL;
        ɱArray[5 >> 2] = TWO_DIMENSIONAL;
        return ɱArray;
    }

    static {
        џ = ɱ.щ();
    }

    public static ɱ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ɱ.class, string2);
    }

    private ɱ() {
        int n2 = n;
        ɱ ɱ2 = this;
    }

    public static ɱ[] values() {
        return (ɱ[])џ.clone();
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

