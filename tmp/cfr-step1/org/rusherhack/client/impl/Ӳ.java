/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.ui.ScaledElementBase;
import org.rusherhack.client.impl.ż_0;
import org.rusherhack.client.impl.ȡ;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.animation.Easing;
import org.rusherhack.core.interfaces.IClickable;
import org.rusherhack.core.interfaces.ITickable;
import org.rusherhack.core.interfaces.ITypeable;

public abstract class Ӳ
extends ScaledElementBase
implements IRenderable2D,
IClickable,
ITypeable,
ITickable {
    public static final Color Ы;
    private ȡ Д;
    public final Animation Ǉ;
    private boolean Պ;
    private boolean ә;
    private boolean К;
    private static final long a;
    private static final long j;

    public abstract void Ԙ(RenderContext var1, double var2, double var4, double var6, double var8);

    public boolean ѳ() {
        return (2 ^ 3) != 0;
    }

    public boolean ё() {
        return this.Պ;
    }

    public void ԃ(boolean bl) {
        boolean bl2;
        boolean bl3 = bl;
        Ӳ ӳ = this;
        ӳ.К = bl2 = bl3;
    }

    public double Ϯ() {
        return 3.0;
    }

    public double ǖ() {
        Animation animation = this.Ǉ;
        return Animation.get();
    }

    @Override
    public boolean charTyped(char c2) {
        char c3 = c2;
        Ӳ ӳ = this;
        return 3 >> 2;
    }

    public boolean ϩ() {
        return (3 & 5) != 0;
    }

    /*
     * Exception decompiling
     */
    @Override
    public void render(RenderContext var1, double var2, double var4) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl220 : RETURN - null : trying to set 31 previously set to 32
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
    public void tick() {
    }

    public abstract Color þ();

    /*
     * Exception decompiling
     */
    @Override
    public boolean mouseClicked(double var1, double var3, int var5) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl60 : IRETURN - null : trying to set 2 previously set to 4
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

    public boolean ұ() {
        return this.ә;
    }

    @Override
    public boolean keyTyped(int n, int n2, int n3) {
        int n4 = n3;
        Ӳ ӳ = this;
        return (2 & 5) != 0;
    }

    public boolean í() {
        return (2 & 5) != 0;
    }

    public void ӣ(boolean bl) {
        boolean bl2;
        String[] stringArray = ż_0.Ţ();
        boolean bl3 = bl;
        Ӳ ӳ = this;
        if (ӳ.ә == bl3) {
            return;
        }
        ӳ.ә = bl2 = bl3;
        Animation animation = ӳ.Ǉ;
        Animation animation2 = Animation.setDirection(!bl3 ? 5 >> 2 : false);
        Animation.play();
    }

    public Ӳ() {
        ȡ ȡ2;
        String[] stringArray = ż_0.Ţ();
        Ӳ ӳ = this;
        this.Д = ȡ2 = ȡ.TOP;
        int n = 3 & 4;
        this.ә = n;
        int n2 = n;
        ӳ.Պ = n2;
        int n3 = 3 ^ 3;
        ӳ.К = n3;
        Ӳ ӳ2 = this;
        ӳ.Ǉ = new Animation(Easing.LINEAR, j);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = 61461737099332L;
        long l = a ^ 0x3B99BF83F606L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 2015179293443149872L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                j = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                Ы = new Color(0.0f, 0.0f, 0.0f, 0.5f);
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    public ȡ Փ() {
        return this.Д;
    }

    @Override
    public double getX() {
        Ӳ ӳ = this;
        Ӳ ӳ2 = ӳ;
        double d2 = super.getX();
        Ӳ ӳ3 = this;
        double d3 = ElementBase.getWidth();
        Ӳ ӳ4 = ӳ3;
        reference var5_2 = ӳ3 - Ӳ.Ϯ();
        ȡ ȡ2 = Ӳ.Փ();
        switch (ȡ.ordinal()) {
            case 0: {
                while (false) {
                }
                double d4 = d2 - var5_2;
                return (double)(var5_2 + this * Ӳ.ǖ());
            }
            case 1: {
                double d5 = d2 + var5_2;
                return (double)(var5_2 - this * Ӳ.ǖ());
            }
        }
        return d2;
    }

    /*
     * Exception decompiling
     */
    @Override
    public boolean isHovered(double var1, double var3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl75 : ICONST_0 - null : trying to set 4 previously set to 6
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

    public int θ() {
        Color color = Ы;
        return Color.getRGB();
    }

    /*
     * Exception decompiling
     */
    public void Ƀ(double var1, double var3, double var5, double var7, int var9, int var10, IRenderer2D var11) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl89 : RETURN - null : trying to set 0 previously set to 2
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

    public void ϛ(ȡ object) {
        Ӳ ӳ = object2;
        Object object2 = object;
        object = ӳ;
        Object object3 = object2;
        ((Ӳ)object).Д = object3;
    }

    public boolean ϓ() {
        return this.К;
    }

    @Override
    public double getY() {
        Ӳ ӳ = this;
        Ӳ ӳ2 = ӳ;
        double d2 = super.getY();
        Ӳ ӳ3 = this;
        double d3 = ElementBase.getHeight();
        Ӳ ӳ4 = ӳ3;
        reference var5_2 = ӳ3 - Ӳ.Ϯ();
        ȡ ȡ2 = Ӳ.Փ();
        switch (ȡ.ordinal()) {
            case 2: {
                while (false) {
                }
                double d4 = d2 + var5_2;
                return (double)(var5_2 - this * Ӳ.ǖ());
            }
            case 3: {
                double d5 = d2 - var5_2;
                return (double)(var5_2 + this * Ӳ.ǖ());
            }
        }
        return d2;
    }

    private static class_151 b(class_151 class_1512) {
        return class_1512;
    }
}

