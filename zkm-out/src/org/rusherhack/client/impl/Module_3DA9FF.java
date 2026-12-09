package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.game.ClientboundSystemChatPacket;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.objects.PlayerRelation;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;

public final class Module_3DA9FF extends ToggleableModule {
   private final BooleanSetting field_0421;
   private final BooleanSetting INamed$2;
   private final BooleanSetting member_022B;
   private final BooleanSetting Rusherhack$111;
   private static final long keyCodec = 95760198252093L;
   private static final Map e = new HashMap(13);
   private static final long f;

   public Module_3DA9FF() {
      super(
         org.rusherhack.client.impl.RusherhackImpl38.U("^SkI^E|CoR"),
         Animation.$(
            "\\\u0017i\rp\u0003i\u000b~\u0003q\u000edB|\u0001~\u0007m\u0016=\u0016m\u0003=\u0010x\u0013h\u0007n\u0016nB|\fyBy\u0017x\u000e=\u0010x\u0013h\u0007n\u0016n"
         ),
         ModuleCategory.MISC
      );
      String var10008 = org.rusherhack.client.impl.RusherhackImpl38.U("[Cq_");
      int var10011 = 3 >> 1;
      this.member_022B = new BooleanSetting(var10008, Boolean.valueOf((3 >> 1 != 0)));
      String var10007 = Animation.$("[\u0010t\u0007s\u0006n");
      int var10010 = 2 ^ 3;
      this.INamed$2 = new BooleanSetting(var10007, true ^ true);
      String var10006 = org.rusherhack.client.impl.RusherhackImpl38.U("rOg");
      int var10009 = 2 ^ 3;
      this.field_0421 = new BooleanSetting(var10006, true ^ true);
      String var10005 = Animation.$("Y\u0017x\u000en");
      int var7 = 3 & 5;
      this.Rusherhack$111 = new BooleanSetting(var10005, true & true);
      int var10003 = 1;
      Setting[] var10001 = new Setting[4];
      var10003 = true;
      var10003 = 5 >> 3;
      boolean var3 = true;
      var10001[var10003] = this.member_022B;
      int var4 = 3 & 5;
      var10001[3 & 5] = this.INamed$2;
      boolean var5 = true;
      var10001[2] = this.field_0421;
      boolean var6 = true;
      var10001[3] = this.Rusherhack$111;
      Module.registerSettings(var10001);
   }

   @Subscribe
   private void Rusherhack$46(EventPacket$Receive var1) {
      int var4 = RusherhackImpl33.RusherhackImpl10();
      Module_3DA9FF var12 = this;
      Packet var10;
      if (var4 != 0 || (var10 = EventPacket.getPacket()) instanceof ClientboundSystemChatPacket) {
         ClientboundSystemChatPacket.content();
         String var11 = Component.getString();
         Boolean var10004 = (Boolean)Setting.getValue();
         Object var10005 = Boolean.booleanValue();
         if (var4 == 0) {
            if (var10005 != 0) {
               var10005 = 5 >> 3;
               boolean var10007 = true;
               org.rusherhack.client.RusherhackImpl49.member_04D6();
               member_01BC.getFriends();
               Iterator var6 = List.iterator();

               int var10012;
               label109:
               while (true) {
                  if (!Iterator.hasNext()) {
                     break;
                  }

                  PlayerRelation var7 = (PlayerRelation)Iterator.next();
                  var10012 = String.contains(PlayerRelation.username());

                  while (var10012 != 0) {
                     var10012 = 2 ^ 3;
                     int var10014 = 2 ^ 3;
                     if (var4 == 0) {
                        break label109;
                     }
                  }
               }

               if (var10012 == 0) {
                  return;
               }
            }

            var10005 = var12.field_0421;
            Boolean var10006 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         label95:
         if (var4 == 0) {
            if (var10005 != 0) {
               var10005 = var11;
               boolean var14 = String.contains(org.rusherhack.client.impl.RusherhackImpl38.U("N~U?TzWjClRzB?Rp\u0006kCsCoImR"));
               if (var4 != 0) {
                  break label95;
               }

               if (var14) {
                  Boolean var10008 = (Boolean)Setting.getValue();
                  ClientPacketListener.sendCommand(Boolean.booleanValue() ? Animation.$("\u0016m\u0006x\fd") : org.rusherhack.client.impl.RusherhackImpl38.U("kV~E|CoR"));
                  return;
               }
            }

            var10005 = var12.Rusherhack$111;
            Boolean var15 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         if (var4 == 0) {
            if (var10005 == 0) {
               return;
            }

            var10005 = var11;
            String.contains(Animation.$("&h\u0007qBo\u0007l\u0017x\u0011iBo\u0007~\u0007t\u0014x\u0006=\u0004o\rp"));
         }

         if (var4 == 0) {
            if (var10005 == 0) {
               return;
            }

            int var16 = String.lastIndexOf(org.rusherhack.client.impl.RusherhackImpl38.U("\u0006"));
            int var10009 = 4 ^ 5;
            var16 += 4 ^ 5;
         }

         String var20;
         label78: {
            int var18 = String.length();
            int var22 = 4 ^ 5;
            var20 = String.charAt(var18 - (4 ^ 5));
            int var10010 = (int)f;
            boolean var23 = true;
            if (var4 == 0) {
               if (var20 != var10010) {
                  var20 = var11;
                  String.length();
                  break label78;
               }

               var20 = var11;
               var10010 = String.length();
               int var10013 = 3 >> 1;
            }

            var20 -= var10010;
         }

         String var5 = String.substring((int)var11, (int)var20);
         Boolean var21 = (Boolean)Setting.getValue();
         String var24;
         String var10011;
         if (Boolean.booleanValue()) {
            var10011 = Animation.$("By\u0007s\u001b=");
            var24 = var5;
         } else {
            var10011 = org.rusherhack.client.impl.RusherhackImpl38.U("?G|EzVk\u0006");
            var24 = var5;
         }

         String var8 = var24;
         String var9 = var10011;
         ClientPacketListener.sendCommand("duel" + var9 + var8);
      }
   }

   static {
      long var5 = keyCodec ^ 58357896040134L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 117447169872122534L;
      int var4 = (int)var0.doFinal(new byte[]{(byte)(var2 >>> 56), (byte)(var2 >>> 48), (byte)(var2 >>> 40), (byte)(var2 >>> 32), (byte)(var2 >>> 24), (byte)(var2 >>> 16), (byte)(var2 >>> 8), (byte)var2});
      long var7 = (((Object[])var4)[0] & 255L) << 56 | (((Object[])var4)[1] & 255L) << 48 | (((Object[])var4)[2] & 255L) << 40 | (((Object[])var4)[3] & 255L) << 32 | (((Object[])var4)[4] & 255L) << 24 | (((Object[])var4)[5] & 255L) << 16 | (((Object[])var4)[6] & 255L) << 8 | ((Object[])var4)[7] & 255L;
      int var10001 = -1;
      f = var7;
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }

   private static String keyCodec(byte[] var0) {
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
