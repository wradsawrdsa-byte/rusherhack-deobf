/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class RusherhackImpl11
extends Enum<RusherhackImpl11> {
    public static final /* enum */ RusherhackImpl11 NONE;
    public static final /* enum */ RusherhackImpl11 COORDS;
    private static final /* synthetic */ RusherhackImpl11[] member_028B;
    public static final /* enum */ RusherhackImpl11 DISTANCE;

    public static RusherhackImpl11[] values() {
        return (RusherhackImpl11[])member_028B.clone();
    }

    private static RusherhackImpl11[] member_0188() {
        RusherhackImpl11[] local_04BF004100720072 = new RusherhackImpl11[3];
        local_04BF004100720072[2 & 5] = COORDS;
        local_04BF004100720072[3 >> 1] = DISTANCE;
        local_04BF004100720072[2] = NONE;
        return local_04BF004100720072;
    }

    private RusherhackImpl11() {
        int n2 = n;
        RusherhackImpl11 RusherhackImpl11_x = this;
    }

    static {
        COORDS = new RusherhackImpl11();
        DISTANCE = new RusherhackImpl11();
        NONE = new RusherhackImpl11();
        member_028B = RusherhackImpl11.member_0188();
    }

    public static RusherhackImpl11 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(RusherhackImpl11.class, string2);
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

