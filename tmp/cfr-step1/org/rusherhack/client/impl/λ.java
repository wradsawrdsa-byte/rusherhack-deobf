/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class λ
extends Enum<λ> {
    public static final /* enum */ λ WHITELIST = new λ();
    private static final /* synthetic */ λ[] Ӧ;
    public static final /* enum */ λ BLACKLIST = new λ();

    static {
        Ӧ = λ.վ();
    }

    private static λ[] վ() {
        λ[] λArray = new λ[2];
        λArray[2 & 5] = WHITELIST;
        λArray[5 >> 2] = BLACKLIST;
        return λArray;
    }

    public static λ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(λ.class, string2);
    }

    private λ() {
        int n2 = n;
        λ λ2 = this;
    }

    public static λ[] values() {
        return (λ[])Ӧ.clone();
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

