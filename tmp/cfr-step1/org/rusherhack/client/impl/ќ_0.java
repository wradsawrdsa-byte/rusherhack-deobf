/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

/*
 * Renamed from org.rusherhack.client.impl.ќ
 */
public final class ќ_0
extends Enum<ќ_0> {
    public static final /* enum */ ќ_0 LINES = new ќ_0();
    private static final /* synthetic */ ќ_0[] ъ;
    public static final /* enum */ ќ_0 QUADS = new ќ_0();

    public static ќ_0[] values() {
        return (ќ_0[])ъ.clone();
    }

    static {
        ъ = ќ_0.ј();
    }

    private ќ_0() {
        int n2 = n;
        ќ_0 ќ_02 = this;
    }

    public static ќ_0 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ќ_0.class, string2);
    }

    private static ќ_0[] ј() {
        ќ_0[] ќ_0Array = new ќ_0[2];
        ќ_0Array[5 >> 3] = LINES;
        ќ_0Array[4 ^ 5] = QUADS;
        return ќ_0Array;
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

