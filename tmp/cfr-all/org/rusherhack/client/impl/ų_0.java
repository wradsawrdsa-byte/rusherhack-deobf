/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 *  net.minecraft.class_1703
 *  net.minecraft.class_1799
 */
package org.rusherhack.client.impl;

import java.util.function.BiFunction;
import net.minecraft.class_151;
import net.minecraft.class_1703;
import net.minecraft.class_1799;
import org.rusherhack.client.api.utils.ContainerUtils;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.impl.Ñ;
import org.rusherhack.client.impl.Ȭ;
import org.rusherhack.client.impl.ͼ;
import org.rusherhack.client.impl.ҁ_0;
import org.rusherhack.core.event.listener.EventListener;

/*
 * Renamed from org.rusherhack.client.impl.ų
 */
public final class ų_0
extends Ñ {
    public final /* synthetic */ ҁ_0 Û;

    public ų_0(ҁ_0 eventListener) {
        ų_0 ų_02 = eventListener2;
        EventListener eventListener2 = eventListener;
        eventListener = ų_02;
        ((ų_0)eventListener).Û = eventListener2;
        EventListener eventListener3 = eventListener2;
        EventListener eventListener4 = eventListener2;
        super((ҁ_0)eventListener2, Ȭ.STEAL, ((ҁ_0)eventListener3).ϫ, ((ҁ_0)eventListener3).Ȉ, ((ҁ_0)eventListener4).ǆ, ((ҁ_0)eventListener4).ζ);
    }

    @Override
    public void ӊ(class_1703 object) {
        int n = ͼ.Ӆ();
        ų_0 ų_02 = ų_03;
        ų_0 ų_03 = object;
        object = ų_02;
        if (ContainerUtils.isContainerEmpty((class_1703)ų_03) || InventoryUtils.isInventoryFull()) {
            Ȭ ȭ;
            ((ų_0)object).Û.ͷ = ȭ = Ȭ.OFF;
            return;
        }
        ų_0 ų_04 = ų_03;
        Object object2 = object;
        BiFunction<Object, Object, Boolean> biFunction = (arg_0, arg_1) -> ų_0.lambda$wrap$0((ų_0)object2, (class_1703)ų_04, arg_0, arg_1);
        ContainerUtils.loopContainer((class_1703)ų_03, biFunction);
    }

    /*
     * Exception decompiling
     */
    private /* synthetic */ Boolean lambda$tick$0(class_1703 var1, Integer var2, class_1799 var3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl93 : INVOKESTATIC - null : trying to set 5 previously set to 8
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

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static /* synthetic */ Boolean lambda$wrap$0(ų_0 ų_02, class_1703 class_17032, Object object, Object object2) {
        return ų_02.lambda$tick$0(class_17032, (Integer)object, (class_1799)object2);
    }
}

