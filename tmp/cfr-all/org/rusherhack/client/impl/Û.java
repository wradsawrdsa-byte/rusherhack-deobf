/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class Û
extends Enum<Û> {
    public static final /* enum */ Û SHORT;
    private static final /* synthetic */ Û[] d;
    public static final /* enum */ Û LONG;

    private Û() {
        int n2 = n;
        Û û = this;
    }

    public static Û valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Û.class, string2);
    }

    public static Û[] values() {
        return (Û[])d.clone();
    }

    static {
        LONG = new Û();
        SHORT = new Û();
        d = Û.ξ();
    }

    private static Û[] ξ() {
        Û[] ûArray = new Û[2];
        ûArray[3 >> 2] = LONG;
        ûArray[5 >> 2] = SHORT;
        return ûArray;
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

