/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.client.multiplayer.ClientLevel
 */
package org.rusherhack.client.impl;

import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.client.multiplayer.ClientLevel;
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
import org.rusherhack.client.impl.events.game.EventImpl10;
import org.rusherhack.client.impl.member_01AD005F0030;
import org.rusherhack.client.impl.C_0207;
import org.rusherhack.client.impl.method_0521;
import org.rusherhack.client.impl.Rusherhack$138;
import org.rusherhack.client.impl.C_0573;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.event.IEventBus;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Version;

public final class Module_20654F
extends ToggleableModule {
    private final BooleanSetting member_047D;
    private final BooleanSetting C_0584;
    private final BooleanSetting Rusherhack$144;
    private final NumberSetting<Float> G;
    private final BooleanSetting C_016B;
    public final BooleanSetting member_049C;
    private final BooleanSetting member_02E2;
    private final NumberSetting<Integer> e;
    private final NumberSetting<Float> Module_03EAC8;
    private double TextHudElementImpl16;
    private final BooleanSetting member_00E0;
    public final BooleanSetting CommandImpl9;
    private final BooleanSetting C_028F;
    private final NumberSetting<Integer> C_043F;
    private final BooleanSetting member_02B2;
    private final BooleanSetting C_00F5;
    private final BooleanSetting member_03DB;
    public double keyCodec;
    private final BooleanSetting Rusherhack$98;
    private final BooleanSetting NumberSetting$2;
    public final BooleanSetting Module_5F6448;
    private final NumberSetting<Integer> field_0463;
    private final BooleanSetting C_0234;
    public static Module_20654F RusherhackImpl25;
    private final NumberSetting<Integer> field_0418;
    private final NumberSetting<Integer> Rusherhack$134;
    private String Rusherhack$128;
    private final NumberSetting<Float> member_0561;
    public final BooleanSetting ListHudElement$ListItem$4;
    private final SimpleDateFormat Module_45F40C;
    private final BooleanSetting C_03CE;
    private final C_0207 Rusherhack$123;
    private final BooleanSetting member_0428;
    public double member_0371;
    private final BooleanSetting C_038C;
    public final BooleanSetting C;
    private final BooleanSetting Rusherhack$133;
    private final DecimalFormat ConfigManagerImpl;
    public final BooleanSetting Rusherhack$17;
    public boolean Module_14C56F;
    private static final Map g;

    /*
     * Exception decompiling
     */
    private /* synthetic */ boolean lambda$onUpdate$0(ItemStack var1) {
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

    private static /* synthetic */ boolean lambda$onUpdate$1(BlockPos class_23382) {
        ClientLevel NarrationElementOutput = Globals.mc.level;
        BlockState class_26802 = ClientLevel.getBlockState((BlockPos)class_23382);
        return BlockState.a((Block)class_2246.NETHER_PORTAL);
    }

    /*
     * Exception decompiling
     */
    public void BindManagerBaseImpl() {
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
    private boolean C_04A7() {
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
    private void member_0565(String var1) {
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

    public Module_20654F() {
        Module_20654F local_02790035 = this;
        local_02790035 = local_02790035;
        local_02790035 = this;
        local_02790035 = local_02790035;
        Object v4 = null;
        Module_20654F local_02790038 = local_02790032;
        local_02790038 = member_02790034;
        local_02790038 = this;
        super(Version.$("9\f<\b"), DrawMode.$("Fqskjesmdekh~$kk`w'}hq'krp'soai$~kr$oeqa'hhs'lbekpo"), ModuleCategory.COMBAT);
        Module_20654F local_02790039 = this;
        local_02790038.member_02B2 = new BooleanSetting(Version.$("9\f,\n\b"), DrawMode.$("Cmteehb$fbsau$cmtghjiadpnj`"), 3 >> 1);
        Module_20654F local_027900310030 = this;
        local_02790039.ListHudElement$ListItem$4 = new BooleanSetting(Version.$("$\n<\b"), DrawMode.$("Cmtghjiadpt$e}'onglmic'poa'tke~au$avhi'poa'wbvqau"), 5 >> 3);
        Module_20654F local_027900310031 = this;
        local_02790038.Rusherhack$17 = new BooleanSetting(Version.$("9\f7"), 3 >> 2);
        Module_20654F local_027900310032 = this;
        local_02790038.C_00F5 = new BooleanSetting(DrawMode.$("@nwffkaHjWvh|~"), (3 & 4) != 0);
        Module_20654F local_027900310033 = this;
        local_02790038.C = new BooleanSetting(Version.$("+9\f*."), DrawMode.$("Cmteehb$FqskUadkijbgs"), 3 >> 2);
        Module_20654F local_027900310034 = this;
        local_02790038.C_038C = new BooleanSetting(Version.$("9 \f\f"), DrawMode.$("F`cw'e'pnibwsejt'ph$slb$cmtghjiadp'wdvbai"), 3 >> 1);
        Module_20654F local_027900310035 = this;
        local_02790038.member_0428 = new BooleanSetting(Version.$("!\n;"), DrawMode.$("Hhct$slb$dkhvcmiesat$~kr$cmtghjiadpb`'es"), (3 & 4) != 0);
        Module_20654F local_027900310036 = this;
        local_02790038.C_016B = new BooleanSetting(Version.$("0\b\f"), 5 >> 2);
        Module_20654F local_027900310037 = this;
        local_02790038.member_0561 = new NumberSetting<Float>(DrawMode.$("Ejkrjs"), Float.valueOf(6.0f), Float.valueOf(0.0f), Float.valueOf(19.0f));
        Module_20654F local_027900310038 = this;
        local_02790038.C_0234 = new BooleanSetting(Version.$(",\f\b.\b"), DrawMode.$("Cki#s$cmtghjiadp'ma$okk`nj`$sksaj"), (4 ^ 5) != 0);
        Module_20654F local_027900310039 = this;
        local_02790038.e = new NumberSetting<Integer>(Version.$("9\t"), DrawMode.$("Jrieau$hb'phpbit$slfp'irws$ea'mi$njqaiphv~"), 4 ^ 5, 3 >> 2, 36);
        Module_20654F local_027900320030 = this;
        local_02790038.C_03CE = new BooleanSetting(Version.$(",\f\b="), (3 ^ 3) != 0);
        Module_20654F local_027900320031 = this;
        local_02790038.C_028F = new BooleanSetting(DrawMode.$("KaslfhDv~wsek"), 5 >> 2);
        Module_20654F local_027900320032 = this;
        local_02790038.member_03DB = new BooleanSetting(Version.$(",\f\b.\b"), DrawMode.$("Cki#s$cmtghjiadp'ma$okk`nj`$sksaj"), 3 >> 2);
        Module_20654F local_027900320033 = this;
        local_02790038.Rusherhack$144 = new BooleanSetting(Version.$(",\r\b\n\n"), 5 >> 3);
        Module_20654F local_027900320034 = this;
        local_02790038.member_02E2 = new BooleanSetting(DrawMode.$("Ak}svf"), (3 & 4) != 0);
        Module_20654F local_027900320035 = this;
        local_02790038.member_00E0 = new BooleanSetting(Version.$("<\n\f\f"), DrawMode.$("Kk`$plbj'ekh'ak}svfw'mi$njqaiphv~$uqi$kkp"), (2 & 5) != 0);
        Module_20654F local_027900320036 = this;
        local_02790038.Rusherhack$134 = new NumberSetting<Integer>(Version.$("9\t"), 5, 4 ^ 5, 99);
        Module_20654F local_027900320037 = this;
        local_02790038.member_047D = new BooleanSetting(DrawMode.$("Amuapkuot"), Version.$("4MXX\rX"), (3 ^ 3) != 0);
        Module_20654F local_027900320038 = this;
        local_02790038.field_0418 = new NumberSetting<Integer>(DrawMode.$("Sluatlhhc"), 3 >> 2, 5 >> 3, 64);
        Module_20654F local_027900320039 = this;
        local_02790038.C_0584 = new BooleanSetting(Version.$("!!"), 3 >> 2);
        Module_20654F local_027900330030 = this;
        local_02790038.field_0463 = new NumberSetting<Integer>(DrawMode.$("Kaqak"), Version.$("4MX\n\nXX\r\b"), -128, 2 & 5, 320);
        Module_20654F local_027900330031 = this;
        local_02790038.Rusherhack$98 = new BooleanSetting(DrawMode.$("Danhnj`"), (3 & 4) != 0);
        Module_20654F local_027900330032 = this;
        local_02790038.C_043F = new NumberSetting<Integer>(Version.$("!"), DrawMode.$("Hhc'soai$`knj`$ffhrb$qekqb"), 320, 320, 1000);
        Module_20654F local_027900330033 = this;
        boolean bl2 = 2 ^ 3;
        bl2 = 3 ^ 3;
        ((Module_20654F)((Object)C_0207.C_03EC((3 ^ 3) != 0, (3 & 4) != 0))).Rusherhack$123 = C_0207.Module_2F0796((3 ^ 3) != 0);
        Module_20654F local_027900330034 = this;
        ((Module_20654F)((Object)C_0207.C_016B((3 ^ 3) != 0))).CommandImpl9 = new BooleanSetting(DrawMode.$("Bjbinat"), (3 ^ 3) != 0);
        Module_20654F local_027900330035 = this;
        ((Module_20654F)((Object)C_0207.member_0476((boolean)(3 >> 2)))).Module_5F6448 = new BooleanSetting(Version.$(":\b"), 5 >> 3);
        Module_20654F local_027900330036 = this;
        ((Module_20654F)((Object)C_0207.member_03CC((boolean)bl2, (boolean)bl2, (boolean)bl, (boolean)bl2, (boolean)(5 >> 3)))).NumberSetting$2 = new BooleanSetting(DrawMode.$("Thvsek"), Version.$(")\fM\b\n\bX\bMM\b\n"), 3 >> 2);
        Module_20654F local_027900330037 = this;
        ((Module_20654F)((Object)new C_0573((Module_20654F)this, (String)Version.$((String)"=\n \f"), (String)""))).member_049C = new BooleanSetting(DrawMode.$("PIPJmiadeupt"), 3 >> 2);
        Module_20654F local_027900330038 = this;
        local_02790038.G = new NumberSetting<Float>(Version.$("?\b"), Float.valueOf(6.0f), Float.valueOf(0.0f), Float.valueOf(20.0f));
        Module_20654F local_027900330039 = this;
        local_02790038.Rusherhack$133 = new BooleanSetting(DrawMode.$("Dkhvcmiesat"), 3 >> 2);
        Module_20654F local_027900340030 = this;
        local_02790038.Module_03EAC8 = new NumberSetting<Float>(Version.$("?\b"), Float.valueOf(500.0f), Float.valueOf(0.0f), Float.valueOf(1000.0f));
        Module_20654F local_027900340031 = this;
        local_02790038.Module_45F40C = new SimpleDateFormat(DrawMode.$("~}~}*IJ)c`'lo>ji=wt$f"));
        Module_20654F local_027900340032 = this;
        local_02790038.ConfigManagerImpl = new DecimalFormat(Version.$("NVN"));
        Module_20654F local_027900340033 = local_02790038;
        local_02790038.member_0371 = (double)local_027900340033;
        Module_20654F local_027900340034 = local_02790038;
        local_02790038.keyCodec = (double)local_027900340034;
        Module_20654F local_027900340035 = local_02790038;
        ((Module_20654F)-1.0).TextHudElementImpl16 = (double)local_027900340035;
        Module_20654F local_027900340036 = this;
        ((Module_20654F)-1.0).Rusherhack$128 = local_027900340036;
        RusherhackImpl25 = local_027900340036;
        BooleanSetting booleanSetting = ((Module_20654F)65.0).C_016B;
        Setting[] settingArray = new Setting[2];
        settingArray[2 & 5] = this.member_0561;
        settingArray[4 ^ 5] = this.C_0234;
        Setting.addSubSettings(settingArray);
        BooleanSetting booleanSetting2 = this.C_0234;
        Setting[] settingArray2 = new Setting[5 >> 2];
        settingArray2[3 & 4] = this.e;
        Setting.addSubSettings(settingArray2);
        C_0207 local_02070032 = this.Rusherhack$123;
        Setting[] settingArray3 = new Setting[4];
        settingArray3[5 >> 3] = this.NumberSetting$2;
        settingArray3[4 ^ 5] = this.member_049C;
        settingArray3[2] = this.G;
        settingArray3[3] = this.Rusherhack$133;
        Setting.addSubSettings(settingArray3);
        C_0207 local_02070033 = this.Rusherhack$123;
        BooleanSetting booleanSetting3 = C_0207.Rusherhack$30();
        Setting[] settingArray4 = new Setting[2 ^ 3];
        settingArray4[3 ^ 3] = this.CommandImpl9;
        Setting.addSubSettings(settingArray4);
        C_0207 local_02070034 = this.Rusherhack$123;
        BooleanSetting booleanSetting4 = C_0207.C_0171();
        Setting[] settingArray5 = new Setting[2 ^ 3];
        settingArray5[5 >> 3] = this.Module_5F6448;
        Setting.addSubSettings(settingArray5);
        BooleanSetting booleanSetting5 = this.Rusherhack$133;
        Setting[] settingArray6 = new Setting[5 >> 2];
        settingArray6[3 ^ 3] = this.Module_03EAC8;
        Setting.addSubSettings(settingArray6);
        BooleanSetting booleanSetting6 = this.C_0584;
        Setting[] settingArray7 = new Setting[2];
        settingArray7[3 >> 2] = this.field_0463;
        settingArray7[3 >> 1] = this.Rusherhack$98;
        Setting.addSubSettings(settingArray7);
        BooleanSetting booleanSetting7 = this.Rusherhack$98;
        Setting[] settingArray8 = new Setting[4 ^ 5];
        settingArray8[3 >> 2] = this.C_043F;
        Setting.addSubSettings(settingArray8);
        BooleanSetting booleanSetting8 = this.C_028F;
        Setting[] settingArray9 = new Setting[4 ^ 5];
        settingArray9[2 & 5] = this.member_03DB;
        Setting.addSubSettings(settingArray9);
        int[] nArray = member_01AD005F0030.member_0192();
        BooleanSetting booleanSetting9 = this.member_02E2;
        Setting[] settingArray10 = new Setting[2];
        settingArray10[2 & 5] = this.member_00E0;
        settingArray10[3 & 5] = this.member_047D;
        Setting.addSubSettings(settingArray10);
        BooleanSetting booleanSetting10 = this.member_00E0;
        Setting[] settingArray11 = new Setting[4 ^ 5];
        settingArray11[3 ^ 3] = this.Rusherhack$134;
        Setting.addSubSettings(settingArray11);
        BooleanSetting booleanSetting11 = this.member_047D;
        Setting[] settingArray12 = new Setting[3 >> 1];
        settingArray12[2 & 5] = this.field_0418;
        Setting.addSubSettings(settingArray12);
        BooleanSetting booleanSetting12 = this.ListHudElement$ListItem$4;
        Setting[] settingArray13 = new Setting[2];
        settingArray13[5 >> 3] = this.Rusherhack$17;
        settingArray13[3 >> 1] = this.C_00F5;
        Setting.addSubSettings(settingArray13);
        Setting[] settingArray14 = new Setting[12];
        settingArray14[2 & 5] = this.member_02B2;
        settingArray14[1] = this.ListHudElement$ListItem$4;
        settingArray14[2] = this.C;
        settingArray14[3] = this.C_038C;
        settingArray14[4] = this.member_0428;
        settingArray14[5] = this.C_016B;
        settingArray14[6] = this.C_03CE;
        settingArray14[7] = this.C_028F;
        settingArray14[8] = this.Rusherhack$144;
        settingArray14[9] = this.C_0584;
        settingArray14[10] = this.member_02E2;
        settingArray14[11] = this.Rusherhack$123;
        Module.registerSettings(settingArray14);
        Module_20654F local_027900340037 = this;
        IEventBus iEventBus = RusherHackAPI.getEventBus();
        IEventBus.subscribe(new Rusherhack$138(this));
    }

    public ModuleCommand Module_646CB5() {
        Module_20654F local_02790032 = this;
        return new method_0521(local_02790032, local_02790032);
    }

    /*
     * Exception decompiling
     */
    @Subscribe(stage=Stage.POST, priority=-900)
    private void Module_8EDE0D(EventUpdate var1) {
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
    private void Rusherhack$42(float var1) {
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
    private void Rusherhack$65(EventLoadWorld object) {
        double d2;
        Module_20654F local_02790032 = object2;
        Object object2 = object;
        object = local_02790032;
        ((Module_20654F)object).TextHudElementImpl16 = d2 = 65.0;
    }

    @Override
    public AbstractCommand createCommand() {
        Module_20654F local_02790032 = this;
        return Module_20654F.Module_646CB5();
    }

    private void C_0492(String object) {
        Object object2;
        Module_20654F local_02790032 = object3;
        Object object3 = object;
        object = local_02790032;
        ((Module_20654F)object).Rusherhack$128 = object2 = object3;
    }

    @Override
    public void onEnable() {
        double d2;
        this.TextHudElementImpl16 = d2 = 65.0;
    }

    @Override
    public String getMetadata() {
        NumberSetting<Float> numberSetting = this.member_0561;
        return String.valueOf(Setting.getValue());
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void Mixin(EventPacket$Receive var1) {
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
    private void member_0216(EventImpl10 var1) {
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

    private static Exception keyCodec(Exception exception) {
        return exception;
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

