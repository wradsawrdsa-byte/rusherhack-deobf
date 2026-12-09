package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.entity.IMixinLivingEntity;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;

public final class Module_E23B24 extends ToggleableModule {
   private final NumberSetting<Integer> FileOutput$2;
   private static final long a = 140349498393767L;
   private static final Map e = new HashMap(13);
   private static final long f;

   public Module_E23B24() {
      int var10001 = 2 ^ 3;
      super(
         CommandProcessingSink.$("?&;<\u001c95,\u001d(\b"),
         org.rusherhack.client.impl.render.RenderImpl7.C_022D("Mur\u007fiul0kxz0iqqys|~0uer`?tz|~i?gwuq0w\u007fstv~x0uer`?rjdk\u007fq"),
         ModuleCategory.MOVEMENT
      );
      String var10005 = CommandProcessingSink.$("5,\u001d(\b");
      int var10006 = 3 >> 2;
      int var10008 = 1;
      Integer var5 = var10006;
      int var10007 = 3 ^ 3;
      boolean var10009 = true;
      Integer var6 = var10007;
      var10008 = (int)f;
      boolean var10010 = true;
      this.FileOutput$2 = new NumberSetting<>(var10005, var5, var6, var10008);
      int var10003 = 1;
      Setting[] var1 = new Setting[var10001];
      var10003 = true;
      var10003 = 2 & 5;
      boolean var4 = true;
      var1[var10003] = this.FileOutput$2;
      Module.registerSettings(var1);
   }

   @Subscribe
   private void ҷ(EventUpdate var1) {
      Setting[] var4 = Ű.Ã();
      IMixinLivingEntity var5 = (IMixinLivingEntity)Globals.mc.field_1724;
      if (var4 != null) {
         IMixinLivingEntity.getNoJumpDelay();
         if ((Integer)Setting.getValue() <= Integer.intValue()) {
            return;
         }
      }

      Integer var10002 = (Integer)Setting.getValue();
      IMixinLivingEntity.setNoJumpDelay(Integer.intValue());
   }

   static {
      long var5 = a ^ 42398998850306L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = -2053133294158865046L;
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
