/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

/*
 * Renamed from org.rusherhack.client.impl.է
 */
public final class է_0
extends Enum<է_0> {
    public static final /* enum */ է_0 NONE;
    private static final /* synthetic */ է_0[] ý;
    public static final /* enum */ է_0 COORDS;
    public static final /* enum */ է_0 DISTANCE;

    private է_0() {
        int n2 = n;
        է_0 է_02 = this;
    }

    public static է_0[] values() {
        return (է_0[])ý.clone();
    }

    private static է_0[] ů() {
        է_0[] է_0Array = new է_0[3];
        է_0Array[3 >> 2] = COORDS;
        է_0Array[3 >> 1] = DISTANCE;
        է_0Array[2] = NONE;
        return է_0Array;
    }

    static {
        COORDS = new է_0();
        DISTANCE = new է_0();
        NONE = new է_0();
        ý = է_0.ů();
    }

    public static է_0 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(է_0.class, string2);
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

