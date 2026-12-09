/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

/*
 * Renamed from org.rusherhack.client.impl.ȭ
 */
public final class ȭ_0
extends Enum<ȭ_0> {
    public static final /* enum */ ȭ_0 VANILLA;
    public static final /* enum */ ȭ_0 NEW_GRIM;
    public static final /* enum */ ȭ_0 NCP;
    private static final /* synthetic */ ȭ_0[] Å;

    public static ȭ_0[] values() {
        return (ȭ_0[])Å.clone();
    }

    private static ȭ_0[] ҫ() {
        ȭ_0[] ȭ_0Array = new ȭ_0[3];
        ȭ_0Array[5 >> 3] = NEW_GRIM;
        ȭ_0Array[5 >> 2] = NCP;
        ȭ_0Array[2] = VANILLA;
        return ȭ_0Array;
    }

    public static ȭ_0 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ȭ_0.class, string2);
    }

    private ȭ_0() {
        int n2 = n;
        ȭ_0 ȭ_02 = this;
    }

    static {
        NEW_GRIM = new ȭ_0();
        NCP = new ȭ_0();
        VANILLA = new ȭ_0();
        Å = ȭ_0.ҫ();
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

