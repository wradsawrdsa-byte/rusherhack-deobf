/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

/*
 * Renamed from org.rusherhack.client.impl.ք
 */
public final class ք_0
extends Enum<ք_0> {
    public static final /* enum */ ք_0 RANDOM;
    private static final /* synthetic */ ք_0[] ɯ;
    public static final /* enum */ ք_0 IN_ORDER;

    public static ք_0 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ք_0.class, string2);
    }

    static {
        IN_ORDER = new ք_0();
        RANDOM = new ք_0();
        ɯ = ք_0.л();
    }

    private static ք_0[] л() {
        ք_0[] ք_0Array = new ք_0[2];
        ք_0Array[2 & 5] = IN_ORDER;
        ք_0Array[3 & 5] = RANDOM;
        return ք_0Array;
    }

    public static ք_0[] values() {
        return (ք_0[])ɯ.clone();
    }

    private ք_0() {
        int n2 = n;
        ք_0 ք_02 = this;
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

