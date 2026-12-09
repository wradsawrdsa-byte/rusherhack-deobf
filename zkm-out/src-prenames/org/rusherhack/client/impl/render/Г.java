package org.rusherhack.client.impl.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import java.lang.runtime.ObjectMethods;
import java.util.Iterator;
import java.util.List;
import net.minecraft.class_11231;
import net.minecraft.class_11244;
import net.minecraft.class_4588;
import net.minecraft.class_8030;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fc;

public final class Г implements class_11244 {
   private final class_8030 ơ;
   private final RenderPipeline Ў;
   private final class_8030 ҟ;
   private final class_11231 ɦ;
   private final int η;
   private final List<Ј> Β;
   private final Matrix3x2f Ǐ;
   private final int ұ;

   public int ȫ() {
      return this.ұ;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof Г && java.util.Objects.equals(this.Ў, ((Г)var2).Ў) && java.util.Objects.equals(this.ɦ, ((Г)var2).ɦ) && java.util.Objects.equals(this.ơ, ((Г)var2).ơ) && java.util.Objects.equals(this.ҟ, ((Г)var2).ҟ) && java.util.Objects.equals(this.Ǐ, ((Г)var2).Ǐ) && java.util.Objects.equals(this.ұ, ((Г)var2).ұ) && java.util.Objects.equals(this.η, ((Г)var2).η) && java.util.Objects.equals(this.Β, ((Г)var2).Β));
   }

   @Override
   public class_8030 comp_4274() {
      return this.ҟ;
   }

   @Override
   public class_8030 comp_4069() {
      return this.ơ;
   }

   public Г(RenderPipeline var1, class_11231 var2, class_8030 var3, class_8030 var4, Matrix3x2f var5, int var6, int var7, List<Ј> var8) {
      List var9 = var8;
      Г var10 = this;
      super();
      var10.Ў = var1;
      var10.ɦ = var2;
      var10.ơ = var3;
      var10.ҟ = var4;
      var10.Ǐ = var5;
      var10.ұ = var6;
      var10.η = var7;
      var10.Β = var9;
   }

   @Override
   public void method_70917(class_4588 var1) {
      Г var4 = this;
      Iterator var6 = List.iterator();

      while (Iterator.hasNext()) {
         Ј var5 = (Ј)Iterator.next();
         ȿ var26 = Ј.ҋ();
         Ј.Ϡ();
         float var7 = (float)(var26 + ȿ.Đ());
         Ј.Ȇ();
         float var8 = (float)(var26 + ȿ.ϛ());
         double var10008 = var7;
         float var9 = (float)(var26 + ȿ.Ǚ());
         double var10009 = var8;
         float var10 = (float)(var26 + ȿ.Å());
         float var11 = (ȿ.ԥ() + 0.5F) / var4.ұ;
         float var12 = (ȿ.Ӵ() + 0.5F) / var4.η;
         ȿ.ԥ();
         float var13 = (var26 + ȿ.ѥ() - 0.5F) / var4.ұ;
         ȿ.Ӵ();
         float var27 = (var26 + ȿ.û() - 0.5F) / var4.η;
         float var18 = var8;
         float var19 = var7;
         class_4588.method_70815((Matrix3x2fc)var4.Ǐ, var19, var18);
         class_4588.method_22913(var11, var12);
         class_4588.method_39415(Ј.Ɔ());
         float var20 = var10;
         float var21 = var7;
         class_4588.method_70815((Matrix3x2fc)var4.Ǐ, var21, var20);
         class_4588.method_22913(var11, var27);
         class_4588.method_39415(Ј.Ɔ());
         float var22 = var10;
         float var23 = var9;
         class_4588.method_70815((Matrix3x2fc)var4.Ǐ, var23, var22);
         class_4588.method_22913(var13, var27);
         class_4588.method_39415(Ј.Ɔ());
         float var24 = var8;
         float var25 = var9;
         class_4588.method_70815((Matrix3x2fc)var4.Ǐ, var25, var24);
         class_4588.method_22913(var13, var12);
         class_4588.method_39415(Ј.Ɔ());
      }
   }

   public Matrix3x2f Һ() {
      return this.Ǐ;
   }

   public int ʑ() {
      return this.η;
   }

   @Override
   public RenderPipeline comp_4055() {
      return this.Ў;
   }

   @Override
   public class_11231 comp_4056() {
      return this.ɦ;
   }

   public List<Ј> ɼ() {
      return this.Β;
   }
}
