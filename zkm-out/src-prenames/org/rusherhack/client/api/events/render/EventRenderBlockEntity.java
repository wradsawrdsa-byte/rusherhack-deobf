package org.rusherhack.client.api.events.render;

import net.minecraft.class_11659;
import net.minecraft.class_11954;
import net.minecraft.class_2586;
import net.minecraft.class_4587;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;

public final class EventRenderBlockEntity extends EventCancellable {
   private final boolean ü;
   private final float ѯ;
   private class_11659 ŧ;
   private final int ɫ;
   private final class_11954 є;
   private final class_4587 ì;
   private final class_2586 Ņ;

   public int getPackedLight() {
      return this.ɫ;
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
      var10.ŧ = var8;
   }

   public class_11954 getRenderState() {
      return this.є;
   }

   public class_2586 getBlockEntity() {
      return this.Ņ;
   }

   public class_11659 getNodeCollector() {
      return this.ŧ;
   }

   @Override
   public Stage getPreferredStage() {
      return Stage.PRE;
   }

   public class_4587 getPoseStack() {
      return this.ì;
   }

   public float getPartialTicks() {
      return this.ѯ;
   }

   public EventRenderBlockEntity(class_2586 var1, class_11954 var2, float var3, class_4587 var4, class_11659 var5, int var6, boolean var7) {
      boolean var16 = var7;
      EventRenderBlockEntity var17 = this;
      EventRender.Ѿ();
      super();
      var17.Ņ = var1;
      var17.є = var2;
      var17.ѯ = var3;
      var17.ì = var4;
      class_11659 var15 = var5;
      var17.ŧ = var15;
      var17.ɫ = var6;
      var17.ü = var16;
   }
}
