package org.rusherhack.client.api.setting;

import org.rusherhack.client.api.feature.command.arg.ItemReference;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.setting.ListSetting;

public final class ItemListSetting$1 extends AbstractCommand {
   public ItemListSetting$1(ItemListSetting var1, AbstractCommand var2, String var3, String var4) {
      String var5 = var4;
      ItemListSetting$1 var6 = this;
      var6.this$0 = var1;
      this(var2, var3, var5);
   }

   @CommandExecutor
   @CommandExecutor$Argument("item")
   public String add(ItemReference var1) {
      ItemListSetting$1 var4 = this;
      String var10 = ItemReference.description();
      String var10001 = "X\r}\f}Ip\u001d|\u00049LjIm\u00069\u001dq\f9LjIu\u0000j\u001d";
      ListSetting.addAll(ItemReference.items());
      WindowViewHandlerBase.$((String)var1);
      int var10006 = 1;
      Object[] var10004 = new Object[2];
      var10006 = true;
      var10006 = 2 & 5;
      int var10008 = 1;
      var10004[var10006] = var10;
      var10008 = 4 ^ 5;
      ((Object[])(4 ^ 5))[var4.this$0] = (int)ListSetting.getDisplayString();
      Object[] var9 = var10004;
      return String.format((String)var10004, var9);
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
