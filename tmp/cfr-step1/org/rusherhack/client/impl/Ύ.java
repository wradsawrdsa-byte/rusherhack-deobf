/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1792
 *  net.minecraft.class_1802
 */
package org.rusherhack.client.impl;

import net.minecraft.class_1792;
import net.minecraft.class_1802;

public final class Ύ
extends Enum<Ύ> {
    public final class_1792 item;
    public static final /* enum */ Ύ CRYSTAL = new Ύ(class_1802.field_8301);
    private static final /* synthetic */ Ύ[] µ;
    public static final /* enum */ Ύ CRAPPLE;
    public static final /* enum */ Ύ SHIELD;
    public static final /* enum */ Ύ GAPPLE;

    public static Ύ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Ύ.class, string2);
    }

    private static Ύ[] Ա() {
        Ύ[] ύArray = new Ύ[4];
        ύArray[3 & 4] = CRYSTAL;
        ύArray[3 & 5] = GAPPLE;
        ύArray[2] = CRAPPLE;
        ύArray[3] = SHIELD;
        return ύArray;
    }

    public static Ύ[] values() {
        return (Ύ[])µ.clone();
    }

    private Ύ(class_1792 object) {
        Ύ ύ = ύ2;
        Ύ ύ2 = object;
        object = ύ;
        object.item = ύ2;
    }

    static {
        GAPPLE = new Ύ(class_1802.field_8367);
        CRAPPLE = new Ύ(class_1802.field_8463);
        SHIELD = new Ύ(class_1802.field_8255);
        µ = Ύ.Ա();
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

