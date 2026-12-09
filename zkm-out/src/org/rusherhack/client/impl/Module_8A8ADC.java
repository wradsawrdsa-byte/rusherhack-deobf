/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.IdentifierException
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.client.KeyMapping
 *  net.minecraft.client.multiplayer.ClientLevel
 */
package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.world.entity.Entity;
import net.minecraft.IdentifierException;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.multiplayer.ClientLevel;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.DrawMode;
import org.rusherhack.client.impl.Rusherhack$73;
import org.rusherhack.client.impl.EventImpl3;
import org.rusherhack.client.impl.C_0207;
import org.rusherhack.client.impl.member_03DF005F0030;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;

public final class Module_8A8ADC
extends ToggleableModule {
    private Entity C_02B3;
    private final BooleanSetting RusherhackImpl21;
    private final EnumSetting<member_03DF005F0030> GoalBlock;
    private final BooleanSetting Module_AB1B82;
    private final BooleanSetting C_0449;
    private final BooleanSetting member_04A3;
    private BlockPos PopupWindow$6;
    private final BooleanSetting C_0221;
    private final BooleanSetting BooleanSetting$2;
    private final C_0207 oeaCommand;
    private final BooleanSetting Module_BC2B4C;
    private static final Map e = new HashMap(13);

    /*
     * Exception decompiling
     */
    @Subscribe
    private void ArgImpl7(EventUpdate var1) {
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
        KeyMapping class_3042 = Globals.mc.options.keyAttack;
        KeyMapping.setDown((3 & 4) != 0);
        Object var7_1 = null;
        this.PopupWindow$6 = var7_1;
    }

    /*
     * Exception decompiling
     */
    private boolean C_03BB(BlockPos var1) {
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
        this.PopupWindow$6 = var7_1;
    }

    private static /* synthetic */ double lambda$onUpdate$7(BlockPos class_23382, ItemStack class_17992) {
        BlockPos class_23383 = class_23382;
        class_23382 = class_17992;
        class_17992 = class_23383;
        EventImpl3 Module_82CD12 = EventImpl3.ConfigManagerImpl;
        BlockPos class_23384 = class_23382;
        BlockState class_26802 = ClientLevel.getBlockState((BlockPos)((BlockPos)class_17992));
        return EventImpl3.Rusherhack$3((ItemStack)Globals.mc.level, class_26802);
    }

    public Module_8A8ADC() {
        super(DrawMode.$("ErphInjb"), Rusherhack$73.Module_2F0796("2#(:&#.4&;+.g:.9\"$"), ModuleCategory.PLAYER);
        C_0207 local_02070032;
        Module_8A8ADC local_02760032 = this;
        this.GoalBlock = new EnumSetting<member_03DF005F0030>(DrawMode.$("Ih`b"), member_03DF005F0030.CONTINUOUS);
        Module_8A8ADC local_02760033 = this;
        ((Module_8A8ADC)((Object)new BooleanSetting((String)Rusherhack$73.Module_2F0796((String)"(42$\"3"), (Boolean)Boolean.valueOf((boolean)(3 >> 2))))).C_0449 = BooleanSetting.setVisibility(() -> {
            EnumSetting<member_03DF005F0030> enumSetting = this.GoalBlock;
            if (Setting.getValue() == member_03DF005F0030.CONTINUOUS) {
                return (4 ^ 5) != 0;
            }
            return false;
        });
        Module_8A8ADC local_02760034 = this;
        boolean bl = 3 >> 1;
        Module_8A8ADC local_02760036 = this;
        local_02760036 = local_02760036;
        ((Module_8A8ADC)((Object)new BooleanSetting((String)DrawMode.$((String)"SlukrcoAipnpnat"), (Boolean)Boolean.valueOf((boolean)bl)))).RusherhackImpl21 = BooleanSetting.setVisibility(() -> {
            EnumSetting<member_03DF005F0030> enumSetting = this.GoalBlock;
            if (Setting.getValue() == member_03DF005F0030.CONTINUOUS) {
                return (4 ^ 5) != 0;
            }
            return false;
        });
        Module_8A8ADC local_02760037 = this;
        C_0207 local_02070032_2 = local_02070032;
        local_02070032 = new C_0207();
        boolean bl3 = 3 >> 1;
        bl3 = 4 ^ 5;
        Module_8A8ADC local_02760039 = this;
        local_02760039 = local_02760039;
        ((Module_8A8ADC)((Object)C_0207.member_03CC((boolean)bl2, (3 ^ 3) != 0, (boolean)bl2, (boolean)bl3, (boolean)bl3))).oeaCommand = C_0207.member_01E7(() -> {
            EnumSetting<member_03DF005F0030> enumSetting = this.GoalBlock;
            if (Setting.getValue() == member_03DF005F0030.FEET) {
                return (3 & 5) != 0;
            }
            return false;
        });
        Module_8A8ADC local_027600310030 = this;
        boolean bl4 = 2 ^ 3;
        Module_8A8ADC local_027600310032 = this;
        local_027600310032 = local_027600310032;
        ((Module_8A8ADC)((Object)new BooleanSetting((String)Rusherhack$73.Module_2F0796((String)"26\".%\".4,6?2"), (Boolean)Boolean.valueOf((boolean)bl4)))).C_0221 = BooleanSetting.setVisibility(() -> {
            EnumSetting<member_03DF005F0030> enumSetting = this.GoalBlock;
            if (Setting.getValue() == member_03DF005F0030.FEET) {
                return 3 >> 1;
            }
            return false;
        });
        Module_8A8ADC local_027600310033 = this;
        this.Module_BC2B4C = new BooleanSetting(DrawMode.$("Wpmsgo"), 3 >> 1);
        Module_8A8ADC local_027600310034 = this;
        ((Module_8A8ADC)((Object)new BooleanSetting((String)Rusherhack$73.Module_2F0796((String)"3%.43.%"), (Boolean)Boolean.valueOf((boolean)(3 >> 2))))).Module_AB1B82 = BooleanSetting.setVisibility(() -> {
            EnumSetting<member_03DF005F0030> enumSetting = this.GoalBlock;
            if (Setting.getValue() == member_03DF005F0030.FEET) {
                return (4 ^ 5) != 0;
            }
            return false;
        });
        Module_8A8ADC local_027600310037 = this;
        local_027600310037 = this;
        local_027600310037 = local_027600310037;
        ((Module_8A8ADC)((Object)new BooleanSetting((String)DrawMode.$((String)"Vf}svfgb"), (Boolean)Boolean.valueOf((3 & 4) != 0)))).BooleanSetting$2 = BooleanSetting.setVisibility(() -> {
            EnumSetting<member_03DF005F0030> enumSetting = this.GoalBlock;
            if (Setting.getValue() == member_03DF005F0030.FEET) {
                return 5 >> 2;
            }
            return false;
        });
        Module_8A8ADC local_027600310038 = this;
        boolean bl5 = 5 >> 2;
        Module_8A8ADC local_027600320030 = this;
        local_027600320030 = local_027600320030;
        ((Module_8A8ADC)((Object)new BooleanSetting((String)Rusherhack$73.Module_2F0796((String)"83632"), (Boolean)Boolean.valueOf((boolean)bl5)))).member_04A3 = BooleanSetting.setVisibility(() -> {
            EnumSetting<member_03DF005F0030> enumSetting = this.GoalBlock;
            if (Setting.getValue() == member_03DF005F0030.FEET) {
                return (4 ^ 5) != 0;
            }
            return false;
        });
        BooleanSetting booleanSetting = this.C_0221;
        Setting[] settingArray = new Setting[4 ^ 5];
        settingArray[5 >> 3] = this.Module_BC2B4C;
        Setting.addSubSettings(settingArray);
        Module_8A8ADC local_027600320031 = this;
        Setting[] settingArray2 = new Setting[8];
        settingArray2[3 ^ 3] = this.GoalBlock;
        settingArray2[3 & 5] = this.C_0449;
        settingArray2[2] = this.RusherhackImpl21;
        settingArray2[3] = this.oeaCommand;
        settingArray2[4] = this.C_0221;
        settingArray2[5] = this.Module_AB1B82;
        settingArray2[6] = this.BooleanSetting$2;
        settingArray2[7] = this.member_04A3;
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

    private static /* synthetic */ double lambda$wrap$0(BlockPos class_23382, Object object) {
        return Module_8A8ADC.lambda$onUpdate$7(class_23382, (ItemStack)object);
    }
}

