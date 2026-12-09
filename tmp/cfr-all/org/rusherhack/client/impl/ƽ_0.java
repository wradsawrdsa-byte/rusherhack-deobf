/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.setting.ColorSetting$RainbowMode;
import org.rusherhack.client.impl.Ŧ;
import org.rusherhack.core.setting.Setting;

/*
 * Renamed from org.rusherhack.client.impl.ƽ
 */
public final class ƽ_0
extends ColorSetting {
    public final /* synthetic */ Ŧ ψ;

    public ƽ_0(Ŧ ŧ, String string, Color object) {
        ƽ_0 ƽ_02 = object2;
        Object object2 = object;
        object = ƽ_02;
        ((ƽ_0)object).ψ = ŧ;
        ((ColorSetting)object)(string, (Color)object2);
    }

    @Override
    public void setHue(float f) {
        float f2 = f;
        ƽ_0 ƽ_02 = this;
        Ŧ ŧ = ƽ_02.ψ;
        ColorSetting colorSetting = Ŧ.primaryColor();
        ColorSetting.setHue(f2);
    }

    @Override
    public void setBlue(int n) {
        int n2 = n;
        ƽ_0 ƽ_02 = this;
        Ŧ ŧ = ƽ_02.ψ;
        ColorSetting colorSetting = Ŧ.primaryColor();
        ColorSetting.setBlue(n2);
    }

    @Override
    public boolean isAlphaAllowed() {
        Ŧ ŧ = this.ψ;
        ColorSetting colorSetting = Ŧ.primaryColor();
        return ColorSetting.isAlphaAllowed();
    }

    @Override
    public boolean isRainbow() {
        Ŧ ŧ = this.ψ;
        ColorSetting colorSetting = Ŧ.primaryColor();
        return ColorSetting.isRainbow();
    }

    @Override
    public void setAlpha(int n) {
        int n2 = n;
        ƽ_0 ƽ_02 = this;
        Ŧ ŧ = ƽ_02.ψ;
        ColorSetting colorSetting = Ŧ.primaryColor();
        ColorSetting.setAlpha(n2);
    }

    @Override
    public void setRed(int n) {
        int n2 = n;
        ƽ_0 ƽ_02 = this;
        Ŧ ŧ = ƽ_02.ψ;
        ColorSetting colorSetting = Ŧ.primaryColor();
        ColorSetting.setRed(n2);
    }

    @Override
    public Color getValue() {
        Ŧ ŧ = this.ψ;
        ColorSetting colorSetting = Ŧ.primaryColor();
        return ColorSetting.getValue();
    }

    @Override
    public void setGreen(int n) {
        int n2 = n;
        ƽ_0 ƽ_02 = this;
        Ŧ ŧ = ƽ_02.ψ;
        ColorSetting colorSetting = Ŧ.primaryColor();
        ColorSetting.setGreen(n2);
    }

    @Override
    public ColorSetting setRainbow(boolean bl) {
        boolean bl2 = bl;
        ƽ_0 ƽ_02 = this;
        Ŧ ŧ = ƽ_02.ψ;
        ColorSetting colorSetting = Ŧ.primaryColor();
        return ColorSetting.setRainbow(bl2);
    }

    @Override
    public boolean isRainbowAllowed() {
        Ŧ ŧ = this.ψ;
        ColorSetting colorSetting = Ŧ.primaryColor();
        return ColorSetting.isRainbowAllowed();
    }

    @Override
    public Color getRealValue() {
        Ŧ ŧ = this.ψ;
        ColorSetting colorSetting = Ŧ.primaryColor();
        return ColorSetting.getValue();
    }

    @Override
    public int getAlpha() {
        Ŧ ŧ = this.ψ;
        ColorSetting colorSetting = Ŧ.primaryColor();
        return ColorSetting.getAlpha();
    }

    public void ŭ(Color object) {
        ƽ_0 ƽ_02 = object2;
        Object object2 = object;
        object = ƽ_02;
        Ŧ ŧ = ((ƽ_0)object).ψ;
        ColorSetting colorSetting = Ŧ.primaryColor();
        Setting.setValue(object2);
    }

    @Override
    public void setRainbowOffset(int n) {
        int n2 = n;
        ƽ_0 ƽ_02 = this;
        Ŧ ŧ = ƽ_02.ψ;
        ColorSetting colorSetting = Ŧ.primaryColor();
        ColorSetting.setRainbowOffset(n2);
    }

    @Override
    public int getRainbowOffset() {
        Ŧ ŧ = this.ψ;
        ColorSetting colorSetting = Ŧ.primaryColor();
        return ColorSetting.getRainbowOffset();
    }

    @Override
    public void setValue(Object object) {
        ƽ_0 ƽ_02 = object2;
        Object object2 = object;
        Object object3 = object = ƽ_02;
        ƽ_0.ŭ((Color)object2);
    }

    @Override
    public ColorSetting$RainbowMode getRainbowMode() {
        Ŧ ŧ = this.ψ;
        ColorSetting colorSetting = Ŧ.primaryColor();
        return ColorSetting.getRainbowMode();
    }

    @Override
    public boolean reset() {
        Ŧ ŧ = this.ψ;
        ColorSetting colorSetting = Ŧ.primaryColor();
        return Setting.reset();
    }

    @Override
    public void setRainbowMode(ColorSetting$RainbowMode object) {
        ƽ_0 ƽ_02 = object2;
        Object object2 = object;
        object = ƽ_02;
        Ŧ ŧ = ((ƽ_0)object).ψ;
        ColorSetting colorSetting = Ŧ.primaryColor();
        ColorSetting.setRainbowMode((ColorSetting$RainbowMode)((Object)object2));
    }
}

