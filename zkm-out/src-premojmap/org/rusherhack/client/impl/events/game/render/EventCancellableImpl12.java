package org.rusherhack.client.impl.events.game.render;

import java.util.List;
import net.minecraft.class_332;
import net.minecraft.class_5684;
import net.minecraft.class_8000;
import org.joml.Matrix3x2fStack;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;

public final class EventCancellableImpl12 extends EventCancellable {
   private final int RusherhackImpl10;
   private final class_8000 C_01B2;
   private final int Rusherhack$138;
   private final class_332 member_0216;
   private final List<class_5684> Render$3;

   public int member_04CF() {
      return this.RusherhackImpl10;
   }

   public EventCancellableImpl12(class_332 var1, List<class_5684> var2, int var3, int var4, class_8000 var5) {
      class_8000 var6 = var5;
      EventCancellableImpl12 var7 = this;
      super();
      var7.member_0216 = var1;
      var7.Render$3 = var2;
      var7.RusherhackImpl10 = var3;
      var7.Rusherhack$138 = var4;
      var7.C_01B2 = var6;
   }

   public class_332 BooleanSetting$4() {
      return this.member_0216;
   }

   public Matrix3x2fStack C_03B8() {
      return class_332.method_51448();
   }

   public int member_0206() {
      return this.Rusherhack$138;
   }

   @Override
   public Stage getPreferredStage() {
      return Stage.POST;
   }

   public class_8000 member_053A() {
      return this.C_01B2;
   }

   public List<class_5684> C_0531() {
      return this.Render$3;
   }
}
