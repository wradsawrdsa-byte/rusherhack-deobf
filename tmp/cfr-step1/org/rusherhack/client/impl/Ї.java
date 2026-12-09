/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class Ї
extends Enum<Ї> {
    public static final /* enum */ Ї ORES;
    public static final /* enum */ Ї LIQUID_MOTION;
    private static final /* synthetic */ Ї[] K;
    public static final /* enum */ Ї PALETTE;

    static {
        PALETTE = new Ї();
        ORES = new Ї();
        LIQUID_MOTION = new Ї();
        K = Ї.ç();
    }

    public static Ї[] values() {
        return (Ї[])K.clone();
    }

    public static Ї valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Ї.class, string2);
    }

    private static Ї[] ç() {
        Ї[] їArray = new Ї[3];
        їArray[5 >> 3] = PALETTE;
        їArray[3 & 5] = ORES;
        їArray[2] = LIQUID_MOTION;
        return їArray;
    }

    private Ї() {
        int n2 = n;
        Ї ї = this;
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

