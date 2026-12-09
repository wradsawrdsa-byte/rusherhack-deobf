package org.rusherhack.client.impl.events.game;

import net.minecraft.client.KeyMapping;

public final class D extends EventImpl8 {
   private boolean Module_F4C8D7;

   public D(KeyMapping var1, boolean var2) {
      boolean var11 = var2;
      D var12 = this;
      EventImpl8.member_02A4();
      this(var1);
      boolean var10 = var11;
      var12.Module_F4C8D7 = var10;
   }

   public boolean Module_BA5656() {
      return this.Module_F4C8D7;
   }

   public void member_013B(boolean var1) {
      boolean var9 = var1;
      D var10 = this;
      boolean var8 = var9;
      var10.Module_F4C8D7 = var8;
   }
}
