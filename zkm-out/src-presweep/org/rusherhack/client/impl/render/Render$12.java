package org.rusherhack.client.impl.render;

import com.mojang.blaze3d.buffers.Std140Builder;
import java.lang.runtime.ObjectMethods;
import java.nio.ByteBuffer;
import net.minecraft.class_11280.class_11281;

public final class Render$12 implements class_11281 {
   private final boolean C_0167;
   private final float ɶ;
   private final float Rusherhack$154;
   private final boolean Rusherhack$92;
   private final boolean Module_B6AF48;
   private final float C_0449;
   private final float C_0293;
   private final float Բ;
   private final boolean BooleanSetting$11;
   private final int C_0230;
   private final int Ʌ;

   public float f() {
      return this.ɶ;
   }

   public float C_0203() {
      return this.C_0293;
   }

   public int Module_AD3BE8() {
      return this.C_0230;
   }

   @Override
   public void method_71104(ByteBuffer var1) {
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
      Std140Builder.putFloat(var6.ɶ);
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
      Std140Builder.putInt(var6.Ʌ);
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
      Std140Builder.putFloat(var6.Բ);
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
      return var2 == this || (var2 instanceof Render$12 && java.util.Objects.equals(this.C_0449, ((Render$12)var2).C_0449) && java.util.Objects.equals(this.Rusherhack$154, ((Render$12)var2).Rusherhack$154) && java.util.Objects.equals(this.Rusherhack$92, ((Render$12)var2).Rusherhack$92) && java.util.Objects.equals(this.ɶ, ((Render$12)var2).ɶ) && java.util.Objects.equals(this.C_0230, ((Render$12)var2).C_0230) && java.util.Objects.equals(this.Module_B6AF48, ((Render$12)var2).Module_B6AF48) && java.util.Objects.equals(this.Ʌ, ((Render$12)var2).Ʌ) && java.util.Objects.equals(this.C_0167, ((Render$12)var2).C_0167) && java.util.Objects.equals(this.BooleanSetting$11, ((Render$12)var2).BooleanSetting$11) && java.util.Objects.equals(this.C_0293, ((Render$12)var2).C_0293) && java.util.Objects.equals(this.Բ, ((Render$12)var2).Բ));
   }

   public float Ʀ() {
      return this.Բ;
   }

   public boolean ϩ() {
      return this.Rusherhack$92;
   }

   public int RusherhackImpl4() {
      return this.Ʌ;
   }

   public Render$12(float var1, float var2, boolean var3, float var4, int var5, boolean var6, int var7, boolean var8, boolean var9, float var10, float var11) {
      float var12 = var11;
      Render$12 var13 = this;
      super();
      var13.C_0449 = var1;
      var13.Rusherhack$154 = var2;
      var13.Rusherhack$92 = var3;
      var13.ɶ = var4;
      var13.C_0230 = var5;
      var13.Module_B6AF48 = var6;
      var13.Ʌ = var7;
      var13.C_0167 = var8;
      var13.BooleanSetting$11 = var9;
      var13.C_0293 = var10;
      var13.Բ = var12;
   }
}
