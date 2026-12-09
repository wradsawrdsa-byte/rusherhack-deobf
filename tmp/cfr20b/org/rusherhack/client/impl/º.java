/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 *  net.minecraft.class_1657
 *  net.minecraft.class_243
 *  org.jetbrains.annotations.Nullable
 *  org.rusherhack.client.ʦ
 */
package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_151;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.ʦ;

public final class º
extends ʦ {
    public int Ǆ;
    public class_243 S;
    private static String s;
    private static final Map e;

    /*
     * Exception decompiling
     */
    public void method_6033(float var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl133 : NEW - null : trying to set 3 previously set to 12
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

    public º(@Nullable class_1657 class_16572, String object) {
        class_243 class_2432;
        º º2 = object2;
        Object object2 = object;
        Object object3 = object = º2;
        Object object4 = object;
        Object object5 = object4;
        super(class_16572, (String)object2);
        ʦ.Á((boolean)(3 >> 1));
        ((º)((Object)object)).S = class_2432 = º.method_73189();
    }

    public static void ӡ(String string) {
        s = string;
    }

    public static String ɖ() {
        return s;
    }

    static {
        e = new HashMap(13);
        º.ӡ("ExeKq");
    }

    private static class_151 b(class_151 class_1512) {
        return class_1512;
    }
}

