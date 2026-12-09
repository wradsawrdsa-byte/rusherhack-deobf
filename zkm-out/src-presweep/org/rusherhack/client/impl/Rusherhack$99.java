package org.rusherhack.client.impl;

import com.mojang.blaze3d.buffers.Std140Builder;
import java.lang.runtime.ObjectMethods;
import java.nio.ByteBuffer;
import net.minecraft.class_11280.class_11281;

public final class Rusherhack$99 implements class_11281 {
   private final float Ć;
   private final float Ϫ;
   private final float GlobalsImpl8;
   private final float Մ;
   private final float RotationManagerImpl;

   public Rusherhack$99(float var1, float var2, float var3, float var4, float var5) {
      float var6 = var5;
      Rusherhack$99 var7 = this;
      super();
      var7.Ć = var1;
      var7.GlobalsImpl8 = var2;
      var7.Ϫ = var3;
      var7.Մ = var4;
      var7.RotationManagerImpl = var6;
   }

   @Override
   public void method_71104(ByteBuffer var1) {
      ByteBuffer var2 = var1;
      Rusherhack$99 var3 = this;
      Std140Builder.intoBuffer(var2);
      Std140Builder.putFloat(var3.Ć);
      Std140Builder.putVec2(var3.GlobalsImpl8, var3.Ϫ);
      Std140Builder.putVec2(var3.Մ, var3.RotationManagerImpl);
   }

   public float ը() {
      return this.GlobalsImpl8;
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
      return var2 == this || (var2 instanceof Rusherhack$99 && java.util.Objects.equals(this.Ć, ((Rusherhack$99)var2).Ć) && java.util.Objects.equals(this.GlobalsImpl8, ((Rusherhack$99)var2).GlobalsImpl8) && java.util.Objects.equals(this.Ϫ, ((Rusherhack$99)var2).Ϫ) && java.util.Objects.equals(this.Մ, ((Rusherhack$99)var2).Մ) && java.util.Objects.equals(this.RotationManagerImpl, ((Rusherhack$99)var2).RotationManagerImpl));
   }

   public float ColorSetting$3() {
      return this.Մ;
   }

   public float ƣ() {
      return this.RotationManagerImpl;
   }
}
