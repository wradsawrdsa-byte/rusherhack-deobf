/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.events.game;

public final class ɇ
extends Enum<ɇ> {
    private static final /* synthetic */ ɇ[] Ȑ;
    public static final /* enum */ ɇ RAINSNOW = new ɇ();
    public static final /* enum */ ɇ THUNDER = new ɇ();

    static {
        Ȑ = ɇ.ə();
    }

    private static ɇ[] ə() {
        ɇ[] ɇArray = new ɇ[2];
        ɇArray[3 >> 2] = RAINSNOW;
        ɇArray[4 ^ 5] = THUNDER;
        return ɇArray;
    }

    private ɇ() {
        int n2 = n;
        ɇ ɇ2 = this;
    }

    public static ɇ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ɇ.class, string2);
    }

    public static ɇ[] values() {
        return (ɇ[])Ȑ.clone();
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

