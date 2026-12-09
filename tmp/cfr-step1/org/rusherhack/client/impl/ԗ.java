/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class ԗ
extends Enum<ԗ> {
    public static final /* enum */ ԗ HIGHEST;
    public static final /* enum */ ԗ CLOSEST;
    public static final /* enum */ ԗ FASTEST;
    private static final /* synthetic */ ԗ[] Ƨ;

    private ԗ() {
        int n2 = n;
        ԗ ԗ2 = this;
    }

    public static ԗ[] values() {
        return (ԗ[])Ƨ.clone();
    }

    static {
        CLOSEST = new ԗ();
        HIGHEST = new ԗ();
        FASTEST = new ԗ();
        Ƨ = ԗ.Ύ();
    }

    public static ԗ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ԗ.class, string2);
    }

    private static ԗ[] Ύ() {
        ԗ[] ԗArray = new ԗ[3];
        ԗArray[5 >> 3] = CLOSEST;
        ԗArray[3 >> 1] = HIGHEST;
        ԗArray[2] = FASTEST;
        return ԗArray;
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

