/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

/*
 * Renamed from org.rusherhack.client.impl.т
 */
public final class т_0
extends Enum<т_0> {
    private static final /* synthetic */ т_0[] Ց;
    public static final /* enum */ т_0 SOLID = new т_0();
    public static final /* enum */ т_0 DYNAMIC = new т_0();

    private т_0() {
        int n2 = n;
        т_0 т_02 = this;
    }

    private static т_0[] ϐ() {
        т_0[] т_0Array = new т_0[2];
        т_0Array[3 >> 2] = SOLID;
        т_0Array[3 >> 1] = DYNAMIC;
        return т_0Array;
    }

    public static т_0[] values() {
        return (т_0[])Ց.clone();
    }

    static {
        Ց = т_0.ϐ();
    }

    public static т_0 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(т_0.class, string2);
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

