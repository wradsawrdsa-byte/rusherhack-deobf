/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class Ƴ
extends Enum<Ƴ> {
    private static final /* synthetic */ Ƴ[] Ȋ;
    public static final /* enum */ Ƴ LINES;
    public static final /* enum */ Ƴ FILL;
    public static final /* enum */ Ƴ OUTLINE;

    public static Ƴ[] values() {
        return (Ƴ[])Ȋ.clone();
    }

    static {
        FILL = new Ƴ();
        OUTLINE = new Ƴ();
        LINES = new Ƴ();
        Ȋ = Ƴ.F();
    }

    private Ƴ() {
        int n2 = n;
        Ƴ ƴ = this;
    }

    private static Ƴ[] F() {
        Ƴ[] ƴArray = new Ƴ[3];
        ƴArray[3 ^ 3] = FILL;
        ƴArray[3 & 5] = OUTLINE;
        ƴArray[2] = LINES;
        return ƴArray;
    }

    public static Ƴ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Ƴ.class, string2);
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

