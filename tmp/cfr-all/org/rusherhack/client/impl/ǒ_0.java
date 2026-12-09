/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

/*
 * Renamed from org.rusherhack.client.impl.ǒ
 */
public final class ǒ_0
extends Enum<ǒ_0> {
    private static final /* synthetic */ ǒ_0[] ə;
    public static final /* enum */ ǒ_0 FORTUNE;
    public static final /* enum */ ǒ_0 SILKTOUCH;

    private static ǒ_0[] ð() {
        ǒ_0[] ǒ_0Array = new ǒ_0[2];
        ǒ_0Array[5 >> 3] = SILKTOUCH;
        ǒ_0Array[3 & 5] = FORTUNE;
        return ǒ_0Array;
    }

    static {
        SILKTOUCH = new ǒ_0();
        FORTUNE = new ǒ_0();
        ə = ǒ_0.ð();
    }

    public static ǒ_0[] values() {
        return (ǒ_0[])ə.clone();
    }

    public static ǒ_0 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ǒ_0.class, string2);
    }

    private ǒ_0() {
        int n2 = n;
        ǒ_0 ǒ_02 = this;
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

