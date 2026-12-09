package org.rusherhack.client.impl.render;

import com.mojang.blaze3d.buffers.Std140Builder;
import java.lang.runtime.ObjectMethods;
import java.nio.ByteBuffer;
import net.minecraft.class_11280.class_11281;

public final class ş implements class_11281 {
   private final float Ն;
   private final float Û;
   private final float ж;
   private final float Ϸ;

   public float ɗ() {
      return this.Û;
   }

   public float ӳ() {
      return this.Ն;
   }

   public float Į() {
      return this.Ϸ;
   }

   public ş(float var1, float var2, float var3, float var4) {
      float var5 = var4;
      ş var6 = this;
      super();
      var6.ж = var1;
      var6.Ն = var2;
      var6.Û = var3;
      var6.Ϸ = var5;
   }

   public float ж() {
      return this.ж;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return ObjectMethods.bootstrap<"equals",ş,"ж;Ն;Û;Ϸ",ş::ж,ş::Ն,ş::Û,ş::Ϸ>(var1, var2);
   }

   @Override
   public void method_71104(ByteBuffer var1) {
      ByteBuffer var2 = var1;
      ş var3 = this;
      Std140Builder.intoBuffer(var2);
      Std140Builder.putVec2(var3.ж, var3.Ն);
      Std140Builder.putVec2(var3.Û, var3.Ϸ);
   }
}
