package org.rusherhack.core.setting;

import org.rusherhack.client.impl.render.RenderImpl3;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;

public final class Setting$1 extends Setting$SettingCommand {
   public Setting$1(Setting var1, AbstractCommand var2, Setting var3) {
      Setting var4 = var3;
      Setting$1 var5 = this;
      this(var2, var4);
   }

   @CommandExecutor
   @CommandExecutor$Argument("value")
   private String Չ(Setting$ValueHolder var1) {
      Setting$ValueHolder var9 = var1;
      Setting$1 var10 = this;
      String var11 = "\u000bP,\u0015}FxA7\u0015}F";
      Setting.setValueObj(Setting$ValueHolder.value());
      RenderImpl3.Ǥ((String)var9);
      int var10005 = 1;
      Object[] var10003 = new Object[2];
      var10005 = true;
      var10005 = 2 & 5;
      boolean var10007 = true;
      ((Object[])var10005)[var10.setting] = (int)Setting.getName();
      int var10008 = 3 & 5;
      ((Object[])(3 & 5))[var10.setting] = (int)Setting.getDisplayValue();
      Object[] var8 = var10003;
      return String.format((String)var10003, var8);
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
