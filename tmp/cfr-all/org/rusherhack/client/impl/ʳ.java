/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class ʳ
extends Enum<ʳ> {
    private static final /* synthetic */ ʳ[] Ұ;
    public static final /* enum */ ʳ MACRO;
    public static final /* enum */ ʳ ACTIVE;
    public static final /* enum */ ʳ UNTIL_MOVE;

    public static ʳ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ʳ.class, string2);
    }

    public static ʳ[] values() {
        return (ʳ[])Ұ.clone();
    }

    static {
        ACTIVE = new ʳ();
        UNTIL_MOVE = new ʳ();
        MACRO = new ʳ();
        Ұ = ʳ.ɼ();
    }

    private static ʳ[] ɼ() {
        ʳ[] ʳArray = new ʳ[3];
        ʳArray[3 >> 2] = ACTIVE;
        ʳArray[3 & 5] = UNTIL_MOVE;
        ʳArray[2] = MACRO;
        return ʳArray;
    }

    private ʳ() {
        int n2 = n;
        ʳ ʳ2 = this;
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

