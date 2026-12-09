/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

/*
 * Renamed from org.rusherhack.client.impl.ƙ
 */
public final class ƙ_0
extends Enum<ƙ_0> {
    private static final /* synthetic */ ƙ_0[] Հ;
    public static final /* enum */ ƙ_0 WHITELIST;
    public static final /* enum */ ƙ_0 ALL;
    public static final /* enum */ ƙ_0 BLACKLIST;

    static {
        BLACKLIST = new ƙ_0();
        WHITELIST = new ƙ_0();
        ALL = new ƙ_0();
        Հ = ƙ_0.ĵ();
    }

    private ƙ_0() {
        int n2 = n;
        ƙ_0 ƙ_02 = this;
    }

    public static ƙ_0[] values() {
        return (ƙ_0[])Հ.clone();
    }

    private static ƙ_0[] ĵ() {
        ƙ_0[] ƙ_0Array = new ƙ_0[3];
        ƙ_0Array[3 ^ 3] = BLACKLIST;
        ƙ_0Array[3 >> 1] = WHITELIST;
        ƙ_0Array[2] = ALL;
        return ƙ_0Array;
    }

    public static ƙ_0 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ƙ_0.class, string2);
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

