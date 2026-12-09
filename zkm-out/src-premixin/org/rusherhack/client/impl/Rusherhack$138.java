package org.rusherhack.client.impl;

import net.minecraft.IdentifierException;
import net.minecraft.client.Minecraft;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventQuit$Reason;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.core.event.listener.EventListener;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.Setting;

public final class Rusherhack$138 implements EventListener {
   public Rusherhack$138(Module_20654F var1) {
      Module_20654F var2 = var1;
      Rusherhack$138 var3 = this;
      var3.field_0426 = var2;
      super();
   }

   @Subscribe(stage = Stage.PRE)
   private void member_01D7(EventQuit var1) {
      if (EventQuit.getReason() == EventQuit$Reason.DISCONNECT && !Minecraft.isLocalServer()) {
         Module_20654F.BindManagerBaseImpl();
      }
   }

   @Override
   public boolean isListening() {
      int[] var3 = Module_9862F5.member_0192();
      Boolean var10001 = (Boolean)Setting.getValue();
      boolean var10002 = Boolean.booleanValue();
      if (var3 == null) {
         label55: {
            if (var10002) {
               Module_20654F var6 = this.field_0426;
               boolean var10003 = ToggleableModule.isToggled();
               if (var3 != null) {
                  return var10003;
               }

               if (var10003) {
                  break label55;
               }

               Boolean var10004 = (Boolean)Setting.getValue();
               boolean var10005 = Boolean.booleanValue();
               if (var3 != null) {
                  return (boolean)var6;
               }

               if (var10005) {
                  break label55;
               }
            }

            boolean var4 = true;
            return false;
         }

         boolean var5 = true;
         return true;
      } else {
         return var10002;
      }
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
