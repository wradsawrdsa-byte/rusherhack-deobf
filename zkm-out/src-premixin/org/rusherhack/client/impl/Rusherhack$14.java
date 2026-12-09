package org.rusherhack.client.impl;

import com.mojang.authlib.GameProfile;
import java.lang.runtime.ObjectMethods;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

public final class Rusherhack$14 {
   public final long URLConnection;
   public final Vec3 member_03FA;
   public final Player C_0401;
   public final GameProfile TextHudElementImpl3;

   public long C_0254() {
      return this.URLConnection;
   }

   public Rusherhack$14(GameProfile var1, Vec3 var2, Player var3, long var4) {
      Player var6 = var3;
      Rusherhack$14 var7 = this;
      super();
      var7.TextHudElementImpl3 = var1;
      var7.member_03FA = var2;
      var7.C_0401 = var6;
      var7.URLConnection = var4;
   }

   public Vec3 C_0573() {
      return this.member_03FA;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof Rusherhack$14 && java.util.Objects.equals(this.TextHudElementImpl3, ((Rusherhack$14)var2).TextHudElementImpl3) && java.util.Objects.equals(this.member_03FA, ((Rusherhack$14)var2).member_03FA) && java.util.Objects.equals(this.C_0401, ((Rusherhack$14)var2).C_0401) && java.util.Objects.equals(this.URLConnection, ((Rusherhack$14)var2).URLConnection));
   }

   public Player sunProtectionSlot() {
      return this.C_0401;
   }

   public GameProfile Rusherhack$284() {
      return this.TextHudElementImpl3;
   }
}
