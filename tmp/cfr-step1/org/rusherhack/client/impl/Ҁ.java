/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.command.exceptions.CommandException;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;

public final class Ҁ
extends ToggleableModule {
    public final BooleanSetting ʱ;
    private final BooleanSetting ҥ;
    public final BooleanSetting Ơ;
    private final BooleanSetting ǥ;
    private final ColorSetting М;
    private final BooleanSetting А;
    public final ColorSetting Ƶ;
    public final ColorSetting ώ;
    public final BooleanSetting ӄ;
    private final BooleanSetting Ϋ;
    public final BooleanSetting Х;
    private final ColorSetting ӿ;
    public final ColorSetting ʡ;
    private final ColorSetting ŗ;
    public static Ҁ Ӝ;
    public final ColorSetting ɣ;
    public final BooleanSetting Э;
    public final BooleanSetting Щ;
    public final ColorSetting l;
    private static final Map e;

    public Ҁ() {
        Ҁ ҁ = this;
        Ҁ ҁ2 = ҁ;
        Ҁ ҁ3 = ҁ;
        Ҁ ҁ4 = ҁ;
        Ҁ ҁ5 = ҁ;
        Ҁ ҁ6 = ҁ;
        super(CommandException.$("WTdS`U|WwTf"), BindManagerBase.$("&$'\bb*b,\r+\t-/,"), ModuleCategory.WORLD);
        Ҁ ҁ7 = this;
        ҁ.ʱ = new BooleanSetting(CommandException.$("EU`Vv"), BindManagerBase.$("#%1[6'[!.0[-b*b\f-\t."), (3 & 4) != 0);
        Ҁ ҁ8 = this;
        ((Ҁ)((Object)new ColorSetting((String)CommandException.$((String)"QU~U`"), (Color)Color.CYAN))).ʡ = ColorSetting.setAlphaAllowed((3 ^ 3) != 0);
        Ҁ ҁ9 = this;
        ҁ7.ǥ = new BooleanSetting(BindManagerBase.$("=-"), (3 ^ 3) != 0);
        Ҁ ҁ10 = this;
        ҁ.А = new BooleanSetting(CommandException.$("]LwHeU`Vv"), (3 & 5) != 0);
        Ҁ ҁ11 = this;
        ҁ.ӿ = new ColorSetting(BindManagerBase.$("8--\t"), Color.CYAN);
        Ҁ ҁ12 = this;
        ҁ.ҥ = new BooleanSetting(CommandException.$("twNz_`"), (4 ^ 5) != 0);
        Ҁ ҁ13 = this;
        ҁ.М = new ColorSetting(BindManagerBase.$("8--\t"), Color.CYAN);
        Ҁ ҁ14 = this;
        ҁ.Ϋ = new BooleanSetting(CommandException.$("WTv"), (4 ^ 5) != 0);
        Ҁ ҁ15 = this;
        ҁ.ŗ = new ColorSetting(BindManagerBase.$("8--\t"), Color.CYAN);
        Ҁ ҁ16 = this;
        ҁ.Щ = new BooleanSetting(CommandException.$("AQk"), BindManagerBase.$("#%1[6'[!.0[-b*b\b)"), (3 ^ 3) != 0);
        Ҁ ҁ17 = this;
        ҁ.ӄ = new BooleanSetting(CommandException.$("]LwHeU`Vv"), (4 ^ 5) != 0);
        Ҁ ҁ18 = this;
        ((Ҁ)((Object)new ColorSetting((String)BindManagerBase.$((String)"8--\t"), (Color)Color.CYAN))).Ƶ = ColorSetting.setAlphaAllowed((2 & 5) != 0);
        Ҁ ҁ19 = this;
        ҁ.Э = new BooleanSetting(CommandException.$("twNz_`"), (4 ^ 5) != 0);
        Ҁ ҁ20 = this;
        ((Ҁ)((Object)new ColorSetting((String)BindManagerBase.$((String)"8--\t"), (Color)Color.CYAN))).ώ = ColorSetting.setAlphaAllowed(5 >> 3);
        Ҁ ҁ21 = this;
        ҁ.Ơ = new BooleanSetting(CommandException.$("WTv"), (2 ^ 3) != 0);
        Ҁ ҁ22 = this;
        ((Ҁ)((Object)new ColorSetting((String)BindManagerBase.$((String)"8--\t"), (Color)Color.CYAN))).l = ColorSetting.setAlphaAllowed((3 ^ 3) != 0);
        Ҁ ҁ23 = this;
        ҁ.Х = new BooleanSetting(CommandException.$("QV}Ov"), BindManagerBase.$("8*,'\bb*b--\tb$[!-&\b"), (2 & 5) != 0);
        Ҁ ҁ24 = this;
        ((Ҁ)((Object)new ColorSetting((String)CommandException.$((String)"QU~U`"), (Color)Color.CYAN))).ɣ = ColorSetting.setAlphaAllowed((3 ^ 3) != 0);
        Ӝ = ҁ;
        BooleanSetting booleanSetting = ҁ.ʱ;
        Setting[] settingArray = new Setting[2 ^ 3];
        settingArray[2 & 5] = this.ʡ;
        Setting.addSubSettings(settingArray);
        BooleanSetting booleanSetting2 = this.ǥ;
        Setting[] settingArray2 = new Setting[3];
        settingArray2[3 >> 2] = this.А;
        settingArray2[5 >> 2] = this.ҥ;
        settingArray2[2] = this.Ϋ;
        Setting.addSubSettings(settingArray2);
        BooleanSetting booleanSetting3 = this.А;
        Setting[] settingArray3 = new Setting[5 >> 2];
        settingArray3[2 & 5] = this.ӿ;
        Setting.addSubSettings(settingArray3);
        BooleanSetting booleanSetting4 = this.ҥ;
        Setting[] settingArray4 = new Setting[4 ^ 5];
        settingArray4[2 & 5] = this.М;
        Setting.addSubSettings(settingArray4);
        BooleanSetting booleanSetting5 = this.Ϋ;
        Setting[] settingArray5 = new Setting[2 ^ 3];
        settingArray5[2 & 5] = this.ŗ;
        Setting.addSubSettings(settingArray5);
        BooleanSetting booleanSetting6 = this.Щ;
        Setting[] settingArray6 = new Setting[3];
        settingArray6[2 & 5] = this.ӄ;
        settingArray6[3 & 5] = this.Э;
        settingArray6[2] = this.Ơ;
        Setting.addSubSettings(settingArray6);
        BooleanSetting booleanSetting7 = this.ӄ;
        Setting[] settingArray7 = new Setting[3 >> 1];
        settingArray7[3 & 4] = this.Ƶ;
        Setting.addSubSettings(settingArray7);
        BooleanSetting booleanSetting8 = this.Э;
        Setting[] settingArray8 = new Setting[3 >> 1];
        settingArray8[3 >> 2] = this.ώ;
        Setting.addSubSettings(settingArray8);
        BooleanSetting booleanSetting9 = this.Ơ;
        Setting[] settingArray9 = new Setting[5 >> 2];
        settingArray9[2 & 5] = this.l;
        Setting.addSubSettings(settingArray9);
        BooleanSetting booleanSetting10 = this.Х;
        Setting[] settingArray10 = new Setting[3 >> 1];
        settingArray10[3 & 4] = this.ɣ;
        Setting.addSubSettings(settingArray10);
        Ҁ ҁ25 = this;
        Setting[] settingArray11 = new Setting[3];
        settingArray11[3 & 4] = this.ʱ;
        settingArray11[3 & 5] = this.Щ;
        settingArray11[2] = this.Х;
        Module.registerSettings(settingArray11);
    }

    static {
        e = new HashMap(13);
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

