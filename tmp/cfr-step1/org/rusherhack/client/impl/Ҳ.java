/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class Ҳ
extends Enum<Ҳ> {
    public static final /* enum */ Ҳ CUSTOM;
    public static final /* enum */ Ҳ TWELVE;
    public static final /* enum */ Ҳ TWENTY_FOUR;
    private static final /* synthetic */ Ҳ[] в;

    public static Ҳ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Ҳ.class, string2);
    }

    static {
        TWELVE = new Ҳ();
        TWENTY_FOUR = new Ҳ();
        CUSTOM = new Ҳ();
        в = Ҳ.ʓ();
    }

    private Ҳ() {
        int n2 = n;
        Ҳ ҳ = this;
    }

    private static Ҳ[] ʓ() {
        Ҳ[] ҳArray = new Ҳ[3];
        ҳArray[3 >> 2] = TWELVE;
        ҳArray[5 >> 2] = TWENTY_FOUR;
        ҳArray[2] = CUSTOM;
        return ҳArray;
    }

    public static Ҳ[] values() {
        return (Ҳ[])в.clone();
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

