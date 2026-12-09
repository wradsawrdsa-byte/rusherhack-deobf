/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 */
package org.rusherhack.core.animation;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_151;
import org.rusherhack.core.animation.Easing;

public final class Animation {
    private boolean P;
    private boolean м;
    private long ϔ;
    private double Ƚ;
    private boolean Ϫ;
    private long ѿ;
    private long ʍ;
    private Easing Ԏ;
    private static String[] ҁ;
    private static final Map d;

    public Animation restart() {
        long l;
        long l2;
        this.ʍ = l2 = System.nanoTime();
        this.ѿ = l = 0L;
        return this;
    }

    public Animation play() {
        long l;
        int n = 5 >> 2;
        this.Ϫ = n;
        this.ʍ = l = System.nanoTime();
        return this;
    }

    public Animation setDirection(boolean bl) {
        boolean bl2;
        boolean bl3 = bl;
        Animation animation = this;
        animation.м = bl2 = bl3;
        return animation;
    }

    public boolean isReversed() {
        return this.м;
    }

    /*
     * Exception decompiling
     */
    public double get() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl151 : ALOAD_0 - null : trying to set 0 previously set to 2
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

    public Animation setDuration(long l) {
        long l2;
        this.ϔ = l2 = l * 1000000L;
        return this;
    }

    public boolean isPlaying() {
        return this.Ϫ;
    }

    public Animation() {
        double d2;
        long l;
        long l2;
        long l3;
        Easing easing;
        String[] stringArray = Animation.λ();
        Animation animation = this;
        Animation animation2 = this;
        Animation animation3 = this;
        this.Ԏ = easing = Easing.LINEAR;
        int n = 5 >> 3;
        this.Ϫ = n;
        int n2 = n;
        animation3.м = n2;
        int n3 = 3 >> 2;
        animation3.P = n3;
        animation2.ϔ = l3 = 0L;
        animation2.ʍ = l2 = 0L;
        animation.ѿ = l = 0L;
        animation.Ƚ = d2 = 0.0;
        String[] stringArray2 = stringArray;
    }

    public Animation setLoop(boolean bl) {
        boolean bl2;
        boolean bl3 = bl;
        Animation animation = this;
        animation.P = bl2 = bl3;
        return animation;
    }

    public Animation(Easing object, long l) {
        long l2;
        Object object2;
        double d2;
        long l3;
        long l4;
        long l5;
        Easing easing;
        Animation animation = object3;
        Object object3 = object;
        Object object4 = object = animation;
        Object object5 = object;
        Object object6 = object;
        Object object7 = object;
        object();
        ((Animation)object).Ԏ = easing = Easing.LINEAR;
        int n = 3 ^ 3;
        ((Animation)object).Ϫ = n;
        int n2 = n;
        ((Animation)object7).м = n2;
        int n3 = 3 >> 2;
        ((Animation)object7).P = n3;
        ((Animation)object6).ϔ = l5 = 0L;
        ((Animation)object6).ʍ = l4 = 0L;
        ((Animation)object5).ѿ = l3 = 0L;
        ((Animation)object5).Ƚ = d2 = 0.0;
        ((Animation)object4).Ԏ = object2 = object3;
        ((Animation)object4).ϔ = l2 = l * 1000000L;
        String[] stringArray = Animation.λ();
    }

    public Animation setTween(Easing object) {
        Object object2;
        Animation animation = object3;
        Object object3 = object;
        object = animation;
        ((Animation)object).Ԏ = object2 = object3;
        return object;
    }

    public Animation reverse() {
        String[] stringArray = Animation.λ();
        int n = !this.м ? 4 ^ 5 : 0;
        this.м = n;
        return this;
    }

    /*
     * Exception decompiling
     */
    public static String $(String var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl45 : IFLT - null : trying to set 4 previously set to 2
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

    public static void Ϣ(String[] stringArray) {
        ҁ = stringArray;
    }

    public static String[] λ() {
        return ҁ;
    }

    static {
        d = new HashMap(13);
        Animation.Ϣ(new String[3]);
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }
}

