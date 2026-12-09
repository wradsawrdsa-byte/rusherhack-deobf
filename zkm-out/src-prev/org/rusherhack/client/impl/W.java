package org.rusherhack.client.impl;

import java.lang.runtime.ObjectMethods;
import net.minecraft.class_10017;
import net.minecraft.class_11256;
import net.minecraft.class_8030;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class w implements class_11256 {
   private final Quaternionf ҟ;
   private final class_8030 º;
   private final int Ơ;
   private final Vector3f ρ;
   private final int Ӌ;
   private final class_10017 Ų;
   private final int Ƅ;
   private final float ɍ;
   private final Quaternionf γ;
   private final class_8030 Ʒ;
   private final int ʜ;

   public Quaternionf ҍ() {
      return this.ҟ;
   }

   public Vector3f ă() {
      return this.ρ;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return ObjectMethods.bootstrap<"equals",w,"Ų;ρ;γ;ҟ;Ƅ;ʜ;Ơ;Ӌ;ɍ;Ʒ;º",w::Ų,w::ρ,w::γ,w::ҟ,w::Ƅ,w::ʜ,w::Ơ,w::Ӌ,w::ɍ,w::Ʒ,w::º>(var1, var2);
   }

   @Override
   public class_8030 comp_4274() {
      return this.º;
   }

   @Override
   public int comp_4125() {
      return this.Ӌ;
   }

   public w(class_10017 var1, Vector3f var2, Quaternionf var3, Quaternionf var4, int var5, int var6, int var7, int var8, float var9, class_8030 var10) {
      class_8030 var11 = var10;
      w var12 = this;
      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var11, class_11256.method_71535(var5, var6, var7, var8, var11));
   }

   public Quaternionf Ӊ() {
      return this.γ;
   }

   @Override
   public int comp_4123() {
      return this.ʜ;
   }

   public w(
      class_10017 var1,
      Vector3f var2,
      Quaternionf var3,
      Quaternionf var4,
      int var5,
      int var6,
      int var7,
      int var8,
      float var9,
      class_8030 var10,
      class_8030 var11
   ) {
      class_8030 var12 = var11;
      w var13 = this;
      super();
      var13.Ų = var1;
      var13.ρ = var2;
      var13.γ = var3;
      var13.ҟ = var4;
      var13.Ƅ = var5;
      var13.ʜ = var6;
      var13.Ơ = var7;
      var13.Ӌ = var8;
      var13.ɍ = var9;
      var13.Ʒ = var10;
      var13.º = var12;
   }

   @Override
   public int comp_4124() {
      return this.Ơ;
   }

   @Override
   public int comp_4122() {
      return this.Ƅ;
   }

   public class_10017 ǜ() {
      return this.Ų;
   }

   @Override
   public float comp_4133() {
      return this.ɍ;
   }

   @Override
   public class_8030 comp_4128() {
      return this.Ʒ;
   }
}
