package org.rusherhack.client;

import it.unimi.dsi.fastutil.ints.Int2IntMap;
import it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.entity.Entity;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.player.Player;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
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
   private static final long keyCodec = 73235437819493L;
   private static final long elementCodec;

   @Subscribe(priority = 1000)
   private void member_0371(EventEntity$Remove var1) {
      EventEntity.getEntity();
      Int2IntMap.remove(Entity.getId());
   }

   static {
      long var0 = keyCodec ^ 94810230127711L;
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
      elementCodec = var7;
      C_0573 = new GlobalsImpl();
   }

   public int member_0123(Entity var1) {
      int var10002 = Entity.getId();
      int var10003 = 3 >> 2;
      boolean var10005 = true;
      return Int2IntMap.getOrDefault(var10002, var10003);
   }

   @Subscribe(priority = 1000)
   private void member_04F3(EventImpl10 var1) {
      EventImpl10 var2 = var1;
      EventImpl10.member_024B();
      int var10005 = member_0123(EventImpl10.member_00C4());
      int var10008 = 5 >> 2;
      Int2IntMap.put((int)var2, var10005 + (5 >> 2));
   }

   @Subscribe(priority = 1000)
   private void Module_BA5656(EventPacket$Receive var1) {
      int var4 = GlobalsImpl11.field_054E();
      Packet var5;
      Packet var10001 = var5 = EventPacket.getPacket();
      if (var4 == 0) {
         if (!(var10001 instanceof ClientboundEntityEventPacket)) {
            return;
         }

         var10001 = var5;
      }

      ClientboundEntityEventPacket var6 = (ClientboundEntityEventPacket)var10001;
      if (var4 == 0) {
         int var10002 = ClientboundEntityEventPacket.getEventId();
         int var10003 = (int)elementCodec;
         boolean var10005 = true;
         if (var10002 != var10003) {
            return;
         }
      }

      Entity var8;
      Entity var9 = var8 = ClientboundEntityEventPacket.getEntity(Globals.mc.level);
      if (var4 == 0) {
         if (!(var9 instanceof Player)) {
            return;
         }

         var9 = var8;
      }

      Player var7 = (Player)var9;
      EventBus.post(new EventImpl10(var7));
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
