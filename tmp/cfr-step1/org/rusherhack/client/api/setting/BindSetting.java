/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonPrimitive
 *  net.minecraft.class_151
 */
package org.rusherhack.client.api.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import net.minecraft.class_151;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.setting.Setting;

public class BindSetting
extends Setting<IKey> {
    public BindSetting onChange(Consumer<IKey> object) {
        BindSetting bindSetting = object2;
        Object object2 = object;
        object = bindSetting;
        return (BindSetting)super.onChange(object2);
    }

    public BindSetting onChange(Runnable object) {
        BindSetting bindSetting = object2;
        Object object2 = object;
        object = bindSetting;
        return (BindSetting)super.onChange((Runnable)object2);
    }

    public BindSetting setShouldSerialize(boolean bl) {
        boolean bl2 = bl;
        BindSetting bindSetting = this;
        return (BindSetting)super.setShouldSerialize(bl2);
    }

    public BindSetting(String string, String string2, IKey setting) {
        BindSetting bindSetting = setting2;
        Setting<Object> setting2 = setting;
        setting = bindSetting;
        setting(string, string2, setting2);
    }

    public BindSetting setHidden(boolean bl) {
        boolean bl2 = bl;
        BindSetting bindSetting = this;
        return (BindSetting)super.setHidden(bl2);
    }

    public BindSetting setDescription(String object) {
        BindSetting bindSetting = object2;
        Object object2 = object;
        object = bindSetting;
        return (BindSetting)super.setDescription((String)object2);
    }

    public BindSetting(String string, IKey setting) {
        BindSetting bindSetting = setting2;
        Setting<Object> setting2 = setting;
        setting = bindSetting;
        setting(string, setting2);
    }

    @Override
    public JsonElement serializeValue() {
        JsonPrimitive jsonPrimitive;
        JsonPrimitive jsonPrimitive2 = jsonPrimitive;
        JsonPrimitive jsonPrimitive3 = jsonPrimitive;
        ((IKey)Setting.getValue())(IKey.getLabel((3 & 5) != 0));
        return this;
    }

    public BindSetting setVisibility(BooleanSupplier object) {
        BindSetting bindSetting = object2;
        Object object2 = object;
        object = bindSetting;
        return (BindSetting)super.setVisibility((BooleanSupplier)object2);
    }

    /*
     * Exception decompiling
     */
    @Override
    public boolean deserializeValue(JsonElement var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl53 : IRETURN - null : trying to set 4 previously set to 8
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
    public IKey parseValue(String var1, boolean var2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl19 : ALOAD_0 - null : trying to set 1 previously set to 2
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
    public String getDisplayValue() {
        BindSetting bindSetting = this;
        IKey iKey = (IKey)Setting.getValue();
        return IKey.getDisplayLabel();
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }
}

