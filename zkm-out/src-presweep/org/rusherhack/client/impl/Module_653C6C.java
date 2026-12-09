package org.rusherhack.client.impl;

import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_310;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.bind.key.KeyboardKey;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.ui.ElementHandlerBase;
import org.rusherhack.client.api.utils.InputBuilder;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.MathUtils;

public final class Module_653C6C extends ToggleableModule {
   public static Module_653C6C Module_F6F54C;
   public static final BooleanSetting C_0293;
   public static final NumberSetting<Float> GlobalsImpl5;
   private static final long a = 74753358953721L;
   private static final long f;

   static {
      long var14 = a ^ 140307130855362L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var14 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 1967522035331690903L;
      int var4 = (int)var0.doFinal(new byte[]{(byte)(var2 >>> 56), (byte)(var2 >>> 48), (byte)(var2 >>> 40), (byte)(var2 >>> 32), (byte)(var2 >>> 24), (byte)(var2 >>> 16), (byte)(var2 >>> 8), (byte)var2});
      long var16 = (((Object[])var4)[0] & 255L) << 56 | (((Object[])var4)[1] & 255L) << 48 | (((Object[])var4)[2] & 255L) << 40 | (((Object[])var4)[3] & 255L) << 32 | (((Object[])var4)[4] & 255L) << 24 | (((Object[])var4)[5] & 255L) << 16 | (((Object[])var4)[6] & 255L) << 8 | ((Object[])var4)[7] & 255L;
      int var10001 = -1;
      f = var16;
      GlobalsImpl5 = new Ӵ(MathUtils.$("u\u007fGpC"), InputBuilder.$("wAUGSL\u0014A[^\u0014K]N\u0014]\\L\u0014jX@WBs|}\t]Z"), 1.0F, 0.0F, 1.0F);
      String var17 = MathUtils.$("gpJsQY^hCnH}JQIxSpCoorby@}SpR_GhC{InOyU");
      int var18 = 3 ^ 3;
      boolean var10005 = true;
      new BooleanSetting(var17, Boolean.valueOf((var18 != 0)));
      int var19 = 5 >> 2;
      C_0293 = BooleanSetting.setHidden((5 >> 2 != 0));
   }

   @Override
   public void onEnable() {
      org.rusherhack.client.RusherhackImpl49.Է();
      RusherhackImpl39 var4 = C_04A0.Rusherhack$106();
      GlobalsImpl8.C_02B0(Globals.mc.field_1755);
      class_310.method_1507(var4);
      ToggleableModule.toggle();
   }

   @Override
   public AbstractCommand createCommand() {
      return CommandImpl15();
   }

   public Module_653C6C() {
      super(InputBuilder.$("wE]J_na`"), MathUtils.$("u\u007fTyCr\u0006hI<EsHzO{SnC<KsBiJyU"), ModuleCategory.CLIENT);
      int var10003 = 1;
      String[] var10001 = new String[3];
      var10003 = true;
      var10003 = 3 & 4;
      int var10005 = 1;
      var10001[var10003] = InputBuilder.$("NA@");
      var10005 = 5 >> 2;
      var10001[5 >> 2] = MathUtils.$("EpO\u007fM");
      boolean var11 = true;
      var10001[2] = InputBuilder.$("YLZ\\");
      Module.addAliases(var10001);
      int var10002 = 2;
      int var10004 = 5 >> 3;
      Module_F6F54C = this;
      org.rusherhack.client.RusherhackImpl49 var12 = org.rusherhack.client.RusherhackImpl49.EventCancellable$4;
      BindManagerBaseImpl var10006 = org.rusherhack.client.RusherhackImpl49.Module_A8B988();
      int var10010 = (int)f;
      boolean var10012 = true;
      KeyboardKey var7 = new KeyboardKey(var10010);
      BindManagerBase.setBind(this, var7);
      boolean var10008 = true;
      Module.setNotify((boolean)var10006);
      int var10007 = 1;
      Setting[] var13 = new Setting[var12];
      var10007 = true;
      var10007 = 3 >> 2;
      int var10009 = 1;
      var13[var10007] = GlobalsImpl5;
      var10009 = 4 ^ 5;
      var13[4 ^ 5] = C_0293;
      Module.registerSettings(var13);
   }

   @Override
   public boolean reset() {
      Module_653C6C var3 = this;
      boolean var4 = var3.reset();
      org.rusherhack.client.RusherhackImpl49.Է();
      C_04A0.getClickGuiHandler();
      ElementHandlerBase.setDefaultPositions();
      return var4;
   }

   public ModuleCommand CommandImpl15() {
      return new ModuleCommand$3(this, this);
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
