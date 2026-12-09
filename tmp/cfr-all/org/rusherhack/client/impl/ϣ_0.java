/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

/*
 * Renamed from org.rusherhack.client.impl.ϣ
 */
public final class ϣ_0
extends Enum<ϣ_0> {
    public static final /* enum */ ϣ_0 RELATIONS;
    private static final /* synthetic */ ϣ_0[] դ;
    public static final /* enum */ ϣ_0 STATIC;
    public static final /* enum */ ϣ_0 DYNAMIC;

    public static ϣ_0 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ϣ_0.class, string2);
    }

    private ϣ_0() {
        int n2 = n;
        ϣ_0 ϣ_02 = this;
    }

    static {
        STATIC = new ϣ_0();
        DYNAMIC = new ϣ_0();
        RELATIONS = new ϣ_0();
        դ = ϣ_0.Ž();
    }

    public static ϣ_0[] values() {
        return (ϣ_0[])դ.clone();
    }

    private static ϣ_0[] Ž() {
        ϣ_0[] ϣ_0Array = new ϣ_0[3];
        ϣ_0Array[3 ^ 3] = STATIC;
        ϣ_0Array[3 & 5] = DYNAMIC;
        ϣ_0Array[2] = RELATIONS;
        return ϣ_0Array;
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

