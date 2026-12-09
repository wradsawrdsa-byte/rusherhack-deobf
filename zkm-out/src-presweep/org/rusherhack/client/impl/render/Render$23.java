package org.rusherhack.client.impl.render;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.BiFunction;
import java.util.stream.Stream;
import net.minecraft.class_151;
import net.minecraft.class_1921;
import net.minecraft.class_2960;
import net.minecraft.class_4588;
import net.minecraft.class_4618;
import net.minecraft.class_12247.class_12338;
import net.minecraft.class_4597.class_4598;

public final class Render$23 extends class_4618 {
   private final HashMap<class_1921, class_1921> Ņ;
   private final BiFunction<class_2960, Boolean, class_1921> ArgImpl7;

   public Render$23() {
      this(GlobalsImpl13.Module_2B0DD0);
   }

   private class_1921 Render$18(class_1921 var1) {
      String var4 = Render$21.EventCancellableImpl2();
      class_1921 var9 = var1;
      Render$23 var10 = this;
      class_1921 var5;
      class_1921 var10001 = var5 = (class_1921)HashMap.get(var9);
      if (var4 != null) {
         if (var10001 != null) {
            return var5;
         }

         var10001 = var9;
      }

      label38: {
         if (var4 != null) {
            if (class_1921.method_24295()) {
               break label38;
            }

            class_1921.method_23289();
            Optional.orElse(var9);
         }

         var10001 = var10001;
      }

      class_1921 var6 = var10001;
      Map.values();
      Collection.stream();
      Stream.findFirst();
      class_1921 var8 = var6;
      Render$23 var7 = var10;
      Optional var12;
      Optional var10006 = var12 = Optional.map(var2 -> var7.lambda$getOutlineRenderType$0(var8, (class_12338)var2));
      if (var4 != null) {
         if (!Optional.isPresent()) {
            return null;
         }

         Optional.get();
      }

      var5 = (class_1921)var10006;
      HashMap var10007 = var10.Ņ;
      HashMap.put(var9, var5);
      return var10007;
   }

   @Override
   public class_4588 method_73477(class_1921 var1) {
      String var4 = Render$21.EventCancellableImpl2();
      class_1921 var5 = var1;
      Render$23 var7 = this;
      if (var4 != null && (var5 = Render$18(var5)) == null) {
         return new Render$21(null, var7.field_61740);
      }

      class_4588 var6 = class_4598.method_73477(var5);
      return new Render$21(var6, var7.field_61740);
   }

   public Render$23(BiFunction<class_2960, Boolean, class_1921> var1) {
      BiFunction var2 = var1;
      Render$23 var3 = this;
      super();
      var3.Ņ = new HashMap<>();
      var3.ArgImpl7 = var2;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
