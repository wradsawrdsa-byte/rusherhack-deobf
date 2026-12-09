/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2561
 *  net.minecraft.class_357
 */
package org.rusherhack.client.impl;

import java.text.DecimalFormat;
import net.minecraft.class_2561;
import net.minecraft.class_357;
import org.rusherhack.client.impl.ĵ;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.MathUtils;

public final class ɽ
extends class_357 {
    public final /* synthetic */ ĵ ý;

    public void method_25346() {
        ɽ ɽ2 = this;
        DecimalFormat decimalFormat = this.ý.ǒ;
        ɽ ɽ3 = ɽ2;
        NumberSetting<Double> numberSetting = ɽ2.ý.Ē;
        ɽ.method_25355((class_2561)((class_2561)class_2561.method_43470((String)("Delay: " + DecimalFormat.format(Setting.getValue()) + "s"))));
    }

    public ɽ(ĵ ĵ2, int n, int n2, int n3, int n4, class_2561 object, double d2) {
        ɽ ɽ2 = ɽ3;
        ɽ ɽ3 = object;
        object = ɽ2;
        object.ý = ĵ2;
        super(n, n2, n3, n4, (class_2561)ɽ3, d2);
    }

    public void method_25344() {
        long l;
        this.ý.đ = l = System.currentTimeMillis();
        NumberSetting<Double> numberSetting = this.ý.Ē;
        Double d2 = (Double)NumberSetting.getMaximum();
        double d3 = Double.doubleValue();
        NumberSetting<Double> numberSetting2 = this.ý.Ē;
        double d4 = this.field_22753 * d3;
        NumberSetting<Double> numberSetting3 = this.ý.Ē;
        Double d5 = (Double)NumberSetting.getMinimum();
        double d6 = Double.doubleValue();
        NumberSetting.setValue(MathUtils.clamp(this.ý.Ē, (Double)NumberSetting.getMaximum(), Double.doubleValue()));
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

