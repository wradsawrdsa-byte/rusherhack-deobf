package org.rusherhack.client.impl;

import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.core.utils.Timer;

public enum C_00E3 {
   X,
   Y;

   private static C_00E3[] ӂ() {
      int var10002 = 1;
      C_00E3[] var10000 = new C_00E3[2];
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
      X = new C_00E3();
      var10002 = Timer.$("a");
      var10005 = 5 >> 2;
      Y = new C_00E3();
   }

   C_00E3() {
      int var3 = var2;
      C_00E3 var4 = this;
      this(var1, var3);
   }
}
