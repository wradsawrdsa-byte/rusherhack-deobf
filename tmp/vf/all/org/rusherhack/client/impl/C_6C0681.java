package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.local.LocalAccess;

public final class C_6C0681 implements IArg<IKey> {
   private static final long a = C_D10D50.a(-6183695635761423178L, -8601230465575947504L, MethodHandles.lookup().lookupClass()).a(39480412011257L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final Object[] h = new Object[40];
   private static final String[] i = new String[40];

   public IKey ѓ(CommandProcessingSink param1, String param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_6C0681.a J
      // 03: ldc2_w 55935444902737
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 5694282071183934898
      // 0b: lload 3
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_4E6970.Ĭ ()Z
      // 11: istore 5
      // 13: aload 0
      // 14: aload 2
      // 15: astore 0
      // 16: astore 2
      // 17: aload 0
      // 18: iload 5
      // 1a: ifne 6c
      // 1d: sipush 24005
      // 20: ldc2_w 5027837109499005510
      // 23: lload 3
      // 24: lxor
      // 25: pop2
      // 26: pop
      // 27: ldc ",R,X"
      // 29: ldc2_w 5695421262506137259
      // 2c: lload 3
      // 2d: pop2
      // 2e: pop2
      // 2f: checkcast java/lang/String
      // 32: pop
      // 33: ldc "NONE"
      // 35: ldc2_w 5695132087133785827
      // 38: lload 3
      // 39: pop2
      // 3a: pop2
      // 3b: checkcast java/lang/String
      // 3e: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 41: ifeq 6b
      // 44: goto 54
      // 47: ldc2_w 5694960584929566417
      // 4a: lload 3
      // 4b: pop2
      // 4c: pop2
      // 4d: checkcast net/minecraft/class_151
      // 50: invokestatic org/rusherhack/client/impl/C_6C0681.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 53: athrow
      // 54: ldc2_w 5694714521643881469
      // 57: lload 3
      // 58: pop2
      // 59: pop2
      // 5a: getstatic org/rusherhack/core/bind/key/NullKey.INSTANCE Lorg/rusherhack/core/bind/key/NullKey;
      // 5d: areturn
      // 5e: ldc2_w 5694960584929566417
      // 61: lload 3
      // 62: pop2
      // 63: pop2
      // 64: checkcast net/minecraft/class_151
      // 67: invokestatic org/rusherhack/client/impl/C_6C0681.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6a: athrow
      // 6b: aload 0
      // 6c: ldc2_w 5695593930307870939
      // 6f: lload 3
      // 70: pop2
      // 71: pop2
      // 72: checkcast java/lang/String
      // 75: invokestatic org/rusherhack/client/api/bind/key/GLFWConstants.fromLabel (Ljava/lang/String;)Lorg/rusherhack/core/bind/key/IKey;
      // 78: dup
      // 79: astore 1
      // 7a: iload 5
      // 7c: ifne be
      // 7f: instanceof org/rusherhack/core/bind/key/NullKey
      // 82: ifeq bd
      // 85: goto 95
      // 88: ldc2_w 5694960584929566417
      // 8b: lload 3
      // 8c: pop2
      // 8d: pop2
      // 8e: checkcast net/minecraft/class_151
      // 91: invokestatic org/rusherhack/client/impl/C_6C0681.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 94: athrow
      // 95: new org/rusherhack/core/command/exceptions/ArgumentException
      // 98: dup
      // 99: aload 0
      // 9a: sipush 28797
      // 9d: ldc2_w 3093276477776832507
      // a0: lload 3
      // a1: lxor
      // a2: pop2
      // a3: pop
      // a4: ldc "Unknown key: "
      // a6: swap
      // a7: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // ac: invokespecial org/rusherhack/core/command/exceptions/ArgumentException.<init> (Ljava/lang/String;)V
      // af: athrow
      // b0: ldc2_w 5694960584929566417
      // b3: lload 3
      // b4: pop2
      // b5: pop2
      // b6: checkcast net/minecraft/class_151
      // b9: invokestatic org/rusherhack/client/impl/C_6C0681.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // bc: athrow
      // bd: aload 1
      // be: areturn
   }

   @Override
   public List<String> getSuggestions(CommandProcessingSink param1, CommandData$ArgumentData param2, String param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_6C0681.a J
      // 003: ldc2_w 61105521054646
      // 006: lxor
      // 007: lstore 4
      // 009: aload 0
      // 00a: aload 1
      // 00b: astore 0
      // 00c: astore 1
      // 00d: ldc2_w -8688257005390507
      // 010: lload 4
      // 012: pop2
      // 013: pop2
      // 014: invokestatic org/rusherhack/client/impl/C_4E6970.Ĭ ()Z
      // 017: new java/util/ArrayList
      // 01a: dup
      // 01b: invokespecial java/util/ArrayList.<init> ()V
      // 01e: astore 0
      // 01f: istore 6
      // 021: aload 3
      // 022: ldc2_w -8654142873823856
      // 025: lload 4
      // 027: pop2
      // 028: pop2
      // 029: invokevirtual java/lang/String.isBlank ()Z
      // 02c: iload 6
      // 02e: ifne 070
      // 031: ifeq 08d
      // 034: goto 045
      // 037: ldc2_w -4621011917902282
      // 03a: lload 4
      // 03c: pop2
      // 03d: pop2
      // 03e: checkcast net/minecraft/class_151
      // 041: invokestatic org/rusherhack/client/impl/C_6C0681.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 044: athrow
      // 045: aload 0
      // 046: sipush 3294
      // 049: ldc2_w 458868279007407037
      // 04c: lload 4
      // 04e: lxor
      // 04f: pop2
      // 050: pop
      // 051: ldc "KEY"
      // 053: ldc2_w -4936577688096657
      // 056: lload 4
      // 058: pop2
      // 059: pop2
      // 05a: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 05f: goto 070
      // 062: ldc2_w -4621011917902282
      // 065: lload 4
      // 067: pop2
      // 068: pop2
      // 069: checkcast net/minecraft/class_151
      // 06c: invokestatic org/rusherhack/client/impl/C_6C0681.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06f: athrow
      // 070: aload 0
      // 071: dup_x1
      // 072: sipush 16283
      // 075: ldc2_w 8389677051050612985
      // 078: lload 4
      // 07a: lxor
      // 07b: pop2
      // 07c: pop
      // 07d: ldc "MOUSE"
      // 07f: ldc2_w -4936577688096657
      // 082: lload 4
      // 084: pop2
      // 085: pop2
      // 086: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 08b: pop2
      // 08c: areturn
      // 08d: ldc2_w -5443955472906075
      // 090: lload 4
      // 092: pop2
      // 093: pop2
      // 094: getstatic org/rusherhack/client/api/bind/key/GLFWConstants.KEYBOARD_MAP Lit/unimi/dsi/fastutil/ints/Int2ObjectMap;
      // 097: ldc2_w -9001619026493629
      // 09a: lload 4
      // 09c: pop2
      // 09d: pop2
      // 09e: invokeinterface it/unimi/dsi/fastutil/ints/Int2ObjectMap.values ()Lit/unimi/dsi/fastutil/objects/ObjectCollection; 1
      // 0a3: ldc2_w -5170447055283005
      // 0a6: lload 4
      // 0a8: pop2
      // 0a9: pop2
      // 0aa: invokeinterface it/unimi/dsi/fastutil/objects/ObjectCollection.iterator ()Lit/unimi/dsi/fastutil/objects/ObjectIterator; 1
      // 0af: astore 2
      // 0b0: aload 2
      // 0b1: ldc2_w -8786043985903427
      // 0b4: lload 4
      // 0b6: pop2
      // 0b7: pop2
      // 0b8: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0bd: ifeq 123
      // 0c0: aload 2
      // 0c1: ldc2_w -4851904862671777
      // 0c4: lload 4
      // 0c6: pop2
      // 0c7: pop2
      // 0c8: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0cd: checkcast [Ljava/lang/String;
      // 0d0: dup
      // 0d1: pop
      // 0d2: astore 7
      // 0d4: aload 7
      // 0d6: arraylength
      // 0d7: istore 8
      // 0d9: bipush 2
      // 0da: bipush 5
      // 0db: iand
      // 0dc: bipush 1
      // 0dd: dup
      // 0de: pop2
      // 0df: dup
      // 0e0: istore 9
      // 0e2: iload 8
      // 0e4: if_icmpge 0b0
      // 0e7: aload 7
      // 0e9: iload 9
      // 0eb: aaload
      // 0ec: astore 10
      // 0ee: aload 0
      // 0ef: iinc 9 1
      // 0f2: aload 10
      // 0f4: sipush 4066
      // 0f7: ldc2_w 1493635705838561410
      // 0fa: lload 4
      // 0fc: lxor
      // 0fd: pop2
      // 0fe: pop
      // 0ff: ldc "KEY_"
      // 101: swap
      // 102: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 107: ldc2_w -4936577688096657
      // 10a: lload 4
      // 10c: pop2
      // 10d: pop2
      // 10e: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 113: pop
      // 114: iload 9
      // 116: iload 6
      // 118: ifne 0df
      // 11b: iload 6
      // 11d: ifne 0bd
      // 120: goto 0e2
      // 123: ldc2_w -8554516053805762
      // 126: lload 4
      // 128: pop2
      // 129: pop2
      // 12a: getstatic org/rusherhack/client/api/bind/key/GLFWConstants.MOUSE_MAP Lit/unimi/dsi/fastutil/ints/Int2ObjectMap;
      // 12d: ldc2_w -9001619026493629
      // 130: lload 4
      // 132: pop2
      // 133: pop2
      // 134: invokeinterface it/unimi/dsi/fastutil/ints/Int2ObjectMap.values ()Lit/unimi/dsi/fastutil/objects/ObjectCollection; 1
      // 139: ldc2_w -5170447055283005
      // 13c: lload 4
      // 13e: pop2
      // 13f: pop2
      // 140: invokeinterface it/unimi/dsi/fastutil/objects/ObjectCollection.iterator ()Lit/unimi/dsi/fastutil/objects/ObjectIterator; 1
      // 145: astore 2
      // 146: aload 2
      // 147: ldc2_w -8786043985903427
      // 14a: lload 4
      // 14c: pop2
      // 14d: pop2
      // 14e: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 153: ifeq 1b9
      // 156: aload 2
      // 157: ldc2_w -4851904862671777
      // 15a: lload 4
      // 15c: pop2
      // 15d: pop2
      // 15e: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 163: checkcast [Ljava/lang/String;
      // 166: dup
      // 167: pop
      // 168: astore 7
      // 16a: aload 7
      // 16c: arraylength
      // 16d: istore 8
      // 16f: bipush 2
      // 170: bipush 5
      // 171: iand
      // 172: bipush 1
      // 173: dup
      // 174: pop2
      // 175: dup
      // 176: istore 9
      // 178: iload 8
      // 17a: if_icmpge 146
      // 17d: aload 7
      // 17f: iload 9
      // 181: aaload
      // 182: astore 10
      // 184: aload 0
      // 185: iinc 9 1
      // 188: aload 10
      // 18a: sipush 31811
      // 18d: ldc2_w 4409333177801972518
      // 190: lload 4
      // 192: lxor
      // 193: pop2
      // 194: pop
      // 195: ldc "MOUSE_"
      // 197: swap
      // 198: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 19d: ldc2_w -4936577688096657
      // 1a0: lload 4
      // 1a2: pop2
      // 1a3: pop2
      // 1a4: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 1a9: pop
      // 1aa: iload 9
      // 1ac: iload 6
      // 1ae: ifne 175
      // 1b1: iload 6
      // 1b3: ifne 153
      // 1b6: goto 178
      // 1b9: aload 0
      // 1ba: aload 3
      // 1bb: invokedynamic test (Ljava/lang/String;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/C_6C0681.lambda$getSuggestions$0 (Ljava/lang/String;Ljava/lang/String;)Z, (Ljava/lang/String;)Z ]
      // 1c0: ldc2_w -5250260152462150
      // 1c3: lload 4
      // 1c5: pop2
      // 1c6: pop2
      // 1c7: checkcast java/util/function/Predicate
      // 1ca: invokeinterface java/util/Collection.removeIf (Ljava/util/function/Predicate;)Z 2
      // 1cf: pop
      // 1d0: aload 0
      // 1d1: areturn
   }

   static {
      b();
      long var0 = a ^ 135278190469247L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[6];
      int var7 = 0;
      String var6 = "{\u0096Ê\u009dß¸ØZ²s\u0019L²\u0084\u009aÆÛê§W÷\u0010\u001aý\u0010âR\u0092\u0018\u0086þÙ½\u001e£ø\u008cpf\u001f\u0007\u0010)þ2Í°ê\u0083äC+ìî\fD\u0082;\u0010^\u0084\u009dûÛÙê7¦\u001cê@üQq?";
      int var8 = "{\u0096Ê\u009dß¸ØZ²s\u0019L²\u0084\u009aÆÛê§W÷\u0010\u001aý\u0010âR\u0092\u0018\u0086þÙ½\u001e£ø\u008cpf\u001f\u0007\u0010)þ2Í°ê\u0083äC+ìî\fD\u0082;\u0010^\u0084\u009dûÛÙê7¦\u001cê@üQq?"
         .length();
      char var5 = 24;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     c = var9;
                     d = new String[6];
                     return;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var19;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label27;
                  }

                  var6 = "\u0088Á\u0090·»\u001bf{\u009d\t²\u000eþýÞç\u0010Ï\u0083Ðb¾m~,\u0019jU=ÚSÜ©";
                  var8 = "\u0088Á\u0090·»\u001bf{\u009d\t²\u000eþýÞç\u0010Ï\u0083Ðb¾m~,\u0019jU=ÚSÜ©".length();
                  var5 = 16;
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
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
            char var6 = (char)((char)(var5 & 31) << 6);
            byte var8 = var0[++var4];
            var6 = (char)(var6 | (char)(var8 & 63));
            var3[var1++] = var6;
         } else if (var4 < var2 - 2) {
            char var12 = (char)((char)(var5 & 15) << '\f');
            byte var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63) << 6);
            var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63));
            var3[var1++] = var12;
         }
      }

      return new String(var3, 0, var1);
   }

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 6281;
      if (d[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_6C0681", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = c[var5].getBytes("ISO-8859-1");
         d[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return d[var5];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_6C0681" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      } else {
         Object var5 = h[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 27;
               case 1 -> 24;
               case 2 -> 2;
               case 3 -> 52;
               case 4 -> 13;
               case 5 -> 60;
               case 6 -> 39;
               case 7 -> 57;
               case 8 -> 47;
               case 9 -> 19;
               case 10 -> 53;
               case 11 -> 26;
               case 12 -> 3;
               case 13 -> 14;
               case 14 -> 9;
               case 15 -> 30;
               case 16 -> 0;
               case 17 -> 10;
               case 18 -> 41;
               case 19 -> 43;
               case 20 -> 48;
               case 21 -> 62;
               case 22 -> 1;
               case 23 -> 18;
               case 24 -> 59;
               case 25 -> 44;
               case 26 -> 31;
               case 27 -> 23;
               case 28 -> 15;
               case 29 -> 54;
               case 30 -> 20;
               case 31 -> 49;
               case 32 -> 46;
               case 33 -> 11;
               case 34 -> 34;
               case 35 -> 38;
               case 36 -> 58;
               case 37 -> 21;
               case 38 -> 29;
               case 39 -> 61;
               case 40 -> 42;
               case 41 -> 17;
               case 42 -> 12;
               case 43 -> 36;
               case 44 -> 55;
               case 45 -> 56;
               case 46 -> 8;
               case 47 -> 4;
               case 48 -> 33;
               case 49 -> 7;
               case 50 -> 37;
               case 51 -> 35;
               case 52 -> 45;
               case 53 -> 40;
               case 54 -> 63;
               case 55 -> 51;
               case 56 -> 32;
               case 57 -> 16;
               case 58 -> 22;
               case 59 -> 50;
               case 60 -> 6;
               case 61 -> 25;
               case 62 -> 5;
               default -> 28;
            };
            int[] var7 = new int[6];

            for (int var8 = 0; var8 < 6; var8++) {
               int var9 = 7 * (5 - var8);
               int var10 = (int)(var0 >>> var9 & 127L);
               var10 -= var6;
               if (var10 < 0) {
                  var10 += 128;
               }

               var7[var8] = var10;
            }

            char[] var13 = ((String)var5).toCharArray();

            for (int var14 = 0; var14 < var13.length; var14++) {
               int var16 = var7[var14 % var7.length];
               if (var16 == 0) {
                  break;
               }

               var13[var14] = (char)(var13[var14] ^ var16);
            }

            i[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      h[0] = "\u0015K\u0003]\u001d\r\tQ\u0001\u0001\u0007\u0019\u0019RJ\u0010\u0003\u0011\u001fW\u0010]\u000e\b\u0013\u0017\u0006\u001a\u0001\u001cTR\u0001\nA?6\u007f30\u0000\u0016\tM\u0005\u001d\u001b\u000b";
      h[1] = "\u001c}\u00155g-\u0018`\u0015$z-[oZ3}1\u0001`Wn`*\u0001z\u0015\tg0GFY*l'\u0001DZ0";
      h[2] = "%n?Soc;f%\u001c\r\u007f<{";
      h[3] = "\u0010n`(?4\u000efzgw4\u0014lb ~/T_d,u(\u0019nb,";
      h[4] = boolean.class;
      i[4] = "java/lang/Boolean";
      h[5] = "\u0001\u000bOY\u001fM\u0005\u0016OH\u0002MF\u0019\u0000_\u0005Q\u001c\u0016\r\u0002\u001eF\u0002\u001a\u0002X\u0002\n'\u001d\u000bI\u0012P+\u0010\r@\u0014G\u001c\u0016\u000eB";
      h[6] = "\u0006\u0014n7\u0015y\u0002\tn&\byA\u0006!1\u000fe\u001b\t,l\u0014r\u0005\u0005#6\b> \u0002*'\u0018d&\u0014%0\u001ad\u0000\u0012";
      h[7] = "i4\u001dbM'b;\f-,)i0\bw";
      h[8] = "bqF/t\u0011|y\\`\u0013\u0010mbQ:5\u0016";
      h[9] = "\u001bh\t\b~=\u0007r\u000bTd)\u0017q@E`!\u0011t\u001a\be%\u0004v@ϻ";
      h[10] = "\u000f\u0012.6Z_\u000f\u00129jVP\u0015Y9tVE\u0012(k-\u0006";
      h[11] = "e\fXqy&n\u0003I>\u0004>}\u0004@w";
      h[12] = "\u000bk!+A.\u0017q#w[:\u0007rhf_2\u0001w2+Z6\u0014uhҡ";
      h[13] = "XAJ&2HD[Hz(\\TX\u0003k/OR\u001dLf)PVGDg.\u0013v]De!I^\\C";
      h[14] = "JE0\u0000\u007f_V_2\\eKF\\yMbX@\u0019\"ZdFV\u0019\u001aOyBpC>B~";
      h[15] = "a\u0007'qUfj\b6>8bj\u0014\u0002u\n\u007fn\b2u";
      h[16] = "%R\f\u001a\u0019|9H\u000eF\u0003h)KEW\u0004{/\u000e\t]\u0005mdK\u000eME@\u0001E\u0012";
      h[17] = "3V[Bb\b/LY\u001ex\u001c?O\u0012\u000f\u007f\u000f9\n^\u0005~\u0019rOY\u0015>3)HP'u\u0004";
      h[18] = "[30jHqG)26ReW*y'UvQo4+WiU/3jJv[\"27ImZ&y\u0007UiY 9 jv[\"27ImZ&\u0004-To";
      h[19] = "\u001bB^W\b>\u000fSR7,\u0003!zs~5\u0002'u}oowAIR\u0007U \u000eVY";
      h[20] = "^4x[~}\u0005p8\u001a@6\tieZ-\r\n\f8Ny)\u00070<\u001a20d7m\u001e'=^2;^|L";
      h[21] = "&q\u007f\u0015F\u0013*c$\u001a:\u0007\u0017/\"\u0010\\\u0014&du\u0007\u0006+'#t\u001c\u0005\u001altcF:";
      h[22] = "5\u0010T\u001584!\u0001Xu1>9\u0007z\u001c5):b\u000eI5\"aSE\u001e\"x^\bZ\u001a/#?[\u0004L!D";
      h[23] = "\u0000;\u001c=J|YaO?+a@o\r/WgF\u0002K*Jd^\u007f\u0011=\u0017d<";
      h[24] = "Hv%UNY\u00132e\u0014p\u0001\u001e\"_\u0016\u0001W\u0000<.X\u0011TJNdEJ\u000f\u0003ta\u0013\nTr";
      h[25] = "\u000e(@:N[E\u007fW`q\u0007GiC8\n+QrM&\u001c!WoG\\AVTr\u0015m\n\u0001C(*g\u001ePYe\u0010bH\u0010\u0002\u0014";
      h[26] = "hRY\bk};O^Z\u000b}8[\u001ck7jjY\u0012\u001ayzi\u0013`";
      h[27] = "/L\u001b\u000f\u0003~gG\u0019\u00063>\u001e\u000eK\u0006U-/E\u001c\u0011\u000f\u0012.\u0002\u001d\n\f#eU\nP3";
      h[28] = "`[P&8c+\fG|\u0007.7#]?j(\u001b\u000eA-\u0007bl\r\\\u007f6);\u001a\u0006@";
      h[29] = "_2;\u0007Xy\u0014e,]g2\u0002v5\b\f%og)\u001d\u001fs\u000bk;\u0013\u0017H\u0006v-\u0019\\,\nd#\u0011gxSd7^V3\u0004sma";
      h[30] = "6 L}Vol'Dwf¸\u0006yB#\u0001$<|\u0014cZU";
      h[31] = "\n8\u000fUl(\b\"\u0004@\u001684e\u0002Ro.\f*\u0017K(Q\u000b7\u0004@iiD\"\u001d\u0007\u0016";
      h[32] = "l\u000be-#u'\\rw\u001c/;Qs\"}\"'7f3`<gSj!n4\\\f`q{5f\t61 D";
      h[33] = "\u0017S\u0013hZ>@\u001c\fcjzG\u0006\u0017c\u0011\u0004\u0012[\u0001u\u000bxK\u0001Rwj";
      h[34] = "\u0007\u0001\u0012^\u0005*T\u001c\u0015\fe,S\u0003mP\u00150:CD\u0007\u0002=\u0000F\u0012GYL";
      h[35] = "~?2\u0001\u001cEw>!\u001arzR\u0019\u0013)4pYB%\u001d\u000fZz<,\u001c\u001cA";
      h[36] = "\u00121@m\rgYfW727YGNbT5\"6E1U'\u00183\u0013q\u000eV";
      h[37] = "B=rER \u0018:zObľrd|\u001b\u0005kHa*[^\u001a";
      h[38] = "7`l\u0007Co5zg\u00129э\tin\u0001Yws:w\u0000G\u00169>f\r\u0006'riqW9|mm|\fX/3;rk";
      h[39] = "\u001bC_N\u0013E\u000fRS.1r-jxy1|(1\f\u001f\rS@\u000b[P\u0012X";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4]);
            h[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = d(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               h[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     h[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals("java.lang.Object")) {
               StringBuffer var19 = new StringBuffer();
               var19.append("NoSuchFieldException in ").append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f(502784475137136L, 0L);
            }
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
      label33:
      for (Method var8 : var0.getDeclaredMethods()) {
         if (var8.getName().equals(var1) && var8.getReturnType() == var2) {
            Class[] var9 = var8.getParameterTypes();
            if (var9.length == var3) {
               for (int var10 = 0; var10 < var3; var10++) {
                  if (var9[var10] != var4[var10]) {
                     continue label33;
                  }
               }

               return var8;
            }
         }
      }

      return null;
   }

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = d(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         int var11 = -1;
         int var12 = var9;

         do {
            var11++;
            var12++;
         } while ((var12 = var6.indexOf(8, var12)) > -1);

         int var13;
         Class[] var14 = new Class[var13 = var11 - 1];
         Class var15 = null;
         var12 = var9 + 1;

         for (int var16 = 0; var16 < var11; var16++) {
            int var17 = var6.indexOf(8, var12);
            var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = c(var23, var10, var15, var13, var14);
            if (var26 != null) {
               h[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(502784475137136L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = d(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     h[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals("java.lang.Object")) {
               StringBuffer var28 = new StringBuffer();
               var28.append("NoSuchMethodException in ").append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append(", ");
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(502784475137136L, 0L);
            }
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 255 && var8 != 'B' && var8 != 209 && var8 != 'A') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 170) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 219) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 255) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'B') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 209) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append(" : ")
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : " null "))
            .append(" : ")
            .append(var15.toString());
         throw new RuntimeException(var13.toString());
      }
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_6C0681" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
