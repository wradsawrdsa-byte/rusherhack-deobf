/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class Ɂ
extends Enum<Ɂ> {
    public static final /* enum */ Ɂ NORMAL = new Ɂ();
    public static final /* enum */ Ɂ PACKET = new Ɂ();
    private static final /* synthetic */ Ɂ[] й;

    static {
        й = Ɂ.ʸ();
    }

    public static Ɂ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Ɂ.class, string2);
    }

    private static Ɂ[] ʸ() {
        Ɂ[] ɂArray = new Ɂ[2];
        ɂArray[3 >> 2] = NORMAL;
        ɂArray[3 >> 1] = PACKET;
        return ɂArray;
    }

    public static Ɂ[] values() {
        return (Ɂ[])й.clone();
    }

    private Ɂ() {
        int n2 = n;
        Ɂ ɂ = this;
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

