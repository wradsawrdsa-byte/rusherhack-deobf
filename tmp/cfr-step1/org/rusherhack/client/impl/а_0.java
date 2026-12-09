/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

/*
 * Renamed from org.rusherhack.client.impl.а
 */
public final class а_0
extends Enum<а_0> {
    private static final /* synthetic */ а_0[] Я;
    public static final /* enum */ а_0 EXACT;
    public static final /* enum */ а_0 COLOR;
    public static final /* enum */ а_0 ITEM;

    private а_0() {
        int n2 = n;
        а_0 а_02 = this;
    }

    static {
        COLOR = new а_0();
        ITEM = new а_0();
        EXACT = new а_0();
        Я = а_0.ң();
    }

    public static а_0[] values() {
        return (а_0[])Я.clone();
    }

    public static а_0 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(а_0.class, string2);
    }

    private static а_0[] ң() {
        а_0[] а_0Array = new а_0[3];
        а_0Array[3 ^ 3] = COLOR;
        а_0Array[5 >> 2] = ITEM;
        а_0Array[2] = EXACT;
        return а_0Array;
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

