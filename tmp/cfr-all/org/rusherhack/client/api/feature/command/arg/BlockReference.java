/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 *  net.minecraft.class_2248
 */
package org.rusherhack.client.api.feature.command.arg;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import net.minecraft.class_151;
import net.minecraft.class_2248;

public final class BlockReference
extends Record {
    private final class_2248[] ɺ;
    private final String ӷ;
    private static int Ã;

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{BlockReference.class, "ɺ;ӷ", "ɺ", "ӷ"}, this);
    }

    public String description() {
        return this.ӷ;
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{BlockReference.class, "ɺ;ӷ", "ɺ", "ӷ"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        BlockReference blockReference = object2;
        Object object2 = object;
        object = blockReference;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{BlockReference.class, "ɺ;ӷ", "ɺ", "ӷ"}, object, object2);
    }

    /*
     * Exception decompiling
     */
    public static String $(String var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl55 : IFLT - null : trying to set 4 previously set to 2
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

    public BlockReference(class_2248 object) {
        BlockReference blockReference = blockReference2;
        BlockReference blockReference2 = object;
        object = blockReference;
        BlockReference.Ě();
        class_2248[] class_2248Array = new class_2248[4 ^ 5];
        class_2248Array[2 & 5] = blockReference2;
        super(class_2248Array, blockReference2.method_9518().getString());
    }

    public class_2248[] blocks() {
        return this.ɺ;
    }

    public BlockReference(class_2248[] class_2248Array, String object) {
        BlockReference blockReference = object2;
        Object object2 = object;
        Object object3 = object = blockReference;
        ((Record)object)();
        ((BlockReference)object3).ɺ = class_2248Array;
        ((BlockReference)object3).ӷ = object2;
    }

    public static void Ƌ(int n) {
        Ã = n;
    }

    public static int ɽ() {
        return Ã;
    }

    public static int Ě() {
        int n = BlockReference.ɽ();
        if (n == 0) {
            return 78;
        }
        return 0;
    }

    static {
        if (BlockReference.Ě() == 0) {
            BlockReference.Ƌ(101);
        }
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }
}

