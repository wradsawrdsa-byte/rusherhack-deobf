/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

/*
 * Renamed from org.rusherhack.client.impl.ӯ
 */
public final class ӯ_0
extends Enum<ӯ_0> {
    public static final /* enum */ ӯ_0 VANILLA = new ӯ_0();
    private static final /* synthetic */ ӯ_0[] Ń;
    public static final /* enum */ ӯ_0 SEQUENTIAL = new ӯ_0();

    public static ӯ_0 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ӯ_0.class, string2);
    }

    static {
        Ń = ӯ_0.ɕ();
    }

    private static ӯ_0[] ɕ() {
        ӯ_0[] ӯ_0Array = new ӯ_0[2];
        ӯ_0Array[5 >> 3] = VANILLA;
        ӯ_0Array[5 >> 2] = SEQUENTIAL;
        return ӯ_0Array;
    }

    public static ӯ_0[] values() {
        return (ӯ_0[])Ń.clone();
    }

    private ӯ_0() {
        int n2 = n;
        ӯ_0 ӯ_02 = this;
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

