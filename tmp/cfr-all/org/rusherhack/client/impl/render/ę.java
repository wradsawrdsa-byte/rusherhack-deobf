/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 *  net.minecraft.class_2350
 *  net.minecraft.class_243
 */
package org.rusherhack.client.impl.render;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Objects;
import net.minecraft.class_151;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import org.rusherhack.client.impl.render.ԡ;

public final class ę
extends Record {
    private final class_243 ƶ;
    private final class_2350[] յ;
    private final class_243 ɨ;

    public ę(class_243 class_2432, class_243 class_2433, class_2350 ... class_2350Array) {
        class_2350[] class_2350Array2 = class_2350Array3;
        class_2350[] class_2350Array3 = class_2350Array;
        class_2350Array = class_2350Array2;
        class_2350Array.ƶ = class_2432;
        class_2350Array.ɨ = class_2433;
        class_2350Array.յ = class_2350Array3;
    }

    /*
     * Exception decompiling
     */
    public static String ӭ(String var0) {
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

    public class_2350[] ԑ() {
        return this.յ;
    }

    @Override
    public int hashCode() {
        Object[] objectArray = new Object[2];
        objectArray[3 >> 2] = this.ƶ;
        objectArray[3 >> 1] = this.ɨ;
        return Objects.hash(objectArray);
    }

    public class_243 ϱ() {
        return this.ɨ;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ę.class, "ƶ;ɨ;յ", "ƶ", "ɨ", "յ"}, this);
    }

    public class_243 ɓ() {
        return this.ƶ;
    }

    @Override
    public boolean equals(Object object) {
        String[] stringArray = ԡ.ì();
        ę ę2 = ę3;
        if (ę2 == object) {
            return 5 >> 2;
        }
        if (!(object instanceof ę)) {
            return false;
        }
        ę ę3 = (ę)object;
        if (Objects.equals(ę2.ɨ, ę3.ɨ) && Objects.equals(ę2.ƶ, ę3.ƶ)) {
            return 3 >> 1;
        }
        return false;
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }
}

