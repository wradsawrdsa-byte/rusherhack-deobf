/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 */
package org.rusherhack.client.impl.render;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import net.minecraft.class_151;
import org.rusherhack.client.impl.render.ē;
import org.rusherhack.core.interfaces.IHideable;
import org.rusherhack.core.interfaces.INamed;

public final class Ԓ
extends Record
implements INamed,
IHideable {
    private final ē ɑ;
    private final String Ү;
    private final ē r;
    private final ē ȁ;
    private final ē Ȫ;

    /*
     * Exception decompiling
     */
    public ē í() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl63 : ARETURN - null : trying to set 5 previously set to 6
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
    public final boolean equals(Object object) {
        Ԓ ԓ2 = object2;
        Object object2 = object;
        object = ԓ2;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{Ԓ.class, "Ү;r;ɑ;ȁ;Ȫ", "Ү", "r", "ɑ", "ȁ", "Ȫ"}, object, object2);
    }

    public ē ȷ() {
        return this.ɑ;
    }

    /*
     * Exception decompiling
     */
    @Override
    public boolean isHidden() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl35 : ILOAD - null : trying to set 8 previously set to 7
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

    public String Ա() {
        return this.Ү;
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{Ԓ.class, "Ү;r;ɑ;ȁ;Ȫ", "Ү", "r", "ɑ", "ȁ", "Ȫ"}, this);
    }

    public ē ė() {
        return this.ȁ;
    }

    public Ԓ(String string, ē ē2, ē ē3, ē ē4, ē record) {
        Ԓ ԓ2 = record2;
        Record record2 = record;
        Record record3 = record = ԓ2;
        Record record4 = record;
        ((Ԓ)record).Ү = string;
        ((Ԓ)record4).r = ē2;
        ((Ԓ)record4).ɑ = ē3;
        ((Ԓ)record3).ȁ = ē4;
        ((Ԓ)record3).Ȫ = record2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{Ԓ.class, "Ү;r;ɑ;ȁ;Ȫ", "Ү", "r", "ɑ", "ȁ", "Ȫ"}, this);
    }

    public ē Ǜ() {
        return this.r;
    }

    public ē ȼ() {
        return this.Ȫ;
    }

    @Override
    public String getName() {
        return this.Ү;
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }
}

