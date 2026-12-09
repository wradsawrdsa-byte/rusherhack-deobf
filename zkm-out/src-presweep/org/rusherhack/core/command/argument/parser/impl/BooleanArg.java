package org.rusherhack.core.command.argument.parser.impl;

import java.util.ArrayList;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.impl.RusherhackImpl25;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.exceptions.ArgumentException;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.setting.Setting;

public final class BooleanArg implements IArg<Boolean> {
   public static final String[] TRUE_ALIASES;
   public static final String[] FALSE_ALIASES;
   private static final long a = 79044119072946L;

   public Boolean parse(CommandProcessingSink var1, String var2) {
      int var10000 = StringCapturerArg.BooleanSetting$8();
      String[] var10 = TRUE_ALIASES;
      int var7 = TRUE_ALIASES.length;
      int var5 = var10000;
      String var11 = 3 >> 2;
      boolean var10002 = true;
      String var8 = var11;

      while (true) {
         if (!(var11 < var7)) {
            var10 = FALSE_ALIASES;
            var7 = FALSE_ALIASES.length;
            var11 = 2 & 5;
            var10002 = true;
            break;
         }

         var11 = var10[var8];
         boolean var10001 = String.equalsIgnoreCase(var2);
         if (var5 != 0) {
            break;
         }

         if (var5 == 0) {
            if (var10001) {
               int var10003 = 2 ^ 3;
               return true ^ true;
            }

            var8++;
         }
      }

      String var9 = var11;

      while (var11 < var7) {
         var11 = var10[var9];
         int var12 = String.equalsIgnoreCase(var2);
         if (var5 == 0) {
            if (var12) {
               var12 = 5 >> 3;
               boolean var15 = true;
               return Boolean.valueOf((var12 != 0));
            }

            var9++;
         }
      }

      throw new ArgumentException("Invalid boolean: " + var2);
   }

   static {
      long var20 = a ^ 133559866168166L;
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)(var20 << var2 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var0 = new long[2];
      int var4 = 0;
      String var5 = "ØX\u000f\u000béjït+'\nGè·wþ";
      int var6 = "ØX\u000f\u000béjït+'\nGè·wþ".length();
      int var3 = 0;

      do {
         int var10001 = var3;
         var3 += 8;
         int var7 = (int)var5.substring(var10001, var3).getBytes("ISO-8859-1");
         var10001 = var4++;
         long var8 = (((Object[])var7)[0] & 255L) << 56 | (((Object[])var7)[1] & 255L) << 48 | (((Object[])var7)[2] & 255L) << 40 | (((Object[])var7)[3] & 255L) << 32 | (((Object[])var7)[4] & 255L) << 24 | (((Object[])var7)[5] & 255L) << 16 | (((Object[])var7)[6] & 255L) << 8 | ((Object[])var7)[7] & 255L;
         int var10 = (int)var1.doFinal(new byte[]{(byte)(var8 >>> 56), (byte)(var8 >>> 48), (byte)(var8 >>> 40), (byte)(var8 >>> 32), (byte)(var8 >>> 24), (byte)(var8 >>> 16), (byte)(var8 >>> 8), (byte)var8});
         long var10004 = (((Object[])var10)[0] & 255L) << 56 | (((Object[])var10)[1] & 255L) << 48 | (((Object[])var10)[2] & 255L) << 40 | (((Object[])var10)[3] & 255L) << 32 | (((Object[])var10)[4] & 255L) << 24 | (((Object[])var10)[5] & 255L) << 16 | (((Object[])var10)[6] & 255L) << 8 | ((Object[])var10)[7] & 255L;
         int var33 = -1;
         var0[var10001] = var10004;
      } while (var3 < var6);

      int var22 = (int)var0[1];
      boolean var27 = true;
      String[] var23 = new String[var22];
      boolean var28 = true;
      int var29 = 3 & 4;
      int var34 = 1;
      var23[var29] = RusherhackImpl25.C_0121("!u b");
      var34 = 3 >> 1;
      var23[3 >> 1] = ItemUtils.$("Y\u001c");
      int var36 = 1;
      var23[2] = RusherhackImpl25.C_0121("0i4e9b");
      var36 = true;
      var23[3] = ItemUtils.$("\u0017X\u0013T\u001eS\u0016");
      var36 = true;
      var23[4] = RusherhackImpl25.C_0121("6");
      var36 = true;
      var23[5] = ItemUtils.$("\u000bS\u0001");
      TRUE_ALIASES = var23;
      int var24 = (int)var0[0];
      boolean var30 = true;
      String[] var25 = new String[var24];
      boolean var31 = true;
      int var32 = 3 ^ 3;
      var36 = true;
      var25[var32] = RusherhackImpl25.C_0121("a4k&b");
      var36 = 2 ^ 3;
      var25[2 ^ 3] = ItemUtils.$("\u001dP\u0014");
      boolean var42 = true;
      var25[2] = RusherhackImpl25.C_0121("c<t4e9b");
      var42 = true;
      var25[3] = ItemUtils.$("R\u001bE\u0013T\u001eS\u0016");
      var42 = true;
      var25[4] = RusherhackImpl25.C_0121("7");
      var42 = true;
      var25[5] = ItemUtils.$("X\u001d");
      FALSE_ALIASES = var25;
   }

   @Override
   public List<String> getSuggestions(CommandProcessingSink var1, CommandData$ArgumentData var2, String var3) {
      ArrayList var12 = new ArrayList();
      int var10000 = StringCapturerArg.BooleanSetting$8();
      String[] var13 = TRUE_ALIASES;
      int var7 = TRUE_ALIASES.length;
      int var6 = var10000;
      String var16 = 2 & 5;
      boolean var10002 = true;
      String var10 = var16;

      while (true) {
         label52:
         if (var16 < var7) {
            String var9;
            var16 = var9 = var13[var10];
            String.toLowerCase();
            boolean var10003 = String.startsWith(String.toLowerCase());
            if (var6 != 0) {
               break;
            }

            if (var6 != 0) {
               continue;
            }

            if (var10003) {
               List.add(var9);
               if (var6 == 0) {
                  break label52;
               }
            }

            var10++;
            continue;
         }

         var13 = FALSE_ALIASES;
         var7 = FALSE_ALIASES.length;
         var16 = 3 ^ 3;
         var10002 = true;
         break;
      }

      String var11 = var16;

      while (var16 < var7) {
         String var15;
         var16 = var15 = var13[var11];
         String.toLowerCase();
         boolean var18 = String.startsWith(String.toLowerCase());
         if (var6 == 0) {
            if (var18) {
               List.add(var15);
               return var12;
            }

            var11++;
         }
      }

      if (!Setting.ResizeableWindowImpl3()) {
         StringCapturerArg.Ո(++var6);
      }

      return var12;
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
