package org.rusherhack.client.impl.events.game.render;

import net.minecraft.class_1799;
import net.minecraft.class_332;
import org.rusherhack.core.event.type.Event;

public final class Event$2 extends Event {
   private final int Rusherhack$156;
   private final int field_0494;
   private final class_332 field_024A;
   private final class_1799 Rusherhack$117;
   private final float field_019D;

   public int RusherhackImpl54() {
      return this.Rusherhack$156;
   }

   public class_332 Rusherhack$146() {
      return this.field_024A;
   }

   public float member_0102() {
      return this.field_019D;
   }

   public int C_0454() {
      return this.field_0494;
   }

   public Event$2(class_332 var1, int var2, int var3, float var4, class_1799 var5) {
      class_1799 var6 = var5;
      Event$2 var7 = this;
      super();
      var7.field_024A = var1;
      var7.Rusherhack$156 = var2;
      var7.field_0494 = var3;
      var7.field_019D = var4;
      var7.Rusherhack$117 = var6;
   }

   public class_1799 Module_E42AA4() {
      return this.Rusherhack$117;
   }
}
