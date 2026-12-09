package org.rusherhack.core.command.exceptions;

import net.minecraft.class_151;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.setting.Setting;

public class CommandException extends Exception {
   private CommandProcessingSink TextHudElementImpl3;
   private static Setting[] ListHudElement$ListItem$3;

   public static String $(String var0) {
      String var5 = var0;
      int var10000 = 2 << 3 ^ 2;
      int var10001 = 5 << 4;
      int var10002 = (2 ^ 5) << 3 ^ 2;
      String var9;
      String var10003 = var9 = var5;
      int var10004 = String.length();
      int var10005 = (int)(new char[var10004]);
      boolean var10007 = true;
      Object var7;
      Object var13 = var7 = var10004 - (2 ^ 3);
      char[] var3 = (char[])var10005;
      String var6 = var10003;
      Object var10 = var13;
      int var4 = var10001;

      while (var10 >= 0) {
         var10 = var3;
         var10002 = (int)var7;
         var10004 = String.charAt((int)var7);
         var7--;
         ((Object[])var10002)[var9] = (char)(var10004 ^ var4);
         if (var7 < 0) {
            break;
         }

         var10004 = (int)(var7--);
         ((Object[])var10004)[var9] = (char)(String.charAt(var10004) ^ var6);
      }

      return new String(var3);
   }

   public void setContext(CommandProcessingSink var1) {
      CommandProcessingSink var9 = var1;
      CommandException var10 = this;
      CommandProcessingSink var8 = var9;
      var10.TextHudElementImpl3 = var8;
   }

   public CommandException(String var1, CommandProcessingSink var2) {
      CommandProcessingSink var12 = var2;
      CommandException var13 = this;
      Ǆ();
      this(var1);
      Object var10 = null;
      var13.TextHudElementImpl3 = (CommandProcessingSink)var10;
      CommandProcessingSink var11 = var12;
      var13.TextHudElementImpl3 = var11;
   }

   public CommandException(String var1) {
      String var9 = var1;
      CommandException var10 = this;
      this(var9);
      Object var8 = null;
      var10.TextHudElementImpl3 = (CommandProcessingSink)var8;
   }

   public boolean shouldPrintSyntax() {
      int var10000 = 5 >> 3;
      boolean var10002 = true;
      return (var10000 != 0);
   }

   public CommandProcessingSink getContext() {
      return this.TextHudElementImpl3;
   }

   public CommandException(String var1, CommandProcessingSink var2, Throwable var3) {
      Throwable var13 = var3;
      var3 = this;
      Ǆ();
      this(var1, var13);
      Object var11 = null;
      var3.TextHudElementImpl3 = (CommandProcessingSink)var11;
      CommandProcessingSink var12 = var2;
      var3.TextHudElementImpl3 = var12;
   }

   public CommandException(String var1, Throwable var2) {
      Throwable var10 = var2;
      var2 = this;
      this(var1, var10);
      Object var9 = null;
      var2.TextHudElementImpl3 = (CommandProcessingSink)var9;
   }

   public static void t(Setting[] var0) {
      ListHudElement$ListItem$3 = var0;
   }

   public static Setting[] Ǆ() {
      return ListHudElement$ListItem$3;
   }

   static {
      if (Ǆ() == null) {
         t(new Setting[5]);
      }
   }

   private static class_151 b(class_151 var0) {
      return var0;
   }
}
