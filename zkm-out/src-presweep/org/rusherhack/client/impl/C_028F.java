package org.rusherhack.client.impl;

import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_5498;
import org.rusherhack.client.api.Globals;

public final class C_028F extends C_0207 {
   @Override
   public boolean f(class_1297 var1) {
      String var4 = Ͱ.Շ();
      class_1297 var5 = var1;
      C_028F var6 = this;
      boolean var10002 = class_1297.equals(class_310.method_1560());
      if (var4 != null) {
         if (var10002) {
            class_315 var8 = Globals.mc.field_1690;
            class_315.method_31044();
            int var10004 = class_5498.method_31034();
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

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
