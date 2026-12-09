package org.rusherhack.client.api.events.render;

import net.minecraft.class_11659;
import net.minecraft.class_1297;
import net.minecraft.class_2561;
import net.minecraft.class_4587;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;

public final class EventRenderEntity$Nametag extends EventCancellable {
   private class_2561 Ŗ;
   private final class_11659 t;
   private final int Ҝ;
   private final class_1297 ƥ;
   private final class_4587 і;

   public class_2561 getDisplayName() {
      return this.Ŗ;
   }

   public EventRenderEntity$Nametag(class_1297 var1, class_2561 var2, class_4587 var3, class_11659 var4, int var5) {
      int var13 = var5;
      EventRenderEntity$Nametag var14 = this;
      super();
      var14.ƥ = var1;
      class_2561 var12 = var2;
      var14.Ŗ = var12;
      var14.і = var3;
      var14.t = var4;
      var14.Ҝ = var13;
   }

   public class_11659 getNodeCollector() {
      return this.t;
   }

   public void setDisplayName(class_2561 var1) {
      class_2561 var9 = var1;
      EventRenderEntity$Nametag var10 = this;
      class_2561 var8 = var9;
      var10.Ŗ = var8;
   }

   public class_4587 getMatrixStack() {
      return this.і;
   }

   public class_1297 getEntity() {
      return this.ƥ;
   }

   public int getPackedLight() {
      return this.Ҝ;
   }

   @Override
   public Stage getPreferredStage() {
      return Stage.PRE;
   }

   @Override
   public Stage getStage() {
      return super.getStage();
   }
}
