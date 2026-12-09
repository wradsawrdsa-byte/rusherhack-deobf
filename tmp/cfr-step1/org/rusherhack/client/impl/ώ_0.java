/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

/*
 * Renamed from org.rusherhack.client.impl.ώ
 */
public final class ώ_0
extends Enum<ώ_0> {
    public static final /* enum */ ώ_0 HORIZONTAL;
    private static final /* synthetic */ ώ_0[] ŏ;
    public static final /* enum */ ώ_0 VERTICAL;
    private static String[] Д;

    public static ώ_0[] values() {
        return (ώ_0[])ŏ.clone();
    }

    public static ώ_0 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ώ_0.class, string2);
    }

    private ώ_0() {
        int n2 = n;
        ώ_0 ώ_02 = this;
    }

    private static ώ_0[] ǽ() {
        ώ_0[] ώ_0Array = new ώ_0[2];
        ώ_0Array[3 & 4] = HORIZONTAL;
        ώ_0Array[3 & 5] = VERTICAL;
        return ώ_0Array;
    }

    static {
        if (ώ_0.ĥ() != null) {
            ώ_0.Ϗ(new String[3]);
        }
        HORIZONTAL = new ώ_0();
        VERTICAL = new ώ_0();
        ŏ = ώ_0.ǽ();
    }

    public static void Ϗ(String[] stringArray) {
        Д = stringArray;
    }

    public static String[] ĥ() {
        return Д;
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

