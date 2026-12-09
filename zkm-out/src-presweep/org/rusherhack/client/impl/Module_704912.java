package org.rusherhack.client.impl;

import java.io.IOException;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.command.arg.ItemReference;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.setting.ModeSetting;
import org.rusherhack.client.api.system.Fonts;
import org.rusherhack.client.api.ui.hud.HudHandlerBase;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.client.impl.render.NamedImpl2;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.OptionSetting;
import org.rusherhack.core.setting.Setting;

public final class Module_704912 extends ToggleableModule implements Fonts {
   public static final NumberSetting<Integer> C_04D1 = NumberSetting.incremental(5.0);
   public final BooleanSetting JsonConfigurationImpl;
   public final BooleanSetting C_04A7;
   private final NumberSetting<Integer> ʨ;
   public static Module_704912 ը;
   public final BooleanSetting TextComponent$2;
   public final BooleanSetting M;
   public final BooleanSetting GlobalsImpl9;
   private static final boolean Ȉ = ShortListHudElementImpl7(
      PlayerMessage.$("\u00108\u0012o\u000e-\u00013\u00073\to\u000b \u00105\u0007/F3\r/\f$\u001ao+ \u00105\u0007/<$\u00105:$\u0006%\r3\r3")
   );
   public static final NumberSetting<Float> ListItemContent$5 = new NumberSetting<>(ItemReference.$("j\u001a]\u0004"), 0.5F, 0.0F, 1.0F);
   private final BooleanSetting Ԃ;
   private final NullSetting Ԅ;
   public final BooleanSetting ShortListHudElementImpl2;
   private final BooleanSetting NumberSetting$2;
   private final ModeSetting<NamedImpl2> ʲ;
   public static final NumberSetting<Integer> Ѱ;
   public static final NumberSetting<Float> ό = NumberSetting.incremental(0.1);
   private static final Map e = new HashMap(13);

   private static boolean ShortListHudElementImpl7(String var0) {
      boolean var10;
      try {
         Object var10001 = 3 & 4;
         boolean var10003 = true;
         ClassLoader var10005 = Class.getClassLoader();
         Class<Module_704912> var10004 = Module_704912.class;
         String var11 = db.a((String)var10001);
         ClassLoader var7 = var10005;
         Class<Module_704912> var8 = Module_704912.class;
         Class.forName(var11, (boolean)var8, var7);
         var10 = true;
      } catch (ClassNotFoundException var9) {
         int var10000 = 2 & 5;
         boolean var10002 = true;
         return (var10000 != 0);
      }

      return var10;
   }

   @Override
   public AbstractCommand createCommand() {
      return Ն();
   }

   static {
      String var10002 = PlayerMessage.$("\u0005\u00013\r\"\u001c(\u0007/");
      boolean var10005 = true;
      Integer var10003 = 45;
      int var10004 = 3 >> 2;
      int var10006 = 1;
      Integer var0 = var10004;
      boolean var10007 = true;
      new NumberSetting<>(var10002, var10003, var0, 360);
      new NumberSetting<>(ItemReference.$("l\u001f[\u0002I\u0018K\u0013"), 1.0F, 0.0F, 1.0F);
      String var1 = PlayerMessage.$("\u0000\u00041\u0000 ");
      var10007 = true;
      Integer var2 = 255;
      var10006 = 5 >> 3;
      boolean var10008 = true;
      Integer var4 = var10006;
      boolean var10009 = true;
      Ѱ = new NumberSetting<>(var1, var2, var4, 255);
   }

   @Override
   public void onEnable() {
      Setting[] var3 = Rusherhack$6.ʋ();
      if (var3 != null) {
         super.onEnable();
         if (!Ȉ) {
            return;
         }
      }

      NotificationType var10001 = NotificationType.WARNING;
      String var8 = ItemReference.$(
         "5]\u0005\\\u0019E0G\u0018\\VA\u0005\b\u0012A\u0005I\u0014D\u0013LV_\u001eA\u001aMVk\u0017P\u0002G\u0018\b\u001f[VD\u0019I\u0012M\u0012"
      );
      Module.sendNotification(var10001, var8);
   }

   private boolean Module_14C56F() {
      Setting[] var3 = Rusherhack$6.ʋ();
      if (ToggleableModule.isToggled() && !Ȉ) {
         int var4 = 5 >> 2;
         return (5 >> 2 != 0);
      } else {
         boolean var10003 = true;
         return false;
      }
   }

   private void Ǐ() {
      Module_704912 var3 = this;

      try {
         int var13 = 3 >> 1;
         ƛ((3 >> 1 != 0));
         org.rusherhack.client.RusherhackImpl49.Է();
         HudHandlerBase var14 = C_04A0.getHudHandler();
         int var8 = 4 ^ 5;
         var14.shouldResortLists = (var8 != 0);
      } catch (Exception var12) {
         ModeSetting var10002 = var3.ʲ;
         String var10003 = "Failed to set font: " + Setting.getName();
         int var9 = var3.ʲ.hashCode();
         String var10 = var10003;
         Module.sendNotification((NotificationType)var10002, var10, var9);
         Module.getLogger();
         PlayerMessage.$("\u0007\t(\u0004$\fa\u001c.H2\r5H'\u0007/\u001c{H:X<");
         int var10007 = 1;
         Object[] var10005 = new Object[2];
         var10007 = true;
         var10007 = 3 >> 2;
         boolean var10009 = true;
         ((Object[])var10007)[var3.ʲ] = (int)Setting.getName();
         int var10010 = 3 >> 1;
         var10005[3 >> 1] = var12;
         Object[] var11 = var10005;
         ILog.error((String)var10005, var11);
      }
   }

   @Override
   public IFontRenderer getCustomFontRenderer() {
      return org.rusherhack.client.impl.render.C_021A.CommandImpl14;
   }

   public org.rusherhack.client.impl.render.NamedImpl Rusherhack$101() {
      Setting[] var3 = Rusherhack$6.ʋ();
      Module_704912 var4 = this;
      NamedImpl2 var6;
      if ((var6 = (NamedImpl2)Setting.getValue()) == null) {
         return null;
      }

      Record var5;
      Object var10004;
      label103: {
         INamed var10003;
         var5 = null;
         Boolean var10002 = (Boolean)Setting.getValue();
         var10003 = Boolean.booleanValue();
         label98:
         if (var3 != null) {
            label96: {
               if (var10003 != false) {
                  var10003 = var4.NumberSetting$2;
                  var10004 = (Boolean)Setting.getValue();
                  boolean var10005 = Boolean.booleanValue();
                  if (var3 == null) {
                     break label98;
                  }

                  if (var10005) {
                     org.rusherhack.client.impl.render.NamedImpl var10006 = NamedImpl2.Module_5A0BAB();
                     if (var3 == null) {
                        break label96;
                     }

                     if (var10006 != null) {
                        var5 = NamedImpl2.Module_5A0BAB();
                        break label103;
                     }
                  }
               }

               var10003 = var4.Ԃ;
               Setting.getValue();
            }

            Boolean.booleanValue();
         }

         if (var3 != null) {
            label82: {
               if (var10003 != false) {
                  var10003 = var6;
                  var10004 = NamedImpl2.ė();
                  if (var3 == null) {
                     break label82;
                  }

                  if (var10004 != null) {
                     var10004 = var6;
                     var5 = NamedImpl2.ė();
                     break label103;
                  }
               }

               var10003 = var4.NumberSetting$2;
               Setting.getValue();
            }

            Boolean.booleanValue();
         }

         label74: {
            if (var10003 != false) {
               var10004 = NamedImpl2.BooleanSetting$8();
               if (var3 == null) {
                  break label74;
               }

               if (var10004 != null) {
                  var10004 = var6;
                  var5 = NamedImpl2.BooleanSetting$8();
                  break label103;
               }
            }

            var10004 = NamedImpl2.Ǜ();
         }

         label66: {
            if (var3 != null) {
               if (var10004 == null) {
                  break label66;
               }

               var10004 = var6;
               NamedImpl2.Ǜ();
            }

            var5 = (Record)var10004;
         }

         var10004 = var5;
      }

      if (var10004 == null) {
         var5 = NamedImpl2.C_00ED();
      }

      return var5;
   }

   public Module_704912() {
      Module_704912 var4 = this;
      this(ItemReference.$("k\u0003[\u0002G\u001bn\u0019F\u0002"), PlayerMessage.$("\u0002\u0000 \u0006&\ra:4\u001b)\r3  \u000b*O2H'\u0007/\u001ca\u001b$\u001c5\u0001/\u000f2"), ModuleCategory.CLIENT);
      String var10003 = ItemReference.$("n\u0019F\u0002");
      NamedImpl2 var10004 = org.rusherhack.client.impl.render.RenderImpl5.C_03B6(PlayerMessage.$("\u0017\r3\f \u0006 "));
      int var10005 = 5 >> 3;
      int var10007 = 1;
      NamedImpl2[] var15 = new NamedImpl2[var10005];
      var10007 = true;
      (new ModeSetting<NamedImpl2>(var10003, var10004, var15)).ʲ = ModeSetting.onChange(var4::Ǐ);
      Rusherhack$6.ʋ();
      String var14 = ItemReference.$("j\u0019D\u0012");
      var10005 = 3 >> 2;
      var10007 = true;
      new BooleanSetting(var14, Boolean.valueOf((var10005 != 0)));
      BooleanSetting.setVisibility(() -> {
         label51: {
            Setting[] var3x = Rusherhack$6.ʋ();
            Object var10001 = Setting.getValue();
            if (var3x != null) {
               if (var10001 == null) {
                  break label51;
               }

               Setting.getValue();
            }

            org.rusherhack.client.impl.render.NamedImpl var10002x = NamedImpl2.ė();
            if (var3x != null) {
               if (var10002x == null) {
                  break label51;
               }

               Setting.getValue();
            }

            boolean var10003x = Boolean.booleanValue();
            if (var3x == null) {
               return var10003x;
            }

            if (var10003x) {
               NamedImpl2 var10004x = (NamedImpl2)Setting.getValue();
               if (NamedImpl2.Module_5A0BAB() == null) {
                  break label51;
               }
            }

            boolean var10005x = true;
            return true;
         }

         boolean var10007x = true;
         return false;
      }).Ԃ = BooleanSetting.onChange(var4::Ǐ);
      String var10006 = PlayerMessage.$("!5\t-\u0001\"");
      var10007 = 3 >> 2;
      boolean var10009 = true;
      new BooleanSetting(var10006, Boolean.valueOf((var10007 != 0)));
      BooleanSetting.setVisibility(() -> {
         label51: {
            Setting[] var3x = Rusherhack$6.ʋ();
            Object var10001 = Setting.getValue();
            if (var3x != null) {
               if (var10001 == null) {
                  break label51;
               }

               Setting.getValue();
            }

            org.rusherhack.client.impl.render.NamedImpl var10002x = NamedImpl2.BooleanSetting$8();
            if (var3x != null) {
               if (var10002x == null) {
                  break label51;
               }

               Setting.getValue();
            }

            boolean var10003x = Boolean.booleanValue();
            if (var3x == null) {
               return var10003x;
            }

            if (var10003x) {
               NamedImpl2 var10004x = (NamedImpl2)Setting.getValue();
               if (NamedImpl2.Module_5A0BAB() == null) {
                  break label51;
               }
            }

            boolean var10005x = true;
            return true;
         }

         boolean var10007x = true;
         return false;
      }).NumberSetting$2 = BooleanSetting.onChange(var4::Ǐ);
      String var10008 = ItemReference.$("{\u001fR\u0013");
      boolean var10011 = true;
      Integer var26 = 18;
      int var10012 = 5 >> 2;
      Integer var10010 = 5 >> 2;
      int var10013 = 1;
      (new NumberSetting<Integer>(var10008, var26, var10010, 30)).ʨ = NumberSetting.onChange(var4::Ǐ);
      int var24 = 3 >> 1;
      var4.Ԅ = new NullSetting(PlayerMessage.$("\u0012\u0000 \f.\u001fa;$\u001c5\u0001/\u000f2"));
      String var10017 = ItemReference.$("k\u001aA\u0015C1]\u001f");
      int var10020 = 2 ^ 3;
      var4.GlobalsImpl9 = new BooleanSetting(var10017, true ^ true);
      String var10016 = PlayerMessage.$(";)\t%\u00076");
      int var10019 = 3 >> 1;
      var4.M = new BooleanSetting(var10016, Boolean.valueOf((3 >> 1 != 0)));
      String var10015 = ItemReference.$(">}2");
      int var10018 = 4 ^ 5;
      var4.JsonConfigurationImpl = new BooleanSetting(var10015, true ^ true);
      String var10014 = PlayerMessage.$(";)\t%\u00076");
      int var59 = 4 ^ 5;
      var4.TextComponent$2 = new BooleanSetting(var10014, true ^ true);
      String var34 = ItemReference.$("!A\u0018L\u0019_\u0005");
      int var53 = 4 ^ 5;
      var4.C_04A7 = new BooleanSetting(var34, true ^ true);
      String var31 = PlayerMessage.$(";)\t%\u00076");
      var10013 = 3 & 4;
      boolean var44 = true;
      var4.ShortListHudElementImpl2 = new BooleanSetting(var31, Boolean.valueOf((var10013 != 0)));
      boolean var27 = true;
      String[] var25 = new String[var24];
      boolean var28 = true;
      int var29 = 5 >> 3;
      boolean var32 = true;
      var25[var29] = ItemReference.$("n\u0019F\u0002");
      Module.addAliases(var25);
      ը = var4;
      Module_704912 var3 = var4;
      org.rusherhack.client.impl.render.RenderImpl5.C_0104();
      Iterator var12 = Iterable.iterator();

      while (true) {
         if (!Iterator.hasNext()) {
            OptionSetting.sort(Comparator.comparing(NamedImpl2::getName));
            int var36 = 1;
            Setting[] var30 = new Setting[4];
            var36 = true;
            var36 = 3 >> 2;
            boolean var45 = true;
            var30[var36] = ListItemContent$5;
            int var46 = 4 ^ 5;
            var30[4 ^ 5] = C_04D1;
            boolean var47 = true;
            var30[2] = ό;
            boolean var48 = true;
            var30[3] = Ѱ;
            Setting.addSubSettings(var30);
            int var40 = 4 ^ 5;
            Setting[] var33 = new Setting[4 ^ 5];
            boolean var41 = true;
            int var42 = 5 >> 3;
            boolean var54 = true;
            var33[var42] = var4.M;
            Setting.addSubSettings(var33);
            int var49 = 4 ^ 5;
            Setting[] var39 = new Setting[4 ^ 5];
            boolean var50 = true;
            int var51 = 5 >> 3;
            boolean var60 = true;
            var39[var51] = var4.TextComponent$2;
            Setting.addSubSettings(var39);
            int var55 = 3 & 5;
            Setting[] var43 = new Setting[3 & 5];
            boolean var56 = true;
            int var57 = 5 >> 3;
            boolean var64 = true;
            var43[var57] = var4.ShortListHudElementImpl2;
            Setting.addSubSettings(var43);
            boolean var61 = true;
            Setting[] var52 = new Setting[8];
            boolean var62 = true;
            int var63 = 5 >> 3;
            int var66 = 1;
            var52[var63] = var4.ʲ;
            var66 = 5 >> 2;
            var52[5 >> 2] = var4.Ԃ;
            boolean var68 = true;
            var52[2] = var4.NumberSetting$2;
            var68 = true;
            var52[3] = var4.ʨ;
            var68 = true;
            var52[4] = var4.Ԅ;
            var68 = true;
            var52[5] = var4.GlobalsImpl9;
            var68 = true;
            var52[6] = var4.JsonConfigurationImpl;
            var68 = true;
            var52[7] = var4.C_04A7;
            Module.registerSettings(var52);

            try {
               int var58 = 3 >> 2;
               var64 = true;
               ƛ((var58 != 0));
               break;
            } catch (IOException var11) {
               Module.getLogger();
               String var10002 = PlayerMessage.$(
                  "\u0007\t(\u0004$\fa\u001c.H(\u0006(\u001c(\t-\u0001;\ra\u000b4\u001b5\u0007,H'\u0007/\u001ca\u001a$\u0006%\r3\r3"
               );
               var10005 = 2 ^ 3;
               Object[] var13 = new Object[2 ^ 3];
               int var18 = 1;
               var18 = 3 & 4;
               boolean var23 = true;
               var13[var18] = var11;
               Object[] var10 = var13;
               ILog.error(var10002, var10);
               return;
            }
         }

         NamedImpl2 var5 = (NamedImpl2)Iterator.next();
         if (var3 == null) {
            break;
         }

         OptionSetting.addOption(var5);
      }
   }

   @Override
   public IFontRenderer getClickGuiFontRenderer() {
      Setting[] var3 = Rusherhack$6.ʋ();
      if (var3 != null && Module_14C56F() && var3 != null) {
         Boolean var10002 = (Boolean)Setting.getValue();
         if (Boolean.booleanValue()) {
            return getCustomFontRenderer();
         }
      }

      return getVanillaFontRenderer();
   }

   @Override
   public IFontRenderer getFontRenderer() {
      Setting[] var3 = Rusherhack$6.ʋ();
      return var3 != null && Module_14C56F() ? getCustomFontRenderer() : getVanillaFontRenderer();
   }

   private void ƛ(boolean var1) {
      if (!Ȉ) {
         org.rusherhack.client.impl.render.NamedImpl var11;
         if ((var11 = Rusherhack$101()) == null) {
            if (var1) {
               throw new IllegalStateException(
                  ItemReference.$(
                     "n\u0017A\u001aM\u0012\b\u0002GVN\u001fF\u0012\b\u0015G\u0004Z\u0013K\u0002\b\u0010G\u0018\\VN\u0019ZVZ\u0013Y\u0003M\u0005\\\u0013LV\\\u000fX\u0013"
                  )
               );
            }
         } else {
            Integer var10004 = (Integer)Setting.getValue();
            int var9 = Integer.intValue();
            org.rusherhack.client.impl.render.FontRendererImpl2.Module_8C7096((org.rusherhack.client.impl.render.NamedImpl)var10004, var9);
            Integer var10007 = (Integer)Setting.getValue();
            int var10 = Integer.intValue();
            org.rusherhack.client.impl.render.C_021A.Ƀ((org.rusherhack.client.impl.render.NamedImpl)var10007, var10);
         }
      }
   }

   public ModuleCommand Ն() {
      return new Α(this, this);
   }

   @Override
   public IFontRenderer getWindowFontRenderer() {
      Setting[] var3 = Rusherhack$6.ʋ();
      if (var3 != null && Module_14C56F() && var3 != null) {
         Boolean var10002 = (Boolean)Setting.getValue();
         if (Boolean.booleanValue()) {
            return getCustomFontRenderer();
         }
      }

      return getVanillaFontRenderer();
   }

   @Override
   public IFontRenderer getHudFontRenderer() {
      Setting[] var3 = Rusherhack$6.ʋ();
      if (var3 != null && Module_14C56F() && var3 != null) {
         Boolean var10002 = (Boolean)Setting.getValue();
         if (Boolean.booleanValue()) {
            return getCustomFontRenderer();
         }
      }

      return getVanillaFontRenderer();
   }

   @Override
   public IFontRenderer getVanillaFontRenderer() {
      return org.rusherhack.client.impl.render.FontRendererImpl2.Module_F69270;
   }

   private static Exception a(Exception var0) {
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
