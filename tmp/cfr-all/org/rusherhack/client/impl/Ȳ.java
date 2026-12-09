/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1297
 *  net.minecraft.class_151
 *  net.minecraft.class_1511
 *  net.minecraft.class_1657
 *  net.minecraft.class_2338
 *  net.minecraft.class_2382
 *  net.minecraft.class_243
 *  net.minecraft.class_3965
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import java.util.SortedSet;
import java.util.TreeSet;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_1511;
import net.minecraft.class_1657;
import net.minecraft.class_2338;
import net.minecraft.class_2382;
import net.minecraft.class_243;
import net.minecraft.class_3965;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.events.world.EventEntity$Remove;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.system.IFieldRegistry$Accessor;
import org.rusherhack.client.api.ui.window.WindowContentHandlerBase;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.impl.events.game.մ;
import org.rusherhack.client.impl.m_0;
import org.rusherhack.client.impl.Á;
import org.rusherhack.client.impl.ƨ;
import org.rusherhack.client.impl.ƭ_0;
import org.rusherhack.client.impl.ʖ;
import org.rusherhack.client.impl.ҥ_0;
import org.rusherhack.client.Ê;
import org.rusherhack.client.џ_0;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.core.utils.Timer;

public final class Ȳ
extends ToggleableModule {
    private final EnumSetting<m_0> Ƃ;
    private final ColorSetting ÿ;
    private final BooleanSetting Ƕ;
    private final BooleanSetting ʞ;
    private class_243 Ơ;
    private final BooleanSetting ȩ;
    private int Ȃ;
    private final BooleanSetting į;
    private int ϋ;
    private final BooleanSetting Ѱ;
    private class_3965 э;
    private final NumberSetting<Float> ϯ;
    private final NumberSetting<Integer> Қ;
    private final BooleanSetting ӣ;
    private final BooleanSetting с;
    private final Timer Ƙ;
    private final BooleanSetting ƌ;
    private final Timer ґ;
    private final BooleanSetting ɀ;
    private final BooleanSetting Ѵ;
    private class_2338 Ȋ;
    private final BooleanSetting ѻ;
    private final NumberSetting<Integer> ԛ;
    private SortedSet<class_2338> ҥ;
    public static Ȳ ȭ;
    private final BooleanSetting δ;
    private final NumberSetting<Float> Շ;
    private final BooleanSetting ł;
    private final BooleanSetting Ű;
    private final BooleanSetting Щ;
    private final EnumSetting<ҥ_0> Î;
    private final BooleanSetting Ŭ;
    private final EnumSetting<ʖ> ч;
    private static final Map e;

    /*
     * Exception decompiling
     */
    @Subscribe(priority=-4)
    private void έ(EventUpdate var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl230 : RETURN - null : trying to set 16 previously set to 18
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
    private boolean ș() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl11 : INVOKESTATIC - null : trying to set 4 previously set to 2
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
    private void ʦ(class_2338 var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl133 : ALOAD - null : trying to set 5 previously set to 6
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
    private SortedSet<class_2338> ʯ() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl262 : ILOAD - null : trying to set 16 previously set to 14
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

    private static /* synthetic */ double lambda$getSurroundPositions$10(class_1657 class_16572, class_2338 class_23382) {
        class_1657 class_16573 = class_16572;
        class_16572 = class_23382;
        class_2338 class_23383 = class_23382 = class_16573;
        return class_1657.method_5707((class_243)class_243.method_24953((class_2382)((class_2382)class_16572)));
    }

    public boolean Ͽ() {
        int[] nArray = ƭ_0.ƒ();
        Ȳ ȳ = this;
        if (ToggleableModule.isToggled() && this.Ȋ != null) {
            return (3 & 5) != 0;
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

    /*
     * Exception decompiling
     */
    private boolean о(class_2338 var1, boolean var2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl31 : INVOKESTATIC - null : trying to set 10 previously set to 8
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
    private void ͱ(մ var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl58 : RETURN - null : trying to set 6 previously set to 7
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
    private void Ȝ(EventPlayerUpdate var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl228 : RETURN - null : trying to set 10 previously set to 11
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
    private void ў() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl335 : GETSTATIC - null : trying to set 25 previously set to 23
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
    @Override
    public void onEnable() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl43 : RETURN - null : trying to set 1 previously set to 2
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
    private void Ĩ(EventEntity$Remove var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl99 : ILOAD_0 - null : trying to set 9 previously set to 7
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
        EnumSetting<m_0> enumSetting = this.Ƃ;
        return EnumSetting.getDisplayValue();
    }

    /*
     * Exception decompiling
     */
    private void գ(class_3965 var1, int var2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl205 : ICONST_1 - null : trying to set 18 previously set to 20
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

    public Ȳ() {
        super(Á.Ӿ("\"38\"5%(\")3"), WindowContentHandlerBase.$(";0*$,$)e\t0\b70!\te*7Z# e\r,-Z*6!$"), ModuleCategory.COMBAT);
        class_243 class_2432;
        NumberSetting<Float> numberSetting;
        Ȳ ȳ3 = this;
        ȳ3 = this;
        ȳ3 = ȳ3;
        ((Ȳ)((Object)new EnumSetting<m_0>((String)Á.Ӿ((String)"\n8#2"), m_0.ACTIVE))).Ƃ = EnumSetting.onChange(var1 -> {
            /*
             * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
             * 
             * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl22 : RETURN - null : trying to set 0 previously set to 1
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
             *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
             *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
             *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1050)
             *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
             *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
             *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
             *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
             *     at org.benf.cfr.reader.Main.main(Main.java:54)
             */
            throw new IllegalStateException("Decompilation failed");
        });
        Ȳ ȳ6 = this;
        ȳ6 = this;
        ȳ6 = ȳ6;
        ((Ȳ)((Object)new NumberSetting<Integer>((String)WindowContentHandlerBase.$((String)"7*\f > $"), Integer.valueOf((int)10), Integer.valueOf((int)(3 & 4)), Integer.valueOf((int)20)))).ԛ = NumberSetting.setVisibility(() -> {
            EnumSetting<m_0> enumSetting = this.Ƃ;
            if (Setting.getValue() == m_0.ACTIVE) {
                return 3 >> 1;
            }
            return false;
        });
        Ȳ ȳ7 = this;
        ȳ7.с = new BooleanSetting(Á.Ӿ("2)#\"%"), WindowContentHandlerBase.$("+ \b6Z1 Z5$ \b"), 3 >> 2);
        Ȳ ȳ8 = this;
        ȳ7.ӣ = new BooleanSetting(Á.Ӿ("#5>$#"), (3 & 5) != 0);
        Ȳ ȳ9 = this;
        boolean bl = 3 >> 1;
        ((Ȳ)((Object)new BooleanSetting((String)WindowContentHandlerBase.$((String)"><$,"), (String)Á.Ӿ((String)" .3\"9g$2%5829#w.1g9\"4\"$465."), (Boolean)Boolean.valueOf((boolean)bl)))).δ = BooleanSetting.setVisibility(() -> {
            /*
             * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
             * 
             * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl33 : ICONST_1 - null : trying to set 2 previously set to 4
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
             *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
             *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
             *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1050)
             *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
             *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
             *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
             *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
             *     at org.benf.cfr.reader.Main.main(Main.java:54)
             */
            throw new IllegalStateException("Decompilation failed");
        });
        Ȳ ȳ11 = this;
        ȳ11 = this;
        ȳ11.ƌ = new BooleanSetting(WindowContentHandlerBase.$("3+\t1+"), Á.Ӿ(")$36)#+.g'+6$2g$2%5829#w%;(4,$"), 5 >> 3);
        Ȳ ȳ12 = this;
        this.Ѵ = new BooleanSetting(WindowContentHandlerBase.$("\b,"), Á.Ӿ("5>*w%.764$g1(%g>)$36)#g%(#&#.8)$"), (3 & 4) != 0);
        Ȳ ȳ13 = this;
        ȳ12.Ű = new BooleanSetting(WindowContentHandlerBase.$("+"), (3 ^ 3) != 0);
        Ȳ ȳ14 = this;
        ((Ȳ)((Object)new NumberSetting<Integer>((String)Á.Ӿ((String)";&4\"\";&."), Integer.valueOf((int)(2 & 5)), Integer.valueOf((int)(2 & 5)), Integer.valueOf((int)20)))).Қ = NumberSetting.setVisibility(() -> {
            int[] nArray = ƭ_0.ƒ();
            BooleanSetting booleanSetting = this.ƌ;
            Boolean bl = (Boolean)Setting.getValue();
            if (!Boolean.booleanValue()) {
                return (3 & 5) != 0;
            }
            return false;
        });
        Ȳ ȳ16 = this;
        ȳ16 = this;
        ȳ16.Ŭ = new BooleanSetting(WindowContentHandlerBase.$(")1\b,1>,\b"), (4 ^ 5) != 0);
        Ȳ ȳ17 = this;
        this.Ѱ = new BooleanSetting(Á.Ӿ("6>#56$2"), 5 >> 3);
        Ȳ ȳ18 = this;
        ȳ17.į = new BooleanSetting(WindowContentHandlerBase.$("11"), (2 ^ 3) != 0);
        Ȳ ȳ19 = this;
        NumberSetting<Float> numberSetting = numberSetting;
        numberSetting = new NumberSetting<Float>(Á.Ӿ("72\"3"), Float.valueOf(180.0f), Float.valueOf(20.0f), Float.valueOf(180.0f));
        ((Ȳ)((Object)NumberSetting.incremental((double)1.0))).Շ = NumberSetting.setVisibility(() -> {
            int[] nArray = ƭ_0.ƒ();
            BooleanSetting booleanSetting = this.ƌ;
            Boolean bl = (Boolean)Setting.getValue();
            if (!Boolean.booleanValue()) {
                return (4 ^ 5) != 0;
            }
            return false;
        });
        Ȳ ȳ22 = this;
        ȳ22 = this;
        ȳ22 = ȳ22;
        ((Ȳ)((Object)new EnumSetting<ҥ_0>((String)WindowContentHandlerBase.$((String)"(+"), (String)Á.Ӿ((String)"8363>(9g#.:.9 w*23?(3g\"42#w!85w7;&4\":\"93$"), ҥ_0.VANILLA))).Î = EnumSetting.setVisibility(() -> {
            int[] nArray = ƭ_0.ƒ();
            BooleanSetting booleanSetting = this.ƌ;
            Boolean bl = (Boolean)Setting.getValue();
            if (!Boolean.booleanValue()) {
                return (4 ^ 5) != 0;
            }
            return false;
        });
        Ȳ ȳ23 = this;
        ȳ23.ȩ = new BooleanSetting(WindowContentHandlerBase.$("\r$\n"), Á.Ӿ("2#(:&#.4&;+.g$067$g#(w(54>#>&9"), 5 >> 2);
        Ȳ ȳ24 = this;
        ȳ23.ł = new BooleanSetting(WindowContentHandlerBase.$(")+"), Á.Ӿ("067w425!\"%g$.3\"w(9+."), (3 & 5) != 0);
        Ȳ ȳ25 = this;
        boolean bl2 = 3 >> 1;
        ((Ȳ)((Object)new BooleanSetting((String)WindowContentHandlerBase.$((String)"17"), (String)Á.Ӿ((String)"\"#2%)$g#(w3?\"w7%\"!.82$g>32*w>82w0252g?(;#>)0"), (Boolean)Boolean.valueOf((boolean)bl2)))).ѻ = BooleanSetting.setVisibility(() -> {
            int[] nArray = ƭ_0.ƒ();
            BooleanSetting booleanSetting = this.ł;
            Boolean bl = (Boolean)Setting.getValue();
            if (!Boolean.booleanValue()) {
                return (2 ^ 3) != 0;
            }
            return false;
        });
        Ȳ ȳ28 = this;
        ȳ28 = this;
        ȳ28 = ȳ28;
        ((Ȳ)((Object)new EnumSetting<ʖ>((String)WindowContentHandlerBase.$((String)"11"), ʖ.OFF))).ч = EnumSetting.setVisibility(() -> {
            EnumSetting<m_0> enumSetting = this.Ƃ;
            if (Setting.getValue() != m_0.MACRO) {
                return (4 ^ 5) != 0;
            }
            return false;
        });
        Ȳ ȳ31 = this;
        ȳ31 = this;
        ȳ31 = ȳ31;
        ((Ȳ)((Object)new BooleanSetting((String)Á.Ӿ((String)")#.&4\"+6$2"), (Boolean)Boolean.valueOf((2 & 5) != 0)))).ʞ = BooleanSetting.setVisibility(() -> {
            /*
             * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
             * 
             * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl35 : ICONST_0 - null : trying to set 1 previously set to 2
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
             *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
             *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
             *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1050)
             *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
             *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
             *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
             *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
             *     at org.benf.cfr.reader.Main.main(Main.java:54)
             */
            throw new IllegalStateException("Decompilation failed");
        });
        Ȳ ȳ34 = this;
        ȳ34 = this;
        ȳ34 = this;
        ȳ34.Ƕ = new BooleanSetting(WindowContentHandlerBase.$("6' 5+> 1"), (3 & 5) != 0);
        Ȳ ȳ35 = this;
        ȳ33.Щ = new BooleanSetting(Á.Ӿ("2)3\"%"), (4 ^ 5) != 0);
        Ȳ ȳ36 = this;
        int n = 50;
        ((Ȳ)((Object)new ColorSetting((String)WindowContentHandlerBase.$((String)"9**\b"), (Color)ColorUtils.transparency((Color)Color.CYAN, (int)n)))).ÿ = ColorSetting.setThemeSync((4 ^ 5) != 0);
        Ȳ ȳ37 = this;
        ȳ35.ϯ = new NumberSetting<Float>(Á.Ӿ(" .33?"), WindowContentHandlerBase.$("!-Z*e0)+"), Float.valueOf(2.0f), Float.valueOf(0.1f), Float.valueOf(3.0f));
        Ȳ ȳ38 = this;
        ȳ33.ɀ = new BooleanSetting(Á.Ӿ("\"'3?24#"), WindowContentHandlerBase.$("2, Z-! e\t, \t"), 3 >> 2);
        Ȳ ȳ39 = this;
        ȳ33.ґ = new Timer();
        Ȳ ȳ40 = this;
        ȳ33.Ƙ = new Timer();
        Ȳ ȳ41 = this;
        TreeSet<class_2338> treeSet = new TreeSet<class_2338>();
        ȳ33.ҥ = treeSet;
        Ȳ ȳ42 = this;
        ((Ȳ)-1).ϋ = (int)ȳ42;
        this.Ơ = class_2432 = class_243.field_1353;
        ȭ = ȳ42;
        џ_0 џ_02 = џ_0.π;
        ƨ ƨ2 = џ_0.Ɣ();
        Ȳ ȳ43 = this;
        IFieldRegistry$Accessor iFieldRegistry$Accessor = ȳ43::Ͽ;
        ƨ.registerField(ȳ43, Á.Ӿ(".$43>12"), iFieldRegistry$Accessor);
        BooleanSetting booleanSetting = this.с;
        Ȳ ȳ45 = this;
        ȳ45 = ȳ45;
        BooleanSetting cfr_ignored_0 = ȳ44.δ;
        BooleanSetting.setHidden((3 & 5) != 0);
        BooleanSetting booleanSetting2 = ((Ȳ)((Object)BooleanSetting.setHidden((3 & 5) != 0))).с;
        Setting[] settingArray = new Setting[5 >> 2];
        settingArray[3 ^ 3] = this.ӣ;
        Setting.addSubSettings(settingArray);
        BooleanSetting booleanSetting3 = this.ƌ;
        Setting[] settingArray2 = new Setting[2];
        settingArray2[3 & 4] = this.Ѵ;
        settingArray2[2 ^ 3] = this.Ű;
        Setting.addSubSettings(settingArray2);
        BooleanSetting booleanSetting4 = this.į;
        Setting[] settingArray3 = new Setting[2];
        settingArray3[3 >> 2] = this.Շ;
        settingArray3[2 ^ 3] = this.Î;
        Setting.addSubSettings(settingArray3);
        BooleanSetting booleanSetting5 = this.ȩ;
        Setting[] settingArray4 = new Setting[2];
        settingArray4[2 & 5] = this.ł;
        settingArray4[4 ^ 5] = this.ѻ;
        Setting.addSubSettings(settingArray4);
        BooleanSetting booleanSetting6 = this.Щ;
        Setting[] settingArray5 = new Setting[3];
        settingArray5[3 ^ 3] = this.ÿ;
        settingArray5[3 >> 1] = this.ϯ;
        settingArray5[2] = this.ɀ;
        Setting.addSubSettings(settingArray5);
        Ȳ ȳ46 = this;
        Setting[] settingArray6 = new Setting[14];
        settingArray6[3 & 4] = this.Ƃ;
        settingArray6[4 ^ 5] = this.ԛ;
        settingArray6[2] = this.с;
        settingArray6[3] = this.δ;
        settingArray6[4] = this.ƌ;
        settingArray6[5] = this.Қ;
        settingArray6[6] = this.Ŭ;
        settingArray6[7] = this.Ѱ;
        settingArray6[8] = this.į;
        settingArray6[9] = this.ȩ;
        settingArray6[10] = this.ч;
        settingArray6[11] = this.ʞ;
        settingArray6[12] = this.Ƕ;
        settingArray6[13] = this.Щ;
        Module.registerSettings(settingArray6);
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void ϓ(EventRender3D var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl48 : INVOKESTATIC - null : trying to set 16 previously set to 13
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
    private void ϗ(class_3965 var1, int var2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl132 : IFEQ - null : trying to set 12 previously set to 14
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

    private boolean Ԑ() {
        int[] nArray = ƭ_0.ƒ();
        BooleanSetting booleanSetting = this.ӣ;
        Boolean bl = (Boolean)Setting.getValue();
        if (!Boolean.booleanValue() || !PlayerUtils.isStuck()) {
            return true;
        }
        return false;
    }

    private static /* synthetic */ boolean lambda$doAntiCity$9(class_1297 class_12972) {
        return class_12972 instanceof class_1511;
    }

    private class_3965 п(class_2338 object) {
        Ȳ ȳ = ȳ2;
        Ȳ ȳ2 = object;
        object = ȳ;
        Ȳ ȳ3 = ȳ2;
        BooleanSetting booleanSetting = ((Ȳ)object).Ŭ;
        Boolean bl = (Boolean)Setting.getValue();
        boolean bl2 = Boolean.booleanValue();
        double d2 = PlayerUtils.getBlockReach();
        boolean bl3 = Boolean.booleanValue();
        Boolean bl4 = (Boolean)Setting.getValue();
        return Ê.Ɂ((class_2338)((Ȳ)object).Ѱ, bl4, bl3, d2);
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

    private static /* synthetic */ double lambda$wrap$0(class_1657 class_16572, Object object) {
        return Ȳ.lambda$getSurroundPositions$10(class_16572, (class_2338)object);
    }
}

