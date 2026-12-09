/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_151;
import org.rusherhack.client.api.events.client.screen.EventScreen$Initialize;
import org.rusherhack.client.api.events.internal.EventRusherHack$PostInit;
import org.rusherhack.client.api.ui.theme.ITheme;
import org.rusherhack.client.impl.Ю;
import org.rusherhack.client.impl.Ҡ;
import org.rusherhack.client.impl.ҿ_0;
import org.rusherhack.client.impl.Ӳ;
import org.rusherhack.client.џ_0;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.event.subscribe.Subscribe;

public final class ß
extends ҿ_0<Ю> {
    private final List<Ю> Ċ;

    @Subscribe
    private void ӆ(EventScreen$Initialize object) {
        ß ß2 = object2;
        Object object2 = object;
        object = ß2;
        Animation animation = ((Ӳ)object).Ǉ;
        Animation animation2 = Animation.restart();
        Object object3 = object;
        int cfr_ignored_0 = 5 >> 2;
        Object object4 = object3;
        Ӳ.ӣ(3 >> 2);
        Ӳ.ӣ((boolean)object3);
    }

    public static int Э(ß ß2) {
        return ((ҿ_0)ß2).e;
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void Ѕ(EventRusherHack$PostInit var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl11 : INVOKESTATIC - null : trying to set 7 previously set to 4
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

    @Override
    public List<Ю> ϵ() {
        return this.Ċ;
    }

    public ß(int n) {
        int n2 = n;
        ß ß2 = this;
        super(n2);
        ß ß3 = ß2;
        ß3.Ċ = new ArrayList<Ю>();
        EventBus eventBus = џ_0.Վ;
        EventBus.subscribe(ß2);
    }

    public static int Ϡ(ß ß2) {
        return ((ҿ_0)ß2).e;
    }

    /*
     * Exception decompiling
     */
    public double ա() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl27 : ALOAD_0 - null : trying to set 7 previously set to 2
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

    @Override
    public Color þ() {
        џ_0 џ_02 = џ_0.π;
        Ҡ ҡ = џ_0.Է();
        ITheme iTheme = Ҡ.getWindowsTheme();
        return ITheme.getPrimaryColor();
    }

    public static int ŝ(ß ß2) {
        return ((ҿ_0)ß2).e;
    }

    public double ĵ() {
        return 18.0;
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }
}

