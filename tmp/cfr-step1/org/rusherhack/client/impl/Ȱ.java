/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class Ȱ
extends Enum<Ȱ> {
    public static final /* enum */ Ȱ LEFT = new Ȱ();
    private static final /* synthetic */ Ȱ[] ԏ;
    public static final /* enum */ Ȱ RIGHT = new Ȱ();

    static {
        ԏ = Ȱ.ʦ();
    }

    private Ȱ() {
        int n2 = n;
        Ȱ ȱ = this;
    }

    public static Ȱ[] values() {
        return (Ȱ[])ԏ.clone();
    }

    public static Ȱ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Ȱ.class, string2);
    }

    private static Ȱ[] ʦ() {
        Ȱ[] ȱArray = new Ȱ[2];
        ȱArray[3 ^ 3] = LEFT;
        ȱArray[4 ^ 5] = RIGHT;
        return ȱArray;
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

