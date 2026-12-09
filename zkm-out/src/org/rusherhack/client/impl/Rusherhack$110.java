package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.StringJoiner;
import net.minecraft.ChatFormatting;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.GlobalsImpl;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.hud.ListHudElement$ColorMode;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.system.Colors;
import org.rusherhack.client.api.system.Colors$ColorMode;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.MathUtils;

public final class Rusherhack$110 extends member_0158 {
   private final Entity Rusherhack$137;
   private static final Map e = new HashMap(13);

   public Rusherhack$110(member_04DE var1, Entity var2) {
      Entity var3 = var2;
      Rusherhack$110 var4 = this;
      this(var4.Module_271E7A = var1);
      var4.Rusherhack$137 = var3;
   }

   @Override
   public int getColor(int var1) {
      String[] var4 = member_04DE.member_03F7();
      int var10 = var1;
      Rusherhack$110 var11 = this;
      Object var12 = var11;
      if (var4 == null) {
         var12 = member_04DE.Rusherhack$81(var11.Module_271E7A);
         if (Setting.getValue() == ListHudElement$ColorMode.DYNAMIC) {
            member_04DE.member_03D1(var11.Module_271E7A);
            boolean var10002 = ColorSetting.isRainbow();
            if (var4 != null) {
               return (int)var12;
            }

            if (!var10002) {
               RusherHackAPI.colors();
               Colors$ColorMode var9 = Colors$ColorMode.STATIC;
               Colors.getEntityColor(var11.Rusherhack$137, var9);
               return Color.getRGB();
            }
         }
      }

      return ((member_0158)var12).getColor(var10);
   }

   @Override
   public boolean shouldRemove() {
      String[] var3 = member_04DE.member_03F7();
      if (!HashSet.contains(this.Rusherhack$137)) {
         int var4 = 4 ^ 5;
         return true ^ true;
      } else {
         boolean var10003 = true;
         return false;
      }
   }

   @Override
   public double Rusherhack$30() {
      return LocalPlayer.distanceTo(this.Rusherhack$137);
   }

   @Override
   public Component getText() {
      String[] var3 = member_04DE.member_03F7();
      Rusherhack$110 var4 = this;
      Entity.getName();
      MutableComponent var7 = Component.literal(Component.getString());
      Boolean var10003 = (Boolean)Setting.getValue();
      if (Boolean.booleanValue()) {
         StringJoiner var5;
         BooleanSetting var10006;
         var5 = new StringJoiner(org.rusherhack.client.RusherhackImpl15.CommandImpl4("\u0019="));
         Boolean var10005 = (Boolean)Setting.getValue();
         var10006 = Boolean.booleanValue();
         label107:
         if (var3 == null) {
            if (var10006 != false) {
               Entity var9 = var4.Rusherhack$137;
               var10006 = var4.Rusherhack$137 instanceof ItemEntity;
               if (var3 != null) {
                  break label107;
               }

               if (var10006 != false) {
                  ItemEntity var6 = (ItemEntity)var9;
                  ItemEntity.getItem();
                  StringJoiner.add("x" + ItemStack.getCount());
               }
            }

            var10006 = var4.Module_271E7A.member_0198;
            Boolean var10007 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         label114: {
            label99:
            if (var3 == null) {
               if (var10006 != false) {
                  Entity var10 = var4.Rusherhack$137;
                  var10006 = var4.Rusherhack$137 instanceof LivingEntity;
                  if (var3 != null) {
                     break label99;
                  }

                  if (var10006 != false) {
                     LivingEntity var15 = (LivingEntity)var10;
                     double var10008 = LivingEntity.getHealth();
                     int var10009 = 3 & 4;
                     boolean var10011 = true;
                     StringJoiner.add(MathUtils.round(var10008, var10009) + "HP");
                  }
               }

               var19 = var4;
               if (var3 != null) {
                  break label114;
               }

               var10006 = var4.Module_271E7A.R;
               Boolean var21 = (Boolean)Setting.getValue();
               Boolean.booleanValue();
            }

            if (var10006 != false) {
               double var23 = Entity.distanceTo(Globals.mc.player);
               int var27 = 5 >> 2;
               StringJoiner.add(MathUtils.round(var23, 5 >> 2) + "m");
            }

            var19 = var4;
         }

         Entity var11;
         var10006 = (var11 = var19.Rusherhack$137) instanceof Player;
         label74:
         if (var3 == null) {
            if (var10006 != 0) {
               Player var16 = (Player)var11;
               var10006 = var4.Module_271E7A.Rusherhack$107;
               Boolean var22 = (Boolean)Setting.getValue();
               BooleanSetting var24 = Boolean.booleanValue();
               if (var3 == null) {
                  if (var24 != false) {
                     class_640 var12;
                     int var28;
                     if (var3 == null && (var12 = ClientPacketListener.a(Entity.getUUID())) == null) {
                        int var10010 = -1;
                        var28 = 1;
                        boolean var10012 = true;
                     } else {
                        var28 = class_640.getLatency();
                     }

                     int var8 = var28;
                     StringJoiner.add(var8 + "ms");
                  }

                  var24 = var4.Module_271E7A.C_00F5;
                  Boolean var25 = (Boolean)Setting.getValue();
                  Boolean.booleanValue();
               }

               if (var3 != null) {
                  break label74;
               }

               if (var24 != false) {
                  int var13;
                  int var26 = var13 = GlobalsImpl.member_0123(var16);
                  if (var3 != null) {
                     break label74;
                  }

                  if (var26 > 0) {
                     StringJoiner.add(var13 + "pops");
                  }
               }
            }

            var10006 = var5;
            StringJoiner.length();
         }

         if (var10006 > 0) {
            Style var17 = Style.a(ChatFormatting.GRAY);
            Style var14 = Style.withColor(ColorSetting.getValueRGB());
            MutableComponent var18 = Component.literal(WindowViewHandlerBase.$("I"));
            Component.literal(org.rusherhack.client.RusherhackImpl15.CommandImpl4("F"));
            MutableComponent.append(MutableComponent.c(var17));
            Component.literal(String.valueOf(var5));
            MutableComponent.append(MutableComponent.c(var14));
            Component.literal(WindowViewHandlerBase.$("4"));
            MutableComponent.append(MutableComponent.c(var17));
            MutableComponent.append(var18);
         }
      }

      return var7;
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
