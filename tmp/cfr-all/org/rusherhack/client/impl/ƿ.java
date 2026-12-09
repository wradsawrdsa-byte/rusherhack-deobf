/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class ƿ
extends Enum<ƿ> {
    public static final /* enum */ ƿ SOLID = new ƿ();
    public static final /* enum */ ƿ BOUNCY;
    public static final /* enum */ ƿ DOLPHIN;
    private static final /* synthetic */ ƿ[] Ӌ;
    public static final /* enum */ ƿ STRICT;

    public static ƿ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ƿ.class, string2);
    }

    private ƿ() {
        int n2 = n;
        ƿ ƿ2 = this;
    }

    public static ƿ[] values() {
        return (ƿ[])Ӌ.clone();
    }

    private static ƿ[] ϡ() {
        ƿ[] ƿArray = new ƿ[4];
        ƿArray[5 >> 3] = SOLID;
        ƿArray[4 ^ 5] = STRICT;
        ƿArray[2] = DOLPHIN;
        ƿArray[3] = BOUNCY;
        return ƿArray;
    }

    static {
        STRICT = new ƿ();
        DOLPHIN = new ƿ();
        BOUNCY = new ƿ();
        Ӌ = ƿ.ϡ();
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

