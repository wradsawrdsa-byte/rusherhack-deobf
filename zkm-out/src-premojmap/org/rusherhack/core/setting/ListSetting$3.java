package org.rusherhack.core.setting;

import org.rusherhack.client.impl.render.RenderImpl7;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;

public final class ListSetting$3 extends AbstractCommand {
   @CommandExecutor
   @CommandExecutor$Argument("element")
   public String add(Object var1) {
      Object var9 = var1;
      var1 = this;
      String var11 = "^t{u{0:c?dp0kxz0:c?|vck";
      ListSetting var10001 = var1.this$0;
      ListSetting.add(var9);
      RenderImpl7.C_022D((String)var10001);
      int var10004 = 1;
      Object[] var10002 = new Object[2];
      var10004 = true;
      var10004 = 3 ^ 3;
      boolean var10006 = true;
      ((Object[])var10004)[var1.this$0] = (int)ListSetting.getElementDisplayName(var9);
      int var10007 = 3 & 5;
      ((Object[])(3 & 5))[var1.this$0] = (int)ListSetting.getDisplayString();
      Object[] var8 = var10002;
      return String.format((String)var10002, var8);
   }

   public ListSetting$3(ListSetting var1, AbstractCommand var2, String var3, String var4) {
      String var5 = var4;
      ListSetting$3 var6 = this;
      var6.this$0 = var1;
      this(var2, var3, var5);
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
