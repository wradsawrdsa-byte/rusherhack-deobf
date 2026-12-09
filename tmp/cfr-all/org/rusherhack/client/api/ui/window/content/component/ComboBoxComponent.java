/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 */
package org.rusherhack.client.api.ui.window.content.component;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.function.Consumer;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.view.WindowView;

public final class ComboBoxComponent
extends WindowContent {
    private boolean ю;
    private final ArrayList<String> ѽ;
    private String Ȏ;
    private double œ;
    private Consumer<String> Ǫ;

    @Override
    public void renderContent(double d2, double d3, WindowView windowContent) {
        ComboBoxComponent comboBoxComponent = windowContent2;
        WindowContent windowContent2 = windowContent;
        windowContent = comboBoxComponent;
    }

    public void setHeight(double d2) {
        double d3;
        this.œ = d3 = d2;
    }

    public void setOpen(boolean bl) {
        boolean bl2;
        boolean bl3 = bl;
        ComboBoxComponent comboBoxComponent = this;
        comboBoxComponent.ю = bl2 = bl3;
    }

    public boolean isOpen() {
        return this.ю;
    }

    public List<String> getOptions() {
        return this.ѽ;
    }

    public ComboBoxComponent(Window window, String ... stringArray) {
        String[] stringArray2 = stringArray3;
        String[] stringArray3 = stringArray;
        stringArray = stringArray2;
        super(window, stringArray3, (Consumer<String>)null);
    }

    public void setCallback(Consumer<String> object) {
        Object object2;
        ComboBoxComponent comboBoxComponent = object3;
        Object object3 = object;
        object = comboBoxComponent;
        ((ComboBoxComponent)object).Ǫ = object2 = object3;
    }

    @Override
    public void unfocus() {
        ComboBoxComponent comboBoxComponent = this;
        ComboBoxComponent.setOpen(3 >> 2);
    }

    public ComboBoxComponent(Window window, Enum<?> object) {
        ComboBoxComponent comboBoxComponent = object2;
        Object object2 = object;
        object = comboBoxComponent;
        ((ComboBoxComponent)object)(window, (String[])Arrays.stream((Enum[])object2.getClass().getEnumConstants()).map(Enum::name).toArray(), (Consumer<String>)null);
    }

    public Consumer<String> getCallback() {
        return this.Ǫ;
    }

    @Override
    public double getHeight() {
        return this.œ;
    }

    /*
     * Exception decompiling
     */
    @Override
    public double getWidth() {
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

    @Override
    public boolean charTyped(char c2) {
        char c3 = c2;
        ComboBoxComponent comboBoxComponent = this;
        return 5 >> 3;
    }

    @Override
    public boolean mouseScrolled(double d2, double d3, double d4) {
        return (3 ^ 3) != 0;
    }

    @Override
    public boolean keyTyped(int n, int n2, int n3) {
        int n4 = n3;
        ComboBoxComponent comboBoxComponent = this;
        return 3 >> 2;
    }

    /*
     * Exception decompiling
     */
    public String getSelected() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl31 : ARETURN - null : trying to set 1 previously set to 2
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

    public ComboBoxComponent(Window window, String[] stringArray, Consumer<String> consumer) {
        double d2;
        String string;
        String[] stringArray2 = stringArray3;
        String[] stringArray3 = stringArray;
        stringArray = stringArray2;
        super(window);
        String[] stringArray4 = stringArray;
        stringArray.ѽ = new ArrayList();
        Object var10_4 = null;
        ((ComboBoxComponent)stringArray).Ȏ = var10_4;
        int n = 2 & 5;
        ((ComboBoxComponent)stringArray).ю = n;
        ArrayList<String> arrayList = ((ComboBoxComponent)stringArray).ѽ;
        ArrayList.addAll((Collection)Arrays.asList((Object[])stringArray3));
        ((ComboBoxComponent)stringArray).Ȏ = string = stringArray3[3 ^ 3];
        ((ComboBoxComponent)stringArray).œ = d2 = 12.0;
        Consumer<String> consumer2 = consumer;
        ((ComboBoxComponent)stringArray).Ǫ = consumer2;
    }

    public String getSelectedOption() {
        ComboBoxComponent comboBoxComponent = this;
        return ComboBoxComponent.getSelected();
    }

    /*
     * Exception decompiling
     */
    public void setSelected(String var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl64 : RETURN - null : trying to set 6 previously set to 9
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
    public boolean mouseClicked(double d2, double d3, int n) {
        int n2 = n;
        ComboBoxComponent comboBoxComponent = this;
        return 5 >> 3;
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }
}

