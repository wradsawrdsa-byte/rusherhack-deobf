package org.rusherhack.core.event.type;

import org.rusherhack.core.event.stage.IStageable;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.setting.Setting;

public abstract class Event implements IStageable {
   private Stage member_0274;
   private static Setting[] C_045F;

   public void setStage(Stage var1) {
      Stage var9 = var1;
      Event var10 = this;
      Stage var8 = var9;
      var10.member_0274 = var8;
   }

   public Event(Stage var1) {
      Stage var9 = var1;
      Event var10 = this;
      super();
      Stage var8 = var9;
      var10.member_0274 = var8;
   }

   public Stage getPreferredStage() {
      return Stage.ON;
   }

   @Override
   public Stage getStage() {
      return this.member_0274;
   }

   public Event() {
      Stage var7 = Stage.ON;
      this.member_0274 = var7;
   }

   public static void member_0555(Setting[] var0) {
      C_045F = var0;
   }

   public static Setting[] Rusherhack$284() {
      return C_045F;
   }

   static {
      if (Rusherhack$284() == null) {
         member_0555(new Setting[2]);
      }
   }
}
