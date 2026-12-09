package org.rusherhack.client.impl;

import org.rusherhack.client.api.utils.objects.Scrollbar;

public enum C_03BB {
   WHITELIST,
   BLACKLIST;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String var10002 = org.rusherhack.client.impl.render.RenderImpl3.Ǥ("b\u0010|\fp\u0014|\u000ba");
      int var10003 = 3 & 4;
      int var10005 = 1;
      WHITELIST = new C_03BB();
      var10002 = Scrollbar.$("~\u0002}\rw\u0002u\u001dh");
      var10005 = 4 ^ 5;
      BLACKLIST = new C_03BB();
   }

   private static C_03BB[] Rusherhack$109() {
      int var10002 = 1;
      C_03BB[] var10000 = new C_03BB[2];
      var10002 = true;
      var10002 = 2 & 5;
      int var10004 = 1;
      var10000[var10002] = WHITELIST;
      var10004 = 5 >> 2;
      var10000[5 >> 2] = BLACKLIST;
      return var10000;
   }

   C_03BB() {
      int var3 = var2;
      C_03BB var4 = this;
      this(var1, var3);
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
