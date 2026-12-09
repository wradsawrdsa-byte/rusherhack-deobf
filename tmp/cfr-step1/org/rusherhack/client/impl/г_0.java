/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

/*
 * Renamed from org.rusherhack.client.impl.г
 */
public final class г_0
extends Enum<г_0> {
    public static final /* enum */ г_0 INSTANT;
    public static final /* enum */ г_0 VANILLA;
    private static final /* synthetic */ г_0[] յ;
    public static final /* enum */ г_0 SEQUENTIAL;

    private static г_0[] ԙ() {
        г_0[] г_0Array = new г_0[3];
        г_0Array[3 & 4] = VANILLA;
        г_0Array[3 >> 1] = SEQUENTIAL;
        г_0Array[2] = INSTANT;
        return г_0Array;
    }

    public static г_0[] values() {
        return (г_0[])յ.clone();
    }

    public static г_0 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(г_0.class, string2);
    }

    private г_0() {
        int n2 = n;
        г_0 г_02 = this;
    }

    static {
        VANILLA = new г_0();
        SEQUENTIAL = new г_0();
        INSTANT = new г_0();
        յ = г_0.ԙ();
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

