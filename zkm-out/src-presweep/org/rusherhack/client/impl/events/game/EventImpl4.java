package org.rusherhack.client.impl.events.game;

import net.minecraft.class_640;
import net.minecraft.class_742;
import net.minecraft.class_8685;
import org.rusherhack.core.event.type.Event;

public final class EventImpl4 extends Event {
   private final class_640 GoalBlock;
   private class_8685 Module_249EE9;
   private final class_742 ģ;
   private boolean Ժ;

   public EventImpl4(class_8685 var1, class_742 var2, class_640 var3) {
      class_640 var13 = var3;
      EventImpl4 var14 = this;
      EventCancellableImpl18.ModuleCommand$4();
      int var10008 = 3 & 4;
      super();
      boolean var10010 = true;
      int var11 = var10008;
      var14.Ժ = (var11 != 0);
      class_8685 var12 = var1;
      var14.Module_249EE9 = var12;
      var14.ģ = var2;
      var14.GoalBlock = var13;
   }

   public void Ǌ(class_8685 var1) {
      class_8685 var10 = var1;
      EventImpl4 var11 = this;
      int var10001 = 3 & 5;
      class_8685 var8 = var10;
      var11.Module_249EE9 = var8;
      boolean var10003 = true;
      int var9 = var10001;
      var11.Ժ = (var9 != 0);
   }

   public boolean Render$17() {
      return this.Ժ;
   }

   public class_640 Module_1ECB3E() {
      return this.GoalBlock;
   }

   public class_8685 C_0478() {
      return this.Module_249EE9;
   }

   public class_742 Rusherhack$96() {
      return this.ģ;
   }
}
