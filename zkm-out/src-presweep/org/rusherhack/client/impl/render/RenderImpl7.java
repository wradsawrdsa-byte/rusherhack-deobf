package org.rusherhack.client.impl.render;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140SizeCalculator;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat.class_5595;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.function.Consumer;
import java.util.function.Supplier;
import net.minecraft.class_1011;
import net.minecraft.class_1041;
import net.minecraft.class_11280;
import net.minecraft.class_12137;
import net.minecraft.class_276;
import net.minecraft.class_310;
import net.minecraft.class_318;
import net.minecraft.class_6367;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.screen.EventResizeDisplay;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.BufferUtils;
import org.rusherhack.client.impl.Module_14C56F;
import org.rusherhack.client.impl.FeatureManagerImpl;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.setting.Setting;

public final class RenderImpl7 {
   public static RenderImpl7 RusherhackImpl49;
   private int Rusherhack$26;
   private static final int Ԗ;
   private final class_12137 PopupWindow$6;
   private ByteBuffer Ƴ;
   private ByteBuffer Module_1AAE58;
   private final class_11280<Render$2> Module_76BBAF;
   private final class_6367 C_03DA;
   private boolean T;
   private int С;
   private final class_6367 Ġ;
   private static boolean F;
   private static final Map d = new HashMap(13);

   public void Render$29(class_276 var1, class_276 var2) {
      class_276 var17 = var1;
      RenderSystem.getDevice();
      GpuDevice.createCommandEncoder();
      class_276.method_30277();
      GpuTexture var10005 = class_276.method_30277();
      boolean var10007 = true;
      var10007 = true;
      int var10006 = 3 >> 2;
      int var10008 = 1;
      var10008 = 2 & 5;
      boolean var10011 = true;
      int var10010 = 2 & 5;
      boolean var10012 = true;
      int var9 = var17.field_1481;
      int var10 = var17.field_1482;
      int var11 = var10010;
      int var12 = var10008;
      int var13 = var10006;
      int var14 = var10008;
      int var15 = var10008;
      GpuTexture var16 = var10005;
      CommandEncoder.copyTextureToTexture((GpuTexture)var2, var16, var15, var14, var13, var12, var11, var10, var9);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public void ʑ(class_276 var1, class_276 var2, float var3, float var4) {
      boolean var7;
      label67: {
         var7 = Module_A8B988();
         var28 = var4;
         var32 = this;
         int var33 = var32.T;
         if (!var7) {
            if (var32.T) {
               Ż();
            }

            if (var7) {
               break label67;
            }

            var33 = var32.С;
         }

         if (var33 <= 0) {
            return;
         }

         class_6367 var15 = var32.C_03DA;
         Render$29(var1, var15);
      }

      GpuBuffer var8 = VertexFormat.uploadImmediateVertexBuffer(ByteBuffer.asReadOnlyBuffer());
      GpuBuffer var9 = VertexFormat.uploadImmediateIndexBuffer(ByteBuffer.asReadOnlyBuffer());
      GpuBufferSlice var31 = class_11280.method_71102(new Render$2(var1.field_1482, var1.field_1481, var3, var28));
      RenderSystem.getDevice();
      GpuDevice.createCommandEncoder();
      Object _unused = () -> CommandProcessingSink.$("#<\u0002!\u0014;9(\u0012\"Q\u000b\u001d<\u0003");
      class_6367 var10009 = var32.C_03DA;
      GpuTextureView var10010 = class_6367.method_71639();
      OptionalInt var10011 = OptionalInt.empty();
      OptionalDouble var16 = OptionalDouble.empty();
      Object var17 = null;
      OptionalInt var18 = var10011;
      GpuTextureView var19 = var10010;
      RenderPass var29 = CommandEncoder.createRenderPass((Supplier<String>)var10009, var19, var18, (GpuTextureView)var17, var16);

      try {
         int var35 = 3 ^ 3;
         int var10014 = 3 ^ 3;
         RenderPass.setPipeline(PipelineManager.C);
         String var10019 = CommandProcessingSink.$((String)var29);
         GpuBufferSlice var20 = var31;
         RenderPass.setUniform(var10019, var20);
         String var10018 = RenderImpl4.Module_1A2A56("\u000b\u001d<\u0003\u001c\u001f \u0017&\u0003$\u0002");
         GpuTextureView var10020 = class_276.method_71639();
         class_12137 var21 = var32.PopupWindow$6;
         GpuTextureView var22 = var10020;
         RenderPass.bindTexture((String)var1, var22, var21);
         boolean var38 = true;
         RenderPass.setVertexBuffer((int)var10018, var8);
         class_5595 var23 = class_5595.field_27373;
         RenderPass.setIndexBuffer((GpuBuffer)var29, var23);
         boolean var36 = true;
         int var10017 = 2 & 5;
         boolean var37 = true;
         int var10021 = 3 >> 1;
         RenderPass.drawIndexed((int)"q\u0018y\u0012}", var10017, var32.С, 3 >> 1);
      } catch (Throwable var27) {
         Object var34;
         label69: {
            var34 = var29;
            if (!var7) {
               if (var29 == null) {
                  throw var27;
               }

               try {
                  var34 = var29;
               } catch (Throwable var26) {
                  var34 = var26;
                  break label69;
               }
            }

            try {
               RenderPass.close();
            } catch (Throwable var25) {
               var34 = var25;
               break label69;
            }

            if (!var7) {
               throw var27;
            }
         }

         Object var30 = var34;
         Throwable.addSuppressed((Throwable)var30);
         throw var27;
      }

      if (var29 != null) {
         RenderPass.close();
      }

      class_276 var24 = var2;
      Render$29(var32.C_03DA, var24);
      class_11280.method_71100();
   }

   private int Ô(float var1, float var2) {
      float var11 = var2;
      RenderImpl7 var14 = this;
      boolean var10004 = true;
      C_04CC(20);
      class_1041 var5 = class_310.method_22683();
      var1 = var5 / class_1041.method_4486();
      float var12 = var11 - var5 / class_1041.method_4502();
      ByteBuffer.putFloat(var1 * 2.0F - 1.0F);
      ByteBuffer.putFloat(var12 * 2.0F - 1.0F);
      ByteBuffer var10009 = var14.Module_1AAE58;
      ByteBuffer.putFloat(0.0F);
      ByteBuffer.putFloat(var1);
      ByteBuffer.putFloat(var12);
      int var15 = ((RenderImpl7)var10009).Rusherhack$26;
      int var10014 = 3 & 5;
      int var10 = ((RenderImpl7)var10009).Rusherhack$26 + (3 & 5);
      ((RenderImpl7)var10009).Rusherhack$26 = var10;
      return var15;
   }

   public void C_04D1() {
      boolean var3 = Module_A8B988();
      if (this.T) {
         throw new IllegalStateException(RenderImpl4.Module_1A2A56("Y\u0019j\u0010y\u0011aUz\u0000q\u0019|\u001cv\u00128\u0017t\u0000jU\u007f\u0010w\u0018}\u0001j\f9"));
      }

      int var10002 = 2 & 5;
      int var10004 = 3 & 4;
      int var8 = 3 >> 1;
      this.T = (var8 != 0);
      boolean var10006 = true;
      int var9 = var10004;
      this.Rusherhack$26 = var9;
      boolean var11 = true;
      int var10 = var10002;
      this.С = var10;
      ByteBuffer.clear();
      ByteBuffer.clear();
   }

   public RenderImpl7() {
      Rusherhack$128();
      int var10005 = 3 & 4;
      int var10007 = 3 & 4;
      int var10009 = 3 & 4;
      super();
      boolean var10015 = true;
      ByteBuffer var8 = BufferUtils.create(20480);
      this.Module_1AAE58 = var8;
      int var10013 = 1;
      ByteBuffer var9 = BufferUtils.create(8192);
      this.Ƴ = var9;
      boolean var10011 = true;
      int var10 = var10009;
      this.T = (var10 != 0);
      boolean var19 = true;
      int var11 = var10007;
      this.Rusherhack$26 = var11;
      boolean var18 = true;
      int var12 = var10005;
      this.С = var12;
      new class_6367();
      CommandProcessingSink.$("#<\u0002!\u0014;9(\u0012\"Q\u000b\u001d<\u0003i@");
      class_310 var10008 = Globals.mc;
      class_1041 var20 = class_310.method_22683();
      int var10010 = class_1041.method_4489();
      class_310 var21 = Globals.mc;
      class_1041 var10012 = class_310.method_22683();
      var10013 = class_1041.method_4506();
      int var10014 = 5 >> 3;
      int var10016 = 1;
      this(var21, (int)var10012, var10013, (var10014 != 0));
      var10008.Ġ = var20;
      new class_6367();
      RenderImpl4.Module_1A2A56("J\u0000k\u001d}\u0007P\u0014{\u001e87t\u0000jU*");
      class_310 var22 = Globals.mc;
      var10012 = class_310.method_22683();
      var10013 = class_1041.method_4489();
      class_310 var31 = Globals.mc;
      class_1041 var34 = class_310.method_22683();
      var10016 = class_1041.method_4506();
      int var10017 = 2 & 5;
      boolean var10019 = true;
      this(var31, (int)var34, var10016, (var10017 != 0));
      var22.C_03DA = var10012;
      GpuDevice var23 = RenderSystem.getDevice();
      AddressMode var26 = AddressMode.CLAMP_TO_EDGE;
      AddressMode var29 = AddressMode.CLAMP_TO_EDGE;
      FilterMode var32 = FilterMode.LINEAR;
      FilterMode var35 = FilterMode.LINEAR;
      var10016 = 2 ^ 3;
      int var10018 = 2 ^ 3;
      OptionalDouble var13 = OptionalDouble.empty();
      int var14 = var10016;
      FilterMode var15 = var35;
      FilterMode var16 = var32;
      AddressMode var17 = var29;
      var23.PopupWindow$6 = GpuDevice.createSampler(var26, var17, var16, var15, var14, var13);
      class_11280 var24 = new class_11280();
      String var30 = CommandProcessingSink.$("#<\u0002!\u0014;9(\u0012\"Q\u000b\u001d<\u0003i$\u000b>");
      Std140SizeCalculator var33 = new Std140SizeCalculator();
      Std140SizeCalculator var36 = Std140SizeCalculator.putVec2();
      Std140SizeCalculator var39 = Std140SizeCalculator.putVec2();
      var10017 = Std140SizeCalculator.get();
      int var10020 = 3 & 5;
      this(var39, var10017, 3 & 5);
      var30.Module_76BBAF = var33;
      class_11280 var3 = var24;
      EventBus.subscribe(this);
      if (var3 == false) {
         Setting.Ǭ(true);
      }
   }

   private void e(int var1) {
      boolean var4 = Rusherhack$128();
      int var11 = var1;
      RenderImpl7 var13 = this;
      if (var4 && ByteBuffer.remaining() < var11) {
         ByteBuffer var10003 = var13.Ƴ;
         int var12 = ByteBuffer.position();
         ByteBuffer var10004 = ((RenderImpl7)var10003).Ƴ;
         ByteBuffer var10005 = var13.Ƴ;
         int var9 = (int)(ByteBuffer.capacity() * 1.5);
         ByteBuffer var10 = BufferUtils.resize(var10005, var9);
         ((RenderImpl7)var10004).Ƴ = var10;
         ByteBuffer.position(var12);
      }
   }

   public void Դ(int var1) {
      int var9 = var1;
      class_276 var10002 = class_310.method_1522();
      int var8 = var9;
      ц(var10002, var8);
   }

   public void ц(class_276 var1, int var2) {
      boolean var5 = Rusherhack$128();
      RenderImpl7 var6 = this;
      int var10000 = 2 & 5;
      RenderImpl7 var10001 = var6;
      class_6367 var11 = var6.Ġ;
      Render$29(var1, var11);
      boolean var10003 = true;
      this = var6;

      do {
         if (!(var10001 < var2)) {
            class_276 var18 = var1;
            Render$29(var6.Ġ, var18);
            break;
         }

         var10001 = var6;
         float var12 = 0.0F;
         float var13 = 1.0F;
         class_6367 var14 = var6.Ġ;
         ʑ(var6.Ġ, var14, var13, var12);
         this++;
         float var15 = 1.0F;
         float var16 = 0.0F;
         class_6367 var17 = var6.Ġ;
         ʑ(var6.Ġ, var17, var16, var15);
      } while (var5);

      org.rusherhack.client.RusherhackImpl49.Ū();
      Module_14C56F var21;
      if (!var5 || (var21 = FeatureManagerImpl.Ɏ(Module_14C56F.class)) != null) {
         if (var5) {
            if (!ToggleableModule.isToggled()) {
               return;
            }

            class_6367 var10005 = var6.Ġ;
            Consumer var19 = var0 -> {
               try {
                  class_1011.method_4325(new File(RenderImpl4.Module_1A2A56("z\u0019m\u00075\u0006{\u0007}\u0010v\u0006p\u001al[h\u001b\u007f")));
               } catch (IOException var9) {
                  String var10001x = CommandProcessingSink.$("\u000f\u0010 \u001d,\u0015i\u0005&Q:\u0010?\u0014i\u0002*\u0003,\u0014'\u0002!\u001e=P");
                  int var10004 = 5 >> 2;
                  Object[] var10002 = new Object[5 >> 2];
                  int var10 = 1;
                  var10 = 5 >> 3;
                  boolean var10006 = true;
                  var10002[var10] = var9;
                  Object[] var8 = var10002;
                  ILog.error(var10001x, var8);
               }
            };
            class_318.method_1663(var10005, var19);
         }

         int var22 = 5 >> 3;
         boolean var10007 = true;
         ToggleableModule.setToggled((var22 != 0));
      }
   }

   private void C_04CC(int var1) {
      boolean var4 = Module_A8B988();
      int var11 = var1;
      RenderImpl7 var13 = this;
      if (!var4 && ByteBuffer.remaining() < var11) {
         ByteBuffer var10003 = var13.Module_1AAE58;
         int var12 = ByteBuffer.position();
         ByteBuffer var10004 = ((RenderImpl7)var10003).Module_1AAE58;
         ByteBuffer var10005 = var13.Module_1AAE58;
         int var9 = (int)(ByteBuffer.capacity() * 1.5);
         ByteBuffer var10 = BufferUtils.resize(var10005, var9);
         ((RenderImpl7)var10004).Module_1AAE58 = var10;
         ByteBuffer.position(var12);
      }
   }

   @Subscribe
   private void ResizeableHudElementImpl4(EventResizeDisplay var1) {
      class_1041 var2 = class_310.method_22683();
      class_1041.method_4489();
      class_6367.method_1234((int)var2, class_1041.method_4506());
      class_1041.method_4489();
      class_6367.method_1234((int)var2, class_1041.method_4506());
   }

   private void Module_14C56F(int... var1) {
      int[] var12 = var1;
      RenderImpl7 var14 = this;
      boolean var10003 = true;
      e(4 * var12.length);
      int[] var13;
      int var4 = (var13 = var12).length;
      ByteBuffer var10001 = 3 ^ 3;
      var10003 = true;
      ByteBuffer var5 = var10001;

      while (var10001 < var4) {
         int var6 = var13[var5];
         var10001 = var14.Ƴ;
         ByteBuffer.putInt(var6);
         int var10005 = 3 >> 1;
         int var10007 = 3 >> 1;
         var5++;
         int var11 = var14.С + var10005;
         var14.С = var11;
      }
   }

   public void Ż() {
      int var10002 = 3 & 4;
      boolean var10004 = true;
      int var7 = var10002;
      this.T = (var7 != 0);
      ByteBuffer.flip();
      ByteBuffer.flip();
   }

   public void Rusherhack$57(float var1, float var2, float var3, float var4) {
      float var9 = var2;
      Rusherhack$128();
      int var8 = Ô(var1, var9);
      int var11 = Ô(var1, var4);
      int var10 = Ô(var3, var9);
      int var12 = Ô(var3, var4);
      int var10008 = 1;
      int[] var10006 = new int[6];
      var10008 = true;
      var10008 = 5 >> 3;
      int var10010 = 1;
      var10006[var10008] = var8;
      var10010 = 3 & 5;
      var10006[3 & 5] = var11;
      boolean var16 = true;
      var10006[2] = var10;
      var16 = true;
      var10006[3] = var11;
      var16 = true;
      var10006[4] = var10;
      var16 = true;
      var10006[5] = var12;
      Module_14C56F(var10006);
   }

   public static String C_022D(String var0) {
      String var5 = var0;
      int var10000 = (3 ^ 5) << 3 ^ 3 ^ 5;
      int var10001 = 3 << 3 ^ 2 ^ 5;
      int var10002 = 2 << 3;
      String var9;
      String var10003 = var9 = var5;
      int var10004 = String.length();
      int var10005 = (int)(new char[var10004]);
      boolean var10007 = true;
      Object var7;
      Object var12 = var7 = var10004 - (5 >> 2);
      char[] var3 = (char[])var10005;
      String var6 = var10003;
      var10001 = (int)var12;
      int var4 = var10002;

      while (var10001 >= 0) {
         var10001 = (int)var3;
         var10002 = (int)var7;
         var10004 = String.charAt((int)var7);
         var7--;
         ((Object[])var10002)[var9] = (char)(var10004 ^ var4);
         if (var7 < 0) {
            break;
         }

         var10004 = (int)(var7--);
         ((Object[])var10004)[var9] = (char)(String.charAt(var10004) ^ var6);
      }

      return new String(var3);
   }

   public static void ColorSetting$10(boolean var0) {
      F = var0;
   }

   public static boolean Module_A8B988() {
      return F;
   }

   public static boolean Rusherhack$128() {
      boolean var0 = Module_A8B988();
      return !var0;
   }

   static {
      ColorSetting$10(false);
   }

   private static Throwable a(Throwable var0) {
      return var0;
   }

   private static String a(byte[] var0) {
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
