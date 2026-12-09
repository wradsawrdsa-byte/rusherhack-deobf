package org.rusherhack.client.impl;

import net.minecraft.class_1011;

public final class Ɋ extends org.rusherhack.client.ț {
   public boolean Ǘ;
   public long ч;

   public Ɋ() {
      int var10001 = 3 ^ 3;
      super();
      long var7 = System.currentTimeMillis();
      this.ч = var7;
      boolean var10003 = true;
      int var9 = var10001;
      this.Ǘ = (var9 != 0);
   }

   @Override
   public void ƪ(class_1011 var1) {
      String var4 = ȩ.i();
      class_1011 var12 = var1;
      Ɋ var13 = this;
      if (var12 == null) {
         int var9 = 3 & 5;
         var13.Ǘ = (var9 != 0);
      } else {
         var13.ƪ(var12);
         long var10 = System.currentTimeMillis();
         var13.ч = var10;
      }
   }
}
