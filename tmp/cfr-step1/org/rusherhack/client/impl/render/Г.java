/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.pipeline.RenderPipeline
 *  net.minecraft.class_11231
 *  net.minecraft.class_11244
 *  net.minecraft.class_4588
 *  net.minecraft.class_8030
 *  org.joml.Matrix3x2f
 */
package org.rusherhack.client.impl.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;
import net.minecraft.class_11231;
import net.minecraft.class_11244;
import net.minecraft.class_4588;
import net.minecraft.class_8030;
import org.joml.Matrix3x2f;
import org.rusherhack.client.impl.render.Ј;

public final class Г
extends Record
implements class_11244 {
    private final class_8030 ơ;
    private final RenderPipeline Ў;
    private final class_8030 ҟ;
    private final class_11231 ɦ;
    private final int η;
    private final List<Ј> Β;
    private final Matrix3x2f Ǐ;
    private final int ұ;

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{Г.class, "Ў;ɦ;ơ;ҟ;Ǐ;ұ;η;Β", "Ў", "ɦ", "ơ", "ҟ", "Ǐ", "ұ", "η", "Β"}, this);
    }

    public int ȫ() {
        return this.ұ;
    }

    @Override
    public final boolean equals(Object object) {
        Г г = object2;
        Object object2 = object;
        object = г;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{Г.class, "Ў;ɦ;ơ;ҟ;Ǐ;ұ;η;Β", "Ў", "ɦ", "ơ", "ҟ", "Ǐ", "ұ", "η", "Β"}, object, object2);
    }

    public class_8030 comp_4274() {
        return this.ҟ;
    }

    public class_8030 comp_4069() {
        return this.ơ;
    }

    public Г(RenderPipeline renderPipeline, class_11231 class_112312, class_8030 class_80302, class_8030 class_80303, Matrix3x2f matrix3x2f, int n, int n2, List<Ј> object) {
        Г г = object2;
        Object object2 = object;
        Object object3 = object = г;
        Object object4 = object;
        Object object5 = object;
        Object object6 = object;
        ((Record)object)();
        ((Г)object6).Ў = renderPipeline;
        ((Г)object6).ɦ = class_112312;
        ((Г)object5).ơ = class_80302;
        ((Г)object5).ҟ = class_80303;
        ((Г)object4).Ǐ = matrix3x2f;
        ((Г)object4).ұ = n;
        ((Г)object3).η = n2;
        ((Г)object3).Β = object2;
    }

    /*
     * Exception decompiling
     */
    public void method_70917(class_4588 var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl9 : INVOKESTATIC - null : trying to set 33 previously set to 2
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

    public Matrix3x2f Һ() {
        return this.Ǐ;
    }

    public int ʑ() {
        return this.η;
    }

    public RenderPipeline comp_4055() {
        return this.Ў;
    }

    public class_11231 comp_4056() {
        return this.ɦ;
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{Г.class, "Ў;ɦ;ơ;ҟ;Ǐ;ұ;η;Β", "Ў", "ɦ", "ơ", "ҟ", "Ǐ", "ұ", "η", "Β"}, this);
    }

    public List<Ј> ɼ() {
        return this.Β;
    }
}

