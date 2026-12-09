package org.rusherhack.client.api.utils;

import net.minecraft.world.entity.player.Input;
import net.minecraft.IdentifierException;

public final class InputBuilder {
   private boolean member_0243;
   private boolean Rusherhack$156;
   private boolean C_045C;
   private boolean V;
   private boolean NotificationManagerImpl;
   private boolean field_012E;
   private boolean member_015B;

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
      var10.field_012E = var8;
      return var10;
   }

   public InputBuilder(class_10185 var1) {
      class_10185 var15 = var1;
      InputBuilder var16 = this;
      super();
      boolean var8 = class_10185.forward();
      ((InputBuilder)var15).C_045C = var8;
      boolean var9 = class_10185.backward();
      var16.NotificationManagerImpl = var9;
      boolean var10 = class_10185.left();
      ((InputBuilder)var15).V = var10;
      boolean var11 = class_10185.right();
      var16.member_015B = var11;
      boolean var12 = class_10185.jump();
      ((InputBuilder)var15).field_012E = var12;
      boolean var13 = class_10185.shift();
      var16.Rusherhack$156 = var13;
      boolean var14 = class_10185.sprint();
      ((InputBuilder)var15).member_0243 = var14;
   }

   public InputBuilder right(boolean var1) {
      boolean var9 = var1;
      InputBuilder var10 = this;
      boolean var8 = var9;
      var10.member_015B = var8;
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
      var10.member_0243 = var8;
      return var10;
   }

   public class_10185 build() {
      return new class_10185(this.C_045C, this.NotificationManagerImpl, this.V, this.member_015B, this.field_012E, this.Rusherhack$156, this.member_0243);
   }

   public InputBuilder() {
      ItemUtils.member_04AF();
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
      this.member_015B = (var11 != 0);
      boolean var17 = true;
      int var12 = var10006;
      this.field_012E = (var12 != 0);
      boolean var16 = true;
      int var13 = var10004;
      this.Rusherhack$156 = (var13 != 0);
      boolean var15 = true;
      int var14 = var10002;
      this.member_0243 = (var14 != 0);
   }

   public InputBuilder forward(boolean var1) {
      boolean var9 = var1;
      InputBuilder var10 = this;
      boolean var8 = var9;
      var10.C_045C = var8;
      return var10;
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
