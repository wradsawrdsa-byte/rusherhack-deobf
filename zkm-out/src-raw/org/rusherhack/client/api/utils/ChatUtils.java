package org.rusherhack.client.api.utils;

import java.awt.Color;
import java.util.HashSet;
import java.util.List;
import net.minecraft.class_124;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_5250;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.system.Colors;
import org.rusherhack.client.api.system.INotificationManager;
import org.rusherhack.core.command.exceptions.CommandException;
import org.rusherhack.core.command.exceptions.DispatchException;

public final class ChatUtils implements Globals {
   public static final HashSet<String> REPLY_COMMANDS = new HashSet<>(
      List.of(DispatchException.$("\u0018"), CommandException.$("`_bVk"), DispatchException.$("\u0006"), CommandException.$("VsIf"))
   );
   public static final String SECTION_SIGN = "§";
   public static final HashSet<String> MESSAGE_COMMANDS = new HashSet<>(
      List.of(
         DispatchException.$("\u001d"),
         CommandException.$("\u007fIu"),
         DispatchException.$("6\u0007"),
         CommandException.$("f"),
         DispatchException.$("2\u000f*\u0006"),
         CommandException.$("eR{Ib_`"),
         DispatchException.$("\u0018"),
         CommandException.$("`_bVk"),
         DispatchException.$("\u0006"),
         CommandException.$("VsIf")
      )
   );

   public static void print(class_2561 var0) {
      RusherHackAPI.colors();
      Colors.primaryColor();
      ColorSetting.getRealValue();
      var0 = Color.getRGB();
      class_2583 var10005 = class_2583.field_24360;
      class_2583 var10006 = class_2583.method_36139((int)var0);
      int var10007 = 3 >> 2;
      boolean var10009 = true;
      int var8 = var10007;
      class_2583 var9 = var10006;
      class_2583 var10 = var10005;
      print(var0, (int)var10, var9, var8);
   }

   public static void print(String var0, class_2583 var1) {
      class_2583 var2 = var1;
      String var3 = var0;
      class_2561.method_43470(var3);
      print(class_5250.method_27696(var2));
   }

   public static String stripFormatting(String var0) {
      return class_124.method_539(var0);
   }

   public static void print(class_2561 var0, int var1, class_2583 var2, int var3) {
      int var13 = var3;
      class_2561 var14 = var0;
      RusherHackAPI.getNotificationManager();
      int var10 = var13;
      class_2583 var11 = var2;
      int var12 = var1;
      INotificationManager.chat(var14, var12, var11, var10);
   }

   public static void print(String var0) {
      class_2583 var7 = class_2583.field_24360;
      print(var0, var7);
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
