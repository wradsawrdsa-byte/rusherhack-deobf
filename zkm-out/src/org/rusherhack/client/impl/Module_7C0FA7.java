/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class Module_7C0FA7
extends Enum<Module_7C0FA7> {
    public static final /* enum */ Module_7C0FA7 NORMAL = new Module_7C0FA7();
    public static final /* enum */ Module_7C0FA7 REPEL = new Module_7C0FA7();
    public static final /* enum */ Module_7C0FA7 BUBBLE;
    public static final /* enum */ Module_7C0FA7 GRAB;
    private static final /* synthetic */ Module_7C0FA7[] member_03BA;

    public static Module_7C0FA7 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Module_7C0FA7.class, string2);
    }

    private static Module_7C0FA7[] method_02E4() {
        Module_7C0FA7[] local_0441004100720072 = new Module_7C0FA7[4];
        local_0441004100720072[3 & 4] = NORMAL;
        local_0441004100720072[4 ^ 5] = REPEL;
        local_0441004100720072[2] = GRAB;
        local_0441004100720072[3] = BUBBLE;
        return local_0441004100720072;
    }

    static {
        GRAB = new Module_7C0FA7();
        BUBBLE = new Module_7C0FA7();
        member_03BA = Module_7C0FA7.method_02E4();
    }

    public static Module_7C0FA7[] values() {
        return (Module_7C0FA7[])member_03BA.clone();
    }

    private Module_7C0FA7() {
        int n2 = n;
        Module_7C0FA7 Module_7C0FA7_x = this;
    }

    private static String keyCodec(byte[] byArray) {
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

