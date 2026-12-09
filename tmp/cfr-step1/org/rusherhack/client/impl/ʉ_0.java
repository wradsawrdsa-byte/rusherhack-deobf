/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

/*
 * Renamed from org.rusherhack.client.impl.ʉ
 */
public final class ʉ_0
extends Enum<ʉ_0> {
    public static final /* enum */ ʉ_0 HIDE;
    public static final /* enum */ ʉ_0 STACK;
    private static final /* synthetic */ ʉ_0[] ʕ;

    public static ʉ_0 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ʉ_0.class, string2);
    }

    static {
        STACK = new ʉ_0();
        HIDE = new ʉ_0();
        ʕ = ʉ_0.Ԗ();
    }

    private ʉ_0() {
        int n2 = n;
        ʉ_0 ʉ_02 = this;
    }

    public static ʉ_0[] values() {
        return (ʉ_0[])ʕ.clone();
    }

    private static ʉ_0[] Ԗ() {
        ʉ_0[] ʉ_0Array = new ʉ_0[2];
        ʉ_0Array[3 >> 2] = STACK;
        ʉ_0Array[3 >> 1] = HIDE;
        return ʉ_0Array;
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

