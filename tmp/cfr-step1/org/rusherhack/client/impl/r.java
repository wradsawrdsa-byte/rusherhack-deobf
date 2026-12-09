/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_11905
 *  net.minecraft.class_11908
 *  net.minecraft.class_11909
 *  net.minecraft.class_11910
 *  net.minecraft.class_151
 *  net.minecraft.class_2561
 *  net.minecraft.class_332
 *  net.minecraft.class_437
 */
package org.rusherhack.client.impl;

import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_11910;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.ui.ElementHandlerBase;
import org.rusherhack.client.api.ui.window.WindowHandlerBase;
import org.rusherhack.client.impl.ē_0;
import org.rusherhack.client.impl.ў_0;
import org.rusherhack.client.impl.Ҡ;
import org.rusherhack.client.џ_0;

public final class r
extends ў_0 {
    private final Window ƕ;

    public void method_16014(double d2, double d3) {
        super.method_16014(d2, d3);
        џ_0 џ_02 = џ_0.π;
        Ҡ ҡ = џ_0.Է();
        WindowHandlerBase windowHandlerBase = Ҡ.getWindowHandler();
        ElementHandlerBase.mouseMoved(d2, d3);
    }

    public boolean method_25406(class_11909 class_119092) {
        r r2;
        r r3 = r2 = this;
        class_11909 class_119093 = class_119092;
        class_11909 class_119094 = class_119093;
        class_11909 class_119095 = class_119093;
        double d2 = class_11909.comp_4798();
        double d3 = class_11909.comp_4799();
        int n = class_11909.method_74245();
        boolean bl = super.method_25406(class_119092);
        џ_0 џ_02 = џ_0.π;
        Ҡ ҡ = џ_0.Է();
        Ҡ.getWindowHandler();
        ElementHandlerBase.mouseReleased(d2, d3, n);
        return (2 ^ 3) != 0;
    }

    public boolean method_25404(class_11908 class_119082) {
        r r2 = this;
        int n = ē_0.ϵ();
        class_11908 class_119083 = class_119082;
        class_11908 class_119084 = class_119083;
        class_11908 class_119085 = class_119083;
        int n2 = class_11908.comp_4795();
        int n3 = class_11908.comp_4796();
        int n4 = class_11908.comp_4797();
        class_11908 class_119086 = class_119083;
        џ_0 џ_02 = џ_0.π;
        Ҡ ҡ = џ_0.Է();
        WindowHandlerBase windowHandlerBase = Ҡ.getWindowHandler();
        boolean bl = WindowHandlerBase.keyTyped(n2, n3, n4);
        if (class_119086 != false) {
            if (bl) {
                return 3 >> 1;
            }
            bl = super.method_25404(class_119082);
        }
        return bl;
    }

    /*
     * Exception decompiling
     */
    public boolean method_25402(class_11909 var1, boolean var2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl39 : INVOKESTATIC - null : trying to set 10 previously set to 7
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

    public boolean method_25401(double d2, double d3, double d4, double d5) {
        boolean bl = super.method_25401(d2, d3, d4, d5);
        int n = ē_0.ϵ();
        џ_0 џ_02 = џ_0.π;
        Ҡ ҡ = џ_0.Է();
        WindowHandlerBase windowHandlerBase = Ҡ.getWindowHandler();
        if (ElementHandlerBase.mouseScrolled(d2, d3, d5)) {
            return (4 ^ 5) != 0;
        }
        return bl;
    }

    public Window ç() {
        return this.ƕ;
    }

    @Override
    public void method_25393() {
        џ_0 џ_02 = џ_0.π;
        Ҡ ҡ = џ_0.Է();
        WindowHandlerBase windowHandlerBase = Ҡ.getWindowHandler();
        WindowHandlerBase.tick();
        super.method_25393();
    }

    @Override
    public void method_25419() {
        r r2 = this;
        super.method_25419();
        Window window = r2.ƕ;
        Window.onClose();
        r r3 = this;
        r.method_25406(new class_11909(0.0, 0.0, new class_11910(3 ^ 3, 3 & 4)));
    }

    public boolean method_25400(class_11905 class_119052) {
        r r2;
        r r3 = r2 = this;
        class_11905 class_119053 = class_119052;
        char c2 = (char)class_11905.comp_4793();
        џ_0 џ_02 = џ_0.π;
        Ҡ ҡ = џ_0.Է();
        WindowHandlerBase windowHandlerBase = Ҡ.getWindowHandler();
        WindowHandlerBase.charTyped(c2);
        return super.method_25400(class_119052);
    }

    public void method_25426() {
        super.method_25426();
    }

    public r(Window object, class_437 class_4372) {
        r r2 = window;
        Window window = object;
        object = r2;
        super((class_2561)class_2561.method_43470((String)window.getDisplayName()), class_4372);
        ((r)((Object)object)).ƕ = window;
    }

    @Override
    public boolean method_25421() {
        return (3 & 4) != 0;
    }

    @Override
    public void method_25394(class_332 class_3322, int n, int n2, float f) {
        r r2 = this;
        super.method_25394(class_3322, n, n2, f);
        џ_0 џ_02 = џ_0.π;
        Ҡ ҡ = џ_0.Է();
        Object object = this = Ҡ.getWindowHandler();
        double d2 = n2;
        double d3 = n;
        ElementHandlerBase.render(new RenderContext(class_3322, f), d3, d2);
    }

    private static class_151 b(class_151 class_1512) {
        return class_1512;
    }
}

