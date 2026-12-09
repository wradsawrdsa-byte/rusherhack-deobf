package org.rusherhack.core.command.argument.parser.impl;

import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.processing.CommandProcessingSink;

public final class StringCapturerArg implements IArg<StringCapture> {
   private static int ը;

   public StringCapture parse(CommandProcessingSink var1, String var2) {
      String var3 = var2;
      StringCapture var10001 = new StringCapture();
      this(String.trim());
      return var10001;
   }

   @Override
   public boolean captureRemaining() {
      int var10002 = 3 & 5;
      return true & true;
   }

   public static void Ո(int var0) {
      ը = var0;
   }

   public static int Ռ() {
      return ը;
   }

   public static int BooleanSetting$8() {
      int var0 = Ռ();
      return var0 == 0 ? 18 : 0;
   }

   static {
      if (Ռ() == 0) {
         Ո(120);
      }
   }
}
