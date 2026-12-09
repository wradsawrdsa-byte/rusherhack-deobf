/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 *  net.minecraft.class_640
 *  org.jetbrains.annotations.Nullable
 */
package org.rusherhack.client.api.feature.command.arg;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import net.minecraft.class_151;
import net.minecraft.class_640;
import org.jetbrains.annotations.Nullable;

public final class PlayerReference
extends Record {
    private final String ϡ;
    @Nullable
    private final class_640 М;

    public String name() {
        return this.ϡ;
    }

    public PlayerReference(String string, @Nullable class_640 object) {
        PlayerReference playerReference = playerReference2;
        PlayerReference playerReference2 = object;
        Object object2 = object = playerReference;
        object2.ϡ = string;
        object2.М = playerReference2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{PlayerReference.class, "ϡ;М", "ϡ", "М"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{PlayerReference.class, "ϡ;М", "ϡ", "М"}, this);
    }

    @Nullable
    public class_640 playerInfo() {
        return this.М;
    }

    /*
     * Exception decompiling
     */
    public static String $(String var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl50 : IFLT - null : trying to set 4 previously set to 2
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
        PlayerReference playerReference = object2;
        Object object2 = object;
        object = playerReference;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{PlayerReference.class, "ϡ;М", "ϡ", "М"}, object, object2);
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }
}

