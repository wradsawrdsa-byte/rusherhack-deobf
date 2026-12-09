package org.rusherhack.core.command.exceptions;

import java.util.HashMap;
import java.util.Map;
import org.rusherhack.core.command.processing.CommandProcessingSink;

public final class BadSyntaxException extends CommandException {
   private static final Map e = new HashMap(13);

   public BadSyntaxException(String var1) {
      String var2 = var1;
      BadSyntaxException var3 = this;
      var3./* $VF: Unable to resugar constructor */<init>("Syntax error: " + var2);
   }

   @Override
   public boolean shouldPrintSyntax() {
      if (CommandException.getContext() != null) {
         int var1 = 4 ^ 5;
         return true ^ true;
      } else {
         boolean var10003 = true;
         return false;
      }
   }

   public BadSyntaxException(String var1, CommandProcessingSink var2) {
      CommandProcessingSink var3 = var2;
      BadSyntaxException var4 = this;
      var4./* $VF: Unable to resugar constructor */<init>("Syntax error: " + var1, var3);
   }

   private static String a(byte[] var0) {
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
