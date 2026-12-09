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
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.impl.ð_0;
import org.rusherhack.client.impl.ŝ_0;
import org.rusherhack.client.impl.Ȣ;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.animation.Easing;
import org.rusherhack.core.utils.ColorUtils;

public abstract class Z
extends Ȣ {
    public final Animation x;
    private static final long g = 88975968616821L;
    private static final long t;

    @Override
    public Color ď(boolean bl) {
        Z z;
        String[] stringArray = ð_0.ɝ();
        boolean bl2 = bl;
        Z z2 = z = this;
        if (Z.ф()) {
            return super.ď(bl2);
        }
        if (bl2) {
            return ŝ_0.Ը;
        }
        return ŝ_0.Ą;
    }

    public boolean Ѣ() {
        return 5 >> 2;
    }

    public void с() {
        Animation animation = this.x;
        Animation animation2 = Animation.setTween(Easing.SINE_PULSE);
        Animation animation3 = Animation.restart();
        Animation animation4 = Animation.setDuration(t);
        Animation animation5 = Animation.setDirection((3 ^ 3) != 0);
        Animation.play();
    }

    @Override
    public int ԏ(double d2, double d3) {
        String[] stringArray = ð_0.ɝ();
        Animation animation = this.x;
        if (Animation.isPlaying()) {
            int n = 5 >> 3;
            Color color = new Color(n, n, 2 & 5, n);
            int n2 = Color.getRGB();
            Color color2 = Color.RED;
            return ColorUtils.interpolateColor(Color.getRGB(), (int)this.x, Animation.get());
        }
        return super.ԏ(d2, d3);
    }

    public abstract boolean ф();

    public Z(PanelBase<?> panelBase, ŝ_0 ŝ_02) {
        Z z = ŝ_03;
        ŝ_0 ŝ_03 = ŝ_02;
        ŝ_02 = z;
        super(panelBase, ŝ_03);
        ŝ_0 ŝ_04 = ŝ_02;
        ((Z)ŝ_04).x = new Animation();
    }

    /*
     * Exception decompiling
     */
    @Override
    public void render(RenderContext var1, double var2, double var4) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl54 : ALOAD - null : trying to set 3 previously set to 9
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
        long l = g ^ 0xA5EF39F3F94L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 1428802881762632323L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                t = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static class_151 e(class_151 class_1512) {
        return class_1512;
    }
}

