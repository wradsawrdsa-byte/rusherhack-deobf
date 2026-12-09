/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_11905
 *  net.minecraft.class_11908
 *  net.minecraft.class_11909
 *  net.minecraft.class_11910
 *  net.minecraft.class_151
 *  net.minecraft.class_332
 */
package org.rusherhack.client.impl;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_11910;
import net.minecraft.class_151;
import net.minecraft.class_332;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.graphic.IGraphic;
import org.rusherhack.client.api.render.graphic.VectorGraphic;
import org.rusherhack.client.api.ui.ElementHandlerBase;
import org.rusherhack.client.api.ui.panel.PanelHandlerBase;
import org.rusherhack.client.api.ui.theme.ITheme;
import org.rusherhack.client.impl.û_0;
import org.rusherhack.client.impl.ē_0;
import org.rusherhack.client.impl.Ҡ;
import org.rusherhack.client.џ_0;
import org.rusherhack.core.interfaces.IReferenceable;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.logging.Logger;
import org.rusherhack.core.utils.StringUtils;
import org.rusherhack.core.utils.Timer;

public final class Ⱦ
extends ē_0 {
    public static IGraphic π;
    public static boolean Ƌ;
    private static final Map f;

    @Override
    public void method_25419() {
        Ⱦ ⱦ = iReferenceable;
        int n = ē_0.ϵ();
        Ⱦ ⱦ2 = ⱦ;
        boolean bl = Ⱦ.method_25406(new class_11909(0.0, 0.0, new class_11910(2 & 5, 3 ^ 3)));
        џ_0 џ_02 = џ_0.π;
        Ҡ ҡ = џ_0.Է();
        IReferenceable iReferenceable = Ҡ.getClickGuiTheme();
        џ_0 џ_03 = џ_0.π;
        û_0 û_02 = џ_0.ʬ();
        џ_0.π.Է();
        û_0.saveConfig(Ҡ.ը((ITheme)iReferenceable));
        super.method_25419();
    }

    static {
        f = new HashMap(13);
        Ƌ = 5 >> 3;
    }

    public boolean method_25404(class_11908 class_119082) {
        Ⱦ ⱦ = this;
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
        PanelHandlerBase<?> panelHandlerBase = Ҡ.getClickGuiHandler();
        boolean bl = ElementHandlerBase.keyTyped(n2, n3, n4);
        if (class_119086 != false) {
            if (bl) {
                Ƌ = 3 >> 1;
                return 3 >> 1;
            }
            Ƌ = false;
            bl = super.method_25404(class_119082);
        }
        return bl;
    }

    @Override
    public boolean method_25403(class_11909 object, double d2, double d3) {
        Ⱦ ⱦ = ⱦ2;
        Ⱦ ⱦ2 = object;
        object = ⱦ;
        return super.method_25403((class_11909)ⱦ2, d2, d3);
    }

    public Ⱦ() {
        Ⱦ ⱦ = this;
        super(StringUtils.$("'=\r28"));
        try {
            Ⱦ ⱦ2 = ⱦ;
            π = new VectorGraphic(Timer.$("8M9P/J\"Y)Se_8Y:P#[99[8]/V9)T#[!_?QdK<_"), 64, 64);
            ē_0.R(π);
            return;
        }
        catch (IOException iOException) {
            Logger logger = џ_0.Ԥ;
            Object[] objectArray = new Object[3 & 5];
            objectArray[3 ^ 3] = iOException;
            Object[] objectArray2 = objectArray;
            ILog.error(StringUtils.$("\"0\r=5D%q\b>5D\b8:#-q\r2?"), objectArray2);
            return;
        }
    }

    @Override
    public void method_25394(class_332 class_3322, int n, int n2, float f) {
        Ⱦ ⱦ = globals;
        џ_0 џ_02 = џ_0.π;
        Ҡ ҡ = џ_0.Է();
        Globals globals = Ҡ.getClickGuiHandler();
        super.method_25394(class_3322, n, n2, f);
        Globals globals2 = globals;
        double d2 = n2;
        double d3 = n;
        ElementHandlerBase.render(new RenderContext(class_3322, f), d3, d2);
    }

    @Override
    public boolean method_25402(class_11909 class_119092, boolean bl) {
        Ⱦ ⱦ = this;
        int n = ē_0.Ғ();
        class_11909 class_119093 = class_119092;
        class_11909 class_119094 = class_119093;
        class_11909 class_119095 = class_119093;
        double d2 = class_11909.comp_4798();
        double d3 = class_11909.comp_4799();
        int n2 = class_11909.method_74245();
        class_11909 class_119096 = class_119093;
        џ_0 џ_02 = џ_0.π;
        Ҡ ҡ = џ_0.Է();
        PanelHandlerBase<?> panelHandlerBase = Ҡ.getClickGuiHandler();
        boolean bl2 = ElementHandlerBase.mouseClicked(d2, d3, n2);
        if (class_119096 == false) {
            if (bl2) {
                return 3 >> 1;
            }
            bl2 = super.method_25402(class_119092, bl);
        }
        if (class_119096 == false) {
            if (bl2) {
                return (3 & 5) != 0;
            }
            bl2 = false;
        }
        return bl2;
    }

    @Override
    public boolean method_25406(class_11909 class_119092) {
        Ⱦ ⱦ;
        Ⱦ ⱦ2 = ⱦ = this;
        class_11909 class_119093 = class_119092;
        class_11909 class_119094 = class_119093;
        class_11909 class_119095 = class_119093;
        class_11909 class_119096 = class_119093;
        double d2 = class_11909.comp_4798();
        double d3 = class_11909.comp_4799();
        int n = class_11909.method_74245();
        џ_0 џ_02 = џ_0.π;
        Ҡ ҡ = џ_0.Է();
        PanelHandlerBase<?> panelHandlerBase = Ҡ.getClickGuiHandler();
        ElementHandlerBase.mouseReleased(d2, d3, n);
        super.method_25406(class_119092);
        return (2 ^ 3) != 0;
    }

    public boolean method_25400(class_11905 class_119052) {
        Ⱦ ⱦ = this;
        int n = ē_0.ϵ();
        class_11905 class_119053 = class_119052;
        class_11905 class_119054 = class_119053;
        int n2 = class_11905.comp_4793();
        class_11905.comp_4794();
        class_11905 class_119055 = class_119053;
        џ_0 џ_02 = џ_0.π;
        Ҡ ҡ = џ_0.Է();
        PanelHandlerBase<?> panelHandlerBase = Ҡ.getClickGuiHandler();
        boolean bl = ElementHandlerBase.charTyped((char)n2);
        if (class_119055 != false) {
            if (bl) {
                return (2 ^ 3) != 0;
            }
            bl = super.method_25400(class_119052);
        }
        return bl;
    }

    /*
     * Exception decompiling
     */
    @Override
    public void method_25426() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl39 : ALOAD - null : trying to set 3 previously set to 4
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

    public void method_16014(double d2, double d3) {
        џ_0 џ_02 = џ_0.π;
        Ҡ ҡ = џ_0.Է();
        PanelHandlerBase<?> panelHandlerBase = Ҡ.getClickGuiHandler();
        ElementHandlerBase.mouseMoved(d2, d3);
        super.method_16014(d2, d3);
    }

    @Override
    public float Ǩ() {
        џ_0 џ_02 = џ_0.π;
        Ҡ ҡ = џ_0.Է();
        PanelHandlerBase<?> panelHandlerBase = Ҡ.getClickGuiHandler();
        return ElementHandlerBase.getScale();
    }

    public boolean method_25401(double d2, double d3, double d4, double d5) {
        int n = ē_0.ϵ();
        џ_0 џ_02 = џ_0.π;
        Ҡ ҡ = џ_0.Է();
        PanelHandlerBase<?> panelHandlerBase = Ҡ.getClickGuiHandler();
        if (ElementHandlerBase.mouseScrolled(d2, d3, d5)) {
            return (4 ^ 5) != 0;
        }
        return super.method_25401(d2, d3, d4, d5);
    }

    @Override
    public void method_25393() {
        super.method_25393();
        џ_0 џ_02 = џ_0.π;
        Ҡ ҡ = џ_0.Է();
        PanelHandlerBase<?> panelHandlerBase = Ҡ.getClickGuiHandler();
        ElementHandlerBase.tick();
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

