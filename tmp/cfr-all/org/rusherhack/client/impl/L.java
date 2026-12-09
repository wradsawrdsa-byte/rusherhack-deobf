/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1297
 *  net.minecraft.class_1792
 */
package org.rusherhack.client.impl;

import net.minecraft.class_1297;
import net.minecraft.class_1792;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.ɡ;
import org.rusherhack.client.impl.ʧ;
import org.rusherhack.client.impl.Ͱ;
import org.rusherhack.core.utils.ColorUtils;

public final class L
extends Enum<L> {
    public static final /* enum */ L STATIC;
    private static final /* synthetic */ L[] Ǉ;
    public static final /* enum */ L DYNAMIC;

    public static L valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(L.class, string2);
    }

    private L() {
        int n2 = n;
        L l = this;
    }

    private static L[] ԉ() {
        L[] lArray = new L[2];
        lArray[3 & 4] = DYNAMIC;
        lArray[5 >> 2] = STATIC;
        return lArray;
    }

    public int Җ(class_1792 object) {
        L l = l2;
        L l2 = object;
        object = l;
        if (object == DYNAMIC) {
            ʧ ʧ2 = Ͱ.Ҡ.ժ;
            int n = ʧ.ļ((class_1792)l2);
            return ColorUtils.transparency((int)Ͱ.Ҡ.Ӻ, ColorSetting.getAlpha());
        }
        ColorSetting colorSetting = Ͱ.Ҡ.Ӻ;
        return ColorSetting.getValueRGB();
    }

    static {
        DYNAMIC = new L();
        STATIC = new L();
        Ǉ = L.ԉ();
    }

    public int Ƴ(class_1297 object) {
        L l = l2;
        L l2 = object;
        object = l;
        if (object == DYNAMIC) {
            ɡ ɡ2 = Ͱ.Ҡ.Ǥ;
            L l3 = l2;
            int n = ɡ.Ŧ(class_1297.method_5864());
            return ColorUtils.transparency((int)Ͱ.Ҡ.Ӻ, ColorSetting.getAlpha());
        }
        ColorSetting colorSetting = Ͱ.Ҡ.Ӻ;
        return ColorSetting.getValueRGB();
    }

    public int ς(int n) {
        int n2 = n;
        L l = this;
        if (l == DYNAMIC) {
            int n3 = n2;
            return ColorUtils.transparency((int)Ͱ.Ҡ.Ӻ, ColorSetting.getAlpha());
        }
        ColorSetting colorSetting = Ͱ.Ҡ.Ӻ;
        return ColorSetting.getValueRGB();
    }

    public static L[] values() {
        return (L[])Ǉ.clone();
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

