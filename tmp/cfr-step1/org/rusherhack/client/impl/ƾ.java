/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  baritone.api.Settings$Setting
 */
package org.rusherhack.client.impl;

import baritone.api.Settings;
import org.rusherhack.client.impl.ț_0;
import org.rusherhack.core.setting.BooleanSetting;

public final class ƾ
extends BooleanSetting {
    public final /* synthetic */ Settings.Setting ŷ;

    @Override
    public Object getValue() {
        ƾ ƾ2 = this;
        return ƾ.Ħ();
    }

    @Override
    public Object getDefaultValue() {
        ƾ ƾ2 = this;
        return ƾ.ӻ();
    }

    @Override
    public void setValue(Object object) {
        ƾ ƾ2 = object2;
        Object object2 = object;
        Object object3 = object = ƾ2;
        ƾ.Ț((Boolean)object2);
    }

    public Boolean ӻ() {
        return (Boolean)this.ŷ.defaultValue;
    }

    public Boolean Ħ() {
        return (Boolean)this.ŷ.value;
    }

    public ƾ(ț_0 ț_02, String string, Boolean bl, Settings.Setting object) {
        ƾ ƾ2 = ƾ3;
        ƾ ƾ3 = object;
        object = ƾ2;
        object.ŷ = ƾ3;
        super(string, bl);
    }

    public void Ț(Boolean object) {
        Object object2;
        ƾ ƾ2 = object3;
        Object object3 = object;
        object = ƾ2;
        ((ƾ)object).ŷ.value = object2 = object3;
    }
}

