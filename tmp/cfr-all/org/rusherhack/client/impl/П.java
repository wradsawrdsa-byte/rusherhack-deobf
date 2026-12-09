/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.HudElement$SnapPoint;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.client.љ;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;

public final class П
extends TextHudElement {
    private final StringSetting π;
    private final BooleanSetting Ք;
    private static final Map p = new HashMap(13);

    public П() {
        super(StringCapture.$(".;*=\".=$"), (3 ^ 3) != 0);
        П п = this;
        this.π = new StringSetting(BlockReference.$("/"), "rusherhack");
        П п2 = this;
        boolean bl = 3 >> 1;
        ((П)((Object)new BooleanSetting((String)StringCapture.$((String)"' 8o\b&;o.<'"), (Boolean)Boolean.valueOf((boolean)bl)))).Ք = BooleanSetting.setVisibility(() -> 3 >> 2);
        П п5 = this;
        п5 = п5;
        п5 = п3;
        int n = 5 >> 2;
        П п6 = п3;
        HudElement.setDescription(BlockReference.$("$24pw62:%"));
        HudElement.setToggled((boolean)this);
        HudElement.setSnapPoint(HudElement$SnapPoint.TOP_LEFT);
        Setting[] settingArray = new Setting[2 ^ 3];
        settingArray[3 >> 2] = this.π;
        IFeatureConfigurable.registerSettings(settingArray);
        П п7 = this;
        Setting[] settingArray2 = new Setting[5 >> 2];
        settingArray2[5 >> 3] = this.Ք;
        IFeatureConfigurable.registerSettings(settingArray2);
    }

    @Override
    public String getText() {
        П п = object;
        StringSetting stringSetting = п.π;
        Object object = (String)Setting.getValue();
        String string = љ.þ;
        Object object2 = object;
        String string2 = "";
        object = String.replace(StringCapture.$("d"), string2);
        return (String)object + " cracked by sub5larp [" + string + "]";
    }

    private static String e(byte[] byArray) {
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

