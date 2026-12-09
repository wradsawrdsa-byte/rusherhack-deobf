/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.pipeline.RenderPipeline
 *  net.minecraft.class_10799
 *  net.minecraft.class_151
 *  net.minecraft.class_1799
 *  net.minecraft.class_2960
 *  net.minecraft.class_327
 *  net.minecraft.class_332
 *  net.minecraft.class_3872
 *  net.minecraft.class_3872$class_3931
 *  net.minecraft.class_5348
 *  org.joml.Matrix3x2f
 *  org.joml.Matrix3x2fStack
 */
package org.rusherhack.client.impl;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_10799;
import net.minecraft.class_151;
import net.minecraft.class_1799;
import net.minecraft.class_2960;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_3872;
import net.minecraft.class_5348;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.impl.ͼ;
import org.rusherhack.client.impl.ӭ;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;

/*
 * Exception performing whole class analysis ignored.
 */
public final class Ӷ
extends ͼ {
    public final /* synthetic */ ӭ ҿ;
    private static final Map e = new HashMap(13);

    @Override
    public float ѯ() {
        NumberSetting<Float> numberSetting = this.ҿ.Я;
        Float f = (Float)Setting.getValue();
        return Float.floatValue();
    }

    /*
     * Exception decompiling
     */
    private static /* synthetic */ boolean lambda$new$0(ӭ var0, class_1799 var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl69 : ICONST_1 - null : trying to set 5 previously set to 6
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

    public int method_32664(class_327 object) {
        Ӷ ӷ = ӷ2;
        Ӷ ӷ2 = object;
        object = ӷ;
        float f = 145.0f;
        return (int)(object * Ӷ.ѯ());
    }

    @Override
    public void դ(class_332 class_3322, Matrix3x2fStack object, double d2, double d3, double d4, double d5) {
        Object ӷ2;
        Ӷ ӷ = ӷ2;
        ӷ2 = object;
        Object object2 = object = ӷ;
        Object object3 = object2;
        Object object4 = object2;
        class_3872.class_3931 class_39312 = class_3872.class_3931.method_17562((class_1799)ͼ.Υ());
        float f = Ӷ.ѯ();
        Object object5 = ӷ2;
        Matrix3x2fStack matrix3x2fStack = Matrix3x2fStack.pushMatrix();
        Object object6 = ӷ2;
        Matrix3x2f matrix3x2f = Matrix3x2fStack.translate((float)((float)d2), (float)((float)d3));
        Object object7 = ӷ2;
        float f2 = f;
        Matrix3x2f matrix3x2f2 = Matrix3x2fStack.scale((float)f2, (float)f2);
        Object object8 = ӷ2;
        float f3 = 16.0f;
        int n = 256;
        int n2 = 256;
        int n3 = 180;
        int n4 = 145;
        float f4 = 1.0f;
        float f5 = 20.0f;
        int n5 = 3 >> 2;
        int n6 = 2 & 5;
        class_2960 class_29602 = class_3872.field_17117;
        class_332.method_25290((RenderPipeline)class_10799.field_56883, (class_2960)class_29602, (int)n6, (int)n5, (float)f5, (float)f4, (int)n4, (int)n3, (int)n2, (int)n);
        Matrix3x2f matrix3x2f3 = Matrix3x2fStack.translate((float)class_3322, (float)14.0f);
        class_327 cfr_ignored_0 = Globals.mc.field_1772;
        boolean bl = 3 ^ 3;
        int n7 = Color.getRGB();
        Color color = Color.BLACK;
        boolean bl2 = bl;
        boolean bl3 = bl;
        int n8 = 113;
        class_332.method_51440((class_327)((class_327)class_3872.class_3931.method_17563((int)(3 & 4))), (class_5348)((class_5348)n8), (int)(bl3 ? 1 : 0), (int)(bl2 ? 1 : 0), (int)color, (int)n7, (boolean)bl);
        Matrix3x2fStack.popMatrix();
    }

    public int method_32661(class_327 object) {
        Ӷ ӷ = ӷ2;
        Ӷ ӷ2 = object;
        object = ӷ;
        float f = 180.0f;
        return (int)(object * Ӷ.ѯ()) + (4 ^ 5);
    }

    public Ӷ(ӭ object) {
        Ӷ ӷ = object2;
        Object object2 = object;
        object = ӷ;
        ((Ӷ)object).ҿ = object2;
        Object object3 = object2;
        ((ͼ)object)(arg_0 -> Ӷ.lambda$wrap$0((ӭ)object3, arg_0));
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static /* synthetic */ boolean lambda$wrap$0(ӭ ӭ2, Object object) {
        return Ӷ.lambda$new$0(ӭ2, (class_1799)object);
    }
}

