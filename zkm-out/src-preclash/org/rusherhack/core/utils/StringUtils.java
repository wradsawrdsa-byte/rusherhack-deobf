package org.rusherhack.core.utils;

import net.minecraft.IdentifierException;
import org.rusherhack.client.api.render.DrawMode;
import org.rusherhack.core.bind.BindManagerBase;

public final class StringUtils {
   public static String toTitleCase(String var0) {
      String var4 = String.toLowerCase();
      String var10002 = BindManagerBase.$("$");
      String var13 = DrawMode.$("'");
      var4 = String.replace(var10002, var13);
      String[] var14 = String.split(BindManagerBase.$("["));
      int var10003 = Timer.method_040F();
      StringBuilder var5 = new StringBuilder();
      int var3 = var10003;
      String[] var15;
      int var8 = (var15 = var14).length;
      StringBuilder var17 = 2 & 5;
      int var10005 = 1;
      StringBuilder var7 = var17;

      do {
         if (!(var17 < var8)) {
            break;
         }

         String var6 = var15[var7];
         var17 = var5;
         var10005 = 3 & 4;
         boolean var10007 = true;
         int var10008 = 5 >> 2;
         String.substring(var10005, 5 >> 2);
         StringBuilder.append(String.toUpperCase());
         int var10010 = 3 >> 1;
         StringBuilder.append(String.substring(3 >> 1));
         var7++;
         StringBuilder.append(DrawMode.$("'"));
      } while (var3 != 0);

      StringBuilder.toString();
      return String.trim();
   }

   public static String $(String var0) {
      String var5 = var0;
      int var10000 = 3 << 3 ^ 3;
      int var10001 = 5 << 4 ^ 2 ^ 3;
      int var10002 = (3 ^ 5) << 4 ^ 2 << (4 ^ 5);
      String var9;
      String var10003 = var9 = var5;
      int var10004 = String.length();
      int var10005 = (int)(new char[var10004]);
      boolean var10007 = true;
      Object var7;
      Object var12 = var7 = var10004 - (2 ^ 3);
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

   public static int levenshteinDistance(String var0, String var1) {
      Timer.member_01AB();
      int var9 = (int)String.toCharArray();
      int var15;
      int var10003 = ((Object[])(var15 = (int)String.toCharArray())).length;
      int var10006 = 3 & 5;
      int[] var19 = new int[var10003 + (3 & 5)];
      int var10005 = 1;
      int[] var7 = var19;
      String var4 = var1;
      int var16 = 2 & 5;
      int var10004 = 1;
      int var13 = var16;

      while (true) {
         var10003 = ((Object[])var15).length;
         var10004 = 3 & 5;
         var10006 = 3 & 5;
         if (var16 < var10003 + var10004) {
            var7[var13] = var13++;
            var16 = var13;
            if (var4 == false) {
               continue;
            }
            break;
         }

         var16 = 1;
         boolean var29 = true;
         break;
      }

      int var14 = var16;

      label43:
      while (true) {
         var10003 = ((Object[])var9).length;
         var10006 = 2 ^ 3;
         var10003 += 2 ^ 3;

         while (var16 < var10003) {
            var16 = ((Object[])var15).length;
            var10005 = 3 >> 1;
            int[] var18 = new int[var16 + (3 >> 1)];
            int var31 = 1;
            int[] var8 = var18;
            var10003 = 3 >> 2;
            var10005 = 3 & 5;
            var16 = 3 & 5;
            var18[var10003] = var14;
            var31 = true;
            if (var4 != false) {
               return var16;
            }

            int var5 = var10005;

            while (true) {
               var10003 = ((Object[])var15).length;
               var31 = 5 >> 2;
               var10006 = 5 >> 2;
               if (var16 >= var10003 + var31) {
                  var14++;
                  var7 = var8;
                  var16 = var14;
                  continue label43;
               }

               var10005 = var7[var5];
               int var10008 = 5 >> 2;
               int var10 = var10005 + (5 >> 2);
               var10008 = 3 & 5;
               var31 = var8[var5 - (3 & 5)];
               int var10007 = 4 ^ 5;
               int var11 = var31 + (4 ^ 5);
               var10007 = 3 >> 1;
               int var12 = var7[var5 - (3 >> 1)];
               var10006 = 2 ^ 3;
               var16 = ((Object[])var9)[var14 - (2 ^ 3)];
               if (var4 == false) {
                  var10007 = 3 >> 1;
                  var10003 = ((Object[])var15)[var5 - (3 >> 1)];
                  if (var4 != false) {
                     break;
                  }

                  if (var16 != var10003) {
                     var12++;
                  }

                  var10003 = var5;
                  var31 = Math.min(Math.min(var10, var11), var12);
                  var5++;
                  var8[var10003] = var31;
                  var16 = var5;
               }
            }
         }

         return var7[((Object[])var15).length];
      }
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
