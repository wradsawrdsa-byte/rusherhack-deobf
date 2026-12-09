/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import net.minecraft.class_151;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.Ĩ;
import org.rusherhack.client.impl.ŝ_0;
import org.rusherhack.client.impl.Չ;
import org.rusherhack.core.interfaces.IClickable;

public final class Ԙ
extends Ĩ {
    public double ȷ;
    public final float ӂ;
    public double ώ;
    public boolean ʓ;

    @Override
    public boolean mouseClicked(double d2, double d3, int n) {
        int n2 = n;
        Ԙ ԙ = this;
        int n3 = 4 ^ 5;
        ԙ.ʓ = n3;
        super.mouseClicked(d2, d3, n2);
        return (4 ^ 5) != 0;
    }

    @Override
    public double ƣ() {
        return this.ӂ;
    }

    @Override
    public void mouseReleased(double d2, double d3, int n) {
        int n2 = n;
        Ԙ ԙ = this;
        int n3 = 2 & 5;
        ԙ.ʓ = n3;
    }

    /*
     * Exception decompiling
     */
    @Override
    public void render(RenderContext var1, double var2, double var4) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl137 : ALOAD_1 - null : trying to set 2 previously set to 7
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

    public double[] Ŗ() {
        boolean bl = Ĩ.З();
        Ԙ ԙ = object4;
        Object object = object4 = ((Ĩ)ԙ).Ƣ.Ȏ;
        if (ColorSetting.isRainbow()) {
            Object object2 = object4;
            int n = ColorSetting.getRed();
            Object object3 = object4;
            Object object4 = Color.RGBtoHSB(ColorSetting.getGreen(), (int)object4, ColorSetting.getBlue(), null);
            double[] dArray = new double[2];
            dArray[5 >> 3] = ԙ.ӂ * object4[4 ^ 5];
            dArray[3 >> 1] = ԙ.ӂ * (1.0f - object4[2]);
            return dArray;
        }
        double[] dArray = new double[2];
        dArray[3 >> 2] = ԙ.ώ;
        dArray[3 & 5] = ԙ.ȷ;
        return dArray;
    }

    public Ԙ(Չ չ, int n, Չ iClickable) {
        double d2;
        Ԙ ԙ = iClickable2;
        IClickable iClickable2 = iClickable;
        IClickable iClickable3 = iClickable = ԙ;
        IClickable iClickable4 = iClickable;
        super(չ, n, (Չ)iClickable2);
        int n2 = 3 ^ 3;
        ((Ԙ)iClickable4).ʓ = n2;
        ((Ԙ)iClickable4).ȷ = d2 = 0.0;
        ((Ԙ)((Object)((Ĩ)iClickable).Ƣ)).ӂ = (float)(ŝ_0.getWidth() - 2.0);
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }
}

