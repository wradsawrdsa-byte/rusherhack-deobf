/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.pipeline.RenderPipeline
 *  net.minecraft.class_1041
 *  net.minecraft.class_12075
 *  net.minecraft.class_12245
 *  net.minecraft.class_12246
 *  net.minecraft.class_12247
 *  net.minecraft.class_12247$class_12248
 *  net.minecraft.class_1921
 *  net.minecraft.class_2338
 *  net.minecraft.class_241
 *  net.minecraft.class_243
 *  net.minecraft.class_265
 *  net.minecraft.class_310
 *  net.minecraft.class_4184
 *  net.minecraft.class_4587
 *  net.minecraft.class_4587$class_4665
 *  net.minecraft.class_4588
 *  net.minecraft.class_4597$class_4598
 *  net.minecraft.class_4604
 *  net.minecraft.class_757
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fc
 *  org.joml.Quaternionf
 *  org.joml.Vector3f
 *  org.joml.Vector4f
 */
package org.rusherhack.client.impl.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.class_1041;
import net.minecraft.class_12075;
import net.minecraft.class_12245;
import net.minecraft.class_12246;
import net.minecraft.class_12247;
import net.minecraft.class_1921;
import net.minecraft.class_2338;
import net.minecraft.class_241;
import net.minecraft.class_243;
import net.minecraft.class_265;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_4604;
import net.minecraft.class_757;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.impl.render.PipelineManager;
import org.rusherhack.client.impl.render.Ο;
import org.rusherhack.client.impl.ż_0;
import org.rusherhack.core.command.CommandUtils;

public final class ϋ
implements IRenderer3D {
    private boolean m;
    private static final class_1921 E;
    private class_4587 ϩ;
    private boolean ӭ;
    public Matrix4f Ǳ;
    private static final class_1921 Ϗ;
    public static final class_1921 ж;
    private static final class_1921 ΰ;
    public Matrix4f Ѡ;
    private static final class_1921 ԓ;
    private Matrix4f ɪ;
    public static final ϋ Ӑ;
    private class_4597.class_4598 ļ;
    private final class_12075 Љ;
    public static final class_1921 Ɂ;
    private class_4604 ϥ;

    private class_1921 Ǟ() {
        if (this.m) {
            return ԓ;
        }
        return Ϗ;
    }

    public ϋ() {
        ϋ ϋ2 = this;
        ϋ ϋ3 = this;
        Object var7_1 = null;
        ϋ3.ϩ = var7_1;
        Object var8_2 = null;
        ϋ3.ļ = var8_2;
        ϋ ϋ4 = this;
        ϋ3.Љ = new class_12075();
        int n = 2 & 5;
        ϋ2.ӭ = n;
        int n2 = 3 ^ 3;
        ϋ2.m = n2;
    }

    private /* synthetic */ void lambda$drawShape$0(class_4588 class_45882, class_4587.class_4665 class_46652, int n, double d2, double d3, double d4, double d5, double d6, double d7) {
        int n2 = n;
        ϋ ϋ2 = this;
        float f = (float)(d5 - d2);
        float f2 = (float)(d6 - d3);
        float f3 = (float)(d7 - d4);
        ϋ ϋ3 = ϋ2;
        int n3 = n2;
        double d8 = f3;
        double d9 = f2;
        double d10 = f;
        double d11 = (float)d4;
        double d12 = (float)d3;
        double d13 = (float)d2;
        class_4587.class_4665 class_46653 = class_46652;
        ϋ.ǌ(class_45882, class_46653, d13, d12, d11, d10, d9, d8, n3);
    }

    private /* synthetic */ void lambda$drawShape$1(class_4588 class_45882, class_4587.class_4665 class_46652, int n, float f, double d2, double d3, double d4, double d5, double d6, double d7) {
        ϋ ϋ2;
        float f2 = f;
        ϋ ϋ3 = ϋ2 = this;
        float f3 = f2;
        int n2 = n;
        float f4 = (float)d7;
        float f5 = (float)d6;
        float f6 = (float)d5;
        float f7 = (float)d4;
        float f8 = (float)d3;
        float f9 = (float)d2;
        class_4587.class_4665 class_46653 = class_46652;
        ϋ.ǜ(class_45882, class_46653, f9, f8, f7, f6, f5, f4, n2, f3);
    }

    @Override
    public void setDepthTest(boolean bl) {
        boolean bl2;
        boolean bl3 = bl;
        ϋ ϋ2 = this;
        ϋ2.m = bl2 = bl3;
    }

    public class_4604 Ǌ() {
        return this.ϥ;
    }

    public void ҿ(class_4184 class_41842, Matrix4f matrix4f, Matrix4f matrix4f2, Matrix4f matrix4f3, class_4604 object) {
        Matrix4f matrix4f4;
        Matrix4f matrix4f5;
        Matrix4f matrix4f6;
        ϋ ϋ2 = ϋ3;
        ϋ ϋ3 = object;
        Object object2 = object = ϋ2;
        Object object3 = object;
        ϋ ϋ4 = ϋ3;
        ((ϋ)object3).ϥ = ϋ4;
        ((ϋ)object3).Ѡ = matrix4f6 = matrix4f2;
        ((ϋ)object2).ɪ = matrix4f5 = matrix4f3;
        ((ϋ)object2).Ǳ = matrix4f4 = matrix4f;
    }

    private class_1921 Ų() {
        if (this.m) {
            return ж;
        }
        return Ɂ;
    }

    @Override
    public void drawLine(double d2, double d3, double d4, double d5, double d6, double d7, float f, int n, int n2) {
        ϋ ϋ2;
        ϋ ϋ3 = ϋ2 = ϋ7;
        ϋ ϋ4 = ϋ2;
        class_4597.class_4598 class_45982 = ϋ3.ļ;
        ϋ ϋ5 = ϋ3;
        ϋ ϋ6 = ϋ4;
        class_4588 class_45882 = class_4597.class_4598.method_73477((class_1921)ϋ.Ų());
        class_4587 class_45872 = ϋ4.ϩ;
        ϋ ϋ7 = class_4587.method_23760();
        double d8 = d2;
        float f2 = (float)(ϋ2.Љ.field_63078 - class_243.method_10216());
        double d9 = d3;
        float f3 = (float)(ϋ2.Љ.field_63078 - class_243.method_10214());
        double d10 = d4;
        float f4 = (float)(ϋ2.Љ.field_63078 - class_243.method_10215());
        double d11 = d5;
        float f5 = (float)(ϋ2.Љ.field_63078 - class_243.method_10216());
        double d12 = d6;
        float f6 = (float)(ϋ2.Љ.field_63078 - class_243.method_10214());
        double d13 = d7;
        float f7 = (float)(ϋ2.Љ.field_63078 - class_243.method_10215());
        float f8 = f;
        int n3 = n2;
        float f9 = f7;
        float f10 = f6;
        float f11 = f5;
        int n4 = n;
        float f12 = f4;
        float f13 = f3;
        float f14 = f2;
        ϋ ϋ8 = ϋ7;
        ϋ.ɲ(class_45882, (class_4587.class_4665)ϋ8, f14, f13, f12, n4, f11, f10, f9, n3, f8);
    }

    private void ɲ(class_4588 class_45882, class_4587.class_4665 object, float f, float f2, float f3, int n, float f4, float f5, float f6, int n2, float f7) {
        ϋ ϋ2 = ϋ3;
        ϋ ϋ3 = object;
        object = ϋ2;
        Vector3f vector3f = new Vector3f(f4 - f, f5 - f2, f6 - f3);
        Vector3f vector3f2 = Vector3f.normalize();
        class_4588 class_45883 = class_45882;
        float f8 = f3;
        float f9 = f2;
        float f10 = f;
        class_4588 class_45884 = class_4588.method_56824((class_4587.class_4665)((class_4587.class_4665)ϋ3), (float)f10, (float)f9, (float)f8);
        class_4588 class_45885 = class_4588.method_39415((int)n);
        Vector3f vector3f3 = vector3f2;
        class_4588 class_45886 = class_4588.method_61959((class_4587.class_4665)((class_4587.class_4665)ϋ3), (Vector3f)vector3f3);
        class_4588 class_45887 = class_4588.method_75298((float)f7);
        class_4588 class_45888 = class_45882;
        float f11 = f6;
        float f12 = f5;
        float f13 = f4;
        class_4588 class_45889 = class_4588.method_56824((class_4587.class_4665)((class_4587.class_4665)ϋ3), (float)f13, (float)f12, (float)f11);
        class_4588 class_458810 = class_4588.method_39415((int)n2);
        Vector3f vector3f4 = vector3f2;
        class_4588.method_61959((class_4587.class_4665)((class_4587.class_4665)ϋ3), (Vector3f)vector3f4);
        class_4588.method_75298((float)f7);
    }

    static {
        Ӑ = new ϋ();
        String string = CommandUtils.$("S8R%D?I,B&~!H#D>~~E");
        class_12247.class_12248 class_122482 = class_12247.method_75927((RenderPipeline)PipelineManager.ɝ);
        class_12247.class_12248 class_122483 = class_12247.class_12248.method_75930((class_12245)class_12245.field_63976);
        class_12247 class_122472 = class_12247.class_12248.method_75938();
        ж = class_1921.method_75940((String)((String)class_12247.class_12248.method_75931((class_12246)class_12246.field_63980)), (class_12247)class_122472);
        String string2 = ż_0.ġ("u t=b'o4d>X9n;b&Xfc\ni:X1b%s=X!b&s");
        class_12247.class_12248 class_122484 = class_12247.method_75927((RenderPipeline)PipelineManager.В);
        class_12247 class_122473 = class_12247.class_12248.method_75938();
        Ɂ = class_1921.method_75940((String)((String)class_12247.class_12248.method_75931((class_12246)class_12246.field_63980)), (class_12247)class_122473);
        String string3 = CommandUtils.$("S8R%D?I,B&~)D/T*~+H!M(EC\"Y");
        class_12247.class_12248 class_122485 = class_12247.method_75927((RenderPipeline)PipelineManager.մ);
        class_12247.class_12248 class_122486 = class_12247.class_12248.method_75937();
        class_12247 class_122474 = class_12247.class_12248.method_75938();
        ΰ = class_1921.method_75940((String)((String)class_12247.class_12248.method_75930((class_12245)class_12245.field_63976)), (class_12247)class_122474);
        String string4 = ż_0.ġ("u t=b'o4d>X1b7r2X3n9k0c\ne:\ni:X1b%s=X!b&s");
        class_12247.class_12248 class_122487 = class_12247.method_75927((RenderPipeline)PipelineManager.ɱ);
        class_12247.class_12248 class_122488 = class_12247.class_12248.method_75937();
        class_12247 class_122475 = class_12247.class_12248.method_75938();
        E = class_1921.method_75940((String)((String)class_12247.class_12248.method_75930((class_12245)class_12245.field_63976)), (class_12247)class_122475);
        String string5 = CommandUtils.$("?T>I(S%@.JE(C8FP8@)R");
        class_12247.class_12248 class_122489 = class_12247.method_75927((RenderPipeline)PipelineManager.ν);
        class_12247 class_122476 = class_12247.class_12248.method_75938();
        ԓ = class_1921.method_75940((String)((String)class_12247.class_12248.method_75937()), (class_12247)class_122476);
        String string6 = ż_0.ġ("'r&o0u=f6l\nc0e `\nv f1t\ni:X1b%s=X!b&s");
        class_12247.class_12248 class_1224810 = class_12247.method_75927((RenderPipeline)PipelineManager.ӯ);
        class_12247 class_122477 = class_12247.class_12248.method_75938();
        Ϗ = class_1921.method_75940((String)((String)class_12247.class_12248.method_75937()), (class_12247)class_122477);
    }

    private void ȡ(class_4588 class_45882, class_4587.class_4665 class_46652, double d2, double d3, double d4, int n, double d5, double d6, double d7, int n2, double d8, double d9, double d10, int n3, double d11, double d12, double d13, int n4) {
        ϋ ϋ2;
        int n5 = n4;
        ϋ ϋ3 = ϋ2 = this;
        int n6 = n5;
        float f = (float)d13;
        float f2 = (float)d12;
        float f3 = (float)d11;
        int n7 = n3;
        float f4 = (float)d10;
        float f5 = (float)d9;
        float f6 = (float)d8;
        int n8 = n2;
        float f7 = (float)d7;
        float f8 = (float)d6;
        float f9 = (float)d5;
        int n9 = n;
        float f10 = (float)d4;
        float f11 = (float)d3;
        float f12 = (float)d2;
        class_4587.class_4665 class_46653 = class_46652;
        ϋ.C(class_45882, class_46653, f12, f11, f10, n9, f9, f8, f7, n8, f6, f5, f4, n7, f3, f2, f, n6);
    }

    @Override
    public void drawBox(class_2338 class_23382, double d2, boolean bl, boolean bl2, float f, int n, int n2) {
        ϋ ϋ2;
        int n3 = n2;
        ϋ ϋ3 = ϋ2 = this;
        class_2338 class_23383 = class_23382;
        class_2338 class_23384 = class_23383;
        class_2338 class_23385 = class_23383;
        class_2338 class_23386 = class_23383;
        double d3 = class_2338.method_10263();
        double d4 = class_2338.method_10264();
        double d5 = class_2338.method_10260();
        double d6 = 1.0;
        double d7 = 1.0;
        double d8 = 1.0;
        ϋ.drawBox(d3 -= d2, d4 -= d2, d5 -= d2, d6 += d2 * 2.0, d7 += d2 * 2.0, d8 += d2 * 2.0, bl, bl2, f, n, n3);
    }

    @Override
    public void begin(class_4587 class_45872, class_4597.class_4598 class_45982, class_12075 object) {
        boolean bl;
        Quaternionf quaternionf;
        class_243 class_2432;
        class_2338 class_23382;
        class_243 class_2433;
        class_4597.class_4598 class_45983;
        class_4587 class_45873;
        String[] stringArray = Ο.Ȝ();
        ϋ ϋ2 = ϋ3;
        ϋ ϋ3 = object;
        object = ϋ2;
        if (((ϋ)object).ӭ) {
            throw new IllegalStateException(CommandUtils.$("\fM?D,E4/T$M)H#F"));
        }
        Object object2 = object;
        Object object3 = object;
        int n = 2 ^ 3;
        ((ϋ)object).ӭ = n;
        ((ϋ)object3).ϩ = class_45873 = class_45872;
        ((ϋ)object2).ļ = class_45983 = class_45982;
        ((ϋ)object3).Љ.field_63078 = class_2433 = ((class_12075)ϋ3).field_63078;
        ((ϋ)object2).Љ.field_63077 = class_23382 = ((class_12075)ϋ3).field_63077;
        ((ϋ)object2).Љ.field_63080 = class_2432 = ((class_12075)ϋ3).field_63080;
        ((ϋ)object2).Љ.field_63081 = quaternionf = ((class_12075)ϋ3).field_63081;
        ((ϋ)object2).Љ.field_63079 = bl = ((class_12075)ϋ3).field_63079;
    }

    @Override
    public class_241 projectToScreen(class_243 object) {
        class_241 class_2412;
        Vector3f vector3f;
        ϋ ϋ2 = ϋ3;
        ϋ ϋ3 = object;
        object = ϋ2;
        String[] stringArray = Ο.Ȝ();
        class_757 class_7572 = Globals.mc.field_1773;
        class_243 class_2432 = class_757.method_72912().field_63082.field_63078;
        class_310 class_3102 = Globals.mc;
        class_1041 class_10412 = class_310.method_22683();
        int[] nArray = new int[4];
        nArray[2 & 5] = 3 >> 2;
        nArray[2 ^ 3] = 2 & 5;
        int[] nArray2 = nArray;
        2[class_10412] = class_1041.method_4489();
        3[class_10412] = class_1041.method_4506();
        int[] nArray3 = nArray;
        ϋ ϋ4 = ϋ3;
        double d2 = ((class_243)ϋ4).field_1352 - class_2432.field_1352;
        double d3 = ((class_243)ϋ4).field_1351 - class_2432.field_1351;
        double d4 = ((class_243)ϋ4).field_1350 - class_2432.field_1350;
        int[] nArray4 = nArray;
        Vector4f vector4f = new Vector4f((float)d2, (float)d3, (float)d4, 1.0f);
        ϋ3 = Vector4f.mul((Matrix4fc)((Matrix4fc)((ϋ)object).Ǳ));
        Matrix4f matrix4f = ((ϋ)object).Ѡ;
        ϋ ϋ5 = ϋ3;
        int[] nArray5 = nArray3;
        Vector3f vector3f2 = new Vector3f();
        ϋ3 = Matrix4f.project((float)((Vector4f)ϋ5).x, (float)((Vector4f)ϋ5).y, (float)((Vector4f)ϋ3).z, (int[])nArray3, (Vector3f)vector3f2);
        if (Math.abs(vector3f.z) > 1.0f) {
            return null;
        }
        class_241 class_2413 = class_2412;
        class_241 class_2414 = class_2412;
        float f = ((Vector3f)ϋ3).x;
        class_10412((float)class_1041.method_4506() - ((Vector3f)ϋ3).y, (float)(class_10412 / (float)class_1041.method_4495()));
        return class_10412 / (float)class_1041.method_4495();
    }

    private void ǜ(class_4588 class_45882, class_4587.class_4665 object, float f, float f2, float f3, float f4, float f5, float f6, int n, float f7) {
        ϋ ϋ2 = ϋ3;
        ϋ ϋ3 = object;
        object = ϋ2;
        Vector3f vector3f = new Vector3f(f4 - f, f5 - f2, f6 - f3);
        Vector3f vector3f2 = Vector3f.normalize();
        class_4588 class_45883 = class_45882;
        float f8 = f3;
        float f9 = f2;
        float f10 = f;
        class_4588 class_45884 = class_4588.method_56824((class_4587.class_4665)((class_4587.class_4665)ϋ3), (float)f10, (float)f9, (float)f8);
        class_4588 class_45885 = class_4588.method_39415((int)n);
        Vector3f vector3f3 = vector3f2;
        class_4588 class_45886 = class_4588.method_61959((class_4587.class_4665)((class_4587.class_4665)ϋ3), (Vector3f)vector3f3);
        class_4588 class_45887 = class_4588.method_75298((float)f7);
        class_4588 class_45888 = class_45882;
        float f11 = f6;
        float f12 = f5;
        float f13 = f4;
        class_4588 class_45889 = class_4588.method_56824((class_4587.class_4665)((class_4587.class_4665)ϋ3), (float)f13, (float)f12, (float)f11);
        class_4588 class_458810 = class_4588.method_39415((int)n);
        Vector3f vector3f4 = vector3f2;
        class_4588.method_61959((class_4587.class_4665)((class_4587.class_4665)ϋ3), (Vector3f)vector3f4);
        class_4588.method_75298((float)f7);
    }

    private class_1921 Ԓ() {
        if (this.m) {
            return ΰ;
        }
        return E;
    }

    @Override
    public void end() {
        String[] stringArray = Ο.Ȝ();
        if (!this.ӭ) {
            throw new IllegalStateException(ż_0.ġ("h!'7r<k1n;`"));
        }
        ϋ ϋ2 = this;
        ϋ ϋ3 = this;
        class_4597.class_4598 class_45982 = ϋ3.ļ;
        class_4597.class_4598.method_22993();
        class_4597.class_4598 class_45983 = class_45982;
        ((ϋ)(3 >> 2)).ӭ = class_45983;
        ϋ ϋ4 = ϋ3;
        ((ϋ)null).ϩ = ϋ4;
        ϋ ϋ5 = this;
        ((ϋ)null).ļ = ϋ5;
        ϋ ϋ6 = ϋ5;
        ((ϋ)(2 & 5)).m = ϋ6;
    }

    @Override
    public void drawQuad(double d2, double d3, double d4, int n, double d5, double d6, double d7, int n2, double d8, double d9, double d10, int n3, double d11, double d12, double d13, int n4) {
        ϋ ϋ7;
        ϋ ϋ2;
        ϋ ϋ4 = ϋ2 = ϋ7;
        ϋ4 = ϋ2;
        class_4597.class_4598 class_45982 = ϋ3.ļ;
        ϋ ϋ6 = ϋ3;
        ϋ6 = ϋ4;
        class_4588 class_45882 = class_4597.class_4598.method_73477((class_1921)ϋ.Ǟ());
        class_4587 class_45872 = ϋ4.ϩ;
        ϋ7 = class_4587.method_23760();
        class_4588 class_45883 = class_45882;
        ϋ ϋ8 = ϋ7;
        double d14 = d2;
        reference v9 = ϋ2.Љ.field_63078 - class_243.method_10216();
        double d15 = d3;
        reference v11 = ϋ2.Љ.field_63078 - class_243.method_10214();
        double d16 = d4;
        reference v13 = ϋ2.Љ.field_63078 - class_243.method_10215();
        int n5 = n;
        double d17 = d5;
        reference v16 = ϋ2.Љ.field_63078 - class_243.method_10216();
        double d18 = d6;
        int n6 = n4;
        reference var39_20 = ϋ2.Љ.field_63078 - class_243.method_10215();
        double d19 = d13;
        reference var43_22 = ϋ2.Љ.field_63078 - class_243.method_10214();
        double d20 = d12;
        reference var46_24 = ϋ2.Љ.field_63078 - class_243.method_10216();
        double d21 = d11;
        int n7 = n3;
        reference var51_27 = ϋ2.Љ.field_63078 - class_243.method_10215();
        double d22 = d10;
        reference var55_29 = ϋ2.Љ.field_63078 - class_243.method_10214();
        double d23 = d9;
        reference var58_31 = ϋ2.Љ.field_63078 - class_243.method_10216();
        double d24 = d8;
        int n8 = n2;
        reference var64_34 = ϋ2.Љ.field_63078 - class_243.method_10215();
        double d25 = d7;
        ϋ.ȡ(ϋ2.Љ.field_63078 - class_243.method_10214(), (class_4587.class_4665)d25, (double)var64_34, n8, d24, (int)var58_31, d23, (double)var55_29, d22, (int)var51_27, n7, d21, (double)var46_24, (int)d20, (double)var43_22, d19, (double)var39_20, n6);
    }

    /*
     * Exception decompiling
     */
    @Override
    public void drawShape(class_265 var1, double var2, double var4, double var6, boolean var8, boolean var9, float var10, int var11, int var12) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl129 : RETURN - null : trying to set 12 previously set to 15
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

    private void C(class_4588 class_45882, class_4587.class_4665 object, float f, float f2, float f3, int n, float f4, float f5, float f6, int n2, float f7, float f8, float f9, int n3, float f10, float f11, float f12, int n4) {
        ϋ ϋ2 = ϋ3;
        ϋ ϋ3 = object;
        object = ϋ2;
        class_4588 class_45883 = class_45882;
        float f13 = f3;
        float f14 = f2;
        float f15 = f;
        class_4588 class_45884 = class_4588.method_56824((class_4587.class_4665)((class_4587.class_4665)ϋ3), (float)f15, (float)f14, (float)f13);
        class_4588 class_45885 = class_4588.method_39415((int)n);
        class_4588 class_45886 = class_45882;
        float f16 = f6;
        float f17 = f5;
        float f18 = f4;
        class_4588 class_45887 = class_4588.method_56824((class_4587.class_4665)((class_4587.class_4665)ϋ3), (float)f18, (float)f17, (float)f16);
        class_4588 class_45888 = class_4588.method_39415((int)n2);
        class_4588 class_45889 = class_45882;
        float f19 = f9;
        float f20 = f8;
        float f21 = f7;
        class_4588 class_458810 = class_4588.method_56824((class_4587.class_4665)((class_4587.class_4665)ϋ3), (float)f21, (float)f20, (float)f19);
        class_4588.method_39415((int)n3);
        float f22 = f12;
        float f23 = f11;
        float f24 = f10;
        class_4588.method_56824((class_4587.class_4665)((class_4587.class_4665)ϋ3), (float)f24, (float)f23, (float)f22);
        class_4588.method_39415((int)n4);
    }

    private void ǌ(class_4588 class_45882, class_4587.class_4665 class_46652, double d2, double d3, double d4, double d5, double d6, double d7, int n) {
        int n2 = n;
        ϋ ϋ2 = this;
        float f = (float)d2;
        float f2 = (float)d3;
        float f3 = (float)d4;
        float f4 = (float)((double)f + d5);
        float f5 = (float)((double)f2 + d6);
        float f6 = (float)((double)f3 + d7);
        ϋ ϋ3 = ϋ2;
        ϋ ϋ4 = ϋ3;
        class_4587.class_4665 class_46653 = class_46652;
        class_4588 class_45883 = class_45882;
        ϋ ϋ5 = ϋ3;
        class_4588 class_45884 = class_45882;
        class_4587.class_4665 class_46654 = class_46652;
        class_4588 class_45885 = class_45884;
        int n3 = n2;
        float f7 = f6;
        float f8 = f2;
        float f9 = f4;
        int n4 = n2;
        float f10 = f6;
        float f11 = f5;
        float f12 = f4;
        int n5 = n2;
        float f13 = f3;
        float f14 = f5;
        float f15 = f4;
        int n6 = n2;
        float f16 = f3;
        float f17 = f2;
        float f18 = f4;
        class_4587.class_4665 class_46655 = class_46652;
        ϋ.C(class_45882, class_46655, f18, f17, f16, n6, f15, f14, f13, n5, f12, f11, f10, n4, f9, f8, f7, n3);
        int n7 = n2;
        float f19 = f3;
        float f20 = f5;
        float f21 = f;
        int n8 = n2;
        float f22 = f6;
        float f23 = f5;
        float f24 = f;
        int n9 = n2;
        float f25 = f6;
        float f26 = f2;
        float f27 = f;
        int n10 = n2;
        float f28 = f3;
        float f29 = f2;
        float f30 = f;
        ϋ ϋ6 = ϋ2;
        ϋ.C((class_4588)class_46652, (class_4587.class_4665)ϋ6, f30, f29, f28, n10, f27, f26, f25, n9, f24, f23, f22, n8, f21, f20, f19, n7);
        int n11 = n2;
        float f31 = f3;
        float f32 = f2;
        float f33 = f4;
        int n12 = n2;
        float f34 = f3;
        float f35 = f5;
        float f36 = f4;
        int n13 = n2;
        float f37 = f3;
        float f38 = f5;
        float f39 = f;
        int n14 = n2;
        float f40 = f3;
        float f41 = f2;
        float f42 = f;
        class_4588 class_45886 = class_45882;
        ϋ.C((class_4588)ϋ6, (class_4587.class_4665)class_45886, f42, f41, f40, n14, f39, f38, f37, n13, f36, f35, f34, n12, f33, f32, f31, n11);
        int n15 = n2;
        float f43 = f6;
        float f44 = f2;
        float f45 = f;
        int n16 = n2;
        float f46 = f6;
        float f47 = f5;
        float f48 = f;
        int n17 = n2;
        float f49 = f6;
        float f50 = f5;
        float f51 = f4;
        int n18 = n2;
        float f52 = f6;
        float f53 = f2;
        float f54 = f4;
        class_4587.class_4665 class_46656 = class_46652;
        ϋ.C(class_45882, class_46656, f54, f53, f52, n18, f51, f50, f49, n17, f48, f47, f46, n16, f45, f44, f43, n15);
        int n19 = n2;
        float f55 = f3;
        float f56 = f5;
        float f57 = f4;
        int n20 = n2;
        float f58 = f6;
        float f59 = f5;
        float f60 = f4;
        int n21 = n2;
        float f61 = f6;
        float f62 = f5;
        float f63 = f;
        int n22 = n2;
        float f64 = f3;
        float f65 = f5;
        float f66 = f;
        ϋ ϋ7 = ϋ2;
        ϋ.C((class_4588)class_46656, (class_4587.class_4665)ϋ7, f66, f65, f64, n22, f63, f62, f61, n21, f60, f59, f58, n20, f57, f56, f55, n19);
        int n23 = n2;
        float f67 = f6;
        float f68 = f2;
        float f69 = f;
        int n24 = n2;
        float f70 = f6;
        float f71 = f2;
        float f72 = f4;
        int n25 = n2;
        float f73 = f3;
        float f74 = f2;
        float f75 = f4;
        int n26 = n2;
        float f76 = f3;
        float f77 = f2;
        float f78 = f;
        class_4588 class_45887 = class_45884;
        ϋ.C((class_4588)ϋ2, (class_4587.class_4665)class_45887, f78, f77, f76, n26, f75, f74, f73, n25, f72, f71, f70, n24, f69, f68, f67, n23);
    }

    /*
     * Exception decompiling
     */
    @Override
    public void drawBox(double var1, double var3, double var5, double var7, double var9, double var11, boolean var13, boolean var14, float var15, int var16, int var17) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl161 : RETURN - null : trying to set 8 previously set to 11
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

    private void ҥ(class_4588 class_45882, class_4587.class_4665 class_46652, double d2, double d3, double d4, double d5, double d6, double d7, float f, int n) {
        ϋ ϋ2;
        int n2 = n;
        ϋ ϋ3 = ϋ2 = this;
        ϋ ϋ4 = ϋ3;
        class_4587.class_4665 class_46653 = class_46652;
        class_4588 class_45883 = class_45882;
        ϋ ϋ5 = ϋ3;
        class_4588 class_45884 = class_45882;
        class_4588 class_45885 = class_45884;
        ϋ ϋ6 = ϋ2;
        class_4587.class_4665 class_46654 = class_46652;
        class_4588 class_45886 = class_45884;
        class_4587.class_4665 class_46655 = class_46652;
        class_4587.class_4665 class_46656 = class_46655;
        class_4588 class_45887 = class_45882;
        ϋ ϋ7 = ϋ2;
        class_4587.class_4665 class_46657 = class_46655;
        float f2 = f;
        int n3 = n2;
        float f3 = (float)d4;
        float f4 = (float)d3;
        float f5 = (float)(d2 + d5);
        float f6 = (float)d4;
        float f7 = (float)d3;
        float f8 = (float)d2;
        class_4587.class_4665 class_46658 = class_46652;
        ϋ.ǜ(class_45882, class_46658, f8, f7, f6, f5, f4, f3, n3, f2);
        float f9 = f;
        int n4 = n2;
        float f10 = (float)(d4 + d7);
        float f11 = (float)d3;
        float f12 = (float)(d2 + d5);
        float f13 = (float)d4;
        float f14 = (float)d3;
        float f15 = (float)(d2 + d5);
        ϋ ϋ8 = ϋ2;
        ϋ.ǜ((class_4588)class_46658, (class_4587.class_4665)ϋ8, f15, f14, f13, f12, f11, f10, n4, f9);
        float f16 = f;
        int n5 = n2;
        float f17 = (float)(d4 + d7);
        float f18 = (float)d3;
        float f19 = (float)d2;
        float f20 = (float)(d4 + d7);
        float f21 = (float)d3;
        float f22 = (float)(d2 + d5);
        class_4588 class_45888 = class_45882;
        ϋ.ǜ((class_4588)ϋ2, (class_4587.class_4665)class_45888, f22, f21, f20, f19, f18, f17, n5, f16);
        float f23 = f;
        int n6 = n2;
        float f24 = (float)d4;
        float f25 = (float)d3;
        float f26 = (float)d2;
        float f27 = (float)(d4 + d7);
        float f28 = (float)d3;
        float f29 = (float)d2;
        class_4587.class_4665 class_46659 = class_46652;
        ϋ.ǜ(class_45888, class_46659, f29, f28, f27, f26, f25, f24, n6, f23);
        float f30 = f;
        int n7 = n2;
        float f31 = (float)d4;
        float f32 = (float)(d3 + d6);
        float f33 = (float)(d2 + d5);
        float f34 = (float)d4;
        float f35 = (float)(d3 + d6);
        float f36 = (float)d2;
        ϋ ϋ9 = ϋ2;
        ϋ.ǜ((class_4588)class_46652, (class_4587.class_4665)ϋ9, f36, f35, f34, f33, f32, f31, n7, f30);
        float f37 = f;
        int n8 = n2;
        float f38 = (float)(d4 + d7);
        float f39 = (float)(d3 + d6);
        float f40 = (float)(d2 + d5);
        float f41 = (float)d4;
        float f42 = (float)(d3 + d6);
        float f43 = (float)(d2 + d5);
        class_4588 class_45889 = class_45882;
        ϋ.ǜ((class_4588)ϋ9, (class_4587.class_4665)class_45889, f43, f42, f41, f40, f39, f38, n8, f37);
        float f44 = f;
        int n9 = n2;
        float f45 = (float)(d4 + d7);
        float f46 = (float)(d3 + d6);
        float f47 = (float)d2;
        float f48 = (float)(d4 + d7);
        float f49 = (float)(d3 + d6);
        float f50 = (float)(d2 + d5);
        class_4587.class_4665 class_466510 = class_46652;
        ϋ.ǜ(class_45882, class_466510, f50, f49, f48, f47, f46, f45, n9, f44);
        float f51 = f;
        int n10 = n2;
        float f52 = (float)d4;
        float f53 = (float)(d3 + d6);
        float f54 = (float)d2;
        float f55 = (float)(d4 + d7);
        float f56 = (float)(d3 + d6);
        float f57 = (float)d2;
        ϋ ϋ10 = ϋ2;
        ϋ.ǜ((class_4588)class_466510, (class_4587.class_4665)ϋ10, f57, f56, f55, f54, f53, f52, n10, f51);
        float f58 = f;
        int n11 = n2;
        float f59 = (float)d4;
        float f60 = (float)(d3 + d6);
        float f61 = (float)d2;
        float f62 = (float)d4;
        float f63 = (float)d3;
        float f64 = (float)d2;
        class_4588 class_458810 = class_45882;
        ϋ.ǜ((class_4588)ϋ2, (class_4587.class_4665)class_458810, f64, f63, f62, f61, f60, f59, n11, f58);
        float f65 = f;
        int n12 = n2;
        float f66 = (float)d4;
        float f67 = (float)(d3 + d6);
        float f68 = (float)(d2 + d5);
        float f69 = (float)d4;
        float f70 = (float)d3;
        float f71 = (float)(d2 + d5);
        class_4587.class_4665 class_466511 = class_46652;
        ϋ.ǜ(class_458810, class_466511, f71, f70, f69, f68, f67, f66, n12, f65);
        float f72 = f;
        int n13 = n2;
        float f73 = (float)(d4 + d7);
        float f74 = (float)(d3 + d6);
        float f75 = (float)(d2 + d5);
        float f76 = (float)(d4 + d7);
        float f77 = (float)d3;
        float f78 = (float)(d2 + d5);
        ϋ ϋ11 = ϋ2;
        ϋ.ǜ((class_4588)class_46652, (class_4587.class_4665)ϋ11, f78, f77, f76, f75, f74, f73, n13, f72);
        float f79 = f;
        int n14 = n2;
        float f80 = (float)(d4 + d7);
        float f81 = (float)(d3 + d6);
        float f82 = (float)d2;
        float f83 = (float)(d4 + d7);
        float f84 = (float)d3;
        float f85 = (float)d2;
        class_4588 class_458811 = class_45882;
        ϋ.ǜ((class_4588)ϋ11, (class_4587.class_4665)class_458811, f85, f84, f83, f82, f81, f80, n14, f79);
    }

    @Override
    public boolean isBuilding() {
        return this.ӭ;
    }

    private static IllegalStateException a(IllegalStateException illegalStateException) {
        return illegalStateException;
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c2;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c2 = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c2 = (char)(c2 | (char)(n3 & 0x3F));
                cArray[n++] = c2;
                continue;
            }
            if (i >= n2 - 2) continue;
            c2 = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c2 = (char)(c2 | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c2 = (char)(c2 | (char)(n3 & 0x3F));
            cArray[n++] = c2;
        }
        return new String(cArray, 0, n);
    }

    private static /* synthetic */ void lambda$wrap$0(ϋ ϋ2, class_4588 class_45882, class_4587.class_4665 class_46652, int n, double d2, double d3, double d4, double d5, double d6, double d7) {
        ϋ2.lambda$drawShape$0(class_45882, class_46652, n, d2, d3, d4, d5, d6, d7);
    }

    private static /* synthetic */ void lambda$wrap$1(ϋ ϋ2, class_4588 class_45882, class_4587.class_4665 class_46652, int n, float f, double d2, double d3, double d4, double d5, double d6, double d7) {
        ϋ2.lambda$drawShape$1(class_45882, class_46652, n, f, d2, d3, d4, d5, d6, d7);
    }
}

