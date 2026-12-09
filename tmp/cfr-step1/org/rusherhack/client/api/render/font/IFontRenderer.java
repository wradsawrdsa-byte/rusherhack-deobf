/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 *  net.minecraft.class_2477
 *  net.minecraft.class_332
 *  net.minecraft.class_4587
 *  net.minecraft.class_5348
 *  net.minecraft.class_5481
 */
package org.rusherhack.client.api.render.font;

import java.util.List;
import net.minecraft.class_151;
import net.minecraft.class_2477;
import net.minecraft.class_332;
import net.minecraft.class_4587;
import net.minecraft.class_5348;
import net.minecraft.class_5481;
import org.rusherhack.client.api.render.IScissorable;

public interface IFontRenderer
extends IScissorable {
    public double drawString(class_4587 var1, String var2, double var3, double var5, int var7, boolean var8);

    default public double drawWrappedText(class_5348 class_53482, double d2, double d3, int n, boolean bl, double d4, double d5) {
        IFontRenderer iFontRenderer;
        boolean bl2 = bl;
        IFontRenderer iFontRenderer2 = iFontRenderer = this;
        double d6 = d5;
        double d7 = d4;
        boolean bl3 = bl2;
        int n2 = n;
        double d8 = d3;
        double d9 = d2;
        class_5348 class_53483 = class_53482;
        return IFontRenderer.drawWrappedText((class_4587)null, class_53483, d9, d8, n2, bl3, d7, d6);
    }

    public double getFontHeight();

    default public double drawString(class_5481 class_54812, double d2, double d3, int n) {
        IFontRenderer iFontRenderer;
        int n2 = n;
        IFontRenderer iFontRenderer2 = iFontRenderer = this;
        Object v1 = null;
        boolean bl = IFontRenderer.getDefaultShadowState();
        IFontRenderer iFontRenderer3 = iFontRenderer;
        int n3 = n2;
        double d4 = d3;
        double d5 = d2;
        return IFontRenderer.drawString((class_4587)class_54812, (class_5481)d5, d4, (double)n3, (int)iFontRenderer3, bl);
    }

    default public double drawString(String string, double d2, double d3, int n) {
        IFontRenderer iFontRenderer;
        int n2 = n;
        IFontRenderer iFontRenderer2 = iFontRenderer = this;
        Object v1 = null;
        boolean bl = IFontRenderer.getDefaultShadowState();
        IFontRenderer iFontRenderer3 = iFontRenderer;
        int n3 = n2;
        double d4 = d3;
        double d5 = d2;
        return IFontRenderer.drawString((class_4587)string, (String)d5, d4, (double)n3, (int)iFontRenderer3, bl);
    }

    public double drawWrappedText(class_4587 var1, String var2, double var3, double var5, int var7, boolean var8, double var9, double var11);

    public void setDefaultShadowState(boolean var1);

    /*
     * Exception decompiling
     */
    default public String trimStringToWidth(String var1, double var2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl29 : ALOAD_1 - null : trying to set 7 previously set to 2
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

    default public double drawString(class_5348 class_53482, double d2, double d3, int n) {
        IFontRenderer iFontRenderer;
        int n2 = n;
        IFontRenderer iFontRenderer2 = iFontRenderer = this;
        Object v1 = null;
        class_2477 class_24772 = class_2477.method_10517();
        boolean bl = IFontRenderer.getDefaultShadowState();
        IFontRenderer iFontRenderer3 = iFontRenderer;
        int n3 = n2;
        double d4 = d3;
        double d5 = d2;
        return IFontRenderer.drawString((class_4587)class_2477.method_30934((class_5348)class_53482), (class_5481)d5, d4, (double)n3, (int)iFontRenderer3, bl);
    }

    public double drawString(class_4587 var1, class_5481 var2, double var3, double var5, int var7, boolean var8);

    default public double drawWrappedText(class_5348 class_53482, double d2, double d3, int n, double d4, double d5) {
        IFontRenderer iFontRenderer;
        int n2 = n;
        IFontRenderer iFontRenderer2 = iFontRenderer = this;
        Object v1 = null;
        double d6 = d5;
        double d7 = d4;
        boolean bl = IFontRenderer.getDefaultShadowState();
        IFontRenderer iFontRenderer3 = iFontRenderer;
        int n3 = n2;
        double d8 = d3;
        double d9 = d2;
        return IFontRenderer.drawWrappedText((class_4587)class_53482, (class_5348)d9, d8, (double)n3, (int)iFontRenderer3, bl, d7, d6);
    }

    /*
     * Exception decompiling
     */
    default public List<String> splitString(String var1, double var2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl40 : ILOAD_0 - null : trying to set 5 previously set to 3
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

    public double getStringWidth(String var1);

    default public double drawWrappedText(String string, double d2, double d3, int n, boolean bl, double d4, double d5) {
        IFontRenderer iFontRenderer;
        boolean bl2 = bl;
        IFontRenderer iFontRenderer2 = iFontRenderer = this;
        double d6 = d5;
        double d7 = d4;
        boolean bl3 = bl2;
        int n2 = n;
        double d8 = d3;
        double d9 = d2;
        String string2 = string;
        return IFontRenderer.drawWrappedText((class_4587)null, string2, d9, d8, n2, bl3, d7, d6);
    }

    public double drawWrappedText(class_4587 var1, class_5348 var2, double var3, double var5, int var7, boolean var8, double var9, double var11);

    default public double drawString(String string, double d2, double d3, int n, boolean bl) {
        IFontRenderer iFontRenderer;
        boolean bl2 = bl;
        IFontRenderer iFontRenderer2 = iFontRenderer = this;
        boolean bl3 = bl2;
        int n2 = n;
        double d4 = d3;
        double d5 = d2;
        String string2 = string;
        return IFontRenderer.drawString((class_4587)null, string2, d5, d4, n2, bl3);
    }

    default public double drawWrappedText(String string, double d2, double d3, int n, double d4, double d5) {
        IFontRenderer iFontRenderer;
        int n2 = n;
        IFontRenderer iFontRenderer2 = iFontRenderer = this;
        Object v1 = null;
        double d6 = d5;
        double d7 = d4;
        boolean bl = IFontRenderer.getDefaultShadowState();
        IFontRenderer iFontRenderer3 = iFontRenderer;
        int n3 = n2;
        double d8 = d3;
        double d9 = d2;
        return IFontRenderer.drawWrappedText((class_4587)string, (String)d9, d8, (double)n3, (int)iFontRenderer3, bl, d7, d6);
    }

    public boolean getDefaultShadowState();

    public void begin(class_332 var1);

    public void end();

    default public double drawString(class_5348 class_53482, double d2, double d3, int n, boolean bl) {
        IFontRenderer iFontRenderer;
        boolean bl2 = bl;
        IFontRenderer iFontRenderer2 = iFontRenderer = this;
        Object v1 = null;
        boolean bl3 = bl2;
        int n2 = n;
        double d4 = d3;
        double d5 = d2;
        class_5481 class_54812 = class_2477.method_30934((class_5348)class_53482);
        return IFontRenderer.drawString((class_4587)class_2477.method_10517(), class_54812, d5, d4, n2, bl3);
    }

    default public double drawString(class_5481 class_54812, double d2, double d3, int n, boolean bl) {
        IFontRenderer iFontRenderer;
        boolean bl2 = bl;
        IFontRenderer iFontRenderer2 = iFontRenderer = this;
        boolean bl3 = bl2;
        int n2 = n;
        double d4 = d3;
        double d5 = d2;
        class_5481 class_54813 = class_54812;
        return IFontRenderer.drawString((class_4587)null, class_54813, d5, d4, n2, bl3);
    }

    public boolean isBuilding();

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }
}

