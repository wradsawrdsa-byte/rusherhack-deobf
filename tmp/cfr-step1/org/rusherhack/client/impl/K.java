/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class K
extends Enum<K> {
    public static final /* enum */ K ALL;
    private static final /* synthetic */ K[] B;
    public static final /* enum */ K SIMILAR;
    public static final /* enum */ K OFF;

    public static K[] values() {
        return (K[])B.clone();
    }

    public static K valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(K.class, string2);
    }

    private K() {
        int n2 = n;
        K k = this;
    }

    private static K[] ҿ() {
        K[] kArray = new K[3];
        kArray[5 >> 3] = OFF;
        kArray[4 ^ 5] = SIMILAR;
        kArray[2] = ALL;
        return kArray;
    }

    static {
        OFF = new K();
        SIMILAR = new K();
        ALL = new K();
        B = K.ҿ();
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

