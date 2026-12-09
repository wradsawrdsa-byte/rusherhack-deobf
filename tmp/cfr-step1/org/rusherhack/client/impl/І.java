/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 */
package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_151;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.command.arg.PlayerReference;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.ui.window.WindowContentHandlerBase;
import org.rusherhack.client.impl.events.game.ϗ;
import org.rusherhack.client.impl.Ș;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;

public final class І
extends ToggleableModule {
    private final BooleanSetting Ų;
    private final NumberSetting<Float> ϋ;
    private final BooleanSetting ӝ;
    private final BooleanSetting Ξ;
    private final NumberSetting<Float> Ƀ;
    private final BooleanSetting Ÿ;
    private final BooleanSetting І;
    private final NumberSetting<Integer> Ȍ;
    private final BooleanSetting ϯ;
    private final NumberSetting<Integer> А;
    private final StringSetting ê;
    private static final Map e = new HashMap(13);

    public І() {
        І і = this;
        І і2 = і;
        І і3 = і;
        super(WindowContentHandlerBase.$("11*\t&"), PlayerReference.$("*F\tJJJ\t"), ModuleCategory.PLAYER);
        І і4 = this;
        і.Ÿ = new BooleanSetting(WindowContentHandlerBase.$("#$\r"), (2 ^ 3) != 0);
        І і5 = this;
        і4.І = new BooleanSetting(PlayerReference.$(")"), (3 & 4) != 0);
        І і6 = this;
        ((І)((Object)new NumberSetting<Float>((String)WindowContentHandlerBase.$((String)"#$\r"), Float.valueOf((float)0.0f), Float.valueOf((float)-180.0f), Float.valueOf((float)180.0f)))).ϋ = NumberSetting.incremental(45.0);
        І і7 = this;
        ((І)((Object)new NumberSetting<Integer>((String)PlayerReference.$((String)"+\b\r\n"), Integer.valueOf((int)8), Integer.valueOf((int)4), Integer.valueOf((int)24)))).Ȍ = NumberSetting.setVisibility(() -> {
            int n = Ș.Ō();
            BooleanSetting booleanSetting = this.І;
            Boolean bl = (Boolean)Setting.getValue();
            if (!Boolean.booleanValue()) {
                return 3 >> 1;
            }
            return false;
        });
        І і8 = this;
        І і9 = this;
        і9.Ξ = new BooleanSetting(WindowContentHandlerBase.$("*,&"), (2 & 5) != 0);
        І і10 = this;
        this.Ų = new BooleanSetting(PlayerReference.$(")"), (3 ^ 3) != 0);
        І і11 = this;
        ((І)((Object)new NumberSetting<Float>((String)WindowContentHandlerBase.$((String)"*,&"), Float.valueOf((float)0.0f), Float.valueOf((float)-90.0f), Float.valueOf((float)90.0f)))).Ƀ = NumberSetting.incremental(1.0);
        І і12 = this;
        ((І)((Object)new NumberSetting<Integer>((String)PlayerReference.$((String)"+\b\r\n"), Integer.valueOf((int)8), Integer.valueOf((int)4), Integer.valueOf((int)24)))).А = NumberSetting.setVisibility(() -> {
            int n = Ș.ς();
            BooleanSetting booleanSetting = this.Ų;
            Boolean bl = (Boolean)Setting.getValue();
            if (!Boolean.booleanValue()) {
                return (2 ^ 3) != 0;
            }
            return false;
        });
        int n = Ș.ς();
        І і13 = this;
        І і14 = this;
        і14.ϯ = new BooleanSetting(WindowContentHandlerBase.$("<\n*+\t&"), (3 ^ 3) != 0);
        ((І)((Object)new StringSetting((String)PlayerReference.$((String)"$"), (String)WindowContentHandlerBase.$((String)"2<\n*+e$ Z-7")))).ê = StringSetting.setNameVisible((3 ^ 3) != 0);
        І і15 = this;
        this.ӝ = new BooleanSetting(PlayerReference.$("\""), 3 >> 2);
        BooleanSetting booleanSetting = this.Ÿ;
        Setting[] settingArray = new Setting[2];
        settingArray[3 ^ 3] = this.Ȍ;
        settingArray[3 >> 1] = this.І;
        Setting.addSubSettings(settingArray);
        BooleanSetting booleanSetting2 = this.І;
        Setting[] settingArray2 = new Setting[4 ^ 5];
        settingArray2[3 ^ 3] = this.ϋ;
        Setting.addSubSettings(settingArray2);
        Setting[] settingArray3 = new Setting[2];
        settingArray3[3 >> 2] = this.А;
        settingArray3[3 & 5] = this.Ų;
        Setting.addSubSettings(settingArray3);
        BooleanSetting booleanSetting3 = this.Ų;
        Setting[] settingArray4 = new Setting[5 >> 2];
        settingArray4[3 & 4] = this.Ƀ;
        Setting.addSubSettings(settingArray4);
        BooleanSetting booleanSetting4 = this.ϯ;
        Setting[] settingArray5 = new Setting[4 ^ 5];
        settingArray5[3 & 4] = this.ê;
        Setting.addSubSettings(settingArray5);
        І і16 = this;
        Setting[] settingArray6 = new Setting[4];
        settingArray6[5 >> 3] = this.Ÿ;
        settingArray6[2 ^ 3] = this.Ξ;
        settingArray6[2] = this.ϯ;
        settingArray6[3] = this.ӝ;
        Module.registerSettings(settingArray6);
    }

    @Subscribe
    private void Ɋ(EventUpdate object) {
        І і = object2;
        Object object2 = object;
        Object object3 = object = і;
        org.rusherhack.client.impl.І.I();
    }

    /*
     * Exception decompiling
     */
    private void I() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl231 : RETURN - null : trying to set 28 previously set to 30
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
    @Subscribe
    private void с(ϗ var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl113 : RETURN - null : trying to set 11 previously set to 12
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

