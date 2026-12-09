package org.rusherhack.client.impl;

import java.awt.Font;
import java.io.File;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.internal.EventRusherHack$PostInit;
import org.rusherhack.client.api.feature.command.arg.PlayerReference;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ModeSetting;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.ui.hud.HudHandlerBase;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.api.ui.panel.PanelHandlerBase;
import org.rusherhack.client.api.ui.theme.IThemeManager;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.locale.Language;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.OptionSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalResources;

public final class Module_A04050 extends Module {
   private static final boolean m;
   public static final File A;
   public static final String Module_406737;
   public final ModeSetting<Language> Module_BE0AEA;
   private final BooleanSetting Module_E23B24;
   private final HashMap<Language, Ԍ> ҏ;
   public static Module_A04050 FileOutput$2;
   private static final long a = 45492508339553L;
   private static final long f;
   private static final long g;

   public Module_A04050() {
      Module_A04050 var4 = this;
      this(PlayerReference.$("&\u0007\u0004\u0001\u001f\u0007\r\u0003"), RusherhackImpl25.C_0121("\u0016h;a<` u0'!o0'9f;` f2buh3'\u0007r&o0u\u001df6lrtun;s0u3f6b"), ModuleCategory.CLIENT);
      Rusherhack$6.ʋ();
      String var10004 = PlayerReference.$("&\u0007\u0004\u0001\u001f\u0007\r\u0003");
      Language var10005 = new Language(Locale.US);
      int var10006 = 3 >> 2;
      boolean var10008 = true;
      Language[] var19 = new Language[var10006];
      var10008 = true;
      (new ModeSetting<Language>(var10004, var10005, var19)).Module_BE0AEA = ModeSetting.onChange(var4::C_0503);
      Module_A04050 var3 = var4;
      String var15 = RusherhackImpl25.C_0121("\u0007b&h's\u0005f;b9t");
      var10006 = 3 & 4;
      var10008 = true;
      var4.Module_E23B24 = new BooleanSetting(var15, Boolean.valueOf((var10006 != 0)));
      var4.ҏ = new HashMap<>();
      FileOutput$2 = var4;
      File.mkdirs();

      try {
         CommandImpl5();
         HashMap.keySet();
         Iterator var13 = Set.iterator();

         while (true) {
            if (!Iterator.hasNext()) {
               OptionSetting.sort(Comparator.comparing(Language::getDisplayName));
               break;
            }

            Language var5 = (Language)Iterator.next();
            if (var3 == null) {
               break;
            }

            OptionSetting.addOption(var5);
         }
      } catch (Throwable var12) {
         Module.getLogger();
         String var10002 = PlayerReference.$(",\u0007\u0003\n\u000f\u0002J\u0012\u0005F\u0006\t\u000b\u0002J\n\u000b\b\r\u0013\u000b\u0001\u000f\u0015");
         int var16 = 3 >> 1;
         Object[] var10003 = new Object[3 >> 1];
         boolean var17 = true;
         int var18 = 5 >> 3;
         boolean var10007 = true;
         var10003[var18] = var12;
         Object[] var11 = var10003;
         ILog.error(var10002, var11);
         return;
      }

      label64: {
         int var10009 = HashMap.containsKey(Setting.getValue());
         if (var3 != null) {
            if (var10009) {
               break label64;
            }

            var10009 = 3 >> 2;
            boolean var10011 = true;
         }

         HashMap.keySet();
         Iterator var14 = Set.iterator();

         ModeSetting var10020;
         label43:
         while (true) {
            if (!Iterator.hasNext()) {
               break;
            }

            Language var6 = (Language)Iterator.next();
            Language.getName();
            String[] var10015 = String.split(RusherhackImpl25.C_0121("*"));
            int var10016 = 5 >> 3;
            boolean var10018 = true;
            String var24 = var10015[var10016];
            Language var10017 = (Language)Setting.getValue();
            Language.getName();
            String[] var10019 = String.split(PlayerReference.$("K"));
            var10020 = 3 & 4;
            boolean var10022 = true;
            int var25 = String.equalsIgnoreCase(var10019[var10020]);

            while (var25 != 0) {
               var25 = 3 & 5;
               var10020 = var4.Module_BE0AEA;
               Setting.setValue(var6);
               var10022 = true;
               if (var3 != null) {
                  break label43;
               }
            }
         }

         if (var10020 == 0) {
            Setting.setValue(new Language(Locale.US));
         }
      }

      int var10023 = 1;
      Setting[] var10021 = new Setting[2];
      var10023 = true;
      var10023 = 5 >> 3;
      int var10025 = 1;
      var10021[var10023] = var4.Module_BE0AEA;
      var10025 = 3 & 5;
      var10021[3 & 5] = var4.Module_E23B24;
      Module.registerSettings(var10021);
   }

   private void I(Language var1) {
      LocalResources.loadLanguage(var1);
   }

   private File Ǥ(Language var1) {
      Language var2 = var1;
      File var10001 = new File();
      this(var2, Language.getName() + ".lang");
      return var10001;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   // $VF: Irreducible bytecode was duplicated to produce valid code
   private void C_0503(Language var1) {
      Setting[] var4;
      label187: {
         var4 = Rusherhack$6.ʋ();
         if (var4 != null) {
            if (HashMap.isEmpty()) {
               return;
            }

            try {
               ;
            } catch (Exception var15) {
               Module.getLogger();
               PlayerReference.$(" \u000b\u000f\u0006\u0003\u000eF\u001e\tJ\n\u0005\u0007\u000eF\u0006\u0007\u0004\u0001\u001f\u0007\r\u0003J\u001dZ\u001b");
               int var10005 = 1;
               Object[] var10003 = new Object[2];
               var10005 = true;
               var10005 = 5 >> 3;
               boolean var10007 = true;
               ((Object[])var10005)[var1] = (int)Language.getDisplayName();
               int var10008 = 3 >> 1;
               var10003[3 >> 1] = var15;
               Object[] var13 = var10003;
               ILog.error((String)var10003, var13);
               break label187;
            }
         }

         try {
            I(var1);
         } catch (Exception var14) {
            Module.getLogger();
            PlayerReference.$(" \u000b\u000f\u0006\u0003\u000eF\u001e\tJ\n\u0005\u0007\u000eF\u0006\u0007\u0004\u0001\u001f\u0007\r\u0003J\u001dZ\u001b");
            int var29 = 1;
            Object[] var26 = new Object[2];
            var29 = true;
            var29 = 5 >> 3;
            boolean var32 = true;
            ((Object[])var29)[var1] = (int)Language.getDisplayName();
            int var33 = 3 >> 1;
            var26[3 >> 1] = var14;
            Object[] var25 = var26;
            ILog.error((String)var26, var25);
         }
      }

      boolean var10010;
      label201: {
         org.rusherhack.client.impl.render.NamedImpl var16;
         if ((var4 == null || Module_704912.ը != null) && (var4 == null || ToggleableModule.isToggled()) && (var4 == null || (var16 = Module_704912.Rusherhack$101()) != null)) {
            Font var6 = org.rusherhack.client.impl.render.NamedImpl.GlobalsImpl5();
            Language.getLocale();
            Locale.getDisplayLanguage(Language.getLocale());
            int var7;
            int var19 = ((Object[])(var7 = (int)String.toCharArray())).length;
            Font var10009 = 3 >> 2;
            boolean var10011 = true;
            Font var8 = var10009;

            while (var10009 < var19) {
               var10009 = var6;
               var10010 = Font.canDisplay((char)((Object[])var7)[var8]);
               if (var4 == null) {
                  break label201;
               }

               if (var4 != null) {
                  if (!var10010) {
                     ToggleableModule.toggle();
                     if (var4 != null) {
                        break;
                     }
                  }

                  var8++;
               }
            }
         }

         IThemeManager var34 = RusherHackAPI.getThemeManager();
         if (var4 != null) {
            if (var34 == null) {
               return;
            }

            Setting.getValue();
         }

         var10010 = Boolean.booleanValue();
      }

      if (var10010) {
         label194: {
            RusherHackAPI.getThemeManager();
            if (var4 != null) {
               if (IThemeManager.getClickGuiHandler() != null) {
                  RusherHackAPI.getThemeManager();
                  IThemeManager.getClickGuiHandler();
                  PanelHandlerBase.getElements();
                  Iterator var17 = List.iterator();

                  while (true) {
                     if (!Iterator.hasNext()) {
                        RusherHackAPI.getThemeManager();
                        break;
                     }

                     ElementBase var20;
                     ElementBase var10016 = var20 = (ElementBase)Iterator.next();
                     if (var4 != null) {
                        boolean var36 = var10016 instanceof PanelBase;
                        if (var4 == null) {
                           if (!var36) {
                              return;
                           }
                           break label194;
                        }

                        if (!var36) {
                           continue;
                        }

                        var10016 = var20;
                     }

                     PanelBase var22 = (PanelBase)var10016;
                     PanelBase.sort();
                     if (var4 == null) {
                        RusherHackAPI.getThemeManager();
                        break;
                     }
                  }
               } else {
                  RusherHackAPI.getThemeManager();
               }
            }

            HudHandlerBase var35 = IThemeManager.getHudHandler();
            if (var4 != null) {
               if (var35 == null) {
                  return;
               }

               RusherHackAPI.getThemeManager();
               IThemeManager.getHudHandler();
            }

            PanelHandlerBase var10012 = HudHandlerBase.getHudManagerPanel();
            if (var4 != null) {
               if (var10012 == null) {
                  return;
               }

               RusherHackAPI.getThemeManager();
               IThemeManager.getHudHandler();
               HudHandlerBase.getHudManagerPanel();
            }

            PanelHandlerBase.getElements();
            Iterator var18 = List.iterator();
            if (!Iterator.hasNext()) {
               return;
            }
         }

         do {
            ElementBase var21;
            ElementBase var37 = var21 = (ElementBase)Iterator.next();
            if (var4 != null) {
               if (var37 instanceof PanelBase) {
                  PanelBase var23 = (PanelBase)var21;
                  PanelBase.sort();
                  if (var4 == null) {
                     break;
                  }
               }
            } else {
               PanelBase var24 = (PanelBase)var37;
               PanelBase.sort();
               if (var4 == null) {
                  break;
               }
            }
         } while (Iterator.hasNext());
      }
   }

   static {
      long var19 = a ^ 56880137155035L;
      Cipher var5;
      Cipher var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var19 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var6 = 1; var6 < 8; var6++) {
         var10003[var6] = (byte)(var19 << var6 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var7 = 6355631686278632908L;
      int var9 = (int)var5.doFinal(new byte[]{(byte)(var7 >>> 56), (byte)(var7 >>> 48), (byte)(var7 >>> 40), (byte)(var7 >>> 32), (byte)(var7 >>> 24), (byte)(var7 >>> 16), (byte)(var7 >>> 8), (byte)var7});
      long var29 = (((Object[])var9)[0] & 255L) << 56 | (((Object[])var9)[1] & 255L) << 48 | (((Object[])var9)[2] & 255L) << 40 | (((Object[])var9)[3] & 255L) << 32 | (((Object[])var9)[4] & 255L) << 24 | (((Object[])var9)[5] & 255L) << 16 | (((Object[])var9)[6] & 255L) << 8 | ((Object[])var9)[7] & 255L;
      int var10001 = -1;
      f = var29;
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var19 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var19 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = -7112649147079629961L;
      int var4 = (int)var0.doFinal(new byte[]{(byte)(var2 >>> 56), (byte)(var2 >>> 48), (byte)(var2 >>> 40), (byte)(var2 >>> 32), (byte)(var2 >>> 24), (byte)(var2 >>> 16), (byte)(var2 >>> 8), (byte)var2});
      long var31 = (((Object[])var4)[0] & 255L) << 56 | (((Object[])var4)[1] & 255L) << 48 | (((Object[])var4)[2] & 255L) << 40 | (((Object[])var4)[3] & 255L) << 32 | (((Object[])var4)[4] & 255L) << 24 | (((Object[])var4)[5] & 255L) << 16 | (((Object[])var4)[6] & 255L) << 8 | ((Object[])var4)[7] & 255L;
      var10001 = -1;
      g = var31;
      String var27 = PlayerReference.$("\u0018\u0013\u0019\u000e\u000f\u0014\u0002\u0007\t\rD\n\u0005\u0005\u000b\n\u000fH\b\n\u000f\u0003\u000e\u000f\u0004\u0001/\u0002\r\u0003");
      String var25 = RusherhackImpl25.C_0121("a4k&b");
      System.getProperty(var27, var25);
      m = String.equals(PlayerReference.$("\u001e\u0014\u001f\u0003"));
      Module_406737 = m ? RusherhackImpl25.C_0121("=s!w&=z(4w<)2n!o e{d:jzu0w:tzU t=b'C0q0k:w8b;szs'f;t9f!n:i&(6h;s0i!tzk4i28'b3:96ei") : "https://api.github.com/repos/RusherDevelopment/translations/contents/lang";
      RusherHackAPI.getPath();
      Path.resolve(PlayerReference.$("\u0005\u000b\u0005\u0002\u0003"));
      Path.resolve(RusherhackImpl25.C_0121("k4i2r4`0t"));
      A = Path.toFile();
   }

   private void CommandImpl5() {
      LocalResources.languages(this.ҏ);
   }

   @Subscribe
   private void C_03DA(EventRusherHack$PostInit var1) {
      Module_A04050 var10 = this;

      try {
         I((Language)Setting.getValue());
      } catch (Exception var9) {
         Module.getLogger();
         RusherhackImpl25.C_0121("A4n9b1'!huk:f1'9f;` f2bu|ez");
         int var10005 = 1;
         Object[] var10003 = new Object[2];
         var10005 = true;
         var10005 = 2 & 5;
         boolean var10007 = true;
         ((Object[])var10005)[var10.Module_BE0AEA] = (int)ModeSetting.getDisplayValue();
         int var10008 = 4 ^ 5;
         var10003[4 ^ 5] = var9;
         Object[] var8 = var10003;
         ILog.error((String)var10003, var8);
      }
   }

   private static Throwable a(Throwable var0) {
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
