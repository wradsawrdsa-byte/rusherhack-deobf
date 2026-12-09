package org.rusherhack.client.impl;

import java.io.File;
import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.HashMap;
import java.util.Map;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.api.plugin.IPlugin;
import org.rusherhack.core.command.CommandUtils;
import org.rusherhack.core.logging.Logger;

public final class URLClassLoaderImpl extends URLClassLoader {
   private final HashMap<String, byte[]> ȓ;
   private final File EventImpl10;
   private static final boolean Rusherhack$78 = String.equals(CommandUtils.$("9S8D"));
   public final HashMap<String, byte[]> Z;
   private static final Map d = new HashMap(13);

   public IPlugin Module_EA4702(RusherhackImpl31 var1) {
      String var2 = RusherhackImpl31.Module_812EEF();
      loadClass(db.a(var2));
      int var10003 = 3 ^ 3;
      boolean var10005 = true;
      Class[] var3 = new Class[var10003];
      var10005 = true;
      Class.getDeclaredConstructor(var3);
      int var10004 = 2 & 5;
      boolean var10006 = true;
      Object[] var4 = new Object[var10004];
      var10006 = true;
      return (IPlugin)Constructor.newInstance(var4);
   }

   public URLClassLoaderImpl(File var1) {
      File var2 = var1;
      URLClassLoaderImpl var3 = this;
      String var10001 = "RusherHack-Plugin/" + var2.getName();
      int var10002 = 5 >> 3;
      boolean var10004 = true;
      URL[] var4 = new URL[var10002];
      var10004 = true;
      this(var10001, var4, org.rusherhack.client.RusherhackImpl49.class.getClassLoader());
      var3.ȓ = new HashMap<>();
      var3.Z = new HashMap<>();
      var3.EventImpl10 = var2;
      C_0203();
   }

   private void C_0203() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: invokestatic org/rusherhack/client/impl/RusherhackImpl31.Η ()I
      // 003: istore 3
      // 004: aload 0
      // 005: astore 6
      // 007: new java/util/jar/JarFile
      // 00a: dup
      // 00b: aload 6
      // 00d: checkcast org/rusherhack/client/impl/URLClassLoaderImpl
      // 010: getfield org/rusherhack/client/impl/URLClassLoaderImpl.EventImpl10 Ljava/io/File;
      // 013: invokespecial java/util/jar/JarFile.<init> (Ljava/io/File;)V
      // 016: astore 7
      // 018: aload 7
      // 01a: invokestatic java/util/jar/JarFile.entries ()Ljava/util/Enumeration;
      // 01d: astore 5
      // 01f: aload 5
      // 021: invokestatic java/util/Enumeration.hasMoreElements ()Z
      // 024: ifeq 161
      // 027: iload 3
      // 028: ifne 166
      // 02b: goto 035
      // 02e: checkcast java/lang/Throwable
      // 031: invokestatic org/rusherhack/client/impl/URLClassLoaderImpl.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 034: athrow
      // 035: aload 5
      // 037: invokestatic java/util/Enumeration.nextElement ()Ljava/lang/Object;
      // 03a: checkcast java/util/zip/ZipEntry
      // 03d: dup
      // 03e: astore 0
      // 03f: invokestatic java/util/zip/ZipEntry.isDirectory ()Z
      // 042: ifeq 051
      // 045: aload 5
      // 047: goto 021
      // 04a: checkcast java/lang/Throwable
      // 04d: invokestatic org/rusherhack/client/impl/URLClassLoaderImpl.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 050: athrow
      // 051: aload 7
      // 053: aload 0
      // 054: checkcast java/util/zip/ZipEntry
      // 057: invokestatic java/util/jar/JarFile.getInputStream (Ljava/util/zip/ZipEntry;)Ljava/io/InputStream;
      // 05a: astore 4
      // 05c: aload 4
      // 05e: invokestatic java/io/InputStream.readAllBytes ()[B
      // 061: astore 8
      // 063: aload 0
      // 064: invokestatic java/util/zip/ZipEntry.getName ()Ljava/lang/String;
      // 067: iload 3
      // 068: ifne 0d5
      // 06b: ldc "cB!@>R"
      // 06d: checkcast java/lang/String
      // 070: invokestatic org/rusherhack/core/command/CommandUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 073: checkcast java/lang/CharSequence
      // 076: invokestatic java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 079: ifeq 0c4
      // 07c: goto 086
      // 07f: checkcast java/lang/Throwable
      // 082: invokestatic org/rusherhack/client/impl/URLClassLoaderImpl.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 085: athrow
      // 086: aload 0
      // 087: invokestatic java/util/zip/ZipEntry.getName ()Ljava/lang/String;
      // 08a: bipush 2
      // 08b: bipush 5
      // 08c: iand
      // 08d: bipush 1
      // 08e: dup
      // 08f: pop2
      // 090: aload 0
      // 091: invokestatic java/util/zip/ZipEntry.getName ()Ljava/lang/String;
      // 094: invokestatic java/lang/String.length ()I
      // 097: bipush 6
      // 099: bipush 1
      // 09a: dup
      // 09b: pop2
      // 09c: isub
      // 09d: invokestatic java/lang/String.substring (II)Ljava/lang/String;
      // 0a0: bipush 47
      // 0a2: bipush 1
      // 0a3: dup
      // 0a4: pop2
      // 0a5: bipush 46
      // 0a7: bipush 1
      // 0a8: dup
      // 0a9: pop2
      // 0aa: invokestatic java/lang/String.replace (CC)Ljava/lang/String;
      // 0ad: astore 9
      // 0af: aload 4
      // 0b1: aload 6
      // 0b3: checkcast org/rusherhack/client/impl/URLClassLoaderImpl
      // 0b6: getfield org/rusherhack/client/impl/URLClassLoaderImpl.ȓ Ljava/util/HashMap;
      // 0b9: aload 9
      // 0bb: aload 8
      // 0bd: invokestatic java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 0c0: pop
      // 0c1: goto 0d8
      // 0c4: aload 6
      // 0c6: checkcast org/rusherhack/client/impl/URLClassLoaderImpl
      // 0c9: getfield org/rusherhack/client/impl/URLClassLoaderImpl.Z Ljava/util/HashMap;
      // 0cc: aload 0
      // 0cd: invokestatic java/util/zip/ZipEntry.getName ()Ljava/lang/String;
      // 0d0: aload 8
      // 0d2: invokestatic java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 0d5: pop
      // 0d6: aload 4
      // 0d8: ifnull 01f
      // 0db: aload 4
      // 0dd: invokestatic java/io/InputStream.close ()V
      // 0e0: goto 01f
      // 0e3: astore 8
      // 0e5: aload 4
      // 0e7: iload 3
      // 0e8: ifne 0fa
      // 0eb: ifnull 10f
      // 0ee: goto 0f8
      // 0f1: checkcast java/lang/Throwable
      // 0f4: invokestatic org/rusherhack/client/impl/URLClassLoaderImpl.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0f7: athrow
      // 0f8: aload 4
      // 0fa: invokestatic java/io/InputStream.close ()V
      // 0fd: aload 8
      // 0ff: iload 3
      // 100: ifeq 111
      // 103: astore 9
      // 105: aload 8
      // 107: aload 9
      // 109: checkcast java/lang/Throwable
      // 10c: invokestatic java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 10f: aload 8
      // 111: athrow
      // 112: astore 4
      // 114: getstatic org/rusherhack/client/C_045F.Module_E56D34 Lorg/rusherhack/core/logging/Logger;
      // 117: ldc "t0C-Cb]-P&X,VbW+]'\u00119\u0001?\u0011+_bA.D%X,\u00119\u0000?"
      // 119: checkcast java/lang/String
      // 11c: invokestatic org/rusherhack/client/api/feature/command/arg/EnchantReference.$ (Ljava/lang/String;)Ljava/lang/String;
      // 11f: bipush 3
      // 120: bipush 1
      // 121: dup
      // 122: pop2
      // 123: anewarray 48
      // 126: bipush 1
      // 127: dup
      // 128: pop2
      // 129: dup
      // 12a: bipush 5
      // 12b: bipush 3
      // 12c: ishr
      // 12d: bipush 1
      // 12e: dup
      // 12f: pop2
      // 130: aload 0
      // 131: invokestatic java/util/zip/ZipEntry.getName ()Ljava/lang/String;
      // 134: aastore
      // 135: dup
      // 136: bipush 2
      // 137: bipush 3
      // 138: ixor
      // 139: dup
      // 13a: dup
      // 13b: pop2
      // 13c: aload 6
      // 13e: checkcast org/rusherhack/client/impl/URLClassLoaderImpl
      // 141: getfield org/rusherhack/client/impl/URLClassLoaderImpl.EventImpl10 Ljava/io/File;
      // 144: invokestatic java/io/File.getName ()Ljava/lang/String;
      // 147: aastore
      // 148: dup
      // 149: bipush 2
      // 14a: bipush 1
      // 14b: dup
      // 14c: pop2
      // 14d: aload 4
      // 14f: aastore
      // 150: astore 14
      // 152: checkcast java/lang/String
      // 155: aload 14
      // 157: checkcast [Ljava/lang/Object;
      // 15a: invokestatic org/rusherhack/core/logging/ILog.error (Ljava/lang/String;[Ljava/lang/Object;)V
      // 15d: iload 3
      // 15e: ifeq 01f
      // 161: aload 7
      // 163: invokestatic java/util/jar/JarFile.close ()V
      // 166: return
      // 167: astore 5
      // 169: aload 7
      // 16b: invokestatic java/util/jar/JarFile.close ()V
      // 16e: aload 5
      // 170: iload 3
      // 171: ifeq 17f
      // 174: astore 0
      // 175: aload 5
      // 177: dup
      // 178: aload 0
      // 179: checkcast java/lang/Throwable
      // 17c: invokestatic java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 17f: athrow
      // 180: astore 7
      // 182: getstatic org/rusherhack/client/C_045F.Module_E56D34 Lorg/rusherhack/core/logging/Logger;
      // 185: ldc "d?S\"SmM\"@)H#Fm@>R(U>\u0001+N?\u0001=M8F$OmZ}\\"
      // 187: checkcast java/lang/String
      // 18a: invokestatic org/rusherhack/core/command/CommandUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 18d: bipush 2
      // 18e: bipush 1
      // 18f: dup
      // 190: pop2
      // 191: anewarray 48
      // 194: bipush 1
      // 195: dup
      // 196: pop2
      // 197: dup
      // 198: bipush 3
      // 199: bipush 2
      // 19a: ishr
      // 19b: bipush 1
      // 19c: dup
      // 19d: pop2
      // 19e: aload 6
      // 1a0: checkcast org/rusherhack/client/impl/URLClassLoaderImpl
      // 1a3: getfield org/rusherhack/client/impl/URLClassLoaderImpl.EventImpl10 Ljava/io/File;
      // 1a6: invokestatic java/io/File.getName ()Ljava/lang/String;
      // 1a9: aastore
      // 1aa: dup
      // 1ab: bipush 3
      // 1ac: bipush 5
      // 1ad: iand
      // 1ae: dup
      // 1af: dup
      // 1b0: pop2
      // 1b1: aload 7
      // 1b3: aastore
      // 1b4: astore 15
      // 1b6: checkcast java/lang/String
      // 1b9: aload 15
      // 1bb: checkcast [Ljava/lang/Object;
      // 1be: invokestatic org/rusherhack/core/logging/ILog.error (Ljava/lang/String;[Ljava/lang/Object;)V
      // 1c1: return
      // try (40 -> 93): 106 java/lang/Throwable
      // try (93 -> 101): 106 java/lang/Throwable
      // try (115 -> 117): 120 java/lang/Throwable
      // try (35 -> 93): 127 java/lang/Throwable
      // try (93 -> 127): 127 java/lang/Throwable
      // try (11 -> 35): 179 java/lang/Throwable
      // try (35 -> 93): 179 java/lang/Throwable
      // try (93 -> 127): 179 java/lang/Throwable
      // try (127 -> 176): 179 java/lang/Throwable
      // try (180 -> 182): 185 java/lang/Throwable
      // try (4 -> 35): 192 java/lang/Exception
      // try (35 -> 93): 192 java/lang/Exception
      // try (93 -> 127): 192 java/lang/Exception
      // try (127 -> 192): 192 java/lang/Exception
   }

   @Override
   public InputStream getResourceAsStream(String var1) {
      String var2 = var1;
      URLClassLoaderImpl var3 = this;
      if (Rusherhack$78) {
         Logger.info("PluginClassLoader getResourceAsStream: " + var2);
      }

      return var3.getResourceAsStream(var2);
   }

   static {
      String var10000 = CommandUtils.$("?T>I(S%@.JcQ!T*H#e(C8F");
      String var26 = EnchantReference.$("$P.B'");
      System.getProperty(var10000, var26);
   }

   @Override
   public URL findResource(String var1) {
      int var4 = RusherhackImpl31.Module_43DA93();
      String var7 = var1;
      URLClassLoaderImpl var8 = this;
      HashMap var9 = Rusherhack$78;
      if (var4 != 0) {
         if (Rusherhack$78) {
            Logger.info("PluginClassLoader findResource: " + var7);
         }

         if (var4 == 0) {
            return var8.findResource(var7);
         }

         var9 = var8.Z;
         HashMap.containsKey(var7);
      }

      if (var9 != false) {
         try {
            String var10002 = EnchantReference.$("C7B*T0Y#R)n2]7V+_\u001dC'B-D0R'");
            boolean var10006 = true;
            return new URL(var10002, null, -1, var7, new Ξ(var8));
         } catch (MalformedURLException var6) {
            MalformedURLException.printStackTrace();
         }
      }

      return var8.findResource(var7);
   }

   @Nullable
   @Override
   public URL getResource(String var1) {
      String var2 = var1;
      URLClassLoaderImpl var3 = this;
      if (Rusherhack$78) {
         Logger.info("PluginClassLoader getResource: " + var2);
      }

      return var3.getResource(var2);
   }

   @Override
   public Class<?> loadClass(String var1) {
      String var2 = var1;
      URLClassLoaderImpl var3 = this;
      if (Rusherhack$78) {
         Logger.info("PluginClassLoader loadClass: " + var2);
      }

      int var10002 = 3 >> 2;
      boolean var10004 = true;
      return var3.loadClass(db.a(var2), (var10002 != 0));
   }

   @Override
   public void close() {
      super.close();
   }

   @Override
   public Class<?> findClass(String var1) {
      int var4 = RusherhackImpl31.Module_43DA93();
      String var13 = var1;
      URLClassLoaderImpl var14 = this;
      HashMap var15 = Rusherhack$78;
      if (var4 != 0) {
         if (Rusherhack$78) {
            Logger.info("PluginClassLoader findClass: " + var13);
         }

         if (var4 == 0) {
            return var14.findClass(var13);
         }

         var15 = var14.ȓ;
         HashMap.containsKey(var13);
      }

      if (var15 != false) {
         int var5 = (int)((byte[])HashMap.get(var13));
         int var10003 = 3 ^ 3;
         boolean var10005 = true;
         int var10 = ((Object[])var5).length;
         int var11 = var10003;
         byte[] var12 = (byte[])var5;
         return defineClass(var13, var12, var11, var10);
      } else {
         return var14.findClass(var13);
      }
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
