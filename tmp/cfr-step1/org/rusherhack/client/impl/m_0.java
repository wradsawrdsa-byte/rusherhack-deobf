/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

/*
 * Renamed from org.rusherhack.client.impl.m
 */
public final class m_0
extends Enum<m_0> {
    public static final /* enum */ m_0 ACTIVE = new m_0();
    public static final /* enum */ m_0 UNTIL_MOVE = new m_0();
    private static final /* synthetic */ m_0[] Ɇ;
    public static final /* enum */ m_0 MACRO = new m_0();

    private m_0() {
        int n2 = n;
        m_0 m_02 = this;
    }

    public static m_0[] values() {
        return (m_0[])Ɇ.clone();
    }

    public static m_0 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(m_0.class, string2);
    }

    static {
        Ɇ = m_0.R();
    }

    private static m_0[] R() {
        m_0[] m_0Array = new m_0[3];
        m_0Array[2 & 5] = ACTIVE;
        m_0Array[3 & 5] = UNTIL_MOVE;
        m_0Array[2] = MACRO;
        return m_0Array;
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

