package org.rusherhack.core.interfaces;

import org.rusherhack.client.api.feature.window.ResizeableWindow;

public interface INamed {
   default String getDisplayName() {
      return getName();
   }

   String getName();

   default String[] getAliases() {
      INamed var4 = this;
      ResizeableWindow.member_01E9();
      String var6 = getName();
      String var5 = getDisplayName();
      INamed var3 = var4;
      int var10003 = String.equals(var5);
      if (var3 == null) {
         if (var10003 != 0) {
            int var11 = 2 ^ 3;
            String[] var8 = new String[2 ^ 3];
            int var12 = 1;
            var12 = 3 ^ 3;
            boolean var15 = true;
            var8[var12] = var6;
            return var8;
         }

         var10003 = 2;
         boolean var10005 = true;
      }

      String[] var7 = new String[var10003];
      int var9 = 1;
      var9 = 2 & 5;
      int var10007 = 1;
      var7[var9] = var6;
      var10007 = 2 ^ 3;
      var7[2 ^ 3] = var5;
      return var7;
   }
}
