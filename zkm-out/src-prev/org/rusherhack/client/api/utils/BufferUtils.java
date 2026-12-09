package org.rusherhack.client.api.utils;

import java.io.File;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.lwjgl.system.MemoryUtil;
import org.lwjgl.system.MemoryUtil.MemoryAllocator;

public final class BufferUtils {
   public static final MemoryAllocator ALLOCATOR;
   private static final long a = 122082851700415L;
   private static final long e;

   public static ByteBuffer resize(ByteBuffer var0, int var1) {
      String var4 = ItemUtils.ү();
      int var7 = var1;
      ByteBuffer var8 = var0;
      long var5;
      if ((var5 = MemoryAllocator.realloc(MemoryUtil.memAddress0(var8), var7)) == 0L) {
         OutOfMemoryError var10002 = new OutOfMemoryError();
         this("Failed to resize buffer from " + ByteBuffer.capacity() + " bytes to " + var7 + " bytes");
         throw var10002;
      } else {
         return MemoryUtil.memByteBuffer(var5, var7);
      }
   }

   public static ByteBuffer resourceToByteBuffer(ClassLoader var0, String var1) {
      String var2 = var1;
      return inputStreamToByteBuffer(ClassLoader.getResourceAsStream(var2));
   }

   public static ByteBuffer fileToByteBuffer(File var0) {
      Path var10001 = File.toPath();
      int var10002 = 5 >> 3;
      boolean var10004 = true;
      OpenOption[] var8 = new OpenOption[var10002];
      var10004 = true;
      OpenOption[] var7 = var8;
      return inputStreamToByteBuffer(Files.newInputStream(var10001, var7));
   }

   public static ByteBuffer inputStreamToByteBuffer(InputStream var0) {
      InputStream var4 = var0;
      int var10000 = (int)e;
      boolean var10002 = true;
      ByteBuffer var3 = MemoryUtil.memAlloc(var10000);
      ReadableByteChannel var13 = Channels.newChannel(var4);

      try {
         while (true) {
            int var5;
            int var10001 = var5 = ReadableByteChannel.read(var3);
            boolean var10004 = true;
            if (var10001 == -1) {
               break;
            }

            if (var5 == 0) {
               int var10003 = ByteBuffer.capacity();
               int var10006 = 1;
               var10003 *= 3;
               var10006 = 2 ^ 3;
               int var10 = var10003 >> (2 ^ 3);
               var3 = MemoryUtil.memRealloc(var3, var10);
            }
         }
      } catch (Throwable var12) {
         if (var13 != null) {
            try {
               ReadableByteChannel.close();
               throw var13;
            } catch (Throwable var11) {
               Throwable.addSuppressed(var11);
            }
         }

         throw var12;
      }

      if (var13 != null) {
         ReadableByteChannel.close();
      }

      boolean var10005 = true;
      ByteBuffer.put((byte)0);
      ByteBuffer.flip();
      return var3;
   }

   public static ByteBuffer create(int var0) {
      String var3 = ItemUtils.ү();
      long var4;
      if ((var4 = MemoryAllocator.malloc(var0)) == 0L) {
         throw new OutOfMemoryError("Failed to allocate " + var0 + " bytes");
      } else {
         return MemoryUtil.memByteBuffer(var4, var0);
      }
   }

   static {
      long var14 = a ^ 98436259039038L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var14 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = -6862442268621467003L;
      int var4 = (int)var0.doFinal(new byte[]{(byte)(var2 >>> 56), (byte)(var2 >>> 48), (byte)(var2 >>> 40), (byte)(var2 >>> 32), (byte)(var2 >>> 24), (byte)(var2 >>> 16), (byte)(var2 >>> 8), (byte)var2});
      long var17 = (((Object[])var4)[0] & 255L) << 56 | (((Object[])var4)[1] & 255L) << 48 | (((Object[])var4)[2] & 255L) << 40 | (((Object[])var4)[3] & 255L) << 32 | (((Object[])var4)[4] & 255L) << 24 | (((Object[])var4)[5] & 255L) << 16 | (((Object[])var4)[6] & 255L) << 8 | ((Object[])var4)[7] & 255L;
      int var10001 = -1;
      e = var17;
      int var16 = 5 >> 3;
      boolean var18 = true;
      ALLOCATOR = MemoryUtil.getAllocator((var16 != 0));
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
