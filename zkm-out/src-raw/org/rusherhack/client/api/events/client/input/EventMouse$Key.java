package org.rusherhack.client.api.events.client.input;

import org.rusherhack.client.api.utils.InputUtils;
import org.rusherhack.core.event.stage.Stage;

public final class EventMouse$Key extends EventMouse {
   private final int ʱ;
   private final int έ;
   private final int ǩ;

   @Override
   public Stage getStage() {
      return super.getStage();
   }

   public int getAction() {
      return this.ʱ;
   }

   public int getButton() {
      return this.ǩ;
   }

   public EventMouse$Key(int var1, int var2, int var3) {
      int var7 = var3;
      EventMouse$Key var8 = this;
      EventMouse.ϋ();
      var8./* $VF: Unable to resugar constructor */<init>(InputUtils.getMouseX(), InputUtils.getMouseY());
      var8.ǩ = var1;
      var8.ʱ = var2;
      var8.έ = var7;
   }

   public int getModifiers() {
      return this.έ;
   }
}
