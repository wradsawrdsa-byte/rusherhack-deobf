/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

/*
 * Renamed from org.rusherhack.client.impl.տ
 */
public final class տ_0
extends Enum<տ_0> {
    public static final /* enum */ տ_0 CYLINDER;
    public static final /* enum */ տ_0 DIAMOND;
    private static final /* synthetic */ տ_0[] ö;
    public static final /* enum */ տ_0 BOX;

    private տ_0() {
        int n2 = n;
        տ_0 տ_02 = this;
    }

    public static տ_0 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(տ_0.class, string2);
    }

    static {
        BOX = new տ_0();
        CYLINDER = new տ_0();
        DIAMOND = new տ_0();
        ö = տ_0.ё();
    }

    private static տ_0[] ё() {
        տ_0[] տ_0Array = new տ_0[3];
        տ_0Array[5 >> 3] = BOX;
        տ_0Array[3 >> 1] = CYLINDER;
        տ_0Array[2] = DIAMOND;
        return տ_0Array;
    }

    public static տ_0[] values() {
        return (տ_0[])ö.clone();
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

