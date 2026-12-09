package org.rusherhack.client.impl;

import java.util.function.BiFunction;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_1703;
import net.minecraft.class_1799;
import org.rusherhack.client.api.utils.ContainerUtils;

public final class Rusherhack$114 extends Ñ {
   private static final long a = 36723411048747L;
   private static final long c;

   public Rusherhack$114(Module_8EDE0D var1) {
      Module_8EDE0D var2 = var1;
      Rusherhack$114 var3 = this;
      var3.ǡ = var2;
      this(var2, EventCancellableImpl10.DROP, var2.Rusherhack$12, var2.Rusherhack$67, var2.Module_812EEF, var2.Ӹ);
   }

   @Override
   public void ӊ(class_1703 var1) {
      int var4 = RusherhackImpl33.RusherhackImpl10();
      class_1703 var13 = var1;
      Rusherhack$114 var14 = this;
      if (ContainerUtils.isContainerEmpty(var13)) {
         EventCancellableImpl10 var9 = EventCancellableImpl10.OFF;
         var14.ǡ.CommandImpl14 = var9;
      } else {
         class_1703 var12 = var13;
         Rusherhack$114 var11 = var14;
         BiFunction var10 = (var2, var3) -> var11.lambda$tick$0(var12, (Integer)var2, (class_1799)var3);
         ContainerUtils.loopContainer(var13, var10);
      }
   }

   static {
      long var0 = a ^ 34166703693598L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 5019329767946946532L;
      int var6 = (int)var2.doFinal(new byte[]{(byte)(var4 >>> 56), (byte)(var4 >>> 48), (byte)(var4 >>> 40), (byte)(var4 >>> 32), (byte)(var4 >>> 24), (byte)(var4 >>> 16), (byte)(var4 >>> 8), (byte)var4});
      long var7 = (((Object[])var6)[0] & 255L) << 56 | (((Object[])var6)[1] & 255L) << 48 | (((Object[])var6)[2] & 255L) << 40 | (((Object[])var6)[3] & 255L) << 32 | (((Object[])var6)[4] & 255L) << 24 | (((Object[])var6)[5] & 255L) << 16 | (((Object[])var6)[6] & 255L) << 8 | ((Object[])var6)[7] & 255L;
      int var10001 = -1;
      c = var7;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
