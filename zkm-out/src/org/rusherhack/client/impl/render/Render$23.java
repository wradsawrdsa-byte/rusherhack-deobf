package org.rusherhack.client.impl.render;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.BiFunction;
import java.util.stream.Stream;
import net.minecraft.IdentifierException;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.OutlineBufferSource;
import net.minecraft.client.renderer.rendertype.RenderSetup.TextureBinding;
import net.minecraft.client.renderer.MultiBufferSource.BufferSource;

public final class Render$23 extends OutlineBufferSource {
   private final HashMap<RenderType, RenderType> member_0145;
   private final BiFunction<Identifier, Boolean, RenderType> ArgImpl7;

   public Render$23() {
      this(GlobalsImpl13.Module_2B0DD0);
   }

   private RenderType Render$18(RenderType var1) {
      String var4 = Render$21.EventCancellableImpl2();
      RenderType var9 = var1;
      Render$23 var10 = this;
      RenderType var5;
      RenderType var10001 = var5 = (RenderType)HashMap.get(var9);
      if (var4 != null) {
         if (var10001 != null) {
            return var5;
         }

         var10001 = var9;
      }

      label38: {
         if (var4 != null) {
            if (RenderType.isOutline()) {
               break label38;
            }

            RenderType.outline();
            Optional.orElse(var9);
         }

         var10001 = var10001;
      }

      RenderType var6 = var10001;
      Map.values();
      Collection.stream();
      Stream.findFirst();
      RenderType var8 = var6;
      Render$23 var7 = var10;
      Optional var12;
      Optional var10006 = var12 = Optional.map(var2 -> var7.lambda$getOutlineRenderType$0(var8, (class_12338)var2));
      if (var4 != null) {
         if (!Optional.isPresent()) {
            return null;
         }

         Optional.get();
      }

      var5 = (RenderType)var10006;
      HashMap var10007 = var10.member_0145;
      HashMap.put(var9, var5);
      return var10007;
   }

   @Override
   public VertexConsumer getBuffer(RenderType var1) {
      String var4 = Render$21.EventCancellableImpl2();
      RenderType var5 = var1;
      Render$23 var7 = this;
      if (var4 != null && (var5 = Render$18(var5)) == null) {
         return new Render$21(null, var7.outlineColor);
      }

      VertexConsumer var6 = class_4598.getBuffer(var5);
      return new Render$21(var6, var7.outlineColor);
   }

   public Render$23(BiFunction<Identifier, Boolean, RenderType> var1) {
      BiFunction var2 = var1;
      Render$23 var3 = this;
      super();
      var3.member_0145 = new HashMap<>();
      var3.ArgImpl7 = var2;
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
