package org.rusherhack.client.impl;

import com.mojang.blaze3d.buffers.Std140Builder;
import java.lang.runtime.ObjectMethods;
import java.nio.ByteBuffer;
import net.minecraft.class_11280.class_11281;

public final class ɨ implements class_11281 {
   private final float Ć;
   private final float Ϫ;
   private final float ē;
   private final float Մ;
   private final float Ŕ;

   public ɨ(float var1, float var2, float var3, float var4, float var5) {
      float var6 = var5;
      ɨ var7 = this;
      super();
      var7.Ć = var1;
      var7.ē = var2;
      var7.Ϫ = var3;
      var7.Մ = var4;
      var7.Ŕ = var6;
   }

   @Override
   public void method_71104(ByteBuffer var1) {
      ByteBuffer var2 = var1;
      ɨ var3 = this;
      Std140Builder.intoBuffer(var2);
      Std140Builder.putFloat(var3.Ć);
      Std140Builder.putVec2(var3.ē, var3.Ϫ);
      Std140Builder.putVec2(var3.Մ, var3.Ŕ);
   }

   public float ը() {
      return this.ē;
   }

   public float d() {
      return this.Ϫ;
   }

   public float П() {
      return this.Ć;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof ɨ && java.util.Objects.equals(this.Ć, ((ɨ)var2).Ć) && java.util.Objects.equals(this.ē, ((ɨ)var2).ē) && java.util.Objects.equals(this.Ϫ, ((ɨ)var2).Ϫ) && java.util.Objects.equals(this.Մ, ((ɨ)var2).Մ) && java.util.Objects.equals(this.Ŕ, ((ɨ)var2).Ŕ));
   }

   public float ň() {
      return this.Մ;
   }

   public float ƣ() {
      return this.Ŕ;
   }
}
