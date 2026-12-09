package org.rusherhack.client.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.StringJoiner;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1297;
import net.minecraft.class_1313;
import net.minecraft.class_151;
import net.minecraft.class_1511;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2596;
import net.minecraft.class_2824;
import net.minecraft.class_3532;
import net.minecraft.class_638;
import net.minecraft.class_9892;
import net.minecraft.class_1297.class_5529;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.packet.IMixinServerboundInteractPacket;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.world.EventEntity;
import org.rusherhack.client.api.events.world.EventEntity$Remove;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.notification.type.Notification;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;

public final class CommandImpl9 extends Command {
   public static final List<Rusherhack$130> ƫ;
   private static final long b = 121866087029808L;
   private static final Map g = new HashMap(13);
   private static final long h;

   static {
      long var5 = b ^ 62060927906537L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = -3519092769374648395L;
      int var4 = (int)var0.doFinal(new byte[]{(byte)(var2 >>> 56), (byte)(var2 >>> 48), (byte)(var2 >>> 40), (byte)(var2 >>> 32), (byte)(var2 >>> 24), (byte)(var2 >>> 16), (byte)(var2 >>> 8), (byte)var2});
      long var7 = (((Object[])var4)[0] & 255L) << 56 | (((Object[])var4)[1] & 255L) << 48 | (((Object[])var4)[2] & 255L) << 40 | (((Object[])var4)[3] & 255L) << 32 | (((Object[])var4)[4] & 255L) << 24 | (((Object[])var4)[5] & 255L) << 16 | (((Object[])var4)[6] & 255L) << 8 | ((Object[])var4)[7] & 255L;
      int var10001 = -1;
      h = var7;
      ƫ = new ArrayList<>();
   }

   @CommandExecutor
   private String Φ() {
      long var1 = b ^ 107189996576213L;
      CommandImpl9 var3 = this;
      if (List.isEmpty()) {
         Rusherhack$130 var10 = Х(Optional.empty());
         int var11 = 32023;
         long var10003 = 712880996457220522L ^ var1;
         Notification.$("\u001bQ=B,F<\u0003}P");
         int var10005 = 2 ^ 3;
         Object[] var12 = new Object[2 ^ 3];
         boolean var15 = true;
         var15 = (3 >> 2 != 0);
         boolean var10007 = true;
         ((Object[])var10)[Rusherhack$130.method_5477()] = class_2561.getString();
         Object var8 = var15;
         return String.format((String)var12, (Object[])var8);
      } else {
         RenderContext.$("\u0001o)o1o!*`y");
         int var10004 = 5 >> 2;
         Object[] var10002 = new Object[5 >> 2];
         boolean var13 = true;
         Object var14 = 3 ^ 3;
         boolean var10006 = true;
         ((Object[])À(Optional.empty()))[Rusherhack$130.method_5477()] = class_2561.getString();
         CommandImpl9 var9 = var3;
         return String.format((String)var14, (Object[])var9);
      }
   }

   @CommandExecutor(subCommand = "clear")
   private String Rusherhack$12() {
      List.removeIf(var0 -> {
         class_638.method_2945(Rusherhack$130.method_5628(), class_5529.field_26999);
         int var10004 = 3 >> 1;
         return (3 >> 1 != 0);
      });
      return RenderContext.$("I)o$x neL$a Z)k<o7y");
   }

   @CommandExecutor(subCommand = "add")
   @CommandExecutor$Argument("name")
   private String ÿ(Optional<String> var1) {
      Optional var9 = var1;
      CommandImpl9 var10 = this;
      Notification.$("\u001bQ=B,F<\u0003}P");
      int var10003 = 3 >> 1;
      Object[] var10001 = new Object[3 >> 1];
      boolean var11 = true;
      Object var12 = 5 >> 3;
      boolean var10005 = true;
      ((Object[])Х(var9))[Rusherhack$130.method_5477()] = class_2561.getString();
      CommandImpl9 var8 = var10;
      return String.format((String)var12, (Object[])var8);
   }

   @Subscribe
   private void Rusherhack$43(EventPacket$Send var1) {
      String var4 = Rusherhack$130.ɖ();
      class_2596 var7;
      class_2596 var10001 = var7 = EventPacket.getPacket();
      if (var4 != null) {
         if (!(var10001 instanceof class_2824)) {
            return;
         }

         var10001 = var7;
      }

      class_2824 var5 = (class_2824)var10001;
      Iterator var8 = List.iterator();

      label26:
      while (Iterator.hasNext()) {
         Object var10004 = Iterator.next();

         do {
            var10004 = (Rusherhack$130)var10004;
            Rusherhack$130.method_5628();
            if ((IMixinServerboundInteractPacket)var5 != IMixinServerboundInteractPacket.getEntityId()) {
               continue label26;
            }
         } while (var4 == null);

         int var10009 = 5 >> 2;
         EventCancellable.setCancelled((5 >> 2 != 0));
         return;
      }
   }

   @CommandExecutor(subCommand = "list")
   private String Module_CC334E() {
      StringJoiner var3 = new StringJoiner(Notification.$("t\u0003"));
      Iterator var6 = List.iterator();

      while (Iterator.hasNext()) {
         Rusherhack$130 var5 = (Rusherhack$130)Iterator.next();
         Rusherhack$130.method_5477();
         StringJoiner.add(class_2561.getString());
      }

      return "FakePlayers: " + var3;
   }

   private Rusherhack$130 Х(Optional<String> var1) {
      Optional var2 = var1;
      Rusherhack$130 var10001 = new Rusherhack$130();
      this(var2, Optional.orElse(Notification.$("\u001eB3F\bO9Z=Q")));
      Rusherhack$130 var3 = var10001;
      new Random();
      Rusherhack$130.method_5838(-Random.nextInt((int)h));
      class_638.method_53875(var3);
      List var10005 = ƫ;
      List.add(var3);
      return var10005;
   }

   @Subscribe
   private void ɴ(EventQuit var1) {
      List.clear();
   }

   @Subscribe
   private void C_0258(EventUpdate var1) {
      List.forEach(var0 -> {
         String var3 = Rusherhack$130.ɖ();
         EnumSetting var10000 = var0.Ǆ;
         if (var3 != null) {
            if (var0.Ǆ > 0) {
               int var10004 = 5 >> 2;
               int var22 = var0.Ǆ - (5 >> 2);
               var0.Ǆ = var22;
            }

            var10000 = Module_78B2C1.Rusherhack$46.C_0430;
            Ы var10001 = (Ы)Setting.getValue();
            Ы.equals(Ы.OFF);
         }

         label54: {
            if (var10000 == 0) {
               double var4;
               double var6;
               double var8;
               double var10;
               double var12;
               label51: {
                  var4 = var0.S.field_1352;
                  var6 = var0.S.field_1351;
                  var8 = var0.S.field_1350;
                  var10 = 0.0;
                  var12 = 0.0;
                  Ы var26 = (Ы)Setting.getValue();
                  EnumSetting var10002 = Ы.equals(Ы.CIRCLE);
                  if (var3 != null) {
                     if (var10002 != false) {
                        float var27 = var0.field_6012 / 80.0F;
                        double var25;
                        Math.cos(var25 = Math.toRadians((Float)Setting.getValue() * Float.floatValue() * 360.0F % 360.0F));
                        var10 = (Float)Setting.getValue() * Float.floatValue();
                        Math.sin(var25);
                        var12 = (Float)Setting.getValue() * Float.floatValue();
                        break label51;
                     }

                     var10002 = Module_78B2C1.Rusherhack$46.C_0430;
                     Ы var10003 = (Ы)Setting.getValue();
                     if (var3 == null) {
                        break label54;
                     }

                     Ы.equals(Ы.DIRECTION);
                  }

                  if (var10002 != false) {
                     Setting.getValue();
                     break label54;
                  }
               }

               Rusherhack$130.method_5814(var4 + var10, var6, var8 + var12);
            }

            return;
         }

         double var14 = Float.floatValue() / 4.0F;
         double var16 = Math.cos(Math.toRadians(Rusherhack$130.method_36454() + 90.0F)) * var14;
         var14 = Math.sin(Math.toRadians(Rusherhack$130.method_36454() + 90.0F)) * var14;
         class_1313 var10007 = class_1313.field_6308;
         class_243 var23 = new class_243(var16, 0.0, var14);
         Rusherhack$130.method_5784(var10007, var23);
      });
   }

   public CommandImpl9() {
      super(Notification.$(">B3F(O9Z=Q"), RenderContext.$("Y5k2d6*$*#k.oez)k<o7*,de~-oe}*x)n"));
      EventBus.subscribe(this);
   }

   @CommandExecutor(subCommand = {"del", "delete", "rm", "remove"})
   @CommandExecutor$Argument("name")
   private String URLConnection(Optional<String> var1) {
      Rusherhack$130 var11;
      if ((var11 = À(var1)) != null) {
         RenderContext.$("\u0001o)o1o!*`y");
         int var15 = 2 ^ 3;
         Object[] var12 = new Object[2 ^ 3];
         boolean var16 = true;
         var16 = ((2 & 5) != 0);
         boolean var18 = true;
         ((Object[])var11)[Rusherhack$130.method_5477()] = class_2561.getString();
         Object var9 = var16;
         return String.format((String)var12, (Object[])var9);
      } else {
         Notification.$("`7V4GxM7WxE1M<\u0003}P");
         int var10004 = 2 ^ 3;
         Object[] var10002 = new Object[2 ^ 3];
         int var13 = 1;
         var13 = 3 >> 2;
         boolean var10006 = true;
         ((Object[])var13)[var1] = (int)Optional.orElse(RenderContext.$("k+seL$a Z)k<o7ye~**7o(e3o"));
         Object[] var10 = var10002;
         return String.format((String)var10002, var10);
      }
   }

   @Subscribe
   private void ColorSetting$3(EventEntity$Remove var1) {
      String var4 = Rusherhack$130.ɖ();
      Boolean var10001 = (Boolean)Setting.getValue();
      if (Boolean.booleanValue()) {
         class_1297 var13;
         class_1297 var10003 = var13 = EventEntity.getEntity();
         if (var4 != null) {
            if (!(var10003 instanceof class_1511)) {
               return;
            }

            var10003 = var13;
         }

         class_1511 var24 = (class_1511)var10003;
         float var25 = 12.0F;
         double var6 = class_1511.method_23317();
         double var8 = class_1511.method_23318();
         double var10 = class_1511.method_23321();
         class_238 var26 = new class_238(
            class_3532.method_15357(var6 - 12.0 - 1.0),
            class_3532.method_15357(var8 - 12.0 - 1.0),
            class_3532.method_15357(var10 - 12.0 - 1.0),
            class_3532.method_15357(var6 + 12.0 + 1.0),
            class_3532.method_15357(var8 + 12.0 + 1.0),
            class_3532.method_15357(var10 + 12.0 + 1.0)
         );
         Iterator var12 = List.iterator();

         do {
            double var14;
            double var29;
            while (true) {
               if (!Iterator.hasNext()) {
                  return;
               }

               var23 = (Rusherhack$130)Iterator.next();
               if (var4 != null) {
                  Rusherhack$130.method_5829();
                  if (!class_238.method_994(var26)) {
                     continue;
                  }
               }

               double var34;
               Rusherhack$130 var10011 = (var34 = (var14 = Math.sqrt(Rusherhack$130.method_5707(class_1511.method_73189())) / 12.0) - 1.0) == 0.0 ? 0 : (var34 < 0.0 ? -1 : 1);
               if (var4 != null) {
                  if (!(var10011 <= 0)) {
                     continue;
                  }

                  var10011 = var23;
                  var29 = var6 = Rusherhack$130.method_23317() - var6;
                  var29 *= var29;
                  double var10014 = var8 = Rusherhack$130.method_23320() - var8;
                  double var10013 = var23 + var10014 * var10014;
                  double var10015 = var10 = Rusherhack$130.method_23321() - var10;
                  var10014 = Math.sqrt(var23 + var10015 * var10015);
                  if (var4 == null) {
                     break;
                  }

                  double var35;
                  int var33 = (var35 = var10014 - 0.0) == 0.0 ? 0 : (var35 < 0.0 ? -1 : 1);
               }

               if (var10011 != 0) {
                  class_243 var30 = class_1511.method_73189();
                  Rusherhack$130 var22 = var23;
                  var29 = class_9892.method_61731(var30, var22);
                  break;
               }
            }

            double var16 = var29;
            double var27;
            var29 = var27 = (1.0 - var14) * var16;
            float var28 = (int)((var29 * var29 + var27) / 2.0 * 7.0 * 12.0 + 1.0);
            Rusherhack$130.method_6032();
            Rusherhack$130.method_6033(var23 + Rusherhack$130.method_6067() - var28);
         } while (var4 != null);
      }
   }

   private Rusherhack$130 À(Optional<String> var1) {
      String var4 = Rusherhack$130.ɖ();
      if (List.isEmpty()) {
         return null;
      }

      label47: {
         var8 = null;
         if (var4 != null) {
            if (Optional.isPresent()) {
               Iterator var6 = List.iterator();

               label41:
               while (true) {
                  if (!Iterator.hasNext()) {
                     break label47;
                  }

                  Rusherhack$130 var7 = (Rusherhack$130)Iterator.next();

                  do {
                     Rusherhack$130.method_5477();
                     class_2561.getString();
                     if (!String.equalsIgnoreCase((String)Optional.get())) {
                        continue label41;
                     }
                  } while (var4 == null);

                  var8 = var7;
                  break label47;
               }
            }

            int var10003 = 3 >> 2;
            boolean var10005 = true;
            List.get(var10003);
         }

         var8 = (Rusherhack$130)var1;
      }

      Rusherhack$130 var10001 = var8;
      if (var4 != null) {
         if (var8 != null) {
            class_638.method_2945(Rusherhack$130.method_5628(), class_5529.field_26999);
            List.remove(var8);
         }

         var10001 = var8;
      }

      return var10001;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static String b(byte[] var0) {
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
