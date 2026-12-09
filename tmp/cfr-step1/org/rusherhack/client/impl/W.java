/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class W
extends Enum<W> {
    public static final /* enum */ W OFF;
    private static final /* synthetic */ W[] ӝ;
    public static final /* enum */ W JUMP;
    public static final /* enum */ W AIM;

    private W() {
        int n2 = n;
        W w = this;
    }

    static {
        AIM = new W();
        JUMP = new W();
        OFF = new W();
        ӝ = W.Ε();
    }

    public static W valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(W.class, string2);
    }

    public static W[] values() {
        return (W[])ӝ.clone();
    }

    private static W[] Ε() {
        W[] wArray = new W[3];
        wArray[5 >> 3] = AIM;
        wArray[3 >> 1] = JUMP;
        wArray[2] = OFF;
        return wArray;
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

