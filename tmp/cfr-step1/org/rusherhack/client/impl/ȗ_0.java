/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

/*
 * Renamed from org.rusherhack.client.impl.ȗ
 */
public final class ȗ_0
extends Enum<ȗ_0> {
    public static final /* enum */ ȗ_0 FURTHEST = new ȗ_0();
    public static final /* enum */ ȗ_0 HIGHEST;
    public static final /* enum */ ȗ_0 LOWEST;
    private static final /* synthetic */ ȗ_0[] ԣ;

    public static ȗ_0[] values() {
        return (ȗ_0[])ԣ.clone();
    }

    private static ȗ_0[] ÿ() {
        ȗ_0[] ȗ_0Array = new ȗ_0[3];
        ȗ_0Array[3 & 4] = FURTHEST;
        ȗ_0Array[3 >> 1] = LOWEST;
        ȗ_0Array[2] = HIGHEST;
        return ȗ_0Array;
    }

    static {
        LOWEST = new ȗ_0();
        HIGHEST = new ȗ_0();
        ԣ = ȗ_0.ÿ();
    }

    private ȗ_0() {
        int n2 = n;
        ȗ_0 ȗ_02 = this;
    }

    public static ȗ_0 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ȗ_0.class, string2);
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

