package org.rusherhack.client.impl;

import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.core.utils.Timer;

public enum ã {
   X,
   Y;

   private static ã[] ӂ() {
      int var10002 = 1;
      ã[] var10000 = new ã[2];
      var10002 = true;
      var10002 = 2 & 5;
      int var10004 = 1;
      var10000[var10002] = X;
      var10004 = 4 ^ 5;
      var10000[4 ^ 5] = Y;
      return var10000;
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String var10002 = ContextAction.$(")");
      int var10003 = 5 >> 3;
      int var10005 = 1;
      X = new ã();
      var10002 = Timer.$("a");
      var10005 = 5 >> 2;
      Y = new ã();
   }

   ã() {
      int var3 = var2;
      ã var4 = this;
      var4./* $VF: Unable to resugar constructor */<init>(var1, var3);
   }
}
