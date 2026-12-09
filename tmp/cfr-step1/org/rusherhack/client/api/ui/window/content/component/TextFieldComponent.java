/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 */
package org.rusherhack.client.api.ui.window.content.component;

import java.security.Key;
import java.util.function.Consumer;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.content.component.TextComponent;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.api.utils.objects.TextField;
import org.rusherhack.client.impl.render.ɭ;
import org.rusherhack.core.interfaces.IScrollable;
import org.rusherhack.core.utils.Timer;

public class TextFieldComponent
extends WindowContent {
    private Consumer<String> ɳ;
    private final Timer ƙ;
    public final TextField textField;
    public boolean focused;
    private boolean ɧ;
    private final boolean ȿ;
    private final double ɕ;
    private final Timer Õ;
    private String ȭ;
    private double Ņ;
    private static final long a = 70195524075020L;
    private static final long d;

    public TextField getTextField() {
        return this.textField;
    }

    @Override
    public double getHeight() {
        TextFieldComponent textFieldComponent = this;
        IFontRenderer iFontRenderer = WindowContent.getFontRenderer();
        return IFontRenderer.getFontHeight() * this.ɕ;
    }

    public void setWidth(double d2) {
        double d3;
        this.Ņ = d3 = d2;
    }

    public String getLabel() {
        return this.ȭ;
    }

    /*
     * Exception decompiling
     */
    @Override
    public boolean keyTyped(int var1, int var2, int var3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl86 : IRETURN - null : trying to set 3 previously set to 4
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
    public double getWidth() {
        return this.Ņ;
    }

    /*
     * Exception decompiling
     */
    @Override
    public void renderContent(double var1, double var3, WindowView var5) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl343 : ALOAD_1 - null : trying to set 12 previously set to 14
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
    public void setFocused(boolean var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl29 : RETURN - null : trying to set 0 previously set to 1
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

    public void setValue(String object) {
        TextFieldComponent textFieldComponent = object2;
        Object object2 = object;
        Object object3 = object = textFieldComponent;
        Object object4 = object3;
        TextField textField = ((TextFieldComponent)object3).textField;
        TextField.reset();
        TextField textField2 = ((TextFieldComponent)((Object)textField)).textField;
        TextField.insertText((String)object2);
    }

    public TextFieldComponent(Window window, String object, double d2) {
        TextFieldComponent textFieldComponent = object2;
        Object object2 = object;
        object = textFieldComponent;
        ((TextFieldComponent)object)(window, (String)object2, d2, 3 >> 2);
    }

    public TextFieldComponent(Window window, String string, double d2, boolean bl) {
        double d3;
        String string2;
        boolean bl2 = bl;
        TextFieldComponent textFieldComponent = this;
        int[] nArray = TextComponent.æ();
        TextFieldComponent textFieldComponent2 = textFieldComponent;
        TextFieldComponent textFieldComponent3 = textFieldComponent;
        super(window);
        TextFieldComponent textFieldComponent4 = textFieldComponent;
        textFieldComponent3.textField = new TextField();
        int n = 3 >> 2;
        textFieldComponent3.focused = n;
        TextFieldComponent textFieldComponent5 = textFieldComponent;
        textFieldComponent3.Õ = new Timer();
        TextFieldComponent textFieldComponent6 = textFieldComponent;
        textFieldComponent.ƙ = new Timer();
        int n2 = 3 >> 2;
        textFieldComponent2.ɧ = n2;
        Consumer<String> consumer = object -> {
            TextFieldComponent textFieldComponent = object2;
            Object object2 = object;
            object = textFieldComponent;
            int n = 3 ^ 3;
            ((TextFieldComponent)object).focused = n;
        };
        textFieldComponent2.ɳ = consumer;
        int[] nArray2 = nArray;
        TextFieldComponent textFieldComponent7 = textFieldComponent;
        TextFieldComponent textFieldComponent8 = textFieldComponent;
        textFieldComponent8.ȭ = string2 = string;
        textFieldComponent8.Ņ = d3 = d2;
        textFieldComponent7.ɕ = 1.25;
        textFieldComponent7.ȿ = bl2;
    }

    public String getValue() {
        TextField textField = this.textField;
        return TextField.getDisplayText();
    }

    /*
     * Exception decompiling
     */
    @Override
    public boolean mouseClicked(double var1, double var3, int var5) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl48 : IRETURN - null : trying to set 2 previously set to 3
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

    public void setCharacterFilter(Predicate<Character> object) {
        TextFieldComponent textFieldComponent = object2;
        Object object2 = object;
        object = textFieldComponent;
        TextField textField = ((TextFieldComponent)object).textField;
        TextField.setCharacterFilter((Predicate)object2);
    }

    @Override
    public void unfocus() {
        int n = 5 >> 3;
        this.focused = n;
    }

    public void setLabel(String object) {
        Object object2;
        TextFieldComponent textFieldComponent = object3;
        Object object3 = object;
        object = textFieldComponent;
        ((TextFieldComponent)object).ȭ = object2 = object3;
    }

    @Override
    public boolean mouseScrolled(double d2, double d3, double d4) {
        return (2 & 5) != 0;
    }

    /*
     * Exception decompiling
     */
    @Override
    public boolean charTyped(char var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl65 : ILOAD_0 - null : trying to set 3 previously set to 4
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

    public boolean isFocused() {
        return this.focused;
    }

    public void setReturnCallback(Consumer<String> object) {
        Object object2;
        TextFieldComponent textFieldComponent = object3;
        Object object3 = object;
        object = textFieldComponent;
        ((TextFieldComponent)object).ɳ = object2 = object3;
    }

    public String getDisplayValue() {
        int[] nArray = TextComponent.æ();
        if (this.ȿ) {
            TextField textField = this.textField;
            String string = TextField.getDisplayText();
            String string2 = "*";
            return String.replaceAll(ɭ.ȭ("1"), string2);
        }
        TextField textField = this.textField;
        return TextField.getDisplayText();
    }

    public TextFieldComponent(Window iScrollable, double d2) {
        TextFieldComponent textFieldComponent = iScrollable2;
        IScrollable iScrollable2 = iScrollable;
        iScrollable = textFieldComponent;
        super((Window)iScrollable2, "", d2);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = a ^ 0x29496DB77A5CL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 2518272946341153315L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                d = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }
}

