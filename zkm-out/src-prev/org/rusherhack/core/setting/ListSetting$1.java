package org.rusherhack.core.setting;

import java.util.Optional;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.utils.Timer;

public final class ListSetting$1 extends Setting$SettingCommand {
   @CommandExecutor
   @CommandExecutor$Argument("true/false")
   private String ͳ(Optional<Boolean> var1) {
      boolean var4 = BooleanSetting.ʴ();
      ListSetting$1 var10 = this;
      int var10002;
      if (!ListSetting.isToggled()) {
         var10002 = 2 ^ 3;
         int var10004 = 2 ^ 3;
      } else {
         var10002 = 0;
         boolean var11 = true;
      }

      ListSetting.setToggled((var10002 != 0));
      Timer.$("\u0019]>\u0018oKjL%\u0018oK");
      int var10005 = 1;
      Object[] var10003 = new Object[2];
      var10005 = true;
      var10005 = 2 & 5;
      boolean var10007 = true;
      ((Object[])var10005)[(ListSetting)var10.setting] = (int)Setting.getName();
      int var10008 = 3 >> 1;
      ((Object[])(3 >> 1))[(ListSetting)var10.setting] = (int)ListSetting.getDisplayValue();
      Object[] var9 = var10003;
      return String.format((String)var10003, var9);
   }

   public ListSetting$1(ListSetting var1, AbstractCommand var2, ListSetting var3) {
      ListSetting var4 = var3;
      ListSetting$1 var5 = this;
      var5.this$0 = var1;
      this(var2, var4);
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
