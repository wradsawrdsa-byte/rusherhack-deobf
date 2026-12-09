/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

/*
 * Renamed from org.rusherhack.client.impl.ѐ
 */
public final class ѐ_0
extends Enum<ѐ_0> {
    public static final /* enum */ ѐ_0 DOWN;
    public static final /* enum */ ѐ_0 BOBBLE;
    public static final /* enum */ ѐ_0 GLIDE;
    private static final /* synthetic */ ѐ_0[] ȉ;

    public static ѐ_0 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ѐ_0.class, string2);
    }

    private static ѐ_0[] đ() {
        ѐ_0[] ѐ_0Array = new ѐ_0[3];
        ѐ_0Array[2 & 5] = GLIDE;
        ѐ_0Array[3 >> 1] = DOWN;
        ѐ_0Array[2] = BOBBLE;
        return ѐ_0Array;
    }

    public static ѐ_0[] values() {
        return (ѐ_0[])ȉ.clone();
    }

    private ѐ_0() {
        int n2 = n;
        ѐ_0 ѐ_02 = this;
    }

    static {
        GLIDE = new ѐ_0();
        DOWN = new ѐ_0();
        BOBBLE = new ѐ_0();
        ȉ = ѐ_0.đ();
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

