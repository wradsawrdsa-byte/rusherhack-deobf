package org.rusherhack.client.impl.events.game;

import net.minecraft.class_2338;
import net.minecraft.class_2350;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.Setting;

public abstract class ì extends EventCancellable {
   @Nullable
   private final class_2350 ǎ;
   private final class_2338 Ƙ;
   private static Setting[] ǫ;

   public class_2350 Ȕ() {
      return this.ǎ;
   }

   public class_2338 ͳ() {
      return this.Ƙ;
   }

   public ì(class_2338 var1, class_2350 var2) {
      class_2350 var3 = var2;
      ì var4 = this;
      var4./* $VF: Unable to resugar constructor */<init>();
      var4.Ƙ = var1;
      var4.ǎ = var3;
   }

   public static void ɢ(Setting[] var0) {
      ǫ = var0;
   }

   public static Setting[] j() {
      return ǫ;
   }

   static {
      if (j() != null) {
         ɢ(new Setting[1]);
      }
   }
}
