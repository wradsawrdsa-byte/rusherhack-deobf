/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_12075
 *  net.minecraft.class_1297
 *  net.minecraft.class_151
 *  net.minecraft.class_2338
 *  net.minecraft.class_2350
 *  net.minecraft.class_238
 *  net.minecraft.class_241
 *  net.minecraft.class_243
 *  net.minecraft.class_265
 *  net.minecraft.class_310
 *  net.minecraft.class_4587
 *  net.minecraft.class_4597$class_4598
 *  net.minecraft.class_4599
 *  net.minecraft.class_757
 */
package org.rusherhack.client.api.render;

import net.minecraft.class_12075;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_241;
import net.minecraft.class_243;
import net.minecraft.class_265;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_4599;
import net.minecraft.class_757;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.render.DrawMode;
import org.rusherhack.client.api.utils.EntityUtils;
import org.rusherhack.core.utils.ColorUtils;

public interface IRenderer3D {
    default public void drawBox(class_2338 class_23382, boolean bl, boolean bl2, int n, int n2) {
        IRenderer3D iRenderer3D;
        int n3 = n2;
        IRenderer3D iRenderer3D2 = iRenderer3D = this;
        int n4 = n3;
        int n5 = n;
        boolean bl3 = bl2;
        boolean bl4 = bl;
        double d2 = 0.0;
        IRenderer3D.drawBox(class_23382, d2, bl4, bl3, n5, n4);
    }

    default public void drawShape(class_265 class_2652, double d2, double d3, double d4, boolean bl, boolean bl2, int n) {
        IRenderer3D iRenderer3D;
        int n2 = n;
        IRenderer3D iRenderer3D2 = iRenderer3D = this;
        int n3 = n2;
        int n4 = ColorUtils.transparency(n3, 1.0f);
        int n5 = n3;
        boolean bl3 = bl2;
        boolean bl4 = bl;
        double d5 = d4;
        double d6 = d3;
        double d7 = d2;
        IRenderer3D.drawShape(class_2652, d7, d6, d5, bl4, bl3, n5, n4);
    }

    default public void drawBox(double d2, double d3, double d4, double d5, double d6, double d7, boolean bl, boolean bl2, int n, int n2) {
        IRenderer3D iRenderer3D;
        int n3 = n2;
        IRenderer3D iRenderer3D2 = iRenderer3D = this;
        IRenderer3D.drawBox(d2, d3, d4, d5, d6, d7, bl, bl2, 1.0f, n, n3);
    }

    /*
     * Exception decompiling
     */
    default public void drawPlane(double var1, double var3, double var5, double var7, double var9, class_2350 var11, boolean var12, boolean var13, int var14, int var15) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl88 : RETURN - null : trying to set 1 previously set to 2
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

    public class_241 projectToScreen(class_243 var1);

    default public void drawQuad(double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9, double d10, double d11, double d12, double d13, int n) {
        IRenderer3D iRenderer3D;
        int n2 = n;
        IRenderer3D iRenderer3D2 = iRenderer3D = this;
        IRenderer3D.drawQuad(d2, d3, d4, n2, d5, d6, d7, n2, d8, d9, d10, n2, d11, d12, d13, n2);
    }

    default public void drawBox(class_1297 class_12972, float f, boolean bl, boolean bl2, int n) {
        IRenderer3D iRenderer3D;
        int n2 = n;
        IRenderer3D iRenderer3D2 = iRenderer3D = this;
        int n3 = n2;
        int n4 = ColorUtils.transparency(n3, 1.0f);
        int n5 = n3;
        boolean bl3 = bl2;
        boolean bl4 = bl;
        float f2 = f;
        IRenderer3D.drawBox(class_12972, f2, bl4, bl3, n5, n4);
    }

    default public void drawLine(class_243 class_2432, class_243 object, int n) {
        IRenderer3D iRenderer3D = iRenderer3D2;
        IRenderer3D iRenderer3D2 = object;
        Object object2 = object = iRenderer3D;
        IRenderer3D.drawLine(class_2432.field_1352, class_2432.field_1351, class_2432.field_1350, ((class_243)iRenderer3D2).field_1352, ((class_243)iRenderer3D2).field_1351, ((class_243)iRenderer3D2).field_1350, n);
    }

    public void begin(class_4587 var1, class_4597.class_4598 var2, class_12075 var3);

    default public void drawBox(double d2, double d3, double d4, double d5, double d6, double d7, DrawMode object) {
        IRenderer3D iRenderer3D = object2;
        Object object2 = object;
        Object object3 = object = iRenderer3D;
        double d8 = d2;
        double d9 = d3;
        double d10 = d4;
        double d11 = d5;
        IRenderer3D.drawBox(d6, d7, (double)object2, (double)DrawMode.fill(), (double)object2, (double)DrawMode.outline(), (boolean)object2, DrawMode.fillColor() != 0, (int)object2, DrawMode.outlineColor());
    }

    default public void drawBox(class_2338 class_23382, boolean bl, boolean bl2, int n) {
        IRenderer3D iRenderer3D;
        int n2 = n;
        IRenderer3D iRenderer3D2 = iRenderer3D = this;
        int n3 = n2;
        int n4 = ColorUtils.transparency(n3, 1.0f);
        int n5 = n3;
        boolean bl3 = bl2;
        boolean bl4 = bl;
        IRenderer3D.drawBox(class_23382, bl4, bl3, n5, n4);
    }

    public void drawShape(class_265 var1, double var2, double var4, double var6, boolean var8, boolean var9, float var10, int var11, int var12);

    default public void drawQuad(class_243 class_2432, class_243 class_2433, class_243 class_2434, class_243 object, int n) {
        IRenderer3D iRenderer3D = iRenderer3D2;
        IRenderer3D iRenderer3D2 = object;
        Object object2 = object = iRenderer3D;
        IRenderer3D.drawQuad(class_2432.field_1352, class_2432.field_1351, class_2432.field_1350, class_2433.field_1352, class_2433.field_1351, class_2433.field_1350, class_2434.field_1352, class_2434.field_1351, class_2434.field_1350, ((class_243)iRenderer3D2).field_1352, ((class_243)iRenderer3D2).field_1351, ((class_243)iRenderer3D2).field_1350, n);
    }

    public void drawBox(double var1, double var3, double var5, double var7, double var9, double var11, boolean var13, boolean var14, float var15, int var16, int var17);

    default public void drawLine(class_243 class_2432, class_243 object, float f, int n) {
        IRenderer3D iRenderer3D = iRenderer3D2;
        IRenderer3D iRenderer3D2 = object;
        Object object2 = object = iRenderer3D;
        IRenderer3D.drawLine(class_2432.field_1352, class_2432.field_1351, class_2432.field_1350, ((class_243)iRenderer3D2).field_1352, ((class_243)iRenderer3D2).field_1351, ((class_243)iRenderer3D2).field_1350, f, n);
    }

    default public void drawBox(class_1297 object, float f, boolean bl, boolean bl2, int n, int n2) {
        IRenderer3D iRenderer3D = iRenderer3D2;
        IRenderer3D iRenderer3D2 = object;
        object = iRenderer3D;
        IRenderer3D iRenderer3D3 = iRenderer3D2;
        IRenderer3D iRenderer3D4 = iRenderer3D2;
        IRenderer3D iRenderer3D5 = iRenderer3D4;
        class_238 class_2383 = class_1297.method_5829();
        IRenderer3D iRenderer3D6 = iRenderer3D4;
        double d2 = -class_1297.method_23317();
        IRenderer3D iRenderer3D7 = iRenderer3D2;
        iRenderer3D2 = class_238.method_989((double)(-class_1297.method_23318()), (double)iRenderer3D2, (double)(-class_1297.method_23321()));
        float f2 = f;
        double[] dArray = EntityUtils.interpolateEntityPosition((class_1297)iRenderer3D7, f2);
        Object object2 = object;
        double d3 = dArray[3 >> 2] + ((class_238)iRenderer3D2).field_1323;
        double d4 = dArray[3 >> 1] + ((class_238)iRenderer3D2).field_1322;
        double d5 = dArray[2] + ((class_238)iRenderer3D2).field_1321;
        IRenderer3D.drawBox((double)iRenderer3D2, class_238.method_17939(), (double)iRenderer3D2, class_238.method_17940(), (double)iRenderer3D2, class_238.method_17941(), bl, bl2, n, n2);
    }

    default public void begin(class_4587 class_45872, class_4597.class_4598 object) {
        IRenderer3D iRenderer3D = iRenderer3D2;
        IRenderer3D iRenderer3D2 = object;
        Object object2 = object = iRenderer3D;
        class_4587 class_45873 = class_45872;
        class_12075 class_120752 = class_757.method_72912().field_63082;
        class_757 class_7572 = Globals.mc.field_1773;
        IRenderer3D.begin((class_4587)iRenderer3D2, (class_4597.class_4598)class_7572, class_120752);
    }

    default public void drawBox(class_1297 class_12972, float f, DrawMode object) {
        Object object2;
        IRenderer3D iRenderer3D = object2;
        object2 = object;
        Object object3 = object = iRenderer3D;
        class_1297 class_12973 = class_12972;
        float f2 = f;
        Object object4 = object2;
        boolean bl = DrawMode.fill();
        int n = DrawMode.outlineColor();
        Object object5 = object2;
        boolean bl2 = DrawMode.fillColor();
        Object object6 = object2;
        boolean bl3 = DrawMode.outline();
        IRenderer3D.drawBox((class_1297)object2, (float)bl3, (boolean)object6, bl2, (int)object5, n);
    }

    default public void drawBox(class_2338 class_23382, DrawMode object) {
        Object object2;
        IRenderer3D iRenderer3D = object2;
        object2 = object;
        Object object3 = object = iRenderer3D;
        class_2338 class_23383 = class_23382;
        Object object4 = object2;
        boolean bl = DrawMode.fill();
        Object object5 = object2;
        int n = DrawMode.outlineColor();
        Object object6 = object2;
        boolean bl2 = DrawMode.fillColor();
        Object object7 = object2;
        IRenderer3D.drawBox((class_2338)DrawMode.outline(), (boolean)object7, bl2, (int)object6, n);
    }

    default public void drawShape(class_265 class_2652, double d2, double d3, double d4, DrawMode object) {
        Object object2;
        IRenderer3D iRenderer3D = object2;
        object2 = object;
        Object object3 = object = iRenderer3D;
        class_265 class_2653 = class_2652;
        double d5 = d2;
        double d6 = d3;
        double d7 = d4;
        int n = DrawMode.outlineColor();
        Object object4 = object2;
        boolean bl = DrawMode.fillColor();
        Object object5 = object2;
        boolean bl2 = DrawMode.outline();
        Object object6 = object2;
        boolean bl3 = DrawMode.fill();
        IRenderer3D.drawShape((class_265)object2, (double)bl3, (double)object6, (double)bl2, (boolean)object5, bl, (int)object4, n);
    }

    @Deprecated
    default public void setLineWidth(float f) {
        float f2 = f;
        IRenderer3D iRenderer3D = this;
    }

    default public void drawBox(double d2, double d3, double d4, double d5, double d6, double d7, boolean bl, boolean bl2, int n) {
        IRenderer3D iRenderer3D;
        int n2 = n;
        IRenderer3D iRenderer3D2 = iRenderer3D = this;
        int n3 = n2;
        IRenderer3D.drawBox(d2, d3, d4, d5, d6, d7, bl, bl2, n3, ColorUtils.transparency(n3, 1.0f));
    }

    public boolean isBuilding();

    public void drawQuad(double var1, double var3, double var5, int var7, double var8, double var10, double var12, int var14, double var15, double var17, double var19, int var21, double var22, double var24, double var26, int var28);

    default public void begin(class_4587 object) {
        IRenderer3D iRenderer3D = iRenderer3D2;
        IRenderer3D iRenderer3D2 = object;
        Object object2 = object = iRenderer3D;
        IRenderer3D iRenderer3D3 = iRenderer3D2;
        class_310 class_3102 = Globals.mc;
        class_4597.class_4598 class_45982 = class_4599.method_23000();
        IRenderer3D.begin((class_4587)class_310.method_22940(), class_45982);
    }

    public void setDepthTest(boolean var1);

    public void drawLine(double var1, double var3, double var5, double var7, double var9, double var11, float var13, int var14, int var15);

    default public void drawShape(class_265 class_2652, double d2, double d3, double d4, boolean bl, boolean bl2, int n, int n2) {
        IRenderer3D iRenderer3D;
        int n3 = n2;
        IRenderer3D iRenderer3D2 = iRenderer3D = this;
        int n4 = n3;
        int n5 = n;
        float f = 1.0f;
        boolean bl3 = bl2;
        boolean bl4 = bl;
        double d5 = d4;
        double d6 = d3;
        double d7 = d2;
        IRenderer3D.drawShape(class_2652, d7, d6, d5, bl4, bl3, f, n5, n4);
    }

    public void drawBox(class_2338 var1, double var2, boolean var4, boolean var5, float var6, int var7, int var8);

    default public void drawPlane(double d2, double d3, double d4, double d5, double d6, class_2350 class_23502, DrawMode object) {
        Object object2;
        IRenderer3D iRenderer3D = object2;
        object2 = object;
        Object object3 = object = iRenderer3D;
        double d7 = d2;
        double d8 = d3;
        double d9 = d4;
        double d10 = d5;
        int n = DrawMode.outlineColor();
        Object object4 = object2;
        boolean bl = DrawMode.fillColor();
        Object object5 = object2;
        IRenderer3D.drawPlane(d6, (double)class_23502, (double)object2, (double)DrawMode.fill(), (double)object2, (class_2350)DrawMode.outline(), (boolean)object5, bl, (int)object4, n);
    }

    default public void drawBox(class_2338 class_23382, double d2, boolean bl, boolean bl2, int n, int n2) {
        IRenderer3D iRenderer3D;
        int n3 = n2;
        IRenderer3D iRenderer3D2 = iRenderer3D = this;
        int n4 = n3;
        int n5 = n;
        float f = 1.0f;
        boolean bl3 = bl2;
        boolean bl4 = bl;
        double d3 = d2;
        IRenderer3D.drawBox(class_23382, d3, bl4, bl3, f, n5, n4);
    }

    public void end();

    default public void drawLine(double d2, double d3, double d4, double d5, double d6, double d7, float f, int n) {
        IRenderer3D iRenderer3D;
        int n2 = n;
        IRenderer3D iRenderer3D2 = iRenderer3D = this;
        int n3 = n2;
        IRenderer3D.drawLine(d2, d3, d4, d5, d6, d7, f, n3, n3);
    }

    default public void drawLine(double d2, double d3, double d4, double d5, double d6, double d7, int n) {
        IRenderer3D iRenderer3D;
        int n2 = n;
        IRenderer3D iRenderer3D2 = iRenderer3D = this;
        IRenderer3D.drawLine(d2, d3, d4, d5, d6, d7, 1.0f, n2);
    }

    default public void drawPlane(double d2, double d3, double d4, double d5, double d6, class_2350 class_23502, boolean bl, boolean bl2, int n) {
        IRenderer3D iRenderer3D;
        int n2 = n;
        IRenderer3D iRenderer3D2 = iRenderer3D = this;
        int n3 = n2;
        int n4 = ColorUtils.transparency(n3, 1.0f);
        int n5 = n3;
        boolean bl3 = bl2;
        boolean bl4 = bl;
        IRenderer3D.drawPlane(d2, d3, d4, d5, d6, class_23502, bl4, bl3, n5, n4);
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }
}

