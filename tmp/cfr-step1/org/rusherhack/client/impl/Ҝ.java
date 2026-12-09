/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 *  net.minecraft.class_1657
 *  net.minecraft.class_2338
 *  net.minecraft.class_3965
 *  org.jetbrains.annotations.Nullable
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_151;
import net.minecraft.class_1657;
import net.minecraft.class_2338;
import net.minecraft.class_3965;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.impl.Ú;
import org.rusherhack.client.impl.ƭ_0;
import org.rusherhack.client.impl.Г;
import org.rusherhack.client.impl.й_0;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.core.utils.Timer;

public final class Ҝ
extends ToggleableModule {
    private final NumberSetting<Integer> ҕ;
    private final EnumSetting<й_0> Ő;
    private final BooleanSetting ʠ;
    private final BooleanSetting Ն;
    private final BooleanSetting ӣ;
    private final BooleanSetting ɲ;
    private int Ū;
    private final BooleanSetting Ԏ;
    private class_3965 ε;
    private final EnumSetting<Ú> Z;
    private final ColorSetting Ց;
    private final NumberSetting<Float> ʆ;
    private class_2338 Ĺ;
    private final BooleanSetting Е;
    private final BooleanSetting Λ;
    private List<class_2338> ƅ;
    private final NumberSetting<Float> ե;
    private final BooleanSetting Ǐ;
    private final EnumSetting<Г> Җ;
    private final NumberSetting<Integer> Ϧ;
    private final NumberSetting<Float> ʍ;
    private final Timer ą;
    private static final Map e = new HashMap(13);

    @Override
    public String getMetadata() {
        EnumSetting<Ú> enumSetting = this.Z;
        return EnumSetting.getDisplayValue();
    }

    /*
     * Exception decompiling
     */
    private void Ȁ(class_3965 var1, int var2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl137 : CHECKCAST - null : trying to set 7 previously set to 9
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
    @Nullable
    private class_1657 Ċ() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl33 : ALOAD_3 - null : trying to set 9 previously set to 5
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
    private List<class_2338> а() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl63 : INVOKESTATIC - null : trying to set 14 previously set to 10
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
    private void ù(EventUpdate var1) {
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
    private void θ(EventRender3D var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl46 : INVOKESTATIC - null : trying to set 12 previously set to 7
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

    public Ҝ() {
        Ҝ ҝ3 = this;
        ҝ3 = ҝ3;
        super(CommandProcessingSink.$("0<&&,"), PlayerInput.$("4HR\\T\\Q\fQ^NUJ_"), ModuleCategory.COMBAT);
        Ҝ ҝ4 = this;
        ҝ2.Z = new EnumSetting<Ú>(CommandProcessingSink.$("-"), Ú.ACTIVE);
        Ҝ ҝ5 = this;
        ҝ4.Җ = new EnumSetting<Г>(PlayerInput.$("!\\ZI"), Г.HOLES);
        Ҝ ҝ6 = this;
        ((Ҝ)((Object)new NumberSetting<Float>((String)CommandProcessingSink.$((String)"&,\r:(*"), Float.valueOf((float)2.5f), Float.valueOf((float)1.0f), Float.valueOf((float)6.0f)))).ʆ = NumberSetting.setVisibility(() -> {
            EnumSetting<Г> enumSetting = this.Җ;
            if (Setting.getValue() == Г.HOLES) {
                return 5 >> 2;
            }
            return false;
        });
        Ҝ ҝ7 = this;
        boolean bl = 3 >> 1;
        Ҝ ҝ9 = this;
        ҝ9 = ҝ9;
        ((Ҝ)((Object)new BooleanSetting((String)PlayerInput.$((String)"tSOrS=RX"), (Boolean)Boolean.valueOf((boolean)bl)))).ɲ = BooleanSetting.setVisibility(() -> {
            EnumSetting<Г> enumSetting = this.Җ;
            if (Setting.getValue() == Г.HOLES) {
                return (3 & 5) != 0;
            }
            return false;
        });
        Ҝ ҝ10 = this;
        int n2 = 3 >> 1;
        n2 = 3 & 5;
        Ҝ ҝ12 = this;
        ҝ12 = ҝ12;
        ((Ҝ)((Object)new NumberSetting<Integer>((String)CommandProcessingSink.$((String)" !"), Integer.valueOf((int)n), Integer.valueOf((int)n2), Integer.valueOf((int)3)))).ҕ = NumberSetting.setVisibility(() -> {
            EnumSetting<Г> enumSetting = this.Җ;
            if (Setting.getValue() != Г.HOLES) {
                return (2 ^ 3) != 0;
            }
            return false;
        });
        Ҝ ҝ16 = this;
        ҝ16 = ҝ16;
        ҝ16 = ҝ13;
        ҝ16 = this;
        ҝ16.ե = new NumberSetting<Float>(PlayerInput.$("oSX"), Float.valueOf(4.5f), Float.valueOf(1.0f), Float.valueOf(6.0f));
        Ҝ ҝ17 = this;
        ҝ13.Ϧ = new NumberSetting<Integer>(CommandProcessingSink.$("5,(\b"), 3 ^ 3, 2 & 5, 20);
        Ҝ ҝ18 = this;
        ҝ17.Е = new BooleanSetting(PlayerInput.$("nO^yO"), 5 >> 2);
        Ҝ ҝ19 = this;
        ҝ13.Ն = new BooleanSetting(CommandProcessingSink.$("0;*"), 5 >> 3);
        Ҝ ҝ20 = this;
        ҝ13.ӣ = new BooleanSetting(PlayerInput.$("'R\\X"), (4 ^ 5) != 0);
        Ҝ ҝ21 = this;
        ((Ҝ)((Object)new NumberSetting<Float>((String)CommandProcessingSink.$((String)"\"9,"), Float.valueOf((float)180.0f), Float.valueOf((float)20.0f), Float.valueOf((float)180.0f)))).ʍ = NumberSetting.incremental(1.0);
        Ҝ ҝ22 = this;
        ҝ13.Ő = new EnumSetting<й_0>(PlayerInput.$("!TTZ"), CommandProcessingSink.$("==&i  .Q$=&i:-Q/;Q9(,,="), й_0.VANILLA);
        Ҝ ҝ23 = this;
        ҝ13.ʠ = new BooleanSetting(PlayerInput.$("&JM"), CommandProcessingSink.$("0<&( (%\bi>9i&Q&:-("), 3 >> 1);
        Ҝ ҝ24 = this;
        ҝ13.Ԏ = new BooleanSetting(PlayerInput.$("&TXI"), CommandProcessingSink.$("\">9Q:;,i ,Q&%\b"), (3 & 5) != 0);
        Ҝ ҝ25 = this;
        boolean bl2 = 5 >> 2;
        ((Ҝ)((Object)new BooleanSetting((String)PlayerInput.$((String)"'XHS"), (String)CommandProcessingSink.$((String)"#,<'i&Q=,Q9, <i=$Q0<Q>;i&-'"), (Boolean)Boolean.valueOf((boolean)bl2)))).Ǐ = BooleanSetting.setVisibility(() -> {
            int[] nArray = ƭ_0.ƒ();
            BooleanSetting booleanSetting = this.Ԏ;
            Boolean bl = (Boolean)Setting.getValue();
            if (!Boolean.booleanValue()) {
                return (3 & 5) != 0;
            }
            return false;
        });
        Ҝ ҝ28 = this;
        ҝ28 = ҝ28;
        ҝ28 = this;
        ҝ28.Λ = new BooleanSetting(PlayerInput.$("'XYO"), 3 >> 1);
        Ҝ ҝ29 = this;
        int n3 = 50;
        ((Ҝ)((Object)new ColorSetting((String)CommandProcessingSink.$((String)"2&&"), (Color)ColorUtils.transparency((Color)Color.CYAN, (int)n3)))).Ց = ColorSetting.setThemeSync(5 >> 2);
        Ҝ ҝ30 = this;
        ҝ28.ą = new Timer();
        Ҝ ҝ31 = this;
        ArrayList<class_2338> arrayList = new ArrayList<class_2338>();
        ҝ29.ƅ = arrayList;
        Ҝ ҝ32 = ҝ26;
        ((Ҝ)-1).Ū = (int)ҝ32;
        BooleanSetting booleanSetting = ҝ26.ʠ;
        Setting[] settingArray = new Setting[2];
        settingArray[3 & 4] = this.Ԏ;
        settingArray[3 >> 1] = this.Ǐ;
        Setting.addSubSettings(settingArray);
        BooleanSetting booleanSetting2 = this.ӣ;
        Setting[] settingArray2 = new Setting[2];
        settingArray2[3 ^ 3] = this.ʍ;
        settingArray2[3 >> 1] = this.Ő;
        Setting.addSubSettings(settingArray2);
        BooleanSetting booleanSetting3 = this.Λ;
        Setting[] settingArray3 = new Setting[5 >> 2];
        settingArray3[5 >> 3] = this.Ց;
        Setting.addSubSettings(settingArray3);
        Ҝ ҝ33 = this;
        Setting[] settingArray4 = new Setting[12];
        settingArray4[5 >> 3] = this.Z;
        settingArray4[4 ^ 5] = this.Җ;
        settingArray4[2] = this.ʆ;
        settingArray4[3] = this.ɲ;
        settingArray4[4] = this.ҕ;
        settingArray4[5] = this.ե;
        settingArray4[6] = this.Ϧ;
        settingArray4[7] = this.Е;
        settingArray4[8] = this.Ն;
        settingArray4[9] = this.ӣ;
        settingArray4[10] = this.ʠ;
        settingArray4[11] = this.Λ;
        Module.registerSettings(settingArray4);
    }

    /*
     * Exception decompiling
     */
    @Subscribe(stage=Stage.POST)
    private void ա(EventPlayerUpdate var1) {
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
        Ҝ ҝ2 = this;
        Ҝ ҝ3 = ҝ2;
        List.clear();
        List<class_2338> list = this.ƅ;
        ((Ҝ)null).Ĺ = list;
        Ҝ ҝ4 = ҝ2;
        ((Ҝ)-1).Ū = (int)ҝ4;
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

