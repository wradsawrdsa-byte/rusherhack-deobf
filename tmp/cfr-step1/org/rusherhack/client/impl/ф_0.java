/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;

/*
 * Renamed from org.rusherhack.client.impl.ф
 */
public abstract class ф_0
extends BooleanSetting {
    public ф_0(String object) {
        ф_0 ф_02 = object2;
        Object object2 = object;
        object = ф_02;
        ((BooleanSetting)object)((String)object2, (3 & 4) != 0);
    }

    public void Ȩ(Setting<?> ... settingArray) {
        Setting<?>[] settingArray2 = settingArray3;
        Setting<?>[] settingArray3 = settingArray;
        Setting<?>[] settingArray4 = settingArray = settingArray2;
        Setting.addSubSettings(settingArray3);
    }

    public abstract void Ή(int var1, int var2, RenderContext var3, IRenderer2D var4);
}

