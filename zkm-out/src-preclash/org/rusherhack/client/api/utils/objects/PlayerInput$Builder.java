package org.rusherhack.client.api.utils.objects;

import net.minecraft.world.entity.player.Input;
import net.minecraft.IdentifierException;
import net.minecraft.world.phys.Vec2;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.core.setting.Setting;

public final class PlayerInput$Builder {
   private boolean member_013B;
   private boolean Render$25;
   private boolean C_04D1;
   private boolean Module_3A39C1;
   private boolean member_019F;
   private boolean RusherhackImpl8;

   public boolean right() {
      return this.Module_3A39C1;
   }

   public boolean forward() {
      return this.member_019F;
   }

   public PlayerInput$Builder forward(boolean var1) {
      boolean var9 = var1;
      PlayerInput$Builder var10 = this;
      boolean var8 = var9;
      var10.member_019F = var8;
      return var10;
   }

   public PlayerInput$Builder backwards(boolean var1) {
      boolean var9 = var1;
      PlayerInput$Builder var10 = this;
      boolean var8 = var9;
      var10.Render$25 = var8;
      return var10;
   }

   public boolean jump() {
      return this.RusherhackImpl8;
   }

   public PlayerInput$Builder sneak(boolean var1) {
      boolean var9 = var1;
      PlayerInput$Builder var10 = this;
      boolean var8 = var9;
      var10.C_04D1 = var8;
      return var10;
   }

   public PlayerInput build() {
      return new PlayerInput(this.member_019F, this.Render$25, this.member_013B, this.Module_3A39C1, this.RusherhackImpl8, this.C_04D1);
   }

   public PlayerInput$Builder right(boolean var1) {
      boolean var9 = var1;
      PlayerInput$Builder var10 = this;
      boolean var8 = var9;
      var10.Module_3A39C1 = var8;
      return var10;
   }

   public boolean left() {
      return this.member_013B;
   }

   public boolean sneak() {
      return this.C_04D1;
   }

   public PlayerInput$Builder jump(boolean var1) {
      boolean var9 = var1;
      PlayerInput$Builder var10 = this;
      boolean var8 = var9;
      var10.RusherhackImpl8 = var8;
      return var10;
   }

   public PlayerInput$Builder(class_10185 var1) {
      class_10185 var21 = var1;
      PlayerInput$Builder var22 = this;
      PlayerInput.member_0555();
      int var10014 = 3 & 4;
      int var10016 = 2 & 5;
      int var10018 = 2 & 5;
      int var10020 = 3 ^ 3;
      int var10022 = 3 ^ 3;
      int var10024 = 5 >> 3;
      super();
      boolean var10026 = true;
      int var9 = var10024;
      var22.member_019F = (var9 != 0);
      boolean var27 = true;
      int var10 = var10022;
      var22.Render$25 = (var10 != 0);
      boolean var26 = true;
      int var11 = var10020;
      var22.member_013B = (var11 != 0);
      boolean var25 = true;
      int var12 = var10018;
      var22.Module_3A39C1 = (var12 != 0);
      boolean var24 = true;
      int var13 = var10016;
      var22.RusherhackImpl8 = (var13 != 0);
      boolean var23 = true;
      int var14 = var10014;
      var22.C_04D1 = (var14 != 0);
      boolean var15 = class_10185.forward();
      ((PlayerInput$Builder)var21).member_019F = var15;
      boolean var16 = class_10185.backward();
      var22.Render$25 = var16;
      boolean var17 = class_10185.left();
      ((PlayerInput$Builder)var21).member_013B = var17;
      boolean var18 = class_10185.right();
      var22.Module_3A39C1 = var18;
      boolean var19 = class_10185.jump();
      ((PlayerInput$Builder)var21).RusherhackImpl8 = var19;
      boolean var20 = class_10185.shift();
      var22.C_04D1 = var20;
      class_10185 var4 = var21;
      if (var4 != null) {
         Setting.member_01EC(true);
      }
   }

   public boolean backwards() {
      return this.Render$25;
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
      var10.member_013B = var8;
      return var10;
   }

   public PlayerInput$Builder(LocalPlayer var1) {
      LocalPlayer var2 = var1;
      PlayerInput$Builder var3 = this;
      this(var2.input.keyPresses);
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
      this.member_019F = (var7 != 0);
      boolean var17 = true;
      int var8 = var10009;
      this.Render$25 = (var8 != 0);
      boolean var16 = true;
      int var9 = var10007;
      this.member_013B = (var9 != 0);
      boolean var15 = true;
      int var10 = var10005;
      this.Module_3A39C1 = (var10 != 0);
      boolean var14 = true;
      int var11 = var10003;
      this.RusherhackImpl8 = (var11 != 0);
      boolean var13 = true;
      int var12 = var10001;
      this.C_04D1 = (var12 != 0);
   }

   public float y() {
      PlayerInput$Builder var4 = this;
      String var10000 = PlayerInput.member_0555();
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

   public Vec2 movementVector() {
      new Vec2();
      this((float)this, y());
      return this;
   }

   public float x() {
      PlayerInput$Builder var4 = this;
      String var10000 = PlayerInput.member_0555();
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

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
