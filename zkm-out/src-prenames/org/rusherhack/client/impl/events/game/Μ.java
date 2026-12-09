package org.rusherhack.client.impl.events.game;

import net.minecraft.class_2338;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3726;
import org.rusherhack.core.event.type.EventCancellable;

public final class μ extends EventCancellable {
   private final class_2338 ʦ;
   private final class_2680 ʡ;
   private class_265 Ņ;
   private final class_3726 ϖ;

   public class_2338 Р() {
      return this.ʦ;
   }

   public class_3726 Ļ() {
      return this.ϖ;
   }

   public μ(class_2338 var1, class_2680 var2, class_3726 var3, class_265 var4) {
      class_265 var13 = var4;
      μ var14 = this;
      ì.j();
      super();
      var14.ʦ = var1;
      var14.ʡ = var2;
      var14.ϖ = var3;
      class_265 var12 = var13;
      var14.Ņ = var12;
   }

   public class_2680 ϗ() {
      return this.ʡ;
   }

   public void à(class_265 var1) {
      class_265 var9 = var1;
      μ var10 = this;
      class_265 var8 = var9;
      var10.Ņ = var8;
   }

   public class_265 ы() {
      return this.Ņ;
   }
}
