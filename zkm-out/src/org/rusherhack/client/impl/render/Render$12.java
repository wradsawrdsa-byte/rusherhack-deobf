package org.rusherhack.client.impl.render;

import com.mojang.blaze3d.buffers.Std140Builder;
import java.lang.runtime.ObjectMethods;
import java.nio.ByteBuffer;
import net.minecraft.client.renderer.DynamicUniformStorage.DynamicUniform;

public final class Render$12 implements class_11281 {
   private final boolean C_0167;
   private final float field_0276;
   private final float Rusherhack$154;
   private final boolean Rusherhack$92;
   private final boolean Module_B6AF48;
   private final float C_0449;
   private final float C_0293;
   private final float member_0532;
   private final boolean BooleanSetting$11;
   private final int C_0230;
   private final int member_0245;

   public float f() {
      return this.field_0276;
   }

   public float C_0203() {
      return this.C_0293;
   }

   public int Module_AD3BE8() {
      return this.C_0230;
   }

   @Override
   public void write(ByteBuffer var1) {
      String var4 = Render$21.EventCancellableImpl2();
      ByteBuffer var5 = var1;
      Render$12 var6 = this;
      Std140Builder.intoBuffer(var5);
      Std140Builder.putVec2(var6.C_0449, var6.Rusherhack$154);
      int var10002;
      if (var6.Rusherhack$92) {
         var10002 = 2 ^ 3;
         int var10004 = 2 ^ 3;
      } else {
         var10002 = 0;
         boolean var7 = true;
      }

      Std140Builder.putInt(var10002);
      Std140Builder.putFloat(var6.field_0276);
      Std140Builder.putInt(var6.C_0230);
      int var10005;
      if (var6.Module_B6AF48) {
         var10005 = 3 >> 1;
         int var10007 = 3 >> 1;
      } else {
         var10005 = 0;
         boolean var8 = true;
      }

      Std140Builder.putInt(var10005);
      Std140Builder.putInt(var6.member_0245);
      int var9;
      if (var6.C_0167) {
         var9 = 5 >> 2;
         int var10009 = 5 >> 2;
      } else {
         var9 = 0;
         boolean var10 = true;
      }

      Std140Builder.putInt(var9);
      int var10008;
      if (var6.BooleanSetting$11) {
         var10008 = 5 >> 2;
         int var10010 = 5 >> 2;
      } else {
         var10008 = 0;
         boolean var11 = true;
      }

      Std140Builder.putInt(var10008);
      Std140Builder.putFloat(var6.C_0293);
      Std140Builder.putFloat(var6.member_0532);
   }

   public float v() {
      return this.Rusherhack$154;
   }

   public float ArgImpl2() {
      return this.C_0449;
   }

   public boolean RusherhackImpl9() {
      return this.Module_B6AF48;
   }

   public boolean Rusherhack$3() {
      return this.C_0167;
   }

   public boolean RusherhackImpl36() {
      return this.BooleanSetting$11;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof Render$12 && java.util.Objects.equals(this.C_0449, ((Render$12)var2).C_0449) && java.util.Objects.equals(this.Rusherhack$154, ((Render$12)var2).Rusherhack$154) && java.util.Objects.equals(this.Rusherhack$92, ((Render$12)var2).Rusherhack$92) && java.util.Objects.equals(this.field_0276, ((Render$12)var2).field_0276) && java.util.Objects.equals(this.C_0230, ((Render$12)var2).C_0230) && java.util.Objects.equals(this.Module_B6AF48, ((Render$12)var2).Module_B6AF48) && java.util.Objects.equals(this.member_0245, ((Render$12)var2).member_0245) && java.util.Objects.equals(this.C_0167, ((Render$12)var2).C_0167) && java.util.Objects.equals(this.BooleanSetting$11, ((Render$12)var2).BooleanSetting$11) && java.util.Objects.equals(this.C_0293, ((Render$12)var2).C_0293) && java.util.Objects.equals(this.member_0532, ((Render$12)var2).member_0532));
   }

   public float member_01A6() {
      return this.member_0532;
   }

   public boolean member_03E9() {
      return this.Rusherhack$92;
   }

   public int RusherhackImpl4() {
      return this.member_0245;
   }

   public Render$12(float var1, float var2, boolean var3, float var4, int var5, boolean var6, int var7, boolean var8, boolean var9, float var10, float var11) {
      float var12 = var11;
      Render$12 var13 = this;
      super();
      var13.C_0449 = var1;
      var13.Rusherhack$154 = var2;
      var13.Rusherhack$92 = var3;
      var13.field_0276 = var4;
      var13.C_0230 = var5;
      var13.Module_B6AF48 = var6;
      var13.member_0245 = var7;
      var13.C_0167 = var8;
      var13.BooleanSetting$11 = var9;
      var13.C_0293 = var10;
      var13.member_0532 = var12;
   }
}
