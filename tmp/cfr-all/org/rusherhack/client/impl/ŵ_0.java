/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

/*
 * Renamed from org.rusherhack.client.impl.ŵ
 */
public final class ŵ_0
extends Enum<ŵ_0> {
    public static final /* enum */ ŵ_0 VANILLA;
    public static final /* enum */ ŵ_0 NCP;
    private static final /* synthetic */ ŵ_0[] ӌ;

    private ŵ_0() {
        int n2 = n;
        ŵ_0 ŵ_02 = this;
    }

    public static ŵ_0 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ŵ_0.class, string2);
    }

    private static ŵ_0[] ɔ() {
        ŵ_0[] ŵ_0Array = new ŵ_0[2];
        ŵ_0Array[5 >> 3] = NCP;
        ŵ_0Array[3 >> 1] = VANILLA;
        return ŵ_0Array;
    }

    static {
        NCP = new ŵ_0();
        VANILLA = new ŵ_0();
        ӌ = ŵ_0.ɔ();
    }

    public static ŵ_0[] values() {
        return (ŵ_0[])ӌ.clone();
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

