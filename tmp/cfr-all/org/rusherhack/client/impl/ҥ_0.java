/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

/*
 * Renamed from org.rusherhack.client.impl.ҥ
 */
public final class ҥ_0
extends Enum<ҥ_0> {
    private static final /* synthetic */ ҥ_0[] Է;
    public static final /* enum */ ҥ_0 SEQUENTIAL;
    public static final /* enum */ ҥ_0 VANILLA;

    private static ҥ_0[] ť() {
        ҥ_0[] ҥ_0Array = new ҥ_0[2];
        ҥ_0Array[3 ^ 3] = VANILLA;
        ҥ_0Array[3 >> 1] = SEQUENTIAL;
        return ҥ_0Array;
    }

    public static ҥ_0[] values() {
        return (ҥ_0[])Է.clone();
    }

    public static ҥ_0 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ҥ_0.class, string2);
    }

    private ҥ_0() {
        int n2 = n;
        ҥ_0 ҥ_02 = this;
    }

    static {
        VANILLA = new ҥ_0();
        SEQUENTIAL = new ҥ_0();
        Է = ҥ_0.ť();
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

