/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

/*
 * Renamed from org.rusherhack.client.impl.ԃ
 */
public final class ԃ_0
extends Enum<ԃ_0> {
    private static final /* synthetic */ ԃ_0[] ł;
    public static final /* enum */ ԃ_0 COMBINED;
    public static final /* enum */ ԃ_0 DIFFERENTIATE;
    public static final /* enum */ ԃ_0 SEPARATED;
    public static final /* enum */ ԃ_0 OFF;

    private ԃ_0() {
        int n2 = n;
        ԃ_0 ԃ_02 = this;
    }

    private static ԃ_0[] Ƌ() {
        ԃ_0[] ԃ_0Array = new ԃ_0[4];
        ԃ_0Array[5 >> 3] = OFF;
        ԃ_0Array[5 >> 2] = SEPARATED;
        ԃ_0Array[2] = COMBINED;
        ԃ_0Array[3] = DIFFERENTIATE;
        return ԃ_0Array;
    }

    public static ԃ_0[] values() {
        return (ԃ_0[])ł.clone();
    }

    public static ԃ_0 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ԃ_0.class, string2);
    }

    static {
        OFF = new ԃ_0();
        SEPARATED = new ԃ_0();
        COMBINED = new ԃ_0();
        DIFFERENTIATE = new ԃ_0();
        ł = ԃ_0.Ƌ();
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

