/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class Ό
extends Enum<Ό> {
    public static final /* enum */ Ό JUMP;
    public static final /* enum */ Ό NEW_GRIM;
    public static final /* enum */ Ό VANILLA;
    private static final /* synthetic */ Ό[] ҹ;
    public static final /* enum */ Ό GRIM;

    static {
        VANILLA = new Ό();
        GRIM = new Ό();
        NEW_GRIM = new Ό();
        JUMP = new Ό();
        ҹ = Ό.ͽ();
    }

    public static Ό valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Ό.class, string2);
    }

    public static Ό[] values() {
        return (Ό[])ҹ.clone();
    }

    private Ό() {
        int n2 = n;
        Ό ό = this;
    }

    private static Ό[] ͽ() {
        Ό[] όArray = new Ό[4];
        όArray[3 >> 2] = VANILLA;
        όArray[5 >> 2] = GRIM;
        όArray[2] = NEW_GRIM;
        όArray[3] = JUMP;
        return όArray;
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

