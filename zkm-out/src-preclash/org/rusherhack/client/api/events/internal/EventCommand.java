package org.rusherhack.client.api.events.internal;

import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.Event;

public final class EventCommand extends Event {
   private Component Rusherhack$138;
   private final String ShortListHudElementImpl2;

   @Nullable
   public Component getOutputAsComponent() {
      return this.Rusherhack$138;
   }

   public void setOutput(Component var1) {
      Component var9 = var1;
      EventCommand var10 = this;
      Component var8 = var9;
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
      String[] var3 = EventRusherHack.member_0464();
      return this.Rusherhack$138 == null ? null : Component.getString();
   }

   public EventCommand(String var1) {
      String var10 = var1;
      EventCommand var11 = this;
      EventRusherHack.member_0464();
      super();
      Object var9 = null;
      var11.Rusherhack$138 = (Component)var9;
      var11.ShortListHudElementImpl2 = var10;
   }
}
