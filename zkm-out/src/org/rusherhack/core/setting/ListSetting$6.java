package org.rusherhack.core.setting;

import java.util.Collection;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;

public final class ListSetting$6 extends AbstractCommand {
   @CommandExecutor
   private String Module_150758() {
      String var10000 = "kOn_\"Y/N+X";
      Collection var10002 = ListSetting.getList();
      Collection.clear();
      Scrollbar.$((String)var10002);
      int var10005 = 2 ^ 3;
      Object[] var10003 = new Object[2 ^ 3];
      int var8 = 1;
      var8 = 2 & 5;
      boolean var10007 = true;
      ((Object[])var8)[this.this$0] = (int)ListSetting.getDisplayString();
      Object[] var7 = var10003;
      return String.format((String)var10003, var7);
   }

   public ListSetting$6(ListSetting var1, AbstractCommand var2, String var3, String var4) {
      String var5 = var4;
      ListSetting$6 var6 = this;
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
