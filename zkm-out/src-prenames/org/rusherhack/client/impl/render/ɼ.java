package org.rusherhack.client.impl.render;

import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import net.minecraft.class_151;
import net.minecraft.class_2350;
import net.minecraft.class_243;

public final class ɼ {
   private final class_243 ƀ;
   private final class_2350 ϳ;
   private final class_243 ѥ;
   private final class_243 Ѷ;
   private final class_243 Ő;
   private static final DecimalFormat ӏ = new DecimalFormat();
   private static final Map d = new HashMap(13);

   public class_243[] ȡ() {
      int var10002 = 1;
      class_243[] var10000 = new class_243[4];
      var10002 = true;
      var10002 = 3 >> 2;
      int var10004 = 1;
      var10000[var10002] = this.ѥ;
      var10004 = 2 ^ 3;
      var10000[2 ^ 3] = this.Ѷ;
      boolean var4 = true;
      var10000[2] = this.ƀ;
      var4 = true;
      var10000[3] = this.Ő;
      return var10000;
   }

   public class_243 U() {
      return this.Ѷ;
   }

   private boolean ȱ(class_243 var1, class_243 var2, class_243 var3, class_243 var4, class_243 var5, class_243 var6, class_243 var7, class_243 var8) {
      String[] var11 = ԡ.ì();
      class_243 var12 = var8;
      boolean var10001 = class_243.equals(var2);
      if (var11 == null) {
         if (var10001) {
            boolean var10002 = class_243.equals(var4);
            if (var11 != null) {
               return (boolean)var3;
            }

            if (var10002) {
               boolean var10003 = class_243.equals(var6);
               if (var11 != null) {
                  return (boolean)var3;
               }

               if (var10003) {
                  boolean var10004 = class_243.equals(var12);
                  if (var11 != null) {
                     return (boolean)var3;
                  }

                  if (var10004) {
                     int var10006 = 4 ^ 5;
                     return true ^ true;
                  }
               }
            }
         }

         var10001 = false;
         boolean var13 = true;
      }

      return var10001;
   }

   @Override
   public String toString() {
      super.toString();
      class_243.toString();
      String var10004 = class_243.toString();
      class_243 var10005 = this.Ő;
      String var10006 = class_243.toString();
      class_243 var10007 = this.ƀ;
      String var3 = class_243.toString();
      class_243 var4 = var10007;
      String var5 = var10006;
      class_243 var6 = var10005;
      return var10004 + "{topLeft=" + var6 + ", topRight=" + var5 + ", bottomLeft=" + var4 + ", bottomRight=" + var3 + "}";
   }

   public class_243 Ȟ() {
      return this.ƀ;
   }

   public ɼ(class_243 var1, class_243 var2, class_243 var3, class_243 var4, class_2350 var5) {
      class_2350 var6 = var5;
      ɼ var7 = this;
      super();
      var7.ѥ = var1;
      var7.Ѷ = var2;
      var7.Ő = var3;
      var7.ƀ = var4;
      var7.ϳ = var6;
   }

   public class_2350 ԛ() {
      return this.ϳ;
   }

   @Override
   public int hashCode() {
      String[] var3 = ԡ.ì();
      int var10002 = 1;
      Object[] var10000 = new Object[4];
      var10002 = true;
      var10002 = 2 & 5;
      int var10004 = 1;
      var10000[var10002] = this.ѥ;
      var10004 = 5 >> 2;
      var10000[5 >> 2] = this.Ѷ;
      boolean var7 = true;
      var10000[2] = this.ƀ;
      var7 = true;
      var10000[3] = this.Ő;
      return Objects.hash(var10000);
   }

   public class_243 ւ() {
      return this.Ő;
   }

   private boolean Ʉ(ɼ var1) {
      String[] var4 = ԡ.ì();
      ɼ var37 = var1;
      var1 = this;
      class_243 var9 = var37.ƀ;
      class_243 var10 = var1.ƀ;
      class_243 var11 = var37.Ő;
      class_243 var12 = var1.Ő;
      class_243 var13 = var37.Ѷ;
      class_243 var14 = var1.Ѷ;
      class_243 var15 = var37.ѥ;
      boolean var10001 = ȱ(var1.ѥ, var15, var14, var13, var12, var11, var10, var9);
      if (var4 == null) {
         if (!var10001) {
            class_243 var16 = var37.ѥ;
            class_243 var17 = var1.ƀ;
            class_243 var18 = var37.Ő;
            class_243 var19 = var1.Ő;
            class_243 var20 = var37.ƀ;
            class_243 var21 = var1.Ѷ;
            class_243 var22 = var37.Ѷ;
            boolean var10002 = ȱ(var1.ѥ, var22, var21, var20, var19, var18, var17, var16);
            if (var4 != null) {
               return (boolean)var1;
            }

            if (!var10002) {
               class_243 var23 = var37.Ѷ;
               class_243 var24 = var1.ƀ;
               class_243 var25 = var37.ѥ;
               class_243 var26 = var1.Ő;
               class_243 var27 = var37.ƀ;
               class_243 var28 = var1.Ѷ;
               class_243 var29 = var37.Ő;
               boolean var10003 = ȱ(var1.ѥ, var29, var28, var27, var26, var25, var24, var23);
               if (var4 != null) {
                  return (boolean)var1;
               }

               label41:
               if (!var10003) {
                  class_243 var30 = var37.Ő;
                  class_243 var31 = var1.ƀ;
                  class_243 var32 = var37.Ѷ;
                  class_243 var33 = var1.Ő;
                  class_243 var34 = var37.ѥ;
                  class_243 var35 = var1.Ѷ;
                  class_243 var36 = var37.ƀ;
                  boolean var10004 = ȱ(var1.ѥ, var36, var35, var34, var33, var32, var31, var30);
                  if (var4 == null) {
                     if (var10004) {
                        break label41;
                     }

                     var10004 = false;
                     boolean var10006 = true;
                  }

                  return var10004;
               }
            }
         }

         var10001 = true;
         boolean var39 = true;
      }

      return var10001;
   }

   public class_243 Ђ() {
      return this.ѥ;
   }

   @Override
   public boolean equals(Object var1) {
      String[] var4 = ԡ.ì();
      Object var5 = var1;
      var1 = this;
      if (var1 == var5) {
         int var8 = 3 >> 1;
         return (3 >> 1 != 0);
      } else if (var5 != null && var1.getClass() == var5.getClass()) {
         this = (ɼ)var5;
         return Ʉ(this);
      } else {
         boolean var10002 = true;
         return false;
      }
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
