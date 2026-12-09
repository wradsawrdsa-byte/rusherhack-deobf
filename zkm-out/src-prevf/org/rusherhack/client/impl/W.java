package org.rusherhack.client.impl;

import java.lang.runtime.ObjectMethods;
import net.minecraft.class_10017;
import net.minecraft.class_11256;
import net.minecraft.class_8030;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class w implements class_11256 {
   private final Quaternionf Module_53B461;
   private final class_8030 Rusherhack$130;
   private final int C_01A0;
   private final Vector3f Module_03F45A;
   private final int member_04CB;
   private final class_10017 member_0172;
   private final int Rusherhack$123;
   private final float Rusherhack$55;
   private final Quaternionf ListHudElement$ListItem$2;
   private final class_8030 member_01B7;
   private final int Module_E42AA4;

   public Quaternionf member_048D() {
      return this.Module_53B461;
   }

   public Vector3f Module_EA4702() {
      return this.Module_03F45A;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof w && java.util.Objects.equals(this.member_0172, ((w)var2).member_0172) && java.util.Objects.equals(this.Module_03F45A, ((w)var2).Module_03F45A) && java.util.Objects.equals(this.ListHudElement$ListItem$2, ((w)var2).ListHudElement$ListItem$2) && java.util.Objects.equals(this.Module_53B461, ((w)var2).Module_53B461) && java.util.Objects.equals(this.Rusherhack$123, ((w)var2).Rusherhack$123) && java.util.Objects.equals(this.Module_E42AA4, ((w)var2).Module_E42AA4) && java.util.Objects.equals(this.C_01A0, ((w)var2).C_01A0) && java.util.Objects.equals(this.member_04CB, ((w)var2).member_04CB) && java.util.Objects.equals(this.Rusherhack$55, ((w)var2).Rusherhack$55) && java.util.Objects.equals(this.member_01B7, ((w)var2).member_01B7) && java.util.Objects.equals(this.Rusherhack$130, ((w)var2).Rusherhack$130));
   }

   @Override
   public class_8030 comp_4274() {
      return this.Rusherhack$130;
   }

   @Override
   public int comp_4125() {
      return this.member_04CB;
   }

   public w(class_10017 var1, Vector3f var2, Quaternionf var3, Quaternionf var4, int var5, int var6, int var7, int var8, float var9, class_8030 var10) {
      class_8030 var11 = var10;
      w var12 = this;
      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var11, class_11256.method_71535(var5, var6, var7, var8, var11));
   }

   public Quaternionf ArgImpl9() {
      return this.ListHudElement$ListItem$2;
   }

   @Override
   public int comp_4123() {
      return this.Module_E42AA4;
   }

   public w(
      class_10017 var1,
      Vector3f var2,
      Quaternionf var3,
      Quaternionf var4,
      int var5,
      int var6,
      int var7,
      int var8,
      float var9,
      class_8030 var10,
      class_8030 var11
   ) {
      class_8030 var12 = var11;
      w var13 = this;
      super();
      var13.member_0172 = var1;
      var13.Module_03F45A = var2;
      var13.ListHudElement$ListItem$2 = var3;
      var13.Module_53B461 = var4;
      var13.Rusherhack$123 = var5;
      var13.Module_E42AA4 = var6;
      var13.C_01A0 = var7;
      var13.member_04CB = var8;
      var13.Rusherhack$55 = var9;
      var13.member_01B7 = var10;
      var13.Rusherhack$130 = var12;
   }

   @Override
   public int comp_4124() {
      return this.C_01A0;
   }

   @Override
   public int comp_4122() {
      return this.Rusherhack$123;
   }

   public class_10017 C_01DC() {
      return this.member_0172;
   }

   @Override
   public float comp_4133() {
      return this.Rusherhack$55;
   }

   @Override
   public class_8030 comp_4128() {
      return this.member_01B7;
   }
}
