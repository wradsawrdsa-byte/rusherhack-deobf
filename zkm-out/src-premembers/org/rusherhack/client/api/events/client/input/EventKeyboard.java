package org.rusherhack.client.api.events.client.input;

import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;

public final class EventKeyboard extends EventCancellable {
   private final int C_0542;
   private final int C_01D1;
   private final int C_0216;
   private final int C_03A3;

   public int getKey() {
      return this.C_03A3;
   }

   @Override
   public Stage getStage() {
      return super.getStage();
   }

   public int getAction() {
      return this.C_01D1;
   }

   public EventKeyboard(int var1, int var2, int var3, int var4) {
      int var8 = var4;
      EventKeyboard var9 = this;
      EventMouse.Renderer3DImpl();
      super();
      var9.C_03A3 = var1;
      var9.C_0216 = var2;
      var9.C_01D1 = var3;
      var9.C_0542 = var8;
   }

   public int getScanCode() {
      return this.C_0216;
   }

   public int getModifiers() {
      return this.C_0542;
   }
}
