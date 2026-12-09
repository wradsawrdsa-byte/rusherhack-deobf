/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

/*
 * Renamed from org.rusherhack.client.impl.ȃ
 */
public final class ȃ_0
extends Enum<ȃ_0> {
    private static final /* synthetic */ ȃ_0[] Ւ;
    public static final /* enum */ ȃ_0 NORMAL = new ȃ_0();
    public static final /* enum */ ȃ_0 HEALTH = new ȃ_0();

    private ȃ_0() {
        int n2 = n;
        ȃ_0 ȃ_02 = this;
    }

    private static ȃ_0[] ü() {
        ȃ_0[] ȃ_0Array = new ȃ_0[2];
        ȃ_0Array[3 & 4] = NORMAL;
        ȃ_0Array[2 ^ 3] = HEALTH;
        return ȃ_0Array;
    }

    static {
        Ւ = ȃ_0.ü();
    }

    public static ȃ_0[] values() {
        return (ȃ_0[])Ւ.clone();
    }

    public static ȃ_0 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ȃ_0.class, string2);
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

