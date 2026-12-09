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
import org.rusherhack.mixin.util.field_03BC;

public final class MixinImpl
implements class_11767.class_12238 {
    private final float oeaCommand;
    private final class_2583 Module_406737;
    private static final class_1921 member_0446;
    private static final class_1921 Rusherhack$55;
    private final float member_0416;
    private static final class_2960 member_0395;
    private final float field_024A;
    private static final class_1921 member_02A8;
    private static int C_0167;

    public RenderPipeline method_73400() {
        return class_10799.field_61741;
    }

    public MixinImpl(float f, float f2, float f3, class_2583 object) {
        MixinImpl local_021F0032 = local_021F0033;
        MixinImpl local_021F0033 = object;
        object = local_021F0032;
        int n = MixinImpl.member_0544();
        Object object2 = object;
        Object object3 = object;
        object3.member_0416 = f;
        object3.oeaCommand = f2;
        object2.field_024A = f3;
        object2.Module_406737 = local_021F0033;
        int n2 = n;
    }

    public class_2583 comp_3317() {
        return this.Module_406737;
    }

    static {
        member_0395 = class_1047.method_4539();
        Rusherhack$55 = class_12249.method_76022((class_2960)member_0395);
        MixinImpl.BooleanSetting$8(89);
        member_0446 = class_12249.method_76028((class_2960)member_0395);
        member_02A8 = class_12249.method_76026((class_2960)member_0395);
    }

    public float method_71831() {
        MixinImpl local_021F0032 = this;
        return local_021F0032.member_0416 + local_021F0032.field_024A;
    }

    public float method_71832() {
        return this.oeaCommand + 9.0f;
    }

    public float method_71830() {
        return this.oeaCommand;
    }

    public void method_73403(Matrix4f matrix4f, class_4588 class_45882, int n, boolean bl) {
        boolean bl2 = bl;
        MixinImpl local_021F0032 = this;
    }

    public GpuTextureView comp_4629() {
        class_310 class_3102 = class_310.method_1551();
        class_1060 class_10602 = class_310.method_1531();
        class_1044 class_10443 = class_1060.method_4619((class_2960)member_0395);
        return class_1044.method_71659();
    }

    public float method_71829() {
        return this.member_0416;
    }

    public class_1921 method_73401(class_327.class_6415 object) {
        MixinImpl local_021F0032 = local_021F0033;
        MixinImpl local_021F0033 = object;
        object = local_021F0032;
        int[] nArray = field_03BC.X;
        switch (local_021F0033[class_327.class_6415.ordinal()]) {
            default: {
                throw new MatchException(null, null);
            }
            case 1: {
                return Rusherhack$55;
            }
            case 2: {
                return member_0446;
            }
            case 3: 
        }
        return member_02A8;
    }

    public static void BooleanSetting$8(int n) {
        C_0167 = n;
    }

    public static int ArgImpl12() {
        return C_0167;
    }

    public static int member_0544() {
        int n = MixinImpl.ArgImpl12();
        return 0;
    }
}

