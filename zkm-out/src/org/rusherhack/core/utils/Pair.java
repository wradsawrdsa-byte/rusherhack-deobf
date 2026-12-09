package org.rusherhack.core.utils;

import net.minecraft.IdentifierException;

public final class Pair<A, B> {
   private B field_045A;
   private A member_053A;

   public void setA(A var1) {
      Object var9 = var1;
      var1 = this;
      Object var8 = var9;
      var1.member_053A = (A)var8;
   }

   public A getA() {
      return this.member_053A;
   }

   public Pair(A var1, B var2) {
      Object var11 = var2;
      var2 = this;
      super();
      Object var9 = var1;
      var2.member_053A = (A)var9;
      Object var10 = var11;
      var2.field_045A = (B)var10;
   }

   public static String $(String var0) {
      String var5 = var0;
      int var10000 = 4 << 4 ^ (3 ^ 5) << (4 ^ 5);
      int var10001 = 5 << 3 ^ 2 ^ 3;
      int var10002 = 4 << 4 ^ 4 << (3 >> 1);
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

   public B getB() {
      return this.field_045A;
   }

   public void setB(B var1) {
      Object var9 = var1;
      var1 = this;
      Object var8 = var9;
      var1.field_045A = (B)var8;
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
