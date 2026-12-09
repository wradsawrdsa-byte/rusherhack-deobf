/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 *  net.minecraft.class_4587
 */
package org.rusherhack.client.impl;

import java.lang.invoke.LambdaMetafactory;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BooleanSupplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_4587;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.player.EventMove$Mount;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.events.render.EventRenderEntity;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.InputBuilder;
import org.rusherhack.client.impl.Ű;
import org.rusherhack.client.impl.ѐ_0;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;

/*
 * Renamed from org.rusherhack.client.impl.с
 */
public final class с_0
extends ToggleableModule {
    private final BooleanSetting Ē;
    private final NumberSetting<Float> Ǣ;
    private final BooleanSetting Ҳ;
    private long ŷ;
    private final NumberSetting<Integer> ɵ;
    private final NumberSetting<Float> х;
    private final Timer Ȉ;
    private final NumberSetting<Float> о;
    private final NumberSetting<Float> ɛ;
    private final NumberSetting<Integer> ǒ;
    private final Timer Ŧ;
    public final BooleanSetting Ѽ;
    private final NumberSetting<Integer> ѓ;
    private final Timer Ǭ;
    private int ж;
    private int Ѷ;
    private final BooleanSetting Ι;
    private final NumberSetting<Float> è;
    private final EnumSetting<ѐ_0> ԝ;
    public static с_0 ȝ;
    private boolean ѿ;
    private final BooleanSetting ǧ;
    private final NumberSetting<Integer> ӌ;
    private boolean Ϭ;
    private final Timer ɰ;
    private final BooleanSetting ß;
    private int ǿ;
    private static final long a;
    private static final Map e;
    private static final long j;

    @Override
    public void onDisable() {
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void ө(EventPlayerUpdate var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl115 : RETURN - null : trying to set 3 previously set to 11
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
    private void Ӷ(EventPacket$Send var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl63 : RETURN - null : trying to set 4 previously set to 5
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
    public void Φ(class_4587 var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl31 : RETURN - null : trying to set 0 previously set to 3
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
    private void տ(EventMove$Mount var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl146 : CHECKCAST - null : trying to set 13 previously set to 10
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

    public с_0() {
        long l;
        NumberSetting<Float> numberSetting;
        с_0 с_02 = this;
        с_0 с_03 = с_02;
        с_0 с_04 = с_02;
        с_0 с_05 = с_02;
        super(InputBuilder.$("k[H@oXP"), StringCapture.$("\t#6o8&;'o- .;<"), ModuleCategory.MOVEMENT);
        с_0 с_06 = this;
        ((с_0)((Object)new NumberSetting<Float>((String)InputBuilder.$((String)"zDLQM"), Float.valueOf((float)1.0f), Float.valueOf((float)0.0f), Float.valueOf((float)10.0f)))).è = NumberSetting.incremental(0.1);
        с_0 с_07 = this;
        ((с_0)((Object)new NumberSetting<Float>((String)StringCapture.$((String)"*=;&,.#"), Float.valueOf((float)1.0f), Float.valueOf((float)0.0f), Float.valueOf((float)10.0f)))).о = NumberSetting.incremental(0.1);
        с_0 с_08 = this;
        с_02.Ѽ = new BooleanSetting(InputBuilder.$("r@LpU^"), (2 ^ 3) != 0);
        с_0 с_09 = this;
        с_06.Ē = new BooleanSetting(StringCapture.$(":,$"), (2 & 5) != 0);
        с_0 с_010 = this;
        с_02.ß = new BooleanSetting(InputBuilder.$("gwy"), (3 ^ 3) != 0);
        с_0 с_011 = this;
        с_02.ӌ = new NumberSetting<Integer>(StringCapture.$("&,$< .:<*"), 10, 5 >> 3, 20);
        с_0 с_012 = this;
        с_02.ǒ = new NumberSetting<Integer>(InputBuilder.$("j[GGLW\\@@BLxHSkUJ_Z"), 5 >> 3, 3 & 4, 5);
        с_0 с_013 = this;
        с_02.Ι = new BooleanSetting(StringCapture.$("!;&&,$"), (3 & 5) != 0);
        с_0 с_014 = this;
        с_02.ԝ = new EnumSetting<ѐ_0>(InputBuilder.$("yFPL"), ѐ_0.GLIDE);
        с_0 с_015 = this;
        NumberSetting<Float> numberSetting2 = numberSetting;
        numberSetting = new NumberSetting<Float>(StringCapture.$("\b#&+*"), Float.valueOf(0.1f), Float.valueOf(0.0f), Float.valueOf(5.0f));
        ((с_0)((Object)NumberSetting.setVisibility((BooleanSupplier)(BooleanSupplier)LambdaMetafactory.metafactory(null, null, null, ()Z, lambda$new$0(), ()Z)((с_0)this)))).ɛ = NumberSetting.incremental(0.1);
        с_0 с_016 = this;
        NumberSetting<Float> numberSetting3 = new NumberSetting<Float>(InputBuilder.$("{ORZQ]"), Float.valueOf(0.05f), Float.valueOf(0.0f), Float.valueOf(1.0f));
        с_0 с_017 = this;
        ((с_0)((Object)NumberSetting.setVisibility((BooleanSupplier)(BooleanSupplier)LambdaMetafactory.metafactory(null, null, null, ()Z, lambda$new$1(), ()Z)((с_0)this)))).Ǣ = NumberSetting.incremental(0.01);
        с_0 с_018 = this;
        с_0 с_019 = this;
        с_0 с_020 = с_019;
        ((с_0)((Object)new NumberSetting<Integer>((String)StringCapture.$((String)"\t=*>:*!,6"), Integer.valueOf((int)5), Integer.valueOf((int)(2 & 5)), Integer.valueOf((int)20)))).ɵ = NumberSetting.setVisibility(() -> {
            Setting[] settingArray = Ű.Ã();
            EnumSetting<ѐ_0> enumSetting = this.ԝ;
            ѐ_0 ѐ_02 = (ѐ_0)((Object)((Object)Setting.getValue()));
            if (!ѐ_0.equals((Object)ѐ_0.GLIDE)) {
                return 5 >> 2;
            }
            return false;
        });
        с_0 с_021 = this;
        с_0 с_022 = с_021;
        с_0 с_023 = this;
        с_0 с_024 = this;
        с_024.Ҳ = new BooleanSetting(InputBuilder.$("hGJQGP@ZN"), 5 >> 2);
        с_0 с_025 = this;
        с_023.ѓ = new NumberSetting<Integer>(StringCapture.$("\t=*>:*!,6"), 10, 3 ^ 3, 20);
        с_0 с_026 = this;
        с_025.ǧ = new BooleanSetting(InputBuilder.$("`FSNXL{Gp@GJ[GZLW]"), (3 & 4) != 0);
        с_0 с_027 = this;
        ((с_0)((Object)new NumberSetting<Float>((String)StringCapture.$((String)"\r .;,.#*"), Float.valueOf((float)1.0f), Float.valueOf((float)0.0f), Float.valueOf((float)3.0f)))).х = NumberSetting.incremental(0.1);
        с_0 с_028 = this;
        с_023.Ȉ = new Timer();
        с_0 с_029 = this;
        с_023.ɰ = new Timer();
        с_0 с_030 = this;
        с_023.Ǭ = new Timer();
        с_0 с_031 = this;
        ((с_0)(3 >> 2)).Ϭ = с_031;
        this.ŷ = l = System.currentTimeMillis();
        с_0 с_032 = this;
        this.Ŧ = new Timer();
        с_0 с_033 = this;
        ((с_0)(3 & 4)).ѿ = с_033;
        ȝ = с_021;
        BooleanSetting booleanSetting = с_033.ß;
        Setting[] settingArray = new Setting[2];
        settingArray[2 & 5] = this.ӌ;
        settingArray[3 & 5] = this.ǒ;
        Setting.addSubSettings(settingArray);
        BooleanSetting booleanSetting2 = this.Ҳ;
        Setting[] settingArray2 = new Setting[4 ^ 5];
        settingArray2[3 >> 2] = this.ѓ;
        Setting.addSubSettings(settingArray2);
        BooleanSetting booleanSetting3 = this.Ι;
        Setting[] settingArray3 = new Setting[5];
        settingArray3[3 ^ 3] = this.ԝ;
        settingArray3[3 >> 1] = this.ɛ;
        settingArray3[2] = this.Ǣ;
        settingArray3[3] = this.ɵ;
        settingArray3[4] = this.Ҳ;
        Setting.addSubSettings(settingArray3);
        Setting[] settingArray4 = Ű.Ã();
        Setting[] settingArray5 = new Setting[8];
        settingArray5[2 & 5] = this.è;
        settingArray5[2 ^ 3] = this.о;
        settingArray5[2] = this.Ѽ;
        settingArray5[3] = this.Ē;
        settingArray5[4] = this.ß;
        settingArray5[5] = this.Ι;
        settingArray5[6] = this.ǧ;
        settingArray5[7] = this.х;
        Module.registerSettings(settingArray5);
        с_0 с_034 = this;
    }

    /*
     * Exception decompiling
     */
    @Subscribe(priority=-901)
    private void Ь(EventMove$Mount var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl190 : CHECKCAST - null : trying to set 16 previously set to 22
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

    private /* synthetic */ boolean lambda$new$0() {
        EnumSetting<ѐ_0> enumSetting = this.ԝ;
        ѐ_0 ѐ_02 = (ѐ_0)((Object)Setting.getValue());
        return ѐ_0.equals((Object)ѐ_0.GLIDE);
    }

    /*
     * Exception decompiling
     */
    @Subscribe(stage=Stage.ALL)
    private void ц(EventRenderEntity var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl52 : IFEQ - null : trying to set 6 previously set to 8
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
    private void Р(EventQuit var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl26 : RETURN - null : trying to set 2 previously set to 3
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

    private /* synthetic */ boolean lambda$new$1() {
        Setting[] settingArray = Ű.Ã();
        EnumSetting<ѐ_0> enumSetting = this.ԝ;
        ѐ_0 ѐ_02 = (ѐ_0)((Object)Setting.getValue());
        if (!ѐ_0.equals((Object)ѐ_0.GLIDE)) {
            return 5 >> 2;
        }
        return false;
    }

    @Override
    public void onEnable() {
        int n;
        this.Ѷ = n = 3 >> 2;
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void а(EventPacket$Receive var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl124 : RETURN - null : trying to set 7 previously set to 8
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
     * Enabled aggressive block sorting
     */
    static {
        a = 45698392359671L;
        e = new HashMap(13);
        long l = a ^ 0x44E7F77DEC9EL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -1243705491808864289L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                j = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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

