package org.rusherhack.client.api.events.internal;

import net.minecraft.class_2561;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.Event;

public final class EventCommand extends Event {
   private class_2561 Rusherhack$138;
   private final String ShortListHudElementImpl2;

   @Nullable
   public class_2561 getOutputAsComponent() {
      return this.Rusherhack$138;
   }

   public void setOutput(class_2561 var1) {
      class_2561 var9 = var1;
      EventCommand var10 = this;
      class_2561 var8 = var9;
      var10.Rusherhack$138 = var8;
   }

   @Override
   public Stage getStage() {
      return super.getStage();
   }

   public String getInput() {
      return this.ShortListHudElementImpl2;
   }

   @Deprecated
   @Nullable
   public String getOutput() {
      String[] var3 = EventRusherHack.Ѥ();
      return this.Rusherhack$138 == null ? null : class_2561.getString();
   }

   public EventCommand(String var1) {
      String var10 = var1;
      EventCommand var11 = this;
      EventRusherHack.Ѥ();
      super();
      Object var9 = null;
      var11.Rusherhack$138 = (class_2561)var9;
      var11.ShortListHudElementImpl2 = var10;
   }
}
