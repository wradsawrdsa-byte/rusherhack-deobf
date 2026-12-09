/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class Ŋ
extends Enum<Ŋ> {
    public static final /* enum */ Ŋ STATIC;
    public static final /* enum */ Ŋ DYNAMIC;
    private static final /* synthetic */ Ŋ[] Ο;

    public static Ŋ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Ŋ.class, string2);
    }

    static {
        DYNAMIC = new Ŋ();
        STATIC = new Ŋ();
        Ο = Ŋ.տ();
    }

    private static Ŋ[] տ() {
        Ŋ[] ŋArray = new Ŋ[2];
        ŋArray[5 >> 3] = DYNAMIC;
        ŋArray[2 ^ 3] = STATIC;
        return ŋArray;
    }

    public static Ŋ[] values() {
        return (Ŋ[])Ο.clone();
    }

    private Ŋ() {
        int n2 = n;
        Ŋ ŋ = this;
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

