package org.rusherhack.client.impl.events.game;

import net.minecraft.class_640;
import net.minecraft.class_742;
import net.minecraft.class_8685;
import org.rusherhack.core.event.type.Event;

public final class ʊ extends Event {
   private final class_640 ʌ;
   private class_8685 ҵ;
   private final class_742 ģ;
   private boolean Ժ;

   public ʊ(class_8685 var1, class_742 var2, class_640 var3) {
      class_640 var13 = var3;
      ʊ var14 = this;
      ϗ.ɝ();
      int var10008 = 3 & 4;
      super();
      boolean var10010 = true;
      int var11 = var10008;
      var14.Ժ = (var11 != 0);
      class_8685 var12 = var1;
      var14.ҵ = var12;
      var14.ģ = var2;
      var14.ʌ = var13;
   }

   public void Ǌ(class_8685 var1) {
      class_8685 var10 = var1;
      ʊ var11 = this;
      int var10001 = 3 & 5;
      class_8685 var8 = var10;
      var11.ҵ = var8;
      boolean var10003 = true;
      int var9 = var10001;
      var11.Ժ = (var9 != 0);
   }

   public boolean խ() {
      return this.Ժ;
   }

   public class_640 ʬ() {
      return this.ʌ;
   }

   public class_8685 Ѹ() {
      return this.ҵ;
   }

   public class_742 բ() {
      return this.ģ;
   }
}
