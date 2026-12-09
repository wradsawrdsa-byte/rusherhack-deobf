/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  net.minecraft.class_151
 */
package org.rusherhack.client.api.ui.window;

import com.google.common.collect.ImmutableList;
import java.awt.Color;
import java.util.List;
import net.minecraft.class_151;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.system.Colors;
import org.rusherhack.client.api.system.IWindowManager;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.ui.ElementHandlerBase;
import org.rusherhack.client.api.ui.window.WindowContentHandlerBase;
import org.rusherhack.client.api.ui.window.WindowHandlerBase$WindowSide;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.core.feature.IFeatureManager;
import org.rusherhack.core.interfaces.IDraggable;

public abstract class WindowHandlerBase
extends ElementHandlerBase<Window> {
    @Override
    public void initialize() {
    }

    /*
     * Exception decompiling
     */
    @Override
    public void renderElement(Window var1, RenderContext var2, double var3, double var5) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Expected category 1 at index 1
         *     at org.benf.cfr.reader.bytecode.opcode.OperationFactoryDefault.checkCat(OperationFactoryDefault.java:67)
         *     at org.benf.cfr.reader.bytecode.opcode.OperationFactoryDupX1.getStackDelta(OperationFactoryDupX1.java:18)
         *     at org.benf.cfr.reader.bytecode.opcode.JVMInstr.getStackDelta(JVMInstr.java:315)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:199)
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
     * WARNING - void declaration
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean isElementHovered(Window iDraggable, double d2, double d3) {
        void var4_5;
        void var2_4;
        void var1_2;
        void var0_1 = var1_2;
        WindowHandlerBase windowHandlerBase = this;
        String string = WindowViewHandlerBase.y();
        void v4 = var0_1;
        v4 = v4;
        v4 = v1;
        v4 = v1;
        double d4 = ElementBase.getX();
        double d5 = ElementBase.getY();
        double d6 = Window.getWidth();
        double d7 = Window.getHeight();
        void var8_10 = v1;
        int n = var2_4 == d4 ? 0 : (var2_4 > d4 ? 1 : -1);
        if (var8_10 == null) return n != 0;
        if (n < 0) return 0 != 0;
        void cfr_temp_0 = var2_4 - (d4 + d6);
        n = cfr_temp_0 == 0 ? 0 : (cfr_temp_0 < 0 ? -1 : 1);
        if (var8_10 == null) return n != 0;
        if (n > 0) return 0 != 0;
        n = var4_5 == d5 ? 0 : (var4_5 > d5 ? 1 : -1);
        if (var8_10 == null) return n != 0;
        if (n < 0) return 0 != 0;
        void cfr_temp_1 = var4_5 - (d5 + d7);
        n = cfr_temp_1 == 0 ? 0 : (cfr_temp_1 < 0 ? -1 : 1);
        if (var8_10 == null) return n != 0;
        if (n > 0) return 0 != 0;
        return (2 ^ 3) != 0;
    }

    @Override
    public boolean charTyped(char c2) {
        String string = WindowViewHandlerBase.y();
        WindowHandlerBase windowHandlerBase = iDraggable;
        IWindowManager iWindowManager = RusherHackAPI.getWindowManager();
        IDraggable iDraggable = IWindowManager.getFocusedWindow();
        if (iDraggable != null) {
            IDraggable iDraggable2 = iDraggable;
            return Window.charTyped(c2);
        }
        return false;
    }

    @Override
    public boolean consumeElementMouseRelease(Window window, double d2, double d3, int n) {
        int n2 = n;
        WindowHandlerBase windowHandlerBase = this;
        boolean bl2 = 3 >> 2;
        bl2 = bl2;
        Window window3 = window;
        window3 = window3;
        Window.mouseReleased(d2, d3, n2);
        Window.setDragging((boolean)window2, 0.0, 0.0);
        return bl;
    }

    /*
     * Exception decompiling
     */
    @Override
    public void tick() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl10 : INVOKESTATIC - null : trying to set 6 previously set to 3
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
    public void consumeMouseRelease(double var1, double var3, int var5) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl16 : ALOAD - null : trying to set 5 previously set to 4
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

    public WindowHandlerBase() {
        super((3 & 4) != 0);
    }

    @Override
    public boolean keyTyped(int n, int n2, int n3) {
        String string = WindowViewHandlerBase.y();
        WindowHandlerBase windowHandlerBase = iDraggable;
        IWindowManager iWindowManager = RusherHackAPI.getWindowManager();
        IDraggable iDraggable = IWindowManager.getFocusedWindow();
        if (iDraggable != null) {
            IDraggable iDraggable2 = iDraggable;
            return Window.keyTyped(n, n2, n3);
        }
        return false;
    }

    @Override
    public List<Window> getElements() {
        IWindowManager iWindowManager = RusherHackAPI.getWindowManager();
        return ImmutableList.copyOf(IFeatureManager.getFeatures());
    }

    public abstract void renderWindowFrame(Window var1, double var2, double var4);

    public abstract WindowContentHandlerBase getContentHandler();

    public abstract WindowViewHandlerBase getViewHandler();

    /*
     * Exception decompiling
     */
    @Override
    public void consumeMouseMove(double var1, double var3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl20 : RETURN - null : trying to set 1 previously set to 2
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
    public boolean consumeElementMouseClick(Window iDraggable, double d2, double d3, int n) {
        String string = WindowViewHandlerBase.y();
        WindowHandlerBase windowHandlerBase = iDraggable2;
        IDraggable iDraggable2 = iDraggable;
        iDraggable = windowHandlerBase;
        IDraggable iDraggable3 = iDraggable2;
        if (Window.isHovered(d2, d3)) {
            int n2 = 4 ^ 5;
            IDraggable iDraggable4 = iDraggable2;
            IDraggable iDraggable5 = iDraggable4;
            IDraggable iDraggable6 = iDraggable4;
            WindowHandlerBase.moveElementToTop((Window)iDraggable4);
            Window.setFocused((2 ^ 3) != 0);
            Window.mouseClicked(d2, d3, n);
            return (boolean)iDraggable;
        }
        return false;
    }

    public Color getWindowColor(Window window) {
        WindowHandlerBase windowHandlerBase = object;
        Colors colors = RusherHackAPI.colors();
        ColorSetting colorSetting = Colors.primaryColor();
        Object object = ColorSetting.getValue();
        Window window2 = window;
        if (Window.isFocused()) {
            return object;
        }
        Object object2 = object;
        return Color.darker();
    }

    @Override
    public void moveElementToTop(Window iDraggable) {
        WindowHandlerBase windowHandlerBase = iDraggable2;
        IDraggable iDraggable2 = iDraggable;
        iDraggable = windowHandlerBase;
        IWindowManager iWindowManager = RusherHackAPI.getWindowManager();
        IWindowManager.moveToTop((Window)iDraggable2);
    }

    /*
     * Exception decompiling
     */
    @Override
    public void renderElements(RenderContext var1, double var2, double var4) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl8 : INVOKESTATIC - null : trying to set 6 previously set to 3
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
    public void setDefaultPositions() {
    }

    /*
     * Exception decompiling
     */
    @Override
    public boolean consumeMouseClick(double var1, double var3, int var5) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl19 : INVOKESTATIC - null : trying to set 7 previously set to 4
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

    public abstract int getFramePadding(WindowHandlerBase$WindowSide var1);

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }
}

