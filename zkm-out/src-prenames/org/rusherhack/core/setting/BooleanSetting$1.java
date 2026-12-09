package org.rusherhack.core.setting;

import java.util.Optional;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;

public final class BooleanSetting$1 extends Setting$SettingCommand<BooleanSetting> {
   @CommandExecutor
   @CommandExecutor$Argument("true/false")
   private String ƈ(Optional<Boolean> var1) {
      boolean var4 = BooleanSetting.i();
      BooleanSetting$1 var10 = this;
      Boolean var10003 = (Boolean)Setting.getValue();
      int var10004;
      if (!Boolean.booleanValue()) {
         var10004 = 3 >> 1;
         int var10006 = 3 >> 1;
      } else {
         var10004 = 0;
         boolean var11 = true;
      }

      Setting.setValue(Optional.orElse(Boolean.valueOf((var10004 != 0))));
      PlayerMessage.$(";$\u001caM2H5\u0007aM2");
      int var10007 = 1;
      Object[] var10005 = new Object[2];
      var10007 = true;
      var10007 = 2 & 5;
      boolean var10009 = true;
      ((Object[])var10007)[(BooleanSetting)var10.setting] = (int)Setting.getName();
      int var10010 = 5 >> 2;
      ((Object[])(5 >> 2))[(BooleanSetting)var10.setting] = (int)BooleanSetting.getDisplayValue();
      Object[] var9 = var10005;
      return String.format((String)var10005, var9);
   }

   public BooleanSetting$1(BooleanSetting var1, AbstractCommand var2, BooleanSetting var3) {
      BooleanSetting var4 = var3;
      BooleanSetting$1 var5 = this;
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
