package org.rusherhack.client;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_151;
import org.rusherhack.core.command.processing.CommandProcessingSink;

public final class RusherhackImpl56 {
   private static final HashMap<String, String> AbstractCommand$4 = new HashMap<>();
   private static final Map d = new HashMap(13);

   public static String Module_ADEFEA(String var0) {
      int[] var3 = AutoCloseableImpl.Rusherhack$42();
      Serializable var10001 = var0;
      if (var3 != null) {
         if (HashMap.containsKey(var0)) {
            return (String)HashMap.get(var0);
         }

         var10001 = AbstractCommand$4;
      }

      HashMap.put(var10001, CommandProcessingSink.$("\u001d\u00030\u0018'\u0016i\u0005&Q;\u0014:\u001e%\u0007,Q<\u0002,\u0003'\u0010$\u0014"));
      RusherhackImpl43.EventImpl10(() -> lambda$resolvePlayerName$0(var0));
      return var0;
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
