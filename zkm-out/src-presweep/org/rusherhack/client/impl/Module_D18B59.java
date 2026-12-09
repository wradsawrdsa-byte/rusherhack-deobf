package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_310;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.bind.key.KeyboardKey;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.utils.Timer;

public final class Module_D18B59 extends ToggleableModule {
   public static Module_D18B59 Module_8131F5;
   private static final long a = 99361628574321L;
   private static final Map e = new HashMap(13);
   private static final long f;

   @Override
   public void onEnable() {
      Rusherhack$6.ʋ();
      org.rusherhack.client.RusherhackImpl49.Է();
      RusherhackImpl3 var5 = C_04A0.Module_CC6D98();
      GlobalsImpl8.C_02B0(Globals.mc.field_1755);
      class_310 var10004 = Globals.mc;
      class_310.method_1507(var5);
      class_310 var3 = var10004;
      if (var3 != null) {
         if (!Window.isHidden()) {
            org.rusherhack.client.RusherhackImpl49.FileOutput$2();
            Ǳ.moveToTop(ResizeableWindowImpl3.RusherhackImpl17);
         }

         ToggleableModule.toggle();
      }
   }

   public Module_D18B59() {
      int var10000 = 2 & 5;
      super(
         Timer.$("o#V.W=K"),
         BlockReference.$("!'\u000b9\u001dw\u001a?\u000bw\u001c\"\u001d?\u000b%\u00066\r<N \u00079\n8\u0019w\u00036\u00006\t2\u001c"),
         ModuleCategory.CLIENT
      );
      Module_8131F5 = this;
      BindManagerBaseImpl var10003 = org.rusherhack.client.RusherhackImpl49.Module_A8B988();
      int var10007 = (int)f;
      boolean var10009 = true;
      KeyboardKey var7 = new KeyboardKey(var10007);
      BindManagerBase.setBind(this, var7);
      boolean var10005 = true;
      Module.setNotify((boolean)var10003);
   }

   @Override
   public boolean reset() {
      org.rusherhack.client.RusherhackImpl49.FileOutput$2();
      Ǳ.getFeatures();
      Iterable.forEach(Window::reset);
      return super.reset();
   }

   @Override
   public boolean isListening() {
      int var10002 = 4 ^ 5;
      return true ^ true;
   }

   @Override
   public AbstractCommand createCommand() {
      Module_D18B59 var5 = this;
      Rusherhack$6.ʋ();
      AbstractCommand var4 = var5.createCommand();
      org.rusherhack.client.RusherhackImpl49.FileOutput$2();
      Iterable var10003 = Ǳ.getFeatures();
      Iterator var7 = Iterable.iterator();
      Iterable var3 = var10003;

      Object var10004;
      while (true) {
         if (Iterator.hasNext()) {
            var10004 = var7;
            Window var10005 = (Window)Iterator.next();
            AbstractCommand var6;
            AbstractCommand var10006 = var6 = Window.createCommand();
            if (var3 == null) {
               break;
            }

            if (var3 != null && var10006 == null) {
               continue;
            }

            AbstractCommand.registerSubCommand(var6);
            if (var3 != null) {
               continue;
            }
         }

         var10004 = var4;
         break;
      }

      return (AbstractCommand)var10004;
   }

   static {
      long var5 = a ^ 92257592263114L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 7110305391597879580L;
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
