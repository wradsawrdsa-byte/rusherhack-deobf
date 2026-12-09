package org.rusherhack.client.api.feature.command;

import org.rusherhack.client.api.Globals;
import org.rusherhack.core.command.AbstractCommand;

public abstract class Command extends AbstractCommand implements Globals {
   private static String Ҁ;

   public Command(String var1, String var2) {
      String var6 = var2;
      Command var7 = this;
      Ӌ();
      var7./* $VF: Unable to resugar constructor */<init>(var1, var6);
   }

   public static void ĕ(String var0) {
      Ҁ = var0;
   }

   public static String Ӌ() {
      return Ҁ;
   }

   static {
      if (Ӌ() == null) {
         ĕ("cdFVwc");
      }
   }
}
