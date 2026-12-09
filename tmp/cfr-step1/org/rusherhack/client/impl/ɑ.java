/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 *  net.minecraft.class_1657
 *  net.minecraft.class_2338
 *  net.minecraft.class_3965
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
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.ƭ_0;
import org.rusherhack.client.impl.ʘ;
import org.rusherhack.client.impl.ε_0;
import org.rusherhack.client.τ;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.core.utils.Timer;

public final class ɑ
extends ToggleableModule {
    private final BooleanSetting ȫ;
    private final EnumSetting<ʘ> Ð;
    private class_3965 ք;
    private final BooleanSetting M;
    private final BooleanSetting ɬ;
    private final NumberSetting<Integer> ў;
    private final BooleanSetting Ҫ;
    private final ColorSetting ϧ;
    private final NumberSetting<Float> Ԡ;
    private final BooleanSetting ǹ;
    private final NumberSetting<Float> ԧ;
    private final NumberSetting<Float> ʅ;
    private final BooleanSetting ѝ;
    private final Timer Ǳ;
    private List<class_2338> ϊ;
    private final BooleanSetting Ȧ;
    private class_2338 ѓ;
    private final NumberSetting<Float> т;
    private final BooleanSetting X;
    private final BooleanSetting Ȭ;
    private final EnumSetting<ε_0> g;
    private int ӌ;
    private final NumberSetting<Float> þ;
    private static final Map e = new HashMap(13);

    /*
     * Exception decompiling
     */
    @Subscribe
    public void Ȣ(EventUpdate var1) {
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
    private void ζ(EventRender3D var1) {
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

    public ɑ() {
        ɑ ɑ4 = this;
        ɑ4 = ɑ4;
        ɑ4 = ɑ2;
        super(τ.ˤ("}rYxstYqPo"), τ.ˤ("thArX|AtV|YqL=EqT~PnYrVvF=\\suZqPn"), ModuleCategory.COMBAT);
        ɑ ɑ5 = this;
        ɑ2.Ð = new EnumSetting<ʘ>(τ.ˤ("xrQx"), ʘ.ACTIVE);
        ɑ ɑ6 = this;
        ɑ5.X = new BooleanSetting(τ.ˤ("NX|Gi"), τ.ˤ("zsYd{\\qY=]rYxF=[xTomY|LxGn"), (2 & 5) != 0);
        ɑ ɑ7 = this;
        ɑ2.т = new NumberSetting<Float>(τ.ˤ("qtFiTsVx"), Float.valueOf(5.0f), Float.valueOf(1.0f), Float.valueOf(6.0f));
        ɑ ɑ8 = this;
        ɑ2.ɬ = new BooleanSetting(τ.ˤ("J]tYx|yYx"), τ.ˤ("R[qL=StYquZqPnj]tYxdZh|Gx[:A=XrCt[z"), (3 & 5) != 0);
        ɑ ɑ9 = this;
        ɑ2.ǹ = new BooleanSetting(τ.ˤ("YZhWqPn"), τ.ˤ("[\\qY=Qr@YxuZqPn"), (3 & 4) != 0);
        ɑ ɑ10 = this;
        ɑ2.ʅ = new NumberSetting<Float>(τ.ˤ("NT{POTsRx"), τ.ˤ("xt[tXhX=QtFiTsVxiZ=A|GzPiuZqPn"), Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(3.0f));
        ɑ ɑ11 = this;
        ɑ2.Ԡ = new NumberSetting<Float>(τ.ˤ("OTsRx"), Float.valueOf(4.5f), Float.valueOf(1.0f), Float.valueOf(6.0f));
        ɑ ɑ12 = this;
        ɑ2.ԧ = new NumberSetting<Float>(τ.ˤ("JTqYOTsRx"), Float.valueOf(3.0f), Float.valueOf(1.0f), Float.valueOf(6.0f));
        ɑ ɑ13 = this;
        ɑ2.ў = new NumberSetting<Integer>(τ.ˤ("YPqTd"), 5 >> 3, 5 >> 3, 20);
        ɑ ɑ14 = this;
        ɑ2.ȫ = new BooleanSetting(τ.ˤ("NAo\\~AY\\o"), (2 ^ 3) != 0);
        ɑ ɑ15 = this;
        ɑ2.ѝ = new BooleanSetting(τ.ˤ("grA|Ax"), (2 ^ 3) != 0);
        ɑ ɑ16 = this;
        ((ɑ)((Object)new NumberSetting<Float>((String)τ.ˤ((String)"NExPy"), Float.valueOf((float)180.0f), Float.valueOf((float)20.0f), Float.valueOf((float)180.0f)))).þ = NumberSetting.incremental(1.0);
        ɑ ɑ17 = this;
        ɑ2.g = new EnumSetting<ε_0>(τ.ˤ("atXt[z"), τ.ˤ("grA|AtZsi\\p\\sR=XxAuZyhFxQ=SrG=EqT~PpPsAn"), ε_0.VANILLA);
        ɑ ɑ18 = this;
        ɑ2.M = new BooleanSetting(τ.ˤ("fjTm"), τ.ˤ("\\@iZpTi\\~TqYdnB|EniZ=ZFtQtTs"), 5 >> 2);
        ɑ ɑ19 = this;
        ɑ2.Ȧ = new BooleanSetting(τ.ˤ("ftYx[i"), τ.ˤ("NB|E=FxGkPon\\yP=ZsYd"), 5 >> 2);
        ɑ ɑ20 = this;
        boolean bl = 3 >> 1;
        ((ɑ)((Object)new BooleanSetting((String)τ.ˤ((String)"gxAhGs"), (String)τ.ˤ((String)"OPi@o[niZ=AuP=EoPk\\r@ntAxX=Lr@=BxGxuZqQt[z"), (Boolean)Boolean.valueOf((boolean)bl)))).Ҫ = BooleanSetting.setVisibility(() -> {
            int[] nArray = ƭ_0.ƒ();
            BooleanSetting booleanSetting = this.Ȧ;
            Boolean bl = (Boolean)Setting.getValue();
            if (!Boolean.booleanValue()) {
                return 3 >> 1;
            }
            return false;
        });
        ɑ ɑ23 = this;
        ɑ23 = ɑ23;
        ɑ23 = this;
        ɑ23.Ȭ = new BooleanSetting(τ.ˤ("gx[yPo"), (3 & 5) != 0);
        ɑ ɑ24 = this;
        int n = 50;
        ((ɑ)((Object)new ColorSetting((String)τ.ˤ((String)"^ZqZo"), (Color)ColorUtils.transparency((Color)Color.CYAN, (int)n)))).ϧ = ColorSetting.setThemeSync((2 ^ 3) != 0);
        ɑ ɑ25 = this;
        ɑ23.Ǳ = new Timer();
        ɑ ɑ26 = this;
        ArrayList<class_2338> arrayList = new ArrayList<class_2338>();
        ɑ24.ϊ = arrayList;
        ɑ ɑ27 = ɑ21;
        ((ɑ)-1).ӌ = (int)ɑ27;
        BooleanSetting booleanSetting = ɑ21.X;
        Setting[] settingArray = new Setting[3 >> 1];
        settingArray[3 ^ 3] = this.т;
        Setting.addSubSettings(settingArray);
        BooleanSetting booleanSetting2 = this.ѝ;
        Setting[] settingArray2 = new Setting[2];
        settingArray2[3 & 4] = this.þ;
        settingArray2[4 ^ 5] = this.g;
        Setting.addSubSettings(settingArray2);
        BooleanSetting booleanSetting3 = this.M;
        Setting[] settingArray3 = new Setting[2];
        settingArray3[3 ^ 3] = this.Ȧ;
        settingArray3[3 & 5] = this.Ҫ;
        Setting.addSubSettings(settingArray3);
        BooleanSetting booleanSetting4 = this.Ȭ;
        Setting[] settingArray4 = new Setting[4 ^ 5];
        settingArray4[3 >> 2] = this.ϧ;
        Setting.addSubSettings(settingArray4);
        ɑ ɑ28 = this;
        Setting[] settingArray5 = new Setting[12];
        settingArray5[3 ^ 3] = this.Ð;
        settingArray5[2 ^ 3] = this.X;
        settingArray5[2] = this.ɬ;
        settingArray5[3] = this.ǹ;
        settingArray5[4] = this.ʅ;
        settingArray5[5] = this.Ԡ;
        settingArray5[6] = this.ў;
        settingArray5[7] = this.ԧ;
        settingArray5[8] = this.ȫ;
        settingArray5[9] = this.ѝ;
        settingArray5[10] = this.M;
        settingArray5[11] = this.Ȭ;
        Module.registerSettings(settingArray5);
    }

    @Override
    public void onEnable() {
        ɑ ɑ2 = this;
        ɑ ɑ3 = ɑ2;
        List.clear();
        List<class_2338> list = this.ϊ;
        ((ɑ)null).ѓ = list;
        ɑ ɑ4 = ɑ2;
        ((ɑ)-1).ӌ = (int)ɑ4;
    }

    /*
     * Exception decompiling
     */
    private void ź(class_3965 var1, int var2) {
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
    private void ҙ(EventPlayerUpdate var1) {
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
    private List<class_2338> Ԝ() {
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
    public void Ѷ(class_1657 var1, List<class_2338> var2) {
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
        EnumSetting<ʘ> enumSetting = this.Ð;
        return EnumSetting.getDisplayValue();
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

