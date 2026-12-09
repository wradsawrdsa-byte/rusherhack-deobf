package org.rusherhack.client.api.setting;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_1299;
import org.rusherhack.client.impl.RusherhackImpl31;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.setting.ListSetting;

public final class EntityTypeListSetting$2 extends AbstractCommand {
   private static final Map d = new HashMap(13);

   public EntityTypeListSetting$2(EntityTypeListSetting var1, AbstractCommand var2, String var3, String var4) {
      String var5 = var4;
      EntityTypeListSetting$2 var6 = this;
      var6.this$0 = var1;
      this(var2, var3, var5);
   }

   @CommandExecutor
   @CommandExecutor$Argument("entity type")
   public String remove(class_1299<?> var1) {
      EntityTypeListSetting$2 var4 = this;
      String var11 = EntityTypeListSetting.getElementDisplayName(var1);
      if (ListSetting.remove(var1)) {
         RusherhackImpl31.p("\u0010//%4/&j'$6#63b>;:'jg9b,0%/j6\"'jg9b&+96");
         int var15 = 1;
         Object[] var12 = new Object[2];
         var15 = true;
         var15 = 5 >> 3;
         int var19 = 1;
         var12[var15] = var11;
         var19 = 2 ^ 3;
         ((Object[])(2 ^ 3))[var4.this$0] = (int)ListSetting.getDisplayString();
         Object[] var9 = var12;
         return String.format((String)var12, var9);
      } else {
         StringCapture.$("j<o8.<o! ;o) :!+o&!o;'*oj<o#&<;");
         int var10005 = 1;
         Object[] var10003 = new Object[2];
         var10005 = true;
         var10005 = 3 >> 2;
         int var10007 = 1;
         var10003[var10005] = var11;
         var10007 = 2 ^ 3;
         ((Object[])(2 ^ 3))[var4.this$0] = (int)ListSetting.getDisplayString();
         Object[] var10 = var10003;
         return String.format((String)var10003, var10);
      }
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
