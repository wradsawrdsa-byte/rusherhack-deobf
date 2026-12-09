/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

/*
 * Renamed from org.rusherhack.client.impl.ǜ
 */
public final class ǜ_0
extends Enum<ǜ_0> {
    public static final /* enum */ ǜ_0 OUT = new ǜ_0();
    private static final /* synthetic */ ǜ_0[] ӂ;
    public static final /* enum */ ǜ_0 IN = new ǜ_0();

    public static ǜ_0[] values() {
        return (ǜ_0[])ӂ.clone();
    }

    public static ǜ_0 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ǜ_0.class, string2);
    }

    private static ǜ_0[] Ǜ() {
        ǜ_0[] ǜ_0Array = new ǜ_0[2];
        ǜ_0Array[5 >> 3] = OUT;
        ǜ_0Array[5 >> 2] = IN;
        return ǜ_0Array;
    }

    static {
        ӂ = ǜ_0.Ǜ();
    }

    private ǜ_0() {
        int n2 = n;
        ǜ_0 ǜ_02 = this;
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

