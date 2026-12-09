package org.rusherhack.client.impl;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import net.minecraft.class_151;
import org.rusherhack.client.api.config.Configuration;
import org.rusherhack.client.api.events.internal.EventRusherHack$PostInit;
import org.rusherhack.client.api.system.IConfigManager;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.logging.Logger;
import org.rusherhack.core.serialize.ISerializable;
import org.rusherhack.core.setting.Setting;

public final class û implements IConfigManager {
   private final TreeMap<Configuration, ISerializable<?>> ʃ;
   private boolean Ô;
   private final ɜ ѹ;
   private static boolean щ;
   private static final Map d = new HashMap(13);

   @Override
   public boolean saveConfig(Configuration var1) {
      boolean var4 = Ë();
      if (var4 && (this = (ISerializable)TreeMap.get(var1)) == null) {
         int var10001 = 3 & 4;
         boolean var10003 = true;
         return (var10001 != 0);
      }

      int var10002 = 3 >> 2;
      boolean var10004 = true;
      boolean var6 = ISerializable.shouldSerialize((var10002 != 0));
      if (var4) {
         if (var6) {
            Configuration.write((ISerializable<?>)this);
         }

         var6 = true;
         var10004 = true;
      }

      return var6;
   }

   @Subscribe(priority = 1)
   private void կ(EventRusherHack$PostInit var1) {
      load();
   }

   public void ȟ(Configuration var1, boolean var2) {
      boolean var5 = я();
      Configuration var6 = var1;
      if (!var5) {
         if (var2) {
            saveConfig(var6);
         }

         TreeMap.remove(var6);
      }
   }

   @Override
   public boolean reloadConfig(Configuration var1) {
      boolean var4 = Ë();
      if (var4 && (this = (ISerializable)TreeMap.get(var1)) == null) {
         int var10001 = 3 >> 2;
         boolean var10003 = true;
         return (var10001 != 0);
      }

      int var10002 = 3 >> 2;
      boolean var10004 = true;
      boolean var6 = ISerializable.shouldSerialize((var10002 != 0));
      if (var4) {
         if (var6) {
            Configuration.read((ISerializable<?>)this);
         }

         var6 = true;
         var10004 = true;
      }

      return var6;
   }

   public û() {
      TreeMap var10001 = new TreeMap();
      Comparator var10003 = Comparator.comparingInt(Configuration::getLoadPriority);
      this(Comparator.thenComparingInt(Object::hashCode));
      var10001.ʃ = var10003;
      я();
      int var10005 = 5 >> 3;
      this.ѹ = new ɜ();
      boolean var10007 = true;
      int var8 = var10005;
      this.Ô = (var8 != 0);
      EventBus var10 = org.rusherhack.client.џ.Վ;
      EventBus.subscribe(this);
      ɜ var9 = this.ѹ;
      registerConfig(((û)var10).ѹ, var9);
      û var3 = this;
      if (var3 != false) {
         Setting.Ǭ(false);
      }
   }

   public void Ϯ(boolean var1) {
      boolean var4 = я();
      boolean var6 = var1;
      û var7 = this;
      if (!var4) {
         if (!var7.Ô) {
            return;
         }

         Logger.info(org.rusherhack.client.impl.render.ԡ.Ǥ("f9C1[?\u0015;Z6S1R+\u001bv\u001b"));
      }

      boolean var5 = var6;
      TreeMap.forEach((var1x, var2) -> lambda$saveAll$0(var5, (Configuration)var1x, (ISerializable)var2));
   }

   @Override
   public void registerConfig(Configuration var1, ISerializable<?> var2) {
      ISerializable var3 = var2;
      TreeMap.put(var1, var3);
   }

   public ɜ Ȩ() {
      return this.ѹ;
   }

   @Override
   public void load() {
      Logger.info(org.rusherhack.client.impl.render.ɭ.ȭ("\\pq{yqw?sp~yyxc1>1"));
      TreeMap.forEach(Configuration::read);
      int var7 = 4 ^ 5;
      this.Ô = (var7 != 0);
   }

   @Override
   public void save() {
      int var10001 = 3 >> 2;
      boolean var10003 = true;
      Ϯ((var10001 != 0));
   }

   public static void ǐ(boolean var0) {
      щ = var0;
   }

   public static boolean я() {
      return щ;
   }

   public static boolean Ë() {
      boolean var0 = я();
      return !var0;
   }

   static {
      ǐ(false);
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
