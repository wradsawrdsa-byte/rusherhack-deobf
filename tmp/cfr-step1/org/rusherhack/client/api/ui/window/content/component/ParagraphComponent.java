/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 */
package org.rusherhack.client.api.ui.window.content.component;

import java.util.List;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.content.component.TextComponent;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.core.interfaces.IScrollable;

public class ParagraphComponent
extends TextComponent {
    public double heightCache;
    public int color;
    public double lineSpacing;
    public WindowView parent;

    public void setLineSpacing(double d2) {
        double d3;
        this.lineSpacing = d3 = d2;
    }

    public void setColor(int n) {
        int n2;
        int n3 = n;
        ParagraphComponent paragraphComponent = this;
        paragraphComponent.color = n2 = n3;
    }

    @Override
    public double getHeight() {
        return this.heightCache;
    }

    public ParagraphComponent(Window window, String object) {
        ParagraphComponent paragraphComponent = object2;
        Object object2 = object;
        object = paragraphComponent;
        ((ParagraphComponent)object)(window, (String)object2, 1.0);
    }

    @Override
    public void renderContent(double d2, double d3, WindowView windowContent) {
        double d4;
        ParagraphComponent paragraphComponent = windowContent2;
        WindowContent windowContent2 = windowContent;
        WindowContent windowContent3 = windowContent = paragraphComponent;
        WindowContent windowContent4 = windowContent2;
        ((ParagraphComponent)windowContent).parent = windowContent4;
        IFontRenderer iFontRenderer = WindowContent.getFontRenderer();
        WindowContent windowContent5 = windowContent;
        WindowContent windowContent6 = windowContent;
        WindowContent windowContent7 = windowContent5;
        double d5 = ((ParagraphComponent)windowContent).lineSpacing;
        double d6 = ParagraphComponent.getWidth();
        WindowContent windowContent8 = windowContent;
        int n = ((ParagraphComponent)windowContent).color;
        double d7 = ((WindowContent)windowContent).y;
        ((ParagraphComponent)((Object)TextComponent.getText())).heightCache = d4 = IFontRenderer.drawWrappedText((String)((WindowContent)windowContent5).x, d7, (double)n, (int)windowContent8, d6, d5);
    }

    /*
     * Exception decompiling
     */
    @Override
    public double getWidth() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl24 : INVOKESTATIC - null : trying to set 1 previously set to 3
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

    public void updateHeight() {
        ParagraphComponent paragraphComponent = this;
        IFontRenderer iFontRenderer = WindowContent.getFontRenderer();
        ParagraphComponent paragraphComponent2 = this;
        String string = TextComponent.getText();
        ParagraphComponent paragraphComponent3 = this;
        ParagraphComponent paragraphComponent4 = paragraphComponent2;
        double d2 = ParagraphComponent.getWidth();
        List<String> list = IFontRenderer.splitString((String)((Object)paragraphComponent2), d2);
        double d3 = List.size();
        reference var8_2 = WindowContent.getFontRenderer() * IFontRenderer.getFontHeight() * this.lineSpacing;
        this.heightCache = (double)var8_2;
    }

    public ParagraphComponent(Window window, String object, double d2) {
        double d3;
        int n;
        double d4;
        double d5;
        ParagraphComponent paragraphComponent = object2;
        Object object2 = object;
        Object object3 = object = paragraphComponent;
        Object object4 = object;
        ((TextComponent)object)(window, (String)object2);
        ((ParagraphComponent)object4).lineSpacing = d5 = 1.0;
        ((ParagraphComponent)object4).heightCache = d4 = 9.0;
        ((ParagraphComponent)object3).color = n = -1;
        ((ParagraphComponent)object3).lineSpacing = d3 = d2;
    }

    public ParagraphComponent(Window iScrollable) {
        int n;
        double d2;
        double d3;
        ParagraphComponent paragraphComponent = iScrollable2;
        IScrollable iScrollable2 = iScrollable;
        IScrollable iScrollable3 = iScrollable = paragraphComponent;
        super((Window)iScrollable2);
        ((ParagraphComponent)iScrollable).lineSpacing = d3 = 1.0;
        ((ParagraphComponent)iScrollable3).heightCache = d2 = 9.0;
        ((ParagraphComponent)iScrollable3).color = n = -1;
    }

    private static class_151 b(class_151 class_1512) {
        return class_1512;
    }
}

