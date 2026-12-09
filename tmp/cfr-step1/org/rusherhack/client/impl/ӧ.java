/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class ӧ
extends Enum<ӧ> {
    private static final /* synthetic */ ӧ[] ʱ;
    public static final /* enum */ ӧ EXPOSED;
    public static final /* enum */ ӧ NORMAL;
    public static final /* enum */ ӧ MINIMAL;

    public static ӧ[] values() {
        return (ӧ[])ʱ.clone();
    }

    static {
        NORMAL = new ӧ();
        MINIMAL = new ӧ();
        EXPOSED = new ӧ();
        ʱ = ӧ.ѳ();
    }

    public static ӧ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ӧ.class, string2);
    }

    private ӧ() {
        int n2 = n;
        ӧ ӧ2 = this;
    }

    private static ӧ[] ѳ() {
        ӧ[] ӧArray = new ӧ[3];
        ӧArray[3 ^ 3] = NORMAL;
        ӧArray[2 ^ 3] = MINIMAL;
        ӧArray[2] = EXPOSED;
        return ӧArray;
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

