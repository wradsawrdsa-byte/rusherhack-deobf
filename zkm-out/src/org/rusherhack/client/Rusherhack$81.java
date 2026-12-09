package org.rusherhack.client;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.IdentifierException;
import org.rusherhack.core.setting.Setting;

public final class Rusherhack$81 implements ThreadFactory {
   private final ThreadGroup TextHudElementImpl14;
   private final String member_013F;
   private final AtomicInteger member_00C3;
   private static final AtomicInteger field_03DE = new AtomicInteger(5 >> 2);

   @Override
   public Thread newThread(Runnable var1) {
      boolean var4;
      Thread var10002;
      label41: {
         var4 = RusherhackImpl43.Rusherhack$53();
         Runnable var5 = var1;
         Rusherhack$81 var7 = this;
         Thread var10001 = new Thread();
         this(var5, var7.member_013F, "" + var7.member_00C3 + AtomicInteger.getAndIncrement(), 0L);
         Thread var6 = var10001;
         var10002 = Thread.isDaemon();
         if (!var4) {
            if (var10002 != 0) {
               int var10003 = 3 ^ 3;
               boolean var10005 = true;
               Thread.setDaemon((var10003 != 0));
            }

            var10002 = var6;
            if (var4) {
               break label41;
            }

            Thread.getPriority();
         }

         boolean var8 = true;
         if (var10002 != 5) {
            var8 = true;
            Thread.setPriority(5);
         }

         var10002 = var6;
      }

      if (var4) {
         Setting.member_01EC(!Setting.member_0509());
      }

      return var10002;
   }

   public Rusherhack$81(String var1) {
      String var2 = var1;
      Rusherhack$81 var3 = this;
      super();
      int var10009 = 2 ^ 3;
      var3.member_00C3 = new AtomicInteger(2 ^ 3);
      var3.TextHudElementImpl14 = null;
      var2.member_013F = "" + field_03DE + AtomicInteger.getAndIncrement() + "-thread-";
   }

   static {
      int var10004 = 5 >> 2;
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }

   private static String keyCodec(byte[] var0) {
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
