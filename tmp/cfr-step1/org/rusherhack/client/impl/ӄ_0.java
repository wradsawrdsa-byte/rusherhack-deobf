/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

/*
 * Renamed from org.rusherhack.client.impl.ӄ
 */
public final class ӄ_0
extends Enum<ӄ_0> {
    private static final /* synthetic */ ӄ_0[] Ɏ;
    public static final /* enum */ ӄ_0 FULL;
    public static final /* enum */ ӄ_0 CUT;
    public static final /* enum */ ӄ_0 OFF;

    private ӄ_0() {
        int n2 = n;
        ӄ_0 ӄ_02 = this;
    }

    public static ӄ_0[] values() {
        return (ӄ_0[])Ɏ.clone();
    }

    public static ӄ_0 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ӄ_0.class, string2);
    }

    private static ӄ_0[] Ʌ() {
        ӄ_0[] ӄ_0Array = new ӄ_0[3];
        ӄ_0Array[2 & 5] = OFF;
        ӄ_0Array[3 >> 1] = FULL;
        ӄ_0Array[2] = CUT;
        return ӄ_0Array;
    }

    static {
        OFF = new ӄ_0();
        FULL = new ӄ_0();
        CUT = new ӄ_0();
        Ɏ = ӄ_0.Ʌ();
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

