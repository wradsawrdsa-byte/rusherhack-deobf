/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class Module_43DA93
extends Enum<Module_43DA93> {
    public static final /* enum */ Module_43DA93 BELOW;
    private static final /* synthetic */ Module_43DA93[] C_038E;
    public static final /* enum */ Module_43DA93 ON;

    private Module_43DA93() {
        int n2 = n;
        Module_43DA93 Module_43DA93_x = this;
    }

    static {
        ON = new Module_43DA93();
        BELOW = new Module_43DA93();
        C_038E = Module_43DA93.Module_B1E7B6();
    }

    public static Module_43DA93[] values() {
        return (Module_43DA93[])C_038E.clone();
    }

    private static Module_43DA93[] Module_B1E7B6() {
        Module_43DA93[] local_0471004100720072 = new Module_43DA93[2];
        local_0471004100720072[3 & 4] = ON;
        local_0471004100720072[3 >> 1] = BELOW;
        return local_0471004100720072;
    }

    public static Module_43DA93 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Module_43DA93.class, string2);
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

