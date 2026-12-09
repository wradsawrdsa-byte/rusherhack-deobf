package org.rusherhack.client.impl.render;

import com.mojang.blaze3d.shaders.ShaderType;
import java.lang.runtime.ObjectMethods;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.Resource;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.utils.Version;

public final class Render$20 implements IFeature {
   public final Resource sunProtectionSlot;
   public final Identifier member_04C5;
   public final ShaderType C_04C4;
   public final String member_0231;
   private static String[] Rusherhack$78;

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof Render$20 && java.util.Objects.equals(this.member_0231, ((Render$20)var2).member_0231) && java.util.Objects.equals(this.member_04C5, ((Render$20)var2).member_04C5) && java.util.Objects.equals(this.sunProtectionSlot, ((Render$20)var2).sunProtectionSlot) && java.util.Objects.equals(this.C_04C4, ((Render$20)var2).C_04C4));
   }

   @Override
   public String getDescription() {
      return "";
   }

   public String C_02C1() {
      return this.member_0231;
   }

   public Resource C_0478() {
      return this.sunProtectionSlot;
   }

   public ShaderType member_01F4() {
      return this.C_04C4;
   }

   public Identifier RusherhackImpl56() {
      return this.member_04C5;
   }

   @Override
   public String getName() {
      return this.member_0231;
   }

   public Render$20(String var1, Identifier var2, Resource var3, ShaderType var4) {
      ShaderType var5 = var4;
      Render$20 var6 = this;
      super();
      var6.member_0231 = var1;
      var6.member_04C5 = var2;
      var6.sunProtectionSlot = var3;
      var6.C_04C4 = var5;
   }

   @Override
   public String getDisplayName() {
      Render$20 var3 = this;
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

   public static void member_01EC(String[] var0) {
      Rusherhack$78 = var0;
   }

   public static String[] member_021C() {
      return Rusherhack$78;
   }

   static {
      if (member_021C() != null) {
         member_01EC(new String[2]);
      }
   }
}
