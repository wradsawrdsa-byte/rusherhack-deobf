package org.rusherhack.client.api.config;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.HashMap;
import java.util.Map;
import org.rusherhack.client.api.feature.command.arg.PlayerReference;
import org.rusherhack.client.api.ui.ElementHandlerBase;
import org.rusherhack.core.command.exceptions.CommandException;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.serialize.ISerializable;
import org.rusherhack.core.serialize.TextSerializable;
import org.rusherhack.core.utils.IOUtils;

public final class TextConfiguration extends Configuration {
   private boolean Rusherhack$134;
   private static final Map h = new HashMap(13);

   public TextConfiguration allowNewLines() {
      int var7 = 4 ^ 5;
      this.Rusherhack$134 = (var7 != 0);
      return this;
   }

   @Override
   public void write(ISerializable<?> var1) {
      String[] var4 = ElementHandlerBase.È();
      ISerializable var10000 = var1;
      if (var4 == null) {
         if (!(var1 instanceof TextSerializable)) {
            return;
         }

         var10000 = var1;
      }

      var1 = (TextSerializable)var10000;
      File var7;
      File var10001 = var7 = Configuration.getFile();
      if (var4 == null) {
         if (!File.exists()) {
            File.getParentFile();
            File.mkdirs();
         }

         Configuration.createTempFile();
      }

      File var6 = var10001;
      if (var10001 == null) {
         ILog.error("Could not create temp file for " + File.getName());
      } else {
         try {
            int var31 = 3 >> 2;
            boolean var36 = true;
            FileWriter var24 = new FileWriter(var6, (var31 != 0));

            try {
               FileWriter.write((String)ISerializable.serialize());
               FileWriter.flush();
            } catch (Throwable var22) {
               label53: {
                  try {
                     var26 = var24;
                     FileWriter.close();
                  } catch (Throwable var21) {
                     var26 = var21;
                     break label53;
                  }

                  if (var4 == null) {
                     throw var22;
                  }
               }

               Object var8 = var26;
               Throwable.addSuppressed((Throwable)var8);
               throw var22;
            }

            FileWriter.close();
         } catch (Exception var23) {
            PlayerReference.$(
               " \u000b\u000f\u0006\u0003\u000eF\u001e\tJ\u0011\u0018\u000f\u001e\u0003J\u0012\u000f\u000b\u001aF\t\t\u0004\u0000\u0003\u0001J\u0000\u0003\n\u000f\\J\u001dZ\u001b"
            );
            int var10004 = 1;
            Object[] var10002 = new Object[2];
            var10004 = true;
            var10004 = 3 ^ 3;
            boolean var10006 = true;
            ((Object[])var10004)[var7] = (int)File.getName();
            int var10007 = 4 ^ 5;
            var10002[4 ^ 5] = var23;
            Object[] var13 = var10002;
            ILog.error((String)var10002, var13);
            return;
         }

         try {
            try {
               File.toPath();
               Path var42 = File.toPath();
               int var10011 = 1;
               CopyOption[] var10009 = new CopyOption[2];
               var10011 = true;
               var10011 = 3 & 4;
               int var10013 = 1;
               var10009[var10011] = StandardCopyOption.ATOMIC_MOVE;
               var10013 = 4 ^ 5;
               var10009[4 ^ 5] = StandardCopyOption.REPLACE_EXISTING;
               CopyOption[] var14 = var10009;
               Path var15 = var42;
               Files.move((Path)var7, var15, var14);
            } catch (AtomicMoveNotSupportedException var19) {
               File.toPath();
               Path var10003 = File.toPath();
               int var38 = 5 >> 2;
               CopyOption[] var35 = new CopyOption[5 >> 2];
               int var39 = 1;
               var39 = 3 >> 2;
               boolean var10008 = true;
               var35[var39] = StandardCopyOption.REPLACE_EXISTING;
               CopyOption[] var16 = var35;
               Path var17 = var10003;
               Files.move((Path)var7, var17, var16);
            }
         } catch (Exception var20) {
            CommandException.$("|sS~_v\u001afU2M`Sf_2Y}TtSu\u001atS~_(\u001ai\no");
            int var32 = 1;
            Object[] var28 = new Object[2];
            var32 = true;
            var32 = 3 & 4;
            boolean var37 = true;
            ((Object[])var32)[var7] = (int)File.getName();
            int var41 = 4 ^ 5;
            var28[4 ^ 5] = var20;
            Object[] var18 = var28;
            ILog.error((String)var28, var18);
         }

         File.delete();
      }
   }

   public TextConfiguration(String var1, File var2) {
      File var10 = var2;
      TextConfiguration var11 = this;
      int var10001 = 5 >> 3;
      this(var1, var10);
      boolean var10003 = true;
      int var9 = var10001;
      var11.Rusherhack$134 = (var9 != 0);
   }

   public static TextConfiguration createConfiguration(String var0) {
      TextConfiguration var10001 = new TextConfiguration();
      File var10003 = new File();
      this(Path.toFile(), var0 + ".txt");
      this(var10003, var10003);
      return var10001;
   }

   public TextConfiguration(File var1) {
      File var9 = var1;
      TextConfiguration var10 = this;
      int var10001 = 5 >> 3;
      this(var9);
      boolean var10003 = true;
      int var8 = var10001;
      var10.Rusherhack$134 = (var8 != 0);
   }

   @Override
   public void read(ISerializable<?> var1) {
      String[] var4 = ElementHandlerBase.È();
      ISerializable var17 = var1;
      TextConfiguration var19 = this;
      ISerializable var20 = var17;
      if (var4 == null) {
         if (!(var17 instanceof TextSerializable)) {
            return;
         }

         var20 = var17;
      }

      TextSerializable var5 = (TextSerializable)var20;
      File var6 = Configuration.getFile();
      if (!File.exists()) {
         write(var17);
      }

      try {
         FileInputStream var18 = new FileInputStream(var6);

         try {
            boolean var12 = var19.Rusherhack$134;
            ISerializable.deserialize(IOUtils.toString(var18, var12));
         } catch (Throwable var15) {
            try {
               FileInputStream.close();
            } catch (Throwable var14) {
               Throwable.addSuppressed(var14);
               throw var15;
            }

            throw var15;
         }

         FileInputStream.close();
      } catch (Exception var16) {
         PlayerReference.$(
            " \u000b\u000f\u0006\u0003\u000eF\u001e\tJ\u0014\u000f\u0007\u000eF\t\t\u0004\u0000\u0003\u0001\u001f\u0014\u000b\u0012\u0003\t\u0004F\f\u0014\u0005\u000bJ\u0000\u0003\n\u000f\\J\u001dZ\u001b"
         );
         int var10004 = 1;
         Object[] var10002 = new Object[2];
         var10004 = true;
         var10004 = 3 ^ 3;
         boolean var10006 = true;
         ((Object[])var10004)[var6] = (int)File.getName();
         int var10007 = 5 >> 2;
         var10002[5 >> 2] = var16;
         Object[] var13 = var10002;
         ILog.error((String)var10002, var13);
      }
   }

   public static TextConfiguration createConfiguration(String var0, String var1) {
      String var2 = var1;
      var1 = var0;
      new TextConfiguration();
      String var10002 = var1 + "/" + var2;
      Path var10005 = Configuration.CONFIG_DIRECTORY;
      this(Path.toFile(), var2 + ".txt");
      Object var10003;
      new File((String)var10003, var10005);
      return var10002;
   }

   private static Throwable a(Throwable var0) {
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
