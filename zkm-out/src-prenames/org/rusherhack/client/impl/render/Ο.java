package org.rusherhack.client.impl.render;

import com.mojang.blaze3d.shaders.ShaderType;
import java.lang.runtime.ObjectMethods;
import net.minecraft.class_2960;
import net.minecraft.class_3298;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.utils.Version;

public final class Ο implements IFeature {
   public final class_3298 Y;
   public final class_2960 Ӆ;
   public final ShaderType ӄ;
   public final String ȱ;
   private static String[] ӥ;

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof Ο && java.util.Objects.equals(this.ȱ, ((Ο)var2).ȱ) && java.util.Objects.equals(this.Ӆ, ((Ο)var2).Ӆ) && java.util.Objects.equals(this.Y, ((Ο)var2).Y) && java.util.Objects.equals(this.ӄ, ((Ο)var2).ӄ));
   }

   @Override
   public String getDescription() {
      return "";
   }

   public String ˁ() {
      return this.ȱ;
   }

   public class_3298 Ѹ() {
      return this.Y;
   }

   public ShaderType Ǵ() {
      return this.ӄ;
   }

   public class_2960 ͻ() {
      return this.Ӆ;
   }

   @Override
   public String getName() {
      return this.ȱ;
   }

   public Ο(String var1, class_2960 var2, class_3298 var3, ShaderType var4) {
      ShaderType var5 = var4;
      Ο var6 = this;
      super();
      var6.ȱ = var1;
      var6.Ӆ = var2;
      var6.Y = var3;
      var6.ӄ = var5;
   }

   @Override
   public String getDisplayName() {
      Ο var3 = this;
      int var4;
      int var10001 = var4 = String.indexOf(Version.$("B"));
      boolean var10004 = true;
      if (var10001 != -1) {
         int var10005 = 3 & 5;
         return String.substring(var4 + (3 & 5));
      } else {
         return var3.getDisplayName();
      }
   }

   public static void Ǭ(String[] var0) {
      ӥ = var0;
   }

   public static String[] Ȝ() {
      return ӥ;
   }

   static {
      if (Ȝ() != null) {
         Ǭ(new String[2]);
      }
   }
}
