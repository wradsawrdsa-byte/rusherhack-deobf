package org.rusherhack.client.api.setting;

import net.minecraft.class_1299;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.core.utils.Timer;

public final class EntityTypeListSetting$1 extends AbstractCommand {
   public EntityTypeListSetting$1(EntityTypeListSetting var1, AbstractCommand var2, String var3, String var4) {
      String var5 = var4;
      EntityTypeListSetting$1 var6 = this;
      var6.this$0 = var1;
      this(var2, var3, var5);
   }

   @CommandExecutor
   @CommandExecutor$Argument("entity type")
   public String add(class_1299<?> var1) {
      class_1299 var9 = var1;
      EntityTypeListSetting$1 var11 = this;
      ListSetting.add(var9);
      String var10 = EntityTypeListSetting.getElementDisplayName(var9);
      Timer.$("y.\\/\\j]$L#L3\u0018>A:]j\u001d9\u0018>WjL\"]j\u001d9\u0018&Q9L");
      int var10005 = 1;
      Object[] var10003 = new Object[2];
      var10005 = true;
      var10005 = 3 ^ 3;
      int var10007 = 1;
      var10003[var10005] = var10;
      var10007 = 5 >> 2;
      ((Object[])(5 >> 2))[var11.this$0] = (int)ListSetting.getDisplayString();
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
