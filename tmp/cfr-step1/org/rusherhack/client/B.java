/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 *  net.minecraft.class_2382
 *  net.minecraft.class_243
 *  net.minecraft.class_3532
 *  net.minecraft.class_746
 */
package org.rusherhack.client;

import net.minecraft.class_151;
import net.minecraft.class_2382;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;

public final class B
implements Globals {
    private static int o;

    public static float Ο(class_243 class_2432) {
        class_746 class_7462 = Globals.mc.field_1724;
        class_243 class_2433 = class_2432;
        return B.т(class_746.method_73189(), class_2433);
    }

    public static float т(class_243 class_2432, class_243 class_2433) {
        class_243 class_2434 = class_2432;
        class_2432 = class_2433;
        class_2433 = class_2434;
        B.Ũ();
        class_243 class_2435 = class_2432;
        float f = (float)(class_2435.field_1352 - class_2433.field_1352);
        float f2 = (float)(class_2435.field_1351 - class_2433.field_1351);
        float f3 = (float)(class_2435.field_1350 - class_2433.field_1350);
        float f4 = f;
        float f5 = f2;
        float f6 = f3;
        return class_3532.method_15355((float)(f4 * f4 + f5 * f5 + f6 * f6));
    }

    /*
     * Exception decompiling
     */
    public static float ʦ(class_243 var0, boolean var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl67 : FSTORE_1 - null : trying to set 5 previously set to 4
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

    public static float Г(class_2382 class_23822) {
        return B.Ԃ(class_243.method_24953((class_2382)class_23822));
    }

    public static float һ(float f, float f2, float f3, float f4) {
        float f5;
        f = f5 = f;
        int n = B.đ();
        if (f2 > f) {
            f = f2;
        }
        if (f3 > f) {
            f = f3;
        }
        if (f4 > f) {
            f = f4;
        }
        return f;
    }

    public static float T(class_2382 class_23822) {
        return B.Ο(class_243.method_24953((class_2382)class_23822));
    }

    public static float Ԃ(class_243 class_2432) {
        class_746 class_7462 = Globals.mc.field_1724;
        class_243 class_2433 = class_2432;
        return B.т(class_746.method_33571(), class_2433);
    }

    public static class_243 Ƀ(float f, float f2) {
        float f3 = f;
        f = f2;
        f2 = f3;
        return new class_243(Math.cos(Math.toRadians(f2 + 90.0f)) * (double)f, 0.0, Math.sin(Math.toRadians(f2 + 90.0f)) * (double)f);
    }

    public static void ɨ(int n) {
        o = n;
    }

    public static int Ũ() {
        return o;
    }

    public static int đ() {
        int n = B.Ũ();
        if (n == 0) {
            return 118;
        }
        return 0;
    }

    static {
        if (B.Ũ() == 0) {
            B.ɨ(7);
        }
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }
}

