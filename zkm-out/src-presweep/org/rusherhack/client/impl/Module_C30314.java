package org.rusherhack.client.impl;

import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.class_151;
import net.minecraft.class_3928;
import net.minecraft.class_412;
import net.minecraft.class_418;
import net.minecraft.class_419;
import net.minecraft.class_424;
import net.minecraft.class_429;
import net.minecraft.class_433;
import net.minecraft.class_435;
import net.minecraft.class_442;
import net.minecraft.class_4667;
import net.minecraft.class_500;
import net.minecraft.class_526;
import net.minecraft.class_6599;
import net.minecraft.class_7534;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.internal.EventKeybindPress;
import org.rusherhack.client.api.events.internal.EventRusherHack$PostInit;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.theme.ITheme;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;

public final class Module_C30314 extends Module {
   public final StringSetting ő;
   private final BooleanSetting Module_83DB6A;
   public final StringSetting C_057F;
   public static Module_C30314 PopupWindow$2;
   public final StringSetting NotificationManagerImpl = StringSetting.onChange(var0 -> {
      String var5x = var0;
      Rusherhack$6.ʋ();
      C_04A0 var4x = org.rusherhack.client.RusherhackImpl49.Է();
      Set var10003 = C_04A0.P();
      Iterator var7 = Set.iterator();
      Set var3x = var10003;

      label19:
      while (Iterator.hasNext()) {
         Object var10005 = Iterator.next();

         ITheme var6;
         do {
            var10005 = var6 = (ITheme)var10005;
            INamed.getName();
            if (!String.equalsIgnoreCase(var5x)) {
               continue label19;
            }
         } while (var3x == null);

         C_04A0.CommandImpl18(var6);
         return;
      }
   });
   private static final Map e = new HashMap(13);

   @Subscribe(stage = Stage.PRE)
   private void ӂ(EventKeybindPress var1) {
      Setting[] var4 = Rusherhack$6.ʋ();
      Boolean var10001 = (Boolean)Setting.getValue();
      boolean var10002 = Boolean.booleanValue();
      if (var4 != null) {
         if (!var10002) {
            return;
         }

         var10002 = Globals.mc.field_1755 instanceof class_442;
      }

      label194: {
         if (var4 != null) {
            if (var10002) {
               break label194;
            }

            var10002 = Globals.mc.field_1755 instanceof class_429;
         }

         if (var4 != null) {
            if (var10002) {
               break label194;
            }

            var10002 = Globals.mc.field_1755 instanceof class_4667;
         }

         label179:
         if (var4 != null) {
            if (var10002) {
               var10002 = Globals.mc.field_1755 instanceof class_6599;
               if (var4 == null) {
                  break label179;
               }

               if (!var10002) {
                  break label194;
               }
            }

            var10002 = Globals.mc.field_1755 instanceof class_433;
         }

         if (var4 != null) {
            if (var10002) {
               break label194;
            }

            var10002 = Globals.mc.field_1755 instanceof class_435;
         }

         if (var4 != null) {
            if (var10002) {
               break label194;
            }

            var10002 = Globals.mc.field_1755 instanceof class_3928;
         }

         if (var4 != null) {
            if (var10002) {
               break label194;
            }

            var10002 = Globals.mc.field_1755 instanceof class_7534;
         }

         if (var4 != null) {
            if (var10002) {
               break label194;
            }

            var10002 = Globals.mc.field_1755 instanceof class_424;
         }

         if (var4 != null) {
            if (var10002) {
               break label194;
            }

            var10002 = Globals.mc.field_1755 instanceof class_419;
         }

         if (var4 != null) {
            if (var10002) {
               break label194;
            }

            var10002 = Globals.mc.field_1755 instanceof class_418;
         }

         if (var4 != null) {
            if (var10002) {
               break label194;
            }

            var10002 = Globals.mc.field_1755 instanceof class_412;
         }

         if (var4 != null) {
            if (var10002) {
               break label194;
            }

            var10002 = Globals.mc.field_1755 instanceof class_526;
         }

         if (var4 != null) {
            if (var10002) {
               break label194;
            }

            var10002 = Globals.mc.field_1755 instanceof class_500;
         }

         if (!var10002) {
            return;
         }
      }

      org.rusherhack.client.RusherhackImpl49.Module_A8B988();
      Object2ObjectMap var8 = BindManagerBase.getBindRegistry();
      EventKeybindPress var10006 = EventKeybindPress.doesMatch((IKey & IKey)Object2ObjectMap.get(Module_653C6C.Module_F6F54C));
      if (var4 != null) {
         if (var10006 != false) {
            ToggleableModule.onKeybindEvent();
            return;
         }

         var10006 = var1;
         EventKeybindPress.doesMatch((IKey & IKey)Object2ObjectMap.get(Module_D18B59.Module_8131F5));
      }

      if (var10006 != false) {
         ToggleableModule.onKeybindEvent();
      } else {
         org.rusherhack.client.RusherhackImpl49.FileOutput$2();
         Ǳ.getFeatures();
         Iterator var6 = Iterable.iterator();

         while (Iterator.hasNext()) {
            Window var7 = (Window)Iterator.next();

            while (EventKeybindPress.doesMatch((IKey & IKey)Object2ObjectMap.get(var7))) {
               ToggleableModule.onKeybindEvent();
               Window.onKeybindEvent();
               if (var4 != null) {
                  return;
               }
            }
         }
      }
   }

   @Subscribe(priority = 10)
   private void Module_3FE478(EventRusherHack$PostInit var1) {
      Setting[] var4 = Rusherhack$6.ʋ();
      Module_C30314 var5 = this;
      org.rusherhack.client.RusherhackImpl49.Է();
      C_04A0.P();
      Iterator var10 = Set.iterator();

      label51:
      while (Iterator.hasNext()) {
         ITheme var9 = (ITheme)Iterator.next();
         if (var4 != null && ITheme.getClickGuiHandler() != null) {
            int var10009 = 3 & 5;
            String[] var10007 = new String[3 & 5];
            int var14 = 1;
            var14 = 2 & 5;
            boolean var10011 = true;
            ((Object[])var14)[var9] = (int)INamed.getName();
            StringSetting.addOptions(var10007);
         }

         if (var4 != null && ITheme.getHudHandler() != null) {
            int var16 = 3 & 5;
            String[] var11 = new String[3 & 5];
            int var17 = 1;
            var17 = 3 ^ 3;
            boolean var22 = true;
            ((Object[])var17)[var9] = (int)INamed.getName();
            StringSetting.addOptions(var11);
         }

         if (ITheme.getWindowHandler() != null) {
            int var19 = 3 & 5;
            String[] var12 = new String[3 & 5];
            int var20 = 1;
            var20 = 3 ^ 3;
            boolean var23 = true;
            ((Object[])var20)[var9] = (int)INamed.getName();
            StringSetting.addOptions(var12);
         }

         К var13 = new К();
         this(var9, INamed.getName());
         К var6 = var13;
         IFeatureConfigurable.getSettings();
         Iterator var7 = List.iterator();

         while (Iterator.hasNext()) {
            Setting var8 = (Setting)Iterator.next();
            int var10014 = 3 & 5;
            Setting[] var10012 = new Setting[3 & 5];
            int var27 = 1;
            var27 = 5 >> 3;
            boolean var10016 = true;
            var10012[var27] = var8;
            Setting.addSubSettings(var10012);
            if (var4 == null) {
               continue label51;
            }
         }

         int var10013 = 3 >> 1;
         Setting[] var24 = new Setting[3 >> 1];
         int var25 = 1;
         var25 = 2 & 5;
         boolean var10015 = true;
         var24[var25] = var6;
         Module.registerSettings(var24);
         ITheme.initialize();
      }
   }

   public Module_C30314() {
      super(RusherhackImpl31.p("\u0016\"'''"), Á.Ӿ("\u0014(93%(;g#/2g;(8,w&9#w!2\";g8!w\u0015\"4?\"%\u000f6$<"), ModuleCategory.CLIENT);
      (new StringSetting(RusherhackImpl31.p("\n?&"), Á.Ӿ("\u0014+64$.4"))).ő = StringSetting.onChange(var0 -> {
         String var5x = var0;
         Rusherhack$6.ʋ();
         C_04A0 var4x = org.rusherhack.client.RusherhackImpl49.Է();
         Set var10003 = C_04A0.P();
         Iterator var7 = Set.iterator();
         Set var3x = var10003;

         label19:
         while (Iterator.hasNext()) {
            Object var10005 = Iterator.next();

            ITheme var6;
            do {
               var10005 = var6 = (ITheme)var10005;
               INamed.getName();
               if (!String.equalsIgnoreCase(var5x)) {
                  continue label19;
               }
            } while (var3x == null);

            C_04A0.RusherhackImpl10(var6);
            return;
         }
      });
      (new StringSetting(RusherhackImpl31.p("\u0015#,.-=1"), Á.Ӿ("\u0014+64$.4"))).C_057F = StringSetting.onChange(var0 -> {
         String var5x = var0;
         Rusherhack$6.ʋ();
         C_04A0 var4x = org.rusherhack.client.RusherhackImpl49.Է();
         Set var10003 = C_04A0.P();
         Iterator var7 = Set.iterator();
         Set var3x = var10003;

         label19:
         while (Iterator.hasNext()) {
            Object var10005 = Iterator.next();

            ITheme var6;
            do {
               var10005 = var6 = (ITheme)var10005;
               INamed.getName();
               if (!String.equalsIgnoreCase(var5x)) {
                  continue label19;
               }
            } while (var3x == null);

            C_04A0.C_0121(var6);
            return;
         }
      });
      String var10009 = RusherhackImpl31.p("\u00052/,\u000b,35\"'8'");
      String var10010 = Á.Ӿ("\u00063#$g#/2g6%>+>3.g#(w('\"9g#/2*2g\u0010\u0012\u001e4w!%(:g6).g$$%\"2)yg\u001212)w3?\"w*6.9g:\"92v");
      int var10013 = 3 >> 1;
      this.Module_83DB6A = new BooleanSetting(var10009, var10010, Boolean.valueOf((3 >> 1 != 0)));
      PopupWindow$2 = this;
      int var10006 = 1;
      Setting[] var10004 = new Setting[4];
      var10006 = true;
      var10006 = 3 >> 2;
      int var10008 = 1;
      var10004[var10006] = this.NotificationManagerImpl;
      var10008 = 3 & 5;
      var10004[3 & 5] = this.ő;
      boolean var4 = true;
      var10004[2] = this.C_057F;
      var4 = true;
      var10004[3] = this.Module_83DB6A;
      Module.registerSettings(var10004);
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
