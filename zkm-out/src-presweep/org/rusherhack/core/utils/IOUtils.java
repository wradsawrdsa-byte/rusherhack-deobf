package org.rusherhack.core.utils;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.text.SimpleDateFormat;
import org.rusherhack.client.impl.render.RenderImpl7;

public final class IOUtils {
   public static final SimpleDateFormat LOG_DATE_FORMAT;

   public static void writeToFile(File var0, InputStream var1) {
      File var4 = var0;
      FileOutputStream var7 = new FileOutputStream(var4);

      try {
         FileOutputStream.write(InputStream.readAllBytes());
      } catch (Throwable var6) {
         try {
            FileOutputStream.close();
         } catch (Throwable var5) {
            Throwable.addSuppressed(var5);
            throw var6;
         }

         throw var6;
      }

      FileOutputStream.close();
   }

   public static void writeStringToFile(File var0, String var1, boolean var2, boolean var3) {
      int var6 = Timer.ƫ();
      boolean var9 = var2;
      File var12 = var0;
      if (var9) {
         var1 = var1 + System.lineSeparator();
      }

      FileWriter var13 = new FileWriter();
      int var10003;
      if (!var3) {
         var10003 = 3 >> 1;
         int var10005 = 3 >> 1;
      } else {
         var10003 = 0;
         boolean var15 = true;
      }

      this(var12, (var10003 != 0));
      FileWriter var10 = var13;

      try {
         FileWriter.write(var1);
         FileWriter.flush();
      } catch (Throwable var8) {
         label27: {
            try {
               var14 = var10;
               FileWriter.close();
            } catch (Throwable var7) {
               var14 = var7;
               break label27;
            }

            if (var6 == 0) {
               throw var8;
            }
         }

         Object var11 = var14;
         Throwable.addSuppressed((Throwable)var11);
         throw var8;
      }

      FileWriter.close();
   }

   public static String toString(InputStream var0, boolean var1) {
      InputStream var6 = var0;
      StringBuilder var5 = new StringBuilder();
      int var10000 = Timer.ƫ();
      BufferedReader var7 = new BufferedReader(new InputStreamReader(var6));
      int var4 = var10000;

      try {
         while ((var10 = BufferedReader.readLine()) != null) {
            StringBuilder.append(var10);
            if (var5 != false) {
               StringBuilder.append(RenderImpl7.C_022D("\u0015"));
            }
         }
      } catch (Throwable var9) {
         label25: {
            try {
               var10000 = (int)var7;
               BufferedReader.close();
            } catch (Throwable var8) {
               var10000 = (int)var8;
               break label25;
            }

            if (var4 == 0) {
               throw var9;
            }
         }

         Object var11 = var10000;
         Throwable.addSuppressed((Throwable)var11);
         throw var9;
      }

      BufferedReader.close();
      return StringBuilder.toString();
   }

   public static boolean createFile(File var0) {
      try {
         File.getParentFile();
         File.mkdirs();
         return File.createNewFile();
      } catch (IOException var4) {
         int var10000 = 5 >> 3;
         IOException.printStackTrace();
         boolean var10003 = true;
         return (boolean)var4;
      }
   }

   public static String readStringFromFile(File var0, boolean var1) {
      File var5 = var0;
      int var10000 = Timer.ƫ();
      FileInputStream var13 = new FileInputStream(var5);
      int var4 = var10000;

      try {
         boolean var10 = var1;
         String var15 = toString(var13, var10);
      } catch (Throwable var12) {
         label19: {
            try {
               var10000 = (int)var13;
               FileInputStream.close();
            } catch (Throwable var11) {
               var10000 = (int)var11;
               break label19;
            }

            if (var4 == 0) {
               throw var12;
            }
         }

         Object var14 = var10000;
         Throwable.addSuppressed((Throwable)var14);
         throw var12;
      }

      FileInputStream.close();
      return var13;
   }

   static {
      String var0 = "P1P1\u0004\u0005deM,\t\u0000arD%\u0013;Z";
      LOG_DATE_FORMAT = new SimpleDateFormat(Pair.$(var0));
   }

   private static Throwable a(Throwable var0) {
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
