/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 */
package org.rusherhack.client.api.ui.window.content;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.core.interfaces.IClickable;
import org.rusherhack.core.interfaces.IScrollable;
import org.rusherhack.core.interfaces.ITickable;
import org.rusherhack.core.interfaces.ITypeable;

public abstract class WindowContent
implements IClickable,
ITypeable,
IScrollable,
ITickable {
    public double y;
    public final Window window;
    public double x;
    public List<ContextAction> contextMenu;
    private static int[] Ɂ;

    public abstract void renderContent(double var1, double var3, WindowView var5);

    public List<ContextAction> getContextMenu() {
        return this.contextMenu;
    }

    public IFontRenderer getFontRenderer() {
        Window window = this.window;
        return Window.getFontRenderer();
    }

    public IRenderer2D getRenderer() {
        Window window = this.window;
        return Window.getRenderer();
    }

    public void unfocus() {
    }

    public double getX() {
        return this.x;
    }

    public WindowContent(Window iScrollable) {
        WindowContent windowContent = iScrollable2;
        IScrollable iScrollable2 = iScrollable;
        iScrollable = windowContent;
        IScrollable iScrollable3 = iScrollable;
        ArrayList<ContextAction> arrayList = new ArrayList<ContextAction>();
        ((WindowContent)iScrollable).contextMenu = arrayList;
        ((WindowContent)iScrollable).window = iScrollable2;
    }

    public abstract double getHeight();

    public Window getWindow() {
        return this.window;
    }

    public double getY() {
        return this.y;
    }

    public double setX(double d2) {
        double d3;
        this.x = d3 = d2;
        return d3;
    }

    /*
     * Exception decompiling
     */
    @Override
    public boolean isHovered(double var1, double var3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl96 : ICONST_0 - null : trying to set 2 previously set to 3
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

    public abstract double getWidth();

    public double setY(double d2) {
        double d3;
        this.y = d3 = d2;
        return d3;
    }

    public void setContextMenu(List<ContextAction> object) {
        Object object2;
        WindowContent windowContent = object3;
        Object object3 = object;
        object = windowContent;
        ((WindowContent)object).contextMenu = object2 = object3;
    }

    public static void ο(int[] nArray) {
        Ɂ = nArray;
    }

    public static int[] ǭ() {
        return Ɂ;
    }

    static {
        if (WindowContent.ǭ() != null) {
            WindowContent.ο(new int[3]);
        }
    }

    private static class_151 d(class_151 class_1512) {
        return class_1512;
    }
}

