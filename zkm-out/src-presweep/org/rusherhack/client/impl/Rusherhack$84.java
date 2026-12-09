package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_151;
import net.minecraft.class_1937;
import net.minecraft.class_243;
import net.minecraft.class_5321;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.core.serialize.TextSerializable;

public final class Rusherhack$84 implements TextSerializable {
   public final class_243 Rusherhack$113;
   public final class_5321<class_1937> B;
   private static final Map d = new HashMap(13);

   public Rusherhack$84(class_5321<class_1937> var1, class_243 var2) {
      class_243 var3 = var2;
      Rusherhack$84 var4 = this;
      super();
      var4.B = var1;
      var4.Rusherhack$113 = var3;
   }

   public class_5321<class_1937> İ() {
      return this.B;
   }

   @Override
   public boolean deserialize(Object var1) {
      Object var2 = var1;
      return Rusherhack$92((String)var2);
   }

   public String ModuleCommand$2() {
      String var3 = Ͱ.Շ();
      Rusherhack$84 var4 = this;
      String var10;
      if (var4.B.equals(class_1937.field_25181)) {
         var10 = RusherhackImpl31.p("'$&");
      } else if (var4.B.equals(class_1937.field_25180)) {
         var10 = PlayerInput.$("\u001bX\u0001U\u0010O");
      } else {
         var10 = RusherhackImpl31.p("-<'85%0&&");
      }

      PlayerInput.$("\u0018\u0006\u0007PNO\u0018\u0006\u0007PN");
      int var10003 = 1;
      Object[] var10001 = new Object[4];
      var10003 = true;
      var10003 = 3 & 4;
      int var10005 = 1;
      var10001[var10003] = var10;
      var10005 = 3 & 5;
      ((Object[])(3 & 5))[var4.Rusherhack$113] = (int)class_243.method_10216();
      boolean var10006 = true;
      ((Object[])2)[var4.Rusherhack$113] = (Object)class_243.method_10214();
      boolean var10007 = true;
      ((Object[])3)[var4.Rusherhack$113] = (Object)class_243.method_10215();
      Object[] var9 = var10001;
      return String.format((String)var10001, var9);
   }

   public boolean Rusherhack$92(String var1) {
      int var10000 = 2 & 5;
      boolean var10002 = true;
      return (var10000 != 0);
   }

   @Override
   public boolean equals(Object var1) {
      String var4 = Ͱ.Շ();
      Object var5 = var1;
      var1 = this;
      Z var8 = var1;
      if (var4 != null) {
         if (var1 == var5) {
            int var12 = 3 & 5;
            return true & true;
         }

         var8 = (Z)var5;
      }

      var8 = var8 instanceof Rusherhack$84;
      if (var4 != null) {
         if (var9) {
            boolean var10 = (this = (Rusherhack$84)var5).B.equals(var1.B);
            if (var4 != null) {
               if (var10) {
                  class_243 var13 = this.Rusherhack$113;
                  boolean var10001 = class_243.equals(var1.Rusherhack$113);
                  if (var4 == null) {
                     return (boolean)var13;
                  }

                  if (var10001) {
                     int var10003 = 2 ^ 3;
                     return true ^ true;
                  }
               }

               var10 = false;
               boolean var11 = true;
            }

            return var10;
         }

         var9 = false;
         boolean var10002 = true;
      }

      return var9;
   }

   public class_243 ҫ() {
      return this.Rusherhack$113;
   }

   @Override
   public Object serialize() {
      return ModuleCommand$2();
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
