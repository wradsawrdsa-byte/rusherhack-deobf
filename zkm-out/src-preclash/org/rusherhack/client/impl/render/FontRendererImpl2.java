/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.chat.Component
 *  net.minecraft.client.gui.Font
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.font.FontSet
 *  com.mojang.blaze3d.font.GlyphProvider
 *  com.mojang.blaze3d.vertex.PoseStack
 *  net.minecraft.network.chat.MutableComponent
 *  net.minecraft.network.chat.FormattedText
 *  net.minecraft.util.FormattedCharSequence
 */
package org.rusherhack.client.impl.render;

import java.security.Key;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.font.FontSet;
import com.mojang.blaze3d.font.GlyphProvider;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.util.FormattedCharSequence;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.impl.render.field_0113;
import org.rusherhack.client.impl.render.C_021A;

public final class FontRendererImpl2
implements IFontRenderer {
    private boolean member_0131;
    public static final String field_02A0;
    public static final FontRendererImpl2 C_0478;
    private boolean member_03A6;
    private static final float C_0201 = 5.0f;
    private int Rusherhack$154;
    private static int ResizeableWindowImpl4;
    private field_0113 BlockListSetting$4;
    private FontSet Module_60D6F7;
    private final Font Game$5;
    private Font C_00F0;
    public static final FontRendererImpl2 member_0371;
    private GlyphProvider member_02B4;
    private GuiGraphics CommandImpl;
    private static final long elementCodec;
    private static final long f;

    @Override
    public boolean isBuilding() {
        return this.member_03A6;
    }

    @Override
    public void popScissorBox() {
    }

    @Override
    public void setDefaultShadowState(boolean bl) {
        boolean bl2;
        boolean bl3 = bl;
        FontRendererImpl2 local_01710032 = this;
        local_01710032.member_0131 = bl2 = bl3;
    }

    public FontRendererImpl2(Font object) {
        int n;
        FontRendererImpl2 local_01710032 = local_01710033;
        FontRendererImpl2 local_01710033 = object;
        Object object2 = object = local_01710032;
        int n2 = (int)f;
        Object object3 = object;
        Object object4 = object;
        Object object5 = object;
        int n3 = 3 ^ 3;
        ((FontRendererImpl2)object5).member_03A6 = n3;
        int n4 = 2 ^ 3;
        ((FontRendererImpl2)object5).member_0131 = n4;
        Object var10_4 = null;
        ((FontRendererImpl2)object4).C_00F0 = var10_4;
        Object var11_5 = null;
        ((FontRendererImpl2)object4).BlockListSetting$4 = var11_5;
        Object var12_6 = null;
        ((FontRendererImpl2)object3).member_02B4 = var12_6;
        Object var13_7 = null;
        ((FontRendererImpl2)object3).Module_60D6F7 = var13_7;
        ((FontRendererImpl2)object2).Rusherhack$154 = n = n2;
        object2.Game$5 = local_01710033;
    }

    @Override
    public boolean getDefaultShadowState() {
        return this.member_0131;
    }

    /*
     * Exception decompiling
     */
    @Override
    public void end() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl23 : ACONST_NULL - null : trying to set 1 previously set to 2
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
     * Enabled aggressive block sorting
     */
    static {
        elementCodec = 46718221575680L;
        long l = elementCodec ^ 0x9EE465D282CL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 4649733507568531085L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                f = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                member_0371 = new FontRendererImpl2(Globals.mc.font);
                C_0478 = new FontRendererImpl2(Globals.mc.font);
                ResizeableWindowImpl4 = 2 & 5;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    /*
     * Exception decompiling
     */
    public void method_0523(field_0113 var1, int var2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl81 : ALOAD_1 - null : trying to set 2 previously set to 3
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
    public double getFontHeight() {
        String[] stringArray = C_021A.Module_5F6448();
        if (this.C_00F0 != null) {
            return (double)this.Rusherhack$154 / 2.0;
        }
        Objects.requireNonNull(this.Game$5);
        return 9.0;
    }

    @Override
    public void scissorBox(double d2, double d3, double d4, double d5) {
    }

    public Font Module_425F2B() {
        String[] stringArray = C_021A.Module_5F6448();
        if (this.C_00F0 == null) {
            return this.Game$5;
        }
        return this.C_00F0;
    }

    @Override
    public double drawString(PoseStack object, FormattedCharSequence class_54812, double d2, double d3, int n, boolean bl) {
        FontRendererImpl2 local_01710032 = local_01710033;
        FontRendererImpl2 local_01710033 = object;
        Object object2 = object = local_01710032;
        Object object3 = object2;
        local_01710033 = FontRendererImpl2.Module_425F2B();
        GuiGraphics class_3322 = ((FontRendererImpl2)object2).CommandImpl;
        boolean bl2 = bl;
        int n2 = n;
        int n3 = (int)d3;
        int n4 = (int)d2;
        FormattedCharSequence class_54813 = class_54812;
        GuiGraphics.a((Font)((Font)local_01710033), (FormattedCharSequence)class_54813, (int)n4, (int)n3, (int)n2, (boolean)bl2);
        double d4 = d2;
        return (double)(local_01710033 + (double)Font.width((FormattedCharSequence)class_54812));
    }

    @Override
    public double drawString(PoseStack object, String string, double d2, double d3, int n, boolean bl) {
        FontRendererImpl2 local_01710032 = local_01710033;
        FontRendererImpl2 local_01710033 = object;
        Object object2 = object = local_01710032;
        Object object3 = object2;
        local_01710033 = FontRendererImpl2.Module_425F2B();
        GuiGraphics class_3322 = ((FontRendererImpl2)object2).CommandImpl;
        boolean bl2 = bl;
        int n2 = n;
        int n3 = (int)d3;
        int n4 = (int)d2;
        String string2 = string;
        GuiGraphics.a((Font)((Font)local_01710033), (String)string2, (int)n4, (int)n3, (int)n2, (boolean)bl2);
        double d4 = d2;
        return (double)(local_01710033 + (double)Font.b((String)string));
    }

    /*
     * Exception decompiling
     */
    @Override
    public double drawWrappedText(PoseStack var1, FormattedText var2, double var3, double var5, int var7, boolean var8, double var9, double var11) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl21 : INVOKESTATIC - null : trying to set 8 previously set to 4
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
    public double getStringWidth(String object) {
        FontRendererImpl2 local_01710032 = object2;
        Object object2 = object;
        Object object3 = object = local_01710032;
        Font PackMetadataSection = FontRendererImpl2.Module_425F2B();
        return Font.b((String)((String)object2));
    }

    /*
     * Exception decompiling
     */
    private void EventCancellableImpl() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl51 : ALOAD_0 - null : trying to set 1 previously set to 2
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
    public void begin(GuiGraphics var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl27 : ICONST_3 - null : trying to set 1 previously set to 2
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
    private GlyphProvider member_022B(field_0113 var1, float var2, float var3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: non catch before exception catch block
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2354)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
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
    public double drawWrappedText(PoseStack class_45872, String string, double d2, double d3, int n, boolean bl, double d4, double d5) {
        FontRendererImpl2 local_01710032;
        boolean bl2 = bl;
        FontRendererImpl2 local_01710033 = local_01710032 = this;
        double d6 = d5;
        double d7 = d4;
        boolean bl3 = bl2;
        int n2 = n;
        double d8 = d3;
        double d9 = d2;
        MutableComponent class_52502 = Component.literal((String)string);
        return FontRendererImpl2.drawWrappedText(class_45872, (FormattedText)class_52502, d9, d8, n2, bl3, d7, d6);
    }

    private static Throwable keyCodec(Throwable throwable) {
        return throwable;
    }

    private static String keyCodec(byte[] byArray) {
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

