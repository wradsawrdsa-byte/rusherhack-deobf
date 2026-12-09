/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.LinkedListMultimap
 *  net.minecraft.class_124
 *  net.minecraft.class_1297
 *  net.minecraft.class_1309
 *  net.minecraft.class_1799
 *  net.minecraft.class_332
 */
package org.rusherhack.client.impl;

import com.google.common.collect.LinkedListMultimap;
import java.awt.Color;
import java.lang.invoke.LambdaMetafactory;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BooleanSupplier;
import net.minecraft.class_124;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1799;
import net.minecraft.class_332;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.events.render.EventRenderEntity$Nametag;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.Ĺ;
import org.rusherhack.client.impl.ȇ;
import org.rusherhack.client.impl.Ͱ;
import org.rusherhack.client.impl.ϣ_0;
import org.rusherhack.client.impl.Ѱ;
import org.rusherhack.client.impl.ӑ_0;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.notification.type.Notification;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.core.utils.MathUtils;

public final class Ԛ
extends ToggleableModule {
    private final BooleanSetting ĳ;
    private final EnumSetting<ӑ_0> Ӌ;
    private final NumberSetting<Float> Ш;
    private final NumberSetting<Float> Р;
    private final BooleanSetting ϋ;
    private final BooleanSetting Ԣ;
    private final BooleanSetting Վ;
    private final BooleanSetting Ĕ;
    private final BooleanSetting Ӭ;
    private final BooleanSetting Ђ;
    private final EnumSetting<ϣ_0> ѥ;
    private final BooleanSetting Ȉ;
    private final ColorSetting ω;
    private final EnumSetting<ϣ_0> ϰ;
    private final class_124[] Ƿ;
    private final NumberSetting<Float> ê;
    private final BooleanSetting Ǹ;
    private final BooleanSetting A;
    private final BooleanSetting Ų;
    private final ColorSetting ӄ;
    private final BooleanSetting ù;
    private final NumberSetting<Float> Д;
    private final BooleanSetting Љ;
    private final EnumSetting<Ѱ> ſ;
    private final ColorSetting ǡ;
    private final EnumSetting<ϣ_0> ϖ;
    private final ColorSetting Ԡ;
    private final NumberSetting<Float> Ղ;
    public final BooleanSetting ƣ;
    private final NumberSetting<Float> Ƭ;
    private final BooleanSetting ū;
    private final BooleanSetting Ʋ;
    private final BooleanSetting Ļ;
    private final ȇ Ҵ;
    private final BooleanSetting қ;
    private final NumberSetting<Integer> ȳ;
    private final BooleanSetting č;
    private final BooleanSetting Ή;
    private final BooleanSetting å;
    private final BooleanSetting σ;
    private final NumberSetting<Double> ɗ;
    private static final long a = 117794489771007L;
    private static final Map e = new HashMap(13);

    /*
     * Exception decompiling
     */
    private void r(class_1297 var1, IRenderer2D var2, IFontRenderer var3, class_332 var4) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl177 : RETURN - null : trying to set 10 previously set to 23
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
    private String[] ϱ(class_1297 var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl430 : ILOAD - null : trying to set 47 previously set to 50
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
    private double Љ(class_1309 var1, IRenderer2D var2, IFontRenderer var3, class_332 var4, double var5) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl102 : INVOKESTATIC - null : trying to set 19 previously set to 16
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
    private double ͱ(class_1297 var1, IRenderer2D var2, IFontRenderer var3, double var4) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl90 : ILOAD - null : trying to set 7 previously set to 6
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

    private /* synthetic */ boolean lambda$new$2() {
        String string = Ͱ.Շ();
        EnumSetting<ϣ_0> enumSetting = this.ϖ;
        ϣ_0 ϣ_02 = (ϣ_0)((Object)Setting.getValue());
        if (!ϣ_0.equals((Object)ϣ_0.DYNAMIC)) {
            return 5 >> 2;
        }
        return false;
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void ո(EventRenderEntity$Nametag var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl36 : RETURN - null : trying to set 4 previously set to 5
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

    private class_124 ʛ(class_1309 object) {
        class_124 class_1242;
        block3: {
            int n;
            class_124[] class_124Array = class_124Array2;
            class_124[] class_124Array2 = object;
            object = class_124Array;
            String string = Ͱ.Շ();
            class_124[] class_124Array3 = class_124Array2;
            class_124[] class_124Array4 = class_124Array2;
            double d2 = (double)(class_124Array2 + class_1309.method_6067());
            double d3 = class_1309.method_6063() / (float)((Ԛ)object).Ƿ.length;
            float f = class_1309.method_6032();
            Object object2 = object;
            double d4 = class_1309.method_6063();
            class_124Array2 = class_124Array2.Ƿ;
            int n2 = class_124Array2.Ƿ.length;
            int n3 = n = 3 & 4;
            while (n3 < n2) {
                class_1242 = class_124Array2[n];
                if (f != null) {
                    class_124 class_1243 = class_1242;
                    n3 = d2 == d4 ? 0 : (d2 > d4 ? 1 : -1);
                    if (f == null) continue;
                    if (n3 >= 0) {
                        return class_1243;
                    }
                    d4 -= d3;
                    n3 = ++n;
                    continue;
                }
                break block3;
            }
            class_1242 = class_124.field_1079;
        }
        return class_1242;
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void ɔ(EventRender2D var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl37 : INVOKESTATIC - null : trying to set 10 previously set to 7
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

    public static int Ť(class_1799 class_17992) {
        String string = Ͱ.Շ();
        class_1799 class_17993 = class_17992;
        if (class_1799.method_31578()) {
            class_1799 class_17994 = class_17992;
            return class_1799.method_31580() | 0xFF000000;
        }
        return -16711936;
    }

    /*
     * Exception decompiling
     */
    private void ά(LinkedListMultimap<class_1799, String[]> var1, class_1799 var2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl56 : INVOKESTATIC - null : trying to set 20 previously set to 6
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

    public Ԛ() {
        Ĺ ĺ;
        ColorSetting colorSetting;
        Ԛ ԛ3 = this;
        ԛ3 = ԛ3;
        ԛ3 = ԛ;
        super(MathUtils.$("RGqChG{U"), Notification.$("q=M<F*PxM9N=W9D+9A7U==M,J,J=P"), ModuleCategory.RENDER);
        Ԛ ԛ4 = this;
        ((Ԛ)((Object)new NumberSetting<Double>((String)MathUtils.$((String)"uGpC"), Double.valueOf((double)1.5), Double.valueOf((double)0.5), Double.valueOf((double)10.0)))).ɗ = NumberSetting.incremental(0.1);
        Ԛ ԛ5 = this;
        ԛ.Ȉ = new BooleanSetting(Notification.$("g1P,B6@=p;B4J6D"), MathUtils.$("uGpC<J}T{CnkNyH<_sS<KsPyJsUyT<RshNyyHhOh_"), 5 >> 2);
        Ԛ ԛ6 = this;
        ԛ4.Ԣ = new BooleanSetting(Notification.$("V+W7NL6W"), 3 >> 1);
        Ԛ ԛ7 = this;
        ԛ.ū = new BooleanSetting(MathUtils.$("kiJhOPOrC"), (3 & 4) != 0);
        Ԛ ԛ8 = this;
        ԛ.σ = new BooleanSetting(Notification.$("m9N=S4B,F"), 3 >> 1);
        Ԛ ԛ9 = this;
        ԛ.Ӭ = new BooleanSetting(MathUtils.$("^GM{TsSrB"), (4 ^ 5) != 0);
        Ԛ ԛ10 = this;
        ԛ.ĳ = new BooleanSetting(Notification.$("q7V6G=G"), (2 & 5) != 0);
        Ԛ ԛ11 = this;
        ԛ.ȳ = new NumberSetting<Integer>(MathUtils.$("NGxOiU"), 3, 3 ^ 3, 10);
        Ԛ ԛ12 = this;
        ԛ.ѥ = new EnumSetting<ϣ_0>(Notification.$("`7O7QL<F"), ϣ_0.STATIC);
        Ԛ ԛ13 = this;
        int n = 100;
        ((Ԛ)((Object)new ColorSetting((String)MathUtils.$((String)"esJsT"), (Color)ColorUtils.transparency((Color)Color.BLACK, (int)n)))).Ԡ = ColorSetting.setVisibility(() -> {
            String string = Ͱ.Շ();
            EnumSetting<ϣ_0> enumSetting = this.ѥ;
            ϣ_0 ϣ_02 = (ϣ_0)((Object)((Object)((Object)Setting.getValue())));
            if (!ϣ_0.equals((Object)ϣ_0.DYNAMIC)) {
                return 3 >> 1;
            }
            return false;
        });
        Ԛ ԛ17 = this;
        ԛ17 = ԛ17;
        ԛ17 = ԛ14;
        ԛ17 = this;
        ((Ԛ)((Object)new NumberSetting<Float>((String)Notification.$((String)"b4S0B"), Float.valueOf((float)0.4f), Float.valueOf((float)0.0f), Float.valueOf((float)1.0f)))).Ƭ = NumberSetting.incremental(0.01f);
        Ԛ ԛ18 = this;
        ԛ17.Љ = new BooleanSetting(MathUtils.$("iiRpOrC"), (3 & 5) != 0);
        Ԛ ԛ19 = this;
        ԛ18.ϰ = new EnumSetting<ϣ_0>(Notification.$("`7O7QL<F"), ϣ_0.DYNAMIC);
        Ԛ ԛ20 = this;
        ((Ԛ)((Object)new ColorSetting((String)MathUtils.$((String)"esJsT"), (Color)Color.BLACK))).ӄ = ColorSetting.setVisibility(() -> {
            String string = Ͱ.Շ();
            EnumSetting<ϣ_0> enumSetting = this.ϰ;
            ϣ_0 ϣ_02 = (ϣ_0)((Object)((Object)((Object)Setting.getValue())));
            if (!ϣ_0.equals((Object)ϣ_0.DYNAMIC)) {
                return (2 ^ 3) != 0;
            }
            return false;
        });
        Ԛ ԛ25 = this;
        ԛ25 = ԛ25;
        ԛ25 = ԛ21;
        ԛ25 = ԛ21;
        ԛ25 = this;
        ((Ԛ)((Object)new NumberSetting<Float>((String)Notification.$((String)"b4S0B"), Float.valueOf((float)1.0f), Float.valueOf((float)0.0f), Float.valueOf((float)1.0f)))).Р = NumberSetting.incremental(0.01f);
        Ԛ ԛ26 = this;
        ((Ԛ)((Object)new NumberSetting<Float>((String)MathUtils.$((String)"quBhN"), Float.valueOf((float)2.0f), Float.valueOf((float)1.0f), Float.valueOf((float)5.0f)))).Ղ = NumberSetting.incremental(0.5);
        Ԛ ԛ27 = this;
        ԛ25.Ӌ = new EnumSetting<ӑ_0>(Notification.$("F9O,K"), ӑ_0.HP);
        Ԛ ԛ28 = this;
        ԛ26.ϋ = new BooleanSetting(MathUtils.$("[GqCqIxC"), (3 & 5) != 0);
        Ԛ ԛ29 = this;
        ԛ21.Վ = new BooleanSetting(Notification.$("\bJ6D"), 5 >> 2);
        Ԛ ԛ30 = this;
        ԛ21.Ʋ = new BooleanSetting(MathUtils.$("rsRyKLIlU"), (3 & 4) != 0);
        Ԛ ԛ31 = this;
        ԛ21.Ų = new BooleanSetting(Notification.$("M,J,Zg"), 5 >> 3);
        Ԛ ԛ32 = this;
        ԛ21.č = new BooleanSetting(MathUtils.$("nsToCUHzI"), (3 & 5) != 0);
        Ԛ ԛ33 = this;
        ԛ21.ϖ = new EnumSetting<ϣ_0>(Notification.$("w=[,`7O7QL<F"), ϣ_0.STATIC);
        Ԛ ԛ34 = this;
        ColorSetting colorSetting = colorSetting;
        colorSetting = new ColorSetting(MathUtils.$("esJsT"), Color.WHITE);
        ((Ԛ)((Object)ColorSetting.setVisibility((BooleanSupplier)(BooleanSupplier)LambdaMetafactory.metafactory(null, null, null, ()Z, lambda$new$2(), ()Z)((Ԛ)this)))).ω = ColorSetting.setAlphaAllowed(3 >> 2);
        Ԛ ԛ37 = this;
        ԛ37 = ԛ37;
        ԛ37 = ԛ35;
        int n2 = 6;
        Ԛ ԛ42 = ԛ35;
        ԛ42 = this;
        ԛ42 = ԛ42;
        ԛ42 = ԛ39;
        ԛ42 = this;
        ԛ42.å = new BooleanSetting(Notification.$("j,F5P"), 5 >> 2);
        Ԛ ԛ43 = this;
        ԛ39.Ļ = new BooleanSetting(MathUtils.$("gnKsT"), (4 ^ 5) != 0);
        Ԛ ԛ44 = this;
        ԛ43.ù = new BooleanSetting(Notification.$("\nF.F*P=G"), (3 ^ 3) != 0);
        Ԛ ԛ45 = this;
        ԛ39.қ = new BooleanSetting(MathUtils.$("QGuHTGrB"), 5 >> 2);
        Ԛ ԛ46 = this;
        ԛ39.Ή = new BooleanSetting(Notification.$("l>EB6G"), (4 ^ 5) != 0);
        Ԛ ԛ47 = this;
        ԛ39.Ђ = new BooleanSetting(MathUtils.$("XSnG~OpOh_"), (2 ^ 3) != 0);
        Ԛ ԛ48 = this;
        ((Ԛ)((Object)new NumberSetting<Float>((String)Notification.$((String)"p;B4F"), Float.valueOf((float)0.5f), Float.valueOf((float)0.25f), Float.valueOf((float)1.0f)))).Ш = NumberSetting.incremental(0.05f);
        Ԛ ԛ49 = this;
        ԛ39.Ǹ = new BooleanSetting(MathUtils.$("YHN}HhU"), (3 & 5) != 0);
        Ԛ ԛ50 = this;
        ԛ39.ſ = new EnumSetting<Ѱ>(Notification.$("L<F"), Ѱ.BELOW);
        Ԛ ԛ51 = this;
        ԛ39.Ĕ = new BooleanSetting(MathUtils.$("OOqVpC"), (2 ^ 3) != 0);
        Ԛ ԛ52 = this;
        ԛ39.ǡ = new ColorSetting(Notification.$("`7O7Q"), Color.RED);
        Ԛ ԛ53 = this;
        ((Ԛ)((Object)new NumberSetting<Float>((String)MathUtils.$((String)"uGpC"), Float.valueOf((float)0.5f), Float.valueOf((float)0.25f), Float.valueOf((float)1.0f)))).ê = NumberSetting.incremental(0.05f);
        Ԛ ԛ54 = this;
        ԛ39.A = new BooleanSetting(Notification.$("W=NB5F"), 5 >> 2);
        Ԛ ԛ55 = this;
        ((Ԛ)((Object)new NumberSetting<Float>((String)MathUtils.$((String)"uGpC"), Float.valueOf((float)0.5f), Float.valueOf((float)0.25f), Float.valueOf((float)1.0f)))).Д = NumberSetting.incremental(0.05f);
        Ԛ ԛ56 = this;
        ԛ39.ƣ = new BooleanSetting(Notification.$("b*N7QW9M<P"), 3 >> 2);
        Ԛ ԛ57 = this;
        Ĺ ĺ = ĺ;
        ĺ = new Ĺ(this);
        boolean bl = 4 ^ 5;
        ȇ ȇ2 = ȇ.ό(bl, bl, (2 & 5) != 0, 3 >> 2, 3 >> 2);
        ((Ԛ)((Object)ȇ.ū((3 & 4) != 0))).Ҵ = ȇ.ʵ((3 ^ 3) != 0);
        class_124[] class_124Array = new class_124[ȇ.Ϭ((3 ^ 3) != 0, (3 & 4) != 0)];
        class_124Array[2 & 5] = class_124.field_1060;
        class_124Array[2 ^ 3] = class_124.field_1077;
        class_124Array[2] = class_124.field_1054;
        class_124Array[3] = class_124.field_1065;
        class_124Array[4] = class_124.field_1061;
        class_124Array[5] = class_124.field_1079;
        ((Ԛ)((Object)ȇ.Ѷ((3 ^ 3) != 0))).Ƿ = class_124Array;
        BooleanSetting booleanSetting = this.σ;
        Setting[] settingArray = new Setting[9];
        settingArray[3 ^ 3] = this.Ӭ;
        settingArray[2 ^ 3] = this.Ӌ;
        settingArray[2] = this.ϋ;
        settingArray[3] = this.Վ;
        settingArray[4] = this.Ʋ;
        settingArray[5] = this.Ų;
        settingArray[6] = this.č;
        settingArray[7] = this.ϖ;
        settingArray[8] = this.ω;
        Setting.addSubSettings(settingArray);
        BooleanSetting booleanSetting2 = this.Ӭ;
        Setting[] settingArray2 = new Setting[5];
        settingArray2[5 >> 3] = this.ĳ;
        settingArray2[4 ^ 5] = this.ѥ;
        settingArray2[2] = this.Ԡ;
        settingArray2[3] = this.Ƭ;
        settingArray2[4] = this.Љ;
        Setting.addSubSettings(settingArray2);
        BooleanSetting booleanSetting3 = this.ĳ;
        Setting[] settingArray3 = new Setting[4 ^ 5];
        settingArray3[3 ^ 3] = this.ȳ;
        Setting.addSubSettings(settingArray3);
        BooleanSetting booleanSetting4 = this.Љ;
        Setting[] settingArray4 = new Setting[4];
        settingArray4[3 ^ 3] = this.ϰ;
        settingArray4[5 >> 2] = this.ӄ;
        settingArray4[2] = this.Р;
        settingArray4[3] = this.Ղ;
        Setting.addSubSettings(settingArray4);
        BooleanSetting booleanSetting5 = this.å;
        Setting[] settingArray5 = new Setting[5];
        settingArray5[3 >> 2] = this.Ļ;
        settingArray5[3 >> 1] = this.қ;
        settingArray5[2] = this.Ή;
        settingArray5[3] = this.Ђ;
        settingArray5[4] = this.Ǹ;
        Setting.addSubSettings(settingArray5);
        BooleanSetting booleanSetting6 = this.Ļ;
        Setting[] settingArray6 = new Setting[5 >> 2];
        settingArray6[3 >> 2] = this.ù;
        Setting.addSubSettings(settingArray6);
        BooleanSetting booleanSetting7 = this.Ђ;
        Setting[] settingArray7 = new Setting[3 & 5];
        settingArray7[5 >> 3] = this.Ш;
        Setting.addSubSettings(settingArray7);
        BooleanSetting booleanSetting8 = this.Ǹ;
        Setting[] settingArray8 = new Setting[3];
        settingArray8[2 & 5] = this.ſ;
        settingArray8[4 ^ 5] = this.Ĕ;
        settingArray8[2] = this.ê;
        Setting.addSubSettings(settingArray8);
        BooleanSetting booleanSetting9 = this.Ĕ;
        Setting[] settingArray9 = new Setting[5 >> 2];
        settingArray9[3 ^ 3] = this.ǡ;
        Setting.addSubSettings(settingArray9);
        BooleanSetting booleanSetting10 = this.A;
        Setting[] settingArray10 = new Setting[3 >> 1];
        settingArray10[3 & 4] = this.Д;
        Setting.addSubSettings(settingArray10);
        ȇ ȇ3 = this.Ҵ;
        Setting[] settingArray11 = new Setting[5 >> 2];
        settingArray11[2 & 5] = this.ƣ;
        Setting.addSubSettings(settingArray11);
        Ԛ ԛ58 = this;
        Setting[] settingArray12 = new Setting[8];
        settingArray12[2 & 5] = this.σ;
        settingArray12[4 ^ 5] = this.å;
        settingArray12[2] = this.A;
        settingArray12[3] = this.ɗ;
        settingArray12[4] = this.Ȉ;
        settingArray12[5] = this.Ԣ;
        settingArray12[6] = this.ū;
        settingArray12[7] = this.Ҵ;
        Module.registerSettings(settingArray12);
    }

    private static MatchException a(MatchException matchException) {
        return matchException;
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

