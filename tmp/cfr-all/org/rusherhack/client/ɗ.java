/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client;

public final class ɗ
extends Enum<ɗ> {
    public static final /* enum */ ɗ THROWN_ITEM = new ɗ();
    private static final /* synthetic */ ɗ[] ϻ;
    public static final /* enum */ ɗ OTHER;
    public static final /* enum */ ɗ FISHING_HOOK;

    public static ɗ[] values() {
        return (ɗ[])ϻ.clone();
    }

    public static ɗ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ɗ.class, string2);
    }

    private static ɗ[] Ȭ() {
        ɗ[] ɗArray = new ɗ[3];
        ɗArray[3 ^ 3] = THROWN_ITEM;
        ɗArray[3 >> 1] = FISHING_HOOK;
        ɗArray[2] = OTHER;
        return ɗArray;
    }

    private ɗ() {
        int n2 = n;
        ɗ ɗ2 = this;
    }

    static {
        FISHING_HOOK = new ɗ();
        OTHER = new ɗ();
        ϻ = ɗ.Ȭ();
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

