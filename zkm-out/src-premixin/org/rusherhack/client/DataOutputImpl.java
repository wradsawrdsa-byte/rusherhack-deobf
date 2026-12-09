package org.rusherhack.client;

import java.io.DataOutput;
import java.io.UTFDataFormatException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.ui.window.WindowContentHandlerBase;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.core.setting.Setting;

public final class DataOutputImpl implements DataOutput {
   private int member_04D8;
   public static final DataOutputImpl Rusherhack$119 = new DataOutputImpl();
   private static final Map d = new HashMap(13);

   @Override
   public void writeBoolean(boolean var1) {
      int var10003 = 5 >> 2;
      member_0542(5 >> 2);
   }

   @Override
   public void write(byte[] var1) {
      byte[] var2 = var1;
      Objects.requireNonNull(var2, WindowContentHandlerBase.$("\u0018"));
      member_0542(var2.length);
   }

   public void Module_9F780A() {
      int var10001 = 3 >> 2;
      boolean var10003 = true;
      int var7 = var10001;
      this.member_04D8 = var7;
   }

   @Override
   public void writeByte(int var1) {
      int var10003 = 3 >> 1;
      member_0542(3 >> 1);
   }

   @Override
   public void writeDouble(double var1) {
      boolean var10003 = true;
      member_0542(8);
   }

   @Override
   public void writeFloat(float var1) {
      boolean var10003 = true;
      member_0542(4);
   }

   @Override
   public void writeShort(int var1) {
      boolean var10003 = true;
      member_0542(2);
   }

   @Override
   public void writeBytes(String var1) {
      String var2 = var1;
      Objects.requireNonNull(var2, WindowContentHandlerBase.$("\t"));
      member_0542(String.length());
   }

   @Override
   public void writeInt(int var1) {
      boolean var10003 = true;
      member_0542(4);
   }

   public int method_0496() {
      return this.member_04D8;
   }

   @Override
   public void writeChars(String var1) {
      String var2 = var1;
      Objects.requireNonNull(var2, ContextAction.$("\u0002"));
      int var10003 = String.length();
      boolean var10006 = true;
      member_0542(Math.multiplyExact(var10003, 2));
   }

   @Override
   public void writeChar(int var1) {
      boolean var10003 = true;
      member_0542(2);
   }

   @Override
   public void writeUTF(String var1) {
      int[] var10000 = AutoCloseableImpl.Rusherhack$42();
      Objects.requireNonNull(var1, WindowContentHandlerBase.$("\t"));
      Object var10002 = 2 & 5;
      boolean var10004 = true;
      Object var5 = var10002;
      var10002 = 3 & 4;
      var10004 = true;
      int var8 = (int)var10002;
      int[] var4 = var10000;

      Object var10001;
      while (true) {
         if (!(var1 < String.length())) {
            var10001 = var5;
            var10002 = 65535;
            break;
         }

         var10001 = var1;
         int var7;
         var10002 = var7 = String.charAt(var8);
         int var10003 = 4 ^ 5;
         int var10005 = 4 ^ 5;
         if (var4 == null) {
            break;
         }

         label72: {
            label61:
            if (var4 != null) {
               if (var10002 >= var10003) {
                  var10002 = var7;
                  var10003 = 127;
                  boolean var13 = true;
                  if (var4 == null) {
                     break label61;
                  }

                  if (var7 <= 127) {
                     var5++;
                     if (var4 != null) {
                        break label72;
                     }

                     Setting.member_01EC(!Setting.ResizeableWindowImpl3());
                  }
               }

               var10002 = var7;
               var10003 = 2047;
               boolean var14 = true;
            }

            if (var10002 > var10003) {
               var5 += 3;
               if (var4 != null) {
                  break label72;
               }
            }

            var5 += 2;
         }

         var8++;
      }

      if (var10001 > var10002) {
         throw new UTFDataFormatException("encoded string too long: " + var5 + " bytes");
      }

      var10004 = true;
      member_0542(2 + var5);
   }

   @Override
   public void write(int var1) {
      int var10003 = 2 ^ 3;
      member_0542(2 ^ 3);
   }

   private void member_0542(int var1) {
      int var9 = var1;
      DataOutputImpl var10 = this;
      int var8 = Math.addExact(var10.member_04D8, var9);
      var10.member_04D8 = var8;
   }

   @Override
   public void writeLong(long var1) {
      boolean var10003 = true;
      member_0542(8);
   }

   @Override
   public void write(byte[] var1, int var2, int var3) {
      int var4 = var3;
      Objects.requireNonNull(var1, ContextAction.$("\u0013"));
      Objects.checkFromIndexSize(var2, var4, var1.length);
      member_0542(var4);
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
