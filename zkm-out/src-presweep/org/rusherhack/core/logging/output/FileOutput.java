package org.rusherhack.core.logging.output;

import java.io.File;
import java.nio.file.Path;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.impl.render.RenderImpl7;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.notification.type.Notification;
import org.rusherhack.core.utils.IOUtils;

public class FileOutput implements ILog {
   public static final SimpleDateFormat DATE_FORMAT;
   private File Rusherhack$61;
   private static String Module_6562B6;
   private static final long b = 78276600776504L;
   private static final Map i = new HashMap(13);
   private static final long j;

   public FileOutput(Path var1) {
      Path var9 = var1;
      FileOutput var10 = this;
      super();
      Object var8 = null;
      var10.Rusherhack$61 = (File)var8;
      Ѷ(var9);
   }

   @Override
   public void debug(String var1) {
      String var9 = var1;
      String var10001 = RenderImpl7.C_022D("[U]EX");
      String var8 = var9;
      TextHudElementImpl16(var10001, var8);
   }

   @Override
   public void error(String var1) {
      String var9 = var1;
      String var10001 = Notification.$("f\nq\u0017q");
      String var8 = var9;
      TextHudElementImpl16(var10001, var8);
   }

   private void TextHudElementImpl16(String var1, String var2) {
      long var3;
      String var5;
      label57: {
         label60: {
            var3 = b ^ 108033652293161L;
            var5 = C_00CC();
            var16 = var1;
            var18 = this;
            if (var5 == null) {
               if (var18.Rusherhack$61 == null) {
                  return;
               }

               if (var5 != null) {
                  break label60;
               }
            }

            if (File.exists()) {
               break label57;
            }
         }

         File.getParentFile();
         Ѷ(File.toPath());
      }

      label62: {
         String var10001 = var16;
         if (var5 == null) {
            if (var16 == null) {
               break label62;
            }

            var10001 = var16;
         }

         if (var5 == null) {
            if (String.isEmpty()) {
               break label62;
            }

            String var10002 = Notification.$("x}P\u0005\u0003}P");
            int var10005 = 1;
            Object[] var10003 = new Object[2];
            var10005 = true;
            var10005 = 3 & 4;
            int var10007 = 1;
            var10003[var10005] = var16;
            var10007 = 3 >> 1;
            var10003[3 >> 1] = var2;
            Object[] var10 = var10003;
            String.format(var10002, var10);
         }

         var2 = var10001;
      }

      Date var17 = Date.from(Instant.now());
      int var20 = 11768;
      long var21 = 5727445049619770283L ^ var3;
      RenderImpl7.C_022D("D5lM?5l");
      boolean var10004 = true;
      Object[] var22 = new Object[2];
      var10004 = true;
      var10004 = ((2 & 5) != 0);
      boolean var10006 = true;
      ((Object[])var18)[getTimestampFormat()] = SimpleDateFormat.format(var17);
      int var10008 = 2 ^ 3;
      ((Object[])var10004)[2 ^ 3] = (boolean)var2;
      Object var11 = var10004;
      var2 = String.format((String)var22, (Object[])var11);

      try {
         var10006 = true;
         int var27 = 3 >> 2;
         int var30 = 3 & 5;
         int var12 = var27;
         int var13 = var30;
         String var14 = var2;
         IOUtils.writeStringToFile(var18.Rusherhack$61, var14, (var13 != 0), (var12 != 0));
      } catch (Exception var15) {
         Exception.printStackTrace();
      }
   }

   public SimpleDateFormat getTimestampFormat() {
      return DATE_FORMAT;
   }

   @Override
   public void info(String var1) {
      String var9 = var1;
      String var10001 = Notification.$("\u0011m\u001el");
      String var8 = var9;
      TextHudElementImpl16(var10001, var8);
   }

   public FileOutput(File var1) {
      File var11 = var1;
      FileOutput var12 = this;
      C_00CC();
      super();
      Object var9 = null;
      var12.Rusherhack$61 = (File)var9;
      File var10 = var11;
      var12.Rusherhack$61 = var10;
   }

   @Override
   public void warn(String var1) {
      String var10 = var1;
      C_00CC();
      String var10002 = RenderImpl7.C_022D("G^BQ");
      String var9 = var10;
      TextHudElementImpl16(var10002, var9);
   }

   static {
      long var14 = b ^ 7829349409488L;
      Ϯ((String)null);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var14 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 931275121654256357L;
      int var4 = (int)var0.doFinal(new byte[]{(byte)(var2 >>> 56), (byte)(var2 >>> 48), (byte)(var2 >>> 40), (byte)(var2 >>> 32), (byte)(var2 >>> 24), (byte)(var2 >>> 16), (byte)(var2 >>> 8), (byte)var2});
      long var16 = (((Object[])var4)[0] & 255L) << 56 | (((Object[])var4)[1] & 255L) << 48 | (((Object[])var4)[2] & 255L) << 40 | (((Object[])var4)[3] & 255L) << 32 | (((Object[])var4)[4] & 255L) << 24 | (((Object[])var4)[5] & 255L) << 16 | (((Object[])var4)[6] & 255L) << 8 | ((Object[])var4)[7] & 255L;
      int var10001 = -1;
      j = var16;
      DATE_FORMAT = new SimpleDateFormat(RenderImpl7.C_022D("fifi2]R={t?XW*r}%cl"));
   }

   private void Ѷ(Path var1) {
      FileOutput var4 = this;
      if (var1 != null) {
         File var19 = Path.toFile();
         if (File.exists() || File.mkdirs()) {
            Notification.$("4B,F+WvO7D");
            File var17 = new File(var19, RenderImpl7.C_022D("|~dzck>s\u007fx"));
            if (File.exists()) {
               Notification.$("}PvO7D");
               int var10006 = 2 ^ 3;
               Object[] var10004 = new Object[2 ^ 3];
               int var23 = 1;
               var23 = 3 ^ 3;
               boolean var10008 = true;
               ((Object[])var23)[var17] = (int)File.lastModified();
               Object[] var14 = var10004;
               String var5 = String.format((String)var10004, var14);
               File var6 = new File(var19, var5);
               if (File.renameTo(var6) && IOUtils.createFile(var17)) {
                  File var15 = var17;
                  var4.Rusherhack$61 = var15;
               }
            } else if (IOUtils.createFile(var17)) {
               File var16 = var17;
               var4.Rusherhack$61 = var16;
            }

            File var21 = new File(var19, RenderImpl7.C_022D("~b|xvfz"));
            if (File.exists() || File.mkdirs()) {
               File[] var22;
               int var20 = (var22 = File.listFiles()).length;
               long var10007 = (long)(2 & 5);
               boolean var10009 = true;

               for (long var18 = var10007; var10007 < var20; var18++) {
                  File var7 = var22[var18];
                  var10007 = System.currentTimeMillis();
                  long var8 = var7 - File.lastModified();
                  File.getName();
                  if (String.endsWith(Notification.$("vO7D")) && TimeUnit.DAYS > TimeUnit.toMillis(j)) {
                     File var10012 = new File();
                     this(var7, File.getName());
                     File.renameTo(var10012);
                  }
               }
            }
         }
      }
   }

   public static void Ϯ(String var0) {
      Module_6562B6 = var0;
   }

   public static String C_00CC() {
      return Module_6562B6;
   }

   private static Exception a(Exception var0) {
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
