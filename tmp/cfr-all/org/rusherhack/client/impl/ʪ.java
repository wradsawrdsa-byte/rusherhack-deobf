/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Version;

public final class ʪ
extends ToggleableModule {
    public static final ColorSetting r;
    public static ʪ Ĝ;
    public static final BooleanSetting ȧ;

    public ʪ() {
        ʪ ʪ2 = this;
        ʪ ʪ3 = ʪ2;
        super(ContextAction.$("{@K^4GAG"), Version.$(" X\bX\b\fX\nX"), ModuleCategory.RENDER);
        Ĝ = ʪ2;
        Setting[] settingArray = new Setting[2];
        settingArray[3 & 4] = r;
        settingArray[5 >> 2] = ȧ;
        Module.registerSettings(settingArray);
    }

    static {
        ColorSetting colorSetting = new ColorSetting(ContextAction.$("2FF"), Color.RED);
        ColorSetting colorSetting2 = ColorSetting.setRainbow(3 >> 1);
        r = ColorSetting.setThemeSync((2 ^ 3) != 0);
        ȧ = new BooleanSetting(Version.$("+\n\n"), 5 >> 2);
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

