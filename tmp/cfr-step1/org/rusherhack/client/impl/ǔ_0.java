/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

/*
 * Renamed from org.rusherhack.client.impl.ǔ
 */
public final class ǔ_0
extends Enum<ǔ_0> {
    private static final /* synthetic */ ǔ_0[] ӹ;
    public static final /* enum */ ǔ_0 BLACKLIST;
    public static final /* enum */ ǔ_0 ALL;
    public static final /* enum */ ǔ_0 WHITELIST;

    public static ǔ_0[] values() {
        return (ǔ_0[])ӹ.clone();
    }

    static {
        ALL = new ǔ_0();
        BLACKLIST = new ǔ_0();
        WHITELIST = new ǔ_0();
        ӹ = ǔ_0.ň();
    }

    public static ǔ_0 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ǔ_0.class, string2);
    }

    private ǔ_0() {
        int n2 = n;
        ǔ_0 ǔ_02 = this;
    }

    private static ǔ_0[] ň() {
        ǔ_0[] ǔ_0Array = new ǔ_0[3];
        ǔ_0Array[2 & 5] = ALL;
        ǔ_0Array[4 ^ 5] = BLACKLIST;
        ǔ_0Array[2] = WHITELIST;
        return ǔ_0Array;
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

