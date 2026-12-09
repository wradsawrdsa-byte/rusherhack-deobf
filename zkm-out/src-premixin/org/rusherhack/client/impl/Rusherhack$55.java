package org.rusherhack.client.impl;

import net.minecraft.resources.Identifier;
import net.minecraft.core.ClientAsset.class_12081;

public final class Rusherhack$55 implements class_12081 {
   public Rusherhack$55(method_00C1 var1, Identifier var2) {
      Identifier var3 = var2;
      Rusherhack$55 var4 = this;
      var4.member_0417 = var3;
      super();
   }

   @Override
   public Identifier id() {
      return this.member_0417;
   }

   @Override
   public Identifier texturePath() {
      return this.member_0417;
   }
}
