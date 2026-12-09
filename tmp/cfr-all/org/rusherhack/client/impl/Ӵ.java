/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;

public final class Ӵ
extends NumberSetting {
    public Ӵ(String string, String string2, Float f, Float f2, Float numberSetting) {
        Ӵ ӵ = numberSetting2;
        NumberSetting<Object> numberSetting2 = numberSetting;
        numberSetting = ӵ;
        numberSetting(string, string2, f, f2, numberSetting2);
    }

    public Float ĩ() {
        Ӵ ӵ = this;
        return (Float)Setting.getValue();
    }

    public Float ƀ() {
        Ӵ ӵ = this;
        return (Float)Setting.getValue();
    }

    public Number getMinimum() {
        Ӵ ӵ = this;
        return Ӵ.ƀ();
    }

    public Number getMaximum() {
        Ӵ ӵ = this;
        return Ӵ.ĩ();
    }
}

