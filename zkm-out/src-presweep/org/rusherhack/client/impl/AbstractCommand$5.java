package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.Optional;
import net.minecraft.class_2248;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.setting.ListSetting;

public final class AbstractCommand$5 extends AbstractCommand {
   public AbstractCommand$5(BlockListSetting$4 var1, AbstractCommand var2, String var3, String var4) {
      String var5 = var4;
      AbstractCommand$5 var6 = this;
      var6.Ǯ = var1;
      this(var2, var3, var5);
   }

   @CommandExecutor
   @CommandExecutor$Argument({"block", "color"})
   public String Ձ(BlockReference var1, Optional<Color> var2) {
      AbstractCommand$5 var7 = this;
      String var19 = BlockReference.description();
      class_2248[] var8;
      int var6 = (var8 = BlockReference.blocks()).length;
      Optional var10002 = 3 ^ 3;
      boolean var10004 = true;
      Optional var18 = var10002;

      while (var10002 < var6) {
         class_2248 var5 = var8[var18];
         var10002 = var2;
         Optional.map(Color::getRGB);
         class_2248 var17 = var5;
         AbstractCommand$5 var16 = var7;
         Integer var20 = Optional.orElseGet(() -> var16.lambda$addBlock$0(var17));
         int var9 = Integer.intValue();
         var18++;
         int var14 = var9;
         BlockListSetting$4.Շ(var5, var14);
      }

      PlayerMessage.$("\u0000\f%\r%H#\u0004.\u000b*Hd\u001ba\u001c.H5\u0000$Hd\u001ba\u0004(\u001b5");
      int var10005 = 1;
      Object[] var10003 = new Object[2];
      var10005 = true;
      var10005 = 2 & 5;
      int var10007 = 1;
      var10003[var10005] = var19;
      var10007 = 5 >> 2;
      ((Object[])(5 >> 2))[var7.Ǯ] = (int)ListSetting.getDisplayString();
      Object[] var15 = var10003;
      return String.format((String)var10003, var15);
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
