/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 */
package org.rusherhack.client.impl;

import net.minecraft.class_151;
import org.rusherhack.client.impl.Ê;
import org.rusherhack.client.impl.ə_0;
import org.rusherhack.client.impl.դ;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.MathUtils;

public final class Η {
    public final /* synthetic */ Ê þ;
    public դ ʗ;
    public դ ʢ;
    public double Ͳ;
    public double Ѫ;

    public void ķ(long l, float f) {
        double d2;
        դ դ2;
        դ դ3;
        Setting[] settingArray = ə_0.ʋ();
        float f2 = f;
        Η η = this;
        if (η.ʗ.Ҟ < 0.0) {
            double d3;
            η.ʗ.Ҟ = d3 = 1000.0;
        }
        if (η.ʗ.ɶ < 0.0) {
            double d4;
            η.ʗ.ɶ = d4 = 1000.0;
        }
        if (η.ʗ.Ҟ > 1000.0) {
            double d5;
            η.ʗ.Ҟ = d5 = 0.0;
        }
        if (η.ʗ.ɶ > 1000.0) {
            double d6;
            η.ʗ.ɶ = d6 = 0.0;
        }
        l = System.currentTimeMillis() - l;
        Η η2 = η;
        Η η3 = η2;
        Η η4 = η2;
        double d7 = η2.Ͳ / 50.0 * (double)l;
        η2.ʗ = դ3 = new դ(η.ʗ.Ҟ % 1001.0, η.ʗ.ɶ % 1001.0);
        ((Η)((Object)η.ʢ)).ʗ = դ2 = դ.N(դ.ʋ(d7));
        η2.Ͳ = d2 = MathUtils.interpolate(((Η)((Object)η.ʗ)).Ѫ, η.Ͳ, f2);
    }

    /*
     * Exception decompiling
     */
    public void Է(int var1, int var2, float var3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl126 : ALOAD_1 - null : trying to set 2 previously set to 10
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

    public Η ҿ(double d2) {
        double d3;
        this.Ѫ = d3 = d2;
        return this;
    }

    public Η ʭ(դ object) {
        Object object2;
        Η η = object3;
        Object object3 = object;
        object = η;
        ((Η)object).ʢ = object2 = object3;
        return object;
    }

    public Η(Ê ê, դ object) {
        Object object2;
        Η η = object3;
        Object object3 = object;
        object = η;
        ((Η)object).þ = ê;
        object();
        ((Η)object).ʗ = object2 = object3;
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }
}

