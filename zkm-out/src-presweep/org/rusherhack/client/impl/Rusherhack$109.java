package org.rusherhack.client.impl;

import com.google.gson.JsonObject;
import com.jagrosh.discordipc.IPCClient;
import com.jagrosh.discordipc.IPCListener;
import com.jagrosh.discordipc.entities.Packet;
import com.jagrosh.discordipc.entities.RichPresence;
import com.jagrosh.discordipc.entities.User;
import java.util.HashMap;
import java.util.Map;
import org.rusherhack.client.api.system.INotificationManager;
import org.rusherhack.core.notification.NotificationType;

public final class Rusherhack$109 implements IPCListener {
   private static final Map d = new HashMap(13);

   @Override
   public void onPacketReceived(IPCClient var1, Packet var2) {
   }

   @Override
   public void onActivityJoin(IPCClient var1, String var2) {
   }

   @Override
   public void onPacketSent(IPCClient var1, Packet var2) {
   }

   @Override
   public void onDisconnect(IPCClient var1, Throwable var2) {
      org.rusherhack.client.RusherhackImpl49.Rusherhack$138();
      NotificationType var10002 = NotificationType.ERROR;
      String var9 = org.rusherhack.client.RusherhackImpl15.CommandImpl4("qtF~ZoQ=gtVu\u0015MGxFx[~P=QtF~Zs[xViPy");
      INotificationManager.send(var10002, var9);
   }

   @Override
   public void onReady(IPCClient var1) {
      IPCClient.sendRichPresence(RichPresence.Builder.build());
      org.rusherhack.client.RusherhackImpl49.Rusherhack$138();
      User var10006 = IPCClient.getCurrentUser();
      String var8 = "Discord Rich Presence established: " + User.getName();
      INotificationManager.send((NotificationType)var10006, var8);
   }

   @Override
   public void onClose(IPCClient var1, JsonObject var2) {
   }

   @Override
   public void onActivityJoinRequest(IPCClient var1, String var2, User var3) {
   }

   @Override
   public void onActivitySpectate(IPCClient var1, String var2) {
   }

   private static String a(byte[] var0) {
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
