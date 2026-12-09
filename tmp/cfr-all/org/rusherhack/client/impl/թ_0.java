/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.render.ɭ;
import org.rusherhack.client.impl.Շ;
import org.rusherhack.core.command.exceptions.CommandException;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;

/*
 * Renamed from org.rusherhack.client.impl.թ
 */
public final class թ_0
extends TextHudElement {
    private final BooleanSetting ŗ;
    private final BooleanSetting ɑ;
    private final NumberSetting<Double> È;
    private final ColorSetting Ӗ;
    private final BooleanSetting Μ;
    private final EnumSetting<Շ> f;
    private final BooleanSetting τ;
    private final StringSetting ո;
    private static final Map q = new HashMap(13);

    @Override
    public double getScale() {
        double d2 = super.getScale();
        NumberSetting<Double> numberSetting = this.È;
        return (double)((Double)Setting.getValue() * Double.doubleValue());
    }

    public թ_0() {
        boolean bl = Շ.λ();
        թ_0 թ_02 = this;
        super(CommandException.$("nwIf"));
        թ_0 թ_03 = this;
        թ_02.È = new NumberSetting<Double>(ɭ.ȭ("Ls~|z"), 1.0, 0.5, 2.0);
        թ_0 թ_04 = this;
        թ_03.f = new EnumSetting<Շ>(CommandException.$("nwIf|O"), Շ.ONE);
        թ_0 թ_05 = this;
        թ_02.ɑ = new BooleanSetting(ɭ.ȭ("Kuld."), (3 & 5) != 0);
        թ_0 թ_06 = this;
        թ_02.Μ = new BooleanSetting(CommandException.$("F_aN pOfaOpa_fN{Tu"), 3 >> 1);
        թ_0 թ_07 = this;
        թ_02.τ = new BooleanSetting(ɭ.ȭ("^^PDWUM0P^Z0S_S"), 3 >> 1);
        թ_0 թ_08 = this;
        թ_02.ŗ = new BooleanSetting(CommandException.$("{^ysTkW}Hw"), (3 & 5) != 0);
        թ_0 թ_09 = this;
        թ_02.Ӗ = new ColorSetting(ɭ.ȭ("dzck0|sm"), Color.CYAN);
        թ_0 թ_010 = this;
        թ_02.ո = new StringSetting(CommandException.$("f_aN2IfH{Tu"), ɭ.ȭ("dzck"));
        BooleanSetting booleanSetting = թ_02.Μ;
        Setting[] settingArray = new Setting[5 >> 2];
        settingArray[3 >> 2] = this.τ;
        Setting.addSubSettings(settingArray);
        BooleanSetting booleanSetting2 = booleanSetting;
        BooleanSetting booleanSetting3 = this.ɑ;
        Setting[] settingArray2 = new Setting[2];
        settingArray2[2 & 5] = this.Μ;
        settingArray2[3 & 5] = this.ŗ;
        Setting.addSubSettings(settingArray2);
        թ_0 թ_011 = this;
        Setting[] settingArray3 = new Setting[5];
        settingArray3[5 >> 3] = this.È;
        settingArray3[5 >> 2] = this.f;
        settingArray3[2] = this.ɑ;
        settingArray3[3] = this.Ӗ;
        settingArray3[4] = this.ո;
        IFeatureConfigurable.registerSettings(settingArray3);
        թ_0 թ_012 = this;
        HudElement.setToggled((2 ^ 3) != 0);
        if (booleanSetting2 == false) {
            Setting.Ǭ(true);
        }
    }

    @Override
    public String getText() {
        return CommandException.$("NzSa{I2[|wJ{Y2NwIf");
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

