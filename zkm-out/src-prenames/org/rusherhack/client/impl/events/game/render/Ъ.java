package org.rusherhack.client.impl.events.game.render;

import java.util.List;
import net.minecraft.class_332;
import net.minecraft.class_5684;
import net.minecraft.class_8000;
import org.joml.Matrix3x2fStack;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;

public final class Ъ extends EventCancellable {
   private final int ǘ;
   private final class_8000 Ʋ;
   private final int Ֆ;
   private final class_332 Ȗ;
   private final List<class_5684> Ј;

   public int ӏ() {
      return this.ǘ;
   }

   public Ъ(class_332 var1, List<class_5684> var2, int var3, int var4, class_8000 var5) {
      class_8000 var6 = var5;
      Ъ var7 = this;
      super();
      var7.Ȗ = var1;
      var7.Ј = var2;
      var7.ǘ = var3;
      var7.Ֆ = var4;
      var7.Ʋ = var6;
   }

   public class_332 ƾ() {
      return this.Ȗ;
   }

   public Matrix3x2fStack θ() {
      return class_332.method_51448();
   }

   public int Ȇ() {
      return this.Ֆ;
   }

   @Override
   public Stage getPreferredStage() {
      return Stage.POST;
   }

   public class_8000 Ժ() {
      return this.Ʋ;
   }

   public List<class_5684> Ա() {
      return this.Ј;
   }
}
