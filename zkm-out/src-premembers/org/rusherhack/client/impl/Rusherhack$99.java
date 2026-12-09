package org.rusherhack.client.impl;

import com.mojang.blaze3d.buffers.Std140Builder;
import java.lang.runtime.ObjectMethods;
import java.nio.ByteBuffer;
import net.minecraft.class_11280.class_11281;

public final class Rusherhack$99 implements class_11281 {
   private final float C_0106;
   private final float C_03EA;
   private final float GlobalsImpl8;
   private final float C_0544;
   private final float RotationManagerImpl;

   public Rusherhack$99(float var1, float var2, float var3, float var4, float var5) {
      float var6 = var5;
      Rusherhack$99 var7 = this;
      super();
      var7.C_0106 = var1;
      var7.GlobalsImpl8 = var2;
      var7.C_03EA = var3;
      var7.C_0544 = var4;
      var7.RotationManagerImpl = var6;
   }

   @Override
   public void method_71104(ByteBuffer var1) {
      ByteBuffer var2 = var1;
      Rusherhack$99 var3 = this;
      Std140Builder.intoBuffer(var2);
      Std140Builder.putFloat(var3.C_0106);
      Std140Builder.putVec2(var3.GlobalsImpl8, var3.C_03EA);
      Std140Builder.putVec2(var3.C_0544, var3.RotationManagerImpl);
   }

   public float C_0568() {
      return this.GlobalsImpl8;
   }

   public float d() {
      return this.C_03EA;
   }

   public float C_041F() {
      return this.C_0106;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof Rusherhack$99 && java.util.Objects.equals(this.C_0106, ((Rusherhack$99)var2).C_0106) && java.util.Objects.equals(this.GlobalsImpl8, ((Rusherhack$99)var2).GlobalsImpl8) && java.util.Objects.equals(this.C_03EA, ((Rusherhack$99)var2).C_03EA) && java.util.Objects.equals(this.C_0544, ((Rusherhack$99)var2).C_0544) && java.util.Objects.equals(this.RotationManagerImpl, ((Rusherhack$99)var2).RotationManagerImpl));
   }

   public float ColorSetting$3() {
      return this.C_0544;
   }

   public float C_01A3() {
      return this.RotationManagerImpl;
   }
}
