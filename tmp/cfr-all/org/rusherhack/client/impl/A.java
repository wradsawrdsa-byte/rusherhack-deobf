/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 *  net.minecraft.class_2246
 *  net.minecraft.class_2248
 *  net.minecraft.class_2338
 *  net.minecraft.class_2338$class_2339
 *  net.minecraft.class_2382
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_151;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2382;
import org.rusherhack.client.B;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.impl.render.ϋ;
import org.rusherhack.client.impl.Ŵ;
import org.rusherhack.client.impl.Ͱ;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.notification.type.Notification;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;

/*
 * Exception performing whole class analysis ignored.
 */
public final class A
extends ToggleableModule {
    private final BooleanSetting ʷ;
    private final NumberSetting<Float> б;
    private final BooleanSetting ί;
    private final ColorSetting ĕ;
    private final BooleanSetting ţ;
    private final NumberSetting<Float> ǉ;
    private final ColorSetting Ӗ;
    private final List<class_2338> Ǽ;
    private final NumberSetting<Float> ɮ;
    private final EnumSetting<Ŵ> Ҷ;
    private final NumberSetting<Float> Μ;
    private final List<class_2338> ӽ;
    private final NumberSetting<Float> Ľ;
    private final ColorSetting ɨ;
    private final List<class_2338> Å;
    private final ColorSetting ȃ;
    private final BooleanSetting ғ;
    private final NumberSetting<Float> Ά;
    private final ColorSetting ҥ;
    private final List<class_2338> ӌ;
    private final BooleanSetting ђ;
    private static final Map e = new HashMap(13);

    /*
     * Exception decompiling
     */
    @Subscribe
    private void Ê(EventUpdate var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl166 : ALOAD_0 - null : trying to set 26 previously set to 21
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
    public static int ϱ(class_2338.class_2339 var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl8 : ICONST_5 - null : trying to set 5 previously set to 1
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
    public static boolean լ(class_2338 var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl244 : ICONST_0 - null : trying to set 18 previously set to 21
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

    private /* synthetic */ boolean lambda$onUpdate$0(class_2338 object) {
        String string = Ͱ.Շ();
        A a = a2;
        A a2 = object;
        object = a;
        float f = B.T((class_2382)a2);
        NumberSetting<Float> numberSetting = ((A)object).ǉ;
        if ((Float)Setting.getValue() > Float.floatValue() || !A.ŋ((class_2338)a2)) {
            return true;
        }
        return false;
    }

    /*
     * Exception decompiling
     */
    private static /* synthetic */ boolean lambda$onUpdate$2(List var0, class_2338 var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl36 : ICONST_1 - null : trying to set 1 previously set to 2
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

    @Override
    public String getMetadata() {
        String string = ItemUtils.$(":YS\fR");
        (3 ^ 3)[this.Å] = List.size();
        Object[] objectArray = new Object[3 & 5];
        return String.format((String)objectArray, objectArray);
    }

    /*
     * Exception decompiling
     */
    private /* synthetic */ boolean lambda$onUpdate$1(class_2338 var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl55 : ICONST_1 - null : trying to set 2 previously set to 4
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

    public A() {
        A a = this;
        A a2 = a;
        super(Notification.$("k7O=fs"), ItemUtils.$("s!fRPDRU OBZ_EPYS"), ModuleCategory.RENDER);
        A a3 = this;
        a.ǉ = new NumberSetting<Float>(Notification.$("q9M?F"), Float.valueOf(6.0f), Float.valueOf(1.0f), Float.valueOf(10.0f));
        A a4 = this;
        a3.Ά = new NumberSetting<Float>(ItemUtils.$("~_^"), Float.valueOf(0.01f), Float.valueOf(0.01f), Float.valueOf(1.0f));
        A a5 = this;
        a.ђ = new BooleanSetting(Notification.$("l-W4J6F"), 5 >> 2);
        A a6 = this;
        a.Μ = new NumberSetting<Float>(ItemUtils.$("&^UXE"), Float.valueOf(1.0f), Float.valueOf(1.0f), Float.valueOf(5.0f));
        A a7 = this;
        a.ί = new BooleanSetting(Notification.$("O7T"), (3 ^ 3) != 0);
        A a8 = this;
        a.Ҷ = new EnumSetting<Ŵ>(ItemUtils.$("{R"), Ŵ.BOTTOM);
        A a9 = this;
        a.б = new NumberSetting<Float>(Notification.$("F1D0W"), Float.valueOf(1.0f), Float.valueOf(0.01f), Float.valueOf(2.0f));
        A a10 = this;
        a.ʷ = new BooleanSetting(ItemUtils.$("6YTS"), 3 >> 2);
        A a11 = this;
        int n = 35;
        a.ɨ = new ColorSetting(Notification.$("l:P1G1B6`7O7Q"), ColorUtils.transparency(Color.RED, n));
        A a12 = this;
        int n2 = 35;
        a.Ӗ = new ColorSetting(ItemUtils.$("tR Y]1YY "), ColorUtils.transparency(Color.GREEN, n2));
        A a13 = this;
        int n3 = 35;
        ((A)((Object)new ColorSetting((String)Notification.$((String)"g7V:O=`7O7Q"), (Color)ColorUtils.transparency((Color)Color.YELLOW, (int)n3)))).ĕ = ColorSetting.setVisibility(this.ʷ::getValue);
        A a14 = this;
        a14.ţ = new BooleanSetting(ItemUtils.$("1_O7e\""), (3 & 4) != 0);
        A a15 = this;
        this.ɮ = new NumberSetting<Float>(Notification.$("q9M?F"), Float.valueOf(6.0f), Float.valueOf(1.0f), Float.valueOf(10.0f));
        A a16 = this;
        int n4 = 100;
        a15.ҥ = new ColorSetting(ItemUtils.$("1YY "), ColorUtils.transparency(Color.CYAN, n4));
        A a17 = this;
        this.ғ = new BooleanSetting(Notification.$("u7J<fs"), (2 & 5) != 0);
        A a18 = this;
        this.Ľ = new NumberSetting<Float>(ItemUtils.$(" WQ"), Float.valueOf(6.0f), Float.valueOf(1.0f), Float.valueOf(10.0f));
        A a19 = this;
        int n5 = 100;
        this.ȃ = new ColorSetting(Notification.$("`7O7Q"), ColorUtils.transparency(Color.MAGENTA, n5));
        A a20 = this;
        this.Å = new ArrayList<class_2338>();
        A a21 = this;
        this.ӌ = new ArrayList<class_2338>();
        A a22 = this;
        this.ӽ = new ArrayList<class_2338>();
        A a23 = this;
        this.Ǽ = new ArrayList<class_2338>();
        BooleanSetting booleanSetting = this.ђ;
        Setting[] settingArray = new Setting[3 & 5];
        settingArray[2 & 5] = this.Μ;
        Setting.addSubSettings(settingArray);
        BooleanSetting booleanSetting2 = this.ί;
        Setting[] settingArray2 = new Setting[2];
        settingArray2[3 >> 2] = this.Ҷ;
        settingArray2[2 ^ 3] = this.б;
        Setting.addSubSettings(settingArray2);
        BooleanSetting booleanSetting3 = this.ţ;
        Setting[] settingArray3 = new Setting[2];
        settingArray3[3 >> 2] = this.ɮ;
        settingArray3[3 >> 1] = this.ҥ;
        Setting.addSubSettings(settingArray3);
        BooleanSetting booleanSetting4 = this.ғ;
        Setting[] settingArray4 = new Setting[2];
        settingArray4[3 & 4] = this.Ľ;
        settingArray4[2 ^ 3] = this.ȃ;
        Setting.addSubSettings(settingArray4);
        A a24 = this;
        Setting[] settingArray5 = new Setting[10];
        settingArray5[3 & 4] = this.ǉ;
        settingArray5[2 ^ 3] = this.Ά;
        settingArray5[2] = this.ђ;
        settingArray5[3] = this.ί;
        settingArray5[4] = this.ʷ;
        settingArray5[5] = this.ɨ;
        settingArray5[6] = this.Ӗ;
        settingArray5[7] = this.ĕ;
        settingArray5[8] = this.ţ;
        settingArray5[9] = this.ғ;
        Module.registerSettings(settingArray5);
    }

    /*
     * Exception decompiling
     */
    public static boolean ŋ(class_2338 var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl248 : ICONST_0 - null : trying to set 18 previously set to 21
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

    private static boolean ț(class_2248 class_22482) {
        String string = Ͱ.Շ();
        if (class_22482.equals(class_2246.field_10540) || class_22482.equals(class_2246.field_9987)) {
            return true;
        }
        return false;
    }

    public static boolean ӑ(class_2338 class_23382) {
        if (A.ԥ(class_23382) != null) {
            return 3 >> 1;
        }
        return false;
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void ϗ(EventRender3D var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl42 : INVOKESTATIC - null : trying to set 13 previously set to 10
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

    private void ɐ(double d2, double d3, double d4, double d5, double d6, double d7, int n) {
        int n2;
        A a = this;
        ϋ ϋ2 = ϋ.Ӑ;
        String string = Ͱ.Շ();
        EnumSetting<Ŵ> enumSetting = a.Ҷ;
        Ŵ ŵ = (Ŵ)((Object)Setting.getValue());
        int n3 = Ŵ.equals((Object)Ŵ.BOTTOM);
        int n4 = n3 != 0 ? ColorUtils.transparency(n, 3 & 4) : (n2 = n);
        n3 = n3 != 0 ? n : ColorUtils.transparency(n, 2 & 5);
        d5 = d2 + d5;
        d6 = d3 + d6;
        d7 = d4 + d7;
        ϋ ϋ3 = ϋ2;
        ϋ ϋ4 = ϋ3;
        double d8 = d2;
        ϋ ϋ5 = ϋ3;
        double d9 = d2;
        ϋ ϋ6 = ϋ2;
        double d10 = d5;
        ϋ ϋ7 = ϋ6;
        double d11 = d2;
        ϋ.drawQuad(d2, d3, d4, n3, d5, d3, d4, n3, d5, d3, d7, n3, d2, d3, d7, n3);
        ϋ.drawQuad((double)ϋ2, d6, d4, n2, d5, d6, d4, n2, d5, d6, d7, n2, d2, d6, d7, n2);
        ϋ.drawQuad(d11, d3, d4, n3, d5, d3, d4, n3, d5, d6, d4, n2, d2, d6, d4, n2);
        ϋ.drawQuad((double)ϋ2, d3, d4, n3, d5, d3, d7, n3, d5, d6, d7, n2, d5, d6, d4, n2);
        ϋ.drawQuad(d11, d3, d7, n3, d5, d3, d7, n3, d5, d6, d7, n2, d2, d6, d7, n2);
        ϋ.drawQuad((double)ϋ6, d3, d4, n3, d2, d3, d7, n3, d2, d6, d7, n2, d2, d6, d4, n2);
    }

    /*
     * Exception decompiling
     */
    public static class_2338 ԥ(class_2338 var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl769 : ACONST_NULL - null : trying to set 48 previously set to 49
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

    private static /* synthetic */ boolean lambda$wrap$0(List list, Object object) {
        return A.lambda$onUpdate$2(list, (class_2338)object);
    }
}

