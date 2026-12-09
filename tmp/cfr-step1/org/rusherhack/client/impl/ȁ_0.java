/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

/*
 * Renamed from org.rusherhack.client.impl.ȁ
 */
public final class ȁ_0
extends Enum<ȁ_0> {
    public static final /* enum */ ȁ_0 DELAY;
    public static final /* enum */ ȁ_0 SPOOF;
    private static final /* synthetic */ ȁ_0[] Q;

    public static ȁ_0[] values() {
        return (ȁ_0[])Q.clone();
    }

    public static ȁ_0 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ȁ_0.class, string2);
    }

    private ȁ_0() {
        int n2 = n;
        ȁ_0 ȁ_02 = this;
    }

    static {
        SPOOF = new ȁ_0();
        DELAY = new ȁ_0();
        Q = ȁ_0.Σ();
    }

    private static ȁ_0[] Σ() {
        ȁ_0[] ȁ_0Array = new ȁ_0[2];
        ȁ_0Array[2 & 5] = SPOOF;
        ȁ_0Array[4 ^ 5] = DELAY;
        return ȁ_0Array;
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

