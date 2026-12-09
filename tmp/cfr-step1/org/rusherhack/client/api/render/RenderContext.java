/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 *  net.minecraft.class_332
 *  org.joml.Matrix3x2fStack
 */
package org.rusherhack.client.api.render;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import net.minecraft.class_151;
import net.minecraft.class_332;
import org.joml.Matrix3x2fStack;

public final class RenderContext
extends Record {
    private final class_332 Ѩ;
    private final float N;
    private static String Ԣ;

    public RenderContext(class_332 class_3322, float f) {
        RenderContext renderContext;
        float f2 = f;
        RenderContext renderContext2 = renderContext = this;
        renderContext2.Ѩ = class_3322;
        renderContext2.N = f2;
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{RenderContext.class, "Ѩ;N", "Ѩ", "N"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        RenderContext renderContext = object2;
        Object object2 = object;
        object = renderContext;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{RenderContext.class, "Ѩ;N", "Ѩ", "N"}, object, object2);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{RenderContext.class, "Ѩ;N", "Ѩ", "N"}, this);
    }

    /*
     * Exception decompiling
     */
    public static String $(String var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl46 : IFLT - null : trying to set 4 previously set to 2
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

    public class_332 graphics() {
        return this.Ѩ;
    }

    public Matrix3x2fStack pose() {
        class_332 class_3322 = this.Ѩ;
        return class_332.method_51448();
    }

    public float partialTicks() {
        return this.N;
    }

    public static void ĉ(String string) {
        Ԣ = string;
    }

    public static String Д() {
        return Ԣ;
    }

    static {
        if (RenderContext.Д() == null) {
            RenderContext.ĉ("INkfib");
        }
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }
}

