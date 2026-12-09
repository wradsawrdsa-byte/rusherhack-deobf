package org.rusherhack.client.impl;

import com.mojang.blaze3d.platform.NativeImage;

public final class Rusherhack$25 extends org.rusherhack.client.AutoCloseableImpl {
   public boolean member_01D7;
   public long Rusherhack$45;

   public Rusherhack$25() {
      int var10001 = 3 ^ 3;
      super();
      long var7 = System.currentTimeMillis();
      this.Rusherhack$45 = var7;
      boolean var10003 = true;
      int var9 = var10001;
      this.member_01D7 = (var9 != 0);
   }

   @Override
   public void ArgImpl7(NativeImage var1) {
      String var4 = Module_A8CD24.i();
      NativeImage var12 = var1;
      Rusherhack$25 var13 = this;
      if (var12 == null) {
         int var9 = 3 & 5;
         var13.member_01D7 = (var9 != 0);
      } else {
         var13.ArgImpl7(var12);
         long var10 = System.currentTimeMillis();
         var13.Rusherhack$45 = var10;
      }
   }
}
