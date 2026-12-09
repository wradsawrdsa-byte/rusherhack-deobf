/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class Rusherhack$284
extends Enum<Rusherhack$284> {
    public static final /* enum */ Rusherhack$284 NORMAL = new Rusherhack$284();
    public static final /* enum */ Rusherhack$284 PACKET = new Rusherhack$284();
    private static final /* synthetic */ Rusherhack$284[] C_0439;

    static {
        C_0439 = Rusherhack$284.ListItemContent$6();
    }

    public static Rusherhack$284 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Rusherhack$284.class, string2);
    }

    private static Rusherhack$284[] ListItemContent$6() {
        Rusherhack$284[] local_0242004100720072 = new Rusherhack$284[2];
        local_0242004100720072[3 >> 2] = NORMAL;
        local_0242004100720072[3 >> 1] = PACKET;
        return local_0242004100720072;
    }

    public static Rusherhack$284[] values() {
        return (Rusherhack$284[])C_0439.clone();
    }

    private Rusherhack$284() {
        int n2 = n;
        Rusherhack$284 member_0242 = this;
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

