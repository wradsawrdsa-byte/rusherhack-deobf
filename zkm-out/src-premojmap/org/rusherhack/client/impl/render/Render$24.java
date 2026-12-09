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

public final class Render$24 implements class_11244 {
   private final class_8030 field_01A1;
   private final RenderPipeline EventCancellableImpl14;
   private final class_8030 Module_53B461;
   private final class_11231 member_0266;
   private final int RusherhackImpl53;
   private final List<Render$3> member_0392;
   private final Matrix3x2f member_01CF;
   private final int TextHudElementImpl13;

   public int member_022B() {
      return this.TextHudElementImpl13;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof Render$24 && java.util.Objects.equals(this.EventCancellableImpl14, ((Render$24)var2).EventCancellableImpl14) && java.util.Objects.equals(this.member_0266, ((Render$24)var2).member_0266) && java.util.Objects.equals(this.field_01A1, ((Render$24)var2).field_01A1) && java.util.Objects.equals(this.Module_53B461, ((Render$24)var2).Module_53B461) && java.util.Objects.equals(this.member_01CF, ((Render$24)var2).member_01CF) && java.util.Objects.equals(this.TextHudElementImpl13, ((Render$24)var2).TextHudElementImpl13) && java.util.Objects.equals(this.RusherhackImpl53, ((Render$24)var2).RusherhackImpl53) && java.util.Objects.equals(this.member_0392, ((Render$24)var2).member_0392));
   }

   @Override
   public class_8030 comp_4274() {
      return this.Module_53B461;
   }

   @Override
   public class_8030 comp_4069() {
      return this.field_01A1;
   }

   public Render$24(RenderPipeline var1, class_11231 var2, class_8030 var3, class_8030 var4, Matrix3x2f var5, int var6, int var7, List<Render$3> var8) {
      List var9 = var8;
      Render$24 var10 = this;
      super();
      var10.EventCancellableImpl14 = var1;
      var10.member_0266 = var2;
      var10.field_01A1 = var3;
      var10.Module_53B461 = var4;
      var10.member_01CF = var5;
      var10.TextHudElementImpl13 = var6;
      var10.RusherhackImpl53 = var7;
      var10.member_0392 = var9;
   }

   @Override
   public void method_70917(class_4588 var1) {
      Render$24 var4 = this;
      Iterator var6 = List.iterator();

      while (Iterator.hasNext()) {
         Render$3 var5 = (Render$3)Iterator.next();
         Render$29 var26 = Render$3.PopupWindow$5();
         Render$3.member_03E0();
         float var7 = (float)(var26 + Render$29.member_0110());
         Render$3.member_0206();
         float var8 = (float)(var26 + Render$29.member_03DB());
         double var10008 = var7;
         float var9 = (float)(var26 + Render$29.member_01D9());
         double var10009 = var8;
         float var10 = (float)(var26 + Render$29.member_00C5());
         float var11 = (Render$29.Module_7BB173() + 0.5F) / var4.TextHudElementImpl13;
         float var12 = (Render$29.member_04F4() + 0.5F) / var4.RusherhackImpl53;
         Render$29.Module_7BB173();
         float var13 = (var26 + Render$29.ArgImpl11() - 0.5F) / var4.TextHudElementImpl13;
         Render$29.member_04F4();
         float var27 = (var26 + Render$29.ConfigManagerImpl() - 0.5F) / var4.RusherhackImpl53;
         float var18 = var8;
         float var19 = var7;
         class_4588.method_70815((Matrix3x2fc)var4.member_01CF, var19, var18);
         class_4588.method_22913(var11, var12);
         class_4588.method_39415(Render$3.EventCancellableImpl16());
         float var20 = var10;
         float var21 = var7;
         class_4588.method_70815((Matrix3x2fc)var4.member_01CF, var21, var20);
         class_4588.method_22913(var11, var27);
         class_4588.method_39415(Render$3.EventCancellableImpl16());
         float var22 = var10;
         float var23 = var9;
         class_4588.method_70815((Matrix3x2fc)var4.member_01CF, var23, var22);
         class_4588.method_22913(var13, var27);
         class_4588.method_39415(Render$3.EventCancellableImpl16());
         float var24 = var8;
         float var25 = var9;
         class_4588.method_70815((Matrix3x2fc)var4.member_01CF, var25, var24);
         class_4588.method_22913(var13, var12);
         class_4588.method_39415(Render$3.EventCancellableImpl16());
      }
   }

   public Matrix3x2f Rusherhack$70() {
      return this.member_01CF;
   }

   public int method_0291() {
      return this.RusherhackImpl53;
   }

   @Override
   public RenderPipeline comp_4055() {
      return this.EventCancellableImpl14;
   }

   @Override
   public class_11231 comp_4056() {
      return this.member_0266;
   }

   public List<Render$3> RenderImpl2() {
      return this.member_0392;
   }
}
