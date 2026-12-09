package org.rusherhack.client.api.feature.command.arg;

import java.lang.runtime.ObjectMethods;
import net.minecraft.class_151;
import net.minecraft.class_1792;

public final class ItemReference {
   private final String D;
   private final class_1792[] ColorSetting$7;

   public ItemReference(class_1792[] var1, String var2) {
      String var3 = var2;
      ItemReference var4 = this;
      super();
      var4.ColorSetting$7 = var1;
      var4.D = var3;
   }

   public ItemReference(class_1792 var1) {
      class_1792 var2 = var1;
      ItemReference var3 = this;
      int var10003 = 4 ^ 5;
      class_1792[] var10001 = new class_1792[4 ^ 5];
      int var4 = 1;
      var4 = 3 >> 2;
      boolean var10005 = true;
      var10001[var4] = var2;
      this(var10001, var2.method_7876());
   }

   public class_1792[] items() {
      return this.ColorSetting$7;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof ItemReference && java.util.Objects.equals(this.ColorSetting$7, ((ItemReference)var2).ColorSetting$7) && java.util.Objects.equals(this.D, ((ItemReference)var2).D));
   }

   public static String $(String var0) {
      String var5 = var0;
      int var10000 = (3 ^ 5) << 4 ^ (2 ^ 5) << (3 >> 1);
      int var10001 = (2 ^ 5) << 4 ^ 3 << (2 ^ 3);
      int var10002 = 5 << 3;
      String var9;
      String var10003 = var9 = var5;
      int var10004 = String.length();
      int var10005 = (int)(new char[var10004]);
      boolean var10007 = true;
      Object var7;
      Object var12 = var7 = var10004 - (3 & 5);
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

   public String description() {
      return this.D;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
