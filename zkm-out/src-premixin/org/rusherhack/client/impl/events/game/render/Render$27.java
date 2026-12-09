package org.rusherhack.client.impl.events.game.render;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.client.particle.Particle;
import org.jetbrains.annotations.Nullable;

public final class Render$27 extends EventCancellableImpl11 {
   private final double member_04D8;
   private final double Module_D18B59;
   @Nullable
   private final ParticleOptions C_0254;
   @Nullable
   private final Particle member_01AB;
   private final double member_0546;

   public double Rusherhack$138() {
      return this.member_04D8;
   }

   public Particle member_019A() {
      return this.member_01AB;
   }

   public ParticleOptions member_04D6() {
      return this.C_0254;
   }

   public Render$27(Particle var1, double var2, double var4, double var6) {
      Particle var8 = var1;
      Render$27 var9 = this;
      super();
      var9.C_0254 = null;
      var9.member_01AB = var8;
      var9.member_0546 = var2;
      var9.Module_D18B59 = var4;
      var9.member_04D8 = var6;
   }

   public Render$27(ParticleOptions var1, double var2, double var4, double var6) {
      ParticleOptions var8 = var1;
      Render$27 var9 = this;
      super();
      var9.C_0254 = var8;
      var9.member_01AB = null;
      var9.member_0546 = var2;
      var9.Module_D18B59 = var4;
      var9.member_04D8 = var6;
   }

   public double method_04B8() {
      return this.member_0546;
   }

   public double c() {
      return this.Module_D18B59;
   }
}
