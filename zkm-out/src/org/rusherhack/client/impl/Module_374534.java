/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.protocol.game.ServerboundSignUpdatePacket
 *  net.minecraft.util.Tuple
 */
package org.rusherhack.client.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.network.protocol.game.ServerboundSignUpdatePacket;
import net.minecraft.util.Tuple;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.client.screen.EventScreen$Initialize;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.client.impl.RusherhackImpl33;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;

public final class Module_374534
extends ToggleableModule {
    private long Module_B6AF48;
    private final BooleanSetting C_03DF;
    private final BooleanSetting enemyCommand;
    private final StringSetting CommandImpl15;
    private final List<Tuple<ServerboundSignUpdatePacket, Long>> Module_76BBAF;
    private final BooleanSetting Module_7A6F06;
    private final BooleanSetting member_01E4;
    private final StringSetting RusherhackImpl21;
    private final StringSetting ArgImpl;
    private final BooleanSetting BlockListSetting$4;
    private final StringSetting Rusherhack$123;
    private final BooleanSetting C_03E7;
    private final StringSetting ColorSetting$8;
    private final NumberSetting<Integer> field_048C;
    private static final Map e = new HashMap(13);

    /*
     * Exception decompiling
     */
    private long member_0522(String[] var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl79 : ILOAD - null : trying to set 7 previously set to 6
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
    private void oeaCommand(EventUpdate var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl44 : ALOAD_0 - null : trying to set 13 previously set to 4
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
    private void member_04AD(EventScreen$Initialize var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl113 : RETURN - null : trying to set 13 previously set to 14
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

    public Module_374534() {
        long l;
        Module_374534 local_00F80032 = this;
        Module_374534 local_00F80033 = local_00F80032;
        Module_374534 local_00F80034 = local_00F80032;
        Module_374534 local_00F80035 = local_00F80032;
        Module_374534 local_00F80036 = local_00F80032;
        Module_374534 local_00F80037 = local_00F80032;
        super(Scrollbar.$("y6H<]U)R"), PlayerMessage.$("%.\f(( (/a.H2&2"), ModuleCategory.MISC);
        Module_374534 local_00F80038 = this;
        local_00F80032.enemyCommand = new BooleanSetting(Scrollbar.$("\rS\"BlockListSetting$4<Y*o'[ O"), 5 >> 2);
        Module_374534 local_00F80039 = this;
        local_00F80038.member_01E4 = new BooleanSetting(PlayerMessage.$(")4.;(/"), 5 >> 3);
        Module_374534 local_00F800310030 = this;
        ((Module_374534)((Object)new StringSetting((String)Scrollbar.$((String)"p'R+\r"), (String)PlayerMessage.$((String)"\n4a4)\r3  *")))).CommandImpl15 = StringSetting.setNameVisible((3 ^ 3) != 0);
        Module_374534 local_00F800310031 = this;
        ((Module_374534)((Object)new StringSetting((String)Scrollbar.$((String)"p'R+"), (String)PlayerMessage.$((String)".\f a\t5")))).ColorSetting$8 = StringSetting.setNameVisible(5 >> 3);
        Module_374534 local_00F800310032 = this;
        ((Module_374534)((Object)new StringSetting((String)Scrollbar.$((String)"p'R+"), (String)PlayerMessage.$((String)"4)\r3  *F.&")))).RusherhackImpl21 = StringSetting.setNameVisible(5 >> 3);
        Module_374534 local_00F800310033 = this;
        ((Module_374534)((Object)new StringSetting((String)Scrollbar.$((String)"p'R+\b"), (String)PlayerMessage.$((String)"\n4a4)\r3  *")))).ArgImpl = StringSetting.setNameVisible((3 & 4) != 0);
        Module_374534 local_00F800310034 = this;
        ((Module_374534)((Object)new BooleanSetting((String)Scrollbar.$((String)"I:BlockListSetting$4L*]:Y"), (Boolean)Boolean.valueOf((2 & 5) != 0)))).C_03DF = BooleanSetting.setVisibility(() -> {
            int n = RusherhackImpl33.ColorSetting$5();
            BooleanSetting booleanSetting = this.BlockListSetting$4;
            Boolean bl = (Boolean)Setting.getValue();
            if (!Boolean.booleanValue()) {
                return (4 ^ 5) != 0;
            }
            return false;
        });
        Module_374534 local_00F800310035 = this;
        Module_374534 local_00F800310036 = local_00F800310035;
        Module_374534 local_00F800310037 = local_00F800310035;
        Module_374534 local_00F800310038 = local_00F800310035;
        Module_374534 local_00F800310039 = this;
        local_00F800310039.BlockListSetting$4 = new BooleanSetting(PlayerMessage.$(" 5.$"), 3 >> 2);
        Module_374534 local_00F800320030 = this;
        local_00F800310035.C_03E7 = new BooleanSetting(Scrollbar.$("\n]:YL>Y X"), (4 ^ 5) != 0);
        Module_374534 local_00F800320031 = this;
        int n = 3 & 5;
        ((Module_374534)((Object)NumberSetting.clampMin())).field_048C = NumberSetting.clampMax();
        Module_374534 local_00F800320032 = this;
        ((Module_374534)((Object)new StringSetting((String)Scrollbar.$((String)"\bS<Q/H"), (String)PlayerMessage.$((String)"%\fE%\fl88")))).Rusherhack$123 = StringSetting.setNameVisible((3 & 4) != 0);
        Module_374534 local_00F800320033 = this;
        ((Module_374534)((Object)new NumberSetting<Integer>((String)PlayerMessage.$((String)"$($"), Integer.valueOf((int)4), Integer.valueOf((int)n), Integer.valueOf((int)4)))).Module_7A6F06 = new BooleanSetting(Scrollbar.$("H<U-H"), (2 ^ 3) != 0);
        local_00F800320030.Module_B6AF48 = l = System.currentTimeMillis();
        Module_374534 local_00F800320034 = this;
        local_00F800310035.Module_76BBAF = new ArrayList<Tuple<ServerboundSignUpdatePacket, Long>>();
        BooleanSetting booleanSetting = local_00F800310035.member_01E4;
        Setting[] settingArray = new Setting[6];
        settingArray[3 & 4] = this.CommandImpl15;
        settingArray[3 >> 1] = this.ColorSetting$8;
        settingArray[2] = this.RusherhackImpl21;
        settingArray[3] = this.ArgImpl;
        settingArray[4] = this.C_03DF;
        settingArray[5] = this.BlockListSetting$4;
        Setting.addSubSettings(settingArray);
        BooleanSetting booleanSetting2 = this.C_03E7;
        Setting[] settingArray2 = new Setting[2];
        settingArray2[3 ^ 3] = this.field_048C;
        settingArray2[3 & 5] = this.Rusherhack$123;
        Setting.addSubSettings(settingArray2);
        Module_374534 local_00F800320035 = this;
        Setting[] settingArray3 = new Setting[4];
        settingArray3[3 ^ 3] = this.enemyCommand;
        settingArray3[5 >> 2] = this.member_01E4;
        settingArray3[2] = this.C_03E7;
        settingArray3[3] = this.Module_7A6F06;
        Module.registerSettings(settingArray3);
    }

    private static /* synthetic */ boolean lambda$sendPacket$1(ServerboundSignUpdatePacket class_28772, Tuple class_35452) {
        ServerboundSignUpdatePacket class_28773 = class_28772;
        class_28772 = class_35452;
        class_35452 = class_28773;
        ServerboundSignUpdatePacket class_28774 = class_28772;
        return ((ServerboundSignUpdatePacket)Tuple.getA()).equals(class_35452);
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void C_00F5(EventPacket$Send var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl80 : ALOAD - null : trying to set 15 previously set to 8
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

    private static /* synthetic */ boolean lambda$wrap$0(ServerboundSignUpdatePacket class_28772, Object object) {
        return Module_374534.lambda$sendPacket$1(class_28772, (Tuple)object);
    }
}

