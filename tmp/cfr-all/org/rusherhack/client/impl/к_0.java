/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

/*
 * Renamed from org.rusherhack.client.impl.к
 */
public final class к_0
extends Enum<к_0> {
    private static final /* synthetic */ к_0[] ϭ;
    public static final /* enum */ к_0 KMH;
    public static final /* enum */ к_0 BPS;
    public static final /* enum */ к_0 BOTH;

    public static к_0 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(к_0.class, string2);
    }

    private к_0() {
        int n2 = n;
        к_0 к_02 = this;
    }

    private static к_0[] ƚ() {
        к_0[] к_0Array = new к_0[3];
        к_0Array[3 & 4] = BPS;
        к_0Array[4 ^ 5] = KMH;
        к_0Array[2] = BOTH;
        return к_0Array;
    }

    static {
        BPS = new к_0();
        KMH = new к_0();
        BOTH = new к_0();
        ϭ = к_0.ƚ();
    }

    public static к_0[] values() {
        return (к_0[])ϭ.clone();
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

