/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class Module_228DA0
extends Enum<Module_228DA0> {
    private static final /* synthetic */ Module_228DA0[] member_0262;
    public static final /* enum */ Module_228DA0 WHITELIST;
    public static final /* enum */ Module_228DA0 BLACKLIST;
    public static final /* enum */ Module_228DA0 TARGETS;

    static {
        TARGETS = new Module_228DA0();
        WHITELIST = new Module_228DA0();
        BLACKLIST = new Module_228DA0();
        member_0262 = Module_228DA0.C_0455();
    }

    public static Module_228DA0 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Module_228DA0.class, string2);
    }

    private Module_228DA0() {
        int n2 = n;
        Module_228DA0 Module_228DA0_x = this;
    }

    public static Module_228DA0[] values() {
        return (Module_228DA0[])member_0262.clone();
    }

    private static Module_228DA0[] C_0455() {
        Module_228DA0[] local_0153004100720072 = new Module_228DA0[3];
        local_0153004100720072[5 >> 3] = TARGETS;
        local_0153004100720072[2 ^ 3] = WHITELIST;
        local_0153004100720072[2] = BLACKLIST;
        return local_0153004100720072;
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

