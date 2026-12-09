/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class C_00F0
extends Enum<C_00F0> {
    public static final /* enum */ C_00F0 ALL = new C_00F0();
    public static final /* enum */ C_00F0 BLACKLIST;
    private static final /* synthetic */ C_00F0[] member_0267;
    public static final /* enum */ C_00F0 WHITELIST;

    private static C_00F0[] b() {
        C_00F0[] local_00F0004100720072 = new C_00F0[3];
        local_00F0004100720072[2 & 5] = ALL;
        local_00F0004100720072[3 & 5] = WHITELIST;
        local_00F0004100720072[2] = BLACKLIST;
        return local_00F0004100720072;
    }

    static {
        WHITELIST = new C_00F0();
        BLACKLIST = new C_00F0();
        member_0267 = C_00F0.b();
    }

    public static C_00F0[] values() {
        return (C_00F0[])member_0267.clone();
    }

    public static C_00F0 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(C_00F0.class, string2);
    }

    private C_00F0() {
        int n2 = n;
        C_00F0 local_00F00032 = this;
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

