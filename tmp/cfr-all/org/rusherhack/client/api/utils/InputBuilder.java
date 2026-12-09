/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_10185
 *  net.minecraft.class_151
 */
package org.rusherhack.client.api.utils;

import net.minecraft.class_10185;
import net.minecraft.class_151;
import org.rusherhack.client.api.utils.ItemUtils;

public final class InputBuilder {
    private boolean Ƀ;
    private boolean ŉ;
    private boolean ќ;
    private boolean V;
    private boolean ʫ;
    private boolean Į;
    private boolean ś;

    public InputBuilder shift(boolean bl) {
        boolean bl2;
        boolean bl3 = bl;
        InputBuilder inputBuilder = this;
        inputBuilder.ŉ = bl2 = bl3;
        return inputBuilder;
    }

    public InputBuilder backward(boolean bl) {
        boolean bl2;
        boolean bl3 = bl;
        InputBuilder inputBuilder = this;
        inputBuilder.ʫ = bl2 = bl3;
        return inputBuilder;
    }

    public InputBuilder jump(boolean bl) {
        boolean bl2;
        boolean bl3 = bl;
        InputBuilder inputBuilder = this;
        inputBuilder.Į = bl2 = bl3;
        return inputBuilder;
    }

    public InputBuilder(class_10185 object) {
        boolean bl;
        boolean bl2;
        boolean bl3;
        boolean bl4;
        boolean bl5;
        boolean bl6;
        boolean bl7;
        InputBuilder inputBuilder = inputBuilder2;
        InputBuilder inputBuilder2 = object;
        Object object2 = object = inputBuilder;
        Object object3 = object2;
        InputBuilder inputBuilder3 = inputBuilder2;
        Object object4 = object2;
        InputBuilder inputBuilder4 = inputBuilder2;
        InputBuilder inputBuilder5 = inputBuilder4;
        Object object5 = object;
        InputBuilder inputBuilder6 = inputBuilder4;
        Object object6 = object;
        InputBuilder inputBuilder7 = inputBuilder2;
        inputBuilder2.ќ = bl7 = class_10185.comp_3159();
        ((InputBuilder)object).ʫ = bl6 = class_10185.comp_3160();
        inputBuilder7.V = bl5 = class_10185.comp_3161();
        ((InputBuilder)object).ś = bl4 = class_10185.comp_3162();
        inputBuilder7.Į = bl3 = class_10185.comp_3163();
        ((InputBuilder)object).ŉ = bl2 = class_10185.comp_3164();
        inputBuilder2.Ƀ = bl = class_10185.comp_3165();
    }

    public InputBuilder right(boolean bl) {
        boolean bl2;
        boolean bl3 = bl;
        InputBuilder inputBuilder = this;
        inputBuilder.ś = bl2 = bl3;
        return inputBuilder;
    }

    public InputBuilder left(boolean bl) {
        boolean bl2;
        boolean bl3 = bl;
        InputBuilder inputBuilder = this;
        inputBuilder.V = bl2 = bl3;
        return inputBuilder;
    }

    /*
     * Exception decompiling
     */
    public static String $(String var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl49 : IFLT - null : trying to set 4 previously set to 2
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

    public InputBuilder sprint(boolean bl) {
        boolean bl2;
        boolean bl3 = bl;
        InputBuilder inputBuilder = this;
        inputBuilder.Ƀ = bl2 = bl3;
        return inputBuilder;
    }

    public class_10185 build() {
        InputBuilder inputBuilder = this;
        InputBuilder inputBuilder2 = this;
        InputBuilder inputBuilder3 = this;
        return new class_10185(inputBuilder.ќ, inputBuilder.ʫ, inputBuilder2.V, inputBuilder2.ś, inputBuilder3.Į, inputBuilder3.ŉ, this.Ƀ);
    }

    public InputBuilder() {
        String string = ItemUtils.ү();
        InputBuilder inputBuilder = this;
        InputBuilder inputBuilder2 = this;
        InputBuilder inputBuilder3 = this;
        int n = 3 & 4;
        this.ќ = n;
        int n2 = n;
        inputBuilder3.ʫ = n2;
        int n3 = 3 & 4;
        inputBuilder3.V = n3;
        int n4 = n3;
        inputBuilder2.ś = n4;
        int n5 = 3 ^ 3;
        inputBuilder2.Į = n5;
        int n6 = n5;
        inputBuilder.ŉ = n6;
        int n7 = 2 & 5;
        inputBuilder.Ƀ = n7;
        String string2 = string;
    }

    public InputBuilder forward(boolean bl) {
        boolean bl2;
        boolean bl3 = bl;
        InputBuilder inputBuilder = this;
        inputBuilder.ќ = bl2 = bl3;
        return inputBuilder;
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }
}

