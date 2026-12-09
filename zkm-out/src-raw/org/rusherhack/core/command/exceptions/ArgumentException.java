package org.rusherhack.core.command.exceptions;

public class ArgumentException extends CommandException {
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

   public ArgumentException(String var1, Throwable var2) {
      Throwable var3 = var2;
      var2 = this;
      var2./* $VF: Unable to resugar constructor */<init>(var1, var3);
   }

   public ArgumentException(String var1) {
      String var2 = var1;
      ArgumentException var3 = this;
      var3./* $VF: Unable to resugar constructor */<init>(var2);
   }
}
