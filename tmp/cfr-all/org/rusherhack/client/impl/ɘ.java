/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class ɘ
extends Enum<ɘ> {
    public static final /* enum */ ɘ HUNGER = new ɘ();
    private static final /* synthetic */ ɘ[] ռ;
    public static final /* enum */ ɘ BOTH;
    public static final /* enum */ ɘ HEALTH;

    private static ɘ[] ɡ() {
        ɘ[] ɘArray = new ɘ[3];
        ɘArray[5 >> 3] = HUNGER;
        ɘArray[4 ^ 5] = HEALTH;
        ɘArray[2] = BOTH;
        return ɘArray;
    }

    private ɘ() {
        int n2 = n;
        ɘ ɘ2 = this;
    }

    public static ɘ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ɘ.class, string2);
    }

    static {
        HEALTH = new ɘ();
        BOTH = new ɘ();
        ռ = ɘ.ɡ();
    }

    public static ɘ[] values() {
        return (ɘ[])ռ.clone();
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

