/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 */
package org.rusherhack.client.api.ui.window.content.component;

import java.util.function.Consumer;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.view.WindowView;

public final class CheckBoxComponent
extends WindowContent {
    public Consumer<Boolean> valueConsumer;
    public boolean value;
    public String label;
    public final double size;

    public boolean getValue() {
        return this.value;
    }

    @Override
    public boolean keyTyped(int n, int n2, int n3) {
        int n4 = n3;
        CheckBoxComponent checkBoxComponent = this;
        return 5 >> 3;
    }

    public void setLabel(String object) {
        Object object2;
        CheckBoxComponent checkBoxComponent = object3;
        Object object3 = object;
        object = checkBoxComponent;
        ((CheckBoxComponent)object).label = object2 = object3;
    }

    @Override
    public double getHeight() {
        return this.size;
    }

    public CheckBoxComponent(Window window, double d2, String string, boolean bl) {
        boolean bl2 = bl;
        CheckBoxComponent checkBoxComponent = this;
        checkBoxComponent(window, d2, string, bl2, null);
    }

    @Override
    public boolean mouseScrolled(double d2, double d3, double d4) {
        return (3 & 4) != 0;
    }

    /*
     * Exception decompiling
     */
    @Override
    public boolean mouseClicked(double var1, double var3, int var5) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl80 : ICONST_0 - null : trying to set 3 previously set to 5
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

    public void setValueConsumer(Consumer<Boolean> object) {
        Object object2;
        CheckBoxComponent checkBoxComponent = object3;
        Object object3 = object;
        object = checkBoxComponent;
        ((CheckBoxComponent)object).valueConsumer = object2 = object3;
    }

    @Override
    public boolean charTyped(char c2) {
        char c3 = c2;
        CheckBoxComponent checkBoxComponent = this;
        return (2 & 5) != 0;
    }

    public CheckBoxComponent(Window window, String string, boolean bl) {
        boolean bl2 = bl;
        CheckBoxComponent checkBoxComponent = this;
        checkBoxComponent(window, 12.0, string, bl2, null);
    }

    public double getSize() {
        return this.size;
    }

    @Override
    public double getWidth() {
        double d2 = this.size + 2.0;
        CheckBoxComponent checkBoxComponent = this;
        return (double)(WindowContent.getFontRenderer() + IFontRenderer.getStringWidth(this.label));
    }

    public String getLabel() {
        return this.label;
    }

    public CheckBoxComponent(Window window, double d2, String string, boolean bl, Consumer<Boolean> object) {
        Object object2;
        boolean bl2;
        String string2;
        CheckBoxComponent checkBoxComponent = object3;
        Object object3 = object;
        Object object4 = object = checkBoxComponent;
        Object object5 = object;
        ((WindowContent)object)(window);
        ((CheckBoxComponent)object5).size = d2;
        ((CheckBoxComponent)object5).label = string2 = string;
        ((CheckBoxComponent)object4).value = bl2 = bl;
        ((CheckBoxComponent)object4).valueConsumer = object2 = object3;
    }

    @Override
    public void renderContent(double d2, double d3, WindowView windowContent) {
        CheckBoxComponent checkBoxComponent = windowContent2;
        WindowContent windowContent2 = windowContent;
        windowContent = checkBoxComponent;
    }

    public void setValue(boolean bl) {
        boolean bl2;
        boolean bl3 = bl;
        CheckBoxComponent checkBoxComponent = this;
        checkBoxComponent.value = bl2 = bl3;
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }
}

