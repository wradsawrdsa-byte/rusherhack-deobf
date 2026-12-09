package org.rusherhack.client.impl;

import java.io.File;
import java.nio.file.Path;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.internal.EventRusherHack$Unload;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.exceptions.DispatchException;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;

public final class ӡ extends Module {
   private final NumberSetting<Integer> ϯ;
   public static final File Ő;
   private final AtomicBoolean ă;
   private final Timer Ի;
   private final BooleanSetting ƪ;
   private static final long a = 74679016381354L;
   private static final long f;

   @Subscribe
   private void ǥ(EventRusherHack$Unload var1) {
   }

   static {
      long var14 = a ^ 123499690267906L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var14 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = -1061185262251884071L;
      int var4 = (int)var0.doFinal(new byte[]{(byte)(var2 >>> 56), (byte)(var2 >>> 48), (byte)(var2 >>> 40), (byte)(var2 >>> 32), (byte)(var2 >>> 24), (byte)(var2 >>> 16), (byte)(var2 >>> 8), (byte)var2});
      long var16 = (((Object[])var4)[0] & 255L) << 56 | (((Object[])var4)[1] & 255L) << 48 | (((Object[])var4)[2] & 255L) << 40 | (((Object[])var4)[3] & 255L) << 32 | (((Object[])var4)[4] & 255L) << 24 | (((Object[])var4)[5] & 255L) << 16 | (((Object[])var4)[6] & 255L) << 8 | ((Object[])var4)[7] & 255L;
      int var10001 = -1;
      f = var16;
      RusherHackAPI.getConfigPath();
      Path.resolve(org.rusherhack.client.impl.render.ɭ.ȭ("r\u007f{esul"));
      Ő = Path.toFile();
   }

   @Subscribe(stage = Stage.PRE)
   private void ɟ(EventUpdate var1) {
      Setting[] var4 = ə.ʋ();
      ӡ var5 = this;
      Boolean var10001 = (Boolean)Setting.getValue();
      Object var10002 = Boolean.booleanValue();
      if (var4 != null) {
         if (var10002 == 0) {
            return;
         }

         var10002 = var5.Ի;
         Integer var10005 = (Integer)Setting.getValue();
         Timer.passed(TimeUnit.toMillis(Integer.intValue()));
      }

      label42: {
         if (var4 != null) {
            if (var10002 == 0) {
               return;
            }

            var10002 = var5.ă;
            if (var4 == null) {
               break label42;
            }

            AtomicBoolean.get();
         }

         if (var10002 != 0) {
            return;
         }

         int var10007 = 3 & 5;
         AtomicBoolean.set(true & true);
         org.rusherhack.client.џ.ʬ();
         int var10009 = 4 ^ 5;
         û.Ϯ(true ^ true);
         Timer.reset();
      }

      int var6 = 3 & 4;
      boolean var7 = true;
      AtomicBoolean.set((var6 != 0));
   }

   @Override
   public AbstractCommand createCommand() {
      ӡ var4 = this;
      Ě var3 = new Ě(var4, var4);
      О var5 = new О(var4, org.rusherhack.client.impl.render.ɭ.ȭ("x|pr~|l"), DispatchException.$("\u000b\u0005\"\u0003 \u0013f\r*\u0005$\u000b*J%\u0005(\f/\r"));
      AbstractCommand.registerSubCommand(var5);
      return var3;
   }

   public ӡ() {
      super(
         DispatchException.$("\u0005\u0005(\f/\r"),
         org.rusherhack.client.impl.render.ɭ.ȭ("Lukdv~xc?vpb?bjcwumx~st7l0|\u007fqvvw?cfckur"),
         ModuleCategory.CLIENT
      );
      String var10007 = DispatchException.$("\u0007\u001f2\u0005\u0015\u000b0\u000f");
      int var10010 = 3 >> 1;
      this.ƪ = new BooleanSetting(var10007, Boolean.valueOf((3 >> 1 != 0)));
      String var10006 = org.rusherhack.client.impl.render.ɭ.ȭ("Yqdzbiqs");
      var10007 = DispatchException.$("\u000b\u0003(\u001f2\u000f5J$\u000f2\u001d#\u000f(J'\u001f2\u00055\u000b0\u0003(\r");
      int var10 = 1;
      Integer var10008 = 5;
      int var10011 = 5 >> 2;
      Integer var10009 = 5 >> 2;
      var10 = (int)f;
      boolean var10012 = true;
      (new NumberSetting<Integer>(var10006, var10007, var10008, var10009, var10)).ϯ = NumberSetting.clampMin();
      this.Ի = new Timer();
      int var10005 = 3 ^ 3;
      boolean var8 = true;
      this.ă = new AtomicBoolean((var10005 != 0));
      int var10004 = 3 & 5;
      Setting[] var10002 = new Setting[3 & 5];
      int var1 = 1;
      var1 = 3 ^ 3;
      boolean var6 = true;
      var10002[var1] = this.ϯ;
      Setting.addSubSettings(var10002);
      var10005 = 2 ^ 3;
      Setting[] var10003 = new Setting[2 ^ 3];
      int var4 = 1;
      var4 = 3 & 4;
      boolean var9 = true;
      var10003[var4] = this.ƪ;
      Module.registerSettings(var10003);
      org.rusherhack.client.џ.ʬ();
      û.Ȩ();
      ɜ.Ё(this);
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
