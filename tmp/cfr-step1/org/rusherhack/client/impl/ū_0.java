/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

/*
 * Renamed from org.rusherhack.client.impl.ū
 */
public final class ū_0
extends Enum<ū_0> {
    private static final /* synthetic */ ū_0[] A;
    public static final /* enum */ ū_0 BOTTOM = new ū_0();
    public static final /* enum */ ū_0 TOP = new ū_0();

    private ū_0() {
        int n2 = n;
        ū_0 ū_02 = this;
    }

    static {
        A = ū_0.ϡ();
    }

    public static ū_0[] values() {
        return (ū_0[])A.clone();
    }

    private static ū_0[] ϡ() {
        ū_0[] ū_0Array = new ū_0[2];
        ū_0Array[3 & 4] = BOTTOM;
        ū_0Array[2 ^ 3] = TOP;
        return ū_0Array;
    }

    public static ū_0 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ū_0.class, string2);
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

