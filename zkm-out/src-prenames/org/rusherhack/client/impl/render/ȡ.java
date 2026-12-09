package org.rusherhack.client.impl.render;

import com.mojang.blaze3d.buffers.Std140Builder;
import java.lang.runtime.ObjectMethods;
import java.nio.ByteBuffer;
import net.minecraft.class_11280.class_11281;

public final class ȡ implements class_11281 {
   private final boolean ŧ;
   private final float ɶ;
   private final float ź;
   private final boolean ö;
   private final boolean у;
   private final float щ;
   private final float ʓ;
   private final float Բ;
   private final boolean Ϥ;
   private final int Ȱ;
   private final int Ʌ;

   public float f() {
      return this.ɶ;
   }

   public float ȃ() {
      return this.ʓ;
   }

   public int ν() {
      return this.Ȱ;
   }

   @Override
   public void method_71104(ByteBuffer var1) {
      String var4 = ĩ.Ԑ();
      ByteBuffer var5 = var1;
      ȡ var6 = this;
      Std140Builder.intoBuffer(var5);
      Std140Builder.putVec2(var6.щ, var6.ź);
      int var10002;
      if (var6.ö) {
         var10002 = 2 ^ 3;
         int var10004 = 2 ^ 3;
      } else {
         var10002 = 0;
         boolean var7 = true;
      }

      Std140Builder.putInt(var10002);
      Std140Builder.putFloat(var6.ɶ);
      Std140Builder.putInt(var6.Ȱ);
      int var10005;
      if (var6.у) {
         var10005 = 3 >> 1;
         int var10007 = 3 >> 1;
      } else {
         var10005 = 0;
         boolean var8 = true;
      }

      Std140Builder.putInt(var10005);
      Std140Builder.putInt(var6.Ʌ);
      int var9;
      if (var6.ŧ) {
         var9 = 5 >> 2;
         int var10009 = 5 >> 2;
      } else {
         var9 = 0;
         boolean var10 = true;
      }

      Std140Builder.putInt(var9);
      int var10008;
      if (var6.Ϥ) {
         var10008 = 5 >> 2;
         int var10010 = 5 >> 2;
      } else {
         var10008 = 0;
         boolean var11 = true;
      }

      Std140Builder.putInt(var10008);
      Std140Builder.putFloat(var6.ʓ);
      Std140Builder.putFloat(var6.Բ);
   }

   public float v() {
      return this.ź;
   }

   public float ɿ() {
      return this.щ;
   }

   public boolean ě() {
      return this.у;
   }

   public boolean ƴ() {
      return this.ŧ;
   }

   public boolean ъ() {
      return this.Ϥ;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof ȡ && java.util.Objects.equals(this.щ, ((ȡ)var2).щ) && java.util.Objects.equals(this.ź, ((ȡ)var2).ź) && java.util.Objects.equals(this.ö, ((ȡ)var2).ö) && java.util.Objects.equals(this.ɶ, ((ȡ)var2).ɶ) && java.util.Objects.equals(this.Ȱ, ((ȡ)var2).Ȱ) && java.util.Objects.equals(this.у, ((ȡ)var2).у) && java.util.Objects.equals(this.Ʌ, ((ȡ)var2).Ʌ) && java.util.Objects.equals(this.ŧ, ((ȡ)var2).ŧ) && java.util.Objects.equals(this.Ϥ, ((ȡ)var2).Ϥ) && java.util.Objects.equals(this.ʓ, ((ȡ)var2).ʓ) && java.util.Objects.equals(this.Բ, ((ȡ)var2).Բ));
   }

   public float Ʀ() {
      return this.Բ;
   }

   public boolean ϩ() {
      return this.ö;
   }

   public int в() {
      return this.Ʌ;
   }

   public ȡ(float var1, float var2, boolean var3, float var4, int var5, boolean var6, int var7, boolean var8, boolean var9, float var10, float var11) {
      float var12 = var11;
      ȡ var13 = this;
      super();
      var13.щ = var1;
      var13.ź = var2;
      var13.ö = var3;
      var13.ɶ = var4;
      var13.Ȱ = var5;
      var13.у = var6;
      var13.Ʌ = var7;
      var13.ŧ = var8;
      var13.Ϥ = var9;
      var13.ʓ = var10;
      var13.Բ = var12;
   }
}
