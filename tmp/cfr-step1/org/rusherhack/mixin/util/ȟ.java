/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.pipeline.RenderPipeline
 *  com.mojang.blaze3d.textures.GpuTextureView
 *  net.minecraft.class_1044
 *  net.minecraft.class_1047
 *  net.minecraft.class_1060
 *  net.minecraft.class_10799
 *  net.minecraft.class_11767$class_12238
 *  net.minecraft.class_12249
 *  net.minecraft.class_1921
 *  net.minecraft.class_2583
 *  net.minecraft.class_2960
 *  net.minecraft.class_310
 *  net.minecraft.class_327$class_6415
 *  net.minecraft.class_4588
 *  org.joml.Matrix4f
 */
package org.rusherhack.mixin.util;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.class_1044;
import net.minecraft.class_1047;
import net.minecraft.class_1060;
import net.minecraft.class_10799;
import net.minecraft.class_11767;
import net.minecraft.class_12249;
import net.minecraft.class_1921;
import net.minecraft.class_2583;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_4588;
import org.joml.Matrix4f;
import org.rusherhack.mixin.util.μ;

public final class ȟ
implements class_11767.class_12238 {
    private final float ĸ;
    private final class_2583 α;
    private static final class_1921 ц;
    private static final class_1921 ɍ;
    private final float Ж;
    private static final class_2960 Ε;
    private final float Ɋ;
    private static final class_1921 ʨ;
    private static int Ŧ;

    public RenderPipeline method_73400() {
        return class_10799.field_61741;
    }

    public ȟ(float f, float f2, float f3, class_2583 object) {
        ȟ ȟ2 = ȟ3;
        ȟ ȟ3 = object;
        object = ȟ2;
        int n = ȟ.Մ();
        Object object2 = object;
        Object object3 = object;
        object3.Ж = f;
        object3.ĸ = f2;
        object2.Ɋ = f3;
        object2.α = ȟ3;
        int n2 = n;
    }

    public class_2583 comp_3317() {
        return this.α;
    }

    static {
        Ε = class_1047.method_4539();
        ɍ = class_12249.method_76022((class_2960)Ε);
        ȟ.ȷ(89);
        ц = class_12249.method_76028((class_2960)Ε);
        ʨ = class_12249.method_76026((class_2960)Ε);
    }

    public float method_71831() {
        ȟ ȟ2 = this;
        return ȟ2.Ж + ȟ2.Ɋ;
    }

    public float method_71832() {
        return this.ĸ + 9.0f;
    }

    public float method_71830() {
        return this.ĸ;
    }

    public void method_73403(Matrix4f matrix4f, class_4588 class_45882, int n, boolean bl) {
        boolean bl2 = bl;
        ȟ ȟ2 = this;
    }

    public GpuTextureView comp_4629() {
        class_310 class_3102 = class_310.method_1551();
        class_1060 class_10602 = class_310.method_1531();
        class_1044 class_10443 = class_1060.method_4619((class_2960)Ε);
        return class_1044.method_71659();
    }

    public float method_71829() {
        return this.Ж;
    }

    public class_1921 method_73401(class_327.class_6415 object) {
        ȟ ȟ2 = ȟ3;
        ȟ ȟ3 = object;
        object = ȟ2;
        int[] nArray = μ.X;
        switch (ȟ3[class_327.class_6415.ordinal()]) {
            default: {
                throw new MatchException(null, null);
            }
            case 1: {
                return ɍ;
            }
            case 2: {
                return ц;
            }
            case 3: 
        }
        return ʨ;
    }

    public static void ȷ(int n) {
        Ŧ = n;
    }

    public static int Ԅ() {
        return Ŧ;
    }

    public static int Մ() {
        int n = ȟ.Ԅ();
        return 0;
    }
}

