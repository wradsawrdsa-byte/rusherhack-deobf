/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

/*
 * Renamed from org.rusherhack.client.impl.ы
 */
public final class ы_0
extends Enum<ы_0> {
    public static final /* enum */ ы_0 WHITELIST;
    private static final /* synthetic */ ы_0[] թ;
    public static final /* enum */ ы_0 BLACKLIST;

    private static ы_0[] θ() {
        ы_0[] ы_0Array = new ы_0[2];
        ы_0Array[3 & 4] = BLACKLIST;
        ы_0Array[2 ^ 3] = WHITELIST;
        return ы_0Array;
    }

    public static ы_0[] values() {
        return (ы_0[])թ.clone();
    }

    public static ы_0 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ы_0.class, string2);
    }

    static {
        BLACKLIST = new ы_0();
        WHITELIST = new ы_0();
        թ = ы_0.θ();
    }

    private ы_0() {
        int n2 = n;
        ы_0 ы_02 = this;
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

