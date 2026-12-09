/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 */
package org.rusherhack.client.impl;

import net.minecraft.class_151;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.api.ui.panel.PanelItemBase;
import org.rusherhack.client.impl.Z;
import org.rusherhack.client.impl.ŝ_0;
import org.rusherhack.client.impl.Ȣ;
import org.rusherhack.client.impl.ȣ_0;
import org.rusherhack.client.impl.ԁ;
import org.rusherhack.core.setting.StringSetting;

public final class Ӥ
extends ԁ<StringSetting> {
    private String Ę;
    private boolean Ҩ;

    @Override
    public String Ъ() {
        boolean bl = ȣ_0.Д();
        if (this.Ҩ) {
            return "";
        }
        StringSetting stringSetting = (StringSetting)((ԁ)this).ƀ;
        return StringSetting.getDisplayValue();
    }

    @Override
    public boolean charTyped(char c2) {
        boolean bl = ȣ_0.Д();
        char c3 = c2;
        Ӥ ӥ = this;
        if (ӥ.Ҩ) {
            String string = ӥ.Ę + c3;
            ӥ.Ę = string;
            return (3 & 5) != 0;
        }
        return super.charTyped(c3);
    }

    /*
     * Exception decompiling
     */
    @Override
    public boolean keyTyped(int var1, int var2, int var3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl94 : ICONST_1 - null : trying to set 1 previously set to 3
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

    public String Ϊ() {
        return this.Ę;
    }

    @Override
    public boolean ф() {
        return (3 & 4) != 0;
    }

    public Ӥ(PanelBase<?> panelBase, ŝ_0 ŝ_02, StringSetting ԁ2) {
        String string;
        Ӥ ӥ = ԁ3;
        ԁ<Object> ԁ3 = ԁ2;
        ԁ<Object> ԁ4 = ԁ2 = ӥ;
        ԁ2(panelBase, ŝ_02, ԁ3);
        int n = 3 ^ 3;
        ((Ӥ)ԁ4).Ҩ = n;
        ((Ӥ)ԁ4).Ę = string = "";
    }

    @Override
    public void render(RenderContext object, double d2, double d3) {
        int n;
        Ӥ ӥ = object2;
        Object object2 = object;
        Object object3 = object = ӥ;
        Object object4 = object3;
        Object object5 = object3;
        Object object6 = object3;
        Object object7 = object3;
        PanelBase<?> panelBase = PanelItemBase.getPanel();
        PanelBase.getRenderer();
        PanelBase<?> panelBase2 = PanelItemBase.getPanel();
        PanelBase.getFontRenderer();
        ((Ȣ)((Object)panelBase2)).Ƈ = n = Z.ԏ(d2, d3);
        super.render((RenderContext)object2, d2, d3);
    }

    public boolean Ѷ() {
        return this.Ҩ;
    }

    private void ŷ() {
        StringSetting stringSetting = (StringSetting)((ԁ)this).ƀ;
        StringSetting.setValue(this.Ę);
    }

    /*
     * Exception decompiling
     */
    @Override
    public boolean mouseClicked(double var1, double var3, int var5) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl80 : GOTO - null : trying to set 2 previously set to 3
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
    public String Қ() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl41 : INVOKESTATIC - null : trying to set 1 previously set to 2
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

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }
}

