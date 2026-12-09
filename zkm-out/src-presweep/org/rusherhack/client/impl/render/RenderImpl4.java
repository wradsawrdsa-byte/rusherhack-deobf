package org.rusherhack.client.impl.render;

import java.util.Objects;
import net.minecraft.class_151;
import net.minecraft.class_2350;
import net.minecraft.class_243;

public final class RenderImpl4 {
   private final class_243 Module_8131F5;
   private final class_2350[] յ;
   private final class_243 Rusherhack$99;

   public RenderImpl4(class_243 var1, class_243 var2, class_2350... var3) {
      class_2350[] var4 = var3;
      RenderImpl4 var5 = this;
      super();
      var5.Module_8131F5 = var1;
      var5.Rusherhack$99 = var2;
      var5.յ = var4;
   }

   public static String Module_1A2A56(String var0) {
      String var5 = var0;
      int var10000 = (3 ^ 5) << 4 ^ (3 ^ 5) << (2 ^ 3);
      int var10001 = 3 << 3;
      int var10002 = (2 ^ 5) << 4 ^ 5;
      String var9;
      String var10003 = var9 = var5;
      int var10004 = String.length();
      int var10005 = (int)(new char[var10004]);
      boolean var10007 = true;
      Object var7;
      Object var12 = var7 = var10004 - (3 >> 1);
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

   public class_2350[] ԑ() {
      return this.յ;
   }

   @Override
   public int hashCode() {
      int var10002 = 1;
      Object[] var10000 = new Object[2];
      var10002 = true;
      var10002 = 3 >> 2;
      int var10004 = 1;
      var10000[var10002] = this.Module_8131F5;
      var10004 = 3 >> 1;
      var10000[3 >> 1] = this.Rusherhack$99;
      return Objects.hash(var10000);
   }

   public class_243 Module_0285D3() {
      return this.Rusherhack$99;
   }

   public class_243 Module_B413A4() {
      return this.Module_8131F5;
   }

   @Override
   public boolean equals(Object var1) {
      String[] var4 = RenderImpl3.EventCancellableImpl19();
      RenderImpl4 var5 = this;
      if (var5 == var1) {
         int var9 = 5 >> 2;
         return (5 >> 2 != 0);
      }

      if (var1 instanceof RenderImpl4 var6) {
         if (Objects.equals(var5.Rusherhack$99, var6.Rusherhack$99) && Objects.equals(var5.Module_8131F5, var6.Module_8131F5)) {
            int var8 = 3 >> 1;
            return (3 >> 1 != 0);
         } else {
            boolean var7 = true;
            return false;
         }
      } else {
         boolean var10002 = true;
         return false;
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
