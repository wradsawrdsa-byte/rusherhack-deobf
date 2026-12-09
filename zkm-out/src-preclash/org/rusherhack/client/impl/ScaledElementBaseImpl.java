/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.IdentifierException
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.ui.ScaledElementBase;
import org.rusherhack.client.impl.member_017C005F0030;
import org.rusherhack.client.impl.C_0221;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.animation.Easing;
import org.rusherhack.core.interfaces.IClickable;
import org.rusherhack.core.interfaces.ITickable;
import org.rusherhack.core.interfaces.ITypeable;

public abstract class ScaledElementBaseImpl
extends ScaledElementBase
implements IRenderable2D,
IClickable,
ITypeable,
ITickable {
    public static final Color C_044B;
    private C_0221 member_0414;
    public final Animation member_01C7;
    private boolean Module_F4C8D7;
    private boolean Module_E99F29;
    private boolean C_043A;
    private static final long keyCodec;
    private static final long j;

    public abstract void Rusherhack$30(RenderContext var1, double var2, double var4, double var6, double var8);

    public boolean C_0473() {
        return (2 ^ 3) != 0;
    }

    public boolean member_0451() {
        return this.Module_F4C8D7;
    }

    public void C_0503(boolean bl) {
        boolean bl2;
        boolean bl3 = bl;
        ScaledElementBaseImpl member_04F3 = this;
        member_04F3.C_043A = bl2 = bl3;
    }

    public double Rusherhack$150() {
        return 3.0;
    }

    public double C_01D6() {
        Animation animation = this.member_01C7;
        return Animation.get();
    }

    @Override
    public boolean charTyped(char c2) {
        char c3 = c2;
        ScaledElementBaseImpl member_04F3 = this;
        return 3 >> 2;
    }

    public boolean member_03E9() {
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

    public abstract Color member_00FE();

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

    public boolean TextHudElementImpl13() {
        return this.Module_E99F29;
    }

    @Override
    public boolean keyTyped(int n, int n2, int n3) {
        int n4 = n3;
        ScaledElementBaseImpl member_04F3 = this;
        return (2 & 5) != 0;
    }

    public boolean C_00ED() {
        return (2 & 5) != 0;
    }

    public void ListView$3(boolean bl) {
        boolean bl2;
        String[] stringArray = member_017C005F0030.GlobalsImpl9();
        boolean bl3 = bl;
        ScaledElementBaseImpl member_04F3 = this;
        if (member_04F3.Module_E99F29 == bl3) {
            return;
        }
        member_04F3.Module_E99F29 = bl2 = bl3;
        Animation animation = member_04F3.member_01C7;
        Animation animation2 = Animation.setDirection(!bl3 ? 5 >> 2 : false);
        Animation.play();
    }

    public ScaledElementBaseImpl() {
        C_0221 local_02210032;
        String[] stringArray = member_017C005F0030.GlobalsImpl9();
        ScaledElementBaseImpl member_04F3 = this;
        this.member_0414 = local_02210032 = C_0221.TOP;
        int n = 3 & 4;
        this.Module_E99F29 = n;
        int n2 = n;
        member_04F3.Module_F4C8D7 = n2;
        int n3 = 3 ^ 3;
        member_04F3.C_043A = n3;
        ScaledElementBaseImpl local_04F30032 = this;
        member_04F3.member_01C7 = new Animation(Easing.LINEAR, j);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        keyCodec = 61461737099332L;
        long l = keyCodec ^ 0x3B99BF83F606L;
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
                C_044B = new Color(0.0f, 0.0f, 0.0f, 0.5f);
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    public C_0221 Module_F4BD25() {
        return this.member_0414;
    }

    @Override
    public double getX() {
        ScaledElementBaseImpl member_04F3 = this;
        ScaledElementBaseImpl local_04F30032 = member_04F3;
        double d2 = super.getX();
        ScaledElementBaseImpl local_04F30033 = this;
        double d3 = ElementBase.getWidth();
        ScaledElementBaseImpl local_04F30034 = local_04F30033;
        reference var5_2 = local_04F30033 - ScaledElementBaseImpl.Rusherhack$150();
        C_0221 local_02210032 = ScaledElementBaseImpl.Module_F4BD25();
        switch (C_0221.ordinal()) {
            case 0: {
                while (false) {
                }
                double d4 = d2 - var5_2;
                return (double)(var5_2 + this * ScaledElementBaseImpl.C_01D6());
            }
            case 1: {
                double d5 = d2 + var5_2;
                return (double)(var5_2 - this * ScaledElementBaseImpl.C_01D6());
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

    public int C_03B8() {
        Color color = C_044B;
        return Color.getRGB();
    }

    /*
     * Exception decompiling
     */
    public void Module_653C6C(double var1, double var3, double var5, double var7, int var9, int var10, IRenderer2D var11) {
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

    public void member_03DB(C_0221 object) {
        ScaledElementBaseImpl member_04F3 = object2;
        Object object2 = object;
        object = member_04F3;
        Object object3 = object2;
        ((ScaledElementBaseImpl)object).member_0414 = object3;
    }

    public boolean ResizeableWindowImpl3() {
        return this.C_043A;
    }

    @Override
    public double getY() {
        ScaledElementBaseImpl member_04F3 = this;
        ScaledElementBaseImpl local_04F30032 = member_04F3;
        double d2 = super.getY();
        ScaledElementBaseImpl local_04F30033 = this;
        double d3 = ElementBase.getHeight();
        ScaledElementBaseImpl local_04F30034 = local_04F30033;
        reference var5_2 = local_04F30033 - ScaledElementBaseImpl.Rusherhack$150();
        C_0221 local_02210032 = ScaledElementBaseImpl.Module_F4BD25();
        switch (C_0221.ordinal()) {
            case 2: {
                while (false) {
                }
                double d4 = d2 + var5_2;
                return (double)(var5_2 - this * ScaledElementBaseImpl.C_01D6());
            }
            case 3: {
                double d5 = d2 - var5_2;
                return (double)(var5_2 + this * ScaledElementBaseImpl.C_01D6());
            }
        }
        return d2;
    }

    private static IdentifierException elementCodec(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }
}

