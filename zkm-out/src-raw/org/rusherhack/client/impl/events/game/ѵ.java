package org.rusherhack.client.impl.events.game;

import java.util.List;
import net.minecraft.class_1799;
import net.minecraft.class_2561;
import org.rusherhack.core.event.type.Event;

public final class ѵ extends Event {
   private final List<class_2561> И;
   private final class_1799 Ļ;

   public class_1799 ģ() {
      return this.Ļ;
   }

   public List<class_2561> ǯ() {
      return this.И;
   }

   public ѵ(class_1799 var1, List<class_2561> var2) {
      List var6 = var2;
      ѵ var7 = this;
      ѡ.Ï();
      var7./* $VF: Unable to resugar constructor */<init>();
      var7.Ļ = var1;
      var7.И = var6;
   }
}
