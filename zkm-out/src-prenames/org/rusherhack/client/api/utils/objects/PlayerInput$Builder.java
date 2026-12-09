package org.rusherhack.client.api.utils.objects;

import net.minecraft.class_10185;
import net.minecraft.class_151;
import net.minecraft.class_241;
import net.minecraft.class_746;
import org.rusherhack.core.setting.Setting;

public final class PlayerInput$Builder {
   private boolean Ļ;
   private boolean É;
   private boolean ӑ;
   private boolean ñ;
   private boolean Ɵ;
   private boolean ӵ;

   public boolean right() {
      return this.ñ;
   }

   public boolean forward() {
      return this.Ɵ;
   }

   public PlayerInput$Builder forward(boolean var1) {
      boolean var9 = var1;
      PlayerInput$Builder var10 = this;
      boolean var8 = var9;
      var10.Ɵ = var8;
      return var10;
   }

   public PlayerInput$Builder backwards(boolean var1) {
      boolean var9 = var1;
      PlayerInput$Builder var10 = this;
      boolean var8 = var9;
      var10.É = var8;
      return var10;
   }

   public boolean jump() {
      return this.ӵ;
   }

   public PlayerInput$Builder sneak(boolean var1) {
      boolean var9 = var1;
      PlayerInput$Builder var10 = this;
      boolean var8 = var9;
      var10.ӑ = var8;
      return var10;
   }

   public PlayerInput build() {
      return new PlayerInput(this.Ɵ, this.É, this.Ļ, this.ñ, this.ӵ, this.ӑ);
   }

   public PlayerInput$Builder right(boolean var1) {
      boolean var9 = var1;
      PlayerInput$Builder var10 = this;
      boolean var8 = var9;
      var10.ñ = var8;
      return var10;
   }

   public boolean left() {
      return this.Ļ;
   }

   public boolean sneak() {
      return this.ӑ;
   }

   public PlayerInput$Builder jump(boolean var1) {
      boolean var9 = var1;
      PlayerInput$Builder var10 = this;
      boolean var8 = var9;
      var10.ӵ = var8;
      return var10;
   }

   public PlayerInput$Builder(class_10185 var1) {
      class_10185 var21 = var1;
      PlayerInput$Builder var22 = this;
      PlayerInput.Օ();
      int var10014 = 3 & 4;
      int var10016 = 2 & 5;
      int var10018 = 2 & 5;
      int var10020 = 3 ^ 3;
      int var10022 = 3 ^ 3;
      int var10024 = 5 >> 3;
      super();
      boolean var10026 = true;
      int var9 = var10024;
      var22.Ɵ = (var9 != 0);
      boolean var27 = true;
      int var10 = var10022;
      var22.É = (var10 != 0);
      boolean var26 = true;
      int var11 = var10020;
      var22.Ļ = (var11 != 0);
      boolean var25 = true;
      int var12 = var10018;
      var22.ñ = (var12 != 0);
      boolean var24 = true;
      int var13 = var10016;
      var22.ӵ = (var13 != 0);
      boolean var23 = true;
      int var14 = var10014;
      var22.ӑ = (var14 != 0);
      boolean var15 = class_10185.comp_3159();
      ((PlayerInput$Builder)var21).Ɵ = var15;
      boolean var16 = class_10185.comp_3160();
      var22.É = var16;
      boolean var17 = class_10185.comp_3161();
      ((PlayerInput$Builder)var21).Ļ = var17;
      boolean var18 = class_10185.comp_3162();
      var22.ñ = var18;
      boolean var19 = class_10185.comp_3163();
      ((PlayerInput$Builder)var21).ӵ = var19;
      boolean var20 = class_10185.comp_3164();
      var22.ӑ = var20;
      class_10185 var4 = var21;
      if (var4 != null) {
         Setting.Ǭ(true);
      }
   }

   public boolean backwards() {
      return this.É;
   }

   public void release() {
      int var10001 = 3 & 4;
      int var10003 = 1;
      forward((var10001 != 0));
      int var10002 = 2 & 5;
      int var10004 = 1;
      backwards((var10002 != 0));
      var10003 = 2 & 5;
      int var10005 = 1;
      left((var10003 != 0));
      var10004 = 3 ^ 3;
      int var10006 = 1;
      right((var10004 != 0));
      var10005 = 3 & 4;
      boolean var10007 = true;
      jump((var10005 != 0));
      var10006 = 3 ^ 3;
      boolean var10008 = true;
      sneak((var10006 != 0));
   }

   public PlayerInput$Builder left(boolean var1) {
      boolean var9 = var1;
      PlayerInput$Builder var10 = this;
      boolean var8 = var9;
      var10.Ļ = var8;
      return var10;
   }

   public PlayerInput$Builder(class_746 var1) {
      class_746 var2 = var1;
      PlayerInput$Builder var3 = this;
      this(var2.field_3913.field_54155);
   }

   public PlayerInput$Builder() {
      int var10001 = 3 & 4;
      int var10003 = 3 >> 2;
      int var10005 = 3 >> 2;
      int var10007 = 2 & 5;
      int var10009 = 2 & 5;
      int var10011 = 5 >> 3;
      super();
      boolean var10013 = true;
      int var7 = var10011;
      this.Ɵ = (var7 != 0);
      boolean var17 = true;
      int var8 = var10009;
      this.É = (var8 != 0);
      boolean var16 = true;
      int var9 = var10007;
      this.Ļ = (var9 != 0);
      boolean var15 = true;
      int var10 = var10005;
      this.ñ = (var10 != 0);
      boolean var14 = true;
      int var11 = var10003;
      this.ӵ = (var11 != 0);
      boolean var13 = true;
      int var12 = var10001;
      this.ӑ = (var12 != 0);
   }

   public float y() {
      PlayerInput$Builder var4 = this;
      String var10000 = PlayerInput.Օ();
      float var5 = 0.0F;
      String var3 = var10000;
      PlayerInput$Builder var10001 = forward();
      if (var3 == null) {
         if (var10001 != false) {
            var5++;
         }

         var10001 = var4;
         backwards();
      }

      if (var10001 != false) {
         var5--;
      }

      return var5;
   }

   public class_241 movementVector() {
      new class_241();
      this((float)this, y());
      return this;
   }

   public float x() {
      PlayerInput$Builder var4 = this;
      String var10000 = PlayerInput.Օ();
      float var5 = 0.0F;
      String var3 = var10000;
      PlayerInput$Builder var10001 = left();
      if (var3 == null) {
         if (var10001 != false) {
            var5++;
         }

         var10001 = var4;
         right();
      }

      if (var10001 != false) {
         var5--;
      }

      return var5;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
