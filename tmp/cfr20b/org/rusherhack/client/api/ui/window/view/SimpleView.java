/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.rusherhack.client.api.feature.window.Window
 *  org.rusherhack.client.api.ui.window.content.WindowContent
 *  org.rusherhack.client.api.ui.window.view.SimpleView$Alignment
 *  org.rusherhack.client.api.ui.window.view.SimpleView$VerticalAlignment
 *  org.rusherhack.client.api.ui.window.view.WindowView
 */
package org.rusherhack.client.api.ui.window.view;

import java.util.List;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.view.SimpleView;
import org.rusherhack.client.api.ui.window.view.WindowView;

public class SimpleView
extends WindowView {
    public double topPadding;
    public double contentPadding;
    public double leftPadding;
    public Alignment horizontalAlignment;
    private double ѥ;
    public VerticalAlignment verticalAlignment;

    /*
     * Exception decompiling
     */
    public double getContentWidth() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl12 : ALOAD_0 - null : trying to set 5 previously set to 1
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

    public double getLeftOffset() {
        return 0.0;
    }

    public double getTopOffset() {
        return 0.0;
    }

    public void setAlignment(Alignment object) {
        SimpleView simpleView = simpleView2;
        SimpleView simpleView2 = object;
        object = simpleView;
        SimpleView simpleView3 = simpleView2;
        ((SimpleView)((Object)object)).horizontalAlignment = simpleView3;
    }

    public void setViewWidthModifier(double d) {
        double d2;
        this.ѥ = d2 = d;
    }

    public void setContentPadding(double d) {
        double d2;
        this.contentPadding = d2 = d;
    }

    public SimpleView(String string, Window window, List<? extends WindowContent> object) {
        double d;
        double d2;
        double d3;
        double d4;
        VerticalAlignment verticalAlignment;
        Alignment alignment;
        SimpleView simpleView = object2;
        Object object2 = object;
        Object object3 = object = simpleView;
        Object object4 = object;
        super(string, window, (List)object2);
        ((SimpleView)((Object)object)).horizontalAlignment = alignment = Alignment.LEFT;
        ((SimpleView)((Object)object)).verticalAlignment = verticalAlignment = VerticalAlignment.TOP;
        ((SimpleView)((Object)object4)).topPadding = d4 = 2.0;
        ((SimpleView)((Object)object4)).leftPadding = d3 = 2.0;
        ((SimpleView)((Object)object3)).contentPadding = d2 = 1.0;
        ((SimpleView)((Object)object3)).ѥ = d = 0.0;
    }

    /*
     * Exception decompiling
     */
    public double getContentHeight() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl13 : INVOKESTATIC - null : trying to set 5 previously set to 2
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

    public void setTopPadding(double d) {
        double d2;
        this.topPadding = d2 = d;
    }

    public double getViewWidth() {
        double d = super.getViewWidth() + this.ѥ - this.leftPadding * 2.0;
        return (double)(this - SimpleView.getLeftOffset());
    }

    public SimpleView(Window window, List<? extends WindowContent> object) {
        double d;
        double d2;
        double d3;
        double d4;
        VerticalAlignment verticalAlignment;
        Alignment alignment;
        SimpleView simpleView = object2;
        Object object2 = object;
        Object object3 = object = simpleView;
        Object object4 = object;
        super(window, (List)object2);
        ((SimpleView)((Object)object)).horizontalAlignment = alignment = Alignment.LEFT;
        ((SimpleView)((Object)object)).verticalAlignment = verticalAlignment = VerticalAlignment.TOP;
        ((SimpleView)((Object)object4)).topPadding = d4 = 2.0;
        ((SimpleView)((Object)object4)).leftPadding = d3 = 2.0;
        ((SimpleView)((Object)object3)).contentPadding = d2 = 1.0;
        ((SimpleView)((Object)object3)).ѥ = d = 0.0;
    }

    public void setLeftPadding(double d) {
        double d2;
        this.leftPadding = d2 = d;
    }

    /*
     * Exception decompiling
     */
    public void renderViewContent(double var1, double var3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl61 : INVOKESTATIC - null : trying to set 27 previously set to 5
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

    public double getViewHeight() {
        double d = super.getViewHeight() - this.topPadding * 2.0;
        return (double)(this - SimpleView.getTopOffset());
    }

    public void setVerticalAlignment(VerticalAlignment object) {
        SimpleView simpleView = simpleView2;
        SimpleView simpleView2 = object;
        object = simpleView;
        SimpleView simpleView3 = simpleView2;
        ((SimpleView)((Object)object)).verticalAlignment = simpleView3;
    }

    private static MatchException a(MatchException matchException) {
        return matchException;
    }
}

