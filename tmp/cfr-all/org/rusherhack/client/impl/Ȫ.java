/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class Ȫ
extends Enum<Ȫ> {
    public static final /* enum */ Ȫ ENTITY;
    private static final /* synthetic */ Ȫ[] ϧ;
    public static final /* enum */ Ȫ VANILLA;
    public static final /* enum */ Ȫ STRAFE;
    public static final /* enum */ Ȫ GROUND_STRAFE;
    public static final /* enum */ Ȫ ON_GROUND;

    static {
        STRAFE = new Ȫ();
        ON_GROUND = new Ȫ();
        GROUND_STRAFE = new Ȫ();
        VANILLA = new Ȫ();
        ENTITY = new Ȫ();
        ϧ = Ȫ.Ş();
    }

    public static Ȫ[] values() {
        return (Ȫ[])ϧ.clone();
    }

    private Ȫ() {
        int n2 = n;
        Ȫ ȫ = this;
    }

    private static Ȫ[] Ş() {
        Ȫ[] ȫArray = new Ȫ[5];
        ȫArray[5 >> 3] = STRAFE;
        ȫArray[3 & 5] = ON_GROUND;
        ȫArray[2] = GROUND_STRAFE;
        ȫArray[3] = VANILLA;
        ȫArray[4] = ENTITY;
        return ȫArray;
    }

    public static Ȫ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Ȫ.class, string2);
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

