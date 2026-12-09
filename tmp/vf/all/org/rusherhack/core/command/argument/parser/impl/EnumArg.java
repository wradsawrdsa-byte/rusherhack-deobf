package org.rusherhack.core.command.argument.parser.impl;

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
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.local.LocalAccess;

public final class EnumArg<T extends Enum<T>> implements IArg<T> {
   private static final long a = C_D10D50.a(-7280006404908680009L, 1352339276565283218L, MethodHandles.lookup().lookupClass()).a(267874782100771L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final Object[] h = new Object[40];
   private static final String[] i = new String[40];

   public T parse(CommandProcessingSink param1, String param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/core/command/argument/parser/impl/EnumArg.a J
      // 003: ldc2_w 19537226053391
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w -1693566904580609761
      // 00b: lload 3
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/core/command/argument/parser/impl/StringCapturerArg.ȷ ()I
      // 011: istore 5
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: ldc2_w -1693921719646220808
      // 01b: lload 3
      // 01c: pop2
      // 01d: pop2
      // 01e: invokevirtual org/rusherhack/core/command/processing/CommandProcessingSink.getCurrentEntry ()Lorg/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor;
      // 021: ldc2_w -1693843174638566751
      // 024: lload 3
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.getMethodData ()Lorg/rusherhack/core/command/CommandData$MethodData;
      // 02a: ldc2_w -1697378191452366609
      // 02d: lload 3
      // 02e: pop2
      // 02f: pop2
      // 030: invokevirtual org/rusherhack/core/command/CommandData$MethodData.arguments ()Ljava/util/List;
      // 033: aload 0
      // 034: ldc2_w -1693921719646220808
      // 037: lload 3
      // 038: pop2
      // 039: pop2
      // 03a: invokevirtual org/rusherhack/core/command/processing/CommandProcessingSink.getCurrentEntry ()Lorg/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor;
      // 03d: ldc2_w -1697344016505218056
      // 040: lload 3
      // 041: pop2
      // 042: pop2
      // 043: invokevirtual org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.getParsedArguments ()Ljava/util/LinkedHashMap;
      // 046: ldc2_w -1693724159963793481
      // 049: lload 3
      // 04a: pop2
      // 04b: pop2
      // 04c: invokevirtual java/util/HashMap.size ()I
      // 04f: ldc2_w -1697848679656992826
      // 052: lload 3
      // 053: pop2
      // 054: pop2
      // 055: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 05a: checkcast org/rusherhack/core/command/CommandData$ArgumentData
      // 05d: ldc2_w -1697752192168228177
      // 060: lload 3
      // 061: pop2
      // 062: pop2
      // 063: invokevirtual org/rusherhack/core/command/CommandData$ArgumentData.type ()Ljava/lang/Class;
      // 066: dup
      // 067: astore 0
      // 068: iload 5
      // 06a: ifne 0bb
      // 06d: ldc2_w -1693892100991459548
      // 070: lload 3
      // 071: pop2
      // 072: pop2
      // 073: invokevirtual java/lang/Class.isEnum ()Z
      // 076: ifne 0ba
      // 079: goto 089
      // 07c: ldc2_w -1693700610663307976
      // 07f: lload 3
      // 080: pop2
      // 081: pop2
      // 082: checkcast net/minecraft/class_151
      // 085: invokestatic org/rusherhack/core/command/argument/parser/impl/EnumArg.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 088: athrow
      // 089: new org/rusherhack/core/command/exceptions/ArgumentException
      // 08c: dup
      // 08d: aload 0
      // 08e: ldc2_w -1694055906567364144
      // 091: lload 3
      // 092: pop2
      // 093: pop2
      // 094: invokevirtual java/lang/Class.getSimpleName ()Ljava/lang/String;
      // 097: sipush 12968
      // 09a: ldc2_w 7782268419065816442
      // 09d: lload 3
      // 09e: lxor
      // 09f: pop2
      // 0a0: pop
      // 0a1: ldc "Invalid enum type: "
      // 0a3: swap
      // 0a4: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 0a9: invokespecial org/rusherhack/core/command/exceptions/ArgumentException.<init> (Ljava/lang/String;)V
      // 0ac: athrow
      // 0ad: ldc2_w -1693700610663307976
      // 0b0: lload 3
      // 0b1: pop2
      // 0b2: pop2
      // 0b3: checkcast net/minecraft/class_151
      // 0b6: invokestatic org/rusherhack/core/command/argument/parser/impl/EnumArg.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b9: athrow
      // 0ba: aload 0
      // 0bb: ldc2_w -1693514540989585609
      // 0be: lload 3
      // 0bf: pop2
      // 0c0: pop2
      // 0c1: invokevirtual java/lang/Class.getEnumConstants ()[Ljava/lang/Object;
      // 0c4: checkcast [Ljava/lang/Enum;
      // 0c7: dup
      // 0c8: astore 0
      // 0c9: arraylength
      // 0ca: istore 7
      // 0cc: bipush 3
      // 0cd: bipush 3
      // 0ce: ixor
      // 0cf: bipush 1
      // 0d0: dup
      // 0d1: pop2
      // 0d2: dup
      // 0d3: istore 6
      // 0d5: iload 7
      // 0d7: if_icmpge 1ac
      // 0da: aload 0
      // 0db: iload 6
      // 0dd: aaload
      // 0de: dup
      // 0df: astore 8
      // 0e1: ldc2_w -1697481757113614897
      // 0e4: lload 3
      // 0e5: pop2
      // 0e6: pop2
      // 0e7: invokevirtual java/lang/Enum.name ()Ljava/lang/String;
      // 0ea: dup
      // 0eb: astore 9
      // 0ed: aload 2
      // 0ee: ldc2_w -1693373290786838331
      // 0f1: lload 3
      // 0f2: pop2
      // 0f3: pop2
      // 0f4: checkcast java/lang/String
      // 0f7: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 0fa: iload 5
      // 0fc: ifne 13d
      // 0ff: ifne 155
      // 102: goto 112
      // 105: ldc2_w -1693700610663307976
      // 108: lload 3
      // 109: pop2
      // 10a: pop2
      // 10b: checkcast net/minecraft/class_151
      // 10e: invokestatic org/rusherhack/core/command/argument/parser/impl/EnumArg.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 111: athrow
      // 112: aload 9
      // 114: ldc2_w -1697606482006702147
      // 117: lload 3
      // 118: pop2
      // 119: pop2
      // 11a: checkcast java/lang/String
      // 11d: invokestatic org/rusherhack/core/utils/StringUtils.toTitleCase (Ljava/lang/String;)Ljava/lang/String;
      // 120: aload 2
      // 121: ldc2_w -1693373290786838331
      // 124: lload 3
      // 125: pop2
      // 126: pop2
      // 127: checkcast java/lang/String
      // 12a: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 12d: goto 13d
      // 130: ldc2_w -1693700610663307976
      // 133: lload 3
      // 134: pop2
      // 135: pop2
      // 136: checkcast net/minecraft/class_151
      // 139: invokestatic org/rusherhack/core/command/argument/parser/impl/EnumArg.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 13c: athrow
      // 13d: iload 5
      // 13f: ifne 1a9
      // 142: ifeq 1a4
      // 145: goto 155
      // 148: ldc2_w -1693700610663307976
      // 14b: lload 3
      // 14c: pop2
      // 14d: pop2
      // 14e: checkcast net/minecraft/class_151
      // 151: invokestatic org/rusherhack/core/command/argument/parser/impl/EnumArg.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 154: athrow
      // 155: aload 8
      // 157: iload 5
      // 159: ifeq 1a3
      // 15c: goto 16c
      // 15f: ldc2_w -1693700610663307976
      // 162: lload 3
      // 163: pop2
      // 164: pop2
      // 165: checkcast net/minecraft/class_151
      // 168: invokestatic org/rusherhack/core/command/argument/parser/impl/EnumArg.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 16b: athrow
      // 16c: ldc2_w -1694173759402327318
      // 16f: lload 3
      // 170: pop2
      // 171: pop2
      // 172: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // 175: ifeq 199
      // 178: goto 188
      // 17b: ldc2_w -1693700610663307976
      // 17e: lload 3
      // 17f: pop2
      // 180: pop2
      // 181: checkcast net/minecraft/class_151
      // 184: invokestatic org/rusherhack/core/command/argument/parser/impl/EnumArg.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 187: athrow
      // 188: bipush 0
      // 189: goto 19a
      // 18c: ldc2_w -1693700610663307976
      // 18f: lload 3
      // 190: pop2
      // 191: pop2
      // 192: checkcast net/minecraft/class_151
      // 195: invokestatic org/rusherhack/core/command/argument/parser/impl/EnumArg.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 198: athrow
      // 199: bipush 1
      // 19a: ldc2_w -1697518261185120705
      // 19d: lload 3
      // 19e: pop2
      // 19f: pop2
      // 1a0: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 1a3: areturn
      // 1a4: iinc 6 1
      // 1a7: iload 6
      // 1a9: goto 0d5
      // 1ac: new org/rusherhack/core/command/exceptions/ArgumentException
      // 1af: dup
      // 1b0: aload 2
      // 1b1: sipush 7289
      // 1b4: ldc2_w 3639243765784611754
      // 1b7: lload 3
      // 1b8: lxor
      // 1b9: pop2
      // 1ba: pop
      // 1bb: ldc "Could not find enum constant: "
      // 1bd: swap
      // 1be: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 1c3: invokespecial org/rusherhack/core/command/exceptions/ArgumentException.<init> (Ljava/lang/String;)V
      // 1c6: athrow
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
      // 00: getstatic org/rusherhack/core/command/argument/parser/impl/EnumArg.a J
      // 03: ldc2_w 108427416445087
      // 06: lxor
      // 07: lstore 4
      // 09: aload 0
      // 0a: aload 2
      // 0b: astore 0
      // 0c: astore 2
      // 0d: ldc2_w -4526913359763540
      // 10: lload 4
      // 12: pop2
      // 13: pop2
      // 14: invokestatic org/rusherhack/core/command/argument/parser/impl/StringCapturerArg.Ռ ()I
      // 17: new java/util/ArrayList
      // 1a: dup
      // 1b: invokespecial java/util/ArrayList.<init> ()V
      // 1e: astore 1
      // 1f: istore 6
      // 21: aload 0
      // 22: ldc2_w -8958572945531585
      // 25: lload 4
      // 27: pop2
      // 28: pop2
      // 29: invokevirtual org/rusherhack/core/command/CommandData$ArgumentData.type ()Ljava/lang/Class;
      // 2c: dup
      // 2d: astore 0
      // 2e: iload 6
      // 30: ifeq 63
      // 33: ldc2_w -4955214425667404
      // 36: lload 4
      // 38: pop2
      // 39: pop2
      // 3a: invokevirtual java/lang/Class.isEnum ()Z
      // 3d: ifeq c7
      // 40: goto 51
      // 43: ldc2_w -4865213102673240
      // 46: lload 4
      // 48: pop2
      // 49: pop2
      // 4a: checkcast net/minecraft/class_151
      // 4d: invokestatic org/rusherhack/core/command/argument/parser/impl/EnumArg.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 50: athrow
      // 51: aload 0
      // 52: goto 63
      // 55: ldc2_w -4865213102673240
      // 58: lload 4
      // 5a: pop2
      // 5b: pop2
      // 5c: checkcast net/minecraft/class_151
      // 5f: invokestatic org/rusherhack/core/command/argument/parser/impl/EnumArg.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 62: athrow
      // 63: ldc2_w -4751923788615513
      // 66: lload 4
      // 68: pop2
      // 69: pop2
      // 6a: invokevirtual java/lang/Class.getEnumConstants ()[Ljava/lang/Object;
      // 6d: checkcast [Ljava/lang/Enum;
      // 70: dup
      // 71: astore 0
      // 72: arraylength
      // 73: istore 3
      // 74: bipush 2
      // 75: bipush 5
      // 76: iand
      // 77: bipush 1
      // 78: dup
      // 79: pop2
      // 7a: dup
      // 7b: istore 7
      // 7d: iload 3
      // 7e: if_icmpge c7
      // 81: aload 0
      // 82: iload 7
      // 84: aaload
      // 85: astore 8
      // 87: aload 1
      // 88: iload 6
      // 8a: ifeq c8
      // 8d: aload 8
      // 8f: iinc 7 1
      // 92: ldc2_w -8683891258398113
      // 95: lload 4
      // 97: pop2
      // 98: pop2
      // 99: invokevirtual java/lang/Enum.name ()Ljava/lang/String;
      // 9c: ldc2_w -8848045024735187
      // 9f: lload 4
      // a1: pop2
      // a2: pop2
      // a3: checkcast java/lang/String
      // a6: invokestatic org/rusherhack/core/utils/StringUtils.toTitleCase (Ljava/lang/String;)Ljava/lang/String;
      // a9: ldc2_w -5282120472664188
      // ac: lload 4
      // ae: pop2
      // af: pop2
      // b0: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // b3: pop
      // b4: iload 7
      // b6: goto 7d
      // b9: ldc2_w -4865213102673240
      // bc: lload 4
      // be: pop2
      // bf: pop2
      // c0: checkcast net/minecraft/class_151
      // c3: invokestatic org/rusherhack/core/command/argument/parser/impl/EnumArg.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // c6: athrow
      // c7: aload 1
      // c8: areturn
   }

   static {
      b();
      long var0 = a ^ 60670315024924L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[2];
      int var7 = 0;
      String var6 = "ÚçYr\u008dj\u0002·~Þ\u001cDGA\u009a\u0086\u008e\u0017Ú¦Ð\u008eRéCFU\u0090\u0010\"¹8L\u0095\u001d\u0089a\u0015\u0097Ó\u0089a¦÷:<@i0\u0095Ä\u0010ÖÝØu½ @hx:ú*9®xöë$eO\"n\u007f¾Ç\u009cî\u000f\n\u0012\u001a¢¼k\u008b\u0091/'\u001cØº2^Fj";
      int var8 = "ÚçYr\u008dj\u0002·~Þ\u001cDGA\u009a\u0086\u008e\u0017Ú¦Ð\u008eRéCFU\u0090\u0010\"¹8L\u0095\u001d\u0089a\u0015\u0097Ó\u0089a¦÷:<@i0\u0095Ä\u0010ÖÝØu½ @hx:ú*9®xöë$eO\"n\u007f¾Ç\u009cî\u000f\n\u0012\u001a¢¼k\u008b\u0091/'\u001cØº2^Fj"
         .length();
      char var5 = '0';
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = a(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            c = var9;
            d = new String[2];
            return;
         }

         var5 = var6.charAt(var4);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 32682;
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
            throw new RuntimeException("org/rusherhack/core/command/argument/parser/impl/EnumArg", var10);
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
         throw new RuntimeException("org/rusherhack/core/command/argument/parser/impl/EnumArg" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 55;
               case 1 -> 18;
               case 2 -> 49;
               case 3 -> 37;
               case 4 -> 26;
               case 5 -> 57;
               case 6 -> 5;
               case 7 -> 14;
               case 8 -> 27;
               case 9 -> 17;
               case 10 -> 36;
               case 11 -> 51;
               case 12 -> 0;
               case 13 -> 16;
               case 14 -> 34;
               case 15 -> 31;
               case 16 -> 61;
               case 17 -> 10;
               case 18 -> 19;
               case 19 -> 59;
               case 20 -> 8;
               case 21 -> 7;
               case 22 -> 28;
               case 23 -> 6;
               case 24 -> 38;
               case 25 -> 50;
               case 26 -> 23;
               case 27 -> 45;
               case 28 -> 42;
               case 29 -> 58;
               case 30 -> 1;
               case 31 -> 25;
               case 32 -> 4;
               case 33 -> 39;
               case 34 -> 33;
               case 35 -> 41;
               case 36 -> 29;
               case 37 -> 3;
               case 38 -> 24;
               case 39 -> 63;
               case 40 -> 46;
               case 41 -> 40;
               case 42 -> 20;
               case 43 -> 54;
               case 44 -> 15;
               case 45 -> 52;
               case 46 -> 11;
               case 47 -> 48;
               case 48 -> 2;
               case 49 -> 60;
               case 50 -> 13;
               case 51 -> 53;
               case 52 -> 44;
               case 53 -> 47;
               case 54 -> 22;
               case 55 -> 43;
               case 56 -> 9;
               case 57 -> 30;
               case 58 -> 35;
               case 59 -> 32;
               case 60 -> 56;
               case 61 -> 12;
               case 62 -> 62;
               default -> 21;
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
      h[0] = "/\u001diLJ73\u0007k\u0010P##\u0004 \u0001W0%A}\u0007L6)\u0001iLk'4\u001bg\f_";
      h[1] = boolean.class;
      i[1] = "java/lang/Boolean";
      h[2] = "dp\u0015\u0007'\u001do\u007f\u0004HJ\u001dob\u0010";
      h[3] = "C\u0015XqE\u0001H\u001aI>8\u0019[\u001d@w";
      h[4] = "Kq\u000fk\"~Wk\r78jGhF&?yA-\u000b*=fEm\fk yK`\r6#bJdF\u0006?fIb\u0006!\u0000yK`\r6#bJd;,>`";
      h[5] = "*^\u0018B\u001fm6D\u001a\u001e\u0005y&GQ\u000f\u0002j \u0002\u001c\u0003\u0000u$B\u001bB\u001dj*O\u001a\u001f\u001eq+KQ/\u0002u(M\u0011\b=j*O\u001a\u001f\u001eq+K,\u0005\u0003saa\u001a\u0018\u0005w!|\r\u0003\u000e}6_\u0010\u001e";
      h[6] = "\u0000U},N\u0018\u001cO\u007fpT\f\fL4aS\u001f\n\tymQ\u0000\u000eI~,\u007f\u0002\u0002J{lX)\u000eS{&q\b\u001bOufx\f\u001bF";
      h[7] = "?5D(55!=^gW);?W-S!&<\u007f(k";
      h[8] = int.class;
      i[8] = "java/lang/Integer";
      h[9] = "\u0010J\u0011H^\u0007\fP\u0013\u0014D\u0013\u001cSX\u0005C\u0000\u001a\u0016\u0015\tA\u001f\u001eV\u0012HM\u0000\u0018M\u001b\u0003B\u0006QH\u0017\u0014_\u0017\r\u0016\u001f\u000b\\\u001eQ}\u0018\u0013A3\r_";
      h[10] = "W\fxKR\u0016W\fo\u0017^\u0019MGo\t^\fJ6=P\u000e";
      h[11] = " LqOQ7<Vs\u0013K#,U8\u0002L0*\u0010u\u000eN/.PrOB0(K{\u0004M6aNw\u0013P'=\u0010\u007f\fS.amb\u0013J,(}w\u0011W7=[d Q%";
      h[12] = "Lh<b\u001c}9H7m\r2XF<f\th,";
      h[13] = "\u0015-^\u007f\u007fn\u000b%D0\u001dr\f8";
      h[14] = "\b\u0015Y?9\u001a\u0003\u001aHpX\u0014\b\u0011L*";
      h[15] = "w(o\u0019?^k2mE%J{1&T\"Y}tkX Fy4l\u0019\u000eDu7iY)oy.i\u0013\fY\u007f/eR#_\\;|V";
      h[16] = "\u000e8P\rA1\u0012\"RQ[%\u0002!\u0019@\\6\u0004dBWZ(\u0012ddWA-\u000f-bWZ(\u0012";
      h[17] = void.class;
      i[17] = "java/lang/Void";
      h[18] = "\u0003\u007f.\\D\u0002\bp?\u0013/\u0000\u001cs";
      h[19] = "K\u0005J\u00190\tU\rPV_\u000eS\u0005E4w\u000fU";
      h[20] = "nox\r\\\u0002tvzqԭi04~\u000eC\u000bknh@,";
      h[21] = "v[i\u0000Z\u0017$Em\u001f!\u0004vR\u0002\b\u001f]~U{\u001f\u0011\\$>;XE\u0012u\\`\u0002S\\\u001a";
      h[22] = "X\f2?!\u000e\u000f\u0018v8\\\u000e\f\u001fR>9\u0019\u0005\u000eO69\faYq .X\f\u000f{f:a";
      h[23] = "x0)hB\u0017{s6n%\u0005.u\u0007p_\u0010.o0@C\u00169xL6X\u000bzb0v\u0018\u0014\"\t";
      h[24] = "/\u000f]uHLx\u001b\u0019r5Bm-\u0000hP#/Y\u0002jZAt\u0003\u0014$5";
      h[25] = "jy\u000b\u000f,'*9\u0014WG4<x/[;;6h&_;2Q8\u0007K$8m`\nW [";
      h[26] = "|YiW\\1/\u001ai\u000683!Ucg\u0005:*\u001fnXGr*N\u000e";
      h[27] = "X,fT6DX+7N\fKfol\u0016kF\u0006?xL3\"Y52JhB\t!h\u0012\f";
      h[28] = "$p\t(\u0004yy5\u001akoɻ\u0014t\u0002=W$+6J=\u0006D";
      h[29] = "HO,P\u0001B\u001f[hW|B\u001c\\ZV\u0001H:GqK\u0000D\u0017\\l0LA\u001dPkT\u0018H\u0010\u001e\u0017";
      h[30] = "/Qaoj(r\u0014r,\u0001Ց\u001fUjz9u \u0017\"zh\u0015";
      h[31] = "H``\u001dx`\u001ej&\tA`\u000bev\u000b:L\u001d~x\u0015,F\u001bcro{u\rj&\u0002-\u007fK~\u001fVxi\rw}\r\"\u007fC\u0018";
      h[32] = "Ce\u0007T|W\r<\u0013BB^\u001f$a\u00060[J8^Dx[\u001bX\b\u0005rU\u0019!\u001f\u000bs\u000fr";
      h[33] = "AU\u00040\u007fbL\u0017\r;\u0000nZ\u0014P\n9}\u0010\f@eniT\u000b=";
      h[34] = "\u0007E_#M|\u0007B\u000e9wbPCK7w!\u0000\\U=\n\"CCSZMbFK\t7\u001bh\u0000_06N'@\u0006Q*Lp\u00009";
      h[35] = "9_cD8S(\\!QBD4d{J&U\u0018Qa[B\u0002+Gh\u000f/T!\u0001|6x@,J#[.Jj^\u001a";
      h[36] = "\u000b\u0000OV`@\u0011\u0019M*Ǵ+U[IU\u007fI\u000e\u0001_\u001b\u0010@S\u0005FSo\u0017\u0013\u000eC*";
      h[37] = "wVif/MkT>&\u0010Jr\n9\u001f*Td\u001dmr|^\"\tT";
      h[38] = "rE\u0013,@U*H\u000f(#\u00004G\u0013*N\u000f2Sn~\u001e\u000f!\u0016\b0G\u001b7(";
      h[39] = "\u0019Ds Q?Y\u0004lx:,OEJp@8OU[cU>GTteAC\u001eGu)^:M\u0004ux:";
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
               var12 = f(1033199622591882L, 0L);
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
               var23 = f(1033199622591882L, 0L);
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
               var23 = f(1033199622591882L, 0L);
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
         if (var8 != 'd' && var8 != 'N' && var8 != 207 && var8 != 222) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 195) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 217) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'd') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'N') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 207) {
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
         throw new RuntimeException("org/rusherhack/core/command/argument/parser/impl/EnumArg" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
