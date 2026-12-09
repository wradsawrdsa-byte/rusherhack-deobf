package org.rusherhack.client.api.events.internal;

import net.minecraft.class_2561;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.Event;

public final class EventCommand extends Event {
   private class_2561 Ֆ;
   private final String ά;

   @Nullable
   public class_2561 getOutputAsComponent() {
      return this.Ֆ;
   }

   public void setOutput(class_2561 var1) {
      class_2561 var9 = var1;
      EventCommand var10 = this;
      class_2561 var8 = var9;
      var10.Ֆ = var8;
   }

   @Override
   public Stage getStage() {
      return super.getStage();
   }

   public String getInput() {
      return this.ά;
   }

   @Deprecated
   @Nullable
   public String getOutput() {
      String[] var3 = EventRusherHack.Ѥ();
      return this.Ֆ == null ? null : class_2561.getString();
   }

   public EventCommand(String var1) {
      String var10 = var1;
      EventCommand var11 = this;
      EventRusherHack.Ѥ();
      super();
      Object var9 = null;
      var11.Ֆ = (class_2561)var9;
      var11.ά = var10;
   }
}
