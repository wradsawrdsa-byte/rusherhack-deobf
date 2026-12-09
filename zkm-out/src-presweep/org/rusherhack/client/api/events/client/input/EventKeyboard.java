package org.rusherhack.client.api.events.client.input;

import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;

public final class EventKeyboard extends EventCancellable {
   private final int Ղ;
   private final int Ǒ;
   private final int Ȗ;
   private final int Σ;

   public int getKey() {
      return this.Σ;
   }

   @Override
   public Stage getStage() {
      return super.getStage();
   }

   public int getAction() {
      return this.Ǒ;
   }

   public EventKeyboard(int var1, int var2, int var3, int var4) {
      int var8 = var4;
      EventKeyboard var9 = this;
      EventMouse.Renderer3DImpl();
      super();
      var9.Σ = var1;
      var9.Ȗ = var2;
      var9.Ǒ = var3;
      var9.Ղ = var8;
   }

   public int getScanCode() {
      return this.Ȗ;
   }

   public int getModifiers() {
      return this.Ղ;
   }
}
