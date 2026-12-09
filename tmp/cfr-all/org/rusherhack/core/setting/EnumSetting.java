/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonPrimitive
 *  net.minecraft.class_151
 */
package org.rusherhack.core.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import net.minecraft.class_151;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.interfaces.IHideable;
import org.rusherhack.core.setting.EnumSetting$1;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.StringUtils;

public class EnumSetting<T extends Enum<?>>
extends Setting<T> {
    @Override
    public String getDisplayValue() {
        EnumSetting enumSetting = this;
        Enum enum_ = (Enum)Setting.getValue();
        return StringUtils.toTitleCase(Enum.name());
    }

    @Override
    public EnumSetting<T> onChange(Consumer<T> object) {
        EnumSetting enumSetting = object2;
        Object object2 = object;
        object = enumSetting;
        return (EnumSetting)super.onChange(object2);
    }

    @Override
    public EnumSetting<T> setDescription(String object) {
        EnumSetting enumSetting = object2;
        Object object2 = object;
        object = enumSetting;
        return (EnumSetting)super.setDescription((String)object2);
    }

    @Override
    public EnumSetting<T> setHidden(boolean bl) {
        boolean bl2 = bl;
        EnumSetting enumSetting = this;
        return (EnumSetting)super.setHidden(bl2);
    }

    public void decrement() {
        Enum[] enumArray;
        Enum[] enumArray2 = enumArray = enumArray3;
        Class<?> clazz = ((Enum)Setting.getValue()).getClass();
        Enum[] enumArray3 = (Enum[])Class.getEnumConstants();
        Enum[] enumArray4 = enumArray;
        Enum enum_ = (Enum)Setting.getValue();
        int n = Enum.ordinal() - (3 >> 1);
        if (n < 0) {
            Enum[] enumArray5 = enumArray;
            Setting.setValue(enumArray3[enumArray3.length - (2 ^ 3)]);
            return;
        }
        Enum[] enumArray6 = enumArray;
        Setting.setValue(enumArray3[n]);
    }

    @Override
    public EnumSetting<T> onChange(Runnable object) {
        EnumSetting enumSetting = object2;
        Object object2 = object;
        object = enumSetting;
        return (EnumSetting)super.onChange((Runnable)object2);
    }

    public EnumSetting(String string, T object) {
        EnumSetting enumSetting = enumSetting2;
        EnumSetting<T> enumSetting2 = object;
        object = enumSetting;
        super(string, (EnumSetting)enumSetting2);
    }

    @Override
    public JsonElement serializeValue() {
        JsonPrimitive jsonPrimitive;
        JsonPrimitive jsonPrimitive2 = jsonPrimitive;
        JsonPrimitive jsonPrimitive3 = jsonPrimitive;
        ((Enum)Setting.getValue())(Enum.name());
        return this;
    }

    @Override
    public EnumSetting<T> setShouldSerialize(boolean bl) {
        boolean bl2 = bl;
        EnumSetting enumSetting = this;
        return (EnumSetting)super.setShouldSerialize(bl2);
    }

    /*
     * Exception decompiling
     */
    public String[] getOptions(boolean var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl27 : ALOAD - null : trying to set 4 previously set to 3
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

    public EnumSetting(String string, String string2, T object) {
        EnumSetting enumSetting = enumSetting2;
        EnumSetting<T> enumSetting2 = object;
        object = enumSetting;
        super(string, string2, (EnumSetting)enumSetting2);
    }

    @Override
    public EnumSetting<T> setVisibility(BooleanSupplier object) {
        EnumSetting enumSetting = object2;
        Object object2 = object;
        object = enumSetting;
        return (EnumSetting)super.setVisibility((BooleanSupplier)object2);
    }

    @Override
    public AbstractCommand createCommand(AbstractCommand iHideable) {
        EnumSetting enumSetting = iFeature;
        IFeature iFeature = iHideable;
        IHideable iHideable2 = iHideable = enumSetting;
        return new EnumSetting$1((EnumSetting)iHideable2, (AbstractCommand)iFeature, (EnumSetting)iHideable2);
    }

    public void increment() {
        Enum[] enumArray;
        Enum[] enumArray2 = enumArray = enumArray3;
        Class<?> clazz = ((Enum)Setting.getValue()).getClass();
        Enum[] enumArray3 = (Enum[])Class.getEnumConstants();
        Enum[] enumArray4 = enumArray;
        Enum enum_ = (Enum)Setting.getValue();
        int n = Enum.ordinal() + (3 & 5);
        if (n > enumArray3.length - (5 >> 2)) {
            Enum[] enumArray5 = enumArray;
            Setting.setValue(enumArray3[3 >> 2]);
            return;
        }
        Enum[] enumArray6 = enumArray;
        Setting.setValue(enumArray3[n]);
    }

    /*
     * Exception decompiling
     */
    @Override
    public T parseValue(String var1, boolean var2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl77 : ALOAD_0 - null : trying to set 5 previously set to 6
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
    public boolean deserializeValue(JsonElement var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl30 : ICONST_0 - null : trying to set 1 previously set to 3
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

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }
}

