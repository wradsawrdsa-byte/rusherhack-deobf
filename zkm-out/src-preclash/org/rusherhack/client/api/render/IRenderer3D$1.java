package org.rusherhack.client.api.render;

import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.core.Direction;

// $VF: synthetic class
public final class IRenderer3D$1 {
   static {
      long var7 = 85943292890868L ^ 33221733638691L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var7 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var7 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = -8630340388154745032L;
      int var6 = (int)var2.doFinal(new byte[]{(byte)(var4 >>> 56), (byte)(var4 >>> 48), (byte)(var4 >>> 40), (byte)(var4 >>> 32), (byte)(var4 >>> 24), (byte)(var4 >>> 16), (byte)(var4 >>> 8), (byte)var4});
      long var22 = (((Object[])var6)[0] & 255L) << 56 | (((Object[])var6)[1] & 255L) << 48 | (((Object[])var6)[2] & 255L) << 40 | (((Object[])var6)[3] & 255L) << 32 | (((Object[])var6)[4] & 255L) << 24 | (((Object[])var6)[5] & 255L) << 16 | (((Object[])var6)[6] & 255L) << 8 | ((Object[])var6)[7] & 255L;
      int var10001 = -1;
      long var0 = var22;
      int[] var16 = new int[Direction.values().length];
      boolean var23 = true;
      $SwitchMap$net$minecraft$core$Direction = var16;

      try {
         ((Object[])Direction.DOWN)[Direction.ordinal()] = 3 >> 1;
      } catch (NoSuchFieldError var15) {
      }

      try {
         Direction var17 = Direction.UP;
         int var24 = Direction.ordinal();
         boolean var10005 = true;
         ((Object[])var17)[var24] = 2;
      } catch (NoSuchFieldError var14) {
      }

      try {
         Direction var18 = Direction.NORTH;
         int var25 = Direction.ordinal();
         boolean var30 = true;
         ((Object[])var18)[var25] = 3;
      } catch (NoSuchFieldError var13) {
      }

      try {
         Direction var19 = Direction.SOUTH;
         int var26 = Direction.ordinal();
         boolean var31 = true;
         ((Object[])var19)[var26] = 4;
      } catch (NoSuchFieldError var12) {
      }

      try {
         Direction var20 = Direction.WEST;
         int var27 = Direction.ordinal();
         boolean var32 = true;
         ((Object[])var20)[var27] = 5;
      } catch (NoSuchFieldError var11) {
      }

      try {
         Direction var21 = Direction.EAST;
         int var28 = Direction.ordinal();
         Object var29 = (int)var0;
         boolean var33 = true;
         ((Object[])var21)[var28] = (Direction)var29;
      } catch (NoSuchFieldError var10) {
      }
   }
}
