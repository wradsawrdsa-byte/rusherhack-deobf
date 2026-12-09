/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 */
package org.rusherhack.client.impl;

import net.minecraft.class_151;
import org.rusherhack.client.impl.Ș;
import org.rusherhack.client.impl.Ң;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;

public final class ȷ
extends BooleanSetting {
    public final /* synthetic */ Ң Ȅ;

    @Override
    public void setValue(Object object) {
        ȷ ȷ2 = object2;
        Object object2 = object;
        Object object3 = object = ȷ2;
        ȷ.ώ((Boolean)object2);
    }

    public ȷ(Ң ң, String string, Boolean object) {
        ȷ ȷ2 = object2;
        Object object2 = object;
        object = ȷ2;
        ((ȷ)object).Ȅ = ң;
        ((BooleanSetting)object)(string, (Boolean)object2);
    }

    /*
     * Exception decompiling
     */
    public void ώ(Boolean var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl23 : INVOKESTATIC - null : trying to set 9 previously set to 6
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

    private static /* synthetic */ boolean lambda$setValue$0(BooleanSetting booleanSetting) {
        int n = Ș.Ō();
        BooleanSetting booleanSetting2 = booleanSetting;
        Boolean bl = (Boolean)Setting.getValue();
        if (!Boolean.booleanValue()) {
            return (3 & 5) != 0;
        }
        return false;
    }

    private static class_151 c(class_151 class_1512) {
        return class_1512;
    }
}

