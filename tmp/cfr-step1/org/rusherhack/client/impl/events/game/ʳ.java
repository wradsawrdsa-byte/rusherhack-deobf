/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.events.game;

public final class ʳ
extends Enum<ʳ> {
    public static final /* enum */ ʳ WATER;
    public static final /* enum */ ʳ ENTITY;
    private static final /* synthetic */ ʳ[] Ӧ;
    public static final /* enum */ ʳ BLOCK;

    static {
        ENTITY = new ʳ();
        BLOCK = new ʳ();
        WATER = new ʳ();
        Ӧ = ʳ.Է();
    }

    private static ʳ[] Է() {
        ʳ[] ʳArray = new ʳ[3];
        ʳArray[3 & 4] = ENTITY;
        ʳArray[3 & 5] = BLOCK;
        ʳArray[2] = WATER;
        return ʳArray;
    }

    public static ʳ[] values() {
        return (ʳ[])Ӧ.clone();
    }

    public static ʳ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ʳ.class, string2);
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

