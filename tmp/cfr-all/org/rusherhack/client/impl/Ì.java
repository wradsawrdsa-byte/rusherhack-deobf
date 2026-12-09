/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class Ì
extends Enum<Ì> {
    private static final /* synthetic */ Ì[] Ȭ;
    public static final /* enum */ Ì ABOVE = new Ì();
    public static final /* enum */ Ì TOP = new Ì();
    public static final /* enum */ Ì BOTTOM = new Ì();

    static {
        Ȭ = Ì.Д();
    }

    private static Ì[] Д() {
        Ì[] ìArray = new Ì[3];
        ìArray[3 & 4] = ABOVE;
        ìArray[2 ^ 3] = TOP;
        ìArray[2] = BOTTOM;
        return ìArray;
    }

    public static Ì[] values() {
        return (Ì[])Ȭ.clone();
    }

    public static Ì valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Ì.class, string2);
    }

    private Ì() {
        int n2 = n;
        Ì ì2 = this;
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

