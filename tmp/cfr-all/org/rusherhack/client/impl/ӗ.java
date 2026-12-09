/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class ӗ
extends Enum<ӗ> {
    public static final /* enum */ ӗ VERTICAL = new ӗ();
    public static final /* enum */ ӗ HORIZONTAL = new ӗ();
    private static final /* synthetic */ ӗ[] И;

    private static ӗ[] ո() {
        ӗ[] ӗArray = new ӗ[2];
        ӗArray[3 ^ 3] = VERTICAL;
        ӗArray[3 & 5] = HORIZONTAL;
        return ӗArray;
    }

    private ӗ() {
        int n2 = n;
        ӗ ӗ2 = this;
    }

    static {
        И = ӗ.ո();
    }

    public static ӗ[] values() {
        return (ӗ[])И.clone();
    }

    public static ӗ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ӗ.class, string2);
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

