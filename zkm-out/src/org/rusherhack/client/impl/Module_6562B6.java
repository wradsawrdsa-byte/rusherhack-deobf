/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.IdentifierException
 *  net.minecraft.world.level.saveddata.maps.MapDecoration
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.IdentifierException;
import net.minecraft.world.level.saveddata.maps.MapDecoration;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.events.render.EventRenderBlockEntity;
import org.rusherhack.client.api.events.render.EventRenderEntity;
import org.rusherhack.client.api.events.render.EventRenderEntity$Armor;
import org.rusherhack.client.api.events.render.EventRenderEntity$ItemFrameParts;
import org.rusherhack.client.api.events.render.EventRenderScreen$Background;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.impl.events.game.render.EventRenderFog;
import org.rusherhack.client.impl.events.game.render.C_015E;
import org.rusherhack.client.impl.events.game.render.C_016D;
import org.rusherhack.client.impl.events.game.render.C_0257;
import org.rusherhack.client.impl.events.game.render.C_0407;
import org.rusherhack.client.impl.events.game.render.EventCancellableImpl14;
import org.rusherhack.client.impl.events.game.render.C_0473;
import org.rusherhack.client.impl.events.game.render.C_04A0;
import org.rusherhack.client.impl.events.game.render.C_0531;
import org.rusherhack.client.impl.events.game.EventCancellableImpl16;
import org.rusherhack.client.impl.field_0370;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

public final class Module_6562B6
extends ToggleableModule {
    private final BooleanSetting RenderImpl8;
    private final BooleanSetting TextHudElementImpl16;
    private double C_03B0;
    private final BooleanSetting field_03F2;
    private final BooleanSetting INamed$2;
    private final NullSetting Rusherhack$43;
    private double C_02A1;
    private final BooleanSetting C_03E7;
    private final NumberSetting<Float> Module_653C6C;
    private final BooleanSetting Rusherhack$84;
    private final BooleanSetting C_0121;
    private final BooleanSetting C_01D2;
    private final NumberSetting<Integer> member_014B;
    private int elementCodec;
    private final BooleanSetting G;
    private final BooleanSetting Module_2B0DD0;
    private final NullSetting field_014F;
    private final BooleanSetting Rusherhack$47;
    private final BooleanSetting enemyCommand;
    private final BooleanSetting ListHudElement$ListItem$3;
    private final BooleanSetting C_0171;
    public static Module_6562B6 Module_DDD435;
    private final BooleanSetting ColorSetting$8;
    private final BooleanSetting BooleanSetting$11;
    private final BooleanSetting travelCommand;
    private final BooleanSetting disconnectCommand;
    private final NumberSetting<Float> member_04DB;
    private final BooleanSetting member_04AF;
    private final NullSetting C_0292;
    private final BooleanSetting member_03D6;
    private final BooleanSetting member_03F4;
    private final BooleanSetting field_056A;
    private final BooleanSetting C_018A;
    private final NullSetting ListView$2;
    private double URLConnection;
    private final NumberSetting<Integer> member_00E2;
    private final BooleanSetting Rusherhack$15;
    private final BooleanSetting C_01F9;
    private final BooleanSetting Rusherhack$106;
    private final BooleanSetting findstrongholdCommand;
    private final NullSetting RusherhackImpl17;
    private final BooleanSetting C_045C;
    private final BooleanSetting member_04A9;
    private final BooleanSetting ArgImpl15;
    private final BooleanSetting Render$17;
    private final BooleanSetting Module_82D0B9;
    private final Setting<Integer> member_02E0;
    private final BooleanSetting Rusherhack$135;
    private final BooleanSetting Module_DC0F83;
    public final BooleanSetting C_03F3;
    private final BooleanSetting PopupWindow$5;
    private final BooleanSetting friendCommand;
    private final BooleanSetting ArgImpl2;
    private final BooleanSetting field_01C9;
    private final BooleanSetting C_016B;
    private final BooleanSetting Rusherhack$109;
    private static final Map f;

    /*
     * Exception decompiling
     */
    @Subscribe
    private void ArgImpl5(EventRenderEntity$Armor var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl24 : RETURN - null : trying to set 2 previously set to 3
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
    public void C_03DA(CallbackInfo var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl18 : RETURN - null : trying to set 2 previously set to 3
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
    private void member_0508(C_015E var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl24 : RETURN - null : trying to set 2 previously set to 3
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
    private void C_04A0(EventCancellableImpl14 var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl84 : RETURN - null : trying to set 2 previously set to 3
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
    private void C_03B8(C_0257 var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl24 : RETURN - null : trying to set 2 previously set to 3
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
    private void INamed$2(C_0407 var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl24 : RETURN - null : trying to set 2 previously set to 3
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
    private void C_045C(EventRenderEntity var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl87 : ALOAD_0 - null : trying to set 7 previously set to 11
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
    private void Module_EA4702(C_0473 var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl24 : RETURN - null : trying to set 2 previously set to 3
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
    private void member_04AC(EventCancellableImpl16 var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl24 : RETURN - null : trying to set 2 previously set to 3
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
    @Subscribe(stage=Stage.PRE)
    private void Module_C1821F(EventRender2D var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl63 : GETSTATIC - null : trying to set 5 previously set to 8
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
    private void C_00ED(EventRenderEntity$ItemFrameParts var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl29 : IFNE - null : trying to set 8 previously set to 6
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

    public Module_6562B6() {
        int n;
        Module_6562B6 member_010D = this;
        Module_6562B6 local_010D0032 = member_010D;
        super(ContextAction.$("g{GL"), ItemUtils.$("f BlockListSetting$4BlockListSetting$4B BlockListSetting$4RDXPRUDWXRB_Q"), ModuleCategory.RENDER);
        Module_6562B6 local_010D0033 = this;
        member_010D.ListView$2 = new NullSetting(ContextAction.$("yH\bL"));
        Module_6562B6 local_010D0034 = this;
        local_010D0033.field_01C9 = new BooleanSetting(ItemUtils.$("yBlockListSetting$4 ZO"), (3 & 5) != 0);
        Module_6562B6 local_010D0035 = this;
        member_010D.C_045C = new BooleanSetting(ContextAction.$("3FKG"), 3 >> 2);
        Module_6562B6 local_010D0036 = this;
        member_010D.Rusherhack$47 = new BooleanSetting(ItemUtils.$(":C BW"), 3 >> 2);
        Module_6562B6 local_010D0037 = this;
        member_010D.TextHudElementImpl16 = new BooleanSetting(ContextAction.$("3EGGZ"), 3 >> 1);
        Module_6562B6 local_010D0038 = this;
        member_010D.ColorSetting$8 = new BooleanSetting(ItemUtils.$("bB[\"Y"), 3 >> 1);
        Module_6562B6 local_010D0039 = this;
        member_010D.field_014F = new NullSetting(ContextAction.$("|8"));
        Module_6562B6 local_010D00310030 = this;
        member_010D.BooleanSetting$11 = new BooleanSetting(ItemUtils.$("tUQ YX"), 5 >> 3);
        Module_6562B6 local_010D00310031 = this;
        member_010D.member_03F4 = new BooleanSetting(ContextAction.$("zFLF["), (2 & 5) != 0);
        Module_6562B6 local_010D00310032 = this;
        member_010D.Module_82D0B9 = new BooleanSetting(ItemUtils.$("\"Y_X=@DW"), 3 >> 1);
        Module_6562B6 local_010D00310033 = this;
        member_010D.member_04AF = new BooleanSetting(ContextAction.$("!F@G8GL][\b"), 3 >> 2);
        Module_6562B6 local_010D00310034 = this;
        member_010D.Module_2B0DD0 = new BooleanSetting(ItemUtils.$("bWB<Y__W_X"), (4 ^ 5) != 0);
        Module_6562B6 local_010D00310035 = this;
        member_010D.Rusherhack$84 = new BooleanSetting(ContextAction.$("h]F}Q"), 5 >> 2);
        Module_6562B6 local_010D00310036 = this;
        member_010D.ArgImpl2 = new BooleanSetting(ItemUtils.$("yZ"), 3 >> 1);
        Module_6562B6 local_010D00310037 = this;
        member_010D.RusherhackImpl17 = new NullSetting(ContextAction.$("l]]L"));
        Module_6562B6 local_010D00310038 = this;
        member_010D.C_03E7 = new BooleanSetting(ItemUtils.$("<Y1ZEBlockListSetting$4 "), (3 ^ 3) != 0);
        Module_6562B6 local_010D00310039 = this;
        member_010D.member_04DB = new NumberSetting<Float>(ContextAction.$("#HN"), Float.valueOf(3.0f), Float.valueOf(1.0f), Float.valueOf(10.0f));
        Module_6562B6 local_010D00320030 = this;
        member_010D.member_02E0 = new NumberSetting<Integer>(ItemUtils.$("=FUB"), 100, 3 ^ 3, 255);
        Module_6562B6 local_010D00320031 = this;
        member_010D.G = new BooleanSetting(ContextAction.$("0[F"), (2 & 5) != 0);
        Module_6562B6 local_010D00320032 = this;
        member_010D.Module_DC0F83 = new BooleanSetting(ItemUtils.$("BlockListSetting$4p WBlockListSetting$4"), 3 >> 2);
        Module_6562B6 local_010D00320033 = this;
        ((Module_6562B6)((Object)new NumberSetting<Float>((String)ContextAction.$((String)">JEMmZHJ"), (String)ItemUtils.$((String)";B[RP WBlockListSetting$4C BBlockListSetting$4 ^XRB__BXSRAZSR^RBlockListSetting$4"), Float.valueOf((float)180.0f), Float.valueOf((float)0.0f), Float.valueOf((float)180.0f)))).Module_653C6C = NumberSetting.incremental(1.0);
        Module_6562B6 local_010D00320034 = this;
        member_010D.Rusherhack$15 = new BooleanSetting(ContextAction.$("l]]\b"), (2 ^ 3) != 0);
        Module_6562B6 local_010D00320035 = this;
        member_010D.C_01F9 = new BooleanSetting(ItemUtils.$("BlockListSetting$4"), (2 ^ 3) != 0);
        Module_6562B6 local_010D00320036 = this;
        member_010D.C_0121 = new BooleanSetting(ContextAction.$("dY5LFH@G"), (2 & 5) != 0);
        Module_6562B6 local_010D00320037 = this;
        member_010D.friendCommand = new BooleanSetting(ItemUtils.$("4WZXtY]"), (3 & 4) != 0);
        Module_6562B6 local_010D00320038 = this;
        member_010D.enemyCommand = new BooleanSetting(ContextAction.$("8]D"), (2 & 5) != 0);
        Module_6562B6 local_010D00320039 = this;
        member_010D.C_0171 = new BooleanSetting(ItemUtils.$("dRXsBB"), (2 & 5) != 0);
        Module_6562B6 local_010D00330030 = this;
        member_010D.travelCommand = new BooleanSetting(ContextAction.$("0[FzHM"), (2 & 5) != 0);
        Module_6562B6 local_010D00330031 = this;
        member_010D.RenderImpl8 = new BooleanSetting(ItemUtils.$("\"D\\U_BlockListSetting$4"), (3 ^ 3) != 0);
        Module_6562B6 local_010D00330032 = this;
        member_010D.field_03F2 = new BooleanSetting(ContextAction.$("q!"), 5 >> 3);
        Module_6562B6 local_010D00330033 = this;
        member_010D.C_0292 = new NullSetting(ItemUtils.$("%Y Z"));
        Module_6562B6 local_010D00330034 = this;
        member_010D.C_01D2 = new BooleanSetting(ContextAction.$("&L]L"), (4 ^ 5) != 0);
        Module_6562B6 local_010D00330035 = this;
        member_010D.C_03F3 = new BooleanSetting(ItemUtils.$("sR4ZEBlockListSetting$4"), 5 >> 2);
        Module_6562B6 local_010D00330036 = this;
        member_010D.member_03D6 = new BooleanSetting(ContextAction.$("7F"), (3 ^ 3) != 0);
        Module_6562B6 local_010D00330037 = this;
        member_010D.ArgImpl15 = new BooleanSetting(ItemUtils.$("1WS1CZX"), 3 >> 2);
        Module_6562B6 local_010D00330038 = this;
        member_010D.Rusherhack$135 = new BooleanSetting(ContextAction.$("3LJG3LD"), (3 & 4) != 0);
        Module_6562B6 local_010D00330039 = this;
        member_010D.Render$17 = new BooleanSetting(ItemUtils.$("tY]7X_O>__"), 5 >> 3);
        Module_6562B6 local_010D00340030 = this;
        member_010D.member_014B = new NumberSetting<Integer>(ContextAction.$("=@@"), 1000, 3 >> 2, 5000);
        Module_6562B6 local_010D00340031 = this;
        member_010D.member_00E2 = new NumberSetting<Integer>(ItemUtils.$(" WQ"), 256, 3 >> 2, 256);
        Module_6562B6 local_010D00340032 = this;
        member_010D.findstrongholdCommand = new BooleanSetting(ContextAction.$("zN}Q"), 3 >> 2);
        Module_6562B6 local_010D00340033 = this;
        member_010D.Rusherhack$43 = new NullSetting(ItemUtils.$("\"W BUBlockListSetting$4"));
        Module_6562B6 local_010D00340034 = this;
        member_010D.ListHudElement$ListItem$3 = new BooleanSetting(ContextAction.$("7@LFB"), 3 >> 1);
        Module_6562B6 local_010D00340035 = this;
        member_010D.PopupWindow$5 = new BooleanSetting(ItemUtils.$("tD _D"), (2 & 5) != 0);
        Module_6562B6 local_010D00340036 = this;
        member_010D.field_056A = new BooleanSetting(ContextAction.$("l\tYF@G"), (3 ^ 3) != 0);
        Module_6562B6 local_010D00340037 = this;
        member_010D.INamed$2 = new BooleanSetting(ItemUtils.$("tY]0DW"), 3 >> 2);
        Module_6562B6 local_010D00340038 = this;
        member_010D.C_016B = new BooleanSetting(ContextAction.$("l]G"), 3 >> 2);
        Module_6562B6 local_010D00340039 = this;
        member_010D.disconnectCommand = new BooleanSetting(ItemUtils.$("1DBUZ"), (2 & 5) != 0);
        Module_6562B6 local_010D00350030 = this;
        member_010D.member_04A9 = new BooleanSetting(ContextAction.$("!F@G4OL]"), (3 ^ 3) != 0);
        Module_6562B6 local_010D00350031 = this;
        member_010D.Rusherhack$106 = new BooleanSetting(ItemUtils.$("&YBlockListSetting$4fF"), (2 & 5) != 0);
        Module_6562B6 local_010D00350032 = this;
        member_010D.C_018A = new BooleanSetting(ContextAction.$("\"Y@]G"), 3 >> 2);
        Module_6562B6 local_010D00350033 = this;
        member_010D.Rusherhack$109 = new BooleanSetting(ItemUtils.$("4WZXzWBlockListSetting$4"), (3 ^ 3) != 0);
        Module_6562B6 local_010D00350034 = this;
        local_010D00350034.elementCodec = n = 3 ^ 3;
        Module_DDD435 = local_010D00350034;
        NullSetting nullSetting = local_010D00350034.ListView$2;
        Setting[] settingArray = new Setting[5];
        settingArray[3 >> 2] = this.field_01C9;
        settingArray[3 >> 1] = this.C_045C;
        settingArray[2] = this.Rusherhack$47;
        settingArray[3] = this.TextHudElementImpl16;
        settingArray[4] = this.ColorSetting$8;
        Setting.addSubSettings(settingArray);
        String string = field_0370.Rusherhack$153();
        Setting[] settingArray2 = new Setting[6];
        settingArray2[3 & 4] = this.BooleanSetting$11;
        settingArray2[4 ^ 5] = this.member_03F4;
        settingArray2[2] = this.Module_82D0B9;
        settingArray2[3] = this.member_04AF;
        settingArray2[4] = this.Module_2B0DD0;
        settingArray2[5] = this.Rusherhack$84;
        Setting.addSubSettings(settingArray2);
        NullSetting nullSetting2 = this.field_014F;
        NullSetting nullSetting3 = this.RusherhackImpl17;
        Setting[] settingArray3 = new Setting[8];
        settingArray3[5 >> 3] = this.G;
        settingArray3[4 ^ 5] = this.Module_DC0F83;
        settingArray3[2] = this.friendCommand;
        settingArray3[3] = this.enemyCommand;
        settingArray3[4] = this.C_0171;
        settingArray3[5] = this.travelCommand;
        settingArray3[6] = this.RenderImpl8;
        settingArray3[7] = this.field_03F2;
        Setting.addSubSettings(settingArray3);
        NullSetting nullSetting4 = this.C_0292;
        Setting[] settingArray4 = new Setting[7];
        settingArray4[5 >> 3] = this.C_01D2;
        settingArray4[3 & 5] = this.C_03F3;
        settingArray4[2] = this.member_03D6;
        settingArray4[3] = this.Rusherhack$135;
        settingArray4[4] = this.ArgImpl15;
        settingArray4[5] = this.Render$17;
        settingArray4[6] = this.findstrongholdCommand;
        Setting.addSubSettings(settingArray4);
        NullSetting nullSetting5 = this.Rusherhack$43;
        Setting[] settingArray5 = new Setting[10];
        settingArray5[5 >> 3] = this.ListHudElement$ListItem$3;
        settingArray5[2 ^ 3] = this.PopupWindow$5;
        settingArray5[2] = this.field_056A;
        settingArray5[3] = this.INamed$2;
        settingArray5[4] = this.C_016B;
        settingArray5[5] = this.disconnectCommand;
        settingArray5[6] = this.member_04A9;
        settingArray5[7] = this.Rusherhack$106;
        settingArray5[8] = this.C_018A;
        settingArray5[9] = this.Rusherhack$109;
        Setting.addSubSettings(settingArray5);
        BooleanSetting booleanSetting = this.Render$17;
        Setting[] settingArray6 = new Setting[2];
        settingArray6[2 & 5] = this.member_014B;
        settingArray6[3 >> 1] = this.member_00E2;
        Setting.addSubSettings(settingArray6);
        BooleanSetting booleanSetting2 = this.Module_DC0F83;
        Setting[] settingArray7 = new Setting[4];
        settingArray7[3 >> 2] = this.Module_653C6C;
        settingArray7[2 ^ 3] = this.Rusherhack$15;
        settingArray7[2] = this.C_01F9;
        settingArray7[3] = this.C_0121;
        Setting.addSubSettings(settingArray7);
        BooleanSetting booleanSetting3 = this.Rusherhack$84;
        Setting[] settingArray8 = new Setting[5 >> 2];
        settingArray8[5 >> 3] = this.ArgImpl2;
        Setting.addSubSettings(settingArray8);
        Module_6562B6 local_010D00350035 = this;
        Setting[] settingArray9 = new Setting[5];
        settingArray9[3 ^ 3] = this.ListView$2;
        settingArray9[3 & 5] = this.field_014F;
        settingArray9[2] = this.RusherhackImpl17;
        settingArray9[3] = this.C_0292;
        settingArray9[4] = this.Rusherhack$43;
        Module.registerSettings(settingArray9);
        if (nullSetting2 == null) {
            Setting.member_01EC(false);
        }
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void method_027C(EventRenderFog var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl39 : RETURN - null : trying to set 4 previously set to 6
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
    @Subscribe(stage=Stage.PRE)
    private void C_0455(EventRenderBlockEntity var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl63 : ALOAD_0 - null : trying to set 5 previously set to 11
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
    public void Render$21(CallbackInfo var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl18 : RETURN - null : trying to set 2 previously set to 3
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
    private void member_010F(EventRenderScreen$Background var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl24 : RETURN - null : trying to set 2 previously set to 3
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
    private void C_04EB(C_016D var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl24 : RETURN - null : trying to set 2 previously set to 3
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
    public void JsonConfigurationImpl(CallbackInfoReturnable<Iterable<MapDecoration>> var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl38 : RETURN - null : trying to set 4 previously set to 5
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
    private void C_04C4(EventUpdate var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl44 : RETURN - null : trying to set 2 previously set to 5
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
    private void member_00D0(C_04A0 var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl194 : ALOAD - null : trying to set 8 previously set to 10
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
    private void Rusherhack$53(C_0531 var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl24 : RETURN - null : trying to set 2 previously set to 3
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
        f = new HashMap(13);
    }

    private static IdentifierException keyCodec(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String keyCodec(byte[] byArray) {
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

