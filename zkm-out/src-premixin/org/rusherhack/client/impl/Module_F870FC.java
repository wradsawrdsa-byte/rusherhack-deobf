package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.world.entity.EntityReference;
import net.minecraft.world.entity.Entity;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEnderpearl;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.OwnableEntity;
import org.rusherhack.client.RusherhackImpl56;
import org.rusherhack.client.api.accessors.entity.IMixinProjectile;
import org.rusherhack.client.api.events.render.EventRenderEntity$Nametag;
import org.rusherhack.client.api.events.render.EventRenderEntity$Nametag$Check;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.core.command.CommandUtils;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;

public final class Module_F870FC extends ToggleableModule {
   public static Module_F870FC C_01B2;
   private final BooleanSetting ListItemContent$5;
   private static final Map e = new HashMap(13);

   public Module_F870FC() {
      int var10001 = 4 ^ 5;
      super(CommandUtils.$("\u0000N/n:O(S"), org.rusherhack.client.impl.RusherhackImpl38.U("rzJsU?_pS?RwC?O{CqRvRf\u0006p@?QwI?R~KzB?G?KpD"), ModuleCategory.WORLD);
      String var10006 = CommandUtils.$("\u001dD,S!R");
      int var10009 = 3 >> 1;
      this.ListItemContent$5 = new BooleanSetting(var10006, Boolean.valueOf((3 >> 1 != 0)));
      C_01B2 = this;
      int var10003 = 1;
      Setting[] var1 = new Setting[var10001];
      var10003 = true;
      var10003 = 2 & 5;
      boolean var10005 = true;
      var1[var10003] = this.ListItemContent$5;
      Module.registerSettings(var1);
   }

   @Subscribe
   private void member_04C3(EventRenderEntity$Nametag$Check var1) {
      Object var10001;
      label43: {
         String[] var4 = member_0190.C_02B0();
         Entity var7;
         var10001 = (var7 = EventRenderEntity$Nametag$Check.getEntity()) instanceof OwnableEntity;
         if (var4 != null) {
            Object var10002;
            label37: {
               if (var10001 != 0) {
                  var10001 = var7;
                  var10002 = var4;
                  if (var4 == null) {
                     break label37;
                  }

                  if (OwnableEntity.getOwnerReference() != null) {
                     int var10005 = 4 ^ 5;
                     EventRenderEntity$Nametag$Check.setShouldShowName(true ^ true);
                     return;
                  }
               }

               var10001 = var1;
               var10002 = var7 = EventRenderEntity$Nametag$Check.getEntity();
            }

            if (var4 == null) {
               break label43;
            }

            var10002 = var10002 instanceof ThrownEnderpearl;
         }

         if (var10001 == 0) {
            return;
         }

         var10001 = var7;
      }

      ThrownEnderpearl var5 = (ThrownEnderpearl)var10001;
      Boolean var10 = (Boolean)Setting.getValue();
      if (Boolean.booleanValue()) {
         IMixinProjectile var8 = (IMixinProjectile)var5;
         int var10006 = 3 >> 1;
         EventRenderEntity$Nametag$Check.setShouldShowName((3 >> 1 != 0));
      }
   }

   @Subscribe
   private void Module_10B7E8(EventRenderEntity$Nametag var1) {
      String[] var4;
      Object var10001;
      label52: {
         var4 = member_0190.C_02B0();
         Entity var7;
         var10001 = (var7 = EventRenderEntity$Nametag.getEntity()) instanceof OwnableEntity;
         if (var4 != null) {
            Object var10002;
            label46: {
               if (var10001 != 0) {
                  var10001 = var7;
                  var10002 = var4;
                  if (var4 == null) {
                     break label46;
                  }

                  OwnableEntity var5 = (OwnableEntity)var7;
                  if (OwnableEntity.getOwnerReference() != null) {
                     OwnableEntity.getOwnerReference();
                     EntityReference.getUUID();
                     EventRenderEntity$Nametag.setDisplayName(Component.literal("Owned by " + RusherhackImpl56.Module_ADEFEA(UUID.toString())));
                     return;
                  }
               }

               var10001 = var1;
               var10002 = var7 = EventRenderEntity$Nametag.getEntity();
            }

            if (var4 == null) {
               break label52;
            }

            var10002 = var10002 instanceof ThrownEnderpearl;
         }

         if (var10001 == 0) {
            return;
         }

         var10001 = var7;
      }

      ThrownEnderpearl var9 = (ThrownEnderpearl)var10001;
      Boolean var12 = (Boolean)Setting.getValue();
      if (Boolean.booleanValue()) {
         IMixinProjectile var8 = (IMixinProjectile)var9;
         EntityReference var10004 = IMixinProjectile.getOwner();
         if (var4 != null) {
            if (var10004 == null) {
               return;
            }

            IMixinProjectile.getOwner();
         }

         UUID var10 = EntityReference.getUUID();
         EventRenderEntity$Nametag.setDisplayName(Component.literal("Thrown by " + RusherhackImpl56.Module_ADEFEA(UUID.toString())));
      }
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
