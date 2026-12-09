package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.world.entity.Entity;
import net.minecraft.IdentifierException;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundMoveVehiclePacket;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.class_2829;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.class_5911;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.command.exceptions.ValidationException;
import org.rusherhack.core.setting.Setting;

public final class CommandImpl4 extends Command {
   private static final Map g = new HashMap(13);

   public CommandImpl4() {
      super(RusherhackImpl25.C_0121("q6k<w"), PlayerMessage.$("\u0015\r-\r1\u00073\u001ca\u001e$\u001a5\u0001\"\t-\u00048"));
      int var10003 = 1;
      String[] var10001 = new String[3];
      var10003 = true;
      var10003 = 5 >> 3;
      int var10005 = 1;
      var10001[var10003] = RusherhackImpl25.C_0121("#b's<d4k!w");
      var10005 = 5 >> 2;
      var10001[5 >> 2] = PlayerMessage.$("\u001e$\u001a5\u0001\"\t-\u000b-\u00011");
      boolean var4 = true;
      var10001[2] = RusherhackImpl25.C_0121("#b's<d4k");
      AbstractCommand.addAliases(var10001);
   }

   @CommandExecutor
   @CommandExecutor$Argument("distance")
   public String member_01C4(double var1) {
      String var5 = oeaCommand.method_0287();
      Minecraft var10000 = Globals.mc;
      if (var5 != null) {
         if (Globals.mc.level == null) {
            throw new ValidationException(PlayerMessage.$("1.\u001da\u00054\u001b5H#\ra\u0001/E&\t,\ra\u001c.H4\u001b$H5\u0000(\u001ba\u000b.\u0005,\t/\fo"));
         }

         var10000 = Globals.mc;
      }

      LocalPlayer var17 = var10000.player;
      if (var5 != null) {
         if (var10000.player == null) {
            throw new ValidationException(PlayerMessage.$("1.\u001da\u00054\u001b5H#\ra\u0001/E&\t,\ra\u001c.H4\u001b$H5\u0000(\u001ba\u000b.\u0005,\t/\fo"));
         }

         var17 = Globals.mc.player;
         LocalPlayer.getVehicle();
      }

      Object var18;
      Entity var10001;
      if (var17 != null) {
         var18 = 3 & 5;
         var10001 = 3 & 5;
         int var10002 = 3 & 5;
      } else {
         var18 = 0;
         var10001 = 1;
         boolean var22 = true;
      }

      Object var7 = var18;
      if (var7 != 0) {
         var10001 = LocalPlayer.getVehicle();
      }

      label90: {
         var15 = var10001;
         var10001 = (Entity)var7;
         if (var5 != null) {
            if (var7 != 0) {
               var10001 = 20;
               boolean var23 = true;
               break label90;
            }

            var10001 = 10;
         }

         boolean var10003 = true;
      }

      int var8 = (int)var10001;
      var8 = (int)Math.ceil(Math.abs(var1 / (double)var8));
      ClientPacketListener var20 = 3 ^ 3;
      int var24 = 1;
      ClientPacketListener var9 = var20;

      label83: {
         label82: {
            while (true) {
               var24 = 5 >> 2;
               int var10005 = 5 >> 2;
               if (var20 < var8 - var24) {
                  var10001 = (Entity)var7;
                  if (var5 != null) {
                     label70: {
                        if (var7 != false) {
                           var20 = Globals.mc.player.connection;
                           new ServerboundMoveVehiclePacket();
                           Entity.position();
                           this(var15, Entity.getXRot(), (float)var15, Entity.onGround());
                           ClientPacketListener.send((Packet<?>)var15);
                           if (var5 != null) {
                              break label70;
                           }
                        }

                        var20 = Globals.mc.player.connection;
                        int var10006 = 4 ^ 5;
                        ClientPacketListener.send(new class_5911(true ^ true, Globals.mc.player.horizontalCollision));
                     }

                     var9++;
                     continue;
                  }
               } else {
                  var10001 = var15;
                  Entity.dP();
                  Entity.setPos(Entity.dR() + var1, (double)var15, Entity.dV());
                  if (var5 == null) {
                     break;
                  }
               }

               if (var10001 == false) {
                  break label82;
               }

               new ServerboundMoveVehiclePacket();
               Entity.position();
               this(var15, Entity.getXRot(), (float)var15, Entity.onGround());
               ClientPacketListener.send((Packet<?>)var15);
               break;
            }

            if (var5 != null) {
               break label83;
            }
         }

         new class_2829();
         Object var26 = Entity.dP();
         double var10007 = Entity.dR();
         double var10009 = Entity.dV();
         int var10012 = 2 ^ 3;
         this(var10007, (double)var15, var10009, true ^ true, Globals.mc.player.horizontalCollision);
         ClientPacketListener.send((Packet<?>)var26);
      }

      String var27 = RusherhackImpl25.C_0121("\u0001b9b%h's0cu~:ru\"&'7k:d>t");
      int var30 = 4 ^ 5;
      Object[] var29 = new Object[4 ^ 5];
      int var31 = 1;
      var31 = 3 & 4;
      boolean var10011 = true;
      var29[var31] = var1;
      Object[] var14 = var29;
      var27 = String.format(var27, var14);
      if (Setting.member_0509()) {
         oeaCommand.member_01C7("nvRnBc");
      }

      return var27;
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }

   private static String elementCodec(byte[] var0) {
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
