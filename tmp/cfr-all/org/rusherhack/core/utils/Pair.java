/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 */
package org.rusherhack.core.utils;

import net.minecraft.class_151;

public final class Pair<A, B> {
    private B њ;
    private A Ժ;

    public void setA(A object) {
        Pair pair = pair2;
        Pair<A, B> pair2 = object;
        object = pair;
        Pair<A, B> pair3 = pair2;
        ((Pair)object).Ժ = pair3;
    }

    public A getA() {
        return this.Ժ;
    }

    public Pair(A a, B object) {
        Pair pair = pair2;
        Pair<A, B> pair2 = object;
        Object object2 = object = pair;
        A a2 = a;
        ((Pair)object2).Ժ = a2;
        Pair<A, B> pair3 = pair2;
        ((Pair)object2).њ = pair3;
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

    public B getB() {
        return this.њ;
    }

    public void setB(B object) {
        Pair pair = pair2;
        Pair<A, B> pair2 = object;
        object = pair;
        Pair<A, B> pair3 = pair2;
        ((Pair)object).њ = pair3;
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }
}

