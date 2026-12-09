/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.pipeline.RenderPipeline
 *  net.minecraft.class_12247$class_12338
 *  net.minecraft.class_151
 *  net.minecraft.class_1921
 *  net.minecraft.class_2960
 *  net.minecraft.class_4588
 *  net.minecraft.class_4618
 */
package org.rusherhack.client.impl.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import java.util.HashMap;
import java.util.function.BiFunction;
import net.minecraft.class_12247;
import net.minecraft.class_151;
import net.minecraft.class_1921;
import net.minecraft.class_2960;
import net.minecraft.class_4588;
import net.minecraft.class_4618;
import org.rusherhack.client.impl.render.Į;

public final class Ӑ
extends class_4618 {
    private final HashMap<class_1921, class_1921> Ņ;
    private final BiFunction<class_2960, Boolean, class_1921> ƪ;

    public Ӑ() {
        this(Į.ɑ);
    }

    private /* synthetic */ class_1921 lambda$getOutlineRenderType$0(class_1921 class_19212, class_12247.class_12338 object) {
        Ӑ ӑ = ӑ2;
        Ӑ ӑ2 = object;
        object = ӑ;
        BiFunction<class_2960, Boolean, class_1921> biFunction = ((Ӑ)((Object)object)).ƪ;
        Ӑ ӑ3 = ӑ2;
        class_2960 class_29602 = class_12247.class_12338.comp_5228();
        class_1921 class_19213 = class_19212;
        return (class_1921)BiFunction.apply(class_1921.method_73243(), RenderPipeline.isCull());
    }

    /*
     * Exception decompiling
     */
    private class_1921 Ҁ(class_1921 var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl80 : CHECKCAST - null : trying to set 8 previously set to 10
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
    public class_4588 method_73477(class_1921 var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl17 : CHECKCAST - null : trying to set 1 previously set to 2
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

    public Ӑ(BiFunction<class_2960, Boolean, class_1921> object) {
        Ӑ ӑ = object2;
        Object object2 = object;
        object = ӑ;
        Object object3 = object;
        ((Ӑ)((Object)object)).Ņ = new HashMap();
        ((Ӑ)((Object)object)).ƪ = object2;
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static /* synthetic */ class_1921 lambda$wrap$0(Ӑ ӑ, class_1921 class_19212, Object object) {
        return ӑ.lambda$getOutlineRenderType$0(class_19212, (class_12247.class_12338)object);
    }
}

