package org.rusherhack.client.api.utils;

import net.minecraft.class_10185;
import net.minecraft.class_151;

public final class InputBuilder {
   private boolean Ƀ;
   private boolean Rusherhack$156;
   private boolean C_045C;
   private boolean V;
   private boolean NotificationManagerImpl;
   private boolean Į;
   private boolean ś;

   public InputBuilder shift(boolean var1) {
      boolean var9 = var1;
      InputBuilder var10 = this;
      boolean var8 = var9;
      var10.Rusherhack$156 = var8;
      return var10;
   }

   public InputBuilder backward(boolean var1) {
      boolean var9 = var1;
      InputBuilder var10 = this;
      boolean var8 = var9;
      var10.NotificationManagerImpl = var8;
      return var10;
   }

   public InputBuilder jump(boolean var1) {
      boolean var9 = var1;
      InputBuilder var10 = this;
      boolean var8 = var9;
      var10.Į = var8;
      return var10;
   }

   public InputBuilder(class_10185 var1) {
      class_10185 var15 = var1;
      InputBuilder var16 = this;
      super();
      boolean var8 = class_10185.comp_3159();
      ((InputBuilder)var15).C_045C = var8;
      boolean var9 = class_10185.comp_3160();
      var16.NotificationManagerImpl = var9;
      boolean var10 = class_10185.comp_3161();
      ((InputBuilder)var15).V = var10;
      boolean var11 = class_10185.comp_3162();
      var16.ś = var11;
      boolean var12 = class_10185.comp_3163();
      ((InputBuilder)var15).Į = var12;
      boolean var13 = class_10185.comp_3164();
      var16.Rusherhack$156 = var13;
      boolean var14 = class_10185.comp_3165();
      ((InputBuilder)var15).Ƀ = var14;
   }

   public InputBuilder right(boolean var1) {
      boolean var9 = var1;
      InputBuilder var10 = this;
      boolean var8 = var9;
      var10.ś = var8;
      return var10;
   }

   public InputBuilder left(boolean var1) {
      boolean var9 = var1;
      InputBuilder var10 = this;
      boolean var8 = var9;
      var10.V = var8;
      return var10;
   }

   public static String $(String var0) {
      String var5 = var0;
      int var10000 = 4 << 4 ^ 5 >> 2 << (5 >> 2);
      int var10001 = 5 << 3 ^ 3 >> 1;
      int var10002 = (3 ^ 5) << 3 ^ 4;
      String var9;
      String var10003 = var9 = var5;
      int var10004 = String.length();
      int var10005 = (int)(new char[var10004]);
      boolean var10007 = true;
      Object var7;
      Object var12 = var7 = var10004 - (4 ^ 5);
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

   public InputBuilder sprint(boolean var1) {
      boolean var9 = var1;
      InputBuilder var10 = this;
      boolean var8 = var9;
      var10.Ƀ = var8;
      return var10;
   }

   public class_10185 build() {
      return new class_10185(this.C_045C, this.NotificationManagerImpl, this.V, this.ś, this.Į, this.Rusherhack$156, this.Ƀ);
   }

   public InputBuilder() {
      ItemUtils.ү();
      int var10002 = 2 & 5;
      int var10004 = 3 ^ 3;
      int var10006 = 3 ^ 3;
      int var10008 = 3 & 4;
      int var10010 = 3 & 4;
      int var10012 = 3 & 4;
      int var10014 = 3 & 4;
      super();
      boolean var10016 = true;
      int var8 = var10014;
      this.C_045C = (var8 != 0);
      boolean var20 = true;
      int var9 = var10012;
      this.NotificationManagerImpl = (var9 != 0);
      boolean var19 = true;
      int var10 = var10010;
      this.V = (var10 != 0);
      boolean var18 = true;
      int var11 = var10008;
      this.ś = (var11 != 0);
      boolean var17 = true;
      int var12 = var10006;
      this.Į = (var12 != 0);
      boolean var16 = true;
      int var13 = var10004;
      this.Rusherhack$156 = (var13 != 0);
      boolean var15 = true;
      int var14 = var10002;
      this.Ƀ = (var14 != 0);
   }

   public InputBuilder forward(boolean var1) {
      boolean var9 = var1;
      InputBuilder var10 = this;
      boolean var8 = var9;
      var10.C_045C = var8;
      return var10;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
