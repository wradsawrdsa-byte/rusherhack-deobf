/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_11659
 *  net.minecraft.class_1297
 *  net.minecraft.class_151
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_11659;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import org.rusherhack.client.api.events.render.EventRenderEntity;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.impl.ȇ;
import org.rusherhack.client.impl.ʏ;
import org.rusherhack.client.impl.ʡ;
import org.rusherhack.client.impl.ҳ_0;
import org.rusherhack.core.command.exceptions.CommandException;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;

public final class Ý
extends ToggleableModule {
    private final ȇ Ԏ;
    private final BooleanSetting Ƽ;
    private final EnumSetting<ҳ_0> ĭ;
    private final ColorSetting î;
    private final NullSetting ί;
    public static Ý Ρ;
    private final NumberSetting<Integer> ƚ;
    private final EnumSetting<ʡ> ă;
    private static final Map e;

    /*
     * Exception decompiling
     */
    private boolean Ђ(class_1297 var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl36 : ICONST_0 - null : trying to set 0 previously set to 1
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Exception decompiling
     */
    @Subscribe(stage=Stage.ON)
    private void ʟ(EventRenderEntity var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl35 : RETURN - null : trying to set 2 previously set to 5
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public Ý() {
        super(PlayerInput.$("~\\N"), CommandException.$("yz[|]wfRwe[kUv_~I2[`_2HwTv_`_v"), ModuleCategory.RENDER);
        ColorSetting colorSetting;
        Ý ý = this;
        this.ĭ = new EnumSetting<ҳ_0>(PlayerInput.$("8RX"), ҳ_0.FILL);
        Ý ý2 = this;
        boolean bl = 3 & 5;
        ((Ý)((Object)new BooleanSetting((String)CommandException.$((String)"UV{Tf"), (Boolean)Boolean.valueOf((boolean)bl)))).Ƽ = BooleanSetting.setVisibility(() -> {
            EnumSetting<ҳ_0> enumSetting = this.ĭ;
            ҳ_0 ҳ_02 = (ҳ_0)((Object)((Object)((Object)Setting.getValue())));
            return ҳ_0.equals((Object)ҳ_0.NORMAL);
        });
        Ý ý5 = this;
        ý5 = this;
        ý5 = ý5;
        ((Ý)((Object)new NullSetting((String)PlayerInput.$((String)"{Q&XISN")))).ί = NullSetting.setVisibility(() -> {
            EnumSetting<ҳ_0> enumSetting = this.ĭ;
            ҳ_0 ҳ_02 = (ҳ_0)((Object)((Object)((Object)Setting.getValue())));
            return ҳ_0.equals((Object)ҳ_0.FILL);
        });
        Ý ý6 = this;
        this.ă = new EnumSetting<ʡ>(CommandException.$("QU~U`w}^w"), ʡ.STATIC);
        Ý ý7 = this;
        ColorSetting colorSetting = colorSetting;
        colorSetting = new ColorSetting(PlayerInput.$("~QO"), Color.CYAN);
        Setting setting = ColorSetting.setVisibility(() -> {
            EnumSetting<ʡ> enumSetting = this.ă;
            ʡ ʡ2 = (ʡ)((Object)((Object)((Object)Setting.getValue())));
            return ʡ.equals((Object)ʡ.CUSTOM);
        });
        ((Ý)((Object)ColorSetting.setAlphaAllowed((3 & 4) != 0))).î = ColorSetting.setThemeSync(3 >> 1);
        Ý ý10 = this;
        ý10 = ý10;
        ý10 = this;
        ý10.ƚ = new NumberSetting<Integer>(CommandException.$("SVbRs"), 50, 3 & 4, 255);
        Ý ý12 = ý8;
        ý12 = this;
        ((Ý)((Object)ȇ.ő())).Ԏ = ȇ.ӿ(3 >> 1);
        Ρ = ȇ.Є(3 >> 2, (4 ^ 5) != 0);
        NullSetting nullSetting = ((Ý)((Object)new ʏ((Ý)this, (String)PlayerInput.$((String)"0STTN"), (String)CommandException.$((String)"y}TtSuO`_2Nz_2_|N{NkfCb_a")))).ί;
        Setting[] settingArray = new Setting[3];
        settingArray[3 & 4] = this.ă;
        settingArray[5 >> 2] = this.î;
        settingArray[2] = this.ƚ;
        Setting.addSubSettings(settingArray);
        Ý ý13 = this;
        Setting[] settingArray2 = new Setting[4];
        settingArray2[5 >> 3] = this.ĭ;
        settingArray2[3 & 5] = this.Ƽ;
        settingArray2[2] = this.ί;
        settingArray2[3] = this.Ԏ;
        Module.registerSettings(settingArray2);
    }

    /*
     * Exception decompiling
     */
    private class_11659 ɞ(class_1297 var1, class_11659 var2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl70 : CHECKCAST - null : trying to set 3 previously set to 5
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    static {
        e = new HashMap(13);
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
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

