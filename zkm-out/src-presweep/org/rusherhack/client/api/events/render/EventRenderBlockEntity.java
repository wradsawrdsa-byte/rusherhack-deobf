package org.rusherhack.client.api.events.render;

import net.minecraft.class_11659;
import net.minecraft.class_11954;
import net.minecraft.class_2586;
import net.minecraft.class_4587;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;

public final class EventRenderBlockEntity extends EventCancellable {
   private final boolean ü;
   private final float RusherhackImpl14;
   private class_11659 C_0167;
   private final int Rusherhack$97;
   private final class_11954 C_0454;
   private final class_4587 EventCancellableImpl19;
   private final class_2586 Ņ;

   public int getPackedLight() {
      return this.Rusherhack$97;
   }

   public boolean isWorldRender() {
      return this.ü;
   }

   @Override
   public Stage getStage() {
      return super.getStage();
   }

   public void setNodeCollector(class_11659 var1) {
      class_11659 var9 = var1;
      EventRenderBlockEntity var10 = this;
      class_11659 var8 = var9;
      var10.C_0167 = var8;
   }

   public class_11954 getRenderState() {
      return this.C_0454;
   }

   public class_2586 getBlockEntity() {
      return this.Ņ;
   }

   public class_11659 getNodeCollector() {
      return this.C_0167;
   }

   @Override
   public Stage getPreferredStage() {
      return Stage.PRE;
   }

   public class_4587 getPoseStack() {
      return this.EventCancellableImpl19;
   }

   public float getPartialTicks() {
      return this.RusherhackImpl14;
   }

   public EventRenderBlockEntity(class_2586 var1, class_11954 var2, float var3, class_4587 var4, class_11659 var5, int var6, boolean var7) {
      boolean var16 = var7;
      EventRenderBlockEntity var17 = this;
      EventRender.Module_F870FC();
      super();
      var17.Ņ = var1;
      var17.C_0454 = var2;
      var17.RusherhackImpl14 = var3;
      var17.EventCancellableImpl19 = var4;
      class_11659 var15 = var5;
      var17.C_0167 = var15;
      var17.Rusherhack$97 = var6;
      var17.ü = var16;
   }
}
