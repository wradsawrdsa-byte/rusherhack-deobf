/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 *  net.minecraft.class_1703
 *  net.minecraft.class_1799
 */
package org.rusherhack.client.impl;

import java.security.Key;
import java.util.function.BiFunction;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_1703;
import net.minecraft.class_1799;
import org.rusherhack.client.api.utils.ContainerUtils;
import org.rusherhack.client.impl.Ñ;
import org.rusherhack.client.impl.Ȭ;
import org.rusherhack.client.impl.ͼ;
import org.rusherhack.client.impl.ҁ_0;
import org.rusherhack.core.event.listener.EventListener;

public final class ï
extends Ñ {
    public final /* synthetic */ ҁ_0 ǡ;
    private static final long a = 36723411048747L;
    private static final long c;

    /*
     * Exception decompiling
     */
    private /* synthetic */ Boolean lambda$tick$0(class_1703 var1, Integer var2, class_1799 var3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl119 : INVOKESTATIC - null : trying to set 5 previously set to 9
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1050)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public ï(ҁ_0 eventListener) {
        ï ï2 = eventListener2;
        EventListener eventListener2 = eventListener;
        eventListener = ï2;
        ((ï)eventListener).ǡ = eventListener2;
        EventListener eventListener3 = eventListener2;
        EventListener eventListener4 = eventListener2;
        super((ҁ_0)eventListener2, Ȭ.DROP, ((ҁ_0)eventListener3).ћ, ((ҁ_0)eventListener3).ŗ, ((ҁ_0)eventListener4).ɻ, ((ҁ_0)eventListener4).Ӹ);
    }

    @Override
    public void ӊ(class_1703 object) {
        int n = ͼ.ǘ();
        ï ï2 = ï3;
        ï ï3 = object;
        object = ï2;
        if (ContainerUtils.isContainerEmpty((class_1703)ï3)) {
            Ȭ ȭ;
            ((ï)object).ǡ.ͷ = ȭ = Ȭ.OFF;
            return;
        }
        ï ï4 = ï3;
        Object object2 = object;
        BiFunction<Object, Object, Boolean> biFunction = (arg_0, arg_1) -> ï.lambda$wrap$0((ï)object2, (class_1703)ï4, arg_0, arg_1);
        ContainerUtils.loopContainer((class_1703)ï3, biFunction);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = a ^ 0x1F130E3C9F1EL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 5019329767946946532L;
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

    private static /* synthetic */ Boolean lambda$wrap$0(ï ï2, class_1703 class_17032, Object object, Object object2) {
        return ï2.lambda$tick$0(class_17032, (Integer)object, (class_1799)object2);
    }
}

