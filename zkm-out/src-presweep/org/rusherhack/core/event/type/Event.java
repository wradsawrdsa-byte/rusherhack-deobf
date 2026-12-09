package org.rusherhack.core.event.type;

import org.rusherhack.core.event.stage.IStageable;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.setting.Setting;

public abstract class Event implements IStageable {
   private Stage ɴ;
   private static Setting[] џ;

   public void setStage(Stage var1) {
      Stage var9 = var1;
      Event var10 = this;
      Stage var8 = var9;
      var10.ɴ = var8;
   }

   public Event(Stage var1) {
      Stage var9 = var1;
      Event var10 = this;
      super();
      Stage var8 = var9;
      var10.ɴ = var8;
   }

   public Stage getPreferredStage() {
      return Stage.ON;
   }

   @Override
   public Stage getStage() {
      return this.ɴ;
   }

   public Event() {
      Stage var7 = Stage.ON;
      this.ɴ = var7;
   }

   public static void Օ(Setting[] var0) {
      џ = var0;
   }

   public static Setting[] Rusherhack$284() {
      return џ;
   }

   static {
      if (Rusherhack$284() == null) {
         Օ(new Setting[2]);
      }
   }
}
