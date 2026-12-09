/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 */
package org.rusherhack.client.api.ui.window.view;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.view.SimpleView;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.animation.Easing;

public class ScrollableView
extends SimpleView {
    public boolean isDraggingScrollbarGrip;
    public double prevMax;
    public final Scrollbar scrollbar;
    public double dragDeltaY;
    private static final Map m = new HashMap(13);

    public boolean shouldAutoJumpToBottom() {
        return (2 & 5) != 0;
    }

    public Scrollbar getScrollbar() {
        return this.scrollbar;
    }

    @Override
    public void mouseReleased(double d2, double d3, int n) {
        int n2 = n;
        ScrollableView scrollableView = this;
        int n3 = 3 ^ 3;
        scrollableView.isDraggingScrollbarGrip = n3;
        super.mouseReleased(d2, d3, n2);
    }

    @Override
    public double getTopOffset() {
        Scrollbar scrollbar = this.scrollbar;
        return -Scrollbar.getScrollOffset();
    }

    public void scrollToBottom() {
        ScrollableView scrollableView3 = this;
        scrollableView3 = this;
        scrollableView3 = scrollableView3;
        reference var3_1 = scrollableView2 - WindowView.getHeight();
        Scrollbar scrollbar = ((ScrollableView)ScrollableView.getContentHeight()).scrollbar;
        reference v4 = var3_1;
        Scrollbar.clamp(5 >> 2, (double)v4, (double)v4);
    }

    public void scrollToTop() {
        Scrollbar scrollbar = this.scrollbar;
        Scrollbar.clamp(5 >> 2, 0.0, 0.0);
    }

    /*
     * Exception decompiling
     */
    @Override
    public boolean mouseScrolled(double var1, double var3, double var5) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl81 : ILOAD_0 - null : trying to set 2 previously set to 6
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

    public void setDraggingGrip(boolean bl, double d2) {
        double d3;
        boolean bl2;
        ScrollableView scrollableView;
        boolean bl3 = bl;
        ScrollableView scrollableView2 = scrollableView = this;
        scrollableView2.isDraggingScrollbarGrip = bl2 = bl3;
        scrollableView2.dragDeltaY = d3 = d2;
    }

    public boolean canScroll() {
        boolean bl = WindowView.ɽ();
        ScrollableView scrollableView = this;
        double d2 = ScrollableView.getContentHeight();
        if (this > WindowView.getHeight()) {
            return 5 >> 2;
        }
        return false;
    }

    public boolean isDraggingScrollbarGrip() {
        return this.isDraggingScrollbarGrip;
    }

    /*
     * Exception decompiling
     */
    @Override
    public void renderViewContent(double var1, double var3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl163 : ALOAD - null : trying to set 10 previously set to 11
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

    /*
     * Exception decompiling
     */
    @Override
    public double getContentHeight() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl15 : INVOKESTATIC - null : trying to set 5 previously set to 2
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

    public ScrollableView(Window window, List<? extends WindowContent> object) {
        double d2;
        double d3;
        ScrollableView scrollableView = object2;
        Object object2 = object;
        Object object3 = object = scrollableView;
        ((SimpleView)object)(window, (List<? extends WindowContent>)object2);
        int n = 5 >> 3;
        ((ScrollableView)object3).isDraggingScrollbarGrip = n;
        ((ScrollableView)object3).dragDeltaY = d3 = 0.0;
        ((ScrollableView)object).prevMax = d2 = 0.0;
        Object object4 = object;
        ((ScrollableView)object4).scrollbar = new Scrollbar(new Animation(Easing.LINEAR, 100L));
    }

    public ScrollableView(String string, Window window, List<? extends WindowContent> object) {
        double d2;
        double d3;
        ScrollableView scrollableView = object2;
        Object object2 = object;
        Object object3 = object = scrollableView;
        ((SimpleView)object)(string, window, (List<? extends WindowContent>)object2);
        int n = 3 & 4;
        ((ScrollableView)object3).isDraggingScrollbarGrip = n;
        ((ScrollableView)object3).dragDeltaY = d3 = 0.0;
        ((ScrollableView)object).prevMax = d2 = 0.0;
        Object object4 = object;
        ((ScrollableView)object4).scrollbar = new Scrollbar(new Animation(Easing.LINEAR, 100L));
    }

    private static class_151 b(class_151 class_1512) {
        return class_1512;
    }
}

