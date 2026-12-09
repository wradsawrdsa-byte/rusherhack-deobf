/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 */
package org.rusherhack.client.api.utils.objects;

import net.minecraft.class_151;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.utils.MathUtils;

public final class Scrollbar {
    private double Ť;
    private final Animation ɶ;
    private double ǧ;

    public double getRenderHeight(double d2, double d3, double d4) {
        return d4 * (d2 /= d3);
    }

    public void scroll(double d2) {
        Scrollbar scrollbar = this;
        Scrollbar.scroll(d2, (4 ^ 5) != 0);
    }

    public Scrollbar(Animation object) {
        double d2;
        double d3;
        Scrollbar scrollbar = object2;
        Object object2 = object;
        Object object3 = object = scrollbar;
        object();
        ((Scrollbar)object).ǧ = d3 = 0.0;
        ((Scrollbar)object3).Ť = d2 = 0.0;
        ((Scrollbar)object3).ɶ = object2;
    }

    public void scroll(double d2, boolean bl) {
        double d3;
        double d4;
        String string = PlayerInput.Օ();
        boolean bl2 = bl;
        Scrollbar scrollbar = this;
        if (bl2) {
            double d5;
            Scrollbar scrollbar2 = scrollbar;
            scrollbar2.Ť = d5 = scrollbar2.Ť + d2;
            Animation animation = scrollbar2.ɶ;
            Animation animation2 = Animation.restart();
            Animation.play();
            return;
        }
        scrollbar.Ť = d4 = (scrollbar.ǧ = (d3 = scrollbar.ǧ + d2));
    }

    /*
     * Exception decompiling
     */
    public static String $(String var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl49 : IFLT - null : trying to set 4 previously set to 2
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

    public double getScrollOffset() {
        return this.ǧ;
    }

    public void update() {
        double d2;
        Scrollbar scrollbar = this;
        Scrollbar scrollbar2 = scrollbar;
        ((Scrollbar)this.Ť).ǧ = d2 = MathUtils.interpolate(scrollbar.ǧ, (double)this.ɶ, Animation.get());
    }

    public void clamp(boolean bl, double d2, double d3) {
        double d4;
        boolean bl2 = bl;
        Scrollbar scrollbar = this;
        double d5 = MathUtils.clamp(scrollbar.Ť, d2, d3);
        String string = PlayerInput.Օ();
        if (bl2) {
            double d6;
            double d7;
            scrollbar.Ť = d7 = d5;
            scrollbar.ǧ = d6 = MathUtils.clamp(scrollbar.ǧ, d2, d3);
            return;
        }
        scrollbar.Ť = d4 = MathUtils.interpolate(d5, scrollbar.Ť, 0.15);
    }

    public void setScrollOffset(double d2) {
        double d3;
        this.Ť = d3 = d2;
    }

    public double getRenderOffset(double d2, double d3) {
        Scrollbar scrollbar = this;
        double d4 = d2;
        return Scrollbar.getRenderOffset(d4, d3, d4);
    }

    public double getRenderHeight(double d2, double d3) {
        Scrollbar scrollbar = this;
        double d4 = d2;
        return Scrollbar.getRenderHeight(d4, d3, d4);
    }

    public double getRenderOffset(double d2, double d3, double d4) {
        d3 = d2 / d3;
        d3 = this.ǧ * d3;
        d2 = d4 / d2;
        return d3 * d2;
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }
}

