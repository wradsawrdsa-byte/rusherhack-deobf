/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1297
 *  net.minecraft.class_151
 *  net.minecraft.class_1799
 *  net.minecraft.class_2338
 *  net.minecraft.class_2680
 *  net.minecraft.class_304
 *  net.minecraft.class_638
 */
package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_1799;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_304;
import net.minecraft.class_638;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.DrawMode;
import org.rusherhack.client.impl.Á;
import org.rusherhack.client.impl.Ɯ;
import org.rusherhack.client.impl.ȇ;
import org.rusherhack.client.impl.ϟ_0;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;

public final class ɶ
extends ToggleableModule {
    private class_1297 ʳ;
    private final BooleanSetting Ϫ;
    private final EnumSetting<ϟ_0> Ʌ;
    private final BooleanSetting ë;
    private final BooleanSetting щ;
    private final BooleanSetting ң;
    private class_2338 Ł;
    private final BooleanSetting ȡ;
    private final BooleanSetting ф;
    private final ȇ ĸ;
    private final BooleanSetting ʝ;
    private static final Map e = new HashMap(13);

    /*
     * Exception decompiling
     */
    @Subscribe
    private void ƪ(EventUpdate var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl158 : CHECKCAST - null : trying to set 15 previously set to 16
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

    @Override
    public void onDisable() {
        class_304 class_3042 = Globals.mc.field_1690.field_1886;
        class_304.method_23481((3 & 4) != 0);
        Object var7_1 = null;
        this.Ł = var7_1;
    }

    /*
     * Exception decompiling
     */
    private boolean λ(class_2338 var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl98 : ILOAD - null : trying to set 12 previously set to 8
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

    @Override
    public void onEnable() {
        Object var7_1 = null;
        this.Ł = var7_1;
    }

    private static /* synthetic */ double lambda$onUpdate$7(class_2338 class_23382, class_1799 class_17992) {
        class_2338 class_23383 = class_23382;
        class_23382 = class_17992;
        class_17992 = class_23383;
        Ɯ ɯ = Ɯ.Û;
        class_2338 class_23384 = class_23382;
        class_2680 class_26802 = class_638.method_8320((class_2338)((class_2338)class_17992));
        return Ɯ.Ƴ((class_1799)Globals.mc.field_1687, class_26802);
    }

    public ɶ() {
        super(DrawMode.$("ErphInjb"), Á.Ӿ("2#(:&#.4&;+.g:.9\"$"), ModuleCategory.PLAYER);
        ȇ ȇ2;
        ɶ ɶ2 = this;
        this.Ʌ = new EnumSetting<ϟ_0>(DrawMode.$("Ih`b"), ϟ_0.CONTINUOUS);
        ɶ ɶ3 = this;
        ((ɶ)((Object)new BooleanSetting((String)Á.Ӿ((String)"(42$\"3"), (Boolean)Boolean.valueOf((boolean)(3 >> 2))))).щ = BooleanSetting.setVisibility(() -> {
            EnumSetting<ϟ_0> enumSetting = this.Ʌ;
            if (Setting.getValue() == ϟ_0.CONTINUOUS) {
                return (4 ^ 5) != 0;
            }
            return false;
        });
        ɶ ɶ4 = this;
        boolean bl = 3 >> 1;
        ɶ ɶ6 = this;
        ɶ6 = ɶ6;
        ((ɶ)((Object)new BooleanSetting((String)DrawMode.$((String)"SlukrcoAipnpnat"), (Boolean)Boolean.valueOf((boolean)bl)))).Ϫ = BooleanSetting.setVisibility(() -> {
            EnumSetting<ϟ_0> enumSetting = this.Ʌ;
            if (Setting.getValue() == ϟ_0.CONTINUOUS) {
                return (4 ^ 5) != 0;
            }
            return false;
        });
        ɶ ɶ7 = this;
        ȇ ȇ2 = ȇ2;
        ȇ2 = new ȇ();
        boolean bl3 = 3 >> 1;
        bl3 = 4 ^ 5;
        ɶ ɶ9 = this;
        ɶ9 = ɶ9;
        ((ɶ)((Object)ȇ.ό((boolean)bl2, (3 ^ 3) != 0, (boolean)bl2, (boolean)bl3, (boolean)bl3))).ĸ = ȇ.ǧ(() -> {
            EnumSetting<ϟ_0> enumSetting = this.Ʌ;
            if (Setting.getValue() == ϟ_0.FEET) {
                return (3 & 5) != 0;
            }
            return false;
        });
        ɶ ɶ10 = this;
        boolean bl4 = 2 ^ 3;
        ɶ ɶ12 = this;
        ɶ12 = ɶ12;
        ((ɶ)((Object)new BooleanSetting((String)Á.Ӿ((String)"26\".%\".4,6?2"), (Boolean)Boolean.valueOf((boolean)bl4)))).ȡ = BooleanSetting.setVisibility(() -> {
            EnumSetting<ϟ_0> enumSetting = this.Ʌ;
            if (Setting.getValue() == ϟ_0.FEET) {
                return 3 >> 1;
            }
            return false;
        });
        ɶ ɶ13 = this;
        this.ʝ = new BooleanSetting(DrawMode.$("Wpmsgo"), 3 >> 1);
        ɶ ɶ14 = this;
        ((ɶ)((Object)new BooleanSetting((String)Á.Ӿ((String)"3%.43.%"), (Boolean)Boolean.valueOf((boolean)(3 >> 2))))).ë = BooleanSetting.setVisibility(() -> {
            EnumSetting<ϟ_0> enumSetting = this.Ʌ;
            if (Setting.getValue() == ϟ_0.FEET) {
                return (4 ^ 5) != 0;
            }
            return false;
        });
        ɶ ɶ17 = this;
        ɶ17 = this;
        ɶ17 = ɶ17;
        ((ɶ)((Object)new BooleanSetting((String)DrawMode.$((String)"Vf}svfgb"), (Boolean)Boolean.valueOf((3 & 4) != 0)))).ф = BooleanSetting.setVisibility(() -> {
            EnumSetting<ϟ_0> enumSetting = this.Ʌ;
            if (Setting.getValue() == ϟ_0.FEET) {
                return 5 >> 2;
            }
            return false;
        });
        ɶ ɶ18 = this;
        boolean bl5 = 5 >> 2;
        ɶ ɶ20 = this;
        ɶ20 = ɶ20;
        ((ɶ)((Object)new BooleanSetting((String)Á.Ӿ((String)"83632"), (Boolean)Boolean.valueOf((boolean)bl5)))).ң = BooleanSetting.setVisibility(() -> {
            EnumSetting<ϟ_0> enumSetting = this.Ʌ;
            if (Setting.getValue() == ϟ_0.FEET) {
                return (4 ^ 5) != 0;
            }
            return false;
        });
        BooleanSetting booleanSetting = this.ȡ;
        Setting[] settingArray = new Setting[4 ^ 5];
        settingArray[5 >> 3] = this.ʝ;
        Setting.addSubSettings(settingArray);
        ɶ ɶ21 = this;
        Setting[] settingArray2 = new Setting[8];
        settingArray2[3 ^ 3] = this.Ʌ;
        settingArray2[3 & 5] = this.щ;
        settingArray2[2] = this.Ϫ;
        settingArray2[3] = this.ĸ;
        settingArray2[4] = this.ȡ;
        settingArray2[5] = this.ë;
        settingArray2[6] = this.ф;
        settingArray2[7] = this.ң;
        Module.registerSettings(settingArray2);
    }

    /*
     * Exception decompiling
     */
    @Override
    public String getMetadata() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl44 : INVOKESTATIC - null : trying to set 1 previously set to 2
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

    private static /* synthetic */ double lambda$wrap$0(class_2338 class_23382, Object object) {
        return ɶ.lambda$onUpdate$7(class_23382, (class_1799)object);
    }
}

