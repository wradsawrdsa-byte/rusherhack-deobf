/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 *  org.rusherhack.client.api.render.RenderContext
 *  org.rusherhack.client.api.render.graphic.IGraphic
 *  org.rusherhack.client.impl.Ĩ
 *  org.rusherhack.client.impl.Ǧ
 *  org.rusherhack.client.impl.Չ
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

public final class о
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

    public double ƣ() {
        return 12.0;
    }

    public double Ө() {
        return 12.0;
    }

    public boolean mouseClicked(double d, double d2, int n) {
        о о2;
        boolean bl = Ĩ.З();
        int n2 = n;
        о о3 = о2 = this;
        Function<Ǧ, Boolean> function = о3.Ǡ;
        Boolean bl2 = (Boolean)Function.apply(о3.в);
        if (Boolean.booleanValue()) {
            long l;
            о2.ҋ = l = System.currentTimeMillis();
        }
        return true;
    }

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    public о(Չ չ, String string, double d, double d2, Չ չ2, Ǧ ǧ, Function function, IGraphic object) {
        long l;
        о о2 = о3;
        о о3 = object;
        Object object2 = object = о2;
        Object object3 = object;
        Object object4 = object;
        super(չ, d2, չ2);
        ((о)((Object)object4)).ҋ = l = 0L;
        object4.Ć = string;
        object3.ʥ = d;
        object3.в = ǧ;
        object2.Ǡ = function;
        object2.Ƹ = о3;
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }
}

