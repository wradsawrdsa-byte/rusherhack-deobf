package org.rusherhack.client;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_1060;
import net.minecraft.class_151;
import net.minecraft.class_2960;
import net.minecraft.class_310;

public class ț implements AutoCloseable {
   public static int Ϋ;
   public class_2960 Ѵ;
   public int ɘ;
   public int ȫ;
   public class_1043 ѕ;
   private static int[] ɔ;
   private static final long b = 69072698731250L;
   private static final Map e = new HashMap(13);

   static {
      int[] var10000 = new int[3];
      ҟ(var10000);
      int var0 = 3 >> 2;
      boolean var10002 = true;
      Ϋ = var0;
   }

   public class_1043 ԑ() {
      return this.ѕ;
   }

   public ț() {
      int var10001 = 3 & 4;
      int var10003 = 3 >> 2;
      super();
      Object var7 = null;
      this.ѕ = (class_1043)var7;
      Object var8 = null;
      this.Ѵ = (class_2960)var8;
      boolean var10005 = true;
      int var9 = var10003;
      this.ȫ = var9;
      boolean var11 = true;
      int var10 = var10001;
      this.ɘ = var10;
   }

   public int ӝ() {
      return this.ɘ;
   }

   public class_2960 и() {
      return this.Ѵ;
   }

   public void ƪ(class_1011 var1) {
      long var2 = b ^ 135768501333948L;
      int[] var4 = ȉ();
      ț var5 = this;
      ț var10000 = var5;
      if (var4 != null) {
         if (var5.ѕ != null) {
            class_1043.close();
         }

         var10000 = var5;
      }

      int var10002 = 3 >> 2;
      Object var10;
      Object var10004 = var10 = null;
      var5.Ѵ = (class_2960)var10;
      Object var11 = var10004;
      var5.ѕ = (class_1043)var11;
      var10004 = true;
      int var12;
      int var10001 = var12 = var10002;
      var5.ɘ = var12;
      int var13 = var10001;
      var10000.ȫ = var13;
      if (var4 != null) {
         if (var1 == null) {
            return;
         }

         int var14 = class_1011.method_4307();
         ((ț)var1).ȫ = var14;
         int var15 = class_1011.method_4323();
         var5.ɘ = var15;
      }

      int var21 = Ϋ;
      Ϋ += 3 >> 1;
      String var20 = "rusherhack-dynamic-texture/" + var21;
      int var22 = 646;
      long var23 = 166047815760168094L ^ var2;
      int var10011 = 3 & 5;
      class_1043 var16 = new class_1043(var20, var5.ȫ, var5.ɘ, true & true);
      var5.ѕ = var16;
      String var17 = var20;
      class_2960 var18 = class_2960.method_60655("rusherhack", var17);
      var5.Ѵ = var18;
      class_310.method_1531();
      class_1043 var19 = var5.ѕ;
      class_1060.method_4616(var5.Ѵ, var19);
      class_1043.method_4526(var1);
      class_1043.method_4524();
   }

   @Override
   public void close() {
      int[] var3 = ȉ();
      ț var10000 = this;
      if (var3 != null) {
         if (this.ѕ != null) {
            class_1043.close();
         }

         var10000 = this;
      }

      int var10002 = 3 & 4;
      boolean var10004 = true;
      int var8;
      int var10001 = var8 = var10002;
      var10000.ɘ = var8;
      int var9 = var10001;
      var10000.ȫ = var9;
   }

   public int Ԁ() {
      return this.ȫ;
   }

   public static void ҟ(int[] var0) {
      ɔ = var0;
   }

   public static int[] ȉ() {
      return ɔ;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static String a(byte[] var0) {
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
