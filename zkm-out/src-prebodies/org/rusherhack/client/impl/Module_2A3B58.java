/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class Module_2A3B58
extends Enum<Module_2A3B58> {
    public static final /* enum */ Module_2A3B58 CLOSEST;
    public static final /* enum */ Module_2A3B58 NEWEST;
    public static final /* enum */ Module_2A3B58 OLDEST;
    private static final /* synthetic */ Module_2A3B58[] C_0167;

    static {
        NEWEST = new Module_2A3B58();
        OLDEST = new Module_2A3B58();
        CLOSEST = new Module_2A3B58();
        C_0167 = Module_2A3B58.member_0520();
    }

    public static Module_2A3B58[] values() {
        return (Module_2A3B58[])C_0167.clone();
    }

    private Module_2A3B58() {
        int n2 = n;
        Module_2A3B58 Module_2A3B58_x = this;
    }

    private static Module_2A3B58[] member_0520() {
        Module_2A3B58[] local_0111004100720072 = new Module_2A3B58[3];
        local_0111004100720072[2 & 5] = NEWEST;
        local_0111004100720072[2 ^ 3] = OLDEST;
        local_0111004100720072[2] = CLOSEST;
        return local_0111004100720072;
    }

    public static Module_2A3B58 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Module_2A3B58.class, string2);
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

