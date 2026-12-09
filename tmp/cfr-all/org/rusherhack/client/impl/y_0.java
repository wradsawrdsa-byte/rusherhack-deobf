/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

/*
 * Renamed from org.rusherhack.client.impl.y
 */
public final class y_0
extends Enum<y_0> {
    public static final /* enum */ y_0 PARTICLE;
    public static final /* enum */ y_0 SOUND;
    public static final /* enum */ y_0 NORMAL;
    private static final /* synthetic */ y_0[] ӊ;

    static {
        NORMAL = new y_0();
        PARTICLE = new y_0();
        SOUND = new y_0();
        ӊ = y_0.Ğ();
    }

    private static y_0[] Ğ() {
        y_0[] y_0Array = new y_0[3];
        y_0Array[3 ^ 3] = NORMAL;
        y_0Array[2 ^ 3] = PARTICLE;
        y_0Array[2] = SOUND;
        return y_0Array;
    }

    private y_0() {
        int n2 = n;
        y_0 y_02 = this;
    }

    public static y_0[] values() {
        return (y_0[])ӊ.clone();
    }

    public static y_0 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(y_0.class, string2);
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

