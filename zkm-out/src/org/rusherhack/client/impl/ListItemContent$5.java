package org.rusherhack.client.impl;

import net.minecraft.IdentifierException;
import org.rusherhack.client.api.ui.window.content.ListItemContent;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.core.setting.ListSetting;

public final class ListItemContent$5 extends ListItemContent {
   private final z member_04F4;
   private final Object Rusherhack$25;

   public ListItemContent$5(ResizeableWindow$2 var1, Object var2, z var3) {
      z var4 = var3;
      ListItemContent$5 var5 = this;
      var5.member_01A6 = var1;
      this(var1, var4);
      var5.Rusherhack$25 = var2;
      var5.member_04F4 = var4;
   }

   @Override
   public void onDoubleClick() {
      ListSetting var10001 = (ListSetting)RusherhackImpl41.field_0551();
      ListSetting.remove(this.Rusherhack$25);
      int var7 = 2 ^ 3;
      this.member_01A6.member_0514 = (var7 != 0);
   }

   @Override
   public String getAsString(ListView$Column var1) {
      boolean var4 = ResizeableWindow$2.member_0130();
      ListItemContent$5 var5 = this;
      Object var10000 = 3 ^ 3;
      boolean var10002 = true;
      Object var7 = var10000;

      while (true) {
         if (var10000 >= var5.member_04F4.member_0256.length) {
            var10000 = org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("\u001bm\u0019t");
            break;
         }

         String var6 = var5.member_04F4.member_0256[var7];
         var10000 = var1;
         ListView$Column.getName();
         if (var4) {
            break;
         }

         var10002 = String.equalsIgnoreCase(var6);
         if (!var4) {
            if (var10002) {
               ListSetting var10003 = (ListSetting)RusherhackImpl41.field_0551();
               String[] var8;
               int var10004 = (var8 = ListSetting.getElementAttributes(var5.Rusherhack$25)).length;
               if (var4) {
                  continue;
               }

               if (var10004 > var7) {
                  return var8[var7];
               }
            }

            var7++;
         }
      }

      return (String)var10000;
   }

   private static IdentifierException elementCodec(IdentifierException var0) {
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
