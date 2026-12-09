package org.rusherhack.client.impl;

import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.entity.Entity;
import net.minecraft.IdentifierException;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.phys.HitResult.class_240;
import net.minecraft.world.level.ClipContext.class_242;
import net.minecraft.world.level.ClipContext.class_3960;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Version;

public final class Module_B6AF48 extends ToggleableModule {
   private int M;
   private final DecimalFormat LogImpl;
   private final BooleanSetting CommandImpl6;
   private final NumberSetting<Float> member_00D4;
   private final BooleanSetting member_03EA;
   private static final long keyCodec = 11431468943765L;
   private static final Map e = new HashMap(13);
   private static final long f;

   public Module_B6AF48() {
      int var10003 = 3 >> 2;
      super(
         Scrollbar.$("y H'H7o>Y+X"),
         Version.$(" \u0019\u0006\u001dM\u001d\u0003\f\u0004\f\u0004\u001d\u001eX\n\u0017M\u001e\f\u000b\u0019\u001d\u001f"),
         ModuleCategory.MOVEMENT
      );
      this.member_00D4 = new NumberSetting<>(Scrollbar.$("o>Y+X"), 2.0F, 0.0F, 10.0F);
      String var10009 = Version.$("9(>+\u0014\u0016\u000e");
      String var10010 = Scrollbar.$("o7R-OnO>Y+XnH!\u001c:T+\u001c=Y<J+Nnh\u001eo");
      int var10011 = 3 ^ 3;
      boolean var10013 = true;
      this.CommandImpl6 = new BooleanSetting(var10009, var10010, Boolean.valueOf((var10011 != 0)));
      String var10008 = Version.$("+\u0019\n\u0004\u001b\u0019");
      var10009 = Scrollbar.$("l/I=YnK&Y \u001c/L>N!]-T'R)\u001c!^=H/_\"Y");
      int var15 = 2 & 5;
      boolean var10012 = true;
      this.member_03EA = new BooleanSetting(var10008, var10009, Boolean.valueOf((var15 != 0)));
      this.LogImpl = new DecimalFormat(Version.$("[C[N"));
      int var10005 = 1;
      int var7 = var10003;
      this.M = var7;
      int var8 = 1;
      Setting[] var10001 = new Setting[3];
      var8 = true;
      var8 = 3 ^ 3;
      var10005 = true;
      var10001[var8] = this.member_00D4;
      var10005 = 3 & 5;
      var10001[3 & 5] = this.CommandImpl6;
      boolean var13 = true;
      var10001[2] = this.member_03EA;
      Module.registerSettings(var10001);
   }

   @Subscribe
   private void member_019B(EventPlayerUpdate var1) {
      Setting[] var4 = method_0170.member_00C3();
      Module_B6AF48 var5 = this;
      Entity var21;
      Entity var10001 = var21 = LocalPlayer.getControlledVehicle();
      if (var4 != null) {
         if (var10001 == null) {
            return;
         }

         Setting.getValue();
      }

      if (Boolean.booleanValue()) {
         RusherHackAPI.getServerState();
      } else {
         float var10002 = 1.0F;
      }

      Module_B6AF48 var25;
      label45: {
         int var10003;
         int var19 = var10003;
         LocalPlayer.getYRot();
         NumberSetting var10006 = var5.member_00D4;
         Float var10007 = (Float)Setting.getValue();
         double var10 = Float.floatValue() / 5.0F * var19;
         Float var12 = var10007;
         double[] var20 = PlayerUtils.getDirectionalSpeed((LocalPlayer)var10006, var12, var10);
         if (var4 != null) {
            Boolean var22 = (Boolean)Setting.getValue();
            if (Boolean.booleanValue()) {
               Entity.position();
               Vec3 var10011 = Vec3.add(0.0, 0.4, 0.0);
               int var10013 = 3 & 4;
               boolean var10015 = true;
               double var10012 = var20[var10013] * 10.0;
               int var10017 = 4 ^ 5;
               Vec3 var24 = Vec3.add(var10012, 0.0, var20[4 ^ 5] * 10.0);
               Entity var13 = var21;
               class_242 var14 = class_242.NONE;
               class_3960 var15 = class_3960.COLLIDER;
               Vec3 var16 = var24;
               org.rusherhack.client.GlobalsImpl11.C_0271(var10011, var16, var15, var14, var13);
               if (BlockHitResult.getType() == class_240.BLOCK) {
                  var10013 = (int)f;
                  var10015 = true;
                  int var17 = var10013;
                  var5.M = var17;
               }

               var25 = var5;
               if (var4 == null) {
                  break label45;
               }

               if (var5.M > 0) {
                  var25 = var5;
                  break label45;
               }
            }

            Vec3 var10010 = new Vec3();
            int var26 = 3 >> 2;
            boolean var10014 = true;
            double var23 = var20[var26];
            int var29 = 3 >> 1;
            this((double)var21, Entity.getDeltaMovement().y, var20[3 >> 1]);
            Entity.k(var10010);
         }

         return;
      }

      int var10016 = 2 ^ 3;
      int var18 = var25.M - (2 ^ 3);
      var25.M = var18;
   }

   @Override
   public String getMetadata() {
      return DecimalFormat.format(Setting.getValue());
   }

   @Override
   public void onEnable() {
      int var10001 = 5 >> 3;
      boolean var10003 = true;
      int var7 = var10001;
      this.M = var7;
   }

   static {
      long var5 = keyCodec ^ 109210209239301L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 7182042913668291908L;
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
