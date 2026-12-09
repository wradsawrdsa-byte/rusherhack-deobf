package org.rusherhack.client.impl;

import java.awt.Color;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_124;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_5250;
import org.rusherhack.client.api.events.client.chat.EventAddChat;
import org.rusherhack.client.api.feature.command.arg.PlayerReference;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.core.utils.StringUtils;

public final class Module_BA5656 extends ToggleableModule {
   private final ColorSetting C_01EA;
   private final ColorSetting C_045F;
   private final BooleanSetting Ĳ;
   private final EnumSetting<C_057B> URLConnection;
   public static Module_BA5656 A;
   private final BooleanSetting ʴ;
   private final StringSetting Ԇ;
   private final BooleanSetting C_0430;
   private final BooleanSetting C_0578;
   private final BooleanSetting GlobalsImpl15;
   private final BooleanSetting Ҥ;
   private static final Map e = new HashMap(13);

   @Subscribe(priority = -999)
   private void Module_76BBAF(EventAddChat var1) {
      String var4 = Module_A8CD24.i();
      if (var4 == null) {
         EventAddChat.getChatComponent();
         class_2561.getString();
         if (String.startsWith(PlayerReference.$("1\u0014\u001f\u0015\u0002\u0003\u0018\u000e\u000b\u0005\u0001;"))) {
            return;
         }

         Rusherhack$2();
         EventAddChat.setChatComponent(class_5250.method_10852(EventAddChat.getChatComponent()));
      }
   }

   public class_5250 Rusherhack$2() {
      class_5250 var6 = class_2561.method_43473();
      Game$4();
      class_2561.method_43470(SimpleDateFormat.format(new Date()));
      class_5250 var4 = class_5250.method_10862(class_2583.method_36139(ColorSetting.getValueRGB()));
      class_2583 var5 = class_2583.method_36139(ColorSetting.getValueRGB());
      class_2561.method_43470(((C_057B)Setting.getValue()).Rusherhack$52);
      class_5250.method_10852(class_5250.method_10862(var5));
      class_5250.method_10852(var4);
      class_2561.method_43470((Boolean)Setting.getValue() + (Boolean.booleanValue() ? StringUtils.$("q") : ""));
      class_5250.method_10852(class_5250.method_10862(var5));
      return var6;
   }

   public SimpleDateFormat Game$4() {
      String var3 = Module_A8CD24.i();
      Module_BA5656 var4 = this;
      Boolean var10001 = (Boolean)Setting.getValue();
      BooleanSetting var10002 = Boolean.booleanValue();
      if (var3 == null) {
         if (var10002 != false) {
            SimpleDateFormat var7 = new SimpleDateFormat();
            this((String)Setting.getValue());
            return var7;
         }

         var10002 = var4.ʴ;
         Boolean var10003 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      String var5 = var10002 != false ? PlayerReference.$("\"\\\u0007\u000b") : StringUtils.$("\fk\t<");
      Boolean var6 = (Boolean)Setting.getValue();
      BooleanSetting var10004 = Boolean.booleanValue();
      if (var3 == null) {
         if (var10004 != false) {
            var5 = var5 + ":ss";
         }

         var10004 = var4.C_0430;
         Boolean var10005 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var3 == null) {
         if (var10004 != false) {
            var5 = var5 + ".SSS";
         }

         var10004 = var4.GlobalsImpl15;
         Boolean var8 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var3 == null) {
         if (var10004 == false) {
            return new SimpleDateFormat(var5);
         }

         var10004 = var4.ʴ;
         Boolean var9 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var10004 == false) {
         var5 = var5 + " a";
      }

      return new SimpleDateFormat(var5);
   }

   public Module_BA5656() {
      super(
         StringUtils.$("08\t4\u0017%\u0005<\u0014\""),
         PlayerReference.$(
            "'\u000e\u0002\u0019F\u001e\u000f\u0007\u0003J\u0015\u001e\u0007\u0007\u0016\u0019F\u001e\tJ\u0005\u0002\u0007\u001eF\u0007\u0003\u0019\u0015\u000b\u0001\u000f\u0015"
         ),
         ModuleCategory.CHAT
      );
      ColorSetting var10004 = new ColorSetting();
      String var10006 = StringUtils.$("08\t4D\u0012\u000b=\u000b#");
      class_124 var10009 = class_124.field_1080;
      this(Integer.intValue(), true & true);
      Object var10007;
      new Color((String)var10007, var10009);
      int var2 = 3 ^ 3;
      boolean var8 = true;
      var10006.C_01EA = ColorSetting.setAlphaAllowed((var2 != 0));
      String var10008 = PlayerReference.$("+\u0002\u001c\u0007\u0004\u0005\u000f\u0002");
      int var9 = 3 >> 2;
      boolean var10011 = true;
      var10004.Ҥ = new BooleanSetting(var10008, Boolean.valueOf((var9 != 0)));
      StringSetting var10005 = new StringSetting(StringUtils.$("\">\u0016<\u0005%"), PlayerReference.$("\".P\u000b\u0007\\\u0019\u0015"));
      int var1 = 3 ^ 3;
      boolean var5 = true;
      var10005.Ԇ = StringSetting.setNameVisible((var1 != 0));
      String var3 = StringUtils.$("Ve\f#");
      int var6 = 2 & 5;
      int var10010 = 1;
      (new BooleanSetting(var3, Boolean.valueOf((var6 != 0)))).ʴ = BooleanSetting.setVisibility(() -> {
         String var3x = Module_A8CD24.i();
         Boolean var10001 = (Boolean)Setting.getValue();
         if (!Boolean.booleanValue()) {
            int var4x = 3 >> 1;
            return (3 >> 1 != 0);
         } else {
            boolean var10004x = true;
            return false;
         }
      });
      String var4 = PlayerReference.$("5\u000f\u0005\u0005\b\u000e\u0015");
      var10010 = 5 >> 2;
      (new BooleanSetting(var4, Boolean.valueOf((5 >> 2 != 0)))).Ĳ = BooleanSetting.setVisibility(() -> {
         String var3x = Module_A8CD24.i();
         Boolean var10001 = (Boolean)Setting.getValue();
         if (!Boolean.booleanValue()) {
            int var4x = 3 >> 1;
            return (3 >> 1 != 0);
         } else {
            boolean var10004x = true;
            return false;
         }
      });
      var10008 = StringUtils.$(")8\b=\r\"\u00012\u000b?\u0000\"");
      int var10 = 3 & 4;
      var10011 = true;
      (new BooleanSetting(var10008, Boolean.valueOf((var10 != 0)))).C_0430 = BooleanSetting.setVisibility(() -> {
         String var3x = Module_A8CD24.i();
         Boolean var10001 = (Boolean)Setting.getValue();
         if (!Boolean.booleanValue()) {
            int var4x = 2 ^ 3;
            return true ^ true;
         } else {
            boolean var10004x = true;
            return false;
         }
      });
      String var11 = PlayerReference.$("''I:+");
      int var10012 = 2 ^ 3;
      (new BooleanSetting(var11, true ^ true)).GlobalsImpl15 = BooleanSetting.setVisibility(() -> {
         String var3x = Module_A8CD24.i();
         Boolean var10001 = (Boolean)Setting.getValue();
         boolean var10002 = Boolean.booleanValue();
         if (var3x == null) {
            if (!var10002) {
               BooleanSetting var5x = this.Ҥ;
               Boolean var10003 = (Boolean)Setting.getValue();
               boolean var10004x = Boolean.booleanValue();
               if (var3x != null) {
                  return (boolean)var5x;
               }

               if (!var10004x) {
                  int var10006x = 3 >> 1;
                  return (3 >> 1 != 0);
               }
            }

            var10002 = false;
            boolean var4x = true;
         }

         return var10002;
      });
      this.URLConnection = new EnumSetting<>(StringUtils.$("\u0001\u0011?\u0007%\u00110\u00108\u000b?"), C_057B.ARROW);
      ColorSetting var14 = new ColorSetting();
      String var10013 = PlayerReference.$("6\u001f\b\t\u0012\u001f\u0007\u001e\u000f\u0005\bJ%\u0005\n\u0005\u0014");
      class_124 var10016 = class_124.field_1063;
      Integer var10017 = class_124.method_532();
      int var10018 = Integer.intValue();
      int var10019 = 3 & 4;
      boolean var10021 = true;
      this(var10018, (var10019 != 0));
      new Color(true, var10016);
      int var10014 = 3 >> 2;
      boolean var23 = true;
      var10013.C_045F = ColorSetting.setAlphaAllowed((var10014 != 0));
      String var10015 = StringUtils.$("\u0002\u00140\u00074");
      var10018 = 2 ^ 3;
      var14.C_0578 = new BooleanSetting(var10015, true ^ true);
      var10014 = 3 & 5;
      Setting[] var15 = new Setting[3 & 5];
      int var18 = 1;
      var18 = 5 >> 3;
      boolean var24 = true;
      var15[var18] = this.Ԇ;
      Setting.addSubSettings(var15);
      boolean var20 = true;
      Setting[] var16 = new Setting[9];
      boolean var21 = true;
      int var22 = 3 & 4;
      boolean var25 = true;
      var16[var22] = this.C_01EA;
      int var26 = 5 >> 2;
      var16[5 >> 2] = this.Ҥ;
      boolean var27 = true;
      var16[2] = this.ʴ;
      var27 = true;
      var16[3] = this.Ĳ;
      var27 = true;
      var16[4] = this.C_0430;
      var27 = true;
      var16[5] = this.GlobalsImpl15;
      var27 = true;
      var16[6] = this.URLConnection;
      var27 = true;
      var16[7] = this.C_045F;
      var27 = true;
      var16[8] = this.C_0578;
      Module.registerSettings(var16);
      A = this;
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
