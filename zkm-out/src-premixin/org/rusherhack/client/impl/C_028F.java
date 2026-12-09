package org.rusherhack.client.impl;

import net.minecraft.world.entity.Entity;
import net.minecraft.IdentifierException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.CameraType;
import org.rusherhack.client.api.Globals;

public final class C_028F extends C_0207 {
   @Override
   public boolean f(Entity var1) {
      String var4 = field_0370.member_0547();
      Entity var5 = var1;
      C_028F var6 = this;
      boolean var10002 = Entity.equals(Minecraft.getCameraEntity());
      if (var4 != null) {
         if (var10002) {
            Options var8 = Globals.mc.options;
            Options.getCameraType();
            int var10004 = CameraType.isFirstPerson();
            if (var4 == null) {
               return (boolean)var8;
            }

            if (var10004) {
               var10004 = 3 >> 2;
               boolean var10006 = true;
               return (var10004 != 0);
            }
         }

         var10002 = var6.f(var5);
      }

      return var10002;
   }

   public C_028F(Module_45F40C var1, String var2, String var3) {
      String var4 = var3;
      C_028F var5 = this;
      this(var2, var4);
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
