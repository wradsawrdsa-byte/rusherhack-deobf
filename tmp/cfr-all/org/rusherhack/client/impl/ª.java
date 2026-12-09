/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class ª
extends Enum<ª> {
    public static final /* enum */ ª VANILLA;
    public static final /* enum */ ª PEARL;
    public static final /* enum */ ª DOOR;
    private static final /* synthetic */ ª[] Ě;
    public static final /* enum */ ª SAND;

    private static ª[] қ() {
        ª[] ªArray = new ª[4];
        ªArray[5 >> 3] = SAND;
        ªArray[5 >> 2] = DOOR;
        ªArray[2] = VANILLA;
        ªArray[3] = PEARL;
        return ªArray;
    }

    public static ª[] values() {
        return (ª[])Ě.clone();
    }

    public static ª valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ª.class, string2);
    }

    private ª() {
        int n2 = n;
        ª ª2 = this;
    }

    static {
        SAND = new ª();
        DOOR = new ª();
        VANILLA = new ª();
        PEARL = new ª();
        Ě = ª.қ();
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

