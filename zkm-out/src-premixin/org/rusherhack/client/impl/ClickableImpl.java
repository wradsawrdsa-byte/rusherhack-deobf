/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.IdentifierException
 */
package org.rusherhack.client.impl;

import net.minecraft.IdentifierException;
import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.api.ui.panel.PanelItemBase;
import org.rusherhack.client.impl.member_015D005F0030;
import org.rusherhack.client.impl.ListHudElement$ListItem$6;
import org.rusherhack.core.interfaces.IClickable;
import org.rusherhack.core.interfaces.ITypeable;

public abstract class ClickableImpl
implements IClickable,
ITypeable,
IRenderable2D {
    public final /* synthetic */ ListHudElement$ListItem$6 RusherhackImpl39;
    public final ListHudElement$ListItem$6 member_01A2;
    public final double ResizeableHudElementImpl2;
    private static boolean ArgImpl15;

    @Override
    public boolean charTyped(char c2) {
        char c3 = c2;
        ClickableImpl local_01290032 = this;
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

    public double member_0131() {
        double d2 = this.ResizeableHudElementImpl2;
        return (double)(this + ClickableImpl.method_01A3() + 1.0);
    }

    @Override
    public boolean keyTyped(int n, int n2, int n3) {
        int n4 = n3;
        ClickableImpl local_01290032 = this;
        return (2 & 5) != 0;
    }

    @Override
    public IRenderer2D getRenderer() {
        ListHudElement$ListItem$6 ListHudElement$ListItem$6 = this.member_01A2;
        PanelBase<?> panelBase = PanelItemBase.getPanel();
        return PanelBase.getRenderer();
    }

    @Override
    public IFontRenderer getFontRenderer() {
        ListHudElement$ListItem$6 ListHudElement$ListItem$6 = this.member_01A2;
        PanelBase<?> panelBase = PanelItemBase.getPanel();
        return PanelBase.getFontRenderer();
    }

    public double RichTextView$2() {
        ListHudElement$ListItem$6 ListHudElement$ListItem$6 = this.member_01A2;
        return member_015D005F0030.getWidth() - 2.0;
    }

    public abstract double method_01A3();

    public ClickableImpl(ListHudElement$ListItem$6 ListHudElement$ListItem$6, double d2, ListHudElement$ListItem$6 iClickable) {
        ClickableImpl local_01290032 = iClickable2;
        IClickable iClickable2 = iClickable;
        IClickable iClickable3 = iClickable = local_01290032;
        ((ClickableImpl)iClickable).RusherhackImpl39 = ListHudElement$ListItem$6;
        ((ClickableImpl)iClickable3).ResizeableHudElementImpl2 = d2;
        ((ClickableImpl)iClickable3).member_01A2 = iClickable2;
    }

    @Override
    public boolean mouseClicked(double d2, double d3, int n) {
        int n2 = n;
        ClickableImpl local_01290032 = this;
        boolean bl2 = 3 >> 2;
        bl2 = bl2;
        ColorSetting.setThemeSync(bl);
        return (boolean)local_01290032.RusherhackImpl39.CommandImpl6;
    }

    public static void C_020D(boolean bl) {
        ArgImpl15 = bl;
    }

    public static boolean member_0417() {
        return ArgImpl15;
    }

    public static boolean Rusherhack$105() {
        boolean bl = ClickableImpl.member_0417();
        return !bl;
    }

    static {
        if (ClickableImpl.Rusherhack$105()) {
            ClickableImpl.C_020D(true);
        }
    }

    private static IdentifierException elementCodec(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }
}

