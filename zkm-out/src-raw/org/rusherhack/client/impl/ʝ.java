package org.rusherhack.client.impl;

import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_315;
import net.minecraft.class_5498;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.render.IMixinCamera;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.events.game.ϗ;
import org.rusherhack.client.impl.events.game.render.խ;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.animation.Easing;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.MathUtils;

public final class ʝ extends ToggleableModule {
   private final EnumSetting<Ƌ> ҭ;
   private class_5498 I;
   private final EnumSetting<Ҩ> Z = new EnumSetting<>(BlockReference.$(";$\u000f0\u000b"), Ҩ.HOLD);
   private final Animation Γ;
   private float у;
   private float η;
   private final BooleanSetting ʏ;
   private final BooleanSetting ĳ;
   private boolean կ;
   private static final long a = 6496802565184L;
   private static final Map e = new HashMap(13);
   private static final long f;

   @Subscribe
   private void ґ(EventUpdate var1) {
      String var4 = Ͱ.Շ();
      ʝ var6 = this;
      class_5498 var5;
      class_5498 var10001 = var5 = ((Ƌ)Setting.getValue()).cameraType;
      if (var4 != null) {
         if (var10001 != null) {
            class_315.method_31043(var5);
         }

         Setting.getValue();
      }

      org.rusherhack.client.џ var10002 = Ҩ.equals(Ҩ.HOLD);
      if (var4 != null) {
         if (var10002 == false) {
            return;
         }

         var10002 = org.rusherhack.client.џ.π;
         org.rusherhack.client.џ.ӡ();
         BindManagerBase.getBindRegistry();
         IKey var10005 = (IKey)Object2ObjectMap.get(var6);
         IKey.isKeyDown();
      }

      if (var10002 == false) {
         ToggleableModule.toggle();
      }
   }

   @Override
   public void onEnable() {
      String var3 = Ͱ.Շ();
      ʝ var4 = this;
      Object var10000 = Globals.mc.field_1724;
      if (var3 != null) {
         if (Globals.mc.field_1724 == null) {
            return;
         }

         var10000 = var4;
         class_746 var10003 = Globals.mc.field_1724;
         float var9 = class_746.method_36454();
         ((ʝ)var10003).η = var9;
         var10003 = Globals.mc.field_1724;
         float var10 = class_746.method_36455();
         ((ʝ)var10003).у = var10;
         Setting.getValue();
      }

      label36: {
         label45: {
            class_5498 var13 = var12 = ((Ƌ)var10000).cameraType;
            if (var3 != null) {
               if (var13 == null) {
                  return;
               }

               class_315 var10002 = Globals.mc.field_1690;
               class_5498 var11 = class_315.method_31044();
               ((ʝ)var10002).I = var11;
               if (var3 == null) {
                  break label45;
               }
            }

            if (!class_5498.method_31034()) {
               break label36;
            }
         }

         Animation.restart();
         Animation.play();
      }

      class_315.method_31043(var12);
   }

   @Subscribe
   private void ȳ(ϗ var1) {
      String var4 = Ͱ.Շ();
      ϗ var18 = var1;
      ʝ var19 = this;
      ϗ var20 = var19.կ;
      if (var4 != null) {
         if (var19.կ) {
            return;
         }

         var20 = var18;
         ϗ.ҭ();
         class_1297.equals(Globals.mc.field_1724);
      }

      if (var20 != false) {
         double var5;
         ʝ var21;
         label38: {
            int var10006 = 2 ^ 3;
            EventCancellable.setCancelled(true ^ true);
            var5 = ϗ.Ԡ();
            double var7 = ϗ.Ȭ();
            Boolean var10004 = (Boolean)Setting.getValue();
            var21 = Boolean.booleanValue();
            if (var4 != null) {
               if (var21 == 0) {
                  var21 = var19;
                  float var13 = (float)(var19.η + var7 * 0.15);
                  var19.η = var13;
                  break label38;
               }

               var21 = var19;
               var10006 = 3 >> 2;
               int var14 = 5 >> 2;
               var19.կ = (var14 != 0);
               class_746 var10007 = Globals.mc.field_1724;
               class_746.method_5872(ϗ.Ȭ(), 0.0);
               boolean var10010 = true;
               ϗ var15 = var18;
               ((ʝ)var10007).կ = (boolean)var15;
               double var24;
               int var23 = (var24 = Math.abs(var7) / Math.abs(var5) - 0.5) == 0.0 ? 0 : (var24 < 0.0 ? -1 : 1);
            }

            if (var21 > 0) {
               return;
            }

            var21 = var19;
         }

         float var16 = (float)(var19.у + var5 * 0.15);
         var21.у = var16;
         float var17 = MathUtils.clamp(var19.у, -90.0F, 90.0F);
         var19.у = var17;
      }
   }

   @Subscribe
   private void Ű(org.rusherhack.client.impl.events.game.render.É var1) {
      String var4 = Ͱ.Շ();
      org.rusherhack.client.impl.events.game.render.É var5 = var1;
      if (var4 != null) {
         Boolean var10001 = (Boolean)Setting.getValue();
         if (!Boolean.booleanValue()) {
            return;
         }
      }

      Animation.get();
      org.rusherhack.client.impl.events.game.render.É.Ξ((float)(var5 * org.rusherhack.client.impl.events.game.render.É.ͳ()));
   }

   @Override
   public void onDisable() {
      String var3 = Ͱ.Շ();
      if (Globals.mc.field_1724 != null) {
         Object var10000 = this;
         if (var3 != null) {
            if (this.I == null) {
               return;
            }

            var10000 = Globals.mc.field_1690;
            class_315.method_31043(this.I);
         }

         Object var8 = null;
         ((ʝ)var10000).I = (class_5498)var8;
      }
   }

   @Subscribe
   private void Ʉ(խ var1) {
      ʝ var2 = this;
      IMixinCamera var10001 = (IMixinCamera)org.rusherhack.client.impl.events.game.render.ǉ.á();
      IMixinCamera.invokeSetRotation(var2.η, var2.у);
   }

   public ʝ() {
      super(
         BlockReference.$("\u0011\u001c2\u000b\u001b\u00018\u0005"),
         org.rusherhack.client.impl.Ω.U("gsJpQl\u0006fIj\u0006kI?JpIt\u0006~TpSqB?@mCzJf\u0006hOkNpSk\u0006|N~HxOqA?_pSm\u0006rIiOqA?BvTzEkOpH"),
         ModuleCategory.RENDER
      );
      this.ҭ = new EnumSetting<>(org.rusherhack.client.impl.Ω.U("\\GrCmG"), Ƌ.THIRD_PERSON);
      String var10003 = BlockReference.$("\u0004\u00038\u0001#\u0006");
      int var10006 = 2 ^ 3;
      (new BooleanSetting(var10003, true ^ true)).ʏ = BooleanSetting.setVisibility(() -> {
         if (Setting.getValue() == Ƌ.THIRD_PERSON) {
            int var1 = 5 >> 2;
            return (5 >> 2 != 0);
         } else {
            boolean var10003x = true;
            return false;
         }
      });
      int var10002 = 4;
      int var10004 = 3 & 5;
      var10006 = 5 >> 3;
      int var10009 = 2 & 5;
      String var10015 = org.rusherhack.client.impl.Ω.U("iqJfvvR|N");
      int var10016 = 3 & 4;
      boolean var10018 = true;
      this.ĳ = new BooleanSetting(var10015, Boolean.valueOf((var10016 != 0)));
      Object var7 = null;
      this.I = (class_5498)var7;
      boolean var10011 = true;
      int var8 = var10009;
      this.կ = (var8 != 0);
      (new Animation(Easing.EASE_OUT, f)).Γ = Animation.play();
      int var12 = 1;
      Module.setNotify((boolean)this);
      boolean var10008 = true;
      Module.setDrawn((var10006 != 0));
      int var10007 = 1;
      Setting[] var10005 = new Setting[this];
      var10007 = true;
      var10007 = 3 & 4;
      var12 = true;
      var10005[var10007] = this.Z;
      var12 = 2 ^ 3;
      var10005[2 ^ 3] = this.ҭ;
      boolean var15 = true;
      var10005[2] = this.ʏ;
      var15 = true;
      var10005[3] = this.ĳ;
      Module.registerSettings(var10005);
   }

   static {
      long var5 = a ^ 126496992830177L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = -1068148713499650640L;
      int var4 = (int)var0.doFinal(new byte[]{(byte)(var2 >>> 56), (byte)(var2 >>> 48), (byte)(var2 >>> 40), (byte)(var2 >>> 32), (byte)(var2 >>> 24), (byte)(var2 >>> 16), (byte)(var2 >>> 8), (byte)var2});
      long var7 = (((Object[])var4)[0] & 255L) << 56 | (((Object[])var4)[1] & 255L) << 48 | (((Object[])var4)[2] & 255L) << 40 | (((Object[])var4)[3] & 255L) << 32 | (((Object[])var4)[4] & 255L) << 24 | (((Object[])var4)[5] & 255L) << 16 | (((Object[])var4)[6] & 255L) << 8 | ((Object[])var4)[7] & 255L;
      int var10001 = -1;
      f = var7;
   }

   private static class_151 a(class_151 var0) {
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
