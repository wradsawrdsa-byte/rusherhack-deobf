/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.ui.window.view;

import java.util.List;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.view.SimpleView$Alignment;
import org.rusherhack.client.api.ui.window.view.SimpleView$VerticalAlignment;
import org.rusherhack.client.api.ui.window.view.WindowView;

public class SimpleView
extends WindowView {
    public double topPadding;
    public double contentPadding;
    public double leftPadding;
    public SimpleView$Alignment horizontalAlignment;
    private double ѥ;
    public SimpleView$VerticalAlignment verticalAlignment;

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

    public void setAlignment(SimpleView$Alignment object) {
        SimpleView simpleView = object2;
        Object object2 = object;
        object = simpleView;
        Object object3 = object2;
        ((SimpleView)object).horizontalAlignment = object3;
    }

    public void setViewWidthModifier(double d2) {
        double d3;
        this.ѥ = d3 = d2;
    }

    public void setContentPadding(double d2) {
        double d3;
        this.contentPadding = d3 = d2;
    }

    public SimpleView(String string, Window window, List<? extends WindowContent> object) {
        double d2;
        double d3;
        double d4;
        double d5;
        SimpleView$VerticalAlignment simpleView$VerticalAlignment;
        SimpleView$Alignment simpleView$Alignment;
        SimpleView simpleView = object2;
        Object object2 = object;
        Object object3 = object = simpleView;
        Object object4 = object;
        ((WindowView)object)(string, window, (List<? extends WindowContent>)object2);
        ((SimpleView)object).horizontalAlignment = simpleView$Alignment = SimpleView$Alignment.LEFT;
        ((SimpleView)object).verticalAlignment = simpleView$VerticalAlignment = SimpleView$VerticalAlignment.TOP;
        ((SimpleView)object4).topPadding = d5 = 2.0;
        ((SimpleView)object4).leftPadding = d4 = 2.0;
        ((SimpleView)object3).contentPadding = d3 = 1.0;
        ((SimpleView)object3).ѥ = d2 = 0.0;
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

    public void setTopPadding(double d2) {
        double d3;
        this.topPadding = d3 = d2;
    }

    @Override
    public double getViewWidth() {
        double d2 = super.getViewWidth() + this.ѥ - this.leftPadding * 2.0;
        return (double)(this - SimpleView.getLeftOffset());
    }

    public SimpleView(Window window, List<? extends WindowContent> object) {
        double d2;
        double d3;
        double d4;
        double d5;
        SimpleView$VerticalAlignment simpleView$VerticalAlignment;
        SimpleView$Alignment simpleView$Alignment;
        SimpleView simpleView = object2;
        Object object2 = object;
        Object object3 = object = simpleView;
        Object object4 = object;
        ((WindowView)object)(window, (List<? extends WindowContent>)object2);
        ((SimpleView)object).horizontalAlignment = simpleView$Alignment = SimpleView$Alignment.LEFT;
        ((SimpleView)object).verticalAlignment = simpleView$VerticalAlignment = SimpleView$VerticalAlignment.TOP;
        ((SimpleView)object4).topPadding = d5 = 2.0;
        ((SimpleView)object4).leftPadding = d4 = 2.0;
        ((SimpleView)object3).contentPadding = d3 = 1.0;
        ((SimpleView)object3).ѥ = d2 = 0.0;
    }

    public void setLeftPadding(double d2) {
        double d3;
        this.leftPadding = d3 = d2;
    }

    /*
     * Exception decompiling
     */
    @Override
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

    @Override
    public double getViewHeight() {
        double d2 = super.getViewHeight() - this.topPadding * 2.0;
        return (double)(this - SimpleView.getTopOffset());
    }

    public void setVerticalAlignment(SimpleView$VerticalAlignment object) {
        SimpleView simpleView = object2;
        Object object2 = object;
        object = simpleView;
        Object object3 = object2;
        ((SimpleView)object).verticalAlignment = object3;
    }

    private static MatchException a(MatchException matchException) {
        return matchException;
    }
}

