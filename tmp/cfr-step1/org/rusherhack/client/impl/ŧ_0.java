/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

/*
 * Renamed from org.rusherhack.client.impl.ŧ
 */
public final class ŧ_0
extends Enum<ŧ_0> {
    public static final /* enum */ ŧ_0 MD5;
    public static final /* enum */ ŧ_0 DERP;
    public static final /* enum */ ŧ_0 MORSE_CODE;
    private static final /* synthetic */ ŧ_0[] d;
    public static final /* enum */ ŧ_0 NHACK;
    public static final /* enum */ ŧ_0 REVERSE;
    public static final /* enum */ ŧ_0 CLASSIC;
    public static final /* enum */ ŧ_0 L33T;
    public static final /* enum */ ŧ_0 UWU;
    public static final /* enum */ ŧ_0 BRAILLE;

    private ŧ_0() {
        int n2 = n;
        ŧ_0 ŧ_02 = this;
    }

    static {
        NHACK = new ŧ_0();
        CLASSIC = new ŧ_0();
        DERP = new ŧ_0();
        BRAILLE = new ŧ_0();
        MORSE_CODE = new ŧ_0();
        L33T = new ŧ_0();
        REVERSE = new ŧ_0();
        MD5 = new ŧ_0();
        UWU = new ŧ_0();
        d = ŧ_0.Ϩ();
    }

    private static ŧ_0[] Ϩ() {
        ŧ_0[] ŧ_0Array = new ŧ_0[9];
        ŧ_0Array[2 & 5] = NHACK;
        ŧ_0Array[3 & 5] = CLASSIC;
        ŧ_0Array[2] = DERP;
        ŧ_0Array[3] = BRAILLE;
        ŧ_0Array[4] = MORSE_CODE;
        ŧ_0Array[5] = L33T;
        ŧ_0Array[6] = REVERSE;
        ŧ_0Array[7] = MD5;
        ŧ_0Array[8] = UWU;
        return ŧ_0Array;
    }

    public static ŧ_0 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ŧ_0.class, string2);
    }

    public static ŧ_0[] values() {
        return (ŧ_0[])d.clone();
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

