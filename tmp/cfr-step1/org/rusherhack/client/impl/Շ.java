/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class Շ
extends Enum<Շ> {
    public static final /* enum */ Շ THREE;
    public static final /* enum */ Շ TWO;
    public static final /* enum */ Շ ONE;
    private static final /* synthetic */ Շ[] ճ;
    private static boolean ќ;

    private static Շ[] ɭ() {
        Շ[] շArray = new Շ[3];
        շArray[5 >> 3] = ONE;
        շArray[2 ^ 3] = TWO;
        շArray[2] = THREE;
        return շArray;
    }

    private Շ() {
        int n2 = n;
        Շ շ = this;
    }

    public static Շ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Շ.class, string2);
    }

    public static Շ[] values() {
        return (Շ[])ճ.clone();
    }

    static {
        if (!Շ.λ()) {
            Շ.Ŋ(true);
        }
        ONE = new Շ();
        TWO = new Շ();
        THREE = new Շ();
        ճ = Շ.ɭ();
    }

    public static void Ŋ(boolean bl) {
        ќ = bl;
    }

    public static boolean λ() {
        return ќ;
    }

    public static boolean ʆ() {
        boolean bl = Շ.λ();
        return !bl;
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

