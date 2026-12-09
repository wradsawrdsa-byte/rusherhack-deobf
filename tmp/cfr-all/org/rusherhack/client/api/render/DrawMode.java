/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 */
package org.rusherhack.client.api.render;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import net.minecraft.class_151;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.core.utils.ColorUtils;

public final class DrawMode
extends Record {
    private final int ʞ;
    private final float A;
    private final int ŉ;
    private final boolean ŗ;
    private final boolean ɚ;

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{DrawMode.class, "ɚ;ʞ;ŗ;A;ŉ", "ɚ", "ʞ", "ŗ", "A", "ŉ"}, this);
    }

    public DrawMode withFill(int n) {
        int n2 = n;
        DrawMode drawMode = this;
        DrawMode drawMode2 = drawMode;
        return new DrawMode(3 >> 1, n2, drawMode2.ŗ, drawMode2.A, drawMode.ŉ);
    }

    public static DrawMode outline(int n) {
        return DrawMode.outline(n, 5 >> 2);
    }

    public DrawMode withOutline(float f, int n) {
        DrawMode drawMode;
        int n2 = n;
        DrawMode drawMode2 = drawMode = this;
        return new DrawMode(drawMode2.ɚ, drawMode2.ʞ, 5 >> 2, f, n2);
    }

    public DrawMode(boolean bl, int n, boolean bl2, float f, int n2) {
        DrawMode drawMode;
        int n3 = n2;
        DrawMode drawMode2 = drawMode = this;
        DrawMode drawMode3 = drawMode;
        drawMode.ɚ = bl;
        drawMode3.ʞ = n;
        drawMode3.ŗ = bl2;
        drawMode2.A = f;
        drawMode2.ŉ = n3;
    }

    public DrawMode withOutline(int n) {
        DrawMode drawMode;
        int n2 = n;
        DrawMode drawMode2 = drawMode = this;
        return DrawMode.withOutline(1.0f, n2);
    }

    public boolean outline() {
        return this.ŗ;
    }

    @Override
    public final boolean equals(Object object) {
        DrawMode drawMode = object2;
        Object object2 = object;
        object = drawMode;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{DrawMode.class, "ɚ;ʞ;ŗ;A;ŉ", "ɚ", "ʞ", "ŗ", "A", "ŉ"}, object, object2);
    }

    public int fillColor() {
        return this.ʞ;
    }

    /*
     * Exception decompiling
     */
    public static String $(String var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl40 : IFLT - null : trying to set 4 previously set to 2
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

    public boolean fill() {
        return this.ɚ;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{DrawMode.class, "ɚ;ʞ;ŗ;A;ŉ", "ɚ", "ʞ", "ŗ", "A", "ŉ"}, this);
    }

    public static DrawMode outline(float f, int n) {
        String string = RenderContext.Д();
        int n2 = n;
        float f2 = f;
        return new DrawMode((3 & 4) != 0, 5 >> 3, 3 >> 1, f2, n2);
    }

    public int outlineColor() {
        return this.ŉ;
    }

    public float outlineWidth() {
        return this.A;
    }

    public static DrawMode fill(int n) {
        String string = RenderContext.Д();
        return new DrawMode((3 & 5) != 0, n, 3 >> 2, 0.0f, 5 >> 3);
    }

    public static DrawMode fillAndOutline(int n, float f) {
        float f2 = f;
        int n2 = n;
        boolean bl = 2 ^ 3;
        int n3 = n2;
        return new DrawMode(bl, n3, bl, f2, ColorUtils.transparency(n3, 1.0f));
    }

    public static DrawMode fillAndOutline(int n, float f, int n2) {
        int n3 = n;
        n = n2;
        n2 = n3;
        boolean bl = 4 ^ 5;
        return new DrawMode(bl, n2, bl, f, n);
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }
}

