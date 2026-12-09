/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 */
package org.rusherhack.client.api.ui.window.context;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import net.minecraft.class_151;

public final class ContextAction
extends Record {
    private final String ķ;
    private final Runnable Ӡ;
    private static String ƾ;

    public String name() {
        return this.ķ;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ContextAction.class, "ķ;Ӡ", "ķ", "Ӡ"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ContextAction.class, "ķ;Ӡ", "ķ", "Ӡ"}, this);
    }

    public ContextAction(String string, Runnable object) {
        String string2 = ContextAction.ң();
        ContextAction contextAction = object2;
        Object object2 = object;
        Object object3 = object = contextAction;
        ((Record)object)();
        ((ContextAction)object3).ķ = string;
        ((ContextAction)object3).Ӡ = object2;
    }

    @Override
    public final boolean equals(Object object) {
        ContextAction contextAction = object2;
        Object object2 = object;
        object = contextAction;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ContextAction.class, "ķ;Ӡ", "ķ", "Ӡ"}, object, object2);
    }

    /*
     * Exception decompiling
     */
    public static String $(String var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl51 : IFLT - null : trying to set 4 previously set to 2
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

    public Runnable action() {
        return this.Ӡ;
    }

    public static void D(String string) {
        ƾ = string;
    }

    public static String ң() {
        return ƾ;
    }

    static {
        if (ContextAction.ң() == null) {
            ContextAction.D("Wjf0Gc");
        }
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }
}

