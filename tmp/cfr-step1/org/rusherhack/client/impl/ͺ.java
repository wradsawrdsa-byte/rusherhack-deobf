/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_11905
 *  net.minecraft.class_11908
 *  net.minecraft.class_11909
 *  net.minecraft.class_151
 *  net.minecraft.class_332
 */
package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_151;
import net.minecraft.class_332;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.graphic.IGraphic;
import org.rusherhack.client.api.render.graphic.VectorGraphic;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.ui.ElementHandlerBase;
import org.rusherhack.client.api.ui.window.WindowHandlerBase;
import org.rusherhack.client.impl.ē_0;
import org.rusherhack.client.impl.ż_0;
import org.rusherhack.client.impl.Ҡ;
import org.rusherhack.client.џ_0;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.logging.Logger;

public final class ͺ
extends ē_0 {
    public static IGraphic Ⱥ;
    public static IGraphic Ŏ;
    private static final Map f;

    static {
        f = new HashMap(13);
        Ŏ = null;
        Ⱥ = null;
    }

    @Override
    public boolean method_25421() {
        return (2 & 5) != 0;
    }

    public void method_16014(double d2, double d3) {
        super.method_16014(d2, d3);
        џ_0 џ_02 = џ_0.π;
        Ҡ ҡ = џ_0.Է();
        WindowHandlerBase windowHandlerBase = Ҡ.getWindowHandler();
        ElementHandlerBase.mouseMoved(d2, d3);
    }

    @Override
    public void method_25426() {
        super.method_25426();
    }

    /*
     * Exception decompiling
     */
    @Override
    public void method_25419() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl13 : INVOKESTATIC - null : trying to set 8 previously set to 4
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

    public boolean method_25400(class_11905 class_119052) {
        ͺ ͺ2;
        ͺ ͺ3 = ͺ2 = this;
        class_11905 class_119053 = class_119052;
        class_11905 class_119054 = class_119053;
        class_11905 class_119055 = class_119053;
        int n = class_11905.comp_4793();
        class_11905.comp_4794();
        џ_0 џ_02 = џ_0.π;
        Ҡ ҡ = џ_0.Է();
        WindowHandlerBase windowHandlerBase = Ҡ.getWindowHandler();
        WindowHandlerBase.charTyped((char)n);
        return super.method_25400(class_119052);
    }

    @Override
    public void method_25394(class_332 object, int n, int n2, float f) {
        ͺ ͺ2 = object2;
        Object object2 = object;
        object = ͺ2;
        super.method_25394((class_332)object2, n, n2, f);
        џ_0 џ_02 = џ_0.π;
        Ҡ ҡ = џ_0.Է();
        WindowHandlerBase windowHandlerBase = Ҡ.getWindowHandler();
        object2 = new RenderContext((class_332)object2, f);
        WindowHandlerBase windowHandlerBase2 = windowHandlerBase;
        double d2 = n2;
        double d3 = n;
        ElementHandlerBase.render((RenderContext)object2, d3, d2);
    }

    @Override
    public void method_25393() {
        џ_0 џ_02 = џ_0.π;
        Ҡ ҡ = џ_0.Է();
        WindowHandlerBase windowHandlerBase = Ҡ.getWindowHandler();
        WindowHandlerBase.tick();
        super.method_25393();
    }

    public ͺ() {
        ͺ ͺ2 = this;
        super(ElementBase.$("C,z!{2g"));
        try {
            ͺ ͺ3 = ͺ2;
            Ŏ = new VectorGraphic(ż_0.ġ("u t=b'o4d>(2u4w=n6tzt6u0b;tzp<i1h\"t{t#`"), 128, 128);
            ē_0.R(Ŏ);
            Ⱥ = new VectorGraphic(ElementBase.$("7a6| f-u&js7u5|,w6;2}+p*c6;!q#u0x1K,w*zkg3s"), 32, 32);
            return;
        }
        catch (Throwable throwable) {
            Logger logger = џ_0.Ԥ;
            Object[] objectArray = new Object[3 & 5];
            objectArray[5 >> 3] = throwable;
            Object[] objectArray2 = objectArray;
            ILog.error(ż_0.ġ("A4n9b1'!huk:f1'\"n;c:pun6h;to'"), objectArray2);
            return;
        }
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

    @Override
    public boolean method_25406(class_11909 class_119092) {
        ͺ ͺ2;
        ͺ ͺ3 = ͺ2 = this;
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
        return (3 & 5) != 0;
    }

    public boolean method_25404(class_11908 class_119082) {
        ͺ ͺ2 = this;
        int n = ē_0.Ғ();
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
        if (class_119086 == false) {
            if (bl) {
                return (3 & 5) != 0;
            }
            bl = super.method_25404(class_119082);
        }
        return bl;
    }

    @Override
    public float Ǩ() {
        џ_0 џ_02 = џ_0.π;
        Ҡ ҡ = џ_0.Է();
        WindowHandlerBase windowHandlerBase = Ҡ.getWindowHandler();
        return ElementHandlerBase.getScale();
    }

    @Override
    public boolean method_25403(class_11909 object, double d2, double d3) {
        ͺ ͺ2 = ͺ3;
        ͺ ͺ3 = object;
        object = ͺ2;
        return super.method_25403((class_11909)ͺ3, d2, d3);
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static String b(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c2;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c2 = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c2 = (char)(c2 | (char)(n3 & 0x3F));
                cArray[n++] = c2;
                continue;
            }
            if (i >= n2 - 2) continue;
            c2 = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c2 = (char)(c2 | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c2 = (char)(c2 | (char)(n3 & 0x3F));
            cArray[n++] = c2;
        }
        return new String(cArray, 0, n);
    }
}

