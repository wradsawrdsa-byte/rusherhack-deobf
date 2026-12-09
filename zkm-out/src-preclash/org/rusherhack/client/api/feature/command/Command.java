package org.rusherhack.client.api.feature.command;

import org.rusherhack.client.api.Globals;
import org.rusherhack.core.command.AbstractCommand;

public abstract class Command extends AbstractCommand implements Globals {
   private static String Render$18;

   public Command(String var1, String var2) {
      String var6 = var2;
      Command var7 = this;
      member_04CB();
      this(var1, var6);
   }

   public static void Rusherhack$105(String var0) {
      Render$18 = var0;
   }

   public static String member_04CB() {
      return Render$18;
   }

   static {
      if (member_04CB() == null) {
         Rusherhack$105("cdFVwc");
      }
   }
}
