package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_151;
import net.minecraft.class_310;
import net.minecraft.class_761;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Version;

public final class Module_CDEB30 extends ToggleableModule {
   public final BooleanSetting Rusherhack$43;
   public static Module_CDEB30 CommandImpl8 = null;
   private static final Map e = new HashMap(13);

   public Module_CDEB30() {
      super(Version.$(">\u0018\u0014\u0001:\u001f\u0011\n\u0010\u0019"), RusherhackImpl25.C_0121("\u0018f>b&'!o0'\"h'k1'7u<`=s"), ModuleCategory.RENDER);
      String var10002 = Version.$("#\u0011\n\u0010\u0019.\u0004\u000b\u0004\u0017\u0003");
      String var10003 = RusherhackImpl25.C_0121("\u0000t0tus=bui<`=suq<t<h;'%h!n:iub3a0d!)uR&b3r9'<aur&n;`ufut=f1b''%f6l");
      int var10004 = 3 >> 2;
      boolean var10006 = true;
      (new BooleanSetting(var10002, var10003, Boolean.valueOf((var10004 != 0)))).Rusherhack$43 = BooleanSetting.onChange(var1x -> {
         String var4x = Ͱ.Շ();
         if (!Boolean.booleanValue() && (var4x == null || Globals.mc.field_1724 != null)) {
            class_761.method_3279();
            int var10005 = 1;
            class_1297[] var10003x = new class_1297[2];
            var10005 = true;
            var10005 = 5 >> 3;
            boolean var10007 = true;
            ((Object[])var10005)[Globals.mc] = (int)class_310.method_1560();
            int var10008 = 3 >> 1;
            var10003x[3 >> 1] = Globals.mc.field_1724;
            Rusherhack$45(var10003x);
         }
      });
      int var1 = 3 & 5;
      CommandImpl8 = this;
      int var3 = 1;
      Setting[] var2 = new Setting[var1];
      var3 = true;
      var3 = 3 & 4;
      var10006 = true;
      var2[var3] = this.Rusherhack$43;
      Module.registerSettings(var2);
   }

   @Override
   public void onEnable() {
      String var3 = Ͱ.Շ();
      if (Globals.mc.field_1724 != null) {
         class_761.method_3279();
      }
   }

   private void Rusherhack$92(class_1309 var1) {
      String var4 = Ͱ.Շ();
      if (var4 != null && !class_1309.method_6059(class_1294.field_5925)) {
         boolean var10007 = true;
         boolean var10008 = true;
         class_1309.method_6092(new class_1293(class_1294.field_5925, -1, 255));
      }
   }

   private void Rusherhack$45(class_1297... var1) {
      String var10000 = Ͱ.Շ();
      class_1297[] var10;
      int var7 = (var10 = var1).length;
      String var4 = var10000;
      class_1309 var11 = 2 & 5;
      boolean var10002 = true;
      class_1309 var6 = var11;

      while (var11 < var7) {
         class_1297 var8;
         var11 = (var8 = var10[var6]) instanceof class_1309;
         if (var4 != null) {
            if (var11 != 0) {
               class_1309 var9;
               var11 = var9 = (class_1309)var8;
               boolean var10001 = class_1309.method_6059(class_1294.field_5925);
               if (var4 == null) {
                  continue;
               }

               if (var10001) {
                  class_1309.method_6112(class_1294.field_5925);
                  int var10003 = class_1293.method_5578();
                  if (var4 == null) {
                     continue;
                  }

                  boolean var10006 = true;
                  if (var10003 == 255) {
                     class_1309.method_6016(class_1294.field_5925);
                  }
               }
            }

            var11 = ++var6;
         }
      }
   }

   @Override
   public void onDisable() {
      String var3 = Ͱ.Շ();
      if (Globals.mc.field_1724 != null) {
         class_761.method_3279();
         int var10004 = 1;
         class_1297[] var10002 = new class_1297[2];
         var10004 = true;
         var10004 = 3 ^ 3;
         boolean var10006 = true;
         ((Object[])var10004)[Globals.mc] = (int)class_310.method_1560();
         int var10007 = 2 ^ 3;
         var10002[2 ^ 3] = Globals.mc.field_1724;
         Rusherhack$45(var10002);
      }
   }

   @Subscribe
   private void Rusherhack$97(EventUpdate var1) {
      String var4 = Ͱ.Շ();
      Boolean var10001 = (Boolean)Setting.getValue();
      if (Boolean.booleanValue()) {
         class_1297 var6;
         class_1297 var10003 = var6 = class_310.method_1560();
         if (var4 != null) {
            if (!(var10003 instanceof class_1309)) {
               return;
            }

            var10003 = var6;
         }

         class_1309 var7 = (class_1309)var10003;
         if (var4 != null) {
            Rusherhack$92(var7);
            if (class_1309.equals(Globals.mc.field_1724)) {
               return;
            }
         }

         Rusherhack$92(Globals.mc.field_1724);
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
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
