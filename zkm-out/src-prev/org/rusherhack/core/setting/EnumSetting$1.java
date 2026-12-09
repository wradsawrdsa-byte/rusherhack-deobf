package org.rusherhack.core.setting;

import java.util.Optional;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;

public final class EnumSetting$1 extends Setting$SettingCommand {
   public EnumSetting$1(EnumSetting var1, AbstractCommand var2, EnumSetting var3) {
      EnumSetting var4 = var3;
      EnumSetting$1 var5 = this;
      this(var2, var4);
   }

   @CommandExecutor
   @CommandExecutor$Argument("value")
   private String Ԍ(Optional<Setting$ValueHolder> var1) {
      label21: {
         label20: {
            boolean var4 = BooleanSetting.ʴ();
            var10 = this;
            if (!var4) {
               if (!Optional.isPresent()) {
                  break label20;
               }

               Setting$ValueHolder var10003 = (Setting$ValueHolder)Optional.get();
               Setting.setValueObj(Setting$ValueHolder.value());
            }

            if (!var4) {
               break label21;
            }
         }

         EnumSetting.increment();
      }

      EnchantReference.$("b'Eb\u00141\u00116^b\u00141");
      int var11 = 1;
      Object[] var10001 = new Object[2];
      var11 = true;
      var11 = 5 >> 3;
      boolean var10005 = true;
      ((Object[])var11)[(EnumSetting)var10.setting] = (int)Setting.getName();
      int var10006 = 3 & 5;
      ((Object[])(3 & 5))[(EnumSetting)var10.setting] = (int)EnumSetting.getDisplayValue();
      Object[] var9 = var10001;
      return String.format((String)var10001, var9);
   }

   private static class_151 a(class_151 var0) {
      return var0;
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
