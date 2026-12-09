/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.pipeline.RenderPipeline
 *  com.mojang.blaze3d.textures.GpuTextureView
 *  net.minecraft.client.renderer.texture.AbstractTexture
 *  net.minecraft.client.renderer.texture.MissingTextureAtlasSprite
 *  net.minecraft.client.renderer.texture.TextureManager
 *  net.minecraft.client.renderer.RenderPipelines
 *  net.minecraft.class_11767$class_12238
 *  net.minecraft.client.renderer.rendertype.RenderTypes
 *  net.minecraft.client.renderer.rendertype.RenderType
 *  net.minecraft.network.chat.Style
 *  net.minecraft.resources.Identifier
 *  net.minecraft.client.Minecraft
 *  net.minecraft.class_327$class_6415
 *  com.mojang.blaze3d.vertex.VertexConsumer
 *  org.joml.Matrix4f
 */
package org.rusherhack.mixin.util;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.MissingTextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.gui.font.TextRenderable;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.Identifier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import com.mojang.blaze3d.vertex.VertexConsumer;
import org.joml.Matrix4f;
import org.rusherhack.mixin.util.field_03BC;

public final class MixinImpl
implements TextRenderable.class_12238 {
    private final float oeaCommand;
    private final Style Module_406737;
    private static final RenderType member_0446;
    private static final RenderType Rusherhack$55;
    private final float member_0416;
    private static final Identifier member_0395;
    private final float field_024A;
    private static final RenderType member_02A8;
    private static int C_0167;

    public RenderPipeline guiPipeline() {
        return RenderPipelines.GUI_TEXT;
    }

    public MixinImpl(float f, float f2, float f3, Style object) {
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

    public Style style() {
        return this.Module_406737;
    }

    static {
        member_0395 = MissingTextureAtlasSprite.getLocation();
        Rusherhack$55 = RenderTypes.text((Identifier)member_0395);
        MixinImpl.BooleanSetting$8(89);
        member_0446 = RenderTypes.textSeeThrough((Identifier)member_0395);
        member_02A8 = RenderTypes.textPolygonOffset((Identifier)member_0395);
    }

    public float right() {
        MixinImpl local_021F0032 = this;
        return local_021F0032.member_0416 + local_021F0032.field_024A;
    }

    public float bottom() {
        return this.oeaCommand + 9.0f;
    }

    public float top() {
        return this.oeaCommand;
    }

    public void render(Matrix4f matrix4f, VertexConsumer class_45882, int n, boolean bl) {
        boolean bl2 = bl;
        MixinImpl local_021F0032 = this;
    }

    public GpuTextureView textureView() {
        Minecraft class_3102 = Minecraft.getInstance();
        TextureManager AdultAndBabyModelPair = Minecraft.getTextureManager();
        AbstractTexture ItemModels = TextureManager.getTexture((Identifier)member_0395);
        return AbstractTexture.getTextureView();
    }

    public float left() {
        return this.member_0416;
    }

    public RenderType renderType(Font.class_6415 object) {
        MixinImpl local_021F0032 = local_021F0033;
        MixinImpl local_021F0033 = object;
        object = local_021F0032;
        int[] nArray = field_03BC.X;
        switch (local_021F0033[Font.class_6415.ordinal()]) {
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

