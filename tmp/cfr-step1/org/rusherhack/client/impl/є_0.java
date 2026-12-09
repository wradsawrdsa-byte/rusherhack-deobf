/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

/*
 * Renamed from org.rusherhack.client.impl.є
 */
public final class є_0
extends Enum<є_0> {
    public static final /* enum */ є_0 OFF = new є_0();
    private static final /* synthetic */ є_0[] ξ;
    public static final /* enum */ є_0 HUD;
    public static final /* enum */ є_0 CHAT;

    public static є_0[] values() {
        return (є_0[])ξ.clone();
    }

    private static є_0[] ѵ() {
        є_0[] є_0Array = new є_0[3];
        є_0Array[3 >> 2] = OFF;
        є_0Array[3 >> 1] = CHAT;
        є_0Array[2] = HUD;
        return є_0Array;
    }

    static {
        CHAT = new є_0();
        HUD = new є_0();
        ξ = є_0.ѵ();
    }

    private є_0() {
        int n2 = n;
        є_0 є_02 = this;
    }

    public static є_0 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(є_0.class, string2);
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

