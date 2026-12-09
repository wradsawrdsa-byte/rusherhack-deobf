package org.rusherhack.client.impl;

import com.mojang.authlib.GameProfile;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import net.minecraft.class_320;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.core.command.exceptions.CommandException;
import org.rusherhack.core.logging.Logger;

public final class ǘ {
   private final ҕ ć = new ҕ();
   public static final boolean ε = String.equalsIgnoreCase(PlayerInput.$("\u0001O\u0000X"));
   private final ExecutorService հ = Executors.newSingleThreadExecutor();

   private class_320 ь(Ѽ var1) {
      String var5 = var1.Ǉ;
      if (String.isEmpty()) {
         Logger.info("Logged in with offline account: " + var5);
         class_320 var10003 = new class_320();
         this(var5, UUID.nameUUIDFromBytes(String.getBytes()), "", Optional.empty(), Optional.empty());
         return var10003;
      } else {
         k var6 = new k();
         k.Ò(var1);
         k.Ҋ();
         k.Ǭ();
         Logger.info("Logged in with Microsoft: " + GameProfile.name());
         new class_320();
         k.Ǭ();
         GameProfile.name();
         this(GameProfile.id(), var6, k.Ư(), Optional.empty(), Optional.empty());
         return var6;
      }
   }

   public boolean ʇ(Ѽ var1) {
      return false;
   }

   public List<Ѽ> ҿ() {
      return ʀ.ɖ();
   }

   public void ѫ(Ѽ var1) {
      Ѽ var2 = var1;
      ʀ.ɖ();
      List.remove(var2);
      Ś.ʱ();
   }

   public void ͽ(Ѽ var1) {
      Ѽ var2 = var1;
      ʀ.ý(var2);
      Ś.ʱ();
   }

   public Future<Boolean> Ĩ(Ѽ var1) {
      Ѽ var4 = var1;
      ǘ var5 = this;
      Ѽ var3 = var4;
      ǘ var2 = var5;
      return ExecutorService.submit(() -> var2.lambda$login$0(var3));
   }

   static {
      String var10000 = PlayerInput.$("O\u0000N\u001dX\u0007U\u0014^\u001e\u0013\u0011X\u0017H\u0012\u0013\u0014Q\u0001P\u0014S\u0014Z\u0010O");
      String var15 = CommandException.$("t[~Iw");
      System.getProperty(var10000, var15);
   }

   public ǘ() {
      org.rusherhack.client.џ.ʬ();
      ҕ var7 = this.ć;
      û.registerConfig(this.ć, var7);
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
