package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import org.rusherhack.core.notification.type.Notification;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;

public enum C_01D6 {
   FIREWORK,
   BOOST,
   PACKET,
   CONTROL,
   PITCH_PILOT,
   OFF,
   BOUNCE;

   public final NumberSetting<Double> accelerationSpeed;
   public final NumberSetting<Double> accelerationMaxSpeed;
   public final BooleanSetting acceleration;
   private static final Map d = new HashMap(13);

   C_01D6(double var3, double var5) {
      int var7 = var2;
      C_01D6 var8 = this;
      this(var1, var7);
      String var10006 = Timer.$("\u000b[)]&]8Y>Q%V");
      String var10007 = Notification.$("\u001fF,\u0003,LxBxK1D0F*\u0003+S=F<\u0003>B+W=Q");
      int var10008 = 2 & 5;
      boolean var10010 = true;
      var8.acceleration = new BooleanSetting(var10006, var10007, Boolean.valueOf((var10008 != 0)));
      (new NumberSetting<Double>(Timer.$("k:]/\\"), Notification.$("b;@=O=Q9W1L6\u0003>B;W7Q"), var3, 0.01, 1.0)).accelerationSpeed = NumberSetting.incremental(
         0.1
      );
      (new NumberSetting<Double>(Timer.$("\u0007Y2k:]/\\"), var5, 1.0, 10.0)).accelerationMaxSpeed = NumberSetting.incremental(0.1);
      int var10005 = 1;
      Setting[] var10003 = new Setting[2];
      var10005 = true;
      var10005 = 2 & 5;
      boolean var11 = true;
      var10003[var10005] = var8.accelerationSpeed;
      int var12 = 3 & 5;
      var10003[3 & 5] = var8.accelerationMaxSpeed;
      Setting.addSubSettings(var10003);
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String var10002 = Notification.$("`\u0017m\fq\u0017o");
      int var10003 = 3 ^ 3;
      int var10005 = 1;
      CONTROL = new C_01D6(0.5, 2.3);
      var10002 = Timer.$("\fq\u0018}\u001dw\u0018s");
      var10005 = 3 >> 1;
      FIREWORK = new C_01D6(0.1, 2.0);
      var10002 = Notification.$("a\u0017l\u000bw");
      boolean var7 = true;
      BOOST = new C_01D6(0.1, 2.0);
      var10002 = Timer.$("\u001ay\ts\u000fl");
      var7 = true;
      PACKET = new C_01D6(1.0, 5.5);
      var10002 = Notification.$("\u001al\rm\u001bf");
      var7 = true;
      BOUNCE = new C_01D6(0.1, 2.0);
      var10002 = Timer.$("h\u0003l\tp\u0015h\u0003t\u0005l");
      var7 = true;
      PITCH_PILOT = new C_01D6(0.1, 2.0);
      var10002 = Notification.$("l\u001ee");
      var7 = true;
      OFF = new C_01D6(0.0, 0.0);
   }

   private static C_01D6[] Module_7C0FA7() {
      int var10002 = 1;
      C_01D6[] var10000 = new C_01D6[7];
      var10002 = true;
      var10002 = 3 >> 2;
      int var10004 = 1;
      var10000[var10002] = CONTROL;
      var10004 = 3 >> 1;
      var10000[3 >> 1] = FIREWORK;
      boolean var3 = true;
      var10000[2] = BOOST;
      var3 = true;
      var10000[3] = PACKET;
      var3 = true;
      var10000[4] = BOUNCE;
      var3 = true;
      var10000[5] = PITCH_PILOT;
      var3 = true;
      var10000[6] = OFF;
      return var10000;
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
