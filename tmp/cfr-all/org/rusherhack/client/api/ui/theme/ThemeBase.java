/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.ui.theme;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.ui.theme.ITheme;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.notification.type.Notification;
import org.rusherhack.core.setting.Setting;

public abstract class ThemeBase
implements ITheme {
    private final ColorSetting ò;
    private final List<Setting<?>> Ք;
    private final String ʕ;
    private final String Ė;
    private static Setting[] ʯ;

    public ThemeBase(String string, String string2, Color object) {
        ThemeBase themeBase = object2;
        Object object2 = object;
        object = themeBase;
        Setting[] settingArray = ThemeBase.ϝ();
        Object object3 = object;
        Object object4 = object3;
        int n = 3 & 5;
        Object object5 = object3;
        Object object6 = object;
        object();
        Object object7 = object;
        ((ThemeBase)object6).Ք = new ArrayList();
        Object object8 = object;
        ((ThemeBase)((Object)ColorSetting.setThemeSync((boolean)(5 >> 3)))).ò = ColorSetting.setThemeSyncAllowed((3 & 4) != 0);
        ((ThemeBase)object6).Ė = new ColorSetting(Notification.$("`7O7Q"), new Color(5 >> 3, 100, 255, 200));
        ((ThemeBase)object6).ʕ = string;
        ColorSetting colorSetting = ((ThemeBase)((Object)string2)).ò;
        Setting.setValue(object2);
        Setting[] settingArray2 = new Setting[colorSetting];
        settingArray2[3 & 4] = ((ThemeBase)object).ò;
        IFeatureConfigurable.registerSettings(settingArray2);
        Object object9 = object3;
        if (object9 == null) {
            Setting.Ǭ(false);
        }
    }

    @Override
    public Color getPrimaryColor() {
        ColorSetting colorSetting = this.ò;
        return ColorSetting.getValue();
    }

    @Override
    public List<Setting<?>> getSettings() {
        return this.Ք;
    }

    @Override
    public String getDescription() {
        return this.ʕ;
    }

    @Override
    public String getName() {
        return this.Ė;
    }

    @Override
    public ColorSetting getColorSetting() {
        return this.ò;
    }

    public static void ҵ(Setting[] settingArray) {
        ʯ = settingArray;
    }

    public static Setting[] ϝ() {
        return ʯ;
    }

    static {
        if (ThemeBase.ϝ() == null) {
            ThemeBase.ҵ(new Setting[2]);
        }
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

