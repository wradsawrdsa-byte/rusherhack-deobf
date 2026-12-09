package org.rusherhack.client.impl;

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.entity.Entity;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.phys.HitResult.class_240;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.config.Configuration;
import org.rusherhack.client.api.config.JsonConfiguration;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.BlockListSetting;
import org.rusherhack.client.api.system.IRelationManager;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.core.setting.Setting;

public final class Module_0CA42A extends ToggleableModule {
   private final BooleanSetting member_0262;
   private final BlockListSetting member_0255;
   private final BooleanSetting field_0426;
   private final BooleanSetting member_03C9;
   private final BooleanSetting member_04CB;
   private final BooleanSetting member_00D8;
   private final BooleanSetting member_0284;
   private final BooleanSetting member_0436;
   private final BooleanSetting EventImpl6;
   private final BooleanSetting member_03A4;
   public static Module_0CA42A Module_ADB0EF;
   private final BooleanSetting Module_A373A4;
   private static final long keyCodec = 106422480187053L;
   private static final Map e = new HashMap(13);
   private static final long f;

   private boolean Module_812EEF(Entity var1) {
      int var4;
      IFeature var7;
      var4 = RusherhackImpl33.RusherhackImpl10();
      var5 = var1;
      var6 = this;
      var7 = var5 instanceof Player;
      label118:
      if (var4 == 0) {
         if (var7 != false) {
            var7 = var6.member_0284;
            Boolean var10001 = (Boolean)Setting.getValue();
            boolean var10002 = Boolean.booleanValue();
            if (var4 != 0) {
               break label118;
            }

            if (var10002) {
               Boolean var10003 = (Boolean)Setting.getValue();
               boolean var10004 = Boolean.booleanValue();
               if (var4 == 0) {
                  label94:
                  if (var10004) {
                     org.rusherhack.client.RusherhackImpl49.member_04D6();
                     boolean var10006 = IRelationManager.isFriend(var5);
                     if (var4 == 0) {
                        if (var10006) {
                           break label94;
                        }

                        var10006 = false;
                        boolean var10008 = true;
                     }

                     return var10006;
                  }

                  var10004 = true;
                  boolean var16 = true;
               }

               return var10004;
            }
         }

         var7 = var5 instanceof EndCrystal;
      }

      if (var4 == 0) {
         if (var7 != false) {
            Boolean var13 = (Boolean)Setting.getValue();
            return Boolean.booleanValue();
         }

         var7 = Module_78B2C1.Rusherhack$46;
         Module_78B2C1.isHostileMob(var5);
      }

      if (var4 == 0) {
         if (var7 != false) {
            Boolean var12 = (Boolean)Setting.getValue();
            return Boolean.booleanValue();
         }

         var7 = Module_78B2C1.Rusherhack$46;
         Module_78B2C1.isNeutralMob(var5);
      }

      if (var4 == 0) {
         if (var7 != false) {
            Boolean var11 = (Boolean)Setting.getValue();
            return Boolean.booleanValue();
         }

         var7 = Module_78B2C1.Rusherhack$46;
         Module_78B2C1.isPassiveMob(var5);
      }

      if (var4 == 0) {
         if (var7 != false) {
            Boolean var10 = (Boolean)Setting.getValue();
            return Boolean.booleanValue();
         }

         var7 = var6.field_0426;
         Boolean var8 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var4 == 0) {
         if (var7 != false) {
            var7 = Module_78B2C1.Rusherhack$46;
            boolean var9 = Module_78B2C1.isVehicleEntity(var5);
            if (var4 != 0) {
               return (boolean)var7;
            }

            if (var9) {
               int var15 = 2 ^ 3;
               return true ^ true;
            }
         }

         var7 = false;
         boolean var14 = true;
      }

      return (boolean)var7;
   }

   @Subscribe
   private void X(org.rusherhack.client.impl.events.game.EventImpl3 var1) {
      Module_0CA42A var5 = this;
      RusherhackImpl33.RusherhackImpl10();
      float var17 = org.rusherhack.client.impl.events.game.EventImpl3.member_0428();
      org.rusherhack.client.impl.events.game.EventImpl3 var4 = var1;
      HitResult var16 = Globals.mc.hitResult;
      if (Globals.mc.hitResult != null) {
         if (var4 == false) {
            if (Globals.mc.player == null) {
               return;
            }

            Setting.getValue();
         }

         Object var10002;
         var10002 = Boolean.booleanValue();
         label111:
         if (var4 == false) {
            if (var10002 != 0) {
               var10002 = Globals.mc.player;
               boolean var10003 = ItemUtils.isPickaxe(LocalPlayer.getMainHandItem());
               if (var4 != false) {
                  break label111;
               }

               if (!var10003) {
                  return;
               }
            }

            var10002 = var5.member_03A4;
            Boolean var21 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         label104: {
            if (var4 == false) {
               if (var10002 == 0) {
                  break label104;
               }

               var10002 = Globals.mc.options.keyUse;
               KeyMapping.isDown();
            }

            if (var10002 != 0) {
               return;
            }
         }

         Object var22;
         label123: {
            var22 = HitResult.getType();
            class_240 var10004 = class_240.ENTITY;
            if (var4 == false) {
               label94: {
                  if (var22 == class_240.ENTITY) {
                     var22 = var16;
                     if (var4 != false) {
                        break label94;
                     }

                     if (var16 instanceof EntityHitResult var7) {
                        Boolean var23 = (Boolean)Setting.getValue();
                        if (!Boolean.booleanValue()) {
                           return;
                        }

                        Entity var6 = EntityHitResult.getEntity();
                        if (!Module_812EEF(var6)) {
                           return;
                        }

                        double var8 = PlayerUtils.getBlockReach();
                        Entity var10009 = Minecraft.getCameraEntity();
                        int var10012 = 2 & 5;
                        boolean var10014 = true;
                        HitResult var14 = Entity.pick(var8, var17, (var10012 != 0));
                        ((Minecraft)var10009).hitResult = var14;
                        return;
                     }
                  }

                  var22 = var16;
               }

               if (var4 != false) {
                  break label123;
               }

               var10004 = HitResult.getType();
            }

            if (var22 != var10004) {
               return;
            }

            var22 = var16;
         }

         if (var4 == false) {
            if (!(var22 instanceof BlockHitResult)) {
               return;
            }

            var22 = var16;
         }

         BlockHitResult var18 = (BlockHitResult)var22;
         if (ListSetting.isToggled()) {
            BlockPos var19 = BlockHitResult.getBlockPos();
            BlockState var20 = ClientLevel.getBlockState(var19);
            if (ListSetting.contains(BlockState.getBlock())) {
               Object var15 = null;
               Globals.mc.hitResult = (HitResult)var15;
            }
         }
      }
   }

   public Module_0CA42A() {
      Module_0CA42A var4 = this;
      this(PlayerInput.$("=T\u0001_\u001aE<Z\u001bR\u0007X"), BindManagerBase.$("\u000b\u001c,\u00140\u001eb\u001e,\u000f+\u000f;[*\u00126\u0019-\u0003'\bb\f*\u001e,[/\u0012,\u0012,\u001c"), ModuleCategory.MISC);
      String var10013 = PlayerInput.$("m\u001c^\u001e\\\rX:S\u0019D");
      int var10016 = 5 >> 2;
      var4.member_0262 = new BooleanSetting(var10013, Boolean.valueOf((5 >> 2 != 0)));
      String var10012 = BindManagerBase.$(")+\u001c*\u000f\u0001\u0017+\u0018)8-\u00162\u001a6\u0012 \u0012.\u00126\u0002");
      int var10015 = 4 ^ 5;
      var4.member_03A4 = new BooleanSetting(var10012, true ^ true);
      String var10011 = PlayerInput.$("0S\u0001T\u0001T\u0010N");
      int var10014 = 4 ^ 5;
      var4.EventImpl6 = new BooleanSetting(var10011, true ^ true);
      String var10010 = BindManagerBase.$("+.\u001a;\u001e0\b");
      int var57 = 5 >> 2;
      var4.member_0284 = new BooleanSetting(var10010, Boolean.valueOf((5 >> 2 != 0)));
      String var10009 = PlayerInput.$("r\u001bQ\f{\u0007T\u0010S\u0011N");
      int var43 = 3 ^ 3;
      boolean var56 = true;
      var4.Module_A373A4 = new BooleanSetting(var10009, Boolean.valueOf((var43 != 0)));
      String var10008 = BindManagerBase.$("\u0001\t;\b6\u001a.\b");
      int var51 = 3 >> 1;
      var4.member_03C9 = new BooleanSetting(var10008, Boolean.valueOf((3 >> 1 != 0)));
      String var10007 = PlayerInput.$("=R\u0006I\u001cQ\u0010N");
      int var32 = 2 & 5;
      boolean var44 = true;
      var4.member_00D8 = new BooleanSetting(var10007, Boolean.valueOf((var32 != 0)));
      String var10006 = BindManagerBase.$("\u0012\u001a1\b+\r'\b");
      int var25 = 2 & 5;
      boolean var38 = true;
      var4.member_04CB = new BooleanSetting(var10006, Boolean.valueOf((var25 != 0)));
      String var10005 = PlayerInput.$(";X\u0000I\u0007\\\u0019N");
      int var19 = 3 >> 2;
      boolean var33 = true;
      var4.member_0436 = new BooleanSetting(var10005, Boolean.valueOf((var19 != 0)));
      String var10004 = BindManagerBase.$("\u0014\u001e*\u0012!\u0017'\b");
      int var15 = 3 ^ 3;
      boolean var26 = true;
      var4.field_0426 = new BooleanSetting(var10004, Boolean.valueOf((var15 != 0)));
      String var10003 = PlayerInput.$("7Q\u001a^\u001eN");
      var10004 = BindManagerBase.$(
         "8-\u0015$\u0012%\u000e0\u001eb\u000f*\u001eb\u0019.\u0014!\u00101[$\u00140[\n\u00126\u0019-\u0003\u000b\u001c,\u00140\u001e"
      );
      boolean var20 = true;
      int var16 = 3 >> 2;
      int var27 = 3 >> 1;
      Block[] var21 = new Block[var16];
      boolean var34 = true;
      var4.member_0255 = new BlockListSetting(var10003, var10004, (var27 != 0), var21);
      RusherhackImpl33.RusherhackImpl10();
      int var10002 = 3 & 5;
      Module_ADB0EF = var4;
      boolean var12 = true;
      String[] var8 = new String[var10002];
      boolean var13 = true;
      int var14 = 3 >> 2;
      boolean var22 = true;
      var8[var14] = PlayerInput.$(";R0S\u0001T\u0001D8T\u001bX");
      Module.addAliases(var8);
      BlockListSetting var9 = var4.member_0255;
      int var10 = 3 >> 2;
      boolean var17 = true;
      ListSetting.setToggled((var10 != 0));
      BlockListSetting var3 = var9;
      if (var3 == false) {
         field_0460 var6 = new field_0460(BindManagerBase.$("*\u00126\u0019-\u0003+\u001c,\u00140\u001e"), PlayerInput.$("\u0017Q\u001a^\u001eN"));
         Configuration.getFile();
         if (File.exists()) {
            JsonConfiguration.read(var6);
            JsonConfigurationImpl.member_0256();
            Iterator var7 = List.iterator();

            while (Iterator.hasNext()) {
               Rusherhack$131 var5 = (Rusherhack$131)Iterator.next();
               if (var3 != false) {
                  return;
               }

               ListSetting.add(Rusherhack$131.member_049E());
            }
         }

         int var28 = 2 ^ 3;
         Setting[] var18 = new Setting[2 ^ 3];
         boolean var29 = true;
         int var30 = 5 >> 3;
         boolean var39 = true;
         var18[var30] = var4.Module_A373A4;
         Setting.addSubSettings(var18);
         int var23 = (int)f;
         boolean var35 = true;
         Setting[] var24 = new Setting[var23];
         boolean var36 = true;
         int var37 = 5 >> 3;
         boolean var45 = true;
         var24[var37] = var4.member_0284;
         int var46 = 2 ^ 3;
         var24[2 ^ 3] = var4.member_03C9;
         boolean var47 = true;
         var24[2] = var4.member_00D8;
         boolean var48 = true;
         var24[3] = var4.member_04CB;
         boolean var49 = true;
         var24[4] = var4.member_0436;
         boolean var50 = true;
         var24[5] = var4.field_0426;
         Setting.addSubSettings(var24);
         boolean var40 = true;
         Setting[] var31 = new Setting[4];
         boolean var41 = true;
         int var42 = 5 >> 3;
         boolean var52 = true;
         var31[var42] = var4.member_0262;
         int var53 = 2 ^ 3;
         var31[2 ^ 3] = var4.member_03A4;
         boolean var54 = true;
         var31[2] = var4.EventImpl6;
         boolean var55 = true;
         var31[3] = var4.member_0255;
         Module.registerSettings(var31);
      }
   }

   static {
      long var5 = keyCodec ^ 129402305438230L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = -3875069059482670781L;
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
