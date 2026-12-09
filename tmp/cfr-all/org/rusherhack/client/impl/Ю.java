/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 */
package org.rusherhack.client.impl;

import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.impl.ß;
import org.rusherhack.client.impl.ó_0;
import org.rusherhack.client.impl.Ǳ;
import org.rusherhack.client.impl.Ѩ;
import org.rusherhack.client.џ_0;

public final class Ю
extends ó_0 {
    public final Window І;
    public final /* synthetic */ ß Ə;
    private static final long a = 10854338552468L;
    private static final long c;

    @Override
    public boolean ϕ() {
        int[] nArray = Ѩ.l();
        Window window = this.І;
        if (!Window.isHidden()) {
            return (3 & 5) != 0;
        }
        return false;
    }

    @Override
    public void ц() {
        int[] nArray = Ѩ.l();
        Ю ю = this;
        Window window = ю.І;
        Window window2 = ю.І;
        Window.setHidden(!Window.isHidden() ? 3 >> 1 : false);
        RusherHackAPI.schedule(() -> {
            џ_0 џ_02 = џ_0.π;
            Ǳ ǳ = џ_0.ę();
            Ǳ.moveToTop(this.І);
        });
    }

    public Ю(ß ß2, ß ß3, Window elementBase) {
        Ю ю = elementBase2;
        ElementBase elementBase2 = elementBase;
        elementBase = ю;
        ((Ю)elementBase).Ə = ß2;
        super(ß3);
        ((Ю)elementBase).І = elementBase2;
    }

    /*
     * Exception decompiling
     */
    @Override
    public void render(RenderContext var1, double var2, double var4) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl96 : INVOKESTATIC - null : trying to set 16 previously set to 10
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
    public double getHeight() {
        return (int)c + ß.Э(this.Ə) * 2;
    }

    @Override
    public double getWidth() {
        ß ß2 = this.Ə;
        return ß.ա();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = a ^ 0x4F6DD65753FBL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -5751082440884008886L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                c = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }
}

