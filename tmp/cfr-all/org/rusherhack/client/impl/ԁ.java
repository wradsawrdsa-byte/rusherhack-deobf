/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 */
package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_151;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.impl.ŝ_0;
import org.rusherhack.client.impl.Б;
import org.rusherhack.client.impl.ԕ_0;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.setting.Setting;

public class ԁ<T extends Setting<?>>
extends ԕ_0 {
    private double ΐ;
    private long з;
    private int ȑ;
    public final T ƀ;
    private boolean y;
    private static final Map w = new HashMap(13);

    public T Ց() {
        return this.ƀ;
    }

    /*
     * Exception decompiling
     */
    @Override
    public void Π(double var1, double var3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl413 : ILOAD - null : trying to set 18 previously set to 16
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

    public String Ъ() {
        return "";
    }

    public ԁ(PanelBase<?> panelBase, ŝ_0 ŝ_02, T object) {
        long l;
        double d2;
        int n;
        ԁ ԁ2 = ԁ3;
        ԁ<T> ԁ3 = object;
        object = ԁ2;
        int n2 = Б.Ȁ();
        Object object2 = object;
        Object object3 = object;
        super(panelBase, ŝ_02, (IFeature)((Object)ԁ3));
        ((ԁ)object3).ȑ = n = 2 & 5;
        ((ԁ)object3).ΐ = d2 = 0.0;
        ((ԁ)object3).з = l = System.currentTimeMillis();
        ((ԁ)object).ƀ = ԁ3;
        ԕ_0.ы(Setting.getSubSettings());
    }

    @Override
    public boolean ф() {
        return 3 >> 1;
    }

    @Override
    public String Қ() {
        T t = this.ƀ;
        return Setting.getDisplayName();
    }

    private static class_151 f(class_151 class_1512) {
        return class_1512;
    }
}

