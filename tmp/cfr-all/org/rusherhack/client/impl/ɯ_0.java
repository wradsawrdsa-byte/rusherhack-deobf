/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1297
 *  net.minecraft.class_151
 *  net.minecraft.class_1657
 *  net.minecraft.class_2338
 *  net.minecraft.class_243
 *  net.minecraft.class_2561
 *  net.minecraft.class_3965
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_1657;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_3965;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.ƭ_0;
import org.rusherhack.client.impl.ʳ;
import org.rusherhack.client.impl.г_0;
import org.rusherhack.client.impl.ӧ;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.core.utils.Timer;

/*
 * Renamed from org.rusherhack.client.impl.ɯ
 */
public final class ɯ_0
extends ToggleableModule {
    private class_3965 Ϋ;
    private final NumberSetting<Float> ƚ;
    private final BooleanSetting ʓ;
    private final Timer Ԕ;
    private final Timer ո;
    private final NumberSetting<Integer> ʐ;
    private final NumberSetting<Float> ť;
    private final NumberSetting<Integer> ƾ;
    private final BooleanSetting Ԁ;
    private final BooleanSetting ћ;
    private final BooleanSetting ǥ;
    private final BooleanSetting с;
    private final BooleanSetting i;
    private final BooleanSetting ǟ;
    private final EnumSetting<г_0> Զ;
    private int Ƒ;
    private class_1657 ʘ;
    private final EnumSetting<ʳ> Þ;
    private final BooleanSetting Ć;
    private final NumberSetting<Float> Ϊ;
    private final BooleanSetting Χ;
    private final EnumSetting<ӧ> Ū;
    private final NumberSetting<Float> Ҭ;
    private class_2338 Θ;
    private final ColorSetting Ӊ;
    private SortedSet<class_2338> Ց;
    private final BooleanSetting p;
    private final BooleanSetting Ѧ;
    private static final Map e = new HashMap(13);

    /*
     * Exception decompiling
     */
    private boolean Ƅ(class_2338 var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl33 : INVOKESTATIC - null : trying to set 11 previously set to 8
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

    private boolean Ң(class_1297 object) {
        int[] nArray = ƭ_0.ƒ();
        ɯ_0 ɯ_02 = ɯ_03;
        ɯ_0 ɯ_03 = object;
        object = ɯ_02;
        if (ɯ_03 == null) {
            return (3 & 4) != 0;
        }
        ɯ_0 ɯ_04 = ɯ_03;
        ɯ_03 = class_1297.method_18798();
        if (((class_243)ɯ_03).field_1352 != 0.0 || ((class_243)ɯ_03).field_1351 > 0.0 || ((class_243)ɯ_03).field_1350 != 0.0) {
            return true;
        }
        return false;
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void ˁ(EventRender3D var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl32 : INVOKESTATIC - null : trying to set 12 previously set to 7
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
    private SortedSet<class_2338> Ӡ(class_1657 var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl173 : ALOAD - null : trying to set 32 previously set to 24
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

    private static /* synthetic */ boolean lambda$getTrapBlocks$2(class_2338 class_23382) {
        int[] nArray = ƭ_0.ƒ();
        if (!WorldUtils.isReplaceble(class_23382)) {
            return (2 ^ 3) != 0;
        }
        return false;
    }

    /*
     * Exception decompiling
     */
    @Override
    public void onDisable() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl56 : RETURN - null : trying to set 0 previously set to 2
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
        ɯ_0 ɯ_02 = this;
        ɯ_0 ɯ_03 = ɯ_02;
        ɯ_0 ɯ_04 = this;
        SortedSet<class_2338> sortedSet = ɯ_04.Ց;
        SortedSet.clear();
        SortedSet<class_2338> sortedSet2 = sortedSet;
        ((ɯ_0)null).ʘ = sortedSet2;
        ɯ_0 ɯ_05 = ɯ_04;
        ((ɯ_0)null).Θ = ɯ_05;
        ɯ_0 ɯ_06 = ɯ_02;
        ((ɯ_0)-1).Ƒ = (int)ɯ_06;
    }

    public ɯ_0() {
        super(BindManagerBase.$("6\t#"), ElementBase.$("U0`*y$`,w$x)me`7u5geq+q(} gec,`-4*v6}!}$z"), ModuleCategory.COMBAT);
        ɯ_0 ɯ_02 = this;
        this.Þ = new EnumSetting<ʳ>(BindManagerBase.$("&"), ʳ.ACTIVE);
        ɯ_0 ɯ_03 = this;
        ((ɯ_0)((Object)new NumberSetting<Integer>((String)ElementBase.$((String)"Y*b P x$m"), Integer.valueOf((int)10), Integer.valueOf((int)(3 ^ 3)), Integer.valueOf((int)20)))).ʐ = NumberSetting.setVisibility(() -> {
            EnumSetting<ʳ> enumSetting = this.Þ;
            if (Setting.getValue() == ʳ.ACTIVE) {
                return (4 ^ 5) != 0;
            }
            return false;
        });
        ɯ_0 ɯ_07 = this;
        ɯ_07 = ɯ_07;
        ɯ_07 = ɯ_04;
        ɯ_07 = this;
        ɯ_07.Ū = new EnumSetting<ӧ>(BindManagerBase.$("\t#2"), ӧ.NORMAL);
        ɯ_0 ɯ_08 = this;
        ɯ_04.i = new BooleanSetting(ElementBase.$("R7} z!D7{1q&`"), 5 >> 2);
        ɯ_0 ɯ_09 = this;
        ɯ_08.Ć = new BooleanSetting(BindManagerBase.$(",0."), (4 ^ 5) != 0);
        ɯ_0 ɯ_010 = this;
        ɯ_04.ǥ = new BooleanSetting(ElementBase.$("X*s*a1G5{1g"), (3 & 4) != 0);
        ɯ_0 ɯ_011 = this;
        ɯ_04.Χ = new BooleanSetting(BindManagerBase.$("?;#+"), (3 & 4) != 0);
        ɯ_0 ɯ_012 = this;
        ɯ_04.с = new BooleanSetting(ElementBase.$("z1}` d"), 5 >> 3);
        ɯ_0 ɯ_013 = this;
        ɯ_04.Ϊ = new NumberSetting<Float>(BindManagerBase.$("';)#%"), Float.valueOf(5.0f), Float.valueOf(0.0f), Float.valueOf(6.0f));
        ɯ_0 ɯ_014 = this;
        ɯ_04.ƚ = new NumberSetting<Float>(ElementBase.$("x$w F$z\"q"), Float.valueOf(4.5f), Float.valueOf(1.0f), Float.valueOf(6.0f));
        ɯ_0 ɯ_015 = this;
        ɯ_04.Ҭ = new NumberSetting<Float>(BindManagerBase.$(",#.)#%"), Float.valueOf(3.0f), Float.valueOf(1.0f), Float.valueOf(6.0f));
        ɯ_0 ɯ_016 = this;
        ɯ_04.ƾ = new NumberSetting<Integer>(ElementBase.$("x$w P x$m"), 3 >> 2, 2 & 5, 20);
        ɯ_0 ɯ_017 = this;
        ɯ_04.ǟ = new BooleanSetting(BindManagerBase.$("(6\t+6?+\t"), (2 ^ 3) != 0);
        ɯ_0 ɯ_018 = this;
        ɯ_04.Ԁ = new BooleanSetting(ElementBase.$("{1u1q"), (3 & 5) != 0);
        ɯ_0 ɯ_019 = this;
        ((ɯ_0)((Object)new NumberSetting<Float>((String)BindManagerBase.$((String)"(2'"), Float.valueOf((float)180.0f), Float.valueOf((float)20.0f), Float.valueOf((float)180.0f)))).ť = NumberSetting.incremental(1.0);
        ɯ_0 ɯ_020 = this;
        ɯ_04.Զ = new EnumSetting<г_0>(ElementBase.$("}(}+s"), BindManagerBase.$("66-b++%[/6-b1&[$0[2#''6\b"), г_0.VANILLA);
        ɯ_0 ɯ_021 = this;
        ɯ_04.ћ = new BooleanSetting(ElementBase.$("c$d"), BindManagerBase.$(":7-#+#.b\b52\bb-[-1&#"), (4 ^ 5) != 0);
        ɯ_0 ɯ_022 = this;
        ɯ_04.ʓ = new BooleanSetting(ElementBase.$("})q+`"), BindManagerBase.$("(52[10\r'\tb\b+'[-."), 5 >> 2);
        ɯ_0 ɯ_023 = this;
        boolean bl = 3 >> 1;
        ((ɯ_0)((Object)new BooleanSetting((String)ElementBase.$((String)"q1a7z"), (String)BindManagerBase.$((String)")'7\t,\bb-[6'[2\t'\r+7\bb6/[;7[50b-&,"), (Boolean)Boolean.valueOf((boolean)bl)))).Ѧ = BooleanSetting.setVisibility(() -> {
            int[] nArray = ƭ_0.ƒ();
            BooleanSetting booleanSetting = this.ʓ;
            Boolean bl = (Boolean)Setting.getValue();
            if (!Boolean.booleanValue()) {
                return 3 >> 1;
            }
            return false;
        });
        ɯ_0 ɯ_027 = this;
        ɯ_027 = ɯ_027;
        ɯ_027 = this;
        ɯ_027 = this;
        ɯ_027.p = new BooleanSetting(ElementBase.$("q+p f"), (4 ^ 5) != 0);
        ɯ_0 ɯ_028 = this;
        int n = 50;
        ((ɯ_0)((Object)new ColorSetting((String)BindManagerBase.$((String)"8--\t"), (Color)ColorUtils.transparency((Color)Color.CYAN, (int)n)))).Ӊ = ColorSetting.setThemeSync(3 >> 1);
        ɯ_0 ɯ_029 = this;
        ɯ_026.ո = new Timer();
        ɯ_0 ɯ_030 = this;
        ɯ_028.Ԕ = new Timer();
        ɯ_0 ɯ_031 = this;
        TreeSet<class_2338> treeSet = new TreeSet<class_2338>();
        ɯ_026.Ց = treeSet;
        ɯ_0 ɯ_032 = ɯ_024;
        ((ɯ_0)-1).Ƒ = (int)ɯ_032;
        BooleanSetting booleanSetting = ɯ_024.Ԁ;
        Setting[] settingArray = new Setting[2];
        settingArray[2 & 5] = this.ť;
        settingArray[3 >> 1] = this.Զ;
        Setting.addSubSettings(settingArray);
        BooleanSetting booleanSetting2 = this.ћ;
        Setting[] settingArray2 = new Setting[2];
        settingArray2[3 >> 2] = this.ʓ;
        settingArray2[3 & 5] = this.Ѧ;
        Setting.addSubSettings(settingArray2);
        BooleanSetting booleanSetting3 = this.p;
        Setting[] settingArray3 = new Setting[5 >> 2];
        settingArray3[3 & 4] = this.Ӊ;
        Setting.addSubSettings(settingArray3);
        ɯ_0 ɯ_033 = this;
        Setting[] settingArray4 = new Setting[16];
        settingArray4[5 >> 3] = this.Þ;
        settingArray4[5 >> 2] = this.ʐ;
        settingArray4[2] = this.Ū;
        settingArray4[3] = this.i;
        settingArray4[4] = this.Ć;
        settingArray4[5] = this.ǥ;
        settingArray4[6] = this.Χ;
        settingArray4[7] = this.с;
        settingArray4[8] = this.Ϊ;
        settingArray4[9] = this.ƚ;
        settingArray4[10] = this.Ҭ;
        settingArray4[11] = this.ƾ;
        settingArray4[12] = this.ǟ;
        settingArray4[13] = this.Ԁ;
        settingArray4[14] = this.ћ;
        settingArray4[15] = this.p;
        Module.registerSettings(settingArray4);
    }

    /*
     * Exception decompiling
     */
    private void ԙ(class_3965 var1, int var2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl255 : ALOAD_1 - null : trying to set 10 previously set to 15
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
    private void ƺ(class_2338 var1, Set<class_2338> var2, Set<class_2338> var3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl18 : ILOAD - null : trying to set 10 previously set to 1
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
    public String getMetadata() {
        int[] nArray = ƭ_0.ƒ();
        if (this.ʘ != null) {
            class_1657 class_16572 = this.ʘ;
            class_2561 class_25612 = class_1657.method_5477();
            return class_2561.getString();
        }
        return "";
    }

    /*
     * Exception decompiling
     */
    @Subscribe(priority=-3)
    public void Ť(EventUpdate var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl69 : ALOAD_1 - null : trying to set 1 previously set to 3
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
    private class_1657 ԃ() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl48 : INVOKESTATIC - null : trying to set 18 previously set to 10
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
    @Subscribe(stage=Stage.POST)
    private void Ԡ(EventPlayerUpdate var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl104 : DUP - null : trying to set 2 previously set to 4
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

