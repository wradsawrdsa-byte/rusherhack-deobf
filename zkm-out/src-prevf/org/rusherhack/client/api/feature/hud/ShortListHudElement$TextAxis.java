package org.rusherhack.client.api.feature.hud;

import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.utils.InputBuilder;

public enum ShortListHudElement$TextAxis {
   X,
   Y;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String var10002 = RenderContext.$("R");
      int var10003 = 3 >> 2;
      int var10005 = 1;
      X = new ShortListHudElement$TextAxis();
      var10002 = InputBuilder.$("p");
      var10005 = 3 >> 1;
      Y = new ShortListHudElement$TextAxis();
   }

   ShortListHudElement$TextAxis() {
      int var3 = var2;
      ShortListHudElement$TextAxis var4 = this;
      this(var1, var3);
   }

   private static ShortListHudElement$TextAxis[] Rusherhack$99() {
      int var10002 = 1;
      ShortListHudElement$TextAxis[] var10000 = new ShortListHudElement$TextAxis[2];
      var10002 = true;
      var10002 = 3 ^ 3;
      int var10004 = 1;
      var10000[var10002] = X;
      var10004 = 3 >> 1;
      var10000[3 >> 1] = Y;
      return var10000;
   }
}
