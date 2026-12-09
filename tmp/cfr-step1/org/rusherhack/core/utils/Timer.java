/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 */
package org.rusherhack.core.utils;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_151;

public final class Timer {
    private long Ӊ;
    private static int ϩ;
    private static final Map d;

    public void reset() {
        long l;
        this.Ӊ = l = System.currentTimeMillis();
    }

    public long getTime() {
        return System.currentTimeMillis() - this.Ӊ;
    }

    public boolean ticksPassed(int n) {
        int n2 = Timer.ƫ();
        int n3 = n;
        Timer timer = this;
        if (System.currentTimeMillis() - timer.Ӊ >= (long)n3 * 50L) {
            return (2 ^ 3) != 0;
        }
        return false;
    }

    public void setTime(long l) {
        long l2;
        this.Ӊ = l2 = l;
    }

    public Timer() {
        this(System.currentTimeMillis());
    }

    public int getTicksPassed() {
        return (int)((System.currentTimeMillis() - this.Ӊ) / 50L);
    }

    public boolean passed(double d2) {
        int n = Timer.ƫ();
        if ((double)(System.currentTimeMillis() - this.Ӊ) >= d2) {
            return 5 >> 2;
        }
        return false;
    }

    public Timer(long l) {
        long l2;
        this.Ӊ = l2 = l;
    }

    /*
     * Exception decompiling
     */
    public static String $(String var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl42 : IFLT - null : trying to set 4 previously set to 2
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

    public static void ѽ(int n) {
        ϩ = n;
    }

    public static int Џ() {
        return ϩ;
    }

    public static int ƫ() {
        int n = Timer.Џ();
        if (n == 0) {
            return 56;
        }
        return 0;
    }

    static {
        d = new HashMap(13);
        Timer.ѽ(95);
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }
}

