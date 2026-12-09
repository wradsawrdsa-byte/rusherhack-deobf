package org.rusherhack.client.impl;

import net.minecraft.class_1268;
import net.minecraft.class_151;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2596;
import net.minecraft.class_2846;
import net.minecraft.class_2885;
import net.minecraft.class_2846.class_2847;
import org.rusherhack.client.api.accessors.packet.IMixinServerboundUseItemOnPacket;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.core.event.listener.EventListener;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;

public final class Rusherhack$47 implements EventListener {
   @Override
   public boolean isListening() {
      return this.Module_1091C1.Rusherhack$46;
   }

   @Subscribe(stage = Stage.POST, priority = 9999, ignoreCancelled = true)
   private void FeatureManagerImpl(EventPacket$Send var1) {
      String[] var4 = Ɛ.C_02B0();
      Rusherhack$47 var10 = this;
      if (var4 != null) {
         if (!(EventPacket.getPacket() instanceof class_2885)) {
            return;
         }

         Module_425F2B.ScaledElementBaseImpl(new class_2846(class_2847.field_12969, class_2338.field_10980, class_2350.field_11033));
         int var10002 = 5 >> 3;
         boolean var10004 = true;
         int var9 = var10002;
         var10.Module_1091C1.Rusherhack$46 = (var9 != 0);
      }
   }

   public Rusherhack$47(Ɉ var1) {
      Ɉ var2 = var1;
      Rusherhack$47 var3 = this;
      var3.Module_1091C1 = var2;
      super();
   }

   @Subscribe(stage = Stage.PRE, priority = -9999, ignoreCancelled = true)
   private void Rusherhack$61(EventPacket$Send var1) {
      String[] var4 = Ɛ.C_02B0();
      class_2596 var6;
      class_2596 var10001 = var6 = EventPacket.getPacket();
      if (var4 != null) {
         if (!(var10001 instanceof class_2885)) {
            return;
         }

         var10001 = var6;
      }

      class_2885 var8 = (class_2885)var10001;
      Module_425F2B.ScaledElementBaseImpl(new class_2846(class_2847.field_12969, class_2338.field_10980, class_2350.field_11033));
      class_1268 var10002 = class_2885.method_12546();
      if (var4 != null && !class_1268.equals(class_1268.field_5808)) {
         ;
      }

      class_1268 var7 = var10002;
      IMixinServerboundUseItemOnPacket.setHand(var7);
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
