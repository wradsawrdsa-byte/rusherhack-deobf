/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 */
package org.rusherhack.client.impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.api.render.DrawMode;
import org.rusherhack.client.impl.ȩ;
import org.rusherhack.core.serialize.TextSerializable;

public final class ʢ
implements TextSerializable {
    public final List<String> յ;

    @Override
    public boolean deserialize(Object object) {
        ʢ ʢ2 = object2;
        Object object2 = object;
        Object object3 = object = ʢ2;
        return ʢ.ſ((String)object2);
    }

    public ʢ() {
        ʢ ʢ2 = this;
        ʢ2.յ = new ArrayList<String>();
    }

    @Override
    public Object serialize() {
        ʢ ʢ2 = this;
        return ʢ.È();
    }

    /*
     * Exception decompiling
     */
    public String È() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl15 : INVOKESTATIC - null : trying to set 6 previously set to 2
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

    public boolean ſ(String object) {
        ʢ ʢ2 = stringArray;
        String[] stringArray = object;
        Object object2 = object = ʢ2;
        String string = "O";
        String[] stringArray2 = stringArray;
        Object object3 = object2;
        List<String> list = ((ʢ)object2).յ;
        List.clear();
        String string2 = "";
        stringArray = String.split(DrawMode.$("\r"));
        List<String> list2 = ((ʢ)((Object)String.replace((CharSequence)((CharSequence)EnchantReference.$((String)((String)((Object)list)))), (CharSequence)((CharSequence)string2)))).յ;
        List.addAll((Collection)Arrays.asList((Object[])stringArray));
        return (2 ^ 3) != 0;
    }

    public List<String> ɦ() {
        ʢ ʢ2 = this;
        Object object = this = new ArrayList<String>(ʢ2.յ);
        List.removeIf(String::isBlank);
        return this;
    }

    @Override
    public boolean shouldSerialize(boolean bl) {
        String string = ȩ.i();
        boolean bl2 = bl;
        ʢ ʢ2 = this;
        if (!bl2) {
            return (2 ^ 3) != 0;
        }
        return false;
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }
}

