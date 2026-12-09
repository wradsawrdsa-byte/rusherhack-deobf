package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.utils.Pair;

public final class CommandImpl5 extends Command {
   private static final long elementCodec = 124270294168741L;
   private static final Map g = new HashMap(13);

   public CommandImpl5() {
      super(method_00C1.member_04FE(")83>!."), Pair.$("}'N/E-ZhD'M=E-\t<F/N$LhG']!O!J)]!F&Z"));
   }

   @CommandExecutor
   @CommandExecutor$Argument("module")
   public String RusherhackImpl4(Module var1) {
      long var2 = elementCodec ^ 76512780739361L;
      String var4 = Rusherhack$130.member_0256();
      Module var10 = var1;
      int var10002;
      if (!Module.shouldNotify()) {
         var10002 = 4 ^ 5;
         int var10004 = 4 ^ 5;
      } else {
         var10002 = 0;
         boolean var13 = true;
      }

      Module.setNotify((var10002 != 0));
      var10002 = 6428;
      long var10003 = 1865029734783640030L ^ var2;
      method_00C1.member_04FE("r4wb$`$g9(#.1.4&#.8)$");
      int var10005 = 1;
      Object[] var12 = new Object[2];
      var10005 = true;
      var10005 = 5 >> 3;
      boolean var10007 = true;
      ((Object[])var10005)[var10] = (int)(Module.shouldNotify() ? Pair.$("l&H*E-M") : method_00C1.member_04FE("\u0003>46%;\"3"));
      int var10008 = 5 >> 2;
      ((Object[])(5 >> 2))[var10] = (int)Module.getName();
      Object[] var9 = var12;
      return String.format((String)var12, var9);
   }

   private static String elementCodec(byte[] var0) {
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
