/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 */
package org.rusherhack.client.impl;

import net.minecraft.class_151;
import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.impl.ҿ_0;

/*
 * Renamed from org.rusherhack.client.impl.ó
 */
public abstract class ó_0
extends ElementBase
implements IRenderable2D {
    private int а;
    private final ҿ_0 Ӫ;

    /*
     * Exception decompiling
     */
    public void Ɠ(IRenderer2D var1, boolean var2, double var3, int var5) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl51 : RETURN - null : trying to set 0 previously set to 3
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

    public abstract void ц();

    @Override
    public IFontRenderer getFontRenderer() {
        ҿ_0 ҿ_02 = this.Ӫ;
        return IRenderable2D.getFontRenderer();
    }

    @Override
    public IRenderer2D getRenderer() {
        ҿ_0 ҿ_02 = this.Ӫ;
        return IRenderable2D.getRenderer();
    }

    public ó_0(ҿ_0 elementBase) {
        int n;
        ó_0 ó_02 = elementBase2;
        ElementBase elementBase2 = elementBase;
        ElementBase elementBase3 = elementBase = ó_02;
        ((ó_0)elementBase3).а = n = 3 >> 1;
        ((ó_0)elementBase3).Ӫ = elementBase2;
    }

    public boolean ϕ() {
        return (2 & 5) != 0;
    }

    private static class_151 b(class_151 class_1512) {
        return class_1512;
    }
}

