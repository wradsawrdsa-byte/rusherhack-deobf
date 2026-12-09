/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 */
package org.rusherhack.client.api.ui.window;

import net.minecraft.class_151;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.client.api.ui.window.content.ListItemContent;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.content.component.ButtonComponent;
import org.rusherhack.client.api.ui.window.content.component.CheckBoxComponent;
import org.rusherhack.client.api.ui.window.content.component.ComboBoxComponent;
import org.rusherhack.client.api.ui.window.content.component.TextFieldComponent;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.core.interfaces.IClickable;

public abstract class WindowContentHandlerBase {
    public abstract void renderComboBox(ComboBoxComponent var1, double var2, double var4, WindowView var6);

    public void handleRenderContent(WindowContent object, double d2, double d3, WindowView windowView) {
        String string = WindowViewHandlerBase.y();
        WindowContentHandlerBase windowContentHandlerBase = object2;
        Object object2 = object;
        object = windowContentHandlerBase;
        if (object2 instanceof ButtonComponent) {
            ButtonComponent buttonComponent = (ButtonComponent)object2;
            Object object3 = object;
            WindowView windowView2 = windowView;
            double d4 = d3;
            double d5 = d2;
            WindowContentHandlerBase.renderButton(buttonComponent, d5, d4, windowView2);
            return;
        }
        if (object2 instanceof CheckBoxComponent) {
            CheckBoxComponent checkBoxComponent = (CheckBoxComponent)object2;
            Object object4 = object;
            WindowView windowView3 = windowView;
            double d6 = d3;
            double d7 = d2;
            WindowContentHandlerBase.renderCheckBox(checkBoxComponent, d7, d6, windowView3);
            return;
        }
        Object object5 = object2;
        if (object2 instanceof ComboBoxComponent) {
            ComboBoxComponent comboBoxComponent = (ComboBoxComponent)object5;
            Object object6 = object;
            WindowView windowView4 = windowView;
            double d8 = d3;
            double d9 = d2;
            WindowContentHandlerBase.renderComboBox(comboBoxComponent, d9, d8, windowView4);
            return;
        }
        Object object7 = object2;
        if (object5 instanceof TextFieldComponent) {
            TextFieldComponent textFieldComponent = (TextFieldComponent)object7;
            Object object8 = object;
            WindowView windowView5 = windowView;
            double d10 = d3;
            double d11 = d2;
            WindowContentHandlerBase.renderTextField(textFieldComponent, d11, d10, windowView5);
            return;
        }
        if (object7 instanceof ListItemContent) {
            object2 = (ListItemContent)object2;
            Object object9 = object;
            WindowView windowView6 = windowView;
            double d12 = d3;
            double d13 = d2;
            WindowContentHandlerBase.renderListItem((ListItemContent)object2, d13, d12, windowView6);
            return;
        }
        WindowContent.renderContent(d2, d3, windowView);
    }

    public abstract void renderButton(ButtonComponent var1, double var2, double var4, WindowView var6);

    public abstract void renderCheckBox(CheckBoxComponent var1, double var2, double var4, WindowView var6);

    /*
     * Exception decompiling
     */
    public static String $(String var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl47 : IFLT - null : trying to set 4 previously set to 2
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

    public boolean handleMouseClicked(WindowContent windowContent, double d2, double d3, int n, WindowView windowView) {
        int n2 = n;
        WindowContentHandlerBase windowContentHandlerBase = this;
        WindowContent windowContent2 = windowContent;
        return IClickable.mouseClicked(d2, d3, n2);
    }

    public abstract void renderTextField(TextFieldComponent var1, double var2, double var4, WindowView var6);

    public abstract void renderListItem(ListItemContent var1, double var2, double var4, WindowView var6);

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }
}

