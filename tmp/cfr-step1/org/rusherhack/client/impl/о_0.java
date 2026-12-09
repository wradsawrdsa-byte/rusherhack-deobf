/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 */
package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import net.minecraft.class_151;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.graphic.IGraphic;
import org.rusherhack.client.impl.Ĩ;
import org.rusherhack.client.impl.Ǧ;
import org.rusherhack.client.impl.Չ;

/*
 * Renamed from org.rusherhack.client.impl.о
 */
public final class о_0
extends Ĩ {
    private final IGraphic Ƹ;
    private final Ǧ в;
    private final double ʥ;
    private final String Ć;
    private final Function<Ǧ, Boolean> Ǡ;
    private long ҋ;
    private static final Map f = new HashMap(13);

    /*
     * Exception decompiling
     */
    @Override
    public void render(RenderContext var1, double var2, double var4) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl119 : RETURN - null : trying to set 14 previously set to 15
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
    public boolean isHovered(double var1, double var3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl99 : ICONST_0 - null : trying to set 4 previously set to 6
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
    public double ƣ() {
        return 12.0;
    }

    @Override
    public double Ө() {
        return 12.0;
    }

    @Override
    public boolean mouseClicked(double d2, double d3, int n) {
        о_0 о_02;
        boolean bl = Ĩ.З();
        int n2 = n;
        о_0 о_03 = о_02 = this;
        Function<Ǧ, Boolean> function = о_03.Ǡ;
        Boolean bl2 = (Boolean)Function.apply(о_03.в);
        if (Boolean.booleanValue()) {
            long l;
            о_02.ҋ = l = System.currentTimeMillis();
        }
        return true;
    }

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    public о_0(Չ չ, String string, double d2, double d3, Չ չ2, Ǧ ǧ, Function function, IGraphic object) {
        long l;
        о_0 о_02 = object2;
        Object object2 = object;
        Object object3 = object = о_02;
        Object object4 = object;
        Object object5 = object;
        ((Ĩ)object)(չ, d3, չ2);
        ((о_0)object5).ҋ = l = 0L;
        ((о_0)object5).Ć = string;
        ((о_0)object4).ʥ = d2;
        ((о_0)object4).в = ǧ;
        ((о_0)object3).Ǡ = function;
        ((о_0)object3).Ƹ = object2;
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }
}

