/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

/*
 * Renamed from org.rusherhack.client.impl.ӑ
 */
public final class ӑ_0
extends Enum<ӑ_0> {
    public static final /* enum */ ӑ_0 OFF = new ӑ_0();
    private static final /* synthetic */ ӑ_0[] Ȩ;
    public static final /* enum */ ӑ_0 HP = new ӑ_0();
    public static final /* enum */ ӑ_0 PERCENTAGE = new ӑ_0();

    private static ӑ_0[] σ() {
        ӑ_0[] ӑ_0Array = new ӑ_0[3];
        ӑ_0Array[5 >> 3] = OFF;
        ӑ_0Array[3 >> 1] = HP;
        ӑ_0Array[2] = PERCENTAGE;
        return ӑ_0Array;
    }

    public static ӑ_0 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ӑ_0.class, string2);
    }

    private ӑ_0() {
        int n2 = n;
        ӑ_0 ӑ_02 = this;
    }

    static {
        Ȩ = ӑ_0.σ();
    }

    public static ӑ_0[] values() {
        return (ӑ_0[])Ȩ.clone();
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

