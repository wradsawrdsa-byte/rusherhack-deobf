/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_5498
 */
package org.rusherhack.client.impl;

import net.minecraft.class_5498;

public final class Ƌ
extends Enum<Ƌ> {
    public final class_5498 cameraType;
    public static final /* enum */ Ƌ FIRST_PERSON = new Ƌ(class_5498.field_26664);
    private static final /* synthetic */ Ƌ[] ѧ;
    public static final /* enum */ Ƌ THIRD_PERSON = new Ƌ(class_5498.field_26665);
    public static final /* enum */ Ƌ DYNAMIC = new Ƌ(null);

    public static Ƌ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Ƌ.class, string2);
    }

    private static Ƌ[] Ϩ() {
        Ƌ[] ƌArray = new Ƌ[3];
        ƌArray[5 >> 3] = FIRST_PERSON;
        ƌArray[3 >> 1] = THIRD_PERSON;
        ƌArray[2] = DYNAMIC;
        return ƌArray;
    }

    public static Ƌ[] values() {
        return (Ƌ[])ѧ.clone();
    }

    static {
        ѧ = Ƌ.Ϩ();
    }

    private Ƌ(class_5498 object) {
        Ƌ ƌ = ƌ2;
        Ƌ ƌ2 = object;
        object = ƌ;
        object.cameraType = ƌ2;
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

