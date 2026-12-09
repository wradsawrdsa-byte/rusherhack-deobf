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
import org.rusherhack.client.impl.C_015D005F0030;
import org.rusherhack.client.impl.BindSetting$2;
import org.rusherhack.client.impl.C_0515005F0030;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.setting.Setting;

public class RusherhackImpl41<T extends Setting<?>>
extends C_0515005F0030 {
    private double Rusherhack$157;
    private long C_0437;
    private int C_0211;
    public final T Module_653C6C;
    private boolean y;
    private static final Map w = new HashMap(13);

    public T PopupWindowImpl() {
        return this.Module_653C6C;
    }

    /*
     * Exception decompiling
     */
    @Override
    public void ArgImpl(double var1, double var3) {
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

    public String C_042A() {
        return "";
    }

    public RusherhackImpl41(PanelBase<?> panelBase, C_015D005F0030 C_015D005F00300032, T object) {
        long l;
        double d2;
        int n;
        RusherhackImpl41 C_05010032 = C_05010033;
        RusherhackImpl41<T> C_05010033 = object;
        object = C_05010032;
        int n2 = BindSetting$2.C_0201();
        Object object2 = object;
        Object object3 = object;
        super(panelBase, C_015D005F00300032, (IFeature)((Object)C_05010033));
        ((RusherhackImpl41)object3).C_0211 = n = 2 & 5;
        ((RusherhackImpl41)object3).Rusherhack$157 = d2 = 0.0;
        ((RusherhackImpl41)object3).C_0437 = l = System.currentTimeMillis();
        ((RusherhackImpl41)object).Module_653C6C = C_05010033;
        C_0515005F0030.C_044B(Setting.getSubSettings());
    }

    @Override
    public boolean BooleanSetting$2() {
        return 3 >> 1;
    }

    @Override
    public String C_049A() {
        T t = this.Module_653C6C;
        return Setting.getDisplayName();
    }

    private static class_151 f(class_151 class_1512) {
        return class_1512;
    }
}

