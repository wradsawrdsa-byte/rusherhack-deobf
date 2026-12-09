package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_2596;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_5250;
import net.minecraft.class_9145;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.system.Colors;
import org.rusherhack.client.api.ui.window.view.RichTextView;
import org.rusherhack.core.command.exceptions.CommandException;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.logging.Logger;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;

public final class Module_1AAE58 extends ToggleableModule {
   private final BooleanSetting ɩ;
   private final BooleanSetting Rusherhack$52;
   private final BooleanSetting C_0258;
   private final BooleanSetting C_03DF;
   private final StringSetting Ӈ;
   private final StringSetting Game$5;
   private final BooleanSetting Rusherhack$156;
   public final HashMap<class_9145<?>, BooleanSetting> ɧ;
   private final BooleanSetting ClickableImpl;
   public static Module_1AAE58 ÿ;
   public final HashMap<class_9145<?>, BooleanSetting> C_0289;
   private final BooleanSetting Rusherhack$155;
   private Logger EventCancellableImpl16;
   private static final long a = 55606732190056L;
   private static final Map e = new HashMap(13);
   private static final long f;

   @Override
   public void onEnable() {
      Boolean var10001 = (Boolean)Setting.getValue();
      if (Boolean.booleanValue()) {
         GlobalsImpl14 var7 = new GlobalsImpl14();
         this.EventCancellableImpl16 = var7;
      }
   }

   @Subscribe(priority = -10001, ignoreCancelled = true)
   private void EntityTypeListSetting$4(EventPacket$Send var1) {
      GlobalsImpl15(EventPacket.getPacket());
   }

   private void Ѷ(String var1) {
      int var4;
      IFeatureConfigurable var10002;
      label41: {
         Module_1AAE58 var5 = this;
         int var10000 = AutoEat.Ō();
         class_5250 var15 = class_2561.method_43470(var1);
         var4 = var10000;
         Boolean var10001 = (Boolean)Setting.getValue();
         var10002 = Boolean.booleanValue();
         if (var4 == 0) {
            if (var10002 != false) {
               org.rusherhack.client.RusherhackImpl49.Rusherhack$138();
               RusherHackAPI.colors();
               Colors.primaryColor();
               Color var10007 = ColorSetting.getRealValue();
               int var10008 = Color.getRGB();
               int var10010 = (int)f;
               boolean var10012 = true;
               int var10011 = 3 ^ 3;
               boolean var10013 = true;
               int var10 = var10011;
               int var11 = var10010;
               class_2583 var12 = class_2583.field_24360;
               int var13 = var10008;
               NotificationManagerImpl.ClickableImpl((class_2561)var10007, var13, var12, var11, (var10 != 0));
            }

            var10002 = ResizeableWindowImpl3.RusherhackImpl17;
            ResizeableWindowImpl3.travelCommand();
            boolean var16 = true;
            int var14 = -1;
            RichTextView.add(var15, var14);
            if (var4 != 0) {
               break label41;
            }

            Boolean var10005 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         if (var10002 == false) {
            return;
         }

         var10002 = var5;
      }

      if (var4 != 0 || ((Module_1AAE58)var10002).EventCancellableImpl16 != null) {
         Logger.info(var1);
      }
   }

   @Override
   public boolean isListening() {
      int var3 = AutoEat.Rusherhack$107();
      boolean var10000 = super.isListening();
      if (var3 != 0) {
         if (var10000) {
            class_310 var4 = Globals.mc;
            boolean var10001 = class_310.method_1542();
            if (var3 == 0) {
               return (boolean)var4;
            }

            if (!var10001) {
               int var10003 = 4 ^ 5;
               return true ^ true;
            }
         }

         var10000 = false;
         boolean var10002 = true;
      }

      return var10000;
   }

   @Subscribe(priority = -1000, ignoreCancelled = true)
   private void Rusherhack$146(EventPacket$Receive var1) {
      int var4 = AutoEat.Rusherhack$107();
      Module_1AAE58 var12 = this;
      Boolean var10001 = (Boolean)Setting.getValue();
      if (Boolean.booleanValue()) {
         class_2596 var10 = EventPacket.getPacket();
         HashMap var10005 = HashMap.containsKey(class_2596.method_65080());
         if (var4 != 0) {
            if (var10005 == false) {
               return;
            }

            var10005 = var12.ɧ;
            BooleanSetting var10007 = (BooleanSetting)HashMap.get(class_2596.method_65080());
            Boolean var10008 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         if (var10005 != false) {
            Boolean var13 = (Boolean)Setting.getValue();
            boolean var9 = Boolean.booleanValue();
            String var11 = RusherhackImpl4.Բ((class_2596<?>)var13, var9);
            Ѷ(var11);
         }
      }
   }

   public void GlobalsImpl15(class_2596<?> var1) {
      int var4 = AutoEat.Ō();
      Module_1AAE58 var11 = this;
      Boolean var10001 = (Boolean)Setting.getValue();
      Object var10002 = Boolean.booleanValue();
      if (var4 == 0) {
         if (var10002 == 0) {
            return;
         }

         var10002 = var11;
         isListening();
      }

      if (var4 == 0) {
         if (var10002 == 0) {
            return;
         }

         var10002 = var11.C_0289;
         HashMap.containsKey(class_2596.method_65080());
      }

      if (var4 == 0) {
         if (var10002 == 0) {
            return;
         }

         var10002 = var11.C_0289;
         BooleanSetting var10004 = (BooleanSetting)HashMap.get(class_2596.method_65080());
         Boolean var10005 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var10002 != 0) {
         Boolean var12 = (Boolean)Setting.getValue();
         boolean var9 = Boolean.booleanValue();
         String var10 = RusherhackImpl4.Բ((class_2596<?>)var12, var9);
         Ѷ(var10);
      }
   }

   public Module_1AAE58() {
      Module_1AAE58 var4 = this;
      AutoEat.Ō();
      this(org.rusherhack.client.impl.render.RenderImpl7.C_022D("@~stuk\\pwxum"), CommandException.$("v}]a\u001a{TqU\u007fS|]2[|^2UgNuU{Tu\u001ab[qQwNa"), ModuleCategory.PLAYER);
      String var10006 = org.rusherhack.client.impl.render.RenderImpl7.C_022D("Iumrpcz");
      int var10009 = 2 ^ 3;
      var4.ClickableImpl = new BooleanSetting(var10006, true ^ true);
      String var10005 = CommandException.$("yz[fugNbOf");
      int var10008 = 3 >> 1;
      var4.Rusherhack$155 = new BooleanSetting(var10005, Boolean.valueOf((3 >> 1 != 0)));
      String var10004 = org.rusherhack.client.impl.render.RenderImpl7.C_022D("Vv|z_jdoek");
      int var24 = 2 & 5;
      boolean var10007 = true;
      (new BooleanSetting(var10004, Boolean.valueOf((var24 != 0)))).C_03DF = BooleanSetting.onChange(var1 -> {
         Module_1AAE58 var9 = this;
         if (ToggleableModule.isToggled()) {
            GlobalsImpl14 var8 = new GlobalsImpl14();
            var9.EventCancellableImpl16 = var8;
         }
      });
      Module_1AAE58 var3 = var4;
      String var10015 = CommandException.$("QV{_|NpUgTv");
      int var10016 = 3 ^ 3;
      int var10018 = 1;
      var4.ɩ = new BooleanSetting(var10015, Boolean.valueOf((var10016 != 0)));
      var10015 = org.rusherhack.client.impl.render.RenderImpl7.C_022D("Lumfzb}\u007fj~{");
      var10016 = 2 & 5;
      var10018 = true;
      var4.Rusherhack$52 = new BooleanSetting(var10015, Boolean.valueOf((var10016 != 0)));
      var10015 = CommandException.$("n}]uVw\u001aSV~");
      var10016 = 3 & 4;
      var10018 = true;
      var4.C_0258 = new Ǆ(var4, var10015, Boolean.valueOf((var10016 != 0)));
      String var10014 = org.rusherhack.client.impl.render.RenderImpl7.C_022D("Dpwx|z0^|s");
      int var36 = 3 ^ 3;
      int var10017 = 1;
      var4.Rusherhack$156 = new BooleanSetting$8(var4, var10014, Boolean.valueOf((var36 != 0)));
      var4.Ӈ = new StringSetting(CommandException.$("iw[`Yz"), "");
      var4.Game$5 = new StringSetting(org.rusherhack.client.impl.render.RenderImpl7.C_022D("Czqmsw"), "");
      var4.ɧ = new HashMap<>();
      var4.C_0289 = new HashMap<>();
      Object var12 = null;
      var4.EventCancellableImpl16 = (Logger)var12;
      ÿ = var4;
      boolean var21 = true;
      Setting[] var10002 = new Setting[3];
      boolean var22 = true;
      int var23 = 3 ^ 3;
      boolean var25 = true;
      var10002[var23] = var4.ClickableImpl;
      int var26 = 4 ^ 5;
      var10002[4 ^ 5] = var4.Rusherhack$155;
      boolean var27 = true;
      var10002[2] = var4.C_03DF;
      Module.registerSettings(var10002);
      HashMap.entrySet();
      Iterator var7 = Set.iterator();

      while (true) {
         if (Iterator.hasNext()) {
            Entry var5 = (Entry)Iterator.next();
            class_9145 var6 = (class_9145)Entry.getKey();
            new BooleanSetting$11();
            class_2960 var10011 = class_9145.comp_2231();
            String var10012 = class_2960.method_12832();
            int var37 = 4 ^ 5;
            this(var10011, var10012, true ^ true, var5);
            this = var4;
            Module_1AAE58 var14 = this;
            Module_1AAE58 var13 = var4;
            BooleanSetting.setVisibility(() -> var13.lambda$new$1(var14));
            HashMap.put(var6, this);
            int var30 = 5 >> 2;
            Setting[] var29 = new Setting[5 >> 2];
            boolean var31 = true;
            int var32 = 2 & 5;
            boolean var43 = true;
            var29[var32] = this;
            Setting.addSubSettings(var29);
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
            var10009 = 2;
            Setting.setParent(var4.ɩ);
            Setting.setParent(var4.ɩ);
            Setting.setParent(var4.Rusherhack$52);
            Setting.setParent(var4.Rusherhack$52);
            int var40 = 3 >> 2;
            var10017 = true;
            StringSetting.setShouldSerialize((var40 != 0));
            var10017 = 3 >> 2;
            int var52 = 1;
            BooleanSetting.setShouldSerialize((var10017 != 0));
            var52 = 3 >> 2;
            int var10021 = 1;
            StringSetting.setShouldSerialize((var52 != 0));
            var10021 = 3 & 4;
            boolean var10023 = true;
            BooleanSetting.setShouldSerialize((var10021 != 0));
            List var10025 = Setting.getSubSettings();
            int var10026 = 3 ^ 3;
            boolean var10028 = true;
            List.add(var10026, var4.C_0258);
            BooleanSetting var55 = ((Module_1AAE58)var10025).ɩ;
            Setting.getSubSettings();
            int var10027 = 5 >> 3;
            int var10029 = 1;
            List.add(var10027, var4.Ӈ);
            Setting.getSubSettings();
            var10029 = 3 & 4;
            boolean var10031 = true;
            List.add(var10029, var4.Rusherhack$156);
            Setting.getSubSettings();
            int var10030 = 3 ^ 3;
            boolean var10032 = true;
            List.add(var10030, var4.Game$5);
            int var57 = 1;
            Setting[] var56 = new Setting[var55];
            var57 = true;
            var57 = 3 ^ 3;
            int var61 = 1;
            var56[var57] = var4.ɩ;
            var61 = 2 ^ 3;
            var56[2 ^ 3] = var4.Rusherhack$52;
            Module.registerSettings(var56);
            break;
         }

         Entry var19 = (Entry)Iterator.next();
         class_9145 var20 = (class_9145)Entry.getKey();
         new BooleanSetting$6();
         class_2960 var33 = class_9145.comp_2231();
         var10015 = class_2960.method_12832();
         var10018 = 3 >> 1;
         this(var33, var10015, Boolean.valueOf((3 >> 1 != 0)), var19);
         this = var4;
         Module_1AAE58 var16 = this;
         Module_1AAE58 var15 = var4;
         BooleanSetting.setVisibility(() -> var15.lambda$new$2(var16));
         HashMap.put(var20, this);
         var10017 = 3 >> 1;
         Setting[] var39 = new Setting[3 >> 1];
         int var45 = 1;
         var45 = 5 >> 3;
         boolean var10019 = true;
         var39[var45] = this;
         Setting.addSubSettings(var39);
      } while (var3 == false);
   }

   static {
      long var5 = a ^ 76807081148133L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 7797332538091028261L;
      int var4 = (int)var0.doFinal(new byte[]{(byte)(var2 >>> 56), (byte)(var2 >>> 48), (byte)(var2 >>> 40), (byte)(var2 >>> 32), (byte)(var2 >>> 24), (byte)(var2 >>> 16), (byte)(var2 >>> 8), (byte)var2});
      long var7 = (((Object[])var4)[0] & 255L) << 56 | (((Object[])var4)[1] & 255L) << 48 | (((Object[])var4)[2] & 255L) << 40 | (((Object[])var4)[3] & 255L) << 32 | (((Object[])var4)[4] & 255L) << 24 | (((Object[])var4)[5] & 255L) << 16 | (((Object[])var4)[6] & 255L) << 8 | ((Object[])var4)[7] & 255L;
      int var10001 = -1;
      f = var7;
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
