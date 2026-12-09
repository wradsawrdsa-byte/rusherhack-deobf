package org.rusherhack.client.impl;

import net.minecraft.class_151;

public final class RusherhackImpl25 {
   private static String[] Module_76BBAF;

   public static String C_0121(String var0) {
      String var5 = var0;
      int var10000 = 5 << 3 ^ 5;
      int var10001 = 2 ^ 5;
      int var10002 = 5 << 4 ^ 5;
      String var9;
      String var10003 = var9 = var5;
      int var10004 = String.length();
      int var10005 = (int)(new char[var10004]);
      boolean var10007 = true;
      Object var7;
      Object var12 = var7 = var10004 - (5 >> 2);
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

   public static void C_03CE(String[] var0) {
      Module_76BBAF = var0;
   }

   public static String[] GlobalsImpl9() {
      return Module_76BBAF;
   }

   static {
      if (GlobalsImpl9() == null) {
         C_03CE(new String[3]);
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
