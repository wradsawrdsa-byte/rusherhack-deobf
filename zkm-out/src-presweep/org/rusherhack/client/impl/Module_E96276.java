package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_3965;
import net.minecraft.class_636;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.system.IRotationManager;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;

public final class Module_E96276 extends ToggleableModule {
   private final NumberSetting<Float> Module_53B461 = new NumberSetting<>(BindManagerBase.$(")'\u001a!\u0013"), 4.5F, 0.0F, 6.0F);
   private final Timer Ó;
   private final NumberSetting<Float> Й;
   private final BooleanSetting Module_77BB41;
   private final NumberSetting<Integer> C_00E5;
   private final C_0207 Render$17;
   private final BooleanSetting RusherhackImpl36;
   private static final long a = 41818854369228L;
   private static final Map e = new HashMap(13);
   private static final long f;

   public Module_E96276() {
      super(
         BindManagerBase.$("\u000b\u001c,\u00126\u001e"),
         WindowViewHandlerBase.$(
            "U\u0000~\u0001mIi\u0005x\u0010|\u001bjIl\u00199\u0006wI\u007f\u0000k\f9\u001ep\u001dqIxI\u007f\u0005p\u0007mIx\u0007}Ij\u001d|\fuIv\u001b9\u000fp\u001b|Iz\u0001x\u001b~\f"
         ),
         ModuleCategory.COMBAT
      );
      String var10009 = WindowViewHandlerBase.$("-|\u0005x\u0010");
      int var10012 = 1;
      Integer var10010 = 5;
      int var10011 = 2 & 5;
      boolean var10013 = true;
      Integer var21 = var10011;
      var10012 = (int)f;
      boolean var10014 = true;
      this.C_00E5 = new NumberSetting<>(var10009, var10010, var21, var10012);
      String var10008 = BindManagerBase.$("\u0011\f#\u000b");
      int var22 = 4 ^ 5;
      this.RusherhackImpl36 = new BooleanSetting(var10008, true ^ true);
      String var10007 = WindowViewHandlerBase.$("K\u0006m\bm\f");
      int var19 = 2 ^ 3;
      this.Module_77BB41 = new BooleanSetting(var10007, true ^ true);
      (new NumberSetting<Float>(BindManagerBase.$("(2\u001e'\u001f"), 180.0F, 20.0F, 180.0F)).Й = NumberSetting.incremental(1.0);
      C_0207 var10004 = new C_0207();
      int var10006 = 1;
      C_0207 var10005 = C_0207.Є((5 >> 2 != 0), true & true);
      boolean var7 = true;
      boolean var8 = true;
      var10006 = 3 & 5;
      int var12 = 3 & 5;
      boolean var20 = true;
      var10005.Render$17 = C_0207.ό((var12 != 0), (var12 != 0), (var10006 != 0), true ^ true, true ^ true);
      var10004.Ó = new Timer();
      var10006 = 3 >> 1;
      Setting[] var1 = new Setting[3 >> 1];
      int var5 = 1;
      var5 = 5 >> 3;
      boolean var13 = true;
      var1[var5] = this.Й;
      Setting.addSubSettings(var1);
      boolean var9 = true;
      Setting[] var2 = new Setting[5];
      boolean var10 = true;
      int var11 = 3 ^ 3;
      boolean var14 = true;
      var2[var11] = this.Module_53B461;
      int var15 = 2 ^ 3;
      var2[2 ^ 3] = this.C_00E5;
      boolean var16 = true;
      var2[2] = this.RusherhackImpl36;
      boolean var17 = true;
      var2[3] = this.Module_77BB41;
      boolean var18 = true;
      var2[4] = this.Render$17;
      Module.registerSettings(var2);
   }

   private class_1297 TextHudElementImpl2() {
      Module_E96276 var4 = this;
      Object var7 = null;
      org.rusherhack.client.impl.Module_9862F5.ƒ();
      Float var10002 = (Float)Setting.getValue();
      float var5 = Float.floatValue();
      Float var3 = var10002;
      WorldUtils.getEntities();
      Iterator var6 = List.iterator();

      label46:
      while (true) {
         Iterator var10004 = Iterator.hasNext();

         Object var10005;
         do {
            if (var10004 == false) {
               return (class_1297)var10005;
            }

            var10004 = var6;
            var10005 = var3;
            if (var3 != null) {
               continue label46;
            }

            var10005 = var9 = (class_1297)Iterator.next();
            if (var3 != null) {
               return (class_1297)var10005;
            }

            if (var10005 == null) {
               continue label46;
            }

            var10005 = var4.Render$17;
         } while (var3 != null);

         if (C_0207.f(var9)) {
            float var8;
            float var10007 = var8 = class_746.method_5739(var9);
            if (var3 == null) {
               if (!(var10007 <= var5)) {
                  continue;
               }

               var10007 = var8;
            }

            var5 = var10007;
            if (var3 != null) {
               return (class_1297)var10005;
            }
         }
      }
   }

   private boolean Module_60D6F7(class_1799 var1) {
      int[] var4 = org.rusherhack.client.impl.Module_9862F5.ƒ();
      boolean var10001 = class_1799.method_31574(class_1802.field_8884);
      if (var4 == null) {
         label27:
         if (!var10001) {
            boolean var10002 = class_1799.method_31574(class_1802.field_8814);
            if (var4 == null) {
               if (var10002) {
                  break label27;
               }

               var10002 = false;
               boolean var10004 = true;
            }

            return var10002;
         }

         var10001 = true;
         boolean var10003 = true;
      }

      return var10001;
   }

   @Subscribe
   private void ŋ(EventUpdate var1) {
      int[] var4 = org.rusherhack.client.impl.Module_9862F5.ƒ();
      Module_E96276 var5 = this;
      Integer var10002 = (Integer)Setting.getValue();
      int var10003 = Timer.ticksPassed(Integer.intValue());
      if (var4 == null) {
         if (var10003 == 0) {
            return;
         }

         var10003 = InventoryUtils.findItemHotbar(var5::Module_60D6F7);
      }

      int var17 = var10003;
      boolean var10006 = true;
      if (var10003 != -1) {
         class_1297 var15;
         if ((var15 = TextHudElementImpl2()) == null) {
            return;
         }

         class_638.method_8320(class_1297.method_24515());
         if (!class_2680.method_26215()) {
            return;
         }

         class_1297.method_24515();
         class_2338 var16 = class_2338.method_10074();
         class_638.method_8320(var16);
         BooleanSetting var10011 = class_2680.method_26215();
         if (var4 == null) {
            if (var10011 != false) {
               return;
            }

            var10011 = var5.Module_77BB41;
            Boolean var10012 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         class_3965 var7;
         if (var10011 != false) {
            IRotationManager var6 = RusherHackAPI.getRotationManager();
            Float var10014 = (Float)Setting.getValue();
            float var12 = Float.floatValue();
            IRotationManager.updateRotation((class_2338)var10014, var12);
            var7 = IRotationManager.getLookRaycast(var16);
            if (class_3965.method_17783() == class_240.field_1333) {
               return;
            }
         } else {
            class_243 var10013 = class_243.method_24953(var16);
            int var10016 = 3 >> 2;
            boolean var10018 = true;
            var7 = new class_3965(var10013, class_2350.field_11036, var16, (var10016 != 0));
         }

         label81: {
            int var18;
            Object var19;
            var18 = InventoryUtils.getSelectedHotbarSlot();
            var19 = Module_60D6F7(class_746.method_6047());
            label67:
            if (var4 == null) {
               if (var19 == 0) {
                  var19 = var5.RusherhackImpl36;
                  Boolean var10019 = (Boolean)Setting.getValue();
                  boolean var10020 = Boolean.booleanValue();
                  if (var4 != null) {
                     break label67;
                  }

                  if (var10020) {
                     InventoryUtils.setHotbarSlot(var17);
                  }
               }

               var19 = Globals.mc.field_1761;
               class_3965 var13 = var7;
               class_1268 var14 = class_1268.field_5808;
               class_636.method_2896(Globals.mc.field_1724, var14, var13);
               class_746.method_6104(class_1268.field_5808);
               if (var4 != null) {
                  break label81;
               }

               Boolean var10021 = (Boolean)Setting.getValue();
               Boolean.booleanValue();
            }

            if (var19 != 0) {
               InventoryUtils.setHotbarSlot(var18);
            }
         }

         Timer.reset();
      }
   }

   @Override
   public String getMetadata() {
      return String.valueOf(Setting.getValue());
   }

   static {
      long var5 = a ^ 24660447688807L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 4744545889769537022L;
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
