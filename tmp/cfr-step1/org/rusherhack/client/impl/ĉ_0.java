/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

/*
 * Renamed from org.rusherhack.client.impl.ĉ
 */
public final class ĉ_0
extends Enum<ĉ_0> {
    public static final /* enum */ ĉ_0 VANILLA = new ĉ_0();
    public static final /* enum */ ĉ_0 ALTERNATE;
    private static final /* synthetic */ ĉ_0[] Ҍ;
    public static final /* enum */ ĉ_0 SEQUENTIAL;
    public static final /* enum */ ĉ_0 INSTANT;

    static {
        SEQUENTIAL = new ĉ_0();
        ALTERNATE = new ĉ_0();
        INSTANT = new ĉ_0();
        Ҍ = ĉ_0.Ë();
    }

    private static ĉ_0[] Ë() {
        ĉ_0[] ĉ_0Array = new ĉ_0[4];
        ĉ_0Array[2 & 5] = VANILLA;
        ĉ_0Array[3 & 5] = SEQUENTIAL;
        ĉ_0Array[2] = ALTERNATE;
        ĉ_0Array[3] = INSTANT;
        return ĉ_0Array;
    }

    public static ĉ_0 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ĉ_0.class, string2);
    }

    private ĉ_0() {
        int n2 = n;
        ĉ_0 ĉ_02 = this;
    }

    public static ĉ_0[] values() {
        return (ĉ_0[])Ҍ.clone();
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

