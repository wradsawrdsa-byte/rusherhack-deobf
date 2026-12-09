/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.Q;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;

public final class ȵ
extends NumberSetting {
    public final /* synthetic */ ColorSetting Ŧ;

    public void Ŏ(Integer object) {
        ȵ ȵ2 = object2;
        Object object2 = object;
        Object object3 = object = ȵ2;
        super.setValue(object2);
        ColorSetting colorSetting = ((ȵ)object3).Ŧ;
        Object object4 = object2;
        ColorSetting.setRainbowOffset(Integer.intValue());
    }

    @Override
    public Object getValue() {
        ȵ ȵ2 = this;
        return ȵ.ʀ();
    }

    public ȵ(Q q, String string, Integer n, Integer n2, Integer n3, ColorSetting setting) {
        ȵ ȵ2 = setting2;
        Setting setting2 = setting;
        setting = ȵ2;
        ((ȵ)setting).Ŧ = setting2;
        super(string, n, n2, n3);
    }

    @Override
    public void setValue(Object object) {
        ȵ ȵ2 = object2;
        Object object2 = object;
        Object object3 = object = ȵ2;
        ȵ.Ŏ((Integer)object2);
    }

    public Integer ʀ() {
        ColorSetting colorSetting = this.Ŧ;
        return ColorSetting.getRainbowOffset();
    }
}

