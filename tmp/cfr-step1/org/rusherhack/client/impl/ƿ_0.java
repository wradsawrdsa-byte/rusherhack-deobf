/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 *  net.minecraft.class_1799
 *  net.minecraft.class_327
 *  net.minecraft.class_332
 *  org.joml.Matrix3x2fStack
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import net.minecraft.class_151;
import net.minecraft.class_1799;
import net.minecraft.class_327;
import net.minecraft.class_332;
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.impl.ͼ;
import org.rusherhack.client.impl.ӭ;

/*
 * Renamed from org.rusherhack.client.impl.Ƿ
 */
public abstract class ƿ_0
extends ͼ {
    public final /* synthetic */ ӭ ӄ;
    private static final Map f = new HashMap(13);

    public abstract List<class_1799> ի();

    /*
     * Exception decompiling
     */
    @Override
    public void դ(class_332 var1, Matrix3x2fStack var2, double var3, double var5, double var7, double var9) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl104 : ALOAD - null : trying to set 30 previously set to 9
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

    public int method_32661(class_327 object) {
        ƿ_0 ƿ_02 = ƿ_03;
        ƿ_0 ƿ_03 = object;
        object = ƿ_02;
        float f = 66.0f;
        return (int)(object * ͼ.ѯ()) + (4 ^ 5);
    }

    public int method_32664(class_327 object) {
        ƿ_0 ƿ_02 = ƿ_03;
        ƿ_0 ƿ_03 = object;
        object = ƿ_02;
        float f = 176.0f;
        return (int)(object * ͼ.ѯ());
    }

    public int ª() {
        Color color = Color.WHITE;
        return Color.getRGB();
    }

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    public ƿ_0(ӭ ӭ2, Predicate object) {
        ƿ_0 ƿ_02 = object2;
        Object object2 = object;
        object = ƿ_02;
        ((ƿ_0)object).ӄ = ӭ2;
        ((ͼ)object)((Predicate<class_1799>)object2);
    }

    private static class_151 b(class_151 class_1512) {
        return class_1512;
    }
}

