/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 */
package org.rusherhack.client.impl;

import net.minecraft.class_151;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.impl.ð_0;
import org.rusherhack.client.impl.ʎ;
import org.rusherhack.client.impl.ъ_0;
import org.rusherhack.client.impl.Ѩ;

public final class ɫ
extends ъ_0 {
    private ð_0 ȍ;

    /*
     * Exception decompiling
     */
    @Override
    public void ц() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl48 : ALOAD - null : trying to set 4 previously set to 5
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
    public String ɤ() {
        ð_0 ð_02 = this.ȍ;
        return PanelBase.getDisplayName();
    }

    public ɫ(ʎ ʎ2, ð_0 elementBase) {
        ɫ ɫ2 = elementBase2;
        ElementBase elementBase2 = elementBase;
        ElementBase elementBase3 = elementBase = ɫ2;
        super(ʎ2);
        Object var9_3 = null;
        ((ɫ)elementBase3).ȍ = var9_3;
        ElementBase elementBase4 = elementBase2;
        ((ɫ)elementBase3).ȍ = elementBase4;
    }

    @Override
    public boolean ϕ() {
        int[] nArray = Ѩ.l();
        ð_0 ð_02 = this.ȍ;
        if (!PanelBase.isHidden()) {
            return 3 >> 1;
        }
        return false;
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }
}

