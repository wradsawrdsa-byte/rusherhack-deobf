package org.rusherhack.client.impl;

import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.entity.Entity;
import net.minecraft.IdentifierException;
import net.minecraft.client.Options;
import net.minecraft.client.CameraType;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.render.IMixinCamera;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.events.game.EventCancellableImpl18;
import org.rusherhack.client.impl.events.game.render.Render$17;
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

public final class Module_BC2B4C extends ToggleableModule {
   private final EnumSetting<member_018B> member_04AD;
   private CameraType I;
   private final EnumSetting<C_04A8> Z = new EnumSetting<>(BlockReference.$(";$\u000f0\u000b"), C_04A8.HOLD);
   private final Animation Render$9;
   private float Module_B6AF48;
   private float RusherhackImpl53;
   private final BooleanSetting C_028F;
   private final BooleanSetting Rusherhack$9;
   private boolean member_056F;
   private static final long keyCodec = 6496802565184L;
   private static final Map e = new HashMap(13);
   private static final long f;

   @Subscribe
   private void member_0491(EventUpdate var1) {
      String var4 = field_0370.member_0547();
      Module_BC2B4C var6 = this;
      CameraType var5;
      CameraType var10001 = var5 = ((member_018B)Setting.getValue()).cameraType;
      if (var4 != null) {
         if (var10001 != null) {
            Options.setCameraType(var5);
         }

         Setting.getValue();
      }

      org.rusherhack.client.RusherhackImpl49 var10002 = C_04A8.equals(C_04A8.HOLD);
      if (var4 != null) {
         if (var10002 == false) {
            return;
         }

         var10002 = org.rusherhack.client.RusherhackImpl49.EventCancellable$4;
         org.rusherhack.client.RusherhackImpl49.Module_A8B988();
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
      String var3 = field_0370.member_0547();
      Module_BC2B4C var4 = this;
      Object var10000 = Globals.mc.player;
      if (var3 != null) {
         if (Globals.mc.player == null) {
            return;
         }

         var10000 = var4;
         LocalPlayer var10003 = Globals.mc.player;
         float var9 = LocalPlayer.getYRot();
         ((Module_BC2B4C)var10003).RusherhackImpl53 = var9;
         var10003 = Globals.mc.player;
         float var10 = LocalPlayer.getXRot();
         ((Module_BC2B4C)var10003).Module_B6AF48 = var10;
         Setting.getValue();
      }

      label36: {
         label45: {
            CameraType var13 = var12 = ((member_018B)var10000).cameraType;
            if (var3 != null) {
               if (var13 == null) {
                  return;
               }

               Options var10002 = Globals.mc.options;
               CameraType var11 = Options.getCameraType();
               ((Module_BC2B4C)var10002).I = var11;
               if (var3 == null) {
                  break label45;
               }
            }

            if (!CameraType.isFirstPerson()) {
               break label36;
            }
         }

         Animation.restart();
         Animation.play();
      }

      Options.setCameraType(var12);
   }

   @Subscribe
   private void Rusherhack$65(EventCancellableImpl18 var1) {
      String var4 = field_0370.member_0547();
      EventCancellableImpl18 var18 = var1;
      Module_BC2B4C var19 = this;
      EventCancellableImpl18 var20 = var19.member_056F;
      if (var4 != null) {
         if (var19.member_056F) {
            return;
         }

         var20 = var18;
         EventCancellableImpl18.member_04AD();
         Entity.equals(Globals.mc.player);
      }

      if (var20 != false) {
         double var5;
         Module_BC2B4C var21;
         label38: {
            int var10006 = 2 ^ 3;
            EventCancellable.setCancelled(true ^ true);
            var5 = EventCancellableImpl18.member_0520();
            double var7 = EventCancellableImpl18.EventCancellableImpl10();
            Boolean var10004 = (Boolean)Setting.getValue();
            var21 = Boolean.booleanValue();
            if (var4 != null) {
               if (var21 == 0) {
                  var21 = var19;
                  float var13 = (float)(var19.RusherhackImpl53 + var7 * 0.15);
                  var19.RusherhackImpl53 = var13;
                  break label38;
               }

               var21 = var19;
               var10006 = 3 >> 2;
               int var14 = 5 >> 2;
               var19.member_056F = (var14 != 0);
               LocalPlayer var10007 = Globals.mc.player;
               LocalPlayer.turn(EventCancellableImpl18.EventCancellableImpl10(), 0.0);
               boolean var10010 = true;
               EventCancellableImpl18 var15 = var18;
               ((Module_BC2B4C)var10007).member_056F = (boolean)var15;
               double var24;
               int var23 = (var24 = Math.abs(var7) / Math.abs(var5) - 0.5) == 0.0 ? 0 : (var24 < 0.0 ? -1 : 1);
            }

            if (var21 > 0) {
               return;
            }

            var21 = var19;
         }

         float var16 = (float)(var19.Module_B6AF48 + var5 * 0.15);
         var21.Module_B6AF48 = var16;
         float var17 = MathUtils.clamp(var19.Module_B6AF48, -90.0F, 90.0F);
         var19.Module_B6AF48 = var17;
      }
   }

   @Subscribe
   private void method_0170(org.rusherhack.client.impl.events.game.render.Render$25 var1) {
      String var4 = field_0370.member_0547();
      org.rusherhack.client.impl.events.game.render.Render$25 var5 = var1;
      if (var4 != null) {
         Boolean var10001 = (Boolean)Setting.getValue();
         if (!Boolean.booleanValue()) {
            return;
         }
      }

      Animation.get();
      org.rusherhack.client.impl.events.game.render.Render$25.member_039E((float)(var5 * org.rusherhack.client.impl.events.game.render.Render$25.member_0373()));
   }

   @Override
   public void onDisable() {
      String var3 = field_0370.member_0547();
      if (Globals.mc.player != null) {
         Object var10000 = this;
         if (var3 != null) {
            if (this.I == null) {
               return;
            }

            var10000 = Globals.mc.options;
            Options.setCameraType(this.I);
         }

         Object var8 = null;
         ((Module_BC2B4C)var10000).I = (CameraType)var8;
      }
   }

   @Subscribe
   private void method_0244(Render$17 var1) {
      Module_BC2B4C var2 = this;
      IMixinCamera var10001 = (IMixinCamera)org.rusherhack.client.impl.events.game.render.EventImpl2.Rusherhack$73();
      IMixinCamera.invokeSetRotation(var2.RusherhackImpl53, var2.Module_B6AF48);
   }

   public Module_BC2B4C() {
      super(
         BlockReference.$("\u0011\u001c2\u000b\u001b\u00018\u0005"),
         org.rusherhack.client.impl.RusherhackImpl38.U("gsJpQl\u0006fIj\u0006kI?JpIt\u0006~TpSqB?@mCzJf\u0006hOkNpSk\u0006|N~HxOqA?_pSm\u0006rIiOqA?BvTzEkOpH"),
         ModuleCategory.RENDER
      );
      this.member_04AD = new EnumSetting<>(org.rusherhack.client.impl.RusherhackImpl38.U("\\GrCmG"), member_018B.THIRD_PERSON);
      String var10003 = BlockReference.$("\u0004\u00038\u0001#\u0006");
      int var10006 = 2 ^ 3;
      (new BooleanSetting(var10003, true ^ true)).C_028F = BooleanSetting.setVisibility(() -> {
         if (Setting.getValue() == member_018B.THIRD_PERSON) {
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
      String var10015 = org.rusherhack.client.impl.RusherhackImpl38.U("iqJfvvR|N");
      int var10016 = 3 & 4;
      boolean var10018 = true;
      this.Rusherhack$9 = new BooleanSetting(var10015, Boolean.valueOf((var10016 != 0)));
      Object var7 = null;
      this.I = (CameraType)var7;
      boolean var10011 = true;
      int var8 = var10009;
      this.member_056F = (var8 != 0);
      (new Animation(Easing.EASE_OUT, f)).Render$9 = Animation.play();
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
      var10005[2 ^ 3] = this.member_04AD;
      boolean var15 = true;
      var10005[2] = this.C_028F;
      var15 = true;
      var10005[3] = this.Rusherhack$9;
      Module.registerSettings(var10005);
   }

   static {
      long var5 = keyCodec ^ 126496992830177L;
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

   private static IdentifierException keyCodec(IdentifierException var0) {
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
