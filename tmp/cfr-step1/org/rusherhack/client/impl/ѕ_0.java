/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

/*
 * Renamed from org.rusherhack.client.impl.ѕ
 */
public final class ѕ_0
extends Enum<ѕ_0> {
    public static final /* enum */ ѕ_0 BODY;
    private static final /* synthetic */ ѕ_0[] И;
    public static final /* enum */ ѕ_0 HEAD;
    public static final /* enum */ ѕ_0 FEET;

    static {
        FEET = new ѕ_0();
        BODY = new ѕ_0();
        HEAD = new ѕ_0();
        И = ѕ_0.ϭ();
    }

    private static ѕ_0[] ϭ() {
        ѕ_0[] ѕ_0Array = new ѕ_0[3];
        ѕ_0Array[3 >> 2] = FEET;
        ѕ_0Array[3 >> 1] = BODY;
        ѕ_0Array[2] = HEAD;
        return ѕ_0Array;
    }

    public static ѕ_0[] values() {
        return (ѕ_0[])И.clone();
    }

    private ѕ_0() {
        int n2 = n;
        ѕ_0 ѕ_02 = this;
    }

    public static ѕ_0 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ѕ_0.class, string2);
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

