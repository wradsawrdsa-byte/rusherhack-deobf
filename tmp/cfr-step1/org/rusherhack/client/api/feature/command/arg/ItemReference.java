/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 *  net.minecraft.class_1792
 */
package org.rusherhack.client.api.feature.command.arg;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import net.minecraft.class_151;
import net.minecraft.class_1792;

public final class ItemReference
extends Record {
    private final String D;
    private final class_1792[] ê;

    public ItemReference(class_1792[] class_1792Array, String object) {
        ItemReference itemReference = object2;
        Object object2 = object;
        Object object3 = object = itemReference;
        ((Record)object)();
        ((ItemReference)object3).ê = class_1792Array;
        ((ItemReference)object3).D = object2;
    }

    public ItemReference(class_1792 object) {
        ItemReference itemReference = itemReference2;
        ItemReference itemReference2 = object;
        object = itemReference;
        class_1792[] class_1792Array = new class_1792[4 ^ 5];
        class_1792Array[3 >> 2] = itemReference2;
        super(class_1792Array, itemReference2.method_7876());
    }

    public class_1792[] items() {
        return this.ê;
    }

    @Override
    public final boolean equals(Object object) {
        ItemReference itemReference = object2;
        Object object2 = object;
        object = itemReference;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ItemReference.class, "ê;D", "ê", "D"}, object, object2);
    }

    /*
     * Exception decompiling
     */
    public static String $(String var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl53 : IFLT - null : trying to set 4 previously set to 2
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
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ItemReference.class, "ê;D", "ê", "D"}, this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ItemReference.class, "ê;D", "ê", "D"}, this);
    }

    public String description() {
        return this.D;
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }
}

