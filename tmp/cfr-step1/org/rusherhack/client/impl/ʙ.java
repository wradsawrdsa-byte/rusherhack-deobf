/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class ʙ
extends Enum<ʙ> {
    private static final /* synthetic */ ʙ[] ր;
    public static final /* enum */ ʙ NORMAL = new ʙ();
    public static final /* enum */ ʙ LENGTH;
    public static final /* enum */ ʙ PING;
    public static final /* enum */ ʙ FRIENDS;

    public static ʙ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ʙ.class, string2);
    }

    private ʙ() {
        int n2 = n;
        ʙ ʙ2 = this;
    }

    public static ʙ[] values() {
        return (ʙ[])ր.clone();
    }

    private static ʙ[] φ() {
        ʙ[] ʙArray = new ʙ[4];
        ʙArray[3 ^ 3] = NORMAL;
        ʙArray[2 ^ 3] = FRIENDS;
        ʙArray[2] = PING;
        ʙArray[3] = LENGTH;
        return ʙArray;
    }

    static {
        FRIENDS = new ʙ();
        PING = new ʙ();
        LENGTH = new ʙ();
        ր = ʙ.φ();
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

