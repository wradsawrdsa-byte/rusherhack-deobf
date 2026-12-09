package org.rusherhack.client.api.events.client.input;

import org.rusherhack.client.api.utils.InputUtils;
import org.rusherhack.core.event.stage.Stage;

public final class EventMouse$Key extends EventMouse {
   private final int ColorSetting$10;
   private final int member_03AD;
   private final int member_01E9;

   @Override
   public Stage getStage() {
      return super.getStage();
   }

   public int getAction() {
      return this.ColorSetting$10;
   }

   public int getButton() {
      return this.member_01E9;
   }

   public EventMouse$Key(int var1, int var2, int var3) {
      int var7 = var3;
      EventMouse$Key var8 = this;
      EventMouse.Renderer3DImpl();
      this(InputUtils.getMouseX(), InputUtils.getMouseY());
      var8.member_01E9 = var1;
      var8.ColorSetting$10 = var2;
      var8.member_03AD = var7;
   }

   public int getModifiers() {
      return this.member_03AD;
   }
}
