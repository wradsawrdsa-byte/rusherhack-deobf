/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

/*
 * Renamed from org.rusherhack.client.impl.ӫ
 */
public final class ӫ_0
extends Enum<ӫ_0> {
    public static final /* enum */ ӫ_0 NORMAL;
    private static final /* synthetic */ ӫ_0[] ē;

    public static ӫ_0 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ӫ_0.class, string2);
    }

    private static ӫ_0[] Ɩ() {
        ӫ_0[] ӫ_0Array = new ӫ_0[3 & 5];
        ӫ_0Array[3 >> 2] = NORMAL;
        return ӫ_0Array;
    }

    public static ӫ_0[] values() {
        return (ӫ_0[])ē.clone();
    }

    private ӫ_0() {
        int n2 = n;
        ӫ_0 ӫ_02 = this;
    }

    static {
        String string = "$)8++*";
        NORMAL = new ӫ_0();
        ē = ӫ_0.Ɩ();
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

