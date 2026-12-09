/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

/*
 * Renamed from org.rusherhack.client.impl.θ
 */
public final class θ_0
extends Enum<θ_0> {
    public static final /* enum */ θ_0 NORMAL;
    public static final /* enum */ θ_0 STRICT;
    public static final /* enum */ θ_0 OFF;
    private static final /* synthetic */ θ_0[] қ;

    private θ_0() {
        int n2 = n;
        θ_0 θ_02 = this;
    }

    public static θ_0[] values() {
        return (θ_0[])қ.clone();
    }

    static {
        OFF = new θ_0();
        NORMAL = new θ_0();
        STRICT = new θ_0();
        қ = θ_0.ū();
    }

    public static θ_0 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(θ_0.class, string2);
    }

    private static θ_0[] ū() {
        θ_0[] θ_0Array = new θ_0[3];
        θ_0Array[2 & 5] = OFF;
        θ_0Array[4 ^ 5] = NORMAL;
        θ_0Array[2] = STRICT;
        return θ_0Array;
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

