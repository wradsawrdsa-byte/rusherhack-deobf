package org.rusherhack.client.impl;

import net.minecraft.world.entity.Entity;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.projectile.hurtingprojectile.LargeFireball;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ShulkerBullet;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;

public final class C_0122 extends C_0207 {
   @Override
   public boolean f(Entity var1) {
      int[] var4;
      BooleanSetting var10001;
      var4 = Module_9862F5.member_0192();
      var6 = var1;
      var7 = this;
      var10001 = Entity.isAlive();
      label61:
      if (var4 == null) {
         if (var10001 != false) {
            var10001 = var6 instanceof ArmorStand;
            if (var4 != null) {
               break label61;
            }

            if (var10001 != false) {
               var10001 = var7.field_039B.Rusherhack$128;
               Boolean var10002 = (Boolean)Setting.getValue();
               boolean var10003 = Boolean.booleanValue();
               if (var4 != null) {
                  break label61;
               }

               if (var10003) {
                  int var10005 = 4 ^ 5;
                  return true ^ true;
               }
            }
         }

         var10001 = var6 instanceof Projectile;
      }

      if (var4 == null) {
         if (var10001 != false) {
            Projectile var5;
            boolean var10 = (var5 = (Projectile)var6) instanceof ShulkerBullet;
            if (var4 != null) {
               return var10;
            }

            if (!var10) {
               boolean var11 = var5 instanceof LargeFireball;
               if (var4 != null) {
                  return var11;
               }

               if (!var11) {
                  int var8 = 3 ^ 3;
                  boolean var9 = true;
                  return (var8 != 0);
               }
            }
         }

         var10001 = var7.f(var6);
      }

      return (boolean)var10001;
   }

   public C_0122(Module_03EAC8 var1) {
      Module_03EAC8 var2 = var1;
      C_0122 var3 = this;
      var3.field_039B = var2;
      super();
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
