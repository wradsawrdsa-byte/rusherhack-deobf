package org.rusherhack.client.impl;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.class_151;
import net.minecraft.class_2596;
import net.minecraft.class_2960;
import net.minecraft.class_9145;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;

public final class s extends ToggleableModule {
   private final BooleanSetting RusherhackImpl39;
   public final HashMap<class_9145<?>, BooleanSetting> ArgImpl5;
   private final BooleanSetting C_0492;
   private final BooleanSetting PanelItemBaseImpl;
   public final HashMap<class_9145<?>, BooleanSetting> ResizeableWindowImpl3;
   private final BooleanSetting ր;
   public static s ConfigManagerImpl;
   private final BooleanSetting ƥ;
   private final StringSetting ӊ;
   private final StringSetting Ě;
   private static final Map e = new HashMap(13);

   public s() {
      s var4 = this;
      RusherhackImpl33.RusherhackImpl10();
      int var10001 = 3 >> 1;
      this(org.rusherhack.client.impl.RusherhackImpl38.U("^HkOOG|MzR"), Animation.$("#q\u000er\u0015nBd\rhBi\r=\u0001|\f~\u0007qB~\u0007o\u0016|\u000bsBm\u0003~\tx\u0016n"), ModuleCategory.MISC);
      String var10020 = org.rusherhack.client.impl.RusherhackImpl38.U("bzDjA");
      int var10021 = 3 >> 2;
      int var10023 = 1;
      var4.RusherhackImpl39 = new BooleanSetting(var10020, Boolean.valueOf((var10021 != 0)));
      String var10019 = Animation.$("^\u000et\u0007s\u0016\u007f\rh\fy");
      int var28 = 3 ^ 3;
      int var10022 = 1;
      var4.ր = new BooleanSetting(var10019, Boolean.valueOf((var28 != 0)));
      String var10018 = org.rusherhack.client.impl.RusherhackImpl38.U("uzTiCmDpSqB");
      int var25 = 3 & 4;
      boolean var34 = true;
      var4.C_0492 = new BooleanSetting(var10018, Boolean.valueOf((var25 != 0)));
      var10018 = Animation.$("6r\u0005z\u000exB\\\u000eq");
      int var26 = 3 ^ 3;
      var34 = true;
      var4.ƥ = new Ӫ(var4, var10018, Boolean.valueOf((var26 != 0)));
      String var10017 = org.rusherhack.client.impl.RusherhackImpl38.U("KIxAsC?gsJ");
      int var21 = 2 & 5;
      boolean var29 = true;
      var4.PanelItemBaseImpl = new BooleanSetting$7(var4, var10017, Boolean.valueOf((var21 != 0)));
      var4.Ě = new StringSetting(Animation.$("1x\u0003o\u0001u"), "");
      var4.ӊ = new StringSetting(org.rusherhack.client.impl.RusherhackImpl38.U("LC~T|N"), "");
      var4.ResizeableWindowImpl3 = new HashMap<>();
      var4.ArgImpl5 = new HashMap<>();
      ConfigManagerImpl = var4;
      Setting.setParent(var4.ր);
      Setting.setParent(var4.ր);
      Setting.setParent(var4.C_0492);
      Setting.setParent(var4.C_0492);
      int var10008 = 3 ^ 3;
      int var10010 = 1;
      StringSetting.setShouldSerialize((var10008 != 0));
      var10010 = 3 >> 2;
      int var10012 = 1;
      BooleanSetting.setShouldSerialize((var10010 != 0));
      var10012 = 3 & 4;
      int var10014 = 1;
      StringSetting.setShouldSerialize((var10012 != 0));
      var10014 = 5 >> 3;
      boolean var10016 = true;
      BooleanSetting.setShouldSerialize((var10014 != 0));
      BooleanSetting var19 = var4.ր;
      List var22 = Setting.getSubSettings();
      int var27 = 2 & 5;
      var34 = true;
      List.add(var27, var4.ƥ);
      BooleanSetting var23 = ((s)var22).ր;
      Setting.getSubSettings();
      int var30 = 5 >> 3;
      var10022 = true;
      List.add(var30, var4.Ě);
      Setting.getSubSettings();
      var10022 = 3 ^ 3;
      boolean var10024 = true;
      List.add(var10022, var4.PanelItemBaseImpl);
      Setting.getSubSettings();
      var10023 = 3 & 4;
      boolean var10025 = true;
      List.add(var10023, var4.ӊ);
      boolean var31 = true;
      Setting[] var24 = new Setting[var23];
      boolean var32 = true;
      int var33 = 3 ^ 3;
      boolean var39 = true;
      var24[var33] = var4.RusherhackImpl39;
      Module.registerSettings(var24);
      BooleanSetting var3 = var19;
      HashMap.entrySet();
      Iterator var7 = Set.iterator();

      while (true) {
         if (Iterator.hasNext()) {
            Entry var5 = (Entry)Iterator.next();
            class_9145 var6 = (class_9145)Entry.getKey();
            new Ȁ();
            class_2960 var10026 = class_9145.comp_2231();
            String var10027 = class_2960.method_12832();
            int var10028 = 2 & 5;
            boolean var10030 = true;
            this(var10026, var10027, Boolean.valueOf((var10028 != 0)), var5);
            this = var4;
            s var9 = this;
            s var8 = var4;
            BooleanSetting.setVisibility(() -> var8.lambda$new$0(var9));
            HashMap.put(var6, this);
            int var10029 = 3 >> 1;
            Setting[] var45 = new Setting[3 >> 1];
            int var48 = 1;
            var48 = 3 & 4;
            boolean var10031 = true;
            var45[var48] = this;
            Setting.addSubSettings(var45);
            if (var3 == false) {
               continue;
            }
            break;
         }

         HashMap.entrySet();
         Set.iterator();
         break;
      }

      do {
         if (!Iterator.hasNext()) {
            org.rusherhack.client.RusherhackImpl37.Մ(() -> {
               Setting.getSubSettings();
               List.sort(Comparator.comparing(Setting::getDisplayName));
               Setting.getSubSettings();
               List.sort(Comparator.comparing(Setting::getDisplayName));
            });
            int var42 = 1;
            Setting[] var41 = new Setting[2];
            var42 = true;
            var42 = 3 ^ 3;
            int var46 = 1;
            var41[var42] = var4.ր;
            var46 = 5 >> 2;
            var41[5 >> 2] = var4.C_0492;
            Module.registerSettings(var41);
            break;
         }

         Entry var14 = (Entry)Iterator.next();
         class_9145 var15 = (class_9145)Entry.getKey();
         new Rusherhack$68();
         class_2960 var50 = class_9145.comp_2231();
         String var51 = class_2960.method_12832();
         int var53 = 5 >> 3;
         boolean var10033 = true;
         this(var50, var51, Boolean.valueOf((var53 != 0)), var14);
         this = var4;
         s var11 = this;
         s var10 = var4;
         BooleanSetting.setVisibility(() -> var10.lambda$new$1(var11));
         HashMap.put(var15, this);
         int var10032 = 4 ^ 5;
         Setting[] var52 = new Setting[4 ^ 5];
         int var54 = 1;
         var54 = 5 >> 3;
         boolean var10034 = true;
         var52[var54] = this;
         Setting.addSubSettings(var52);
      } while (var3 == false);
   }

   @Subscribe
   private void C_00AA(EventPacket$Send var1) {
      int var4 = RusherhackImpl33.Ӆ();
      s var5 = this;
      Boolean var10001 = (Boolean)Setting.getValue();
      if (Boolean.booleanValue()) {
         class_2596 var6 = EventPacket.getPacket();
         Object var10005 = HashMap.containsKey(class_2596.method_65080());
         if (var4 != 0) {
            if (var10005 == 0) {
               return;
            }

            var10005 = var5.ArgImpl5;
            BooleanSetting var10007 = (BooleanSetting)HashMap.get(class_2596.method_65080());
            Boolean var10008 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         if (var4 != 0) {
            if (var10005 == 0) {
               return;
            }

            var10005 = var5.RusherhackImpl39;
            Boolean var10006 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         if (var10005 != 0) {
            class_2596.method_65080();
            ChatUtils.print("Cancelled " + class_9145.comp_2231());
         }

         int var7 = 5 >> 2;
         EventCancellable.setCancelled((5 >> 2 != 0));
      }
   }

   @Subscribe
   private void Rusherhack$161(EventPacket$Receive var1) {
      int var4 = RusherhackImpl33.RusherhackImpl10();
      s var5 = this;
      Boolean var10001 = (Boolean)Setting.getValue();
      if (Boolean.booleanValue()) {
         class_2596 var6 = EventPacket.getPacket();
         Object var10005 = HashMap.containsKey(class_2596.method_65080());
         if (var4 == 0) {
            if (var10005 == 0) {
               return;
            }

            var10005 = var5.ResizeableWindowImpl3;
            BooleanSetting var10007 = (BooleanSetting)HashMap.get(class_2596.method_65080());
            Boolean var10008 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         if (var4 == 0) {
            if (var10005 == 0) {
               return;
            }

            var10005 = var5.RusherhackImpl39;
            Boolean var10006 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         if (var10005 != 0) {
            class_2596.method_65080();
            ChatUtils.print("Cancelled " + class_9145.comp_2231());
         }

         int var7 = 2 ^ 3;
         EventCancellable.setCancelled(true ^ true);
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
