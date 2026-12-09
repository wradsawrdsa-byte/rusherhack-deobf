/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.impl.ŝ_0;
import org.rusherhack.client.impl.ȣ_0;
import org.rusherhack.client.impl.ԁ;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;

public final class Ά
extends ԁ<BooleanSetting> {
    @Override
    public boolean ф() {
        BooleanSetting booleanSetting = (BooleanSetting)((ԁ)this).ƀ;
        Boolean bl = (Boolean)Setting.getValue();
        return Boolean.booleanValue();
    }

    @Override
    public boolean mouseClicked(double d2, double d3, int n) {
        Ά ά;
        boolean bl = ȣ_0.Д();
        int n2 = n;
        Ά ά2 = ά = this;
        if (ŝ_0.ͷ(d2, d3) && n2 == 0) {
            BooleanSetting booleanSetting = (BooleanSetting)((ԁ)ά).ƀ;
            BooleanSetting booleanSetting2 = (BooleanSetting)((ԁ)ά).ƀ;
            Boolean bl2 = (Boolean)Setting.getValue();
            Setting.setValue((!Boolean.booleanValue() ? 4 ^ 5 : 0) != 0);
            return (2 ^ 3) != 0;
        }
        return super.mouseClicked(d2, d3, n2);
    }

    public Ά(PanelBase<?> panelBase, ŝ_0 ŝ_02, BooleanSetting ԁ2) {
        Ά ά = ԁ3;
        ԁ<Object> ԁ3 = ԁ2;
        ԁ2 = ά;
        ԁ2(panelBase, ŝ_02, ԁ3);
    }
}

