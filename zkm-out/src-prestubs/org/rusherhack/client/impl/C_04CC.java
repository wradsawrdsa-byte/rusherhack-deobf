package org.rusherhack.client.impl;

import org.rusherhack.core.command.exceptions.CommandException;
import org.rusherhack.core.utils.StringUtils;

public enum C_04CC {
   CROSSHAIR_PRIORITY,
   ENTITIES_BLOCKING,
   DAMAGE_PRIORITY,
   OUT_OF_RANGE,
   INVALID_BLOCK,
   SUCCESS,
   SELF_DAMAGE,
   DAMAGE_RATIO,
   ABOVE_NOT_EMPTY,
   INVALID_FACES,
   OUT_OF_WALL_RANGE;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String var10002 = StringUtils.$("\u0018*\u0007%\u001d-\u0015;\u0013(\u001e'\u001a");
      int var10003 = 3 >> 2;
      int var10005 = 1;
      INVALID_BLOCK = new C_04CC();
      var10002 = CommandException.$("Sx]lWe\\uFeWwBnK");
      var10005 = 2 ^ 3;
      ABOVE_NOT_EMPTY = new C_04CC();
      var10002 = StringUtils.$("+\u00040\u000e+\u0017;\u0003%\u001f#\u0014");
      boolean var11 = true;
      OUT_OF_RANGE = new C_04CC();
      var10002 = CommandException.$("]oFe]|MmSv^e@{\\}W");
      var11 = true;
      OUT_OF_WALL_RANGE = new C_04CC();
      var10002 = StringUtils.$("\u0018*\u0007%\u001d-\u0015;\u0017%\u0012!\u0002");
      var11 = true;
      INVALID_FACES = new C_04CC();
      var10002 = CommandException.$("WtFsFsWiMx^uQq[tU");
      var11 = true;
      ENTITIES_BLOCKING = new C_04CC();
      var10002 = StringUtils.$("\u0002!\u001d\"\u000e \u0010)\u0010#\u0014");
      var11 = true;
      SELF_DAMAGE = new C_04CC();
      var10002 = CommandException.$("~SwS}We@{Fs]");
      var11 = true;
      DAMAGE_RATIO = new C_04CC();
      var10002 = StringUtils.$("'\u0003+\u00027\u0019%\u00186\u000e4\u0003-\u001e6\u00180\b");
      var11 = true;
      CROSSHAIR_PRIORITY = new C_04CC();
      var10002 = CommandException.$("V{_{U\u007fMj@s]h[nK");
      var11 = true;
      DAMAGE_PRIORITY = new C_04CC();
      var10002 = StringUtils.$("\u00021\u0012'\u00147\u0002");
      var11 = true;
      SUCCESS = new C_04CC();
   }

   private static C_04CC[] RenderImpl6() {
      int var10002 = 1;
      C_04CC[] var10000 = new C_04CC[11];
      var10002 = true;
      var10002 = 3 & 4;
      int var10004 = 1;
      var10000[var10002] = INVALID_BLOCK;
      var10004 = 5 >> 2;
      var10000[5 >> 2] = ABOVE_NOT_EMPTY;
      boolean var3 = true;
      var10000[2] = OUT_OF_RANGE;
      var3 = true;
      var10000[3] = OUT_OF_WALL_RANGE;
      var3 = true;
      var10000[4] = INVALID_FACES;
      var3 = true;
      var10000[5] = ENTITIES_BLOCKING;
      var3 = true;
      var10000[6] = SELF_DAMAGE;
      var3 = true;
      var10000[7] = DAMAGE_RATIO;
      var3 = true;
      var10000[8] = CROSSHAIR_PRIORITY;
      var3 = true;
      var10000[9] = DAMAGE_PRIORITY;
      var3 = true;
      var10000[10] = SUCCESS;
      return var10000;
   }

   C_04CC() {
      int var3 = var2;
      C_04CC var4 = this;
      this(var1, var3);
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
