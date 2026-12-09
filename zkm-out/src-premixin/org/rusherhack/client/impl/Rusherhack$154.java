package org.rusherhack.client.impl;

import baritone.api.process.IBaritoneProcess;
import baritone.api.process.PathingCommand;
import baritone.api.process.PathingCommandType;
import org.rusherhack.core.bind.BindManagerBase;

public final class Rusherhack$154 implements IBaritoneProcess {
   public static boolean CommandImpl14;

   public boolean isTemporary() {
      int var10002 = 3 >> 1;
      return (3 >> 1 != 0);
   }

   public boolean isActive() {
      return CommandImpl14;
   }

   static {
      int var10000 = 5 >> 3;
      boolean var10002 = true;
      CommandImpl14 = (var10000 != 0);
   }

   public void onLostControl() {
   }

   public String displayName0() {
      return BindManagerBase.$("\u0010.\u00113\u0007)\n:\u00010b+\u0003.\u0011>b+\u00104\u0001>\u0011(");
   }

   public PathingCommand onTick(boolean var1, boolean var2) {
      return new PathingCommand(null, PathingCommandType.REQUEST_PAUSE);
   }

   public double priority() {
      return 69.0;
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
