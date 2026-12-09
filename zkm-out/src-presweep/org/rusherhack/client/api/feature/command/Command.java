package org.rusherhack.client.api.feature.command;

import org.rusherhack.client.api.Globals;
import org.rusherhack.core.command.AbstractCommand;

public abstract class Command extends AbstractCommand implements Globals {
   private static String Render$18;

   public Command(String var1, String var2) {
      String var6 = var2;
      Command var7 = this;
      Ӌ();
      this(var1, var6);
   }

   public static void Rusherhack$105(String var0) {
      Render$18 = var0;
   }

   public static String Ӌ() {
      return Render$18;
   }

   static {
      if (Ӌ() == null) {
         Rusherhack$105("cdFVwc");
      }
   }
}
