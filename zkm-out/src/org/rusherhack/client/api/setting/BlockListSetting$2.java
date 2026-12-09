package org.rusherhack.client.api.setting;

import java.util.HashMap;
import java.util.Map;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.impl.RusherhackImpl25;
import org.rusherhack.client.impl.RusherhackImpl38;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.setting.ListSetting;

public final class BlockListSetting$2 extends AbstractCommand {
   private static final Map d = new HashMap(13);

   public BlockListSetting$2(BlockListSetting var1, AbstractCommand var2, String var3, String var4) {
      String var5 = var4;
      BlockListSetting$2 var6 = this;
      var6.this$0 = var1;
      this(var2, var3, var5);
   }

   @CommandExecutor
   @CommandExecutor$Argument("block")
   public String removeBlock(BlockReference var1) {
      BlockListSetting$2 var4 = this;
      String var11 = BlockReference.description();
      if (ListSetting.removeAll(BlockReference.blocks())) {
         RusherhackImpl25.C_0121("U0j:q0cue9h6lu\"&'3u:jus=bu\"&'9n&s");
         int var15 = 1;
         Object[] var12 = new Object[2];
         var15 = true;
         var15 = 3 >> 2;
         int var19 = 1;
         var12[var15] = var11;
         var19 = 2 ^ 3;
         ((Object[])(2 ^ 3))[var4.this$0] = (int)ListSetting.getDisplayString();
         Object[] var9 = var12;
         return String.format((String)var12, var9);
      } else {
         RusherhackImpl38.U("\u0003l\u0006hGl\u0006qIk\u0006yIjH{\u0006vH?RwC?\u0003l\u0006sOlR");
         int var10006 = 1;
         Object[] var10004 = new Object[2];
         var10006 = true;
         var10006 = 3 >> 2;
         int var10008 = 1;
         var10004[var10006] = var11;
         var10008 = 4 ^ 5;
         ((Object[])(4 ^ 5))[var4.this$0] = (int)ListSetting.getDisplayString();
         Object[] var10 = var10004;
         return String.format((String)var10004, var10);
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
