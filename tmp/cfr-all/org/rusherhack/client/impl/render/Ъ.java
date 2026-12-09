/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.pipeline.RenderPipeline
 *  net.minecraft.class_1041
 *  net.minecraft.class_11228
 *  net.minecraft.class_11231
 *  net.minecraft.class_11233
 *  net.minecraft.class_11234
 *  net.minecraft.class_11235
 *  net.minecraft.class_11236
 *  net.minecraft.class_11237
 *  net.minecraft.class_11238
 *  net.minecraft.class_11244
 *  net.minecraft.class_11246
 *  net.minecraft.class_11659
 *  net.minecraft.class_11661
 *  net.minecraft.class_11684
 *  net.minecraft.class_11697
 *  net.minecraft.class_11701
 *  net.minecraft.class_310
 *  net.minecraft.class_312
 *  net.minecraft.class_332
 *  net.minecraft.class_332$class_8214
 *  net.minecraft.class_3532
 *  net.minecraft.class_4588
 *  net.minecraft.class_4597$class_4598
 *  net.minecraft.class_4599
 *  net.minecraft.class_4618
 *  net.minecraft.class_776
 *  net.minecraft.class_8030
 *  org.joml.Matrix3x2f
 *  org.joml.Matrix3x2fStack
 *  org.joml.Matrix3x2fc
 */
package org.rusherhack.client.impl.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_1041;
import net.minecraft.class_11228;
import net.minecraft.class_11231;
import net.minecraft.class_11233;
import net.minecraft.class_11234;
import net.minecraft.class_11235;
import net.minecraft.class_11236;
import net.minecraft.class_11237;
import net.minecraft.class_11238;
import net.minecraft.class_11244;
import net.minecraft.class_11246;
import net.minecraft.class_11659;
import net.minecraft.class_11661;
import net.minecraft.class_11684;
import net.minecraft.class_11697;
import net.minecraft.class_11701;
import net.minecraft.class_310;
import net.minecraft.class_312;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_4599;
import net.minecraft.class_4618;
import net.minecraft.class_776;
import net.minecraft.class_8030;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fStack;
import org.joml.Matrix3x2fc;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.render.IMixinGuiGraphics;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.IScissorable;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.render.graphic.IGraphic;
import org.rusherhack.client.impl.render.PipelineManager;
import org.rusherhack.client.impl.render.ű;
import org.rusherhack.client.impl.render.Ȼ;
import org.rusherhack.client.impl.render.Ο;
import org.rusherhack.client.τ;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.mixin.duck.ExtBufferBuilder;

public final class Ъ
implements IRenderer2D {
    private final class_11684 պ;
    private IFontRenderer ч;
    private int ҋ;
    private final class_11228 ǟ;
    public static final Ъ ɚ;
    private boolean ɍ;
    private boolean ȇ;
    private class_332 ǹ;
    private final class_11246 ˢ;
    private final class_11661 ŕ;
    private static final Map e;

    private static /* synthetic */ void lambda$drawTriangle$3(Matrix3x2f object, float f, float f2, double d2, float f3, int n, int n2, float f4, float f5, float f6, float f7, class_4588 class_45882) {
        Matrix3x2f matrix3x2f = object;
        object = class_45882;
        class_45882 = matrix3x2f;
        object = (ExtBufferBuilder)object;
        ExtBufferBuilder extBufferBuilder = object;
        float f8 = f2;
        float f9 = f;
        class_4588 class_45883 = ExtBufferBuilder.method_70815((Matrix3x2fc)((Matrix3x2fc)class_45882), (float)f9, (float)f8);
        Object object2 = object;
        class_4588 class_45884 = ExtBufferBuilder.method_22913((float)1.0f, (float)0.0f);
        Object object3 = object;
        class_4588 class_45885 = ExtBufferBuilder.rusherhack$setDimensions((float)d2, (float)d2);
        Object object4 = object;
        float f10 = f3;
        class_310 class_3102 = Globals.mc;
        class_4588 class_45886 = ExtBufferBuilder.method_75298((float)(class_310.method_22683() * (float)class_1041.method_4495()));
        Object object5 = object;
        class_4588 class_45887 = ExtBufferBuilder.method_39415((int)n);
        Object object6 = object;
        class_4588 class_45888 = ExtBufferBuilder.rusherhack$setOutlineColor(n2);
        Object object7 = object;
        float f11 = f5;
        float f12 = f4;
        class_4588 class_45889 = ExtBufferBuilder.method_70815((Matrix3x2fc)((Matrix3x2fc)class_45882), (float)f12, (float)f11);
        Object object8 = object;
        class_4588 class_458810 = ExtBufferBuilder.method_22913((float)0.0f, (float)1.0f);
        Object object9 = object;
        class_4588 class_458811 = ExtBufferBuilder.rusherhack$setDimensions((float)d2, (float)d2);
        Object object10 = object;
        float f13 = f3;
        class_310 class_3103 = Globals.mc;
        class_4588 class_458812 = ExtBufferBuilder.method_75298((float)(class_310.method_22683() * (float)class_1041.method_4495()));
        ExtBufferBuilder.method_39415((int)n);
        ExtBufferBuilder.rusherhack$setOutlineColor(n2);
        float f14 = f7;
        float f15 = f6;
        ExtBufferBuilder.method_70815((Matrix3x2fc)((Matrix3x2fc)class_45882), (float)f15, (float)f14);
        ExtBufferBuilder.method_22913((float)0.0f, (float)0.0f);
        ExtBufferBuilder.rusherhack$setDimensions((float)d2, (float)d2);
        ExtBufferBuilder.method_75298((float)(Globals.mc.method_22683() * (float)class_1041.method_4495()));
        ExtBufferBuilder.method_39415((int)n);
        ExtBufferBuilder.rusherhack$setOutlineColor(n2);
    }

    /*
     * Exception decompiling
     */
    @Override
    public void end() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl36 : ALOAD - null : trying to set 3 previously set to 2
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
    public void begin(class_332 object) {
        Ъ ъ = ъ2;
        Ъ ъ2 = object;
        Object object2 = object = ъ;
        ű ű2 = ű.ͱ;
        Ъ.begin((class_332)ъ2, (IFontRenderer)ű2);
    }

    private static /* synthetic */ void lambda$drawLine$5(Matrix3x2f matrix3x2f, float f, float f2, int n, float f3, float f4, float f5, float f6, float f7, float f8, class_4588 class_45882) {
        Matrix3x2f matrix3x2f2 = matrix3x2f;
        matrix3x2f = class_45882;
        class_45882 = matrix3x2f2;
        Matrix3x2f matrix3x2f3 = matrix3x2f;
        float f9 = f2;
        float f10 = f;
        class_4588 class_45883 = class_4588.method_70815((Matrix3x2fc)((Matrix3x2fc)class_45882), (float)f10, (float)f9);
        class_4588 class_45884 = class_4588.method_39415((int)n);
        Matrix3x2f matrix3x2f4 = matrix3x2f;
        float f11 = f4;
        float f12 = f3;
        class_4588 class_45885 = class_4588.method_70815((Matrix3x2fc)((Matrix3x2fc)class_45882), (float)f12, (float)f11);
        class_4588 class_45886 = class_4588.method_39415((int)n);
        Matrix3x2f matrix3x2f5 = matrix3x2f;
        float f13 = f6;
        float f14 = f5;
        class_4588 class_45887 = class_4588.method_70815((Matrix3x2fc)((Matrix3x2fc)class_45882), (float)f14, (float)f13);
        class_4588 class_45888 = class_4588.method_39415((int)n);
        Matrix3x2f matrix3x2f6 = matrix3x2f;
        float f15 = f8;
        float f16 = f7;
        class_4588 class_45889 = class_4588.method_70815((Matrix3x2fc)((Matrix3x2fc)class_45882), (float)f16, (float)f15);
        class_4588 class_458810 = class_4588.method_39415((int)n);
        float f17 = f6;
        float f18 = f5;
        class_4588.method_70815((Matrix3x2fc)((Matrix3x2fc)class_45882), (float)f18, (float)f17);
        class_4588.method_39415((int)n);
        float f19 = f2;
        float f20 = f;
        class_4588.method_70815((Matrix3x2fc)((Matrix3x2fc)class_45882), (float)f20, (float)f19);
        class_4588.method_39415((int)n);
    }

    @Override
    public void drawEllipse(double d2, double d3, double d4, double d5, float f, int n, int n2) {
        Ȼ ȼ;
        Matrix3x2f matrix3x2f;
        float f2 = f;
        Ъ ъ = this;
        Matrix3x2f matrix3x2f2 = matrix3x2f;
        ъ.ǹ((Matrix3x2fc)class_332.method_51448());
        Matrix3x2f matrix3x2f3 = matrix3x2f;
        float f3 = (float)(d2 - d4);
        float f4 = (float)(d3 - d5);
        float f5 = (float)d4 * 2.0f;
        float f6 = (float)d5 * 2.0f;
        Ȼ ȼ2 = ȼ;
        int n3 = n2;
        int n4 = n;
        float f7 = f2;
        float f8 = f5;
        float f9 = f6;
        float f10 = f4;
        float f11 = f3;
        Matrix3x2f matrix3x2f4 = matrix3x2f3;
        PipelineManager.ʉ((RenderPipeline)class_11231.method_70899(), (class_11231)ъ.ǹ, (class_332)ъ, Ъ.н(f3, f4, f5, f6), object -> Ъ.lambda$drawEllipse$4(matrix3x2f4, f11, f10, f9, f8, f7, n4, n3, (class_4588)object));
        Ȼ ȼ3 = ȼ;
        IMixinGuiGraphics iMixinGuiGraphics = (IMixinGuiGraphics)ъ.ǹ;
        class_11246 class_112462 = IMixinGuiGraphics.getGuiRenderState();
        class_11246.method_70919((class_11244)ȼ3);
    }

    @Override
    public void drawGradientRectangle(double d2, double d3, double d4, double d5, double d6, double d7, int n, int n2) {
        Ȼ ȼ;
        Matrix3x2f matrix3x2f;
        int n3 = n;
        Ъ ъ = this;
        Matrix3x2f matrix3x2f2 = matrix3x2f;
        ъ.ǹ((Matrix3x2fc)class_332.method_51448());
        Matrix3x2f matrix3x2f3 = matrix3x2f;
        float f = (float)(d4 - d2);
        float f2 = (float)(d5 - d3);
        Ȼ ȼ2 = ȼ;
        double d8 = d6;
        double d9 = d7;
        int n4 = n2;
        int n5 = n3;
        float f3 = f2;
        float f4 = f;
        double d10 = d3;
        double d11 = d2;
        Matrix3x2f matrix3x2f4 = matrix3x2f3;
        PipelineManager.ƥ((RenderPipeline)class_11231.method_70899(), (class_11231)ъ.ǹ, (class_332)ъ, Ъ.н(d2, d3, d6, d7), object -> Ъ.lambda$drawGradientRectangle$0(matrix3x2f4, d11, d10, f4, f3, n5, n4, d9, d8, (class_4588)object));
        Ȼ ȼ3 = ȼ;
        IMixinGuiGraphics iMixinGuiGraphics = (IMixinGuiGraphics)ъ.ǹ;
        class_11246 class_112462 = IMixinGuiGraphics.getGuiRenderState();
        class_11246.method_70919((class_11244)ȼ3);
    }

    @Override
    public void drawLine(double d2, double d3, double d4, double d5, float f, int n) {
        Ȼ ȼ;
        float f2;
        Matrix3x2f matrix3x2f;
        Ъ ъ = this;
        String[] stringArray = Ο.Ȝ();
        ъ.ǹ((Matrix3x2fc)class_332.method_51448());
        Matrix3x2f matrix3x2f2 = matrix3x2f;
        Matrix3x2f matrix3x2f3 = matrix3x2f;
        float f3 = (float)d2;
        float f4 = (float)d3;
        float f5 = (float)d4;
        float f6 = (float)d5;
        float f7 = f5 - f3;
        float f8 = f6 - f4;
        float f9 = f7;
        float f10 = f8;
        float f11 = f2 = (float)Math.sqrt(f9 * f9 + f10 * f10);
        float f12 = 1.0E-5f;
        if (matrix3x2f3 == null) {
            if (f11 < f12) {
                return;
            }
            f11 = f;
            f12 = 0.5f;
        }
        float f13 = f11 * f12;
        f8 = -f8 / f2 * f13;
        f7 = f7 / f2 * f13;
        f2 = f3 + f8;
        f13 = f4 + f7;
        f3 -= f8;
        f4 -= f7;
        float f14 = f5 + f8;
        float f15 = f6 + f7;
        f5 -= f8;
        f6 -= f7;
        double d6 = Math.ceil(f) + 2.0;
        double d7 = Math.min(d2, d4) - d6;
        double d8 = Math.min(d3, d5) - d6;
        d2 = Math.abs(d4 - d2) + d6 * 2.0;
        d3 = Math.abs(d5 - d3) + d6 * 2.0;
        Ȼ ȼ2 = ȼ;
        float f16 = f4;
        float f17 = f3;
        float f18 = f6;
        float f19 = f5;
        float f20 = f15;
        float f21 = f14;
        int n2 = n;
        float f22 = f13;
        float f23 = f2;
        Matrix3x2f matrix3x2f4 = matrix3x2f2;
        PipelineManager.Ì((RenderPipeline)class_11231.method_70899(), (class_11231)ъ.ǹ, (class_332)ъ, Ъ.н(d7, d8, d2, d3), object -> Ъ.lambda$drawLine$5(matrix3x2f4, f23, f22, n2, f21, f20, f19, f18, f17, f16, (class_4588)object));
        Ȼ ȼ3 = ȼ;
        IMixinGuiGraphics iMixinGuiGraphics = (IMixinGuiGraphics)ъ.ǹ;
        class_11246 class_112462 = IMixinGuiGraphics.getGuiRenderState();
        class_11246.method_70919((class_11244)ȼ3);
    }

    /*
     * Exception decompiling
     */
    private void ւ(class_332 var1, Matrix3x2fStack var2, IFontRenderer var3, boolean var4) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl93 : RETURN - null : trying to set 2 previously set to 3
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

    private static /* synthetic */ void lambda$drawGradientRectangle$0(Matrix3x2f object, double d2, double d3, float f, float f2, int n, int n2, double d4, double d5, class_4588 class_45882) {
        Matrix3x2f matrix3x2f = object;
        object = class_45882;
        class_45882 = matrix3x2f;
        object = (ExtBufferBuilder)object;
        ExtBufferBuilder extBufferBuilder = object;
        float f3 = (float)d3;
        float f4 = (float)d2;
        class_4588 class_45883 = ExtBufferBuilder.method_70815((Matrix3x2fc)((Matrix3x2fc)class_45882), (float)f4, (float)f3);
        Object object2 = object;
        class_4588 class_45884 = ExtBufferBuilder.rusherhack$setLocalCoord(0.0f, 0.0f);
        Object object3 = object;
        class_4588 class_45885 = ExtBufferBuilder.rusherhack$setDimensions(f, f2);
        Object object4 = object;
        class_4588 class_45886 = ExtBufferBuilder.method_39415((int)n);
        Object object5 = object;
        class_4588 class_45887 = ExtBufferBuilder.rusherhack$setOutlineColor(n2);
        Object object6 = object;
        float f5 = (float)(d3 + d4);
        float f6 = (float)d2;
        class_4588 class_45888 = ExtBufferBuilder.method_70815((Matrix3x2fc)((Matrix3x2fc)class_45882), (float)f6, (float)f5);
        Object object7 = object;
        class_4588 class_45889 = ExtBufferBuilder.rusherhack$setLocalCoord(0.0f, (float)d4);
        Object object8 = object;
        class_4588 class_458810 = ExtBufferBuilder.rusherhack$setDimensions(f, f2);
        Object object9 = object;
        class_4588 class_458811 = ExtBufferBuilder.method_39415((int)n);
        Object object10 = object;
        class_4588 class_458812 = ExtBufferBuilder.rusherhack$setOutlineColor(n2);
        float f7 = (float)(d3 + d4);
        float f8 = (float)(d2 + d5);
        ExtBufferBuilder.method_70815((Matrix3x2fc)((Matrix3x2fc)class_45882), (float)f8, (float)f7);
        ExtBufferBuilder.rusherhack$setLocalCoord((float)d5, (float)d4);
        ExtBufferBuilder.rusherhack$setDimensions(f, f2);
        ExtBufferBuilder.method_39415((int)n);
        ExtBufferBuilder.rusherhack$setOutlineColor(n2);
        float f9 = (float)d3;
        float f10 = (float)(d2 + d5);
        ExtBufferBuilder.method_70815((Matrix3x2fc)((Matrix3x2fc)class_45882), (float)f10, (float)f9);
        ExtBufferBuilder.rusherhack$setLocalCoord((float)d5, 0.0f);
        ExtBufferBuilder.rusherhack$setDimensions(f, f2);
        ExtBufferBuilder.method_39415((int)n);
        ExtBufferBuilder.rusherhack$setOutlineColor(n2);
    }

    public Ъ() {
        class_11228 class_112282;
        class_11235 class_112352;
        class_11684 class_116842;
        int n;
        Ъ ъ;
        Ъ ъ2 = ъ = ъ7;
        Ъ ъ3 = ъ;
        Ъ ъ4 = ъ;
        int n2 = 2 & 5;
        ъ4.ȇ = n2;
        Object var10_3 = null;
        ъ4.ǹ = var10_3;
        int n3 = 3 ^ 3;
        ъ3.ɍ = n3;
        Object var12_5 = null;
        ъ3.ч = var12_5;
        Ъ ъ5 = ъ;
        ъ.ˢ = new class_11246();
        Ъ ъ6 = ъ;
        ъ.ŕ = new class_11661();
        ъ.ҋ = n = 5 >> 3;
        class_310 class_3102 = Globals.mc;
        class_4599 class_45992 = class_310.method_22940();
        Ъ ъ7 = class_4599.method_23000();
        class_11697 class_116972 = class_310.method_72703();
        class_310 class_3103 = Globals.mc;
        Ъ ъ8 = ъ;
        class_11684 class_116843 = class_116842;
        class_11684 class_116844 = class_116842;
        class_11661 class_116612 = ъ.ŕ;
        class_310 class_3104 = Globals.mc;
        class_776 class_7762 = class_310.method_1541();
        super((class_11661)Globals.mc, (class_776)class_310.method_22940(), (class_4597.class_4598)class_4599.method_23003(), (class_11697)Globals.mc, (class_4618)class_310.method_22940(), class_4599.method_23001(), Globals.mc.field_1772);
        class_7762.պ = ъ7;
        Ъ ъ9 = ъ;
        class_11246 class_112462 = ъ.ˢ;
        Ъ ъ10 = ъ;
        class_11684 class_116845 = ъ10.պ;
        super((class_4597.class_4598)Globals.mc, class_310.method_1561());
        super((class_11246)ъ7, (class_4597.class_4598)ъ10.ŕ, (class_11659)class_116845, (class_11684)class_112352, List.of(class_112352, new class_11238((class_4597.class_4598)ъ7), new class_11234((class_4597.class_4598)ъ7), new class_11233((class_4597.class_4598)ъ7, (class_11701)class_116972), new class_11237((class_4597.class_4598)ъ7, (class_11701)class_116972), new class_11236((class_4597.class_4598)ъ7)));
        class_112282.ǟ = class_112282;
    }

    private static /* synthetic */ void lambda$drawRoundedRectangle$2(Matrix3x2f object, double d2, double d3, double d4, double d5, double d6, float f, int n, int n2, class_4588 class_45882) {
        Matrix3x2f matrix3x2f = object;
        object = class_45882;
        class_45882 = matrix3x2f;
        object = (ExtBufferBuilder)object;
        ExtBufferBuilder extBufferBuilder = object;
        float f2 = (float)(d3 + d4);
        float f3 = (float)d2;
        class_4588 class_45883 = ExtBufferBuilder.method_70815((Matrix3x2fc)((Matrix3x2fc)class_45882), (float)f3, (float)f2);
        Object object2 = object;
        class_4588 class_45884 = ExtBufferBuilder.method_22913((float)0.0f, (float)0.0f);
        Object object3 = object;
        class_4588 class_45885 = ExtBufferBuilder.rusherhack$setDimensions((float)d5, (float)d4);
        Object object4 = object;
        class_4588 class_45886 = ExtBufferBuilder.rusherhack$setRadius((float)d6);
        Object object5 = object;
        class_4588 class_45887 = ExtBufferBuilder.method_75298((float)f);
        Object object6 = object;
        class_4588 class_45888 = ExtBufferBuilder.method_39415((int)n);
        Object object7 = object;
        class_4588 class_45889 = ExtBufferBuilder.rusherhack$setOutlineColor(n2);
        Object object8 = object;
        float f4 = (float)(d3 + d4);
        float f5 = (float)(d2 + d5);
        class_4588 class_458810 = ExtBufferBuilder.method_70815((Matrix3x2fc)((Matrix3x2fc)class_45882), (float)f5, (float)f4);
        Object object9 = object;
        class_4588 class_458811 = ExtBufferBuilder.method_22913((float)((float)d5), (float)0.0f);
        Object object10 = object;
        class_4588 class_458812 = ExtBufferBuilder.rusherhack$setDimensions((float)d5, (float)d4);
        Object object11 = object;
        class_4588 class_458813 = ExtBufferBuilder.rusherhack$setRadius((float)d6);
        Object object12 = object;
        class_4588 class_458814 = ExtBufferBuilder.method_75298((float)f);
        Object object13 = object;
        class_4588 class_458815 = ExtBufferBuilder.method_39415((int)n);
        Object object14 = object;
        class_4588 class_458816 = ExtBufferBuilder.rusherhack$setOutlineColor(n2);
        float f6 = (float)d3;
        float f7 = (float)(d2 + d5);
        ExtBufferBuilder.method_70815((Matrix3x2fc)((Matrix3x2fc)class_45882), (float)f7, (float)f6);
        ExtBufferBuilder.method_22913((float)((float)d5), (float)((float)d4));
        ExtBufferBuilder.rusherhack$setDimensions((float)d5, (float)d4);
        ExtBufferBuilder.rusherhack$setRadius((float)d6);
        ExtBufferBuilder.method_75298((float)f);
        ExtBufferBuilder.method_39415((int)n);
        ExtBufferBuilder.rusherhack$setOutlineColor(n2);
        float f8 = (float)d3;
        float f9 = (float)d2;
        ExtBufferBuilder.method_70815((Matrix3x2fc)((Matrix3x2fc)class_45882), (float)f9, (float)f8);
        ExtBufferBuilder.method_22913((float)0.0f, (float)((float)d4));
        ExtBufferBuilder.rusherhack$setDimensions((float)d5, (float)d4);
        ExtBufferBuilder.rusherhack$setRadius((float)d6);
        ExtBufferBuilder.method_75298((float)f);
        ExtBufferBuilder.method_39415((int)n);
        ExtBufferBuilder.rusherhack$setOutlineColor(n2);
    }

    @Override
    public void drawRectangle(double d2, double d3, double d4, double d5, float f, int n, int n2) {
        Ȼ ȼ;
        Matrix3x2f matrix3x2f;
        float f2 = f;
        Ъ ъ = this;
        Matrix3x2f matrix3x2f2 = matrix3x2f;
        ъ.ǹ((Matrix3x2fc)class_332.method_51448());
        Matrix3x2f matrix3x2f3 = matrix3x2f;
        Ȼ ȼ2 = ȼ;
        int n3 = n2;
        int n4 = n;
        float f3 = f2;
        double d6 = d4;
        double d7 = d5;
        double d8 = d3;
        double d9 = d2;
        Matrix3x2f matrix3x2f4 = matrix3x2f3;
        PipelineManager.Э((RenderPipeline)class_11231.method_70899(), (class_11231)ъ.ǹ, (class_332)ъ, Ъ.н(d2, d3, d4, d5), object -> Ъ.lambda$drawRectangle$1(matrix3x2f4, d9, d8, d7, d6, f3, n4, n3, (class_4588)object));
        Ȼ ȼ3 = ȼ;
        IMixinGuiGraphics iMixinGuiGraphics = (IMixinGuiGraphics)ъ.ǹ;
        class_11246 class_112462 = IMixinGuiGraphics.getGuiRenderState();
        class_11246.method_70919((class_11244)ȼ3);
    }

    @Override
    public boolean isBuilding() {
        return this.ȇ;
    }

    static {
        e = new HashMap(13);
        ɚ = new Ъ();
    }

    @Override
    public void popScissorBox() {
        int n;
        Ъ ъ = this;
        Ъ ъ2 = ъ;
        class_332 class_3322 = ъ.ǹ;
        class_332.method_44380();
        ((Ъ)class_3322).ҋ = n = ((Ъ)class_3322).ҋ - (2 ^ 3);
        if (ъ.ҋ < 0) {
            throw new IllegalStateException(τ.ˤ("{rnVtFnZoWrM=ArmZm"));
        }
    }

    /*
     * Exception decompiling
     */
    @Override
    public void drawGraphicRectangle(IGraphic var1, double var2, double var4, double var6, double var8, float var10, double var11) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl59 : RETURN - null : trying to set 0 previously set to 1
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

    private class_8030 н(double d2, double d3, double d4, double d5) {
        Ъ ъ = this;
        IMixinGuiGraphics iMixinGuiGraphics = (IMixinGuiGraphics)ъ.ǹ;
        class_332.class_8214 class_82142 = IMixinGuiGraphics.getScissorStack();
        class_8030 class_80302 = class_332.class_8214.method_70863();
        int n = class_3532.method_15357((double)d2);
        String[] stringArray = Ο.Ȝ();
        int n2 = class_3532.method_15357((double)d3);
        int n3 = class_3532.method_15384((double)(d2 + d4));
        int n4 = class_3532.method_15384((double)(d3 + d5));
        int n5 = n;
        class_8030 class_80303 = new class_8030(n5, n2, n3 - n5, n4 - n2);
        class_332 class_3322 = ъ.ǹ;
        class_8030 class_80304 = class_8030.method_71523((Matrix3x2fc)((Matrix3x2fc)class_332.method_51448()));
        if (class_80302 != null) {
            class_8030 class_80305 = class_80302;
            return class_8030.method_49701((class_8030)class_80304);
        }
        return class_80304;
    }

    @Override
    public void begin(class_332 class_3322, IFontRenderer iScissorable) {
        IScissorable iScissorable2;
        Ъ ъ = iScissorable2;
        iScissorable2 = iScissorable;
        IScissorable iScissorable3 = iScissorable = ъ;
        class_332 class_3323 = class_3322;
        class_332 class_3324 = class_3323;
        boolean bl = 2 & 5;
        IScissorable iScissorable4 = iScissorable2;
        Matrix3x2fStack matrix3x2fStack = class_332.method_51448();
        Ъ.ւ(class_3323, matrix3x2fStack, (IFontRenderer)iScissorable4, bl);
    }

    private static /* synthetic */ void lambda$drawEllipse$4(Matrix3x2f object, float f, float f2, float f3, float f4, float f5, int n, int n2, class_4588 class_45882) {
        Matrix3x2f matrix3x2f = object;
        object = class_45882;
        class_45882 = matrix3x2f;
        object = (ExtBufferBuilder)object;
        ExtBufferBuilder extBufferBuilder = object;
        float f6 = f2 + f3;
        float f7 = f;
        class_4588 class_45883 = ExtBufferBuilder.method_70815((Matrix3x2fc)((Matrix3x2fc)class_45882), (float)f7, (float)f6);
        Object object2 = object;
        class_4588 class_45884 = ExtBufferBuilder.method_22913((float)0.0f, (float)0.0f);
        Object object3 = object;
        class_4588 class_45885 = ExtBufferBuilder.rusherhack$setDimensions(f4, f3);
        Object object4 = object;
        class_4588 class_45886 = ExtBufferBuilder.method_75298((float)f5);
        Object object5 = object;
        class_4588 class_45887 = ExtBufferBuilder.method_39415((int)n);
        Object object6 = object;
        class_4588 class_45888 = ExtBufferBuilder.rusherhack$setOutlineColor(n2);
        Object object7 = object;
        float f8 = f2 + f3;
        float f9 = f + f4;
        class_4588 class_45889 = ExtBufferBuilder.method_70815((Matrix3x2fc)((Matrix3x2fc)class_45882), (float)f9, (float)f8);
        Object object8 = object;
        class_4588 class_458810 = ExtBufferBuilder.method_22913((float)f4, (float)0.0f);
        Object object9 = object;
        class_4588 class_458811 = ExtBufferBuilder.rusherhack$setDimensions(f4, f3);
        Object object10 = object;
        class_4588 class_458812 = ExtBufferBuilder.method_75298((float)f5);
        Object object11 = object;
        class_4588 class_458813 = ExtBufferBuilder.method_39415((int)n);
        Object object12 = object;
        class_4588 class_458814 = ExtBufferBuilder.rusherhack$setOutlineColor(n2);
        float f10 = f2;
        float f11 = f + f4;
        ExtBufferBuilder.method_70815((Matrix3x2fc)((Matrix3x2fc)class_45882), (float)f11, (float)f10);
        ExtBufferBuilder.method_22913((float)f4, (float)f3);
        ExtBufferBuilder.rusherhack$setDimensions(f4, f3);
        ExtBufferBuilder.method_75298((float)f5);
        ExtBufferBuilder.method_39415((int)n);
        ExtBufferBuilder.rusherhack$setOutlineColor(n2);
        float f12 = f2;
        float f13 = f;
        ExtBufferBuilder.method_70815((Matrix3x2fc)((Matrix3x2fc)class_45882), (float)f13, (float)f12);
        ExtBufferBuilder.method_22913((float)0.0f, (float)f3);
        ExtBufferBuilder.rusherhack$setDimensions(f4, f3);
        ExtBufferBuilder.method_75298((float)f5);
        ExtBufferBuilder.method_39415((int)n);
        ExtBufferBuilder.rusherhack$setOutlineColor(n2);
    }

    @Override
    public void scissorBox(double d2, double d3, double d4, double d5) {
        int n;
        Ъ ъ = this;
        Ъ ъ2 = ъ;
        class_332 class_3322 = ъ.ǹ;
        class_332.method_44379((int)class_3532.method_15357((double)d2), (int)class_3532.method_15357((double)d3), (int)class_3532.method_15384((double)(d2 + d4)), (int)class_3532.method_15384((double)(d3 + d5)));
        ((Ъ)class_3322).ҋ = n = ((Ъ)class_3322).ҋ + (3 & 5);
    }

    @Override
    public void queue(Runnable object) {
        Ъ ъ = object2;
        Object object2 = object;
        object = ъ;
    }

    @Override
    public void drawTriangle(double d2, double d3, double d4, double d5, float f, int n, int n2) {
        Ȼ ȼ;
        Matrix3x2f matrix3x2f;
        Ъ ъ = this;
        Matrix3x2f matrix3x2f2 = matrix3x2f;
        ъ.ǹ((Matrix3x2fc)class_332.method_51448());
        Matrix3x2f matrix3x2f3 = matrix3x2f;
        d5 = Math.toRadians(d5);
        double d6 = d4 / 2.0 * Math.sqrt(3.0) * 2.0 / 3.0;
        float f2 = (float)(d2 + d6 * Math.cos(d5 + 1.5707963267948966));
        float f3 = (float)(d3 - d6 * Math.sin(d5 + 1.5707963267948966));
        float f4 = (float)(d2 + d6 * Math.cos(d5 + 1.5707963267948966 + 2.0943951023931953));
        float f5 = (float)(d3 - d6 * Math.sin(d5 + 1.5707963267948966 + 2.0943951023931953));
        float f6 = (float)(d2 + d6 * Math.cos(d5 + 1.5707963267948966 + 4.1887902047863905));
        float f7 = (float)(d3 - d6 * Math.sin(d5 + 1.5707963267948966 + 4.1887902047863905));
        d2 = Math.min(f2, Math.min(f4, f6));
        d3 = Math.min(f3, Math.min(f5, f7));
        d5 = Math.max(f2, Math.max(f4, f6));
        d6 = Math.max(f3, Math.max(f5, f7));
        d5 -= d2;
        d6 -= d3;
        Ȼ ȼ2 = ȼ;
        float f8 = f7;
        float f9 = f6;
        float f10 = f5;
        float f11 = f4;
        int n3 = n2;
        int n4 = n;
        float f12 = f;
        double d7 = d4;
        float f13 = f3;
        float f14 = f2;
        Matrix3x2f matrix3x2f4 = matrix3x2f3;
        PipelineManager.Ĺ((RenderPipeline)class_11231.method_70899(), (class_11231)ъ.ǹ, (class_332)ъ, Ъ.н(d2, d3, d5, d6), object -> Ъ.lambda$drawTriangle$3(matrix3x2f4, f14, f13, d7, f12, n4, n3, f11, f10, f9, f8, (class_4588)object));
        Ȼ ȼ3 = ȼ;
        String[] stringArray = Ο.Ȝ();
        IMixinGuiGraphics iMixinGuiGraphics = (IMixinGuiGraphics)ъ.ǹ;
        class_11246 class_112462 = IMixinGuiGraphics.getGuiRenderState();
        class_11246.method_70919((class_11244)ȼ3);
        class_11246 class_112463 = class_112462;
        if (class_112463 != null) {
            Setting.Ǭ(false);
        }
    }

    private static /* synthetic */ void lambda$drawGraphicRectangle$6(Matrix3x2f matrix3x2f, double d2, double d3, float f, float f2, int n, double d4, float f3, double d5, float f4, class_4588 class_45882) {
        Matrix3x2f matrix3x2f2 = matrix3x2f;
        matrix3x2f = class_45882;
        class_45882 = matrix3x2f2;
        Matrix3x2f matrix3x2f3 = matrix3x2f;
        float f5 = (float)d3;
        float f6 = (float)d2;
        class_4588 class_45883 = class_4588.method_70815((Matrix3x2fc)((Matrix3x2fc)class_45882), (float)f6, (float)f5);
        class_4588 class_45884 = class_4588.method_22913((float)f, (float)f2);
        class_4588 class_45885 = class_4588.method_39415((int)n);
        Matrix3x2f matrix3x2f4 = matrix3x2f;
        float f7 = (float)(d3 + d4);
        float f8 = (float)d2;
        class_4588 class_45886 = class_4588.method_70815((Matrix3x2fc)((Matrix3x2fc)class_45882), (float)f8, (float)f7);
        class_4588 class_45887 = class_4588.method_22913((float)f, (float)f3);
        class_4588 class_45888 = class_4588.method_39415((int)n);
        Matrix3x2f matrix3x2f5 = matrix3x2f;
        float f9 = (float)(d3 + d4);
        float f10 = (float)(d2 + d5);
        class_4588 class_45889 = class_4588.method_70815((Matrix3x2fc)((Matrix3x2fc)class_45882), (float)f10, (float)f9);
        class_4588 class_458810 = class_4588.method_22913((float)f4, (float)f3);
        class_4588 class_458811 = class_4588.method_39415((int)n);
        float f11 = (float)d3;
        float f12 = (float)(d2 + d5);
        class_4588.method_70815((Matrix3x2fc)((Matrix3x2fc)class_45882), (float)f12, (float)f11);
        class_4588.method_22913((float)f4, (float)f2);
        class_4588.method_39415((int)n);
    }

    private static /* synthetic */ void lambda$drawGraphicRectangle$7(Matrix3x2f object, double d2, double d3, float f, float f2, double d4, double d5, double d6, int n, float f3, float f4, class_4588 class_45882) {
        Matrix3x2f matrix3x2f = object;
        object = class_45882;
        class_45882 = matrix3x2f;
        object = (ExtBufferBuilder)object;
        ExtBufferBuilder extBufferBuilder = object;
        float f5 = (float)d3;
        float f6 = (float)d2;
        class_4588 class_45883 = ExtBufferBuilder.method_70815((Matrix3x2fc)((Matrix3x2fc)class_45882), (float)f6, (float)f5);
        Object object2 = object;
        class_4588 class_45884 = ExtBufferBuilder.method_22913((float)f, (float)f2);
        Object object3 = object;
        class_4588 class_45885 = ExtBufferBuilder.rusherhack$setLocalCoord(0.0f, 0.0f);
        Object object4 = object;
        class_4588 class_45886 = ExtBufferBuilder.rusherhack$setDimensions((float)d4, (float)d5);
        Object object5 = object;
        class_4588 class_45887 = ExtBufferBuilder.rusherhack$setRadius((float)d6);
        Object object6 = object;
        class_4588 class_45888 = ExtBufferBuilder.method_39415((int)n);
        Object object7 = object;
        float f7 = (float)(d3 + d5);
        float f8 = (float)d2;
        class_4588 class_45889 = ExtBufferBuilder.method_70815((Matrix3x2fc)((Matrix3x2fc)class_45882), (float)f8, (float)f7);
        Object object8 = object;
        class_4588 class_458810 = ExtBufferBuilder.method_22913((float)f, (float)f3);
        Object object9 = object;
        class_4588 class_458811 = ExtBufferBuilder.rusherhack$setLocalCoord(0.0f, (float)d5);
        Object object10 = object;
        class_4588 class_458812 = ExtBufferBuilder.rusherhack$setDimensions((float)d4, (float)d5);
        Object object11 = object;
        class_4588 class_458813 = ExtBufferBuilder.rusherhack$setRadius((float)d6);
        Object object12 = object;
        class_4588 class_458814 = ExtBufferBuilder.method_39415((int)n);
        float f9 = (float)(d3 + d5);
        float f10 = (float)(d2 + d4);
        ExtBufferBuilder.method_70815((Matrix3x2fc)((Matrix3x2fc)class_45882), (float)f10, (float)f9);
        ExtBufferBuilder.method_22913((float)f4, (float)f3);
        ExtBufferBuilder.rusherhack$setLocalCoord((float)d4, (float)d5);
        ExtBufferBuilder.rusherhack$setDimensions((float)d4, (float)d5);
        ExtBufferBuilder.rusherhack$setRadius((float)d6);
        ExtBufferBuilder.method_39415((int)n);
        float f11 = (float)d3;
        float f12 = (float)(d2 + d4);
        ExtBufferBuilder.method_70815((Matrix3x2fc)((Matrix3x2fc)class_45882), (float)f12, (float)f11);
        ExtBufferBuilder.method_22913((float)f4, (float)f2);
        ExtBufferBuilder.rusherhack$setLocalCoord((float)d4, 0.0f);
        ExtBufferBuilder.rusherhack$setDimensions((float)d4, (float)d5);
        ExtBufferBuilder.rusherhack$setRadius((float)d6);
        ExtBufferBuilder.method_39415((int)n);
    }

    @Override
    public void begin(Matrix3x2fStack matrix3x2fStack, IFontRenderer iFontRenderer) {
        Ъ ъ = this;
        class_312 class_3122 = Globals.mc.field_1729;
        class_310 class_3102 = Globals.mc;
        int n = (int)class_312.method_68879((class_1041)class_310.method_22683());
        class_312 class_3123 = Globals.mc.field_1729;
        class_310 class_3103 = Globals.mc;
        int n2 = (int)class_312.method_68883((class_1041)class_310.method_22683());
        Ъ ъ2 = ъ;
        boolean bl = 3 & 5;
        IFontRenderer iFontRenderer2 = iFontRenderer;
        Matrix3x2fStack matrix3x2fStack2 = matrix3x2fStack;
        Ъ.ւ(new class_332(Globals.mc, ъ.ˢ, n, n2), matrix3x2fStack2, iFontRenderer2, bl);
    }

    @Override
    public void flushQueue() {
    }

    @Override
    public void drawRoundedRectangle(double d2, double d3, double d4, double d5, double d6, float f, int n, int n2) {
        Ȼ ȼ;
        Matrix3x2f matrix3x2f;
        float f2 = f;
        Ъ ъ = this;
        Matrix3x2f matrix3x2f2 = matrix3x2f;
        ъ.ǹ((Matrix3x2fc)class_332.method_51448());
        Matrix3x2f matrix3x2f3 = matrix3x2f;
        Ȼ ȼ2 = ȼ;
        int n3 = n2;
        int n4 = n;
        float f3 = f2;
        double d7 = d6;
        double d8 = d4;
        double d9 = d5;
        double d10 = d3;
        double d11 = d2;
        Matrix3x2f matrix3x2f4 = matrix3x2f3;
        PipelineManager.Ǫ((RenderPipeline)class_11231.method_70899(), (class_11231)ъ.ǹ, (class_332)ъ, Ъ.н(d2, d3, d4, d5), object -> Ъ.lambda$drawRoundedRectangle$2(matrix3x2f4, d11, d10, d9, d8, d7, f3, n4, n3, (class_4588)object));
        Ȼ ȼ3 = ȼ;
        IMixinGuiGraphics iMixinGuiGraphics = (IMixinGuiGraphics)ъ.ǹ;
        class_11246 class_112462 = IMixinGuiGraphics.getGuiRenderState();
        class_11246.method_70919((class_11244)ȼ3);
    }

    @Override
    public IFontRenderer getFontRenderer() {
        return this.ч;
    }

    private static /* synthetic */ void lambda$drawRectangle$1(Matrix3x2f object, double d2, double d3, double d4, double d5, float f, int n, int n2, class_4588 class_45882) {
        Matrix3x2f matrix3x2f = object;
        object = class_45882;
        class_45882 = matrix3x2f;
        object = (ExtBufferBuilder)object;
        ExtBufferBuilder extBufferBuilder = object;
        float f2 = (float)(d3 + d4);
        float f3 = (float)d2;
        class_4588 class_45883 = ExtBufferBuilder.method_70815((Matrix3x2fc)((Matrix3x2fc)class_45882), (float)f3, (float)f2);
        Object object2 = object;
        class_4588 class_45884 = ExtBufferBuilder.method_22913((float)0.0f, (float)0.0f);
        Object object3 = object;
        class_4588 class_45885 = ExtBufferBuilder.rusherhack$setDimensions((float)d5, (float)d4);
        Object object4 = object;
        class_4588 class_45886 = ExtBufferBuilder.method_75298((float)f);
        Object object5 = object;
        class_4588 class_45887 = ExtBufferBuilder.method_39415((int)n);
        Object object6 = object;
        class_4588 class_45888 = ExtBufferBuilder.rusherhack$setOutlineColor(n2);
        Object object7 = object;
        float f4 = (float)(d3 + d4);
        float f5 = (float)(d2 + d5);
        class_4588 class_45889 = ExtBufferBuilder.method_70815((Matrix3x2fc)((Matrix3x2fc)class_45882), (float)f5, (float)f4);
        Object object8 = object;
        class_4588 class_458810 = ExtBufferBuilder.method_22913((float)((float)d5), (float)0.0f);
        Object object9 = object;
        class_4588 class_458811 = ExtBufferBuilder.rusherhack$setDimensions((float)d5, (float)d4);
        Object object10 = object;
        class_4588 class_458812 = ExtBufferBuilder.method_75298((float)f);
        Object object11 = object;
        class_4588 class_458813 = ExtBufferBuilder.method_39415((int)n);
        Object object12 = object;
        class_4588 class_458814 = ExtBufferBuilder.rusherhack$setOutlineColor(n2);
        float f6 = (float)d3;
        float f7 = (float)(d2 + d5);
        ExtBufferBuilder.method_70815((Matrix3x2fc)((Matrix3x2fc)class_45882), (float)f7, (float)f6);
        ExtBufferBuilder.method_22913((float)((float)d5), (float)((float)d4));
        ExtBufferBuilder.rusherhack$setDimensions((float)d5, (float)d4);
        ExtBufferBuilder.method_75298((float)f);
        ExtBufferBuilder.method_39415((int)n);
        ExtBufferBuilder.rusherhack$setOutlineColor(n2);
        float f8 = (float)d3;
        float f9 = (float)d2;
        ExtBufferBuilder.method_70815((Matrix3x2fc)((Matrix3x2fc)class_45882), (float)f9, (float)f8);
        ExtBufferBuilder.method_22913((float)0.0f, (float)((float)d4));
        ExtBufferBuilder.rusherhack$setDimensions((float)d5, (float)d4);
        ExtBufferBuilder.method_75298((float)f);
        ExtBufferBuilder.method_39415((int)n);
        ExtBufferBuilder.rusherhack$setOutlineColor(n2);
    }

    @Override
    public void begin(Matrix3x2fStack object) {
        Ъ ъ = ъ2;
        Ъ ъ2 = object;
        Object object2 = object = ъ;
        ű ű2 = ű.ͱ;
        Ъ.begin((Matrix3x2fStack)ъ2, (IFontRenderer)ű2);
    }

    private static IllegalStateException a(IllegalStateException illegalStateException) {
        return illegalStateException;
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

    private static /* synthetic */ void lambda$wrap$4(Matrix3x2f matrix3x2f, double d2, double d3, float f, float f2, int n, double d4, float f3, double d5, float f4, Object object) {
        Ъ.lambda$drawGraphicRectangle$6(matrix3x2f, d2, d3, f, f2, n, d4, f3, d5, f4, (class_4588)object);
    }

    private static /* synthetic */ void lambda$wrap$5(Matrix3x2f matrix3x2f, double d2, double d3, float f, float f2, double d4, double d5, double d6, int n, float f3, float f4, Object object) {
        Ъ.lambda$drawGraphicRectangle$7(matrix3x2f, d2, d3, f, f2, d4, d5, d6, n, f3, f4, (class_4588)object);
    }
}

