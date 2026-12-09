package org.rusherhack.client.impl.events.game;

import net.minecraft.class_2338;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3726;
import org.rusherhack.core.event.type.EventCancellable;

public final class EventCancellableImpl9 extends EventCancellable {
   private final class_2338 ʦ;
   private final class_2680 C_02A1;
   private class_265 Ņ;
   private final class_3726 ϖ;

   public class_2338 Р() {
      return this.ʦ;
   }

   public class_3726 Ļ() {
      return this.ϖ;
   }

   public EventCancellableImpl9(class_2338 var1, class_2680 var2, class_3726 var3, class_265 var4) {
      class_265 var13 = var4;
      EventCancellableImpl9 var14 = this;
      EventCancellableImpl19.j();
      super();
      var14.ʦ = var1;
      var14.C_02A1 = var2;
      var14.ϖ = var3;
      class_265 var12 = var13;
      var14.Ņ = var12;
   }

   public class_2680 EventCancellableImpl18() {
      return this.C_02A1;
   }

   public void à(class_265 var1) {
      class_265 var9 = var1;
      EventCancellableImpl9 var10 = this;
      class_265 var8 = var9;
      var10.Ņ = var8;
   }

   public class_265 C_044B() {
      return this.Ņ;
   }
}
