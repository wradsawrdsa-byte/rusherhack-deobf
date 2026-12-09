package org.rusherhack.core.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.impl.RusherhackImpl25;
import org.rusherhack.core.command.AbstractCommand;

public class BooleanSetting extends Setting<Boolean> {
   public static final String[] FALSE_ALIASES;
   public static final String[] TRUE_ALIASES;
   private static boolean ș;
   private static final long c = 125999542047839L;

   static {
      long var20 = c ^ 93577299406664L;
      if (ʴ()) {
         Rusherhack$2(true);
      }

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
      String var5 = "[\u0085YpFþ\u001cYÍTM¦£\u009aó1";
      int var6 = "[\u0085YpFþ\u001cYÍTM¦£\u009aó1".length();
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
      int var29 = 3 ^ 3;
      int var34 = 1;
      var23[var29] = EnchantReference.$("E0D'");
      var34 = 2 ^ 3;
      var23[2 ^ 3] = RusherhackImpl25.C_0121(":i");
      int var36 = 1;
      var23[2] = EnchantReference.$("T,P ]'");
      var36 = true;
      var23[3] = RusherhackImpl25.C_0121("b;f7k0c");
      var36 = true;
      var23[4] = EnchantReference.$("s");
      var36 = true;
      var23[5] = RusherhackImpl25.C_0121("~0t");
      TRUE_ALIASES = var23;
      int var24 = (int)var0[0];
      boolean var30 = true;
      String[] var25 = new String[var24];
      boolean var31 = true;
      int var32 = 3 ^ 3;
      var36 = true;
      var25[var32] = EnchantReference.$("$P.B'");
      var36 = 4 ^ 5;
      var25[4 ^ 5] = RusherhackImpl25.C_0121("h3a");
      boolean var42 = true;
      var25[2] = EnchantReference.$("&X1P ]'");
      var42 = true;
      var25[3] = RusherhackImpl25.C_0121("1n&f7k0c");
      var42 = true;
      var25[4] = EnchantReference.$("r");
      var42 = true;
      var25[5] = RusherhackImpl25.C_0121(";h");
      FALSE_ALIASES = var25;
   }

   @Override
   public boolean deserializeValue(JsonElement var1) {
      boolean var4 = i();
      BooleanSetting var5 = this;
      boolean var10001 = JsonElement.isJsonPrimitive();
      if (var4) {
         label27:
         if (var10001) {
            JsonElement.getAsJsonPrimitive();
            BooleanSetting var10003 = JsonPrimitive.isBoolean();
            if (var4) {
               if (var10003 == false) {
                  break label27;
               }

               var10003 = var5;
               Setting.setValue(JsonElement.getAsBoolean());
               int var10007 = 2 ^ 3;
            }

            return (boolean)var10003;
         }

         var10001 = false;
         boolean var6 = true;
      }

      return var10001;
   }

   public BooleanSetting setHidden(boolean var1) {
      boolean var2 = var1;
      BooleanSetting var3 = this;
      return (BooleanSetting)var3.setHidden(var2);
   }

   @Override
   public JsonElement serializeValue() {
      JsonPrimitive var10001 = new JsonPrimitive();
      super((Boolean)Setting.getValue());
      return var10001;
   }

   public BooleanSetting onChange(Runnable var1) {
      Runnable var2 = var1;
      BooleanSetting var3 = this;
      return (BooleanSetting)var3.onChange(var2);
   }

   @Override
   public AbstractCommand createCommand(AbstractCommand var1) {
      AbstractCommand var2 = var1;
      BooleanSetting var3 = this;
      return new BooleanSetting$1(var3, var2, var3);
   }

   public BooleanSetting setVisibility(BooleanSupplier var1) {
      BooleanSupplier var2 = var1;
      BooleanSetting var3 = this;
      return (BooleanSetting)var3.setVisibility(var2);
   }

   public BooleanSetting setDescription(String var1) {
      String var2 = var1;
      BooleanSetting var3 = this;
      return (BooleanSetting)var3.setDescription(var2);
   }

   public BooleanSetting setShouldSerialize(boolean var1) {
      boolean var2 = var1;
      BooleanSetting var3 = this;
      return (BooleanSetting)var3.setShouldSerialize(var2);
   }

   @Override
   public String getDisplayValue() {
      Boolean var10001 = (Boolean)Setting.getValue();
      return Boolean.toString();
   }

   public BooleanSetting onChange(Consumer<Boolean> var1) {
      Consumer var2 = var1;
      BooleanSetting var3 = this;
      return (BooleanSetting)var3.onChange(var2);
   }

   public BooleanSetting(String var1, String var2, Boolean var3) {
      Boolean var4 = var3;
      BooleanSetting var5 = this;
      this(var1, var2, var4);
   }

   public BooleanSetting(String var1, Boolean var2) {
      Boolean var3 = var2;
      BooleanSetting var4 = this;
      this(var1, var3);
   }

   public Boolean parseValue(String var1, boolean var2) {
      boolean var10000 = i();
      String[] var8 = TRUE_ALIASES;
      int var7 = TRUE_ALIASES.length;
      boolean var5 = var10000;
      String var11 = 2 & 5;
      int var10002 = 1;
      String var9 = var11;

      while (true) {
         if (!(var11 < var7)) {
            var8 = FALSE_ALIASES;
            var7 = FALSE_ALIASES.length;
            var11 = 3 >> 2;
            var10002 = true;
            break;
         }

         var11 = var8[var9];
         boolean var10001 = String.equalsIgnoreCase(var1);
         if (!var5) {
            break;
         }

         if (var5) {
            if (var10001) {
               var10001 = var2;
               if (var5) {
                  if (var2) {
                     int var10004 = 2 ^ 3;
                     Setting.setValue(true ^ true);
                  }

                  var10001 = true;
                  boolean var10003 = true;
               }

               return var10001;
            }

            var9++;
         }
      }

      String var10 = var11;

      while (var11 < var7) {
         var11 = var8[var10];
         boolean var13 = String.equalsIgnoreCase(var1);
         if (var5) {
            if (var13) {
               var13 = var2;
               if (var5) {
                  if (var2) {
                     var10002 = 3 >> 2;
                     boolean var18 = true;
                     Setting.setValue(Boolean.valueOf((var10002 != 0)));
                  }

                  var13 = false;
                  boolean var17 = true;
               }

               return var13;
            }

            var10++;
         }
      }

      return null;
   }

   public static void Rusherhack$2(boolean var0) {
      ș = var0;
   }

   public static boolean ʴ() {
      return ș;
   }

   public static boolean i() {
      boolean var0 = ʴ();
      return !var0;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static String b(byte[] var0) {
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
