/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

/*
 * Renamed from org.rusherhack.client.impl.ε
 */
public final class ε_0
extends Enum<ε_0> {
    public static final /* enum */ ε_0 SEQUENTIAL;
    public static final /* enum */ ε_0 VANILLA;
    private static final /* synthetic */ ε_0[] ʇ;

    public static ε_0[] values() {
        return (ε_0[])ʇ.clone();
    }

    public static ε_0 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ε_0.class, string2);
    }

    private static ε_0[] Υ() {
        ε_0[] ε_0Array = new ε_0[2];
        ε_0Array[5 >> 3] = VANILLA;
        ε_0Array[4 ^ 5] = SEQUENTIAL;
        return ε_0Array;
    }

    static {
        VANILLA = new ε_0();
        SEQUENTIAL = new ε_0();
        ʇ = ε_0.Υ();
    }

    private ε_0() {
        int n2 = n;
        ε_0 ε_02 = this;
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

