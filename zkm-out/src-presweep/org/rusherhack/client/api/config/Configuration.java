package org.rusherhack.client.api.config;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.HashMap;
import java.util.Map;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.ui.ElementHandlerBase;
import org.rusherhack.client.impl.Á;
import org.rusherhack.client.impl.render.RenderImpl7;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.logging.ILogger;
import org.rusherhack.core.serialize.ISerializable;

public abstract class Configuration implements INamed {
   private final String Rusherhack$38;
   public final ILogger logger;
   public static final Path CONFIG_DIRECTORY = RusherHackAPI.getConfigPath();
   public int loadPriority;
   private final File Rusherhack$111;
   private static final Map g = new HashMap(13);

   public int getLoadPriority() {
      return this.loadPriority;
   }

   public void setLoadPriority(int var1) {
      int var9 = var1;
      Configuration var10 = this;
      int var8 = var9;
      var10.loadPriority = var8;
   }

   static {
      boolean var10000 = false;
   }

   public File createTempFile() {
      String[] var3 = ElementHandlerBase.È();

      try {
         RusherHackAPI.getPath();
         Path var15 = Path.resolve(Á.Ӿ("32*'"));
         Object var16 = null;
         File var19 = Path.toFile();
         File.mkdirs();
         String var10005 = RenderImpl7.C_022D(">k}o");
         int var20 = 3 >> 2;
         boolean var10008 = true;
         FileAttribute[] var21 = new FileAttribute[var20];
         var10008 = true;
         FileAttribute[] var10 = var21;
         String var11 = var10005;
         File var12 = var19;
         Files.createTempFile(var15, (String)var12, var11, var10);
         File var5 = Path.toFile();
         File.deleteOnExit();
         return var5;
      } catch (Exception var14) {
         String var10001 = Á.Ӿ("\u0011&>+2#w38g452&#\"w32*'g4(9!> w!>+2");
         int var10004 = 3 >> 1;
         Object[] var10002 = new Object[3 >> 1];
         int var17 = 1;
         var17 = 3 >> 2;
         boolean var10006 = true;
         var10002[var17] = var14;
         Object[] var13 = var10002;
         ILog.warn(var10001, var13);
         return null;
      }
   }

   public Configuration(File var1) {
      File var2 = var1;
      Configuration var3 = this;
      String[] var10001 = var2.getName().split(RenderImpl7.C_022D("L1"));
      int var10002 = 2 & 5;
      boolean var10004 = true;
      this(var10001[var10002], var2);
   }

   @Override
   public String getName() {
      return this.Rusherhack$38;
   }

   public abstract void write(ISerializable<?> var1);

   public File getFile() {
      return this.Rusherhack$111;
   }

   public abstract void read(ISerializable<?> var1);

   public Configuration(String var1, File var2) {
      String var6 = var1;
      Configuration var7 = this;
      ElementHandlerBase.È();
      super();
      var7.Rusherhack$38 = var6;
      var7.Rusherhack$111 = var2;
      var7.logger = RusherHackAPI.createLogger("Config/" + var6);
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
