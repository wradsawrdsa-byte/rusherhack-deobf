package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.IdentifierException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ServerData;
import org.rusherhack.client.api.Globals;
import org.rusherhack.core.command.exceptions.DispatchException;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.MathUtils;

public final class Rusherhack$107 extends Rusherhack$6 {
   private static final Map e = new HashMap(13);

   public Rusherhack$107(Rusherhack$2 var1, String var2) {
      String var3 = var2;
      Rusherhack$107 var4 = this;
      this(var3);
   }

   @Override
   public String Rusherhack$6() {
      Setting[] var3 = Rusherhack$6.member_028B();
      if (var3 != null && Globals.mc.level == null) {
         return DispatchException.$("?(\u0001(\u00051\u0004");
      }

      Object var10001 = Minecraft.getCurrentServer();
      if (var3 != null) {
         if (var10001 == null) {
            return MathUtils.$("OOrApClJ}_yT");
         }

         var10001 = Globals.mc;
         Minecraft.getCurrentServer();
      }

      return ((ServerData)var10001).ip;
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
