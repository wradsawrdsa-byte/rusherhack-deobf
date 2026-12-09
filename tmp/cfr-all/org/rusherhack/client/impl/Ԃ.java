/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.impl.events.game.render.É;
import org.rusherhack.client.impl.render.ԡ;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;

public final class Ԃ
extends ToggleableModule {
    public final NumberSetting<Double> Ѱ;
    private static final Map e = new HashMap(13);

    public Ԃ() {
        Ԃ ԃ = this;
        int n = 4 ^ 5;
        Ԃ ԃ2 = ԃ;
        super(ԡ.Ǥ("\\=BY1E"), PlayerInput.$("<ZRXQ^RQNRRU\\X\\UTUOXNS"), ModuleCategory.RENDER);
        Ԃ ԃ3 = this;
        ((Ԃ)((Object)new NumberSetting<Double>((String)ԡ.Ǥ((String)"\\+A9[;P"), Double.valueOf((double)4.0), Double.valueOf((double)1.0), Double.valueOf((double)20.0)))).Ѱ = NumberSetting.incremental(0.1);
        Setting[] settingArray = new Setting[ԃ];
        settingArray[3 ^ 3] = this.Ѱ;
        Module.registerSettings(settingArray);
    }

    @Override
    public String getMetadata() {
        NumberSetting<Double> numberSetting = this.Ѱ;
        return String.valueOf(Setting.getValue());
    }

    @Subscribe(priority=999)
    private void Ȇ(É object) {
        Ԃ ԃ = object2;
        Object object2 = object;
        object = ԃ;
        NumberSetting<Double> numberSetting = ((Ԃ)object).Ѱ;
        Double d2 = (Double)Setting.getValue();
        double d3 = Double.doubleValue();
        Object object3 = object2;
        É.Ξ((float)d3);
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

