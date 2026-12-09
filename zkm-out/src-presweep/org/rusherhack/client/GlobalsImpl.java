package org.rusherhack.client;

import it.unimi.dsi.fastutil.ints.Int2IntMap;
import it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_1657;
import net.minecraft.class_2596;
import net.minecraft.class_2663;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.world.EventEntity;
import org.rusherhack.client.api.events.world.EventEntity$Remove;
import org.rusherhack.client.impl.events.game.EventImpl10;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.event.subscribe.Subscribe;

public final class GlobalsImpl implements Globals {
   public static final GlobalsImpl C_0573;
   private final Int2IntMap RusherhackImpl35 = new Int2IntOpenHashMap();
   private static final long a = 73235437819493L;
   private static final long b;

   @Subscribe(priority = 1000)
   private void ͱ(EventEntity$Remove var1) {
      EventEntity.getEntity();
      Int2IntMap.remove(class_1297.method_5628());
   }

   static {
      long var0 = a ^ 94810230127711L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = -9221476919518039749L;
      int var6 = (int)var2.doFinal(new byte[]{(byte)(var4 >>> 56), (byte)(var4 >>> 48), (byte)(var4 >>> 40), (byte)(var4 >>> 32), (byte)(var4 >>> 24), (byte)(var4 >>> 16), (byte)(var4 >>> 8), (byte)var4});
      long var7 = (((Object[])var6)[0] & 255L) << 56 | (((Object[])var6)[1] & 255L) << 48 | (((Object[])var6)[2] & 255L) << 40 | (((Object[])var6)[3] & 255L) << 32 | (((Object[])var6)[4] & 255L) << 24 | (((Object[])var6)[5] & 255L) << 16 | (((Object[])var6)[6] & 255L) << 8 | ((Object[])var6)[7] & 255L;
      int var10001 = -1;
      b = var7;
      C_0573 = new GlobalsImpl();
   }

   public int ģ(class_1297 var1) {
      int var10002 = class_1297.method_5628();
      int var10003 = 3 >> 2;
      boolean var10005 = true;
      return Int2IntMap.getOrDefault(var10002, var10003);
   }

   @Subscribe(priority = 1000)
   private void ӳ(EventImpl10 var1) {
      EventImpl10 var2 = var1;
      EventImpl10.ɋ();
      int var10005 = ģ(EventImpl10.Ä());
      int var10008 = 5 >> 2;
      Int2IntMap.put((int)var2, var10005 + (5 >> 2));
   }

   @Subscribe(priority = 1000)
   private void Module_BA5656(EventPacket$Receive var1) {
      int var4 = GlobalsImpl11.Վ();
      class_2596 var5;
      class_2596 var10001 = var5 = EventPacket.getPacket();
      if (var4 == 0) {
         if (!(var10001 instanceof class_2663)) {
            return;
         }

         var10001 = var5;
      }

      class_2663 var6 = (class_2663)var10001;
      if (var4 == 0) {
         int var10002 = class_2663.method_11470();
         int var10003 = (int)b;
         boolean var10005 = true;
         if (var10002 != var10003) {
            return;
         }
      }

      class_1297 var8;
      class_1297 var9 = var8 = class_2663.method_11469(Globals.mc.field_1687);
      if (var4 == 0) {
         if (!(var9 instanceof class_1657)) {
            return;
         }

         var9 = var8;
      }

      class_1657 var7 = (class_1657)var9;
      EventBus.post(new EventImpl10(var7));
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
