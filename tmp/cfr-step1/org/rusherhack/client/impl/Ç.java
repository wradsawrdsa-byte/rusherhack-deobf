/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.api.utils.InputBuilder;
import org.rusherhack.client.impl.ŝ_0;
import org.rusherhack.client.impl.ȣ_0;
import org.rusherhack.client.impl.ԁ;
import org.rusherhack.client.џ_0;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.animation.Easing;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.logging.Logger;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;

public final class Ç
extends ԁ<NumberSetting<?>> {
    private boolean U;
    private double ɝ;
    private boolean Ŏ;
    private final Animation И;
    private String ӷ;
    private static final long j = 82905056712687L;
    private static final long z;

    @Override
    public String Қ() {
        boolean bl = ȣ_0.Д();
        if (this.Ŏ) {
            return this.ӷ + "_";
        }
        NumberSetting numberSetting = (NumberSetting)((ԁ)this).ƀ;
        return Setting.getDisplayName();
    }

    @Override
    public boolean charTyped(char c2) {
        Ç ç;
        char c3;
        block2: {
            block4: {
                block3: {
                    boolean bl = ȣ_0.İ();
                    c3 = c2;
                    ç = this;
                    if (!ç.Ŏ) break block2;
                    if (Character.isDigit(c3)) break block3;
                    if (c3 == '.') break block3;
                    if (c3 != '-') break block4;
                }
                String string = ç.ӷ + c3;
                ç.ӷ = string;
            }
            return true;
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
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl54 : ICONST_1 - null : trying to set 2 previously set to 1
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

    public Ç(PanelBase<?> panelBase, ŝ_0 ŝ_02, NumberSetting<?> ԁ2) {
        String string;
        double d2;
        Ç ç = ԁ3;
        ԁ<Object> ԁ3 = ԁ2;
        ԁ<Object> ԁ4 = ԁ2 = ç;
        ԁ<Object> ԁ5 = ԁ2;
        ԁ2(panelBase, ŝ_02, ԁ3);
        int n = 2 & 5;
        ((Ç)ԁ5).U = n;
        ((Ç)ԁ5).ɝ = d2 = 0.0;
        int n2 = 3 & 4;
        ((Ç)ԁ4).Ŏ = n2;
        ԁ<Object> ԁ6 = ԁ2;
        ((Ç)ԁ4).И = new Animation(Easing.SINE_PULSE, z);
        ((Ç)ԁ4).ӷ = string = "";
    }

    /*
     * Exception decompiling
     */
    @Override
    public boolean mouseClicked(double var1, double var3, int var5) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl108 : ICONST_1 - null : trying to set 1 previously set to 2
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
    public void mouseReleased(double d2, double d3, int n) {
        boolean bl = ȣ_0.Д();
        int n2 = n;
        Ç ç = this;
        if (n2 == 0 && ç.U) {
            int n3 = 2 & 5;
            ç.U = n3;
        }
        super.mouseReleased(d2, d3, n2);
    }

    @Override
    public boolean Ѣ() {
        return (3 ^ 3) != 0;
    }

    @Override
    public String Ъ() {
        boolean bl = ȣ_0.İ();
        if (this.Ŏ) {
            return "";
        }
        NumberSetting numberSetting = (NumberSetting)((ԁ)this).ƀ;
        return NumberSetting.getDisplayValue();
    }

    /*
     * Exception decompiling
     */
    @Override
    public void render(RenderContext var1, double var2, double var4) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl209 : ALOAD - null : trying to set 29 previously set to 34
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

    private void Ĕ() {
        Ç ç = this;
        try {
            NumberSetting numberSetting = (NumberSetting)((ԁ)ç).ƀ;
            NumberSetting.setValue(Double.parseDouble(ç.ӷ));
            return;
        }
        catch (NumberFormatException numberFormatException) {
            Logger logger = џ_0.Ԥ;
            Object[] objectArray = new Object[2];
            objectArray[5 >> 3] = ç.ӷ;
            objectArray[3 >> 1] = numberFormatException;
            Object[] objectArray2 = objectArray;
            ILog.error(InputBuilder.$("oU@XLP\t@FYU[GLM[\\VEQRT"), objectArray2);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = j ^ 0x192E687C58E8L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -694578503408961195L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                z = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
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

