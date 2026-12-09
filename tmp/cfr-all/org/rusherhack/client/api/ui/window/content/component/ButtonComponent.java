/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 */
package org.rusherhack.client.api.ui.window.content.component;

import java.util.function.Predicate;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.content.component.TextComponent;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.core.interfaces.INamed;

public final class ButtonComponent
extends WindowContent
implements INamed {
    private boolean ŵ;
    private double ɤ;
    private Runnable ʶ;
    private Predicate<ButtonComponent> ӄ;
    private double Ϝ;
    private String Ƨ;

    /*
     * Exception decompiling
     */
    @Override
    public double getHeight() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl26 : DADD - null : trying to set 2 previously set to 4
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
    public void onClick() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl37 : RETURN - null : trying to set 1 previously set to 2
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

    public void setHeight(double d2) {
        double d3;
        this.ɤ = d3 = d2;
    }

    @Override
    public void renderContent(double d2, double d3, WindowView windowContent) {
        ButtonComponent buttonComponent = windowContent2;
        WindowContent windowContent2 = windowContent;
        windowContent = buttonComponent;
    }

    @Override
    public boolean keyTyped(int n, int n2, int n3) {
        int n4 = n3;
        ButtonComponent buttonComponent = this;
        return (2 & 5) != 0;
    }

    public ButtonComponent(Window window, String string, Runnable object) {
        ButtonComponent buttonComponent = object2;
        Object object2 = object;
        object = buttonComponent;
        ((ButtonComponent)object)(window, string, -1.0, -1.0, (Runnable)object2);
    }

    public void setPressed(boolean bl) {
        boolean bl2;
        boolean bl3 = bl;
        ButtonComponent buttonComponent = this;
        buttonComponent.ŵ = bl2 = bl3;
    }

    public boolean isEnabled() {
        Predicate<ButtonComponent> predicate = this.ӄ;
        return Predicate.test(this);
    }

    @Override
    public String getName() {
        return this.Ƨ;
    }

    public void setPredicate(Predicate<ButtonComponent> object) {
        int[] nArray = TextComponent.æ();
        ButtonComponent buttonComponent2 = predicate;
        Predicate<ButtonComponent> predicate = object;
        object = buttonComponent2;
        Predicate<ButtonComponent> predicate2 = predicate == null ? buttonComponent -> (3 & 5) != 0 : predicate;
        ((ButtonComponent)object).ӄ = predicate2;
    }

    public void setWidth(double d2) {
        double d3;
        this.Ϝ = d3 = d2;
    }

    public boolean isPressed() {
        return this.ŵ;
    }

    @Override
    public boolean mouseScrolled(double d2, double d3, double d4) {
        return 5 >> 3;
    }

    @Override
    public void mouseReleased(double d2, double d3, int n) {
        int n2 = n;
        ButtonComponent buttonComponent = this;
        super.mouseReleased(d2, d3, n2);
        int n3 = 3 ^ 3;
        buttonComponent.ŵ = n3;
    }

    public ButtonComponent(Window window, String string, double d2, double d3, Runnable object) {
        Object object2;
        double d4;
        double d5;
        String string2;
        ButtonComponent buttonComponent2 = object3;
        Object object3 = object;
        object = buttonComponent2;
        ((WindowContent)object)(window);
        Predicate<ButtonComponent> predicate = buttonComponent -> 3 >> 1;
        ((ButtonComponent)object).ӄ = predicate;
        Object object4 = object;
        Object object5 = object;
        int n = 3 & 4;
        ((ButtonComponent)object).ŵ = n;
        ((ButtonComponent)object5).Ƨ = string2 = string;
        ((ButtonComponent)object5).Ϝ = d5 = d2;
        ((ButtonComponent)object4).ɤ = d4 = d3;
        ((ButtonComponent)object4).ʶ = object2 = object3;
    }

    public void setLabel(String object) {
        Object object2;
        ButtonComponent buttonComponent = object3;
        Object object3 = object;
        object = buttonComponent;
        ((ButtonComponent)object).Ƨ = object2 = object3;
    }

    /*
     * Exception decompiling
     */
    @Override
    public boolean mouseClicked(double var1, double var3, int var5) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl67 : ICONST_0 - null : trying to set 1 previously set to 2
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

    public void setAction(Runnable object) {
        Object object2;
        ButtonComponent buttonComponent = object3;
        Object object3 = object;
        object = buttonComponent;
        ((ButtonComponent)object).ʶ = object2 = object3;
    }

    /*
     * Exception decompiling
     */
    @Override
    public double getWidth() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl30 : DADD - null : trying to set 2 previously set to 4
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
    public boolean charTyped(char c2) {
        char c3 = c2;
        ButtonComponent buttonComponent = this;
        return 5 >> 3;
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }
}

