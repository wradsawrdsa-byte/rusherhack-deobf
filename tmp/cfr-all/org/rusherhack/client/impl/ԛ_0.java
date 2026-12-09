/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 *  net.minecraft.class_1799
 */
package org.rusherhack.client.impl;

import java.util.List;
import net.minecraft.class_151;
import net.minecraft.class_1799;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.impl.ƿ_0;
import org.rusherhack.client.impl.ͼ;
import org.rusherhack.client.impl.ӭ;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;

/*
 * Renamed from org.rusherhack.client.impl.ԛ
 * Exception performing whole class analysis ignored.
 */
public final class ԛ_0
extends ƿ_0 {
    public final /* synthetic */ ӭ ϊ;

    /*
     * Exception decompiling
     */
    private static /* synthetic */ boolean lambda$new$0(ӭ var0, class_1799 var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl65 : ICONST_0 - null : trying to set 4 previously set to 5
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

    public ԛ_0(ӭ object) {
        ԛ_0 ԛ_02 = object2;
        Object object2 = object;
        object = ԛ_02;
        ((ԛ_0)object).ϊ = object2;
        Object object3 = object2;
        ((ƿ_0)object)((ӭ)object3, arg_0 -> ԛ_0.lambda$wrap$0((ӭ)object3, arg_0));
    }

    /*
     * Exception decompiling
     */
    @Override
    public int ª() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl81 : ILOAD - null : trying to set 5 previously set to 6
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
    public List<class_1799> ի() {
        ԛ_0 ԛ_02 = this;
        return ItemUtils.getContainerItemsFromStack(ͼ.Υ());
    }

    @Override
    public float ѯ() {
        NumberSetting<Float> numberSetting = this.ϊ.ó;
        Float f = (Float)Setting.getValue();
        return Float.floatValue();
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static /* synthetic */ boolean lambda$wrap$0(ӭ ӭ2, Object object) {
        return ԛ_0.lambda$new$0(ӭ2, (class_1799)object);
    }
}

