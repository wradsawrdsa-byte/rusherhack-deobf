/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1799
 *  net.minecraft.class_2246
 *  net.minecraft.class_2248
 *  net.minecraft.class_2338
 *  net.minecraft.class_2680
 *  net.minecraft.class_638
 */
package org.rusherhack.client.impl;

import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_1799;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_638;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.world.EventLoadWorld;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.DrawMode;
import org.rusherhack.client.impl.events.game.ľ;
import org.rusherhack.client.impl.ƭ_0;
import org.rusherhack.client.impl.ȇ;
import org.rusherhack.client.impl.ԡ;
import org.rusherhack.client.impl.Ֆ;
import org.rusherhack.client.impl.ճ;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.event.IEventBus;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Version;

public final class ɹ
extends ToggleableModule {
    private final BooleanSetting ѽ;
    private final BooleanSetting Ք;
    private final BooleanSetting ų;
    private final NumberSetting<Float> G;
    private final BooleanSetting ū;
    public final BooleanSetting Ҝ;
    private final BooleanSetting ˢ;
    private final NumberSetting<Integer> e;
    private final NumberSetting<Float> ǰ;
    private double ɵ;
    private final BooleanSetting à;
    public final BooleanSetting Ӻ;
    private final BooleanSetting ʏ;
    private final NumberSetting<Integer> П;
    private final BooleanSetting ʲ;
    private final BooleanSetting õ;
    private final BooleanSetting ϛ;
    public double a;
    private final BooleanSetting ļ;
    private final BooleanSetting ȵ;
    public final BooleanSetting Ѭ;
    private final NumberSetting<Integer> ѣ;
    private final BooleanSetting ȴ;
    public static ɹ ż;
    private final NumberSetting<Integer> И;
    private final NumberSetting<Integer> ǯ;
    private String Խ;
    private final NumberSetting<Float> ա;
    public final BooleanSetting н;
    private final SimpleDateFormat Ý;
    private final BooleanSetting ώ;
    private final ȇ Ƅ;
    private final BooleanSetting Ш;
    public double ͱ;
    private final BooleanSetting Ό;
    public final BooleanSetting C;
    private final BooleanSetting Ӛ;
    private final DecimalFormat Û;
    public final BooleanSetting ҕ;
    public boolean ɐ;
    private static final Map g;

    /*
     * Exception decompiling
     */
    private /* synthetic */ boolean lambda$onUpdate$0(class_1799 var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl26 : ICONST_0 - null : trying to set 0 previously set to 1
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
    }

    private static /* synthetic */ boolean lambda$onUpdate$1(class_2338 class_23382) {
        class_638 class_6382 = Globals.mc.field_1687;
        class_2680 class_26802 = class_638.method_8320((class_2338)class_23382);
        return class_2680.method_27852((class_2248)class_2246.field_10316);
    }

    /*
     * Exception decompiling
     */
    public void Ā() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl68 : CHECKCAST - null : trying to set 3 previously set to 11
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
    private boolean Ҧ() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl24 : ICONST_1 - null : trying to set 1 previously set to 2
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
    private void ե(String var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Expected category 1 at index 1
         *     at org.benf.cfr.reader.bytecode.opcode.OperationFactoryDefault.checkCat(OperationFactoryDefault.java:67)
         *     at org.benf.cfr.reader.bytecode.opcode.OperationFactoryDup2X1.getStackDelta(OperationFactoryDup2X1.java:19)
         *     at org.benf.cfr.reader.bytecode.opcode.JVMInstr.getStackDelta(JVMInstr.java:315)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:199)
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

    public ɹ() {
        ɹ ɹ5 = this;
        ɹ5 = ɹ5;
        ɹ5 = this;
        ɹ5 = ɹ5;
        Object v4 = null;
        ɹ ɹ8 = ɹ2;
        ɹ8 = ɹ4;
        ɹ8 = this;
        super(Version.$("9\f<\b"), DrawMode.$("Fqskjesmdekh~$kk`w'}hq'krp'soai$~kr$oeqa'hhs'lbekpo"), ModuleCategory.COMBAT);
        ɹ ɹ9 = this;
        ɹ8.ʲ = new BooleanSetting(Version.$("9\f,\n\b"), DrawMode.$("Cmteehb$fbsau$cmtghjiadpnj`"), 3 >> 1);
        ɹ ɹ10 = this;
        ɹ9.н = new BooleanSetting(Version.$("$\n<\b"), DrawMode.$("Cmtghjiadpt$e}'onglmic'poa'tke~au$avhi'poa'wbvqau"), 5 >> 3);
        ɹ ɹ11 = this;
        ɹ8.ҕ = new BooleanSetting(Version.$("9\f7"), 3 >> 2);
        ɹ ɹ12 = this;
        ɹ8.õ = new BooleanSetting(DrawMode.$("@nwffkaHjWvh|~"), (3 & 4) != 0);
        ɹ ɹ13 = this;
        ɹ8.C = new BooleanSetting(Version.$("+9\f*."), DrawMode.$("Cmteehb$FqskUadkijbgs"), 3 >> 2);
        ɹ ɹ14 = this;
        ɹ8.Ό = new BooleanSetting(Version.$("9 \f\f"), DrawMode.$("F`cw'e'pnibwsejt'ph$slb$cmtghjiadp'wdvbai"), 3 >> 1);
        ɹ ɹ15 = this;
        ɹ8.Ш = new BooleanSetting(Version.$("!\n;"), DrawMode.$("Hhct$slb$dkhvcmiesat$~kr$cmtghjiadpb`'es"), (3 & 4) != 0);
        ɹ ɹ16 = this;
        ɹ8.ū = new BooleanSetting(Version.$("0\b\f"), 5 >> 2);
        ɹ ɹ17 = this;
        ɹ8.ա = new NumberSetting<Float>(DrawMode.$("Ejkrjs"), Float.valueOf(6.0f), Float.valueOf(0.0f), Float.valueOf(19.0f));
        ɹ ɹ18 = this;
        ɹ8.ȴ = new BooleanSetting(Version.$(",\f\b.\b"), DrawMode.$("Cki#s$cmtghjiadp'ma$okk`nj`$sksaj"), (4 ^ 5) != 0);
        ɹ ɹ19 = this;
        ɹ8.e = new NumberSetting<Integer>(Version.$("9\t"), DrawMode.$("Jrieau$hb'phpbit$slfp'irws$ea'mi$njqaiphv~"), 4 ^ 5, 3 >> 2, 36);
        ɹ ɹ20 = this;
        ɹ8.ώ = new BooleanSetting(Version.$(",\f\b="), (3 ^ 3) != 0);
        ɹ ɹ21 = this;
        ɹ8.ʏ = new BooleanSetting(DrawMode.$("KaslfhDv~wsek"), 5 >> 2);
        ɹ ɹ22 = this;
        ɹ8.ϛ = new BooleanSetting(Version.$(",\f\b.\b"), DrawMode.$("Cki#s$cmtghjiadp'ma$okk`nj`$sksaj"), 3 >> 2);
        ɹ ɹ23 = this;
        ɹ8.ų = new BooleanSetting(Version.$(",\r\b\n\n"), 5 >> 3);
        ɹ ɹ24 = this;
        ɹ8.ˢ = new BooleanSetting(DrawMode.$("Ak}svf"), (3 & 4) != 0);
        ɹ ɹ25 = this;
        ɹ8.à = new BooleanSetting(Version.$("<\n\f\f"), DrawMode.$("Kk`$plbj'ekh'ak}svfw'mi$njqaiphv~$uqi$kkp"), (2 & 5) != 0);
        ɹ ɹ26 = this;
        ɹ8.ǯ = new NumberSetting<Integer>(Version.$("9\t"), 5, 4 ^ 5, 99);
        ɹ ɹ27 = this;
        ɹ8.ѽ = new BooleanSetting(DrawMode.$("Amuapkuot"), Version.$("4MXX\rX"), (3 ^ 3) != 0);
        ɹ ɹ28 = this;
        ɹ8.И = new NumberSetting<Integer>(DrawMode.$("Sluatlhhc"), 3 >> 2, 5 >> 3, 64);
        ɹ ɹ29 = this;
        ɹ8.Ք = new BooleanSetting(Version.$("!!"), 3 >> 2);
        ɹ ɹ30 = this;
        ɹ8.ѣ = new NumberSetting<Integer>(DrawMode.$("Kaqak"), Version.$("4MX\n\nXX\r\b"), -128, 2 & 5, 320);
        ɹ ɹ31 = this;
        ɹ8.ļ = new BooleanSetting(DrawMode.$("Danhnj`"), (3 & 4) != 0);
        ɹ ɹ32 = this;
        ɹ8.П = new NumberSetting<Integer>(Version.$("!"), DrawMode.$("Hhc'soai$`knj`$ffhrb$qekqb"), 320, 320, 1000);
        ɹ ɹ33 = this;
        boolean bl2 = 2 ^ 3;
        bl2 = 3 ^ 3;
        ((ɹ)((Object)ȇ.Ϭ((3 ^ 3) != 0, (3 & 4) != 0))).Ƅ = ȇ.ӿ((3 ^ 3) != 0);
        ɹ ɹ34 = this;
        ((ɹ)((Object)ȇ.ū((3 ^ 3) != 0))).Ӻ = new BooleanSetting(DrawMode.$("Bjbinat"), (3 ^ 3) != 0);
        ɹ ɹ35 = this;
        ((ɹ)((Object)ȇ.Ѷ((boolean)(3 >> 2)))).Ѭ = new BooleanSetting(Version.$(":\b"), 5 >> 3);
        ɹ ɹ36 = this;
        ((ɹ)((Object)ȇ.ό((boolean)bl2, (boolean)bl2, (boolean)bl, (boolean)bl2, (boolean)(5 >> 3)))).ȵ = new BooleanSetting(DrawMode.$("Thvsek"), Version.$(")\fM\b\n\bX\bMM\b\n"), 3 >> 2);
        ɹ ɹ37 = this;
        ((ɹ)((Object)new ճ((ɹ)this, (String)Version.$((String)"=\n \f"), (String)""))).Ҝ = new BooleanSetting(DrawMode.$("PIPJmiadeupt"), 3 >> 2);
        ɹ ɹ38 = this;
        ɹ8.G = new NumberSetting<Float>(Version.$("?\b"), Float.valueOf(6.0f), Float.valueOf(0.0f), Float.valueOf(20.0f));
        ɹ ɹ39 = this;
        ɹ8.Ӛ = new BooleanSetting(DrawMode.$("Dkhvcmiesat"), 3 >> 2);
        ɹ ɹ40 = this;
        ɹ8.ǰ = new NumberSetting<Float>(Version.$("?\b"), Float.valueOf(500.0f), Float.valueOf(0.0f), Float.valueOf(1000.0f));
        ɹ ɹ41 = this;
        ɹ8.Ý = new SimpleDateFormat(DrawMode.$("~}~}*IJ)c`'lo>ji=wt$f"));
        ɹ ɹ42 = this;
        ɹ8.Û = new DecimalFormat(Version.$("NVN"));
        ɹ ɹ43 = ɹ8;
        ɹ8.ͱ = (double)ɹ43;
        ɹ ɹ44 = ɹ8;
        ɹ8.a = (double)ɹ44;
        ɹ ɹ45 = ɹ8;
        ((ɹ)-1.0).ɵ = (double)ɹ45;
        ɹ ɹ46 = this;
        ((ɹ)-1.0).Խ = ɹ46;
        ż = ɹ46;
        BooleanSetting booleanSetting = ((ɹ)65.0).ū;
        Setting[] settingArray = new Setting[2];
        settingArray[2 & 5] = this.ա;
        settingArray[4 ^ 5] = this.ȴ;
        Setting.addSubSettings(settingArray);
        BooleanSetting booleanSetting2 = this.ȴ;
        Setting[] settingArray2 = new Setting[5 >> 2];
        settingArray2[3 & 4] = this.e;
        Setting.addSubSettings(settingArray2);
        ȇ ȇ2 = this.Ƅ;
        Setting[] settingArray3 = new Setting[4];
        settingArray3[5 >> 3] = this.ȵ;
        settingArray3[4 ^ 5] = this.Ҝ;
        settingArray3[2] = this.G;
        settingArray3[3] = this.Ӛ;
        Setting.addSubSettings(settingArray3);
        ȇ ȇ3 = this.Ƅ;
        BooleanSetting booleanSetting3 = ȇ.Ԙ();
        Setting[] settingArray4 = new Setting[2 ^ 3];
        settingArray4[3 ^ 3] = this.Ӻ;
        Setting.addSubSettings(settingArray4);
        ȇ ȇ4 = this.Ƅ;
        BooleanSetting booleanSetting4 = ȇ.ű();
        Setting[] settingArray5 = new Setting[2 ^ 3];
        settingArray5[5 >> 3] = this.Ѭ;
        Setting.addSubSettings(settingArray5);
        BooleanSetting booleanSetting5 = this.Ӛ;
        Setting[] settingArray6 = new Setting[5 >> 2];
        settingArray6[3 ^ 3] = this.ǰ;
        Setting.addSubSettings(settingArray6);
        BooleanSetting booleanSetting6 = this.Ք;
        Setting[] settingArray7 = new Setting[2];
        settingArray7[3 >> 2] = this.ѣ;
        settingArray7[3 >> 1] = this.ļ;
        Setting.addSubSettings(settingArray7);
        BooleanSetting booleanSetting7 = this.ļ;
        Setting[] settingArray8 = new Setting[4 ^ 5];
        settingArray8[3 >> 2] = this.П;
        Setting.addSubSettings(settingArray8);
        BooleanSetting booleanSetting8 = this.ʏ;
        Setting[] settingArray9 = new Setting[4 ^ 5];
        settingArray9[2 & 5] = this.ϛ;
        Setting.addSubSettings(settingArray9);
        int[] nArray = ƭ_0.ƒ();
        BooleanSetting booleanSetting9 = this.ˢ;
        Setting[] settingArray10 = new Setting[2];
        settingArray10[2 & 5] = this.à;
        settingArray10[3 & 5] = this.ѽ;
        Setting.addSubSettings(settingArray10);
        BooleanSetting booleanSetting10 = this.à;
        Setting[] settingArray11 = new Setting[4 ^ 5];
        settingArray11[3 ^ 3] = this.ǯ;
        Setting.addSubSettings(settingArray11);
        BooleanSetting booleanSetting11 = this.ѽ;
        Setting[] settingArray12 = new Setting[3 >> 1];
        settingArray12[2 & 5] = this.И;
        Setting.addSubSettings(settingArray12);
        BooleanSetting booleanSetting12 = this.н;
        Setting[] settingArray13 = new Setting[2];
        settingArray13[5 >> 3] = this.ҕ;
        settingArray13[3 >> 1] = this.õ;
        Setting.addSubSettings(settingArray13);
        Setting[] settingArray14 = new Setting[12];
        settingArray14[2 & 5] = this.ʲ;
        settingArray14[1] = this.н;
        settingArray14[2] = this.C;
        settingArray14[3] = this.Ό;
        settingArray14[4] = this.Ш;
        settingArray14[5] = this.ū;
        settingArray14[6] = this.ώ;
        settingArray14[7] = this.ʏ;
        settingArray14[8] = this.ų;
        settingArray14[9] = this.Ք;
        settingArray14[10] = this.ˢ;
        settingArray14[11] = this.Ƅ;
        Module.registerSettings(settingArray14);
        ɹ ɹ47 = this;
        IEventBus iEventBus = RusherHackAPI.getEventBus();
        IEventBus.subscribe(new Ֆ(this));
    }

    public ModuleCommand ƌ() {
        ɹ ɹ2 = this;
        return new ԡ(ɹ2, ɹ2);
    }

    /*
     * Exception decompiling
     */
    @Subscribe(stage=Stage.POST, priority=-900)
    private void ҁ(EventUpdate var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl894 : ALOAD_1 - null : trying to set 57 previously set to 58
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
    private void Ȉ(float var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl131 : ALOAD_1 - null : trying to set 7 previously set to 9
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

    @Subscribe
    private void ȳ(EventLoadWorld object) {
        double d2;
        ɹ ɹ2 = object2;
        Object object2 = object;
        object = ɹ2;
        ((ɹ)object).ɵ = d2 = 65.0;
    }

    @Override
    public AbstractCommand createCommand() {
        ɹ ɹ2 = this;
        return ɹ.ƌ();
    }

    private void Ғ(String object) {
        Object object2;
        ɹ ɹ2 = object3;
        Object object3 = object;
        object = ɹ2;
        ((ɹ)object).Խ = object2 = object3;
    }

    @Override
    public void onEnable() {
        double d2;
        this.ɵ = d2 = 65.0;
    }

    @Override
    public String getMetadata() {
        NumberSetting<Float> numberSetting = this.ա;
        return String.valueOf(Setting.getValue());
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void Ĵ(EventPacket$Receive var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl34 : ALOAD - null : trying to set 2 previously set to 3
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
    private void Ȗ(ľ var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl53 : RETURN - null : trying to set 5 previously set to 6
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
        g = new HashMap(13);
    }

    private static Exception a(Exception exception) {
        return exception;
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

