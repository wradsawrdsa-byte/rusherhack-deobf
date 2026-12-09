/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class Ձ
extends Enum<Ձ> {
    public static final /* enum */ Ձ ALL = new Ձ();
    public static final /* enum */ Ձ RANDOM = new Ձ();
    private static final /* synthetic */ Ձ[] ů;

    private Ձ() {
        int n2 = n;
        Ձ ձ = this;
    }

    static {
        ů = Ձ.ӆ();
    }

    public static Ձ[] values() {
        return (Ձ[])ů.clone();
    }

    public static Ձ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Ձ.class, string2);
    }

    private static Ձ[] ӆ() {
        Ձ[] ձArray = new Ձ[2];
        ձArray[5 >> 3] = ALL;
        ձArray[3 & 5] = RANDOM;
        return ձArray;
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

