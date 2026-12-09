package org.rusherhack.core.utils;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.api.utils.objects.Scrollbar;

public final class Version implements Comparable<Version> {
   private final int member_0397;
   private final int Module_CC6D98;
   private final int field_0240;
   private static final Map d = new HashMap(13);

   @Override
   public int hashCode() {
      boolean var10003 = true;
      int var10000 = this.Module_CC6D98 * 10000;
      boolean var10004 = true;
      return var10000 + this.member_0397 * 100 + this.field_0240;
   }

   public int getPatch() {
      return this.field_0240;
   }

   public static Version fromString(String var0) {
      String var10001 = Scrollbar.$("g\u0010\fc\u0005`a");
      String var10 = "";
      String.replaceAll(var10001, var10);
      String[] var3 = String.split(EnchantReference.$("ml"));
      int var10004 = 1;
      int[] var10002 = new int[3];
      var10004 = true;
      int[] var11 = var10002;
      int var12 = 3 & 4;
      var10004 = true;

      for (int var5 = var12; var12 < var3.length; var12 = var5) {
         int var10003 = var5;
         var10004 = Integer.parseInt(var3[var5]);
         var5++;
         var11[var10003] = var10004;
      }

      int var10005 = 3 >> 2;
      boolean var10007 = true;
      var10004 = var11[var10005];
      int var10008 = 2 ^ 3;
      var10005 = var11[2 ^ 3];
      boolean var10009 = true;
      return new Version(var10004, var10005, var11[2]);
   }

   public static String $(String var0) {
      String var5 = var0;
      int var10000 = (3 ^ 5) << 4 ^ 3 << 2 ^ 2 ^ 3;
      int var10001 = (3 ^ 5) << 4 ^ 3 << (2 ^ 3);
      int var10002 = (2 ^ 5) << 4 ^ 4 << (5 >> 2);
      String var9;
      String var10003 = var9 = var5;
      int var10004 = String.length();
      int var10005 = (int)(new char[var10004]);
      boolean var10007 = true;
      Object var7;
      Object var13 = var7 = var10004 - (4 ^ 5);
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

   public int getMinor() {
      return this.member_0397;
   }

   public int compareTo(Version var1) {
      int var4 = Timer.method_040F();
      Version var5 = var1;
      var1 = this;
      if (var1.Module_CC6D98 != var5.Module_CC6D98) {
         return var1.Module_CC6D98 - var5.Module_CC6D98;
      }

      if (var1.member_0397 != var5.member_0397) {
         return var1.member_0397 - var5.member_0397;
      }

      if (var1.field_0240 != var5.field_0240) {
         return var1.field_0240 - var5.field_0240;
      }

      boolean var10002 = true;
      return 0;
   }

   public Version(int var1, int var2, int var3) {
      int var4 = var3;
      Version var5 = this;
      super();
      var5.Module_CC6D98 = var1;
      var5.member_0397 = var2;
      var5.field_0240 = var4;
   }

   public String getString(boolean var1) {
      Version var5;
      label20: {
         var5 = this;
         int var10000 = Timer.method_040F();
         StringBuilder var6 = new StringBuilder();
         int var4 = var10000;
         StringBuilder.append(var5.Module_CC6D98);
         StringBuilder var10003 = var6;
         StringBuilder.append(Scrollbar.$("\u0012"));
         StringBuilder.append(var5.member_0397);
         if (var4 != 0) {
            if (var6 != false) {
               break label20;
            }

            var10003 = var5.field_0240;
         }

         if (var10003 == false) {
            return StringBuilder.toString();
         }
      }

      StringBuilder.append(EnchantReference.$("l"));
      StringBuilder.append(var5.field_0240);
      return StringBuilder.toString();
   }

   public int getMajor() {
      return this.Module_CC6D98;
   }

   @Override
   public String toString() {
      int var10003 = 5 >> 2;
      return getString((5 >> 2 != 0));
   }

   @Override
   public boolean equals(Object var1) {
      int var4 = Timer.member_01AB();
      Object var5 = var1;
      var1 = this;
      if (var5 instanceof Version var6) {
         if (var1.Module_CC6D98 == var6.Module_CC6D98 && var1.member_0397 == var6.member_0397 && var1.field_0240 == var6.field_0240) {
            int var9 = 3 & 5;
            return true & true;
         } else {
            boolean var8 = true;
            return false;
         }
      } else {
         boolean var10002 = true;
         return false;
      }
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }

   private static String keyCodec(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            int var6 = (char)((char)(var5 & 31) << 6);
            var5 = var0[++var4];
            var6 = (char)(var6 | (char)(var5 & 63));
            var3[var1++] = (char)var6;
         } else if (var4 < var2 - 2) {
            int var12 = (char)((char)(var5 & 15) << '\f');
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63) << 6);
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63));
            var3[var1++] = (char)var12;
         }
      }

      return new String(var3, 0, var1);
   }
}
