package org.rusherhack.client.impl.render;

import com.mojang.blaze3d.buffers.Std140Builder;
import java.lang.runtime.ObjectMethods;
import java.nio.ByteBuffer;
import net.minecraft.client.renderer.DynamicUniformStorage.DynamicUniform;

public final class Render$2 implements class_11281 {
   private final float member_0546;
   private final float member_00DB;
   private final float member_0436;
   private final float member_03F7;

   public float C_0257() {
      return this.member_00DB;
   }

   public float member_04F3() {
      return this.member_0546;
   }

   public float GlobalsImpl13() {
      return this.member_03F7;
   }

   public Render$2(float var1, float var2, float var3, float var4) {
      float var5 = var4;
      Render$2 var6 = this;
      super();
      var6.member_0436 = var1;
      var6.member_0546 = var2;
      var6.member_00DB = var3;
      var6.member_03F7 = var5;
   }

   public float member_0436() {
      return this.member_0436;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof Render$2 && java.util.Objects.equals(this.member_0436, ((Render$2)var2).member_0436) && java.util.Objects.equals(this.member_0546, ((Render$2)var2).member_0546) && java.util.Objects.equals(this.member_00DB, ((Render$2)var2).member_00DB) && java.util.Objects.equals(this.member_03F7, ((Render$2)var2).member_03F7));
   }

   @Override
   public void write(ByteBuffer var1) {
      ByteBuffer var2 = var1;
      Render$2 var3 = this;
      Std140Builder.intoBuffer(var2);
      Std140Builder.putVec2(var3.member_0436, var3.member_0546);
      Std140Builder.putVec2(var3.member_00DB, var3.member_03F7);
   }
}
