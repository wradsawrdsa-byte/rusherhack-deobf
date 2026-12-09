/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

/*
 * Renamed from org.rusherhack.client.impl.f
 */
public final class f_0
extends Enum<f_0> {
    public static final /* enum */ f_0 WHITELIST;
    private static final /* synthetic */ f_0[] I;
    public static final /* enum */ f_0 ALL;

    public static f_0 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(f_0.class, string2);
    }

    static {
        ALL = new f_0();
        WHITELIST = new f_0();
        I = f_0.ҝ();
    }

    private static f_0[] ҝ() {
        f_0[] f_0Array = new f_0[2];
        f_0Array[3 & 4] = ALL;
        f_0Array[2 ^ 3] = WHITELIST;
        return f_0Array;
    }

    private f_0() {
        int n2 = n;
        f_0 f_02 = this;
    }

    public static f_0[] values() {
        return (f_0[])I.clone();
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

