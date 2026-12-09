/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

/*
 * Renamed from org.rusherhack.client.impl.ո
 */
public final class ո_0
extends Enum<ո_0> {
    public static final /* enum */ ո_0 IGNORE = new ո_0();
    private static final /* synthetic */ ո_0[] ζ;
    public static final /* enum */ ո_0 HIDE = new ո_0();

    private ո_0() {
        int n2 = n;
        ո_0 ո_02 = this;
    }

    public static ո_0[] values() {
        return (ո_0[])ζ.clone();
    }

    public static ո_0 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ո_0.class, string2);
    }

    static {
        ζ = ո_0.ĉ();
    }

    private static ո_0[] ĉ() {
        ո_0[] ո_0Array = new ո_0[2];
        ո_0Array[2 & 5] = IGNORE;
        ո_0Array[3 & 5] = HIDE;
        return ո_0Array;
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

