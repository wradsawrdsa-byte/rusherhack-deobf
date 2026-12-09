package org.rusherhack.client.impl.render;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140SizeCalculator;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.IndexType;
import com.mojang.blaze3d.vertex.VertexFormat.Mode;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;
import com.mojang.blaze3d.platform.Window;
import com.mojang.blaze3d.shaders.UniformType;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.CachedOrthoProjectionMatrixBuffer;
import net.minecraft.client.renderer.DynamicUniformStorage;
import net.minecraft.client.renderer.SubmitNodeStorage;
import net.minecraft.client.renderer.feature.BlockFeatureRenderer;
import net.minecraft.client.renderer.feature.CustomFeatureRenderer;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.feature.ItemFeatureRenderer;
import net.minecraft.client.renderer.feature.TextFeatureRenderer;
import net.minecraft.client.renderer.SubmitNodeCollection;
import net.minecraft.client.renderer.feature.ModelPartFeatureRenderer;
import net.minecraft.client.renderer.rendertype.OutputTarget;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.util.Util;
import net.minecraft.client.renderer.rendertype.RenderType;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import net.minecraft.resources.Identifier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderBuffers;
import net.minecraft.client.renderer.OutlineBufferSource;
import com.mojang.blaze3d.pipeline.TextureTarget;
import net.minecraft.client.renderer.DynamicUniformStorage.DynamicUniform;
import net.minecraft.client.renderer.rendertype.RenderSetup.RenderSetupBuilder;
import net.minecraft.client.renderer.rendertype.RenderSetup.OutlineProperty;
import net.minecraft.client.renderer.MultiBufferSource.BufferSource;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.screen.EventResizeDisplay;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Pair;

public final class GlobalsImpl13 implements Globals {
   private GpuBuffer ListHudElement$ListItem$4;
   private final TextFeatureRenderer Module_812704;
   public static final RenderPipeline member_04A3 = Builder.build();
   private RenderImpl8 Module_7B21D8;
   private static final TextureTarget ScaledElementBaseImpl;
   public static final RenderPipeline sunProtectionSlot = Builder.build();
   private final ModelFeatureRenderer member_011E;
   private final CachedOrthoProjectionMatrixBuffer member_0126;
   private final Render$23 Rusherhack$6;
   private static final BiFunction<Identifier, Boolean, RenderType> member_042C = Util.memoize((var0, var1) -> {
      Boolean var13 = var1;
      Identifier var14 = var0;
      CommandProcessingSink.$(";\u0004:\u0019,\u0003!\u0010*\u001a\u0016\u001e<\u0005%\u0018'\u0014\u0016\u0007 \u0002 \u0013%\u0014");
      boolean var10003 = Boolean.booleanValue();
      RenderPipeline var8 = sunProtectionSlot;
      RenderPipeline var9 = GlobalsImpl13.member_0172;
      OutputTarget var10 = GlobalsImpl13.Rusherhack$38;
      boolean var11 = var10003;
      Boolean var12 = var13;
      return member_0172((String)var14, (Identifier)var12, var11, var10, var9, var8);
   });
   private final ModelPartFeatureRenderer JsonConfigurationImpl;
   private final CustomFeatureRenderer member_01A6;
   public static final RenderPipeline member_0172 = Builder.build();
   private static final TextureTarget member_049E;
   private static final OutputTarget Rusherhack$38 = new OutputTarget(
      CommandProcessingSink.$("\u0003<\u0002!\u0014;\u0019(\u0012\".&\u0004=\u001d \u001f,._q\u0018:\u0018+\u001d,.=\u0010;\u0016,\u0005"), () -> ScaledElementBaseImpl
   );
   private final BlockFeatureRenderer member_04A6;
   private boolean U;
   public static final BiFunction<Identifier, Boolean, RenderType> Module_2B0DD0 = Util.memoize((var0, var1) -> {
      Boolean var13 = var1;
      Identifier var14 = var0;
      Pair.$(":\\;A-[ H+B\u0017F=]$@&L");
      boolean var10003 = Boolean.booleanValue();
      RenderPipeline var8 = RenderPipelines.OUTLINE_NO_CULL;
      RenderPipeline var9 = RenderPipelines.OUTLINE_CULL;
      OutputTarget var10 = GlobalsImpl13.member_016A;
      boolean var11 = var10003;
      Boolean var12 = var13;
      return member_0172((String)var14, (Identifier)var12, var11, var10, var9, var8);
   });
   private class_5595 ColorSetting$7;
   private final Render$23 member_02A7;
   private boolean member_021C;
   private GpuBuffer Module_45F40C;
   private static final OutputTarget member_016A = new OutputTarget(Pair.$("[=Z L:A)J#v'\\<E!G-v<H:N-]"), () -> member_049E);
   private final ItemFeatureRenderer member_0554;
   private static final TextureTarget member_0214;
   public static final RenderPipeline field_01F8 = Builder.build();
   private GpuBufferSlice member_019F;
   private final DynamicUniformStorage<Render$12> C_022D;
   private boolean field_0295;
   private static final Map d = new HashMap(13);

   public RenderImpl8 member_0136() {
      String var3 = Render$21.EventCancellableImpl2();
      RenderImpl8 var10000 = this.Module_7B21D8;
      if (var3 != null) {
         if (this.Module_7B21D8 == null) {
            var10000 = new RenderImpl8();
            Object var10004;
            this((SubmitNodeStorage)var10004);
            RenderImpl8 var8 = var10000;
            ((GlobalsImpl13)var10000).Module_7B21D8 = var8;
         }

         var10000 = this.Module_7B21D8;
      }

      return var10000;
   }

   public GpuBufferSlice Rusherhack$43(boolean var1, float var2, int var3, boolean var4, int var5, boolean var6, boolean var7, float var8, float var9) {
      boolean var18 = var1;
      GlobalsImpl13 var19 = this;
      boolean var16 = var18;
      var19.field_0295 = var16;
      new Render$12();
      Window var10005 = Minecraft.getWindow();
      Object var10006 = Window.getWidth();
      this((float)Minecraft.getWindow(), Window.getHeight(), var18, var2, var3, var4, var5, var6, var7, var8, var9);
      GpuBufferSlice var17;
      GpuBufferSlice var20 = var17 = DynamicUniformStorage.writeUniform((class_11281)var10006);
      ((GlobalsImpl13)var10005).member_019F = var17;
      return var20;
   }

   public void Rusherhack$103(int var1) {
      int var2 = var1;
      member_0136();
      RenderImpl8.member_04D4(var2);
      member_021B();
      OutlineBufferSource.setColor(var2);
   }

   public void member_0472() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: aload 0
      // 001: astore 5
      // 003: invokestatic com/mojang/blaze3d/systems/RenderSystem.getDevice ()Lcom/mojang/blaze3d/systems/GpuDevice;
      // 006: invokestatic com/mojang/blaze3d/systems/GpuDevice.createCommandEncoder ()Lcom/mojang/blaze3d/systems/CommandEncoder;
      // 009: getstatic org/rusherhack/client/impl/render/GlobalsImpl13.Ҟ Lnet/minecraft/class_6367;
      // 00c: invokestatic net/minecraft/class_6367.method_30277 ()Lcom/mojang/blaze3d/textures/GpuTexture;
      // 00f: bipush 3
      // 010: bipush 4
      // 011: iand
      // 012: bipush 1
      // 013: dup
      // 014: pop2
      // 015: getstatic org/rusherhack/client/impl/render/GlobalsImpl13.Ҟ Lnet/minecraft/class_6367;
      // 018: invokestatic net/minecraft/class_6367.method_30278 ()Lcom/mojang/blaze3d/textures/GpuTexture;
      // 01b: dconst_1
      // 01c: astore 14
      // 01e: istore 15
      // 020: astore 16
      // 022: checkcast com/mojang/blaze3d/textures/GpuTexture
      // 025: aload 16
      // 027: iload 15
      // 029: checkcast com/mojang/blaze3d/textures/GpuTexture
      // 02c: aload 14
      // 02e: invokestatic com/mojang/blaze3d/systems/CommandEncoder.clearColorAndDepthTextures (Lcom/mojang/blaze3d/textures/GpuTexture;ILcom/mojang/blaze3d/textures/GpuTexture;D)V
      // 031: invokestatic org/rusherhack/client/impl/render/Render$21.EventCancellableImpl2 ()Ljava/lang/String;
      // 034: invokestatic com/mojang/blaze3d/systems/RenderSystem.getDevice ()Lcom/mojang/blaze3d/systems/GpuDevice;
      // 037: invokestatic com/mojang/blaze3d/systems/GpuDevice.createCommandEncoder ()Lcom/mojang/blaze3d/systems/CommandEncoder;
      // 03a: getstatic org/rusherhack/client/impl/render/GlobalsImpl13.Ȕ Lnet/minecraft/class_6367;
      // 03d: invokestatic net/minecraft/class_6367.method_30277 ()Lcom/mojang/blaze3d/textures/GpuTexture;
      // 040: bipush 3
      // 041: bipush 4
      // 042: iand
      // 043: bipush 1
      // 044: dup
      // 045: pop2
      // 046: getstatic org/rusherhack/client/impl/render/GlobalsImpl13.Ȕ Lnet/minecraft/class_6367;
      // 049: invokestatic net/minecraft/class_6367.method_30278 ()Lcom/mojang/blaze3d/textures/GpuTexture;
      // 04c: dconst_1
      // 04d: astore 17
      // 04f: istore 18
      // 051: astore 19
      // 053: checkcast com/mojang/blaze3d/textures/GpuTexture
      // 056: aload 19
      // 058: iload 18
      // 05a: checkcast com/mojang/blaze3d/textures/GpuTexture
      // 05d: aload 17
      // 05f: invokestatic com/mojang/blaze3d/systems/CommandEncoder.clearColorAndDepthTextures (Lcom/mojang/blaze3d/textures/GpuTexture;ILcom/mojang/blaze3d/textures/GpuTexture;D)V
      // 062: astore 3
      // 063: invokestatic com/mojang/blaze3d/systems/RenderSystem.getDevice ()Lcom/mojang/blaze3d/systems/GpuDevice;
      // 066: invokestatic com/mojang/blaze3d/systems/GpuDevice.createCommandEncoder ()Lcom/mojang/blaze3d/systems/CommandEncoder;
      // 069: getstatic org/rusherhack/client/impl/render/GlobalsImpl13.ScaledElementBaseImpl Lnet/minecraft/class_6367;
      // 06c: invokestatic net/minecraft/class_6367.method_30277 ()Lcom/mojang/blaze3d/textures/GpuTexture;
      // 06f: bipush 3
      // 070: bipush 2
      // 071: ishr
      // 072: bipush 1
      // 073: dup
      // 074: pop2
      // 075: getstatic org/rusherhack/client/impl/render/GlobalsImpl13.ScaledElementBaseImpl Lnet/minecraft/class_6367;
      // 078: invokestatic net/minecraft/class_6367.method_30278 ()Lcom/mojang/blaze3d/textures/GpuTexture;
      // 07b: dconst_1
      // 07c: astore 20
      // 07e: istore 21
      // 080: astore 22
      // 082: checkcast com/mojang/blaze3d/textures/GpuTexture
      // 085: aload 22
      // 087: iload 21
      // 089: checkcast com/mojang/blaze3d/textures/GpuTexture
      // 08c: aload 20
      // 08e: invokestatic com/mojang/blaze3d/systems/CommandEncoder.clearColorAndDepthTextures (Lcom/mojang/blaze3d/textures/GpuTexture;ILcom/mojang/blaze3d/textures/GpuTexture;D)V
      // 091: bipush 5
      // 092: bipush 2
      // 093: ishr
      // 094: dup
      // 095: dup
      // 096: pop2
      // 097: putstatic org/rusherhack/mixin/MixinHelper.ShortListHudElementImpl7 Z
      // 09a: aload 5
      // 09c: invokestatic org/rusherhack/client/impl/render/GlobalsImpl13.Ķ ()Lorg/rusherhack/client/impl/render/RenderImpl8;
      // 09f: invokestatic org/rusherhack/client/impl/render/RenderImpl8.method_73532 ()Lit/unimi/dsi/fastutil/ints/Int2ObjectAVLTreeMap;
      // 0a2: invokestatic it/unimi/dsi/fastutil/ints/Int2ObjectAVLTreeMap.values ()Lit/unimi/dsi/fastutil/objects/ObjectCollection;
      // 0a5: invokestatic it/unimi/dsi/fastutil/objects/ObjectCollection.iterator ()Lit/unimi/dsi/fastutil/objects/ObjectIterator;
      // 0a8: astore 8
      // 0aa: aload 8
      // 0ac: invokestatic java/util/Iterator.hasNext ()Z
      // 0af: ifeq 128
      // 0b2: aload 8
      // 0b4: invokestatic java/util/Iterator.next ()Ljava/lang/Object;
      // 0b7: checkcast net/minecraft/class_11788
      // 0ba: dup
      // 0bb: astore 0
      // 0bc: aload 5
      // 0be: dup_x1
      // 0bf: aload 3
      // 0c0: ifnull 0fc
      // 0c3: dup_x2
      // 0c4: checkcast org/rusherhack/client/impl/render/GlobalsImpl13
      // 0c7: getfield org/rusherhack/client/impl/render/GlobalsImpl13.Rusherhack$6 Lorg/rusherhack/client/impl/render/Render$23;
      // 0ca: astore 23
      // 0cc: checkcast net/minecraft/class_11788
      // 0cf: aload 23
      // 0d1: checkcast org/rusherhack/client/impl/render/Render$23
      // 0d4: invokestatic org/rusherhack/client/impl/render/GlobalsImpl13.BooleanSetting$6 (Lnet/minecraft/class_11788;Lorg/rusherhack/client/impl/render/Render$23;)V
      // 0d7: checkcast org/rusherhack/client/impl/render/GlobalsImpl13
      // 0da: getfield org/rusherhack/client/impl/render/GlobalsImpl13.ʕ Z
      // 0dd: aload 3
      // 0de: ifnull 168
      // 0e1: goto 0eb
      // 0e4: checkcast java/lang/Throwable
      // 0e7: invokestatic org/rusherhack/client/impl/render/GlobalsImpl13.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0ea: athrow
      // 0eb: ifeq 0aa
      // 0ee: goto 0f8
      // 0f1: checkcast java/lang/Throwable
      // 0f4: invokestatic org/rusherhack/client/impl/render/GlobalsImpl13.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0f7: athrow
      // 0f8: aload 0
      // 0f9: aload 5
      // 0fb: dup_x1
      // 0fc: checkcast org/rusherhack/client/impl/render/GlobalsImpl13
      // 0ff: getfield org/rusherhack/client/impl/render/GlobalsImpl13.ʧ Lorg/rusherhack/client/impl/render/Render$23;
      // 102: astore 24
      // 104: checkcast net/minecraft/class_11788
      // 107: aload 24
      // 109: checkcast org/rusherhack/client/impl/render/Render$23
      // 10c: invokestatic org/rusherhack/client/impl/render/GlobalsImpl13.BooleanSetting$6 (Lnet/minecraft/class_11788;Lorg/rusherhack/client/impl/render/Render$23;)V
      // 10f: aload 3
      // 110: ifnonnull 0aa
      // 113: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // 116: ifeq 124
      // 119: bipush 0
      // 11a: goto 125
      // 11d: checkcast java/lang/Throwable
      // 120: invokestatic org/rusherhack/client/impl/render/GlobalsImpl13.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 123: athrow
      // 124: bipush 1
      // 125: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 128: bipush 0
      // 129: bipush 1
      // 12a: dup
      // 12b: pop2
      // 12c: putstatic org/rusherhack/mixin/MixinHelper.ShortListHudElementImpl7 Z
      // 12f: aload 5
      // 131: dup
      // 132: dup2
      // 133: invokestatic org/rusherhack/client/impl/render/GlobalsImpl13.Ķ ()Lorg/rusherhack/client/impl/render/RenderImpl8;
      // 136: invokestatic org/rusherhack/client/impl/render/RenderImpl8.method_72954 ()V
      // 139: invokestatic org/rusherhack/client/impl/render/GlobalsImpl13.Ķ ()Lorg/rusherhack/client/impl/render/RenderImpl8;
      // 13c: invokestatic org/rusherhack/client/impl/render/RenderImpl8.method_72953 ()V
      // 13f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 142: invokestatic net/minecraft/class_310.method_22940 ()Lnet/minecraft/class_4599;
      // 145: invokestatic net/minecraft/class_4599.method_23000 ()Lnet/minecraft/class_4597$class_4598;
      // 148: invokestatic net/minecraft/class_4597$class_4598.method_22993 ()V
      // 14b: checkcast org/rusherhack/client/impl/render/GlobalsImpl13
      // 14e: getfield org/rusherhack/client/impl/render/GlobalsImpl13.Rusherhack$6 Lorg/rusherhack/client/impl/render/Render$23;
      // 151: invokestatic org/rusherhack/client/impl/render/Render$23.method_23285 ()V
      // 154: aload 3
      // 155: ifnull 182
      // 158: checkcast org/rusherhack/client/impl/render/GlobalsImpl13
      // 15b: getfield org/rusherhack/client/impl/render/GlobalsImpl13.ʕ Z
      // 15e: goto 168
      // 161: checkcast java/lang/Throwable
      // 164: invokestatic org/rusherhack/client/impl/render/GlobalsImpl13.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 167: athrow
      // 168: ifeq 180
      // 16b: aload 5
      // 16d: checkcast org/rusherhack/client/impl/render/GlobalsImpl13
      // 170: getfield org/rusherhack/client/impl/render/GlobalsImpl13.ʧ Lorg/rusherhack/client/impl/render/Render$23;
      // 173: invokestatic org/rusherhack/client/impl/render/Render$23.method_23285 ()V
      // 176: goto 180
      // 179: checkcast java/lang/Throwable
      // 17c: invokestatic org/rusherhack/client/impl/render/GlobalsImpl13.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 17f: athrow
      // 180: aload 5
      // 182: bipush 3
      // 183: bipush 3
      // 184: ixor
      // 185: bipush 1
      // 186: dup
      // 187: pop2
      // 188: istore 25
      // 18a: checkcast org/rusherhack/client/impl/render/GlobalsImpl13
      // 18d: iload 25
      // 18f: putfield org/rusherhack/client/impl/render/GlobalsImpl13.U Z
      // 192: getstatic org/rusherhack/client/impl/render/GlobalsImpl13.Ǹ Lcom/mojang/blaze3d/pipeline/RenderPipeline;
      // 195: invokestatic com/mojang/blaze3d/pipeline/RenderPipeline.getVertexFormat ()Lcom/mojang/blaze3d/vertex/VertexFormat;
      // 198: astore 8
      // 19a: bipush 4
      // 19b: bipush 1
      // 19c: dup
      // 19d: pop2
      // 19e: aload 8
      // 1a0: invokestatic com/mojang/blaze3d/vertex/VertexFormat.getVertexSize ()I
      // 1a3: imul
      // 1a4: invokestatic net/minecraft/class_9799.method_72201 (I)Lnet/minecraft/class_9799;
      // 1a7: astore 0
      // 1a8: new net/minecraft/class_287
      // 1ab: dup
      // 1ac: aload 0
      // 1ad: getstatic com/mojang/blaze3d/vertex/VertexFormat$class_5596.field_27382 Lcom/mojang/blaze3d/vertex/VertexFormat$class_5596;
      // 1b0: aload 8
      // 1b2: invokespecial net/minecraft/class_287.<init> (Lnet/minecraft/class_9799;Lcom/mojang/blaze3d/vertex/VertexFormat$class_5596;Lcom/mojang/blaze3d/vertex/VertexFormat;)V
      // 1b5: astore 6
      // 1b7: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1ba: invokestatic net/minecraft/class_310.method_22683 ()Lnet/minecraft/class_1041;
      // 1bd: invokestatic net/minecraft/class_1041.method_4489 ()I
      // 1c0: istore 7
      // 1c2: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1c5: invokestatic net/minecraft/class_310.method_22683 ()Lnet/minecraft/class_1041;
      // 1c8: invokestatic net/minecraft/class_1041.method_4506 ()I
      // 1cb: istore 4
      // 1cd: aload 6
      // 1cf: fconst_0
      // 1d0: dup
      // 1d1: dup_x1
      // 1d2: invokestatic net/minecraft/class_287.method_22912 (FFF)Lnet/minecraft/class_4588;
      // 1d5: aload 6
      // 1d7: iload 7
      // 1d9: i2f
      // 1da: fconst_0
      // 1db: dup
      // 1dc: invokestatic net/minecraft/class_287.method_22912 (FFF)Lnet/minecraft/class_4588;
      // 1df: aload 6
      // 1e1: iload 7
      // 1e3: i2f
      // 1e4: iload 4
      // 1e6: i2f
      // 1e7: fconst_0
      // 1e8: invokestatic net/minecraft/class_287.method_22912 (FFF)Lnet/minecraft/class_4588;
      // 1eb: aload 6
      // 1ed: iload 4
      // 1ef: i2f
      // 1f0: fconst_0
      // 1f1: dup_x1
      // 1f2: invokestatic net/minecraft/class_287.method_22912 (FFF)Lnet/minecraft/class_4588;
      // 1f5: aload 6
      // 1f7: invokestatic net/minecraft/class_287.method_60800 ()Lnet/minecraft/class_9801;
      // 1fa: astore 4
      // 1fc: pop2
      // 1fd: pop2
      // 1fe: aload 5
      // 200: aload 8
      // 202: aload 4
      // 204: invokestatic net/minecraft/class_9801.method_60818 ()Ljava/nio/ByteBuffer;
      // 207: checkcast java/nio/ByteBuffer
      // 20a: invokestatic com/mojang/blaze3d/vertex/VertexFormat.uploadImmediateVertexBuffer (Ljava/nio/ByteBuffer;)Lcom/mojang/blaze3d/buffers/GpuBuffer;
      // 20d: astore 26
      // 20f: checkcast org/rusherhack/client/impl/render/GlobalsImpl13
      // 212: aload 26
      // 214: putfield org/rusherhack/client/impl/render/GlobalsImpl13.ListHudElement$ListItem$4 Lcom/mojang/blaze3d/buffers/GpuBuffer;
      // 217: aload 3
      // 218: ifnull 28a
      // 21b: aload 4
      // 21d: invokestatic net/minecraft/class_9801.method_60821 ()Ljava/nio/ByteBuffer;
      // 220: ifnonnull 25f
      // 223: aload 4
      // 225: dup
      // 226: invokestatic net/minecraft/class_9801.method_60822 ()Lnet/minecraft/class_9801$class_4574;
      // 229: invokestatic net/minecraft/class_9801$class_4574.comp_752 ()Lcom/mojang/blaze3d/vertex/VertexFormat$class_5596;
      // 22c: checkcast com/mojang/blaze3d/vertex/VertexFormat$class_5596
      // 22f: invokestatic com/mojang/blaze3d/systems/RenderSystem.getSequentialBuffer (Lcom/mojang/blaze3d/vertex/VertexFormat$class_5596;)Lcom/mojang/blaze3d/systems/RenderSystem$class_5590;
      // 232: dup
      // 233: astore 9
      // 235: aload 5
      // 237: dup_x1
      // 238: aload 9
      // 23a: aload 4
      // 23c: invokestatic net/minecraft/class_9801.method_60822 ()Lnet/minecraft/class_9801$class_4574;
      // 23f: invokestatic net/minecraft/class_9801$class_4574.comp_751 ()I
      // 242: invokestatic com/mojang/blaze3d/systems/RenderSystem$class_5590.method_68274 (I)Lcom/mojang/blaze3d/buffers/GpuBuffer;
      // 245: astore 27
      // 247: checkcast org/rusherhack/client/impl/render/GlobalsImpl13
      // 24a: aload 27
      // 24c: putfield org/rusherhack/client/impl/render/GlobalsImpl13.Module_45F40C Lcom/mojang/blaze3d/buffers/GpuBuffer;
      // 24f: invokestatic com/mojang/blaze3d/systems/RenderSystem$class_5590.method_31924 ()Lcom/mojang/blaze3d/vertex/VertexFormat$class_5595;
      // 252: astore 28
      // 254: checkcast org/rusherhack/client/impl/render/GlobalsImpl13
      // 257: aload 28
      // 259: putfield org/rusherhack/client/impl/render/GlobalsImpl13.ColorSetting$7 Lcom/mojang/blaze3d/vertex/VertexFormat$class_5595;
      // 25c: goto 28c
      // 25f: aload 5
      // 261: dup
      // 262: aload 8
      // 264: aload 4
      // 266: dup_x2
      // 267: invokestatic net/minecraft/class_9801.method_60821 ()Ljava/nio/ByteBuffer;
      // 26a: checkcast java/nio/ByteBuffer
      // 26d: invokestatic com/mojang/blaze3d/vertex/VertexFormat.uploadImmediateIndexBuffer (Ljava/nio/ByteBuffer;)Lcom/mojang/blaze3d/buffers/GpuBuffer;
      // 270: astore 29
      // 272: checkcast org/rusherhack/client/impl/render/GlobalsImpl13
      // 275: aload 29
      // 277: putfield org/rusherhack/client/impl/render/GlobalsImpl13.Module_45F40C Lcom/mojang/blaze3d/buffers/GpuBuffer;
      // 27a: invokestatic net/minecraft/class_9801.method_60822 ()Lnet/minecraft/class_9801$class_4574;
      // 27d: invokestatic net/minecraft/class_9801$class_4574.comp_753 ()Lcom/mojang/blaze3d/vertex/VertexFormat$class_5595;
      // 280: astore 30
      // 282: checkcast org/rusherhack/client/impl/render/GlobalsImpl13
      // 285: aload 30
      // 287: putfield org/rusherhack/client/impl/render/GlobalsImpl13.ColorSetting$7 Lcom/mojang/blaze3d/vertex/VertexFormat$class_5595;
      // 28a: aload 4
      // 28c: ifnull 2ce
      // 28f: aload 0
      // 290: aload 4
      // 292: invokestatic net/minecraft/class_9801.close ()V
      // 295: goto 2cf
      // 298: checkcast java/lang/Throwable
      // 29b: invokestatic org/rusherhack/client/impl/render/GlobalsImpl13.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 29e: athrow
      // 29f: astore 9
      // 2a1: aload 4
      // 2a3: aload 3
      // 2a4: ifnull 2b6
      // 2a7: ifnull 2cb
      // 2aa: goto 2b4
      // 2ad: checkcast java/lang/Throwable
      // 2b0: invokestatic org/rusherhack/client/impl/render/GlobalsImpl13.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 2b3: athrow
      // 2b4: aload 4
      // 2b6: invokestatic net/minecraft/class_9801.close ()V
      // 2b9: aload 9
      // 2bb: aload 3
      // 2bc: ifnonnull 2cd
      // 2bf: astore 4
      // 2c1: aload 9
      // 2c3: aload 4
      // 2c5: checkcast java/lang/Throwable
      // 2c8: invokestatic java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 2cb: aload 9
      // 2cd: athrow
      // 2ce: aload 0
      // 2cf: ifnull 30d
      // 2d2: aload 0
      // 2d3: invokestatic net/minecraft/class_9799.close ()V
      // 2d6: goto 30d
      // 2d9: checkcast java/lang/Throwable
      // 2dc: invokestatic org/rusherhack/client/impl/render/GlobalsImpl13.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 2df: athrow
      // 2e0: astore 6
      // 2e2: aload 0
      // 2e3: aload 3
      // 2e4: ifnull 2f5
      // 2e7: ifnull 30a
      // 2ea: goto 2f4
      // 2ed: checkcast java/lang/Throwable
      // 2f0: invokestatic org/rusherhack/client/impl/render/GlobalsImpl13.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 2f3: athrow
      // 2f4: aload 0
      // 2f5: invokestatic net/minecraft/class_9799.close ()V
      // 2f8: aload 6
      // 2fa: aload 3
      // 2fb: ifnonnull 30c
      // 2fe: astore 7
      // 300: aload 6
      // 302: aload 7
      // 304: checkcast java/lang/Throwable
      // 307: invokestatic java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 30a: aload 6
      // 30c: athrow
      // 30d: invokestatic com/mojang/blaze3d/systems/RenderSystem.getDynamicUniforms ()Lnet/minecraft/class_11282;
      // 310: new org/joml/Matrix4f
      // 313: dup
      // 314: invokespecial org/joml/Matrix4f.<init> ()V
      // 317: fconst_0
      // 318: dup
      // 319: ldc_w -11000.0
      // 31c: invokestatic org/joml/Matrix4f.setTranslation (FFF)Lorg/joml/Matrix4f;
      // 31f: new org/joml/Vector4f
      // 322: dup
      // 323: fconst_1
      // 324: dup
      // 325: dup_x1
      // 326: dup_x2
      // 327: invokespecial org/joml/Vector4f.<init> (FFFF)V
      // 32a: new org/joml/Vector3f
      // 32d: dup
      // 32e: invokespecial org/joml/Vector3f.<init> ()V
      // 331: new org/joml/Matrix4f
      // 334: dup
      // 335: invokespecial org/joml/Matrix4f.<init> ()V
      // 338: astore 31
      // 33a: astore 32
      // 33c: astore 33
      // 33e: checkcast org/joml/Matrix4fc
      // 341: aload 33
      // 343: checkcast org/joml/Vector4fc
      // 346: aload 32
      // 348: checkcast org/joml/Vector3fc
      // 34b: aload 31
      // 34d: checkcast org/joml/Matrix4fc
      // 350: invokestatic net/minecraft/class_11282.method_71106 (Lorg/joml/Matrix4fc;Lorg/joml/Vector4fc;Lorg/joml/Vector3fc;Lorg/joml/Matrix4fc;)Lcom/mojang/blaze3d/buffers/GpuBufferSlice;
      // 353: astore 8
      // 355: invokestatic com/mojang/blaze3d/systems/RenderSystem.backupProjectionMatrix ()V
      // 358: aload 5
      // 35a: checkcast org/rusherhack/client/impl/render/GlobalsImpl13
      // 35d: getfield org/rusherhack/client/impl/render/GlobalsImpl13.Ħ Lnet/minecraft/class_11278;
      // 360: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 363: invokestatic net/minecraft/class_310.method_22683 ()Lnet/minecraft/class_1041;
      // 366: invokestatic net/minecraft/class_1041.method_4489 ()I
      // 369: i2f
      // 36a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 36d: invokestatic net/minecraft/class_310.method_22683 ()Lnet/minecraft/class_1041;
      // 370: invokestatic net/minecraft/class_1041.method_4506 ()I
      // 373: i2f
      // 374: invokestatic net/minecraft/class_11278.method_71092 (FF)Lcom/mojang/blaze3d/buffers/GpuBufferSlice;
      // 377: getstatic net/minecraft/class_10366.field_54954 Lnet/minecraft/class_10366;
      // 37a: astore 34
      // 37c: checkcast com/mojang/blaze3d/buffers/GpuBufferSlice
      // 37f: aload 34
      // 381: checkcast net/minecraft/class_10366
      // 384: invokestatic com/mojang/blaze3d/systems/RenderSystem.setProjectionMatrix (Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lnet/minecraft/class_10366;)V
      // 387: invokestatic com/mojang/blaze3d/systems/RenderSystem.getDevice ()Lcom/mojang/blaze3d/systems/GpuDevice;
      // 38a: invokestatic com/mojang/blaze3d/systems/GpuDevice.createCommandEncoder ()Lcom/mojang/blaze3d/systems/CommandEncoder;
      // 38d: invokedynamic get ()Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, org/rusherhack/client/impl/render/GlobalsImpl13.lambda$draw$4 ()Ljava/lang/String;, ()Ljava/lang/String; ]
      // 392: getstatic org/rusherhack/client/impl/render/GlobalsImpl13.Ȕ Lnet/minecraft/class_6367;
      // 395: invokestatic net/minecraft/class_6367.method_71639 ()Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 398: invokestatic java/util/OptionalInt.empty ()Ljava/util/OptionalInt;
      // 39b: getstatic org/rusherhack/client/impl/render/GlobalsImpl13.Ȕ Lnet/minecraft/class_6367;
      // 39e: invokestatic net/minecraft/class_6367.method_71640 ()Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 3a1: invokestatic java/util/OptionalDouble.empty ()Ljava/util/OptionalDouble;
      // 3a4: astore 35
      // 3a6: astore 36
      // 3a8: astore 37
      // 3aa: astore 38
      // 3ac: checkcast java/util/function/Supplier
      // 3af: aload 38
      // 3b1: checkcast com/mojang/blaze3d/textures/GpuTextureView
      // 3b4: aload 37
      // 3b6: checkcast java/util/OptionalInt
      // 3b9: aload 36
      // 3bb: checkcast com/mojang/blaze3d/textures/GpuTextureView
      // 3be: aload 35
      // 3c0: checkcast java/util/OptionalDouble
      // 3c3: invokestatic com/mojang/blaze3d/systems/CommandEncoder.createRenderPass (Ljava/util/function/Supplier;Lcom/mojang/blaze3d/textures/GpuTextureView;Ljava/util/OptionalInt;Lcom/mojang/blaze3d/textures/GpuTextureView;Ljava/util/OptionalDouble;)Lcom/mojang/blaze3d/systems/RenderPass;
      // 3c6: astore 0
      // 3c7: aload 0
      // 3c8: bipush 3
      // 3c9: bipush 3
      // 3ca: ixor
      // 3cb: aload 5
      // 3cd: aload 0
      // 3ce: dup_x1
      // 3cf: bipush 2
      // 3d0: bipush 5
      // 3d1: iand
      // 3d2: ldc_w "@%H/L"
      // 3d5: aload 0
      // 3d6: dup_x1
      // 3d7: ldc_w "><\u0005%\u0018'\u0014\u001c\u001f \u0017&\u0003$\u0002"
      // 3da: ldc_w "m1G)D!J\u001c[)G;O'[%Z"
      // 3dd: aload 0
      // 3de: dup
      // 3df: dup_x2
      // 3e0: getstatic org/rusherhack/client/impl/render/GlobalsImpl13.ң Lcom/mojang/blaze3d/pipeline/RenderPipeline;
      // 3e3: checkcast com/mojang/blaze3d/pipeline/RenderPipeline
      // 3e6: invokestatic com/mojang/blaze3d/systems/RenderPass.setPipeline (Lcom/mojang/blaze3d/pipeline/RenderPipeline;)V
      // 3e9: checkcast com/mojang/blaze3d/systems/RenderPass
      // 3ec: invokestatic com/mojang/blaze3d/systems/RenderSystem.bindDefaultUniforms (Lcom/mojang/blaze3d/systems/RenderPass;)V
      // 3ef: checkcast java/lang/String
      // 3f2: invokestatic org/rusherhack/core/utils/Pair.$ (Ljava/lang/String;)Ljava/lang/String;
      // 3f5: aload 8
      // 3f7: astore 39
      // 3f9: checkcast java/lang/String
      // 3fc: aload 39
      // 3fe: checkcast com/mojang/blaze3d/buffers/GpuBufferSlice
      // 401: invokestatic com/mojang/blaze3d/systems/RenderPass.setUniform (Ljava/lang/String;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V
      // 404: checkcast java/lang/String
      // 407: invokestatic org/rusherhack/core/command/processing/CommandProcessingSink.$ (Ljava/lang/String;)Ljava/lang/String;
      // 40a: aload 5
      // 40c: checkcast org/rusherhack/client/impl/render/GlobalsImpl13
      // 40f: getfield org/rusherhack/client/impl/render/GlobalsImpl13.Ɵ Lcom/mojang/blaze3d/buffers/GpuBufferSlice;
      // 412: astore 40
      // 414: checkcast java/lang/String
      // 417: aload 40
      // 419: checkcast com/mojang/blaze3d/buffers/GpuBufferSlice
      // 41c: invokestatic com/mojang/blaze3d/systems/RenderPass.setUniform (Ljava/lang/String;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V
      // 41f: checkcast java/lang/String
      // 422: invokestatic org/rusherhack/core/utils/Pair.$ (Ljava/lang/String;)Ljava/lang/String;
      // 425: getstatic org/rusherhack/client/impl/render/GlobalsImpl13.Ҟ Lnet/minecraft/class_6367;
      // 428: invokestatic net/minecraft/class_6367.method_71639 ()Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 42b: invokestatic com/mojang/blaze3d/systems/RenderSystem.getSamplerCache ()Lnet/minecraft/class_12136;
      // 42e: getstatic com/mojang/blaze3d/textures/FilterMode.NEAREST Lcom/mojang/blaze3d/textures/FilterMode;
      // 431: checkcast com/mojang/blaze3d/textures/FilterMode
      // 434: invokestatic net/minecraft/class_12136.method_75294 (Lcom/mojang/blaze3d/textures/FilterMode;)Lnet/minecraft/class_12137;
      // 437: astore 41
      // 439: astore 42
      // 43b: checkcast java/lang/String
      // 43e: aload 42
      // 440: checkcast com/mojang/blaze3d/textures/GpuTextureView
      // 443: aload 41
      // 445: checkcast net/minecraft/class_12137
      // 448: invokestatic com/mojang/blaze3d/systems/RenderPass.bindTexture (Ljava/lang/String;Lcom/mojang/blaze3d/textures/GpuTextureView;Lnet/minecraft/class_12137;)V
      // 44b: bipush 1
      // 44c: dup
      // 44d: pop2
      // 44e: aload 5
      // 450: checkcast org/rusherhack/client/impl/render/GlobalsImpl13
      // 453: getfield org/rusherhack/client/impl/render/GlobalsImpl13.ListHudElement$ListItem$4 Lcom/mojang/blaze3d/buffers/GpuBuffer;
      // 456: checkcast com/mojang/blaze3d/buffers/GpuBuffer
      // 459: invokestatic com/mojang/blaze3d/systems/RenderPass.setVertexBuffer (ILcom/mojang/blaze3d/buffers/GpuBuffer;)V
      // 45c: checkcast org/rusherhack/client/impl/render/GlobalsImpl13
      // 45f: getfield org/rusherhack/client/impl/render/GlobalsImpl13.Module_45F40C Lcom/mojang/blaze3d/buffers/GpuBuffer;
      // 462: aload 5
      // 464: checkcast org/rusherhack/client/impl/render/GlobalsImpl13
      // 467: getfield org/rusherhack/client/impl/render/GlobalsImpl13.ColorSetting$7 Lcom/mojang/blaze3d/vertex/VertexFormat$class_5595;
      // 46a: astore 43
      // 46c: checkcast com/mojang/blaze3d/buffers/GpuBuffer
      // 46f: aload 43
      // 471: checkcast com/mojang/blaze3d/vertex/VertexFormat$class_5595
      // 474: invokestatic com/mojang/blaze3d/systems/RenderPass.setIndexBuffer (Lcom/mojang/blaze3d/buffers/GpuBuffer;Lcom/mojang/blaze3d/vertex/VertexFormat$class_5595;)V
      // 477: bipush 1
      // 478: dup
      // 479: pop2
      // 47a: bipush 3
      // 47b: bipush 4
      // 47c: iand
      // 47d: bipush 1
      // 47e: dup
      // 47f: pop2
      // 480: bipush 6
      // 482: bipush 1
      // 483: dup
      // 484: pop2
      // 485: bipush 5
      // 486: bipush 2
      // 487: ishr
      // 488: dup
      // 489: dup
      // 48a: pop2
      // 48b: invokestatic com/mojang/blaze3d/systems/RenderPass.drawIndexed (IIII)V
      // 48e: aload 0
      // 48f: aload 3
      // 490: ifnull 60d
      // 493: ifnull 4d1
      // 496: aload 0
      // 497: invokestatic com/mojang/blaze3d/systems/RenderPass.close ()V
      // 49a: goto 4d1
      // 49d: checkcast java/lang/Throwable
      // 4a0: invokestatic org/rusherhack/client/impl/render/GlobalsImpl13.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 4a3: athrow
      // 4a4: astore 6
      // 4a6: aload 0
      // 4a7: aload 3
      // 4a8: ifnull 4b9
      // 4ab: ifnull 4ce
      // 4ae: goto 4b8
      // 4b1: checkcast java/lang/Throwable
      // 4b4: invokestatic org/rusherhack/client/impl/render/GlobalsImpl13.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 4b7: athrow
      // 4b8: aload 0
      // 4b9: invokestatic com/mojang/blaze3d/systems/RenderPass.close ()V
      // 4bc: aload 6
      // 4be: aload 3
      // 4bf: ifnonnull 4d0
      // 4c2: astore 7
      // 4c4: aload 6
      // 4c6: aload 7
      // 4c8: checkcast java/lang/Throwable
      // 4cb: invokestatic java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 4ce: aload 6
      // 4d0: athrow
      // 4d1: invokestatic com/mojang/blaze3d/systems/RenderSystem.getDevice ()Lcom/mojang/blaze3d/systems/GpuDevice;
      // 4d4: invokestatic com/mojang/blaze3d/systems/GpuDevice.createCommandEncoder ()Lcom/mojang/blaze3d/systems/CommandEncoder;
      // 4d7: invokedynamic get ()Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, org/rusherhack/client/impl/render/GlobalsImpl13.lambda$draw$5 ()Ljava/lang/String;, ()Ljava/lang/String; ]
      // 4dc: getstatic org/rusherhack/client/impl/render/GlobalsImpl13.Ҟ Lnet/minecraft/class_6367;
      // 4df: invokestatic net/minecraft/class_6367.method_71639 ()Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 4e2: invokestatic java/util/OptionalInt.empty ()Ljava/util/OptionalInt;
      // 4e5: getstatic org/rusherhack/client/impl/render/GlobalsImpl13.Ҟ Lnet/minecraft/class_6367;
      // 4e8: invokestatic net/minecraft/class_6367.method_71640 ()Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 4eb: invokestatic java/util/OptionalDouble.empty ()Ljava/util/OptionalDouble;
      // 4ee: astore 44
      // 4f0: astore 45
      // 4f2: astore 46
      // 4f4: astore 47
      // 4f6: checkcast java/util/function/Supplier
      // 4f9: aload 47
      // 4fb: checkcast com/mojang/blaze3d/textures/GpuTextureView
      // 4fe: aload 46
      // 500: checkcast java/util/OptionalInt
      // 503: aload 45
      // 505: checkcast com/mojang/blaze3d/textures/GpuTextureView
      // 508: aload 44
      // 50a: checkcast java/util/OptionalDouble
      // 50d: invokestatic com/mojang/blaze3d/systems/CommandEncoder.createRenderPass (Ljava/util/function/Supplier;Lcom/mojang/blaze3d/textures/GpuTextureView;Ljava/util/OptionalInt;Lcom/mojang/blaze3d/textures/GpuTextureView;Ljava/util/OptionalDouble;)Lcom/mojang/blaze3d/systems/RenderPass;
      // 510: astore 0
      // 511: aload 0
      // 512: bipush 2
      // 513: bipush 5
      // 514: iand
      // 515: aload 5
      // 517: aload 0
      // 518: dup_x1
      // 519: bipush 5
      // 51a: bipush 3
      // 51b: ishr
      // 51c: ldc_w "O!E$`%H/L"
      // 51f: aload 0
      // 520: dup_x1
      // 521: ldc_w "\u0018$\u0010.\u0014"
      // 524: ldc_w "f=]$@&L\u001dG!O'[%Z"
      // 527: aload 0
      // 528: dup_x1
      // 529: ldc_w "50\u001f(\u001c \u0012\u001d\u0003(\u001f:\u0017&\u0003$\u0002"
      // 52c: aload 0
      // 52d: dup
      // 52e: getstatic org/rusherhack/client/impl/render/GlobalsImpl13.Ǹ Lcom/mojang/blaze3d/pipeline/RenderPipeline;
      // 531: checkcast com/mojang/blaze3d/pipeline/RenderPipeline
      // 534: invokestatic com/mojang/blaze3d/systems/RenderPass.setPipeline (Lcom/mojang/blaze3d/pipeline/RenderPipeline;)V
      // 537: checkcast com/mojang/blaze3d/systems/RenderPass
      // 53a: invokestatic com/mojang/blaze3d/systems/RenderSystem.bindDefaultUniforms (Lcom/mojang/blaze3d/systems/RenderPass;)V
      // 53d: checkcast java/lang/String
      // 540: invokestatic org/rusherhack/core/command/processing/CommandProcessingSink.$ (Ljava/lang/String;)Ljava/lang/String;
      // 543: aload 8
      // 545: astore 48
      // 547: checkcast java/lang/String
      // 54a: aload 48
      // 54c: checkcast com/mojang/blaze3d/buffers/GpuBufferSlice
      // 54f: invokestatic com/mojang/blaze3d/systems/RenderPass.setUniform (Ljava/lang/String;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V
      // 552: checkcast java/lang/String
      // 555: invokestatic org/rusherhack/core/utils/Pair.$ (Ljava/lang/String;)Ljava/lang/String;
      // 558: aload 5
      // 55a: checkcast org/rusherhack/client/impl/render/GlobalsImpl13
      // 55d: getfield org/rusherhack/client/impl/render/GlobalsImpl13.Ɵ Lcom/mojang/blaze3d/buffers/GpuBufferSlice;
      // 560: astore 49
      // 562: checkcast java/lang/String
      // 565: aload 49
      // 567: checkcast com/mojang/blaze3d/buffers/GpuBufferSlice
      // 56a: invokestatic com/mojang/blaze3d/systems/RenderPass.setUniform (Ljava/lang/String;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V
      // 56d: checkcast java/lang/String
      // 570: invokestatic org/rusherhack/core/command/processing/CommandProcessingSink.$ (Ljava/lang/String;)Ljava/lang/String;
      // 573: getstatic org/rusherhack/client/impl/render/GlobalsImpl13.Ȕ Lnet/minecraft/class_6367;
      // 576: invokestatic net/minecraft/class_6367.method_71639 ()Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 579: invokestatic com/mojang/blaze3d/systems/RenderSystem.getSamplerCache ()Lnet/minecraft/class_12136;
      // 57c: getstatic com/mojang/blaze3d/textures/FilterMode.NEAREST Lcom/mojang/blaze3d/textures/FilterMode;
      // 57f: checkcast com/mojang/blaze3d/textures/FilterMode
      // 582: invokestatic net/minecraft/class_12136.method_75294 (Lcom/mojang/blaze3d/textures/FilterMode;)Lnet/minecraft/class_12137;
      // 585: astore 50
      // 587: astore 51
      // 589: checkcast java/lang/String
      // 58c: aload 51
      // 58e: checkcast com/mojang/blaze3d/textures/GpuTextureView
      // 591: aload 50
      // 593: checkcast net/minecraft/class_12137
      // 596: invokestatic com/mojang/blaze3d/systems/RenderPass.bindTexture (Ljava/lang/String;Lcom/mojang/blaze3d/textures/GpuTextureView;Lnet/minecraft/class_12137;)V
      // 599: checkcast java/lang/String
      // 59c: invokestatic org/rusherhack/core/utils/Pair.$ (Ljava/lang/String;)Ljava/lang/String;
      // 59f: getstatic org/rusherhack/client/impl/render/GlobalsImpl13.ScaledElementBaseImpl Lnet/minecraft/class_6367;
      // 5a2: invokestatic net/minecraft/class_6367.method_71639 ()Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 5a5: invokestatic com/mojang/blaze3d/systems/RenderSystem.getSamplerCache ()Lnet/minecraft/class_12136;
      // 5a8: getstatic com/mojang/blaze3d/textures/FilterMode.NEAREST Lcom/mojang/blaze3d/textures/FilterMode;
      // 5ab: checkcast com/mojang/blaze3d/textures/FilterMode
      // 5ae: invokestatic net/minecraft/class_12136.method_75294 (Lcom/mojang/blaze3d/textures/FilterMode;)Lnet/minecraft/class_12137;
      // 5b1: astore 52
      // 5b3: astore 53
      // 5b5: checkcast java/lang/String
      // 5b8: aload 53
      // 5ba: checkcast com/mojang/blaze3d/textures/GpuTextureView
      // 5bd: aload 52
      // 5bf: checkcast net/minecraft/class_12137
      // 5c2: invokestatic com/mojang/blaze3d/systems/RenderPass.bindTexture (Ljava/lang/String;Lcom/mojang/blaze3d/textures/GpuTextureView;Lnet/minecraft/class_12137;)V
      // 5c5: bipush 1
      // 5c6: dup
      // 5c7: pop2
      // 5c8: aload 5
      // 5ca: checkcast org/rusherhack/client/impl/render/GlobalsImpl13
      // 5cd: getfield org/rusherhack/client/impl/render/GlobalsImpl13.ListHudElement$ListItem$4 Lcom/mojang/blaze3d/buffers/GpuBuffer;
      // 5d0: checkcast com/mojang/blaze3d/buffers/GpuBuffer
      // 5d3: invokestatic com/mojang/blaze3d/systems/RenderPass.setVertexBuffer (ILcom/mojang/blaze3d/buffers/GpuBuffer;)V
      // 5d6: checkcast org/rusherhack/client/impl/render/GlobalsImpl13
      // 5d9: getfield org/rusherhack/client/impl/render/GlobalsImpl13.Module_45F40C Lcom/mojang/blaze3d/buffers/GpuBuffer;
      // 5dc: aload 5
      // 5de: checkcast org/rusherhack/client/impl/render/GlobalsImpl13
      // 5e1: getfield org/rusherhack/client/impl/render/GlobalsImpl13.ColorSetting$7 Lcom/mojang/blaze3d/vertex/VertexFormat$class_5595;
      // 5e4: astore 54
      // 5e6: checkcast com/mojang/blaze3d/buffers/GpuBuffer
      // 5e9: aload 54
      // 5eb: checkcast com/mojang/blaze3d/vertex/VertexFormat$class_5595
      // 5ee: invokestatic com/mojang/blaze3d/systems/RenderPass.setIndexBuffer (Lcom/mojang/blaze3d/buffers/GpuBuffer;Lcom/mojang/blaze3d/vertex/VertexFormat$class_5595;)V
      // 5f1: bipush 1
      // 5f2: dup
      // 5f3: pop2
      // 5f4: bipush 3
      // 5f5: bipush 4
      // 5f6: iand
      // 5f7: bipush 1
      // 5f8: dup
      // 5f9: pop2
      // 5fa: bipush 6
      // 5fc: bipush 1
      // 5fd: dup
      // 5fe: pop2
      // 5ff: bipush 4
      // 600: bipush 5
      // 601: ixor
      // 602: dup
      // 603: dup
      // 604: pop2
      // 605: invokestatic com/mojang/blaze3d/systems/RenderPass.drawIndexed (IIII)V
      // 608: aload 3
      // 609: ifnull 66b
      // 60c: aload 0
      // 60d: ifnull 64b
      // 610: aload 0
      // 611: invokestatic com/mojang/blaze3d/systems/RenderPass.close ()V
      // 614: goto 64b
      // 617: checkcast java/lang/Throwable
      // 61a: invokestatic org/rusherhack/client/impl/render/GlobalsImpl13.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 61d: athrow
      // 61e: astore 6
      // 620: aload 0
      // 621: aload 3
      // 622: ifnull 633
      // 625: ifnull 648
      // 628: goto 632
      // 62b: checkcast java/lang/Throwable
      // 62e: invokestatic org/rusherhack/client/impl/render/GlobalsImpl13.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 631: athrow
      // 632: aload 0
      // 633: invokestatic com/mojang/blaze3d/systems/RenderPass.close ()V
      // 636: aload 6
      // 638: aload 3
      // 639: ifnonnull 64a
      // 63c: astore 7
      // 63e: aload 6
      // 640: aload 7
      // 642: checkcast java/lang/Throwable
      // 645: invokestatic java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 648: aload 6
      // 64a: athrow
      // 64b: getstatic org/rusherhack/client/impl/render/GlobalsImpl13.Ҟ Lnet/minecraft/class_6367;
      // 64e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 651: invokestatic net/minecraft/class_310.method_1522 ()Lnet/minecraft/class_276;
      // 654: invokestatic net/minecraft/class_276.method_71639 ()Lcom/mojang/blaze3d/textures/GpuTextureView;
      // 657: checkcast com/mojang/blaze3d/textures/GpuTextureView
      // 65a: invokestatic net/minecraft/class_6367.method_68445 (Lcom/mojang/blaze3d/textures/GpuTextureView;)V
      // 65d: invokestatic com/mojang/blaze3d/systems/RenderSystem.restoreProjectionMatrix ()V
      // 660: aload 5
      // 662: checkcast org/rusherhack/client/impl/render/GlobalsImpl13
      // 665: getfield org/rusherhack/client/impl/render/GlobalsImpl13.C_022D Lnet/minecraft/class_11280;
      // 668: invokestatic net/minecraft/class_11280.method_71100 ()V
      // 66b: getstatic org/rusherhack/client/RusherhackImpl49.EventCancellable$4 Lorg/rusherhack/client/RusherhackImpl49;
      // 66e: invokestatic org/rusherhack/client/RusherhackImpl49.Ū ()Lorg/rusherhack/client/impl/FeatureManagerImpl;
      // 671: ldc_w org/rusherhack/client/impl/Module_14C56F
      // 674: checkcast java/lang/Class
      // 677: invokestatic org/rusherhack/client/impl/FeatureManagerImpl.Ɏ (Ljava/lang/Class;)Lorg/rusherhack/core/feature/IFeature;
      // 67a: checkcast org/rusherhack/client/impl/Module_14C56F
      // 67d: dup
      // 67e: astore 0
      // 67f: aload 3
      // 680: ifnull 691
      // 683: ifnull 6ce
      // 686: goto 690
      // 689: checkcast java/lang/Throwable
      // 68c: invokestatic org/rusherhack/client/impl/render/GlobalsImpl13.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 68f: athrow
      // 690: aload 0
      // 691: aload 3
      // 692: ifnull 6c5
      // 695: invokestatic org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 698: ifeq 6ce
      // 69b: goto 6a5
      // 69e: checkcast java/lang/Throwable
      // 6a1: invokestatic org/rusherhack/client/impl/render/GlobalsImpl13.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 6a4: athrow
      // 6a5: getstatic org/rusherhack/client/impl/render/GlobalsImpl13.Ҟ Lnet/minecraft/class_6367;
      // 6a8: invokedynamic accept ()Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, org/rusherhack/client/impl/render/GlobalsImpl13.lambda$draw$6 (Lnet/minecraft/class_1011;)V, (Lnet/minecraft/class_1011;)V ]
      // 6ad: astore 55
      // 6af: checkcast net/minecraft/class_276
      // 6b2: aload 55
      // 6b4: checkcast java/util/function/Consumer
      // 6b7: invokestatic net/minecraft/class_318.method_1663 (Lnet/minecraft/class_276;Ljava/util/function/Consumer;)V
      // 6ba: aload 0
      // 6bb: goto 6c5
      // 6be: checkcast java/lang/Throwable
      // 6c1: invokestatic org/rusherhack/client/impl/render/GlobalsImpl13.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 6c4: athrow
      // 6c5: bipush 3
      // 6c6: bipush 4
      // 6c7: iand
      // 6c8: bipush 1
      // 6c9: dup
      // 6ca: pop2
      // 6cb: invokestatic org/rusherhack/client/api/feature/module/ToggleableModule.setToggled (Z)V
      // 6ce: return
      // try (240 -> 280): 307 java/lang/Throwable
      // try (280 -> 298): 307 java/lang/Throwable
      // try (316 -> 318): 321 java/lang/Throwable
      // try (196 -> 280): 336 java/lang/Throwable
      // try (280 -> 328): 336 java/lang/Throwable
      // try (345 -> 347): 350 java/lang/Throwable
      // try (433 -> 528): 538 java/lang/Throwable
      // try (547 -> 549): 552 java/lang/Throwable
      // try (583 -> 696): 706 java/lang/Throwable
      // try (715 -> 717): 720 java/lang/Throwable
   }

   static {
      int var10002 = 4 ^ 5;
      Snippet[] var10000 = new Snippet[4 ^ 5];
      int var40 = 1;
      var40 = 3 >> 2;
      boolean var10004 = true;
      var10000[var40] = RenderPipelines.MATRICES_PROJECTION_SNIPPET;
      RenderPipeline.builder(var10000);
      String var26 = CommandProcessingSink.$(";\u0014'\u0015,\u0003=\b9\u0014f\u0001(\u0002:\u0005!\u0003&\u0004.\u0019");
      Builder.withVertexShader(Identifier.fromNamespaceAndPath("rusherhack", var26));
      class_5596 var27 = class_5596.QUADS;
      Builder.withVertexFormat(DefaultVertexFormat.POSITION, var27);
      String var28 = Pair.$(":L&M-[<P8LgF=]$@&L");
      Builder.withFragmentShader(Identifier.fromNamespaceAndPath("rusherhack", var28));
      Builder.withSampler(CommandProcessingSink.$("\u0018$\u0010.\u0014"));
      String var10005 = Pair.$("f=]$@&L\u001dG!O'[%Z");
      UniformType var29 = UniformType.UNIFORM_BUFFER;
      Builder.withUniform(var10005, var29);
      int var10006 = 2 & 5;
      boolean var10008 = true;
      Builder.withCull((var10006 != 0));
      int var10007 = 2 & 5;
      boolean var10009 = true;
      Builder.withDepthWrite((var10007 != 0));
      Builder.withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST);
      Builder.withShaderDefine(CommandProcessingSink.$("\u0006$\u001d=\u0000?\f.\u001f4\u001b%\u00002\b="));
      String var30 = Pair.$("8@8L$@&L;\u0006'\\<E!G-v>L:]!J)E");
      Builder.withLocation(Identifier.fromNamespaceAndPath("rusherhack", var30));
      int var10013 = 4 ^ 5;
      Snippet[] var10011 = new Snippet[4 ^ 5];
      int var42 = 1;
      var42 = 3 >> 2;
      boolean var10015 = true;
      var10011[var42] = RenderPipelines.MATRICES_PROJECTION_SNIPPET;
      RenderPipeline.builder(var10011);
      String var31 = CommandProcessingSink.$(";\u0014'\u0015,\u0003=\b9\u0014f\u0001(\u0002:\u0005!\u0003&\u0004.\u0019");
      Builder.withVertexShader(Identifier.fromNamespaceAndPath("rusherhack", var31));
      class_5596 var32 = class_5596.QUADS;
      Builder.withVertexFormat(DefaultVertexFormat.POSITION, var32);
      String var33 = Pair.$(":L&M-[<P8LgF=]$@&L");
      Builder.withFragmentShader(Identifier.fromNamespaceAndPath("rusherhack", var33));
      Builder.withSampler(CommandProcessingSink.$("\u0018$\u0010.\u0014"));
      Builder.withSampler(Pair.$("O!E$`%H/L"));
      String var10017 = CommandProcessingSink.$("><\u0005%\u0018'\u0014\u001c\u001f \u0017&\u0003$\u0002");
      UniformType var34 = UniformType.UNIFORM_BUFFER;
      Builder.withUniform(var10017, var34);
      int var10018 = 3 ^ 3;
      boolean var10020 = true;
      Builder.withCull((var10018 != 0));
      int var10019 = 3 ^ 3;
      boolean var10021 = true;
      Builder.withDepthWrite((var10019 != 0));
      Builder.withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST);
      String var35 = Pair.$("Y!Y-E!G-ZgF=]$@&L");
      Builder.withLocation(Identifier.fromNamespaceAndPath("rusherhack", var35));
      int var10024 = 2 ^ 3;
      Snippet[] var10022 = new Snippet[2 ^ 3];
      int var44 = 1;
      var44 = 3 >> 2;
      boolean var10026 = true;
      var10022[var44] = RenderPipelines.MATRICES_PROJECTION_SNIPPET;
      RenderPipeline.builder(var10022);
      Builder.withVertexShader(CommandProcessingSink.$("\u0012&\u0003,^;\u0014'\u0015,\u0003=\b9\u0014\u0016\u001e<\u0005%\u0018'\u0014"));
      Builder.withFragmentShader(Pair.$("J'[-\u0006:L&M-[<P8L\u0017F=]$@&L"));
      Builder.withSampler(CommandProcessingSink.$("\u001a\u0010$\u0001%\u0014;A"));
      int var10028 = 3 & 5;
      Builder.withDepthWrite(true & true);
      Builder.withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST);
      class_5596 var36 = class_5596.QUADS;
      Builder.withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, var36);
      String var37 = Pair.$("8@8L$@&L;\u0006'\\<E!G-v,L8] v+\\$E");
      Builder.withLocation(Identifier.fromNamespaceAndPath("rusherhack", var37));
      int var10032 = 3 & 5;
      Snippet[] var10030 = new Snippet[3 & 5];
      int var46 = 1;
      var46 = 2 & 5;
      boolean var10034 = true;
      var10030[var46] = RenderPipelines.MATRICES_PROJECTION_SNIPPET;
      RenderPipeline.builder(var10030);
      Builder.withVertexShader(CommandProcessingSink.$("\u0012&\u0003,^;\u0014'\u0015,\u0003=\b9\u0014\u0016\u001e<\u0005%\u0018'\u0014"));
      Builder.withFragmentShader(Pair.$("J'[-\u0006:L&M-[<P8L\u0017F=]$@&L"));
      Builder.withSampler(CommandProcessingSink.$("\u001a\u0010$\u0001%\u0014;A"));
      int var10036 = 5 >> 2;
      Builder.withDepthWrite((5 >> 2 != 0));
      Builder.withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST);
      class_5596 var38 = class_5596.QUADS;
      Builder.withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, var38);
      int var10037 = 3 >> 2;
      boolean var10039 = true;
      Builder.withCull((var10037 != 0));
      String var39 = Pair.$("Y!Y-E!G-ZgF=]$@&L\u0017M-Y<A\u0017G'v+\\$E");
      Builder.withLocation(Identifier.fromNamespaceAndPath("rusherhack", var39));
      new TextureTarget();
      CommandProcessingSink.$("\u0003<\u0002!\u0014;\u0019(\u0012\".&\u0004=\u001d \u001f,.=\u0010;\u0016,\u0005");
      Window var10043 = Minecraft.getWindow();
      int var10044 = Window.getWidth();
      Minecraft var10045 = Globals.mc;
      Window var10046 = Minecraft.getWindow();
      int var10047 = Window.getHeight();
      int var10050 = 3 >> 1;
      this(var10045, (int)var10046, var10047, (3 >> 1 != 0));
      member_049E = var10043;
      new TextureTarget();
      Pair.$(":\\;A-[ H+B\u0017F=]$@&L\u0017])[/L<\u001b");
      Window var48 = Minecraft.getWindow();
      int var10048 = Window.getWidth();
      Minecraft var10049 = Globals.mc;
      Window var49 = Minecraft.getWindow();
      int var10051 = Window.getHeight();
      int var10054 = 2 ^ 3;
      this(var10049, (int)var49, var10051, true ^ true);
      member_0214 = var48;
      new TextureTarget();
      CommandProcessingSink.$("\u0003<\u0002!\u0014;\u0019(\u0012\".&\u0004=\u001d \u001f,._q\u0018:\u0018+\u001d,.=\u0010;\u0016,\u0005");
      Window var50 = Minecraft.getWindow();
      int var10052 = Window.getWidth();
      Minecraft var10053 = Globals.mc;
      Window var51 = Minecraft.getWindow();
      int var10055 = Window.getHeight();
      int var10058 = 3 & 5;
      this(var10053, (int)var51, var10055, true & true);
      ScaledElementBaseImpl = var50;
      List.add(member_04A3);
      List.add(field_01F8);
      List.add(member_0172);
      List.add(sunProtectionSlot);
   }

   private void BooleanSetting$6(SubmitNodeCollection var1, Render$23 var2) {
      Render$23 var17 = var2;
      Minecraft.renderBuffers();
      RenderBuffers.bufferSource();
      Minecraft var10008 = Globals.mc;
      RenderBuffers var10009 = Minecraft.renderBuffers();
      class_4598 var9 = RenderBuffers.crumblingBufferSource();
      RenderBuffers var10 = var10009;
      Minecraft var11 = var10008;
      ModelFeatureRenderer.render((SubmitNodeCollection)var17, (class_4598)var11, (OutlineBufferSource)var10, var9);
      Minecraft.renderBuffers();
      RenderBuffers.bufferSource();
      Minecraft var10012 = Globals.mc;
      RenderBuffers var10013 = Minecraft.renderBuffers();
      class_4598 var12 = RenderBuffers.crumblingBufferSource();
      RenderBuffers var13 = var10013;
      Minecraft var14 = var10012;
      ModelPartFeatureRenderer.render((SubmitNodeCollection)var17, (class_4598)var14, (OutlineBufferSource)var13, var12);
      var10013 = Minecraft.renderBuffers();
      class_4598 var10014 = RenderBuffers.bufferSource();
      Render$23 var15 = var17;
      class_4598 var16 = var10014;
      ItemFeatureRenderer.render((SubmitNodeCollection)var10013, var16, var15);
   }

   public OutlineBufferSource member_021B() {
      return this.Rusherhack$6;
   }

   @Subscribe
   private static void member_03D1(EventResizeDisplay var0) {
      Window var4 = Minecraft.getWindow();
      Window.getWidth();
      TextureTarget.resize((int)var4, Window.getHeight());
      Window.getWidth();
      TextureTarget.resize((int)var4, Window.getHeight());
      Window.getWidth();
      TextureTarget.resize((int)var4, Window.getHeight());
   }

   @Subscribe
   private void C_00E3(EventResizeDisplay var1) {
      GlobalsImpl13 var9 = this;
      int var8 = 2 ^ 3;
      var9.U = (var8 != 0);
   }

   public GlobalsImpl13(boolean var1) {
      GlobalsImpl13 var17 = this;
      Render$21.EventCancellableImpl2();
      int var10006 = 3 ^ 3;
      int var10009 = 3 & 5;
      Object var10011 = null;
      super();
      var17.member_011E = new ModelFeatureRenderer();
      var17.JsonConfigurationImpl = new ModelPartFeatureRenderer();
      var17.Module_812704 = new TextFeatureRenderer();
      var17.member_0554 = new ItemFeatureRenderer();
      var17.member_01A6 = new CustomFeatureRenderer();
      var17.member_04A6 = new BlockFeatureRenderer();
      var17.Rusherhack$6 = new Render$23();
      var17.member_02A7 = new Render$23(member_042C);
      DynamicUniformStorage var10019 = new DynamicUniformStorage();
      String var10021 = Pair.$("\u001a\\;A-[\u0000H+Bhf=]$@&Lh|\nf");
      Std140SizeCalculator var10022 = new Std140SizeCalculator();
      Std140SizeCalculator var10023 = Std140SizeCalculator.putVec2();
      Std140SizeCalculator var10024 = Std140SizeCalculator.putInt();
      Std140SizeCalculator var10025 = Std140SizeCalculator.putFloat();
      Std140SizeCalculator var10026 = Std140SizeCalculator.putInt();
      Std140SizeCalculator var10027 = Std140SizeCalculator.putInt();
      Std140SizeCalculator var10028 = Std140SizeCalculator.putInt();
      Std140SizeCalculator var10029 = Std140SizeCalculator.putInt();
      Std140SizeCalculator var10030 = Std140SizeCalculator.putInt();
      Std140SizeCalculator var10031 = Std140SizeCalculator.putFloat();
      Std140SizeCalculator var10032 = Std140SizeCalculator.putFloat();
      int var10033 = Std140SizeCalculator.get();
      int var10036 = 3 >> 1;
      this(var10032, var10033, 3 >> 1);
      var10029.C_022D = var10030;
      DynamicUniformStorage var22 = ((GlobalsImpl13)var10028).C_022D;
      int var23 = 3 >> 2;
      boolean var24 = true;
      boolean var25 = true;
      var25 = true;
      int var10035 = 5 >> 3;
      int var10037 = 1;
      var10037 = 3 ^ 3;
      boolean var10040 = true;
      int var10039 = 5 >> 3;
      boolean var10041 = true;
      GpuBufferSlice var9 = DynamicUniformStorage.writeUniform(
         new Render$12(0.0F, 0.0F, (var23 != 0), 0.0F, var10037, (var10037 != 0), var10035, (var10037 != 0), (var10039 != 0), 0.0F, 0.0F)
      );
      ((GlobalsImpl13)var22).member_019F = var9;
      Std140SizeCalculator var10 = var10027;
      ((GlobalsImpl13)var10026).ListHudElement$ListItem$4 = var10;
      Std140SizeCalculator var11 = var10025;
      ((GlobalsImpl13)var10024).Module_45F40C = var11;
      Std140SizeCalculator var12 = var10023;
      ((GlobalsImpl13)var10022).ColorSetting$7 = var12;
      boolean var20 = true;
      String var13 = var10021;
      ((GlobalsImpl13)var10019).U = (boolean)var13;
      boolean var19 = true;
      DynamicUniformStorage var14 = var10019;
      var17.member_021C = (boolean)var14;
      boolean var18 = true;
      GlobalsImpl13 var15 = var17;
      var17.field_0295 = (boolean)var15;
      String var10018 = CommandProcessingSink.$("\u0016<\u0018");
      int var21 = 4 ^ 5;
      ((GlobalsImpl13)null).member_0126 = new CachedOrthoProjectionMatrixBuffer(var10018, 1000.0F, 11000.0F, true ^ true);
      EventBus var10015 = RusherhackImpl49.field_054E;
      EventBus.subscribe(var17);
      EventBus var16 = var10015;
      var17.member_021C = (boolean)var16;
      Object var4 = null;
      if (!Setting.ResizeableWindowImpl3()) {
         Render$21.member_01F1("UJywy");
      }
   }

   private static RenderType member_0172(String var0, Identifier var1, boolean var2, OutputTarget var3, RenderPipeline var4, RenderPipeline var5) {
      RenderPipeline var14 = var5;
      RenderSetup.builder(var2 ? var4 : var14);
      String var10002 = CommandProcessingSink.$("\u001a\u0010$\u0001%\u0014;A");
      Identifier var12 = var1;
      class_12248.a(var10002, var12);
      class_12248.setOutputTarget(var3);
      class_12248 var10004 = class_12248.setOutline(class_4750.IS_OUTLINE);
      RenderSetup var13 = class_12248.createRenderSetup();
      return RenderType.create((String)var10004, var13);
   }

   private static Throwable keyCodec(Throwable var0) {
      return var0;
   }

   private static String keyCodec(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            int var6 = (char)((char)(var5 & 31) << 6);
            var5 = var0[++var4];
            var6 = (char)(var6 | (char)(var5 & 63));
            var3[var1++] = (char)var6;
         } else if (var4 < var2 - 2) {
            int var12 = (char)((char)(var5 & 15) << '\f');
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63) << 6);
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63));
            var3[var1++] = (char)var12;
         }
      }

      return new String(var3, 0, var1);
   }
}
