/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

/*
 * Renamed from org.rusherhack.client.impl.ǹ
 */
public final class ǹ_0
extends Enum<ǹ_0> {
    public static final /* enum */ ǹ_0 BARITONE;
    private static final /* synthetic */ ǹ_0[] Ȋ;
    public static final /* enum */ ǹ_0 NORMAL;

    static {
        NORMAL = new ǹ_0();
        BARITONE = new ǹ_0();
        Ȋ = ǹ_0.D();
    }

    public static ǹ_0[] values() {
        return (ǹ_0[])Ȋ.clone();
    }

    private static ǹ_0[] D() {
        ǹ_0[] ǹ_0Array = new ǹ_0[2];
        ǹ_0Array[3 & 4] = NORMAL;
        ǹ_0Array[3 >> 1] = BARITONE;
        return ǹ_0Array;
    }

    public static ǹ_0 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ǹ_0.class, string2);
    }

    private ǹ_0() {
        int n2 = n;
        ǹ_0 ǹ_02 = this;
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

