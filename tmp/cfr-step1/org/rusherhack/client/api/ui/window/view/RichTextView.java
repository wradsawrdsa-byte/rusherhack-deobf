/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 *  net.minecraft.class_2561
 */
package org.rusherhack.client.api.ui.window.view;

import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.content.component.ParagraphComponent;
import org.rusherhack.client.api.ui.window.view.RichTextView$RichTextComponent;
import org.rusherhack.client.api.ui.window.view.ScrollableView;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.core.interfaces.IScrollable;

public class RichTextView
extends ScrollableView {
    private final List<RichTextView$RichTextComponent> ɜ;
    private final Queue<RichTextView$RichTextComponent> ϳ;

    public RichTextView(String string, Window iScrollable) {
        RichTextView richTextView = iScrollable2;
        IScrollable iScrollable2 = iScrollable;
        IScrollable iScrollable3 = iScrollable = richTextView;
        IScrollable iScrollable4 = iScrollable3;
        super(string, (Window)iScrollable2, null);
        IScrollable iScrollable5 = iScrollable;
        ((RichTextView)iScrollable3).ɜ = new ArrayList<RichTextView$RichTextComponent>();
        IScrollable iScrollable6 = iScrollable;
        ((RichTextView)iScrollable5).ϳ = new ConcurrentLinkedQueue<RichTextView$RichTextComponent>();
        WindowView.setContentList(((RichTextView)iScrollable3).ɜ);
    }

    public void add(class_2561 object, int n) {
        RichTextView$RichTextComponent richTextView$RichTextComponent;
        RichTextView richTextView = windowContent;
        WindowContent windowContent = object;
        object = richTextView;
        RichTextView$RichTextComponent richTextView$RichTextComponent2 = richTextView$RichTextComponent;
        object(WindowContent.getWindow(), (class_2561)windowContent);
        windowContent = richTextView$RichTextComponent;
        Object object2 = object;
        int n2 = n;
        RichTextView.newComponent((RichTextView$RichTextComponent)windowContent, n2);
    }

    public void newComponent(RichTextView$RichTextComponent windowContent, int n) {
        RichTextView richTextView = windowContent2;
        WindowContent windowContent2 = windowContent;
        WindowContent windowContent3 = windowContent = richTextView;
        ParagraphComponent.setColor(n);
        Queue<RichTextView$RichTextComponent> queue = windowContent2.ϳ;
        Queue.add(windowContent2);
    }

    /*
     * Exception decompiling
     */
    @Override
    public void renderViewContent(double var1, double var3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl6 : CHECKCAST - null : trying to set 4 previously set to 1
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
    public void add(String var1, int var2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl31 : RETURN - null : trying to set 0 previously set to 2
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
    public boolean shouldAutoJumpToBottom() {
        return (4 ^ 5) != 0;
    }

    public RichTextView(Window iScrollable) {
        RichTextView richTextView = iScrollable2;
        IScrollable iScrollable2 = iScrollable;
        IScrollable iScrollable3 = iScrollable = richTextView;
        IScrollable iScrollable4 = iScrollable3;
        super((Window)iScrollable2, null);
        IScrollable iScrollable5 = iScrollable;
        ((RichTextView)iScrollable3).ɜ = new ArrayList<RichTextView$RichTextComponent>();
        IScrollable iScrollable6 = iScrollable;
        ((RichTextView)iScrollable5).ϳ = new ConcurrentLinkedQueue<RichTextView$RichTextComponent>();
        WindowView.setContentList(((RichTextView)iScrollable3).ɜ);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void clear() {
        RichTextView richTextView;
        RichTextView richTextView2 = richTextView = list;
        List<WindowContent> list = WindowView.getContent();
        synchronized (list) {
            List<RichTextView$RichTextComponent> list2 = richTextView.ɜ;
            List.clear();
            return;
        }
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }
}

