package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Pair;

public final class testCommand extends Command {
   private final boolean Module_4E234A;
   private static Setting[] member_01D7;
   private static final Map g = new HashMap(13);

   public testCommand() {
      method_0553();
      int var10003 = 2 ^ 3;
      super(Pair.$("<L;]"), org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("L\u0010k\u0001q\u001b\u007fU{\u001au\u0018y\u001b|"));
      boolean var10005 = true;
      this.Module_4E234A = (var10003 != 0);
      AbstractCommand.registerSubCommand(new member_01D9(this, Pair.$("L0M-L"), org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("|\u001a}\u00068\u0001p\u00108\u0010`X|\u0010}")));
      testCommand var3 = this;
      if (var3 == null) {
         Setting.member_01EC(true);
      }
   }

   @CommandExecutor
   @CommandExecutor$Argument("enum")
   private String Module_20654F(method_014C var1) {
      return "Tested " + method_014C.name();
   }

   public static void member_0267(Setting[] var0) {
      member_01D7 = var0;
   }

   public static Setting[] method_0553() {
      return member_01D7;
   }

   static {
      Setting[] var10000 = new Setting[5];
      member_0267(var10000);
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
