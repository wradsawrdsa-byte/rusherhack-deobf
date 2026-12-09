/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.IdentifierException
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.phys.BlockHitResult
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.player.Player;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.BlockHitResult;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.member_01AD005F0030;
import org.rusherhack.client.impl.C_0298;
import org.rusherhack.client.impl.member_03B5005F0030;
import org.rusherhack.client.method_03C4;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.core.utils.Timer;

public final class Module_2B0DD0
extends ToggleableModule {
    private final BooleanSetting member_022B;
    private final EnumSetting<C_0298> member_00D0;
    private BlockHitResult C_0584;
    private final BooleanSetting M;
    private final BooleanSetting member_026C;
    private final NumberSetting<Integer> RusherhackImpl;
    private final BooleanSetting field_04AA;
    private final ColorSetting C_03E7;
    private final NumberSetting<Float> member_0520;
    private final BooleanSetting C_01F9;
    private final NumberSetting<Float> HudManagerImpl;
    private final NumberSetting<Float> AbstractCommand$4;
    private final BooleanSetting INamed$2;
    private final Timer IRusherhack2;
    private List<BlockPos> Rusherhack$131;
    private final BooleanSetting ResizeableWindowImpl8;
    private BlockPos Module_BA5656;
    private final NumberSetting<Float> C_0442;
    private final BooleanSetting X;
    private final BooleanSetting EventCancellableImpl10;
    private final EnumSetting<member_03B5005F0030> g;
    private int C_04CC;
    private final NumberSetting<Float> member_00FE;
    private static final Map e = new HashMap(13);

    /*
     * Exception decompiling
     */
    @Subscribe
    public void ResizeableWindow$2(EventUpdate var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl69 : RETURN - null : trying to set 1 previously set to 3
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
    private void C_03B6(EventRender3D var1) {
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

    public Module_2B0DD0() {
        Module_2B0DD0 local_02510034 = this;
        local_02510034 = local_02510034;
        local_02510034 = local_02510032;
        super(method_03C4.method_02E4("}rYxstYqPo"), method_03C4.method_02E4("thArX|AtV|YqL=EqT~PnYrVvF=\\suZqPn"), ModuleCategory.COMBAT);
        Module_2B0DD0 local_02510035 = this;
        local_02510032.member_00D0 = new EnumSetting<C_0298>(method_03C4.method_02E4("xrQx"), C_0298.ACTIVE);
        Module_2B0DD0 local_02510036 = this;
        local_02510035.X = new BooleanSetting(method_03C4.method_02E4("NX|Gi"), method_03C4.method_02E4("zsYd{\\qY=]rYxF=[xTomY|LxGn"), (2 & 5) != 0);
        Module_2B0DD0 local_02510037 = this;
        local_02510032.C_0442 = new NumberSetting<Float>(method_03C4.method_02E4("qtFiTsVx"), Float.valueOf(5.0f), Float.valueOf(1.0f), Float.valueOf(6.0f));
        Module_2B0DD0 local_02510038 = this;
        local_02510032.member_026C = new BooleanSetting(method_03C4.method_02E4("J]tYx|yYx"), method_03C4.method_02E4("R[qL=StYquZqPnj]tYxdZh|Gx[:A=XrCt[z"), (3 & 5) != 0);
        Module_2B0DD0 local_02510039 = this;
        local_02510032.C_01F9 = new BooleanSetting(method_03C4.method_02E4("YZhWqPn"), method_03C4.method_02E4("[\\qY=Qr@YxuZqPn"), (3 & 4) != 0);
        Module_2B0DD0 local_025100310030 = this;
        local_02510032.AbstractCommand$4 = new NumberSetting<Float>(method_03C4.method_02E4("NT{POTsRx"), method_03C4.method_02E4("xt[tXhX=QtFiTsVxiZ=A|GzPiuZqPn"), Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(3.0f));
        Module_2B0DD0 local_025100310031 = this;
        local_02510032.member_0520 = new NumberSetting<Float>(method_03C4.method_02E4("OTsRx"), Float.valueOf(4.5f), Float.valueOf(1.0f), Float.valueOf(6.0f));
        Module_2B0DD0 local_025100310032 = this;
        local_02510032.HudManagerImpl = new NumberSetting<Float>(method_03C4.method_02E4("JTqYOTsRx"), Float.valueOf(3.0f), Float.valueOf(1.0f), Float.valueOf(6.0f));
        Module_2B0DD0 local_025100310033 = this;
        local_02510032.RusherhackImpl = new NumberSetting<Integer>(method_03C4.method_02E4("YPqTd"), 5 >> 3, 5 >> 3, 20);
        Module_2B0DD0 local_025100310034 = this;
        local_02510032.member_022B = new BooleanSetting(method_03C4.method_02E4("NAo\\~AY\\o"), (2 ^ 3) != 0);
        Module_2B0DD0 local_025100310035 = this;
        local_02510032.INamed$2 = new BooleanSetting(method_03C4.method_02E4("grA|Ax"), (2 ^ 3) != 0);
        Module_2B0DD0 local_025100310036 = this;
        ((Module_2B0DD0)((Object)new NumberSetting<Float>((String)method_03C4.method_02E4((String)"NExPy"), Float.valueOf((float)180.0f), Float.valueOf((float)20.0f), Float.valueOf((float)180.0f)))).member_00FE = NumberSetting.incremental(1.0);
        Module_2B0DD0 local_025100310037 = this;
        local_02510032.g = new EnumSetting<member_03B5005F0030>(method_03C4.method_02E4("atXt[z"), method_03C4.method_02E4("grA|AtZsi\\p\\sR=XxAuZyhFxQ=SrG=EqT~PpPsAn"), member_03B5005F0030.VANILLA);
        Module_2B0DD0 local_025100310038 = this;
        local_02510032.M = new BooleanSetting(method_03C4.method_02E4("fjTm"), method_03C4.method_02E4("\\@iZpTi\\~TqYdnB|EniZ=ZFtQtTs"), 5 >> 2);
        Module_2B0DD0 local_025100310039 = this;
        local_02510032.ResizeableWindowImpl8 = new BooleanSetting(method_03C4.method_02E4("ftYx[i"), method_03C4.method_02E4("NB|E=FxGkPon\\yP=ZsYd"), 5 >> 2);
        Module_2B0DD0 local_025100320030 = this;
        boolean bl = 3 >> 1;
        ((Module_2B0DD0)((Object)new BooleanSetting((String)method_03C4.method_02E4((String)"gxAhGs"), (String)method_03C4.method_02E4((String)"OPi@o[niZ=AuP=EoPk\\r@ntAxX=Lr@=BxGxuZqQt[z"), (Boolean)Boolean.valueOf((boolean)bl)))).field_04AA = BooleanSetting.setVisibility(() -> {
            int[] nArray = member_01AD005F0030.member_0192();
            BooleanSetting booleanSetting = this.ResizeableWindowImpl8;
            Boolean bl_2 = (Boolean)Setting.getValue();
            if (!Boolean.booleanValue()) {
                return 3 >> 1;
            }
            return false;
        });
        Module_2B0DD0 local_025100320033 = this;
        local_025100320033 = local_025100320033;
        local_025100320033 = this;
        local_025100320033.EventCancellableImpl10 = new BooleanSetting(method_03C4.method_02E4("gx[yPo"), (3 & 5) != 0);
        Module_2B0DD0 local_025100320034 = this;
        int n = 50;
        ((Module_2B0DD0)((Object)new ColorSetting((String)method_03C4.method_02E4((String)"^ZqZo"), (Color)ColorUtils.transparency((Color)Color.CYAN, (int)n)))).C_03E7 = ColorSetting.setThemeSync((2 ^ 3) != 0);
        Module_2B0DD0 local_025100320035 = this;
        local_025100320033.IRusherhack2 = new Timer();
        Module_2B0DD0 local_025100320036 = this;
        ArrayList<BlockPos> arrayList = new ArrayList<BlockPos>();
        local_025100320034.Rusherhack$131 = arrayList;
        Module_2B0DD0 local_025100320037 = member_025100320031;
        ((Module_2B0DD0)-1).C_04CC = (int)local_025100320037;
        BooleanSetting booleanSetting = member_025100320031.X;
        Setting[] settingArray = new Setting[3 >> 1];
        settingArray[3 ^ 3] = this.C_0442;
        Setting.addSubSettings(settingArray);
        BooleanSetting booleanSetting2 = this.INamed$2;
        Setting[] settingArray2 = new Setting[2];
        settingArray2[3 & 4] = this.member_00FE;
        settingArray2[4 ^ 5] = this.g;
        Setting.addSubSettings(settingArray2);
        BooleanSetting booleanSetting3 = this.M;
        Setting[] settingArray3 = new Setting[2];
        settingArray3[3 ^ 3] = this.ResizeableWindowImpl8;
        settingArray3[3 & 5] = this.field_04AA;
        Setting.addSubSettings(settingArray3);
        BooleanSetting booleanSetting4 = this.EventCancellableImpl10;
        Setting[] settingArray4 = new Setting[4 ^ 5];
        settingArray4[3 >> 2] = this.C_03E7;
        Setting.addSubSettings(settingArray4);
        Module_2B0DD0 local_025100320038 = this;
        Setting[] settingArray5 = new Setting[12];
        settingArray5[3 ^ 3] = this.member_00D0;
        settingArray5[2 ^ 3] = this.X;
        settingArray5[2] = this.member_026C;
        settingArray5[3] = this.C_01F9;
        settingArray5[4] = this.AbstractCommand$4;
        settingArray5[5] = this.member_0520;
        settingArray5[6] = this.RusherhackImpl;
        settingArray5[7] = this.HudManagerImpl;
        settingArray5[8] = this.member_022B;
        settingArray5[9] = this.INamed$2;
        settingArray5[10] = this.M;
        settingArray5[11] = this.EventCancellableImpl10;
        Module.registerSettings(settingArray5);
    }

    @Override
    public void onEnable() {
        Module_2B0DD0 local_02510032 = this;
        Module_2B0DD0 local_02510033 = local_02510032;
        List.clear();
        List<BlockPos> list = this.Rusherhack$131;
        ((Module_2B0DD0)null).Module_BA5656 = list;
        Module_2B0DD0 local_02510034 = local_02510032;
        ((Module_2B0DD0)-1).C_04CC = (int)local_02510034;
    }

    /*
     * Exception decompiling
     */
    private void Rusherhack$154(BlockHitResult var1, int var2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl170 : CHECKCAST - null : trying to set 11 previously set to 13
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
    private void Rusherhack$91(EventPlayerUpdate var1) {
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

    /*
     * Exception decompiling
     */
    private List<BlockPos> Rusherhack$116() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl30 : INVOKESTATIC - null : trying to set 10 previously set to 4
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
    public void member_0476(Player var1, List<BlockPos> var2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl22 : INVOKESTATIC - null : trying to set 7 previously set to 5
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
        EnumSetting<C_0298> enumSetting = this.member_00D0;
        return EnumSetting.getDisplayValue();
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

