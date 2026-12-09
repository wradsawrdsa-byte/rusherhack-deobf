package org.rusherhack.client.impl.render;

import com.mojang.blaze3d.buffers.Std140Builder;
import java.lang.runtime.ObjectMethods;
import java.nio.ByteBuffer;
import net.minecraft.class_11280.class_11281;

public final class Render$2 implements class_11281 {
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

   public float GlobalsImpl13() {
      return this.Ϸ;
   }

   public Render$2(float var1, float var2, float var3, float var4) {
      float var5 = var4;
      Render$2 var6 = this;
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
      return var2 == this || (var2 instanceof Render$2 && java.util.Objects.equals(this.ж, ((Render$2)var2).ж) && java.util.Objects.equals(this.Ն, ((Render$2)var2).Ն) && java.util.Objects.equals(this.Û, ((Render$2)var2).Û) && java.util.Objects.equals(this.Ϸ, ((Render$2)var2).Ϸ));
   }

   @Override
   public void method_71104(ByteBuffer var1) {
      ByteBuffer var2 = var1;
      Render$2 var3 = this;
      Std140Builder.intoBuffer(var2);
      Std140Builder.putVec2(var3.ж, var3.Ն);
      Std140Builder.putVec2(var3.Û, var3.Ϸ);
   }
}
