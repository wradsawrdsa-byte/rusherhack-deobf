/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 *  net.minecraft.class_1887
 *  net.minecraft.class_5321
 */
package org.rusherhack.client.api.feature.command.arg;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import net.minecraft.class_151;
import net.minecraft.class_1887;
import net.minecraft.class_5321;
import org.rusherhack.client.api.feature.command.arg.BlockReference;

public final class EnchantReference
extends Record {
    private final class_5321<class_1887>[] ɢ;
    private final int[] ǰ;

    public class_5321<class_1887>[] enchantments() {
        return this.ɢ;
    }

    public EnchantReference(class_5321<class_1887>[] class_5321Array, int[] object) {
        EnchantReference enchantReference = object2;
        Object object2 = object;
        object = enchantReference;
        object.ɢ = class_5321Array;
        object.ǰ = (int[])object2;
    }

    public int[] levels() {
        return this.ǰ;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{EnchantReference.class, "ɢ;ǰ", "ɢ", "ǰ"}, this);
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
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{EnchantReference.class, "ɢ;ǰ", "ɢ", "ǰ"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        EnchantReference enchantReference = object2;
        Object object2 = object;
        object = enchantReference;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{EnchantReference.class, "ɢ;ǰ", "ɢ", "ǰ"}, object, object2);
    }

    public EnchantReference(class_5321<class_1887> class_53212, int n) {
        int n2 = n;
        EnchantReference enchantReference = this;
        class_5321[] class_5321Array = new class_5321[2 ^ 3];
        class_5321Array[3 & 4] = class_53212;
        int[] nArray = new int[3 & 5];
        nArray[3 ^ 3] = n2;
        enchantReference(class_5321Array, nArray);
        int n3 = BlockReference.ɽ();
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }
}

