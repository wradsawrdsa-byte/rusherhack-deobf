/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_10185
 *  net.minecraft.class_1297
 *  net.minecraft.class_151
 *  net.minecraft.class_2338
 *  net.minecraft.class_2680
 *  net.minecraft.class_3469
 *  net.minecraft.class_744
 *  net.minecraft.class_746
 */
package org.rusherhack.client.impl;

import net.minecraft.class_10185;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_3469;
import net.minecraft.class_744;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;

public final class Ϻ
extends class_746 {
    public boolean method_5675() {
        return 3 >> 2;
    }

    public boolean method_7340() {
        return 3 >> 2;
    }

    public Ϻ() {
        class_744 class_7442;
        Ϻ ϻ = this;
        Ϻ ϻ2 = ϻ;
        super(Globals.mc, Globals.mc.field_1687, Globals.mc.method_1562(), new class_3469(), Globals.mc.field_1724.method_3130(), class_10185.field_54098, 3 >> 2);
        Ϻ ϻ3 = this;
        ϻ.field_3913 = class_7442 = new class_744();
        Ϻ.method_5719((class_1297)((class_1297)Globals.mc.field_1724));
        Ϻ ϻ4 = ϻ;
        ((Ϻ)(3 & 5)).field_5960 = ϻ4;
    }

    public boolean method_7325() {
        return 5 >> 2;
    }

    /*
     * Exception decompiling
     */
    public void method_5773() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl70 : DSTORE - null : trying to set 7 previously set to 6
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

    public boolean method_3134() {
        return (2 & 5) != 0;
    }

    public boolean method_30632(class_2338 class_23382, class_2680 object) {
        Ϻ ϻ = ϻ2;
        Ϻ ϻ2 = object;
        object = ϻ;
        return 3 >> 2;
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }
}

