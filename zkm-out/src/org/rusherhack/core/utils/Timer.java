package org.rusherhack.core.utils;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.IdentifierException;

public final class Timer {
   private long ArgImpl9;
   private static int member_03E9;
   private static final Map d = new HashMap(13);

   public void reset() {
      long var7 = System.currentTimeMillis();
      this.ArgImpl9 = var7;
   }

   public long getTime() {
      return System.currentTimeMillis() - this.ArgImpl9;
   }

   public boolean ticksPassed(int var1) {
      int var4 = member_01AB();
      int var5 = var1;
      Timer var6 = this;
      if (System.currentTimeMillis() - var6.ArgImpl9 >= var5 * 50L) {
         int var7 = 2 ^ 3;
         return true ^ true;
      } else {
         boolean var10002 = true;
         return false;
      }
   }

   public void setTime(long var1) {
      long var9 = var1;
      this.ArgImpl9 = var9;
   }

   public Timer() {
      this(System.currentTimeMillis());
   }

   public int getTicksPassed() {
      return (int)((System.currentTimeMillis() - this.ArgImpl9) / 50L);
   }

   public boolean passed(double var1) {
      int var5 = member_01AB();
      if (System.currentTimeMillis() - this.ArgImpl9 >= var1) {
         int var6 = 5 >> 2;
         return (5 >> 2 != 0);
      } else {
         boolean var10002 = true;
         return false;
      }
   }

   public Timer(long var1) {
      long var9 = var1;
      this.ArgImpl9 = var9;
   }

   public static String $(String var0) {
      String var5 = var0;
      int var10000 = (2 ^ 5) << 3;
      int var10001 = 2 ^ 5;
      int var10002 = 4 << 4 ^ 5 << (3 & 5);
      String var9;
      String var10003 = var9 = var5;
      int var10004 = String.length();
      int var10005 = (int)(new char[var10004]);
      boolean var10007 = true;
      Object var7;
      Object var13 = var7 = var10004 - (3 >> 1);
      char[] var3 = (char[])var10005;
      String var6 = var10003;
      Object var10 = var13;
      int var4 = var10001;

      while (var10 >= 0) {
         var10 = var3;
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

   public static void member_047D(int var0) {
      member_03E9 = var0;
   }

   public static int method_040F() {
      return member_03E9;
   }

   public static int member_01AB() {
      int var0 = method_040F();
      return var0 == 0 ? 56 : 0;
   }

   static {
      member_047D(95);
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
