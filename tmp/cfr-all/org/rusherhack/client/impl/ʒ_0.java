/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

/*
 * Renamed from org.rusherhack.client.impl.ʒ
 */
public final class ʒ_0
extends Enum<ʒ_0> {
    public static final /* enum */ ʒ_0 VANILLA;
    private static final /* synthetic */ ʒ_0[] ք;
    public static final /* enum */ ʒ_0 NCP;
    public static final /* enum */ ʒ_0 NEW_GRIM;
    public static final /* enum */ ʒ_0 GRIM;

    public static ʒ_0 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ʒ_0.class, string2);
    }

    static {
        NEW_GRIM = new ʒ_0();
        GRIM = new ʒ_0();
        NCP = new ʒ_0();
        VANILLA = new ʒ_0();
        ք = ʒ_0.ѷ();
    }

    public static ʒ_0[] values() {
        return (ʒ_0[])ք.clone();
    }

    private static ʒ_0[] ѷ() {
        ʒ_0[] ʒ_0Array = new ʒ_0[4];
        ʒ_0Array[5 >> 3] = NEW_GRIM;
        ʒ_0Array[4 ^ 5] = GRIM;
        ʒ_0Array[2] = NCP;
        ʒ_0Array[3] = VANILLA;
        return ʒ_0Array;
    }

    private ʒ_0() {
        int n2 = n;
        ʒ_0 ʒ_02 = this;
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

