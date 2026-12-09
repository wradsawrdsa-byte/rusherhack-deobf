/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.List;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.ui.ElementHandlerBase;
import org.rusherhack.client.api.ui.panel.PanelHandlerBase;
import org.rusherhack.client.api.ui.theme.ITheme;
import org.rusherhack.client.api.ui.theme.IThemeManager;
import org.rusherhack.client.impl.ò;
import org.rusherhack.client.impl.Ҡ;
import org.rusherhack.client.impl.ҿ_0;
import org.rusherhack.client.џ_0;

public final class Ѩ
extends ҿ_0<ò> {
    private final List<ò> Ƹ;
    private static int[] Ձ;

    /*
     * Exception decompiling
     */
    public Ѩ(int var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl22 : INVOKESTATIC - null : trying to set 7 previously set to 4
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
    public List<ò> ϵ() {
        return this.Ƹ;
    }

    @Override
    public Color þ() {
        џ_0 џ_02 = џ_0.π;
        Ҡ ҡ = џ_0.Է();
        ITheme iTheme = Ҡ.getClickGuiTheme();
        return ITheme.getPrimaryColor();
    }

    @Override
    public double getScale() {
        IThemeManager iThemeManager = RusherHackAPI.getThemeManager();
        PanelHandlerBase<?> panelHandlerBase = IThemeManager.getClickGuiHandler();
        return ElementHandlerBase.getScale();
    }

    public static void ơ(int[] nArray) {
        Ձ = nArray;
    }

    public static int[] l() {
        return Ձ;
    }

    static {
        if (Ѩ.l() == null) {
            Ѩ.ơ(new int[3]);
        }
    }
}

