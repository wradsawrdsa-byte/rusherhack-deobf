/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

/*
 * Renamed from org.rusherhack.client.impl.ȍ
 */
public final class ȍ_0
extends Enum<ȍ_0> {
    public static final /* enum */ ȍ_0 BOTH;
    public static final /* enum */ ȍ_0 CHAT;
    private static final /* synthetic */ ȍ_0[] Ń;
    public static final /* enum */ ȍ_0 HUD;

    public static ȍ_0 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ȍ_0.class, string2);
    }

    private ȍ_0() {
        int n2 = n;
        ȍ_0 ȍ_02 = this;
    }

    public static ȍ_0[] values() {
        return (ȍ_0[])Ń.clone();
    }

    static {
        HUD = new ȍ_0();
        CHAT = new ȍ_0();
        BOTH = new ȍ_0();
        Ń = ȍ_0.ш();
    }

    private static ȍ_0[] ш() {
        ȍ_0[] ȍ_0Array = new ȍ_0[3];
        ȍ_0Array[2 & 5] = HUD;
        ȍ_0Array[5 >> 2] = CHAT;
        ȍ_0Array[2] = BOTH;
        return ȍ_0Array;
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

