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

public final class Ȼ implements class_11244 {
   private final class_8030 ǩ;
   private final class_11231 Ú;
   private final RenderPipeline ʤ;
   private final class_8030 շ;
   private final Consumer<class_4588> ͳ;

   public Ȼ(RenderPipeline var1, class_11231 var2, class_332 var3, class_8030 var4, Consumer<class_4588> var5) {
      Consumer var6 = var5;
      Ȼ var7 = this;
      this(var1, var2, ((IMixinGuiGraphics)var3).getScissorStack().method_70863(), var4, var6);
   }

   public Ȼ(RenderPipeline var1, class_11231 var2, class_8030 var3, class_8030 var4, Consumer<class_4588> var5) {
      Consumer var6 = var5;
      Ȼ var7 = this;
      super();
      var7.ʤ = var1;
      var7.Ú = var2;
      var7.շ = var3;
      var7.ǩ = var4;
      var7.ͳ = var6;
   }

   @Override
   public RenderPipeline comp_4055() {
      return this.ʤ;
   }

   @Override
   public void method_70917(class_4588 var1) {
      class_4588 var2 = var1;
      Consumer.accept(var2);
   }

   @Override
   public class_8030 comp_4069() {
      return this.շ;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof Ȼ && java.util.Objects.equals(this.ʤ, ((Ȼ)var2).ʤ) && java.util.Objects.equals(this.Ú, ((Ȼ)var2).Ú) && java.util.Objects.equals(this.շ, ((Ȼ)var2).շ) && java.util.Objects.equals(this.ǩ, ((Ȼ)var2).ǩ) && java.util.Objects.equals(this.ͳ, ((Ȼ)var2).ͳ));
   }

   @Override
   public class_8030 comp_4274() {
      return this.ǩ;
   }

   public Consumer<class_4588> ƍ() {
      return this.ͳ;
   }

   @Override
   public class_11231 comp_4056() {
      return this.Ú;
   }
}
