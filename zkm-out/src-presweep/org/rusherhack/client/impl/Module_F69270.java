package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_1664;
import net.minecraft.class_315;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.core.command.exceptions.CommandException;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.StringUtils;
import org.rusherhack.core.utils.Timer;

public final class Module_F69270 extends ToggleableModule {
   private final Map<class_1664, BooleanSetting> URLClassLoaderImpl;
   private final EnumSetting<Ձ> C_0455;
   private final NullSetting C_03B0;
   private final Timer Ǭ;
   private final NumberSetting<Integer> C_03E3;
   private static final long a = 17349451263015L;
   private static final Map e = new HashMap(13);
   private static final long f;

   public Module_F69270() {
      Module_F69270 var4 = this;
      int var10000 = RusherhackImpl33.RusherhackImpl10();
      this(Scrollbar.$("o%U ~\"U W"), CommandException.$("|~[aR2IyS|\u001a~[k_`I2U|\u001asTv\u001a}\\t"), ModuleCategory.MISC);
      var4.C_0455 = new EnumSetting<>(Scrollbar.$("\u0003S*Y"), Ձ.ALL);
      String var10007 = CommandException.$("V_~[k");
      int var10010 = 1;
      Integer var10008 = 3;
      int var10009 = 3 & 4;
      boolean var10011 = true;
      Integer var22 = var10009;
      var10010 = (int)f;
      boolean var10012 = true;
      var4.C_03E3 = new NumberSetting<>(var10007, var10008, var22, var10010);
      var4.C_03B0 = new NullSetting(Scrollbar.$("\u0002]7Y<O"));
      var4.Ǭ = new Timer();
      var4.URLClassLoaderImpl = new HashMap<>();
      int var3 = var10000;
      class_1664[] var7;
      int var8 = (var7 = class_1664.values()).length;
      BooleanSetting var10 = 3 ^ 3;
      boolean var10002 = true;
      BooleanSetting var6 = var10;

      while (true) {
         if (!(var10 < var8)) {
            int var11 = 1;
            Setting[] var10001 = new Setting[3];
            var11 = true;
            var11 = 3 ^ 3;
            int var14 = 1;
            var10001[var11] = var4.C_0455;
            var14 = 3 & 5;
            var10001[3 & 5] = var4.C_03E3;
            boolean var16 = true;
            var10001[2] = var4.C_03B0;
            Module.registerSettings(var10001);
            break;
         }

         class_1664 var9 = var7[var6];
         if (var3 != 0) {
            break;
         }

         var10 = new BooleanSetting();
         String var10003 = StringUtils.toTitleCase(class_1664.name());
         int var10005;
         if (!class_1664.equals(class_1664.field_7559)) {
            var10005 = 4 ^ 5;
            int var19 = 4 ^ 5;
         } else {
            var10005 = 0;
            boolean var20 = true;
         }

         this(var9, Boolean.valueOf((var10005 != 0)));
         class_1664 var5 = var9;
         BooleanSetting.onChange(var1 -> lambda$new$0(var9, var1));
         int var10006 = 3 & 5;
         Setting[] var10004 = new Setting[3 & 5];
         int var17 = 1;
         var17 = 5 >> 3;
         boolean var21 = true;
         var10004[var17] = var5;
         Setting.addSubSettings(var10004);
         var6++;
         Map.put(var9, var5);
      }
   }

   @Override
   public void onDisable() {
      class_1664[] var3;
      int var4 = (var3 = class_1664.values()).length;
      class_315 var10000 = 3 ^ 3;
      int var10002 = 1;
      class_315 var12 = var10000;

      while (var10000 < var4) {
         class_1664 var6 = var3[var12];
         var10000 = Globals.mc.field_1690;
         var10002 = 2 ^ 3;
         int var10003 = 2 ^ 3;
         var12++;
         int var11 = var10002;
         class_315.method_1635(var6, (var11 != 0));
      }
   }

   @Subscribe
   public void ListView$2(EventUpdate var1) {
      int var4 = RusherhackImpl33.RusherhackImpl10();
      Module_F69270 var6 = this;
      Integer var10002 = (Integer)Setting.getValue();
      if (Timer.ticksPassed(Integer.intValue())) {
         class_1664[] var14;
         int var7 = (var14 = class_1664.values()).length;
         Map var10003 = 3 >> 2;
         boolean var10005 = true;
         Map var13 = var10003;

         while (true) {
            if (!(var10003 < var7)) {
               class_315.method_1643();
               break;
            }

            class_1664 var5 = var14[var13];
            if (var4 != 0) {
               break;
            }

            label81: {
               var10003 = var6.URLClassLoaderImpl;
               BooleanSetting var10004 = (BooleanSetting)Map.get(var5);
               Boolean var15 = (Boolean)Setting.getValue();
               EnumSetting var10006 = Boolean.booleanValue();
               if (var4 == 0) {
                  if (var10006 == false && var4 == 0) {
                     break label81;
                  }

                  var10006 = var6.C_0455;
                  Ձ var10007 = (Ձ)Setting.getValue();
                  Ձ.equals(Ձ.ALL);
               }

               label82: {
                  if (var4 == 0) {
                     if (var10006 != false) {
                        break label82;
                     }

                     double var17;
                     var10006 = (var17 = Math.random() * 3.0 - 1.0) == 0.0 ? 0 : (var17 < 0.0 ? -1 : 1);
                  }

                  if (var4 != 0) {
                     continue;
                  }

                  if (!(var10006 > 0)) {
                     break label81;
                  }
               }

               class_315 var10008;
               int var10009;
               label55: {
                  var10008 = Globals.mc.field_1690;
                  var10009 = class_315.method_32594(var5);
                  if (var4 == 0) {
                     if (var10009 == 0) {
                        var10009 = 4 ^ 5;
                        int var16 = 4 ^ 5;
                        break label55;
                     }

                     var10009 = 0;
                  }

                  boolean var10011 = true;
               }

               int var12 = var10009;
               class_315.method_1635((class_1664)var10008, (var12 != 0));
            }

            var13++;
         }

         Timer.reset();
      }
   }

   static {
      long var5 = a ^ 124419202913467L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = -2592382893256993769L;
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
