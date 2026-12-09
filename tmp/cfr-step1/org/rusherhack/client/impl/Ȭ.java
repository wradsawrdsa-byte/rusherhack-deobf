/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class Ȭ
extends Enum<Ȭ> {
    public static final /* enum */ Ȭ FILL;
    private static final /* synthetic */ Ȭ[] Ǉ;
    public static final /* enum */ Ȭ STEAL;
    public static final /* enum */ Ȭ OFF;
    public static final /* enum */ Ȭ DROP;

    public static Ȭ[] values() {
        return (Ȭ[])Ǉ.clone();
    }

    static {
        STEAL = new Ȭ();
        FILL = new Ȭ();
        DROP = new Ȭ();
        OFF = new Ȭ();
        Ǉ = Ȭ.ӵ();
    }

    private Ȭ() {
        int n2 = n;
        Ȭ ȭ = this;
    }

    private static Ȭ[] ӵ() {
        Ȭ[] ȭArray = new Ȭ[4];
        ȭArray[2 & 5] = STEAL;
        ȭArray[3 & 5] = FILL;
        ȭArray[2] = DROP;
        ȭArray[3] = OFF;
        return ȭArray;
    }

    public static Ȭ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Ȭ.class, string2);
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

