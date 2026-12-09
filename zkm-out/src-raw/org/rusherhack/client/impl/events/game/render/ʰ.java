package org.rusherhack.client.impl.events.game.render;

import net.minecraft.class_1799;
import net.minecraft.class_332;
import org.rusherhack.core.event.type.Event;

public final class ʰ extends Event {
   private final int ŉ;
   private final int Ҕ;
   private final class_332 Ɋ;
   private final class_1799 ѧ;
   private final float Ɲ;

   public int ń() {
      return this.ŉ;
   }

   public class_332 Ƈ() {
      return this.Ɋ;
   }

   public float Ă() {
      return this.Ɲ;
   }

   public int є() {
      return this.Ҕ;
   }

   public ʰ(class_332 var1, int var2, int var3, float var4, class_1799 var5) {
      class_1799 var6 = var5;
      ʰ var7 = this;
      var7./* $VF: Unable to resugar constructor */<init>();
      var7.Ɋ = var1;
      var7.ŉ = var2;
      var7.Ҕ = var3;
      var7.Ɲ = var4;
      var7.ѧ = var6;
   }

   public class_1799 ʜ() {
      return this.ѧ;
   }
}
