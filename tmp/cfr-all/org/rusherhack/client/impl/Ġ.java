/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class Ġ
extends Enum<Ġ> {
    public static final /* enum */ Ġ PLACE;
    private static final /* synthetic */ Ġ[] ç;
    public static final /* enum */ Ġ EXPLODE;

    static {
        EXPLODE = new Ġ();
        PLACE = new Ġ();
        ç = Ġ.ʭ();
    }

    public static Ġ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Ġ.class, string2);
    }

    private static Ġ[] ʭ() {
        Ġ[] ġArray = new Ġ[2];
        ġArray[3 & 4] = EXPLODE;
        ġArray[4 ^ 5] = PLACE;
        return ġArray;
    }

    private Ġ() {
        int n2 = n;
        Ġ ġ = this;
    }

    public static Ġ[] values() {
        return (Ġ[])ç.clone();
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

