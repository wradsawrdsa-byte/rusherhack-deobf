package org.rusherhack.client.impl.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import java.lang.runtime.ObjectMethods;
import java.util.function.Consumer;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.gui.render.state.GuiElementRenderState;
import net.minecraft.client.gui.GuiGraphics;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import org.rusherhack.client.api.accessors.render.IMixinGuiGraphics;

public final class Render$11 implements GuiElementRenderState {
   private final ScreenRectangle member_01E9;
   private final TextureSetup field_00DA;
   private final RenderPipeline member_02A4;
   private final ScreenRectangle Rusherhack$153;
   private final Consumer<VertexConsumer> member_0373;

   public Render$11(RenderPipeline var1, TextureSetup var2, GuiGraphics var3, ScreenRectangle var4, Consumer<VertexConsumer> var5) {
      Consumer var6 = var5;
      Render$11 var7 = this;
      this(var1, var2, ((IMixinGuiGraphics)var3).getScissorStack().peek(), var4, var6);
   }

   public Render$11(RenderPipeline var1, TextureSetup var2, ScreenRectangle var3, ScreenRectangle var4, Consumer<VertexConsumer> var5) {
      Consumer var6 = var5;
      Render$11 var7 = this;
      super();
      var7.member_02A4 = var1;
      var7.field_00DA = var2;
      var7.Rusherhack$153 = var3;
      var7.member_01E9 = var4;
      var7.member_0373 = var6;
   }

   @Override
   public RenderPipeline pipeline() {
      return this.member_02A4;
   }

   @Override
   public void buildVertices(VertexConsumer var1) {
      VertexConsumer var2 = var1;
      Consumer.accept(var2);
   }

   @Override
   public ScreenRectangle scissorArea() {
      return this.Rusherhack$153;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof Render$11 && java.util.Objects.equals(this.member_02A4, ((Render$11)var2).member_02A4) && java.util.Objects.equals(this.field_00DA, ((Render$11)var2).field_00DA) && java.util.Objects.equals(this.Rusherhack$153, ((Render$11)var2).Rusherhack$153) && java.util.Objects.equals(this.member_01E9, ((Render$11)var2).member_01E9) && java.util.Objects.equals(this.member_0373, ((Render$11)var2).member_0373));
   }

   @Override
   public ScreenRectangle bounds() {
      return this.member_01E9;
   }

   public Consumer<VertexConsumer> ShortListHudElementImpl5() {
      return this.member_0373;
   }

   @Override
   public TextureSetup textureSetup() {
      return this.field_00DA;
   }
}
