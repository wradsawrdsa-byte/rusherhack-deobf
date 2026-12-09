/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class Ư
extends Enum<Ư> {
    public static final /* enum */ Ư REMOVE = new Ư();
    private static final /* synthetic */ Ư[] ù;
    public static final /* enum */ Ư FLY = new Ư();

    static {
        ù = Ư.ʤ();
    }

    public static Ư[] values() {
        return (Ư[])ù.clone();
    }

    public static Ư valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Ư.class, string2);
    }

    private static Ư[] ʤ() {
        Ư[] ưArray = new Ư[2];
        ưArray[3 & 4] = REMOVE;
        ưArray[3 & 5] = FLY;
        return ưArray;
    }

    private Ư() {
        int n2 = n;
        Ư ư = this;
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

