package org.rusherhack.client.impl.events.game;

import net.minecraft.class_2338;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3726;
import org.rusherhack.core.event.type.EventCancellable;

public final class EventCancellableImpl9 extends EventCancellable {
   private final class_2338 member_02A6;
   private final class_2680 C_02A1;
   private class_265 member_0145;
   private final class_3726 member_03D6;

   public class_2338 member_0420() {
      return this.member_02A6;
   }

   public class_3726 member_013B() {
      return this.member_03D6;
   }

   public EventCancellableImpl9(class_2338 var1, class_2680 var2, class_3726 var3, class_265 var4) {
      class_265 var13 = var4;
      EventCancellableImpl9 var14 = this;
      EventCancellableImpl19.j();
      super();
      var14.member_02A6 = var1;
      var14.C_02A1 = var2;
      var14.member_03D6 = var3;
      class_265 var12 = var13;
      var14.member_0145 = var12;
   }

   public class_2680 EventCancellableImpl18() {
      return this.C_02A1;
   }

   public void member_00E0(class_265 var1) {
      class_265 var9 = var1;
      EventCancellableImpl9 var10 = this;
      class_265 var8 = var9;
      var10.member_0145 = var8;
   }

   public class_265 C_044B() {
      return this.member_0145;
   }
}
