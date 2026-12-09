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
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import net.minecraft.class_151;
import org.rusherhack.core.setting.Setting;

public class StringSetting
extends Setting<String> {
    private final LinkedHashSet<String> ȓ;
    private boolean ª;

    public LinkedHashSet<String> getOptions() {
        return this.ȓ;
    }

    @Override
    public JsonElement serializeValue() {
        JsonPrimitive jsonPrimitive;
        JsonPrimitive jsonPrimitive2 = jsonPrimitive;
        this((String)Setting.getValue());
        return jsonPrimitive;
    }

    public StringSetting onChange(Runnable object) {
        StringSetting stringSetting = object2;
        Object object2 = object;
        object = stringSetting;
        return (StringSetting)super.onChange((Runnable)object2);
    }

    /*
     * Exception decompiling
     */
    @Override
    public void setValue(String var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl49 : CHECKCAST - null : trying to set 6 previously set to 5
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

    public StringSetting setDescription(String object) {
        StringSetting stringSetting = object2;
        Object object2 = object;
        object = stringSetting;
        return (StringSetting)super.setDescription((String)object2);
    }

    public StringSetting(String string, String object) {
        StringSetting stringSetting = object2;
        Object object2 = object;
        object = stringSetting;
        ((StringSetting)object)(string, "", (String)object2);
    }

    public StringSetting setNameVisible(boolean bl) {
        boolean bl2;
        boolean bl3 = bl;
        StringSetting stringSetting = this;
        stringSetting.ª = bl2 = bl3;
        return stringSetting;
    }

    public boolean isNameVisible() {
        return this.ª;
    }

    public StringSetting onChange(Consumer<String> object) {
        StringSetting stringSetting = object2;
        Object object2 = object;
        object = stringSetting;
        return (StringSetting)super.onChange(object2);
    }

    /*
     * Exception decompiling
     */
    @Override
    public boolean deserializeValue(JsonElement var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl47 : INVOKESTATIC - null : trying to set 3 previously set to 4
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
    public String parseValue(String var1, boolean var2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl44 : ALOAD_0 - null : trying to set 5 previously set to 2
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

    public void addOptions(String ... stringArray) {
        String[] stringArray2 = stringArray3;
        String[] stringArray3 = stringArray;
        stringArray = stringArray2;
        LinkedHashSet<String> linkedHashSet = ((StringSetting)stringArray).ȓ;
        LinkedHashSet.addAll((Collection)List.of((Object[])stringArray3));
    }

    public StringSetting setHidden(boolean bl) {
        boolean bl2 = bl;
        StringSetting stringSetting = this;
        return (StringSetting)super.setHidden(bl2);
    }

    public StringSetting setShouldSerialize(boolean bl) {
        boolean bl2 = bl;
        StringSetting stringSetting = this;
        return (StringSetting)super.setShouldSerialize(bl2);
    }

    public StringSetting(String string, String string2, String object) {
        StringSetting stringSetting = object2;
        Object object2 = object;
        object = stringSetting;
        ((StringSetting)object)(string, string2, (String)object2, new String[3 >> 2]);
    }

    @Override
    public String getDisplayValue() {
        StringSetting stringSetting = this;
        return (String)Setting.getValue();
    }

    public StringSetting(String string, String string2, String string3, String ... stringArray) {
        String[] stringArray2 = stringArray3;
        String[] stringArray3 = stringArray;
        stringArray = stringArray2;
        super(string, string2, string3);
        String[] stringArray4 = stringArray;
        stringArray.ȓ = new LinkedHashSet();
        int n = 3 >> 1;
        ((StringSetting)stringArray).ª = n;
        LinkedHashSet<String> linkedHashSet = ((StringSetting)stringArray).ȓ;
        LinkedHashSet.addAll((Collection)List.of((Object[])stringArray3));
    }

    public StringSetting setVisibility(BooleanSupplier object) {
        StringSetting stringSetting = object2;
        Object object2 = object;
        object = stringSetting;
        return (StringSetting)super.setVisibility((BooleanSupplier)object2);
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }
}

