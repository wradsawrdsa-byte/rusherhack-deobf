/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class џ
extends Enum<џ> {
    public static final /* enum */ џ ANGLE = new џ();
    public static final /* enum */ џ HEALTH;
    private static final /* synthetic */ џ[] s;
    public static final /* enum */ џ DISTANCE;

    private џ() {
        int n2 = n;
        џ џ2 = this;
    }

    private static џ[] ǥ() {
        џ[] џArray = new џ[3];
        џArray[3 ^ 3] = ANGLE;
        џArray[3 & 5] = DISTANCE;
        џArray[2] = HEALTH;
        return џArray;
    }

    public static џ[] values() {
        return (џ[])s.clone();
    }

    public static џ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(џ.class, string2);
    }

    static {
        DISTANCE = new џ();
        HEALTH = new џ();
        s = џ.ǥ();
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

