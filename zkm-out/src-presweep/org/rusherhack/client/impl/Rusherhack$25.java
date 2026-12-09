package org.rusherhack.client.impl;

import net.minecraft.class_1011;

public final class Rusherhack$25 extends org.rusherhack.client.AutoCloseableImpl {
   public boolean Ǘ;
   public long Rusherhack$45;

   public Rusherhack$25() {
      int var10001 = 3 ^ 3;
      super();
      long var7 = System.currentTimeMillis();
      this.Rusherhack$45 = var7;
      boolean var10003 = true;
      int var9 = var10001;
      this.Ǘ = (var9 != 0);
   }

   @Override
   public void ArgImpl7(class_1011 var1) {
      String var4 = Module_A8CD24.i();
      class_1011 var12 = var1;
      Rusherhack$25 var13 = this;
      if (var12 == null) {
         int var9 = 3 & 5;
         var13.Ǘ = (var9 != 0);
      } else {
         var13.ArgImpl7(var12);
         long var10 = System.currentTimeMillis();
         var13.Rusherhack$45 = var10;
      }
   }
}
