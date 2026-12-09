/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.pipeline.RenderPipeline
 *  net.minecraft.class_11231
 *  net.minecraft.class_11244
 *  net.minecraft.class_151
 *  net.minecraft.class_4588
 *  net.minecraft.class_8030
 *  org.joml.Matrix3x2f
 */
package org.rusherhack.client.impl.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import net.minecraft.class_11231;
import net.minecraft.class_11244;
import net.minecraft.class_151;
import net.minecraft.class_4588;
import net.minecraft.class_8030;
import org.joml.Matrix3x2f;
import org.rusherhack.client.impl.render.ǿ;

public final class Γ
extends Record
implements class_11244 {
    private final class_8030 ǰ;
    private final class_11231 ω;
    private final float ê;
    private final float ɭ;
    private final class_8030 Ƌ;
    private final int ɋ;
    private final RenderPipeline Ƙ;
    private final float č;
    private final ǿ Ͱ;
    private final float ȵ;
    private final boolean ɩ;
    private final int ʁ;
    private final int Ŀ;
    private final Matrix3x2f Ϸ;
    private final int Տ;

    public ǿ Ľ() {
        return this.Ͱ;
    }

    public class_8030 comp_4069() {
        return this.ǰ;
    }

    public Γ(RenderPipeline renderPipeline, class_11231 class_112312, class_8030 class_80302, class_8030 class_80303, Matrix3x2f matrix3x2f, ǿ ǿ2, float f, float f2, int n, boolean bl, float f3, float f4, int n2, int n3, int n4) {
        Γ γ2;
        int n5 = n4;
        Γ γ3 = γ2 = this;
        Γ γ4 = γ2;
        Γ γ5 = γ2;
        Γ γ6 = γ2;
        Γ γ7 = γ2;
        Γ γ8 = γ2;
        Γ γ9 = γ2;
        γ2.Ƙ = renderPipeline;
        γ9.ω = class_112312;
        γ9.ǰ = class_80302;
        γ8.Ƌ = class_80303;
        γ8.Ϸ = matrix3x2f;
        γ7.Ͱ = ǿ2;
        γ7.ȵ = f;
        γ6.ɭ = f2;
        γ6.Տ = n;
        γ5.ɩ = bl;
        γ5.ê = f3;
        γ4.č = f4;
        γ4.Ŀ = n2;
        γ3.ɋ = n3;
        γ3.ʁ = n5;
    }

    public Matrix3x2f ƙ() {
        return this.Ϸ;
    }

    public int ԛ() {
        return this.ɋ;
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{Γ.class, "Ƙ;ω;ǰ;Ƌ;Ϸ;Ͱ;ȵ;ɭ;Տ;ɩ;ê;č;Ŀ;ɋ;ʁ", "Ƙ", "ω", "ǰ", "Ƌ", "Ϸ", "Ͱ", "ȵ", "ɭ", "Տ", "ɩ", "ê", "č", "Ŀ", "ɋ", "ʁ"}, this);
    }

    public float ʩ() {
        return this.ɭ;
    }

    public float ϓ() {
        return this.ê;
    }

    public boolean փ() {
        return this.ɩ;
    }

    public class_8030 comp_4274() {
        return this.Ƌ;
    }

    public float Ӭ() {
        return this.ȵ;
    }

    /*
     * Exception decompiling
     */
    public void method_70917(class_4588 var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl49 : ALOAD_1 - null : trying to set 0 previously set to 1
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

    public int Ɨ() {
        return this.ʁ;
    }

    public int Τ() {
        return this.Ŀ;
    }

    public float ӡ() {
        return this.č;
    }

    public int œ() {
        return this.Տ;
    }

    @Override
    public final boolean equals(Object object) {
        Γ γ2 = object2;
        Object object2 = object;
        object = γ2;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{Γ.class, "Ƙ;ω;ǰ;Ƌ;Ϸ;Ͱ;ȵ;ɭ;Տ;ɩ;ê;č;Ŀ;ɋ;ʁ", "Ƙ", "ω", "ǰ", "Ƌ", "Ϸ", "Ͱ", "ȵ", "ɭ", "Տ", "ɩ", "ê", "č", "Ŀ", "ɋ", "ʁ"}, object, object2);
    }

    public class_11231 comp_4056() {
        return this.ω;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{Γ.class, "Ƙ;ω;ǰ;Ƌ;Ϸ;Ͱ;ȵ;ɭ;Տ;ɩ;ê;č;Ŀ;ɋ;ʁ", "Ƙ", "ω", "ǰ", "Ƌ", "Ϸ", "Ͱ", "ȵ", "ɭ", "Տ", "ɩ", "ê", "č", "Ŀ", "ɋ", "ʁ"}, this);
    }

    public RenderPipeline comp_4055() {
        return this.Ƙ;
    }

    /*
     * Exception decompiling
     */
    private void Ȃ(class_4588 var1, float var2, float var3, int var4) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl10 : INVOKESTATIC - null : trying to set 29 previously set to 3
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
}

