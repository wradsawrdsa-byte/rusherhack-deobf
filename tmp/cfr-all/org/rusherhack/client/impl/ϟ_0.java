/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

/*
 * Renamed from org.rusherhack.client.impl.ϟ
 */
public final class ϟ_0
extends Enum<ϟ_0> {
    public static final /* enum */ ϟ_0 CONTINUOUS = new ϟ_0();
    public static final /* enum */ ϟ_0 FEET = new ϟ_0();
    private static final /* synthetic */ ϟ_0[] Ɂ;

    public static ϟ_0 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ϟ_0.class, string2);
    }

    private ϟ_0() {
        int n2 = n;
        ϟ_0 ϟ_02 = this;
    }

    private static ϟ_0[] ѳ() {
        ϟ_0[] ϟ_0Array = new ϟ_0[2];
        ϟ_0Array[3 & 4] = CONTINUOUS;
        ϟ_0Array[5 >> 2] = FEET;
        return ϟ_0Array;
    }

    public static ϟ_0[] values() {
        return (ϟ_0[])Ɂ.clone();
    }

    static {
        Ɂ = ϟ_0.ѳ();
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

