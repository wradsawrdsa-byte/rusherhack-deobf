/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.impl.Z;
import org.rusherhack.client.impl.render.ę;
import org.rusherhack.client.impl.Ĩ;
import org.rusherhack.client.impl.ŝ_0;

public final class ɭ
extends Z {
    private final ColorSetting Ы;

    @Override
    public boolean mouseClicked(double d2, double d3, int n) {
        ɭ ɭ2;
        boolean bl = Ĩ.З();
        int n2 = n;
        ɭ ɭ3 = ɭ2 = this;
        if (ŝ_0.ͷ(d2, d3) && n2 == 0) {
            ɭ ɭ4 = ɭ2;
            ColorSetting colorSetting = ɭ4.Ы;
            ColorSetting colorSetting2 = ɭ4.Ы;
            ColorSetting.setThemeSync(!ColorSetting.isThemeSync() ? 5 >> 2 : false);
            return (2 ^ 3) != 0;
        }
        return super.mouseClicked(d2, d3, n2);
    }

    public ɭ(PanelBase<?> panelBase, ŝ_0 ŝ_02, ColorSetting object) {
        ɭ ɭ2 = object2;
        Object object2 = object;
        object = ɭ2;
        ((Z)object)(panelBase, ŝ_02);
        ((ɭ)object).Ы = object2;
    }

    @Override
    public boolean ф() {
        ColorSetting colorSetting = this.Ы;
        return ColorSetting.isThemeSync();
    }

    @Override
    public String Қ() {
        return ę.ӭ("L}}&a{");
    }

    private static String b(byte[] byArray) {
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

