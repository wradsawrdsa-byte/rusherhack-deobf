package org.rusherhack.client.impl;

import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundTabListPacket;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.world.EventLoadWorld;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.utils.Timer;

public final class E extends TextHudElement {
   private static int C_03B5 = -1;

   public static int member_02A8() {
      member_04DE.member_03F7();
      LocalPlayer var10002 = Globals.mc.player;
      class_640 var3 = ClientPacketListener.a(LocalPlayer.getUUID());
      LocalPlayer var2 = var10002;
      int var5 = 3 & 4;
      boolean var10004 = true;
      int var4 = var5;
      if (var2 != null || var3 != null) {
         var4 = class_640.getLatency();
      }

      int var10003 = var4;
      if (var2 == null) {
         if (var4 == 0) {
            if (var2 != null) {
               return C_03B5;
            }

            boolean var10006 = true;
            if (C_03B5 != -1) {
               var4 = C_03B5;
            }
         }

         var10003 = var4;
      }

      return var10003;
   }

   public E() {
      super(Timer.$("\u001aQ$_"));
      HudElement.setDescription(
         CommandProcessingSink.$(
            "%!\u0014i\u001d(\u0005,\u001f*\bi\u0013,\u0005>\u0014,\u001fi\b&\u0004;Q.\u0010$\u0014i\u0005&Q=\u0019,Q:\u0014;\u0007,\u0003"
         )
      );
   }

   @Subscribe
   private void member_03A4(EventLoadWorld var1) {
      boolean var10002 = true;
      C_03B5 = -1;
   }

   static {
      boolean var10002 = true;
   }

   @Override
   public String getText() {
      return String.valueOf(member_02A8());
   }

   @Subscribe
   private void member_026A(EventPacket$Receive var1) {
      String[] var4 = member_04DE.member_03F7();
      Packet var5;
      if ((var5 = EventPacket.getPacket()) instanceof ClientboundTabListPacket) {
         ClientboundTabListPacket var8 = (ClientboundTabListPacket)var5;
         ClientboundTabListPacket.footer();
         String var11 = ChatUtils.stripFormatting(Component.getString());
         int var9 = String.lastIndexOf(Timer.$("⁞\u0018"));
         int var6 = String.lastIndexOf(CommandProcessingSink.$("Q9\u0018'\u0016"));
         boolean var10008 = true;
         if (var9 != -1) {
            var10008 = true;
            if (var6 != -1 && var6 > var9) {
               boolean var10009 = true;
               String var10 = String.substring(var9 + 2, var6);

               try {
                  C_03B5 = Integer.parseInt(var10);
                  return;
               } catch (NumberFormatException var7) {
                  boolean var10002 = true;
                  C_03B5 = -1;
                  return;
               }
            }
         }

         boolean var10007 = true;
         C_03B5 = -1;
      }
   }

   private static NumberFormatException keyCodec(NumberFormatException var0) {
      return var0;
   }

   private static String e(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            int var6 = (char)((char)(var5 & 31) << 6);
            var5 = var0[++var4];
            var6 = (char)(var6 | (char)(var5 & 63));
            var3[var1++] = (char)var6;
         } else if (var4 < var2 - 2) {
            int var12 = (char)((char)(var5 & 15) << '\f');
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63) << 6);
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63));
            var3[var1++] = (char)var12;
         }
      }

      return new String(var3, 0, var1);
   }
}
