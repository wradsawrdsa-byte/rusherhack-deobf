/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.setting.ColorSetting$RainbowMode;
import org.rusherhack.client.impl.Q;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;

public final class ɚ
extends EnumSetting {
    public final /* synthetic */ ColorSetting ϒ;

    public void О(ColorSetting$RainbowMode object) {
        ɚ ɚ2 = object2;
        Object object2 = object;
        Object object3 = object = ɚ2;
        super.setValue(object2);
        ColorSetting colorSetting = ((ɚ)object3).ϒ;
        ColorSetting.setRainbowMode((ColorSetting$RainbowMode)((Object)object2));
    }

    public ɚ(Q q, String string, ColorSetting$RainbowMode colorSetting$RainbowMode, ColorSetting setting) {
        ɚ ɚ2 = setting2;
        Setting setting2 = setting;
        setting = ɚ2;
        ((ɚ)setting).ϒ = setting2;
        super(string, colorSetting$RainbowMode);
    }

    @Override
    public Object getValue() {
        ɚ ɚ2 = this;
        return ɚ.ŭ();
    }

    @Override
    public void setValue(Object object) {
        ɚ ɚ2 = object2;
        Object object2 = object;
        Object object3 = object = ɚ2;
        ɚ.О((ColorSetting$RainbowMode)((Object)object2));
    }

    public ColorSetting$RainbowMode ŭ() {
        ColorSetting colorSetting = this.ϒ;
        return ColorSetting.getRainbowMode();
    }
}

