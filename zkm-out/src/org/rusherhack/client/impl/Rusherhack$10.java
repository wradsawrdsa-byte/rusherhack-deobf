package org.rusherhack.client.impl;

import java.lang.runtime.ObjectMethods;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;

public final class Rusherhack$10 {
   public final float FileOutput$2;
   public final EndCrystal GlobalsImpl;

   public EndCrystal C_025F() {
      return this.GlobalsImpl;
   }

   public float member_01B7() {
      return this.FileOutput$2;
   }

   public Rusherhack$10(EndCrystal var1, float var2) {
      float var3 = var2;
      Rusherhack$10 var4 = this;
      super();
      var4.GlobalsImpl = var1;
      var4.FileOutput$2 = var3;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof Rusherhack$10 && java.util.Objects.equals(this.GlobalsImpl, ((Rusherhack$10)var2).GlobalsImpl) && java.util.Objects.equals(this.FileOutput$2, ((Rusherhack$10)var2).FileOutput$2));
   }
}
