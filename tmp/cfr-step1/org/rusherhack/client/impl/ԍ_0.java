/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

/*
 * Renamed from org.rusherhack.client.impl.ԍ
 */
public final class ԍ_0
extends Enum<ԍ_0> {
    private static final /* synthetic */ ԍ_0[] σ;
    public static final /* enum */ ԍ_0 IN_GAME;
    public static final /* enum */ ԍ_0 REAL_LIFE;

    private ԍ_0() {
        int n2 = n;
        ԍ_0 ԍ_02 = this;
    }

    public static ԍ_0 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ԍ_0.class, string2);
    }

    private static ԍ_0[] ȟ() {
        ԍ_0[] ԍ_0Array = new ԍ_0[2];
        ԍ_0Array[3 ^ 3] = REAL_LIFE;
        ԍ_0Array[2 ^ 3] = IN_GAME;
        return ԍ_0Array;
    }

    static {
        REAL_LIFE = new ԍ_0();
        IN_GAME = new ԍ_0();
        σ = ԍ_0.ȟ();
    }

    public static ԍ_0[] values() {
        return (ԍ_0[])σ.clone();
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

