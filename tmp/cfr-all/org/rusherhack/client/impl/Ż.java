/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class Ż
extends Enum<Ż> {
    public static final /* enum */ Ż PULLING;
    public static final /* enum */ Ż PUTTING;
    private static final /* synthetic */ Ż[] Ʌ;
    public static final /* enum */ Ż IDLING;

    private Ż() {
        int n2 = n;
        Ż ż = this;
    }

    public static Ż[] values() {
        return (Ż[])Ʌ.clone();
    }

    public static Ż valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Ż.class, string2);
    }

    private static Ż[] ϗ() {
        Ż[] żArray = new Ż[3];
        żArray[3 >> 2] = IDLING;
        żArray[4 ^ 5] = PUTTING;
        żArray[2] = PULLING;
        return żArray;
    }

    static {
        IDLING = new Ż();
        PUTTING = new Ż();
        PULLING = new Ż();
        Ʌ = Ż.ϗ();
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

