/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 */
package org.rusherhack.core.setting;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import net.minecraft.class_151;
import org.rusherhack.core.setting.Setting;

public abstract class OptionSetting<T>
extends Setting<T> {
    public final ArrayList<T> options;

    public OptionSetting(String string, T t, T ... TArray) {
        T[] TArray2 = TArray3;
        T[] TArray3 = TArray;
        TArray = TArray2;
        super(string, "", t, TArray3);
    }

    /*
     * Exception decompiling
     */
    public OptionSetting(String var1, String var2, T var3, T ... var4) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl26 : ALOAD_3 - null : trying to set 0 previously set to 1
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
    public OptionSetting<T> onChange(Runnable object) {
        OptionSetting optionSetting = object2;
        Object object2 = object;
        object = optionSetting;
        return (OptionSetting)super.onChange((Runnable)object2);
    }

    public void sort(Comparator<T> object) {
        OptionSetting optionSetting = object2;
        Object object2 = object;
        object = optionSetting;
        ArrayList<T> arrayList = ((OptionSetting)object).options;
        ArrayList.sort((Comparator)object2);
    }

    @Override
    public OptionSetting<T> setVisibility(BooleanSupplier object) {
        OptionSetting optionSetting = object2;
        Object object2 = object;
        object = optionSetting;
        return (OptionSetting)super.setVisibility((BooleanSupplier)object2);
    }

    @Override
    public OptionSetting<T> onChange(Consumer<T> object) {
        OptionSetting optionSetting = object2;
        Object object2 = object;
        object = optionSetting;
        return (OptionSetting)super.onChange(object2);
    }

    @Override
    public OptionSetting<T> setShouldSerialize(boolean bl) {
        boolean bl2 = bl;
        OptionSetting optionSetting = this;
        return (OptionSetting)super.setShouldSerialize(bl2);
    }

    @Override
    public OptionSetting<T> setDescription(String object) {
        OptionSetting optionSetting = object2;
        Object object2 = object;
        object = optionSetting;
        return (OptionSetting)super.setDescription((String)object2);
    }

    /*
     * Exception decompiling
     */
    public OptionSetting<T> addOption(T var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl31 : ARETURN - null : trying to set 1 previously set to 3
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
    public OptionSetting<T> setHidden(boolean bl) {
        boolean bl2 = bl;
        OptionSetting optionSetting = this;
        return (OptionSetting)super.setHidden(bl2);
    }

    public ArrayList<T> getOptions() {
        return this.options;
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }
}

