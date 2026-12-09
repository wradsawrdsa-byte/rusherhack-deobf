/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class С
extends Enum<С> {
    public static final /* enum */ С NORMAL = new С();
    public static final /* enum */ С REPEL = new С();
    public static final /* enum */ С BUBBLE;
    public static final /* enum */ С GRAB;
    private static final /* synthetic */ С[] κ;

    public static С valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(С.class, string2);
    }

    private static С[] ˤ() {
        С[] сArray = new С[4];
        сArray[3 & 4] = NORMAL;
        сArray[4 ^ 5] = REPEL;
        сArray[2] = GRAB;
        сArray[3] = BUBBLE;
        return сArray;
    }

    static {
        GRAB = new С();
        BUBBLE = new С();
        κ = С.ˤ();
    }

    public static С[] values() {
        return (С[])κ.clone();
    }

    private С() {
        int n2 = n;
        С с = this;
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

