/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1297
 *  net.minecraft.class_151
 *  net.minecraft.class_2338
 *  net.minecraft.class_2350
 *  net.minecraft.class_3965
 */
package org.rusherhack.client.api.system;

import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_3965;

public interface IRotationManager {
    default public void updateRotation(class_2338 class_23382, float f) {
        IRotationManager iRotationManager;
        float f2 = f;
        IRotationManager iRotationManager2 = iRotationManager = this;
        float f3 = f2;
        Object var10_6 = null;
        IRotationManager.updateRotation(class_23382, var10_6, f3);
    }

    public boolean isLookingAt(class_1297 var1);

    public void updateRotation(float var1, float var2, float var3);

    public void updateRotation(class_2338 var1, class_2350 var2, float var3);

    public void updateRotation(class_1297 var1, float var2);

    public class_3965 getLookRaycast(class_2338 var1);

    public boolean isLookingAt(class_2338 var1, class_2350 var2);

    default public void updateRotation(class_2338 object) {
        IRotationManager iRotationManager = iRotationManager2;
        IRotationManager iRotationManager2 = object;
        Object object2 = object = iRotationManager;
        float f = 180.0f;
        IRotationManager.updateRotation((class_2338)iRotationManager2, f);
    }

    default public void updateRotation(class_1297 object) {
        IRotationManager iRotationManager = iRotationManager2;
        IRotationManager iRotationManager2 = object;
        Object object2 = object = iRotationManager;
        float f = 180.0f;
        IRotationManager.updateRotation((class_1297)iRotationManager2, f);
    }

    default public void updateRotation(float f, float f2) {
        IRotationManager iRotationManager;
        float f3 = f2;
        IRotationManager iRotationManager2 = iRotationManager = this;
        IRotationManager.updateRotation(f, f3, 180.0f);
    }

    /*
     * Exception decompiling
     */
    default public boolean isLookingAt(class_3965 var1, boolean var2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl17 : ASTORE - null : trying to set 4 previously set to 5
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

    default public boolean isLookingAt(class_2338 object) {
        IRotationManager iRotationManager = iRotationManager2;
        IRotationManager iRotationManager2 = object;
        Object object2 = object = iRotationManager;
        Object var8_2 = null;
        return IRotationManager.isLookingAt((class_2338)iRotationManager2, var8_2);
    }

    default public boolean isLookingAt(class_3965 object) {
        Object iRotationManager2;
        IRotationManager iRotationManager = iRotationManager2;
        iRotationManager2 = object;
        Object object2 = object = iRotationManager;
        boolean bl = 2 ^ 3;
        return IRotationManager.isLookingAt((class_3965)iRotationManager2, bl);
    }

    public void updateRotation(class_3965 var1, float var2);

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }
}

