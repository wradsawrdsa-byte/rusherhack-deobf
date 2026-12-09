/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

/*
 * Renamed from org.rusherhack.client.impl.ű
 */
public final class ű_0
extends Enum<ű_0> {
    public static final /* enum */ ű_0 AVOID;
    public static final /* enum */ ű_0 OFF;
    private static final /* synthetic */ ű_0[] Ӡ;
    public static final /* enum */ ű_0 AGGRAVATE;

    public static ű_0[] values() {
        return (ű_0[])Ӡ.clone();
    }

    private ű_0() {
        int n2 = n;
        ű_0 ű_02 = this;
    }

    public static ű_0 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ű_0.class, string2);
    }

    static {
        OFF = new ű_0();
        AVOID = new ű_0();
        AGGRAVATE = new ű_0();
        Ӡ = ű_0.Ǎ();
    }

    private static ű_0[] Ǎ() {
        ű_0[] ű_0Array = new ű_0[3];
        ű_0Array[3 & 4] = OFF;
        ű_0Array[3 & 5] = AVOID;
        ű_0Array[2] = AGGRAVATE;
        return ű_0Array;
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

