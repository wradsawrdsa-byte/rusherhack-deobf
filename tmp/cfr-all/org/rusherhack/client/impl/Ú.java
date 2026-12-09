/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class Ú
extends Enum<Ú> {
    public static final /* enum */ Ú MACRO;
    public static final /* enum */ Ú ACTIVE;
    private static final /* synthetic */ Ú[] C;

    private static Ú[] ϙ() {
        Ú[] úArray = new Ú[2];
        úArray[3 & 4] = ACTIVE;
        úArray[4 ^ 5] = MACRO;
        return úArray;
    }

    private Ú() {
        int n2 = n;
        Ú ú = this;
    }

    public static Ú[] values() {
        return (Ú[])C.clone();
    }

    static {
        ACTIVE = new Ú();
        MACRO = new Ú();
        C = Ú.ϙ();
    }

    public static Ú valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Ú.class, string2);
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

