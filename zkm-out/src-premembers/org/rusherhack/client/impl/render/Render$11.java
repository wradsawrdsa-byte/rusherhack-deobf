package org.rusherhack.client.impl.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import java.lang.runtime.ObjectMethods;
import java.util.function.Consumer;
import net.minecraft.class_11231;
import net.minecraft.class_11244;
import net.minecraft.class_332;
import net.minecraft.class_4588;
import net.minecraft.class_8030;
import org.rusherhack.client.api.accessors.render.IMixinGuiGraphics;

public final class Render$11 implements class_11244 {
   private final class_8030 C_01E9;
   private final class_11231 C_00DA;
   private final RenderPipeline C_02A4;
   private final class_8030 Rusherhack$153;
   private final Consumer<class_4588> C_0373;

   public Render$11(RenderPipeline var1, class_11231 var2, class_332 var3, class_8030 var4, Consumer<class_4588> var5) {
      Consumer var6 = var5;
      Render$11 var7 = this;
      this(var1, var2, ((IMixinGuiGraphics)var3).getScissorStack().method_70863(), var4, var6);
   }

   public Render$11(RenderPipeline var1, class_11231 var2, class_8030 var3, class_8030 var4, Consumer<class_4588> var5) {
      Consumer var6 = var5;
      Render$11 var7 = this;
      super();
      var7.C_02A4 = var1;
      var7.C_00DA = var2;
      var7.Rusherhack$153 = var3;
      var7.C_01E9 = var4;
      var7.C_0373 = var6;
   }

   @Override
   public RenderPipeline comp_4055() {
      return this.C_02A4;
   }

   @Override
   public void method_70917(class_4588 var1) {
      class_4588 var2 = var1;
      Consumer.accept(var2);
   }

   @Override
   public class_8030 comp_4069() {
      return this.Rusherhack$153;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof Render$11 && java.util.Objects.equals(this.C_02A4, ((Render$11)var2).C_02A4) && java.util.Objects.equals(this.C_00DA, ((Render$11)var2).C_00DA) && java.util.Objects.equals(this.Rusherhack$153, ((Render$11)var2).Rusherhack$153) && java.util.Objects.equals(this.C_01E9, ((Render$11)var2).C_01E9) && java.util.Objects.equals(this.C_0373, ((Render$11)var2).C_0373));
   }

   @Override
   public class_8030 comp_4274() {
      return this.C_01E9;
   }

   public Consumer<class_4588> ShortListHudElementImpl5() {
      return this.C_0373;
   }

   @Override
   public class_11231 comp_4056() {
      return this.C_00DA;
   }
}
