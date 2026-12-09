package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.Optional;
import net.minecraft.class_1792;
import org.rusherhack.client.api.feature.command.arg.ItemReference;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.core.utils.Timer;

public final class AbstractCommand$4 extends AbstractCommand {
   @CommandExecutor
   @CommandExecutor$Argument({"item", "color"})
   public String ArgImpl11(ItemReference var1, Optional<Color> var2) {
      AbstractCommand$4 var5 = this;
      String var17 = ItemReference.description();
      class_1792[] var7;
      int var6 = (var7 = ItemReference.items()).length;
      Optional var10002 = 5 >> 3;
      boolean var10004 = true;
      Optional var16 = var10002;

      while (var10002 < var6) {
         class_1792 var8 = var7[var16];
         var10002 = var2;
         Optional.map(Color::getRGB);
         Integer var18 = Optional.orElseGet(var5.C_0271.k.Ӻ::getValueRGB);
         int var9 = Integer.intValue();
         var16++;
         int var14 = var9;
         ItemListSetting$4.ArgImpl3(var8, var14);
      }

      Timer.$("\u000b\\.].\u0018#L/Uj\u001d9\u0018>WjL\"]j\u001d9\u0018&Q9L");
      int var10005 = 1;
      Object[] var10003 = new Object[2];
      var10005 = true;
      var10005 = 5 >> 3;
      int var10007 = 1;
      var10003[var10005] = var17;
      var10007 = 4 ^ 5;
      ((Object[])(4 ^ 5))[var5.C_0271] = (int)ListSetting.getDisplayString();
      Object[] var15 = var10003;
      return String.format((String)var10003, var15);
   }

   public AbstractCommand$4(ItemListSetting$4 var1, AbstractCommand var2, String var3, String var4) {
      String var5 = var4;
      AbstractCommand$4 var6 = this;
      var6.C_0271 = var1;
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
