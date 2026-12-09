/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

/*
 * Renamed from org.rusherhack.client.impl.ϧ
 */
public final class ϧ_0
extends Enum<ϧ_0> {
    public static final /* enum */ ϧ_0 NONE = new ϧ_0();
    public static final /* enum */ ϧ_0 ENABLED = new ϧ_0();
    private static final /* synthetic */ ϧ_0[] ǧ;
    public static final /* enum */ ϧ_0 DISABLED = new ϧ_0();

    public static ϧ_0 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ϧ_0.class, string2);
    }

    static {
        ǧ = ϧ_0.ĩ();
    }

    private ϧ_0() {
        int n2 = n;
        ϧ_0 ϧ_02 = this;
    }

    public static ϧ_0[] values() {
        return (ϧ_0[])ǧ.clone();
    }

    private static ϧ_0[] ĩ() {
        ϧ_0[] ϧ_0Array = new ϧ_0[3];
        ϧ_0Array[2 & 5] = NONE;
        ϧ_0Array[5 >> 2] = ENABLED;
        ϧ_0Array[2] = DISABLED;
        return ϧ_0Array;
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

