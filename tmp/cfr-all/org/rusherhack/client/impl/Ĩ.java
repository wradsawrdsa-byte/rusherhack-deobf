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
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.api.ui.panel.PanelItemBase;
import org.rusherhack.client.impl.ŝ_0;
import org.rusherhack.client.impl.Չ;
import org.rusherhack.core.interfaces.IClickable;
import org.rusherhack.core.interfaces.ITypeable;

public abstract class Ĩ
implements IClickable,
ITypeable,
IRenderable2D {
    public final /* synthetic */ Չ Ⱦ;
    public final Չ Ƣ;
    public final double Ɣ;
    private static boolean Ι;

    @Override
    public boolean charTyped(char c2) {
        char c3 = c2;
        Ĩ ĩ2 = this;
        return (3 ^ 3) != 0;
    }

    /*
     * Exception decompiling
     */
    @Override
    public boolean isHovered(double var1, double var3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl91 : ICONST_0 - null : trying to set 4 previously set to 6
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

    public double ı() {
        double d2 = this.Ɣ;
        return (double)(this + Ĩ.ƣ() + 1.0);
    }

    @Override
    public boolean keyTyped(int n, int n2, int n3) {
        int n4 = n3;
        Ĩ ĩ2 = this;
        return (2 & 5) != 0;
    }

    @Override
    public IRenderer2D getRenderer() {
        Չ չ = this.Ƣ;
        PanelBase<?> panelBase = PanelItemBase.getPanel();
        return PanelBase.getRenderer();
    }

    @Override
    public IFontRenderer getFontRenderer() {
        Չ չ = this.Ƣ;
        PanelBase<?> panelBase = PanelItemBase.getPanel();
        return PanelBase.getFontRenderer();
    }

    public double Ө() {
        Չ չ = this.Ƣ;
        return ŝ_0.getWidth() - 2.0;
    }

    public abstract double ƣ();

    public Ĩ(Չ չ, double d2, Չ iClickable) {
        Ĩ ĩ2 = iClickable2;
        IClickable iClickable2 = iClickable;
        IClickable iClickable3 = iClickable = ĩ2;
        ((Ĩ)iClickable).Ⱦ = չ;
        ((Ĩ)iClickable3).Ɣ = d2;
        ((Ĩ)iClickable3).Ƣ = iClickable2;
    }

    @Override
    public boolean mouseClicked(double d2, double d3, int n) {
        int n2 = n;
        Ĩ ĩ2 = this;
        boolean bl2 = 3 >> 2;
        bl2 = bl2;
        ColorSetting.setThemeSync(bl);
        return (boolean)ĩ2.Ⱦ.Ȏ;
    }

    public static void Ȍ(boolean bl) {
        Ι = bl;
    }

    public static boolean З() {
        return Ι;
    }

    public static boolean ĕ() {
        boolean bl = Ĩ.З();
        return !bl;
    }

    static {
        if (Ĩ.ĕ()) {
            Ĩ.Ȍ(true);
        }
    }

    private static class_151 b(class_151 class_1512) {
        return class_1512;
    }
}

