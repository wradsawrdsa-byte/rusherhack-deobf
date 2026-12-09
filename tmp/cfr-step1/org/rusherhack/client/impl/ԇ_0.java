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
import org.rusherhack.client.api.feature.command.arg.ItemReference;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.core.serialize.TextSerializable;

/*
 * Renamed from org.rusherhack.client.impl.ԇ
 */
public final class ԇ_0
implements TextSerializable {
    private List<String> ő;

    /*
     * Exception decompiling
     */
    public String Ģ() {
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

    @Override
    public Object serialize() {
        ԇ_0 ԇ_02 = this;
        return ԇ_0.Ģ();
    }

    public void Ɯ(String ... stringArray) {
        String[] stringArray2 = stringArray3;
        String[] stringArray3 = stringArray;
        stringArray = stringArray2;
        List<String> list = ((ԇ_0)stringArray).ő;
        List.addAll((Collection)Arrays.asList((Object[])stringArray3));
    }

    public ԇ_0() {
        ԇ_0 ԇ_02 = this;
        ArrayList<String> arrayList = new ArrayList<String>();
        ԇ_02.ő = arrayList;
    }

    public List<String> ӑ() {
        ԇ_0 ԇ_02 = this;
        Object object = this = new ArrayList<String>(ԇ_02.ő);
        List.removeIf(String::isBlank);
        return this;
    }

    @Override
    public boolean deserialize(Object object) {
        ԇ_0 ԇ_02 = object2;
        Object object2 = object;
        Object object3 = object = ԇ_02;
        return ԇ_0.Қ((String)object2);
    }

    public boolean Қ(String object) {
        ԇ_0 ԇ_02 = stringArray;
        String[] stringArray = object;
        Object object2 = object = ԇ_02;
        String string = "";
        String[] stringArray2 = stringArray;
        Object object3 = object2;
        List<String> list = ((ԇ_0)object2).ő;
        List.clear();
        String string2 = "";
        stringArray = String.split(ItemReference.$("|"));
        List<String> list2 = ((ԇ_0)((Object)String.replace((CharSequence)((CharSequence)ElementBase.$((String)((String)((Object)list)))), (CharSequence)((CharSequence)string2)))).ő;
        List.addAll((Collection)Arrays.asList((Object[])stringArray));
        return 5 >> 2;
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }
}

