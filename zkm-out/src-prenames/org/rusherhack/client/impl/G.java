package org.rusherhack.client.impl;

import java.util.Collection;
import org.rusherhack.client.api.feature.command.arg.PlayerReference;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.core.setting.ListSetting;

public final class g extends Z {
   public g(ѯ var1, PanelBase var2, ŝ var3) {
      ŝ var4 = var3;
      var3 = this;
      var3.ǆ = var1;
      this(var2, var4);
   }

   @Override
   public boolean ф() {
      int var10002 = 2 ^ 3;
      return true ^ true;
   }

   @Override
   public String Қ() {
      PlayerReference.$("/\u0002\u0003\u0012J*\u0003\u0015\u001eFBC\u0019O");
      int var10003 = 2 ^ 3;
      Object[] var10001 = new Object[2 ^ 3];
      boolean var8 = true;
      var8 = (3 >> 2 != 0);
      boolean var10005 = true;
      ((Object[])((ListSetting)ѯ.Ř(this.ǆ)))[ListSetting.getList()] = Collection.size();
      Object var7 = var8;
      return String.format((String)var10001, (Object[])var7);
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      boolean var8 = ȣ.İ();
      int var9 = var5;
      g var10 = this;
      if (ŝ.ͷ(var1, var3)) {
         org.rusherhack.client.џ.ę();
         Ǳ.popupWindow(new ȣ(var10.ǆ));
         int var10005 = 4 ^ 5;
         return true ^ true;
      } else {
         return var10.mouseClicked(var1, var3, var9);
      }
   }

   private static String b(byte[] var0) {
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
