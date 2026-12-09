/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

/*
 * Renamed from org.rusherhack.client.impl.й
 */
public final class й_0
extends Enum<й_0> {
    public static final /* enum */ й_0 VANILLA = new й_0();
    public static final /* enum */ й_0 SEQUENTIAL = new й_0();
    private static final /* synthetic */ й_0[] Ơ;

    static {
        Ơ = й_0.Ã();
    }

    private static й_0[] Ã() {
        й_0[] й_0Array = new й_0[2];
        й_0Array[5 >> 3] = VANILLA;
        й_0Array[5 >> 2] = SEQUENTIAL;
        return й_0Array;
    }

    public static й_0[] values() {
        return (й_0[])Ơ.clone();
    }

    public static й_0 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(й_0.class, string2);
    }

    private й_0() {
        int n2 = n;
        й_0 й_02 = this;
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

