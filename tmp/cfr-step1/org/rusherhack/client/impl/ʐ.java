/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1934
 */
package org.rusherhack.client.impl;

import net.minecraft.class_1934;

public final class ʐ
extends Enum<ʐ> {
    public static final /* enum */ ʐ CREATIVE;
    public final class_1934 gameType;
    public static final /* enum */ ʐ SURVIVAL;
    public static final /* enum */ ʐ SPECTATOR;
    public static final /* enum */ ʐ ADVENTURE;
    private static final /* synthetic */ ʐ[] К;

    static {
        SURVIVAL = new ʐ(class_1934.field_9215);
        CREATIVE = new ʐ(class_1934.field_9220);
        SPECTATOR = new ʐ(class_1934.field_9219);
        ADVENTURE = new ʐ(class_1934.field_9216);
        К = ʐ.ҕ();
    }

    private static ʐ[] ҕ() {
        ʐ[] ʐArray = new ʐ[4];
        ʐArray[3 >> 2] = SURVIVAL;
        ʐArray[3 >> 1] = CREATIVE;
        ʐArray[2] = SPECTATOR;
        ʐArray[3] = ADVENTURE;
        return ʐArray;
    }

    public static ʐ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ʐ.class, string2);
    }

    private ʐ(class_1934 object) {
        ʐ ʐ2 = ʐ3;
        ʐ ʐ3 = object;
        object = ʐ2;
        object.gameType = ʐ3;
    }

    public static ʐ[] values() {
        return (ʐ[])К.clone();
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

