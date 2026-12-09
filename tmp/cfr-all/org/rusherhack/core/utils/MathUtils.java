/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 */
package org.rusherhack.core.utils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import net.minecraft.class_151;
import org.rusherhack.core.utils.Timer;

public final class MathUtils {
    public static long clamp(long l, long l2, long l3) {
        int n = Timer.Џ();
        if (l < l2) {
            return l2;
        }
        if (l > l3) {
            return l3;
        }
        return l;
    }

    public static int clamp(int n, int n2, int n3) {
        int n4 = Timer.Џ();
        int n5 = n;
        n = n3;
        n3 = n5;
        if (n3 < n2) {
            return n2;
        }
        if (n3 > n) {
            return n;
        }
        return n3;
    }

    public static double round(double d2, double d3) {
        return (double)Math.round(d2 / d3) * d3;
    }

    public static double[] calculateIntersection(double[] dArray, double[] dArray2) {
        double[] dArray3 = dArray;
        dArray = dArray2;
        dArray2 = dArray3;
        double d2 = dArray2[3] - dArray2[3 >> 1];
        double d3 = dArray2[3 ^ 3] - dArray2[2];
        double d4 = d2 * dArray2[3 ^ 3] + d3 * dArray2[3 & 5];
        double d5 = dArray[3] - dArray[4 ^ 5];
        double d6 = dArray[5 >> 3] - dArray[2];
        double d7 = d5 * dArray[3 >> 2] + d6 * dArray[2 ^ 3];
        Timer.ƫ();
        double d8 = d2 * d6 - d5 * d3;
        double[] dArray4 = new double[2];
        dArray4[3 >> 2] = (d6 * d4 - d3 * d7) / d8;
        dArray4[3 >> 1] = (d2 * d7 - d5 * d4) / d8;
        return dArray4;
    }

    public static double round(double d2, int n) {
        if (n < 0) {
            return d2;
        }
        BigDecimal bigDecimal = new BigDecimal(d2);
        BigDecimal bigDecimal2 = BigDecimal.setScale(n, RoundingMode.HALF_UP);
        return BigDecimal.doubleValue();
    }

    public static double interpolate(double d2, double d3, double d4) {
        double d5 = d3;
        return d5 + (d2 - d5) * d4;
    }

    public static double distance(double d2, double d3, double d4, double d5, double d6, double d7) {
        d5 = d2 - d5;
        double d8 = d5;
        double d9 = d3 -= d6;
        double d10 = d4 -= d7;
        return Math.sqrt(d8 * d8 + d9 * d9 + d10 * d10);
    }

    /*
     * Exception decompiling
     */
    public static String $(String var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl47 : IFLT - null : trying to set 4 previously set to 2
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

    public static double clamp(double d2, double d3, double d4) {
        int n = Timer.Џ();
        if (d2 < d3) {
            return d3;
        }
        if (d2 > d4) {
            return d4;
        }
        return d2;
    }

    public static float hypot(float f, float f2) {
        float f3 = f;
        f = f2;
        float f4 = f2 = f3;
        float f5 = f;
        return (float)Math.sqrt(f4 * f4 + f5 * f5);
    }

    public static float clamp(float f, float f2, float f3) {
        int n = Timer.Џ();
        float f4 = f;
        f = f3;
        f3 = f4;
        if (f3 < f2) {
            return f2;
        }
        if (f3 > f) {
            return f;
        }
        return f3;
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }
}

