/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

/*
 * Renamed from org.rusherhack.client.impl.ҳ
 */
public final class ҳ_0
extends Enum<ҳ_0> {
    private static final /* synthetic */ ҳ_0[] ȼ;
    public static final /* enum */ ҳ_0 NORMAL = new ҳ_0();
    public static final /* enum */ ҳ_0 FILL = new ҳ_0();

    public static ҳ_0 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ҳ_0.class, string2);
    }

    public static ҳ_0[] values() {
        return (ҳ_0[])ȼ.clone();
    }

    static {
        ȼ = ҳ_0.Ě();
    }

    private ҳ_0() {
        int n2 = n;
        ҳ_0 ҳ_02 = this;
    }

    private static ҳ_0[] Ě() {
        ҳ_0[] ҳ_0Array = new ҳ_0[2];
        ҳ_0Array[5 >> 3] = NORMAL;
        ҳ_0Array[2 ^ 3] = FILL;
        return ҳ_0Array;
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

