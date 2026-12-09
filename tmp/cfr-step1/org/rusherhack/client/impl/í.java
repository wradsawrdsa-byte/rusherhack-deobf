/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class í
extends Enum<í> {
    public static final /* enum */ í BARITONE;
    private static final /* synthetic */ í[] Ҁ;
    public static final /* enum */ í NORMAL;

    private í() {
        int n2 = n;
        í í2 = this;
    }

    static {
        NORMAL = new í();
        BARITONE = new í();
        Ҁ = í.Ѧ();
    }

    private static í[] Ѧ() {
        í[] íArray = new í[2];
        íArray[3 >> 2] = NORMAL;
        íArray[3 >> 1] = BARITONE;
        return íArray;
    }

    public static í[] values() {
        return (í[])Ҁ.clone();
    }

    public static í valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(í.class, string2);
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

