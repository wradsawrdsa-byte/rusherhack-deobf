package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_2960;
import org.rusherhack.client.C_C69C99;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.local.LocalAccess;

public final class C_2BED50 implements IArg<EnchantReference> {
   private static final long a = C_D10D50.a(3289438907781133752L, 4384279433700665586L, MethodHandles.lookup().lookupClass()).a(116471795025170L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final Object[] h = new Object[52];
   private static final String[] i = new String[52];

   public EnchantReference Η(CommandProcessingSink param1, String param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_2BED50.a J
      // 003: ldc2_w 123596219967799
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w -7920816662186362836
      // 00b: lload 3
      // 00c: invokedynamic í (JJ)Z bsm=org/rusherhack/client/impl/C_2BED50.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: istore 5
      // 013: aload 0
      // 014: aload 2
      // 015: astore 0
      // 016: astore 2
      // 017: aload 0
      // 018: ldc "L"
      // 01a: ldc2_w -7921185896753136915
      // 01d: lload 3
      // 01e: invokedynamic í (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_2BED50.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 023: iload 5
      // 025: ifeq 05a
      // 028: ldc2_w -7920660051225340066
      // 02b: lload 3
      // 02c: invokedynamic ü (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_2BED50.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: ifeq 06d
      // 034: goto 041
      // 037: ldc2_w -7917387282059853257
      // 03a: lload 3
      // 03b: invokedynamic í (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=org/rusherhack/client/impl/C_2BED50.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: athrow
      // 041: aload 0
      // 042: ldc "\u0014"
      // 044: ldc2_w -7917690052846515943
      // 047: lload 3
      // 048: invokedynamic í (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_2BED50.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: goto 05a
      // 050: ldc2_w -7917387282059853257
      // 053: lload 3
      // 054: invokedynamic í (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=org/rusherhack/client/impl/C_2BED50.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: athrow
      // 05a: ldc2_w -7917526292258939342
      // 05d: lload 3
      // 05e: invokedynamic ü (Ljava/lang/Object;Ljava/lang/Object;JJ)[Ljava/lang/String; bsm=org/rusherhack/client/impl/C_2BED50.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: bipush 2
      // 064: bipush 5
      // 065: iand
      // 066: bipush 1
      // 067: dup
      // 068: pop2
      // 069: aaload
      // 06a: goto 06e
      // 06d: aload 0
      // 06e: astore 1
      // 06f: aload 0
      // 070: iload 5
      // 072: ifeq 0c4
      // 075: ldc "L"
      // 077: ldc2_w -7921185896753136915
      // 07a: lload 3
      // 07b: invokedynamic í (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_2BED50.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: ldc2_w -7920660051225340066
      // 083: lload 3
      // 084: invokedynamic ü (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_2BED50.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: ifeq 0c2
      // 08c: goto 099
      // 08f: ldc2_w -7917387282059853257
      // 092: lload 3
      // 093: invokedynamic í (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=org/rusherhack/client/impl/C_2BED50.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: athrow
      // 099: aload 0
      // 09a: ldc "\u0014"
      // 09c: ldc2_w -7917690052846515943
      // 09f: lload 3
      // 0a0: invokedynamic í (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_2BED50.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: ldc2_w -7917526292258939342
      // 0a8: lload 3
      // 0a9: invokedynamic ü (Ljava/lang/Object;Ljava/lang/Object;JJ)[Ljava/lang/String; bsm=org/rusherhack/client/impl/C_2BED50.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: bipush 3
      // 0af: bipush 1
      // 0b0: ishr
      // 0b1: dup
      // 0b2: dup
      // 0b3: pop2
      // 0b4: aaload
      // 0b5: goto 0cd
      // 0b8: ldc2_w -7917387282059853257
      // 0bb: lload 3
      // 0bc: invokedynamic í (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=org/rusherhack/client/impl/C_2BED50.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: athrow
      // 0c2: ldc "A"
      // 0c4: ldc2_w -7921185896753136915
      // 0c7: lload 3
      // 0c8: invokedynamic í (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_2BED50.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: astore 6
      // 0cf: ldc2_w -7921049197619974506
      // 0d2: lload 3
      // 0d3: invokedynamic í (JJ)Lnet/minecraft/class_7225$class_7226; bsm=org/rusherhack/client/impl/C_2BED50.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: ifnonnull 102
      // 0db: new org/rusherhack/core/command/exceptions/ArgumentException
      // 0de: dup
      // 0df: sipush 22764
      // 0e2: ldc2_w 2086598328099959644
      // 0e5: lload 3
      // 0e6: lxor
      // 0e7: pop2
      // 0e8: pop
      // 0e9: ldc "Enchantment registry is null"
      // 0eb: ldc2_w -7917690052846515943
      // 0ee: lload 3
      // 0ef: invokedynamic í (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_2BED50.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: invokespecial org/rusherhack/core/command/exceptions/ArgumentException.<init> (Ljava/lang/String;)V
      // 0f7: athrow
      // 0f8: ldc2_w -7917387282059853257
      // 0fb: lload 3
      // 0fc: invokedynamic í (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=org/rusherhack/client/impl/C_2BED50.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: athrow
      // 102: ldc2_w -7920918958089987142
      // 105: lload 3
      // 106: invokedynamic À (JJ)Lnet/minecraft/class_5321; bsm=org/rusherhack/client/impl/C_2BED50.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: aload 1
      // 10c: ldc2_w -7921252452445871659
      // 10f: lload 3
      // 110: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_2960; bsm=org/rusherhack/client/impl/C_2BED50.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: ldc2_w -7921408773573995881
      // 118: lload 3
      // 119: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_5321; bsm=org/rusherhack/client/impl/C_2BED50.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: dup
      // 11f: astore 0
      // 120: ldc2_w -7920755565355094761
      // 123: lload 3
      // 124: invokedynamic í (Ljava/lang/Object;JJ)Ljava/util/Optional; bsm=org/rusherhack/client/impl/C_2BED50.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: ldc2_w -7920617996209381912
      // 12c: lload 3
      // 12d: invokedynamic ü (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_2BED50.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: ifeq 15a
      // 135: new org/rusherhack/core/command/exceptions/ArgumentException
      // 138: dup
      // 139: aload 1
      // 13a: sipush 13897
      // 13d: ldc2_w 1526605236574166523
      // 140: lload 3
      // 141: lxor
      // 142: pop2
      // 143: pop
      // 144: ldc "Unknown enchantment: "
      // 146: swap
      // 147: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 14c: invokespecial org/rusherhack/core/command/exceptions/ArgumentException.<init> (Ljava/lang/String;)V
      // 14f: athrow
      // 150: ldc2_w -7917387282059853257
      // 153: lload 3
      // 154: invokedynamic í (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=org/rusherhack/client/impl/C_2BED50.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: athrow
      // 15a: new org/rusherhack/client/api/feature/command/arg/EnchantReference
      // 15d: dup
      // 15e: aload 0
      // 15f: aload 6
      // 161: ldc2_w -7921570619613439116
      // 164: lload 3
      // 165: invokedynamic í (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_2BED50.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16a: invokespecial org/rusherhack/client/api/feature/command/arg/EnchantReference.<init> (Lnet/minecraft/class_5321;I)V
      // 16d: iload 5
      // 16f: ifne 1a3
      // 172: ldc2_w -7921275534284536445
      // 175: lload 3
      // 176: invokedynamic í (JJ)Z bsm=org/rusherhack/client/impl/C_2BED50.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: ifeq 199
      // 17e: goto 18b
      // 181: ldc2_w -7917387282059853257
      // 184: lload 3
      // 185: invokedynamic í (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=org/rusherhack/client/impl/C_2BED50.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: athrow
      // 18b: bipush 0
      // 18c: goto 19a
      // 18f: ldc2_w -7917387282059853257
      // 192: lload 3
      // 193: invokedynamic í (Ljava/lang/Object;JJ)Ljava/lang/RuntimeException; bsm=org/rusherhack/client/impl/C_2BED50.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 198: athrow
      // 199: bipush 1
      // 19a: ldc2_w -7921777262014021941
      // 19d: lload 3
      // 19e: invokedynamic í (ZJJ)V bsm=org/rusherhack/client/impl/C_2BED50.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a3: areturn
      // 1a4: pop
      // 1a5: new org/rusherhack/core/command/exceptions/ArgumentException
      // 1a8: dup
      // 1a9: aload 6
      // 1ab: sipush 15960
      // 1ae: ldc2_w 4032912475280774633
      // 1b1: lload 3
      // 1b2: lxor
      // 1b3: pop2
      // 1b4: pop
      // 1b5: ldc "Invalid level: "
      // 1b7: swap
      // 1b8: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 1bd: invokespecial org/rusherhack/core/command/exceptions/ArgumentException.<init> (Ljava/lang/String;)V
      // 1c0: athrow
   }

   @Override
   public List<String> getSuggestions(CommandProcessingSink var1, CommandData$ArgumentData var2, String var3) {
      long var4 = a ^ 125034387801287L;
      long var10000 = -8609159641196643L;
      boolean var9 = C_4E6970.Ĭ();
      ArrayList var8 = new ArrayList();
      boolean var6 = var9;

      label20: {
         try {
            var10000 = -8226100161576090L;
            var11 = C_C69C99.ս();
            if (var6) {
               break label20;
            }

            if (var11 == null) {
               return var8;
            }
         } catch (NumberFormatException var7) {
            long var10001 = -4560876687527993L;
            throw a(var7);
         }

         var10000 = -8226100161576090L;
         var11 = C_C69C99.ս();
      }

      long var16 = -7640134488329333L;
      Stream var13 = var11.method_46754();
      Predicate var17 = var1x -> {
         long var2x = a ^ 35344255101571L;
         long var10001x = -3340152679617160859L;
         class_2960 var6x = var1x.method_29177();
         var10001x = -3340502329434599202L;
         String var7x = var6x.toString();
         var10001x = -3339709185968081353L;
         String var8x = var7x.toLowerCase();
         long var10002x = -3339709185968081353L;
         String var11x = var3.toLowerCase();
         var10002x = -3341536869642251030L;
         return var8x.contains(var11x);
      };
      long var10002 = -8841080057138814L;
      Stream var14 = var13.filter(var17);
      Function var18 = var0 -> {
         long var1x = a ^ 39804813215542L;
         long var10001x = 8939751652271600848L;
         class_2960 var10000x = var0.method_29177();
         var10001x = 8939964954017676651L;
         return var10000x.toString();
      };
      var10002 = -7696088037315212L;
      Stream var15 = var14.map(var18);
      long var10003 = -4738790460150287L;
      Consumer var19 = var8::add;
      var10002 = -4591862813523646L;
      var15.forEach(var19);
      return var8;
   }

   static {
      b();
      long var0 = a ^ 94225952963218L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[3];
      int var7 = 0;
      String var6 = "ïR\u008apób\u0083}Û-R´ÊëH¢®\u0010FS*÷\u009f¬\u008aæÐ¯INJQÌÂÅÛáí`e\u0098>^h]ÕnÏÇ &8\u008d'`¼\u0018\u0084=H²\u0099'ÒNC\u0090\u0013ÐP\u00adI\u009cÑ\u0084/4\u0002Ct\u001a(Á(jÿ;\u0012I\u009a÷.B\u0096j\u0084åÏäÞãonàB\u0011>¦ã\u0086\u0010cÒQIwë|%\u00929E";
      int var8 = "ïR\u008apób\u0083}Û-R´ÊëH¢®\u0010FS*÷\u009f¬\u008aæÐ¯INJQÌÂÅÛáí`e\u0098>^h]ÕnÏÇ &8\u008d'`¼\u0018\u0084=H²\u0099'ÒNC\u0090\u0013ÐP\u00adI\u009cÑ\u0084/4\u0002Ct\u001a(Á(jÿ;\u0012I\u009a÷.B\u0096j\u0084åÏäÞãonàB\u0011>¦ã\u0086\u0010cÒQIwë|%\u00929E"
         .length();
      char var5 = '8';
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = a(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            c = var9;
            d = new String[3];
            return;
         }

         var5 = var6.charAt(var4);
      }
   }

   private static RuntimeException a(RuntimeException var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 14760;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_2BED50", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_2BED50" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 40;
               case 1 -> 57;
               case 2 -> 12;
               case 3 -> 8;
               case 4 -> 58;
               case 5 -> 10;
               case 6 -> 51;
               case 7 -> 47;
               case 8 -> 59;
               case 9 -> 5;
               case 10 -> 52;
               case 11 -> 27;
               case 12 -> 33;
               case 13 -> 4;
               case 14 -> 62;
               case 15 -> 30;
               case 16 -> 26;
               case 17 -> 60;
               case 18 -> 22;
               case 19 -> 32;
               case 20 -> 17;
               case 21 -> 15;
               case 22 -> 41;
               case 23 -> 56;
               case 24 -> 14;
               case 25 -> 46;
               case 26 -> 63;
               case 27 -> 45;
               case 28 -> 31;
               case 29 -> 36;
               case 30 -> 20;
               case 31 -> 13;
               case 32 -> 42;
               case 33 -> 44;
               case 34 -> 3;
               case 35 -> 19;
               case 36 -> 16;
               case 37 -> 25;
               case 38 -> 43;
               case 39 -> 2;
               case 40 -> 34;
               case 41 -> 6;
               case 42 -> 39;
               case 43 -> 24;
               case 44 -> 61;
               case 45 -> 38;
               case 46 -> 49;
               case 47 -> 23;
               case 48 -> 0;
               case 49 -> 53;
               case 50 -> 37;
               case 51 -> 1;
               case 52 -> 48;
               case 53 -> 50;
               case 54 -> 18;
               case 55 -> 55;
               case 56 -> 28;
               case 57 -> 21;
               case 58 -> 11;
               case 59 -> 35;
               case 60 -> 54;
               case 61 -> 29;
               case 62 -> 9;
               default -> 7;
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
      h[0] = "\u000e9V3X]\u00101L|9J\u000e=C&\u0005";
      h[1] = "^-\u0016B;BU\"\u0007\rZL^)\u0003W";
      h[2] = "\u0012gZ\u0017?\u0015\u000e}XK%\u0001\u001e~\u0013Z!\t\u0018{I\u0017$\r\ry\u0013Ɇ";
      h[3] = "<I7Gke7F&\b\u0017|8\\(K L.K$V1`9F";
      h[4] = "Ru}1\u001f+No\u007fm\u0005?^l4|\u00017Xin1ě";
      h[5] = "<Juu\u0007{<Jb)\u000bt&\u0001b7\u000ba!p6iX'vLm:\u0019a\r\u00183i\\";
      h[6] = "\u0019K`/Xt\u0007Cz`\u0005u\u0001Ow#XR\u0007Xs/\u001b";
      h[7] = "60r\u0012&\b(8h]n\b22p\u001ag\u0013r\u0012k\u001d{\b14v";
      h[8] = void.class;
      i[8] = "java/lang/Void";
      h[9] = "pSfs\u0016rn[|<^rtQd{Wi4bbw\\nySdw";
      h[10] = "64Xl5\n*.Z0/\u001e:-\u0011!+\u0016<(Kl.\u0012)*\u0011Ӧ";
      h[11] = boolean.class;
      i[11] = "java/lang/Boolean";
      h[12] = "VrQ\u0006ebHzKI-bRpS\u000e$y\u0012UR\t(cU|I";
      h[13] = ";dnq5f'~l-/r7}'<(a18j0*~5xmq7a;ul,4z:q'\u001c(~9wg;\u0017a;ul,4z:qZ6)x";
      h[14] = "m\b1$Z\u0001f\u0007 k'\u0019u\u0000)\"";
      h[15] = "\u0003[q~\u000e#\u001fAs\"\u00147\u000fB83\u0010?\tGb~\u001d&\u0005\u0007p5\u001d\"\u0019[s~\u001f9\u0001Dw>\u0018x\r[q~98\u000fAw>\b\u0004\tOs\"\u00198\u000fL";
      h[16] = "7&~\ft}7&iPxr-miNxg*\u001c8\u001b/$";
      h[17] = "^w)-\r2Ux8b`6Ud\f)R+Qx<)";
      h[18] = "\"%@\u0001\u0019\u0018\"%W]\u0015\u00178nWC\u0015\u0002?\u001f\u0001\u001cF@";
      h[19] = "\u00162\n\u0000L#\n(\b\\V7\u001a+CMQ$\u001cn\u0018ZW:\nn=OW$";
      h[20] = "\u001c\u0015\u0004\u0016\t\u0017\u0000\u000f\u0006J\u0013\u0003\u0010\fM[\u0014\u0010\u0016I\u0010]\u000f\u0016\u001a\t\u0004\u0016(\u0007\u0007\u0013\nV\u001c";
      h[21] = "/HV\u0015\u00174Zh]\u001a\u0006{'pN\u001d\u000f2O";
      h[22] = "|\"%bfX`8'>|Lp;l/xDv>6bu]z~7%:Zz>&#c\u0003p?,8qUg~\u0001#zYv(6\rwYz?,";
      h[23] = "\u0000\u0000Zk]\f\u0000\u0000M7Q\u0003\u001aKM)Q\u0016\u001d:\u0019|\u0002Q";
      h[24] = "Z~\u0018~YkDv\u000218nDv\u0001q\u0016r";
      h[25] = "\u0003Ke4*E\bDt{MG\u001dOt0v";
      h[26] = int.class;
      i[26] = "java/lang/Integer";
      h[27] = "\u0011W.OIZL\u00071\u001e,K}P*^]\u001f\u0007S!_Ig\u0014S8WT\u001d\u0017X9C,";
      h[28] = "A4\u0004 cWB?\u00054\u001bVP:\u001d-\u001bDB&\r)aGI'\u0019QvOZ;\u0000>tQMa|";
      h[29] = "\u0004i?F\u001d?[mf#\u001a8\u0019v?Y\r\u0013\u0007m\u0018^\u00041`24E\u00045\u00000d@\u0001UYa8G\u00005[1=B`";
      h[30] = "&\u0003'\nwFzA4\u0018\u0012H\u001c\u0000>\u000e}Eg^9\u0019c!&B:\u001dvZxE-\u0003\u0012";
      h[31] = "$D\u0010Y\u0010@|N\u0005XuL\u007fR9@\u001eB\u0018\u0015ICN^iP\tJ\u000b\"&\u0017\u001e\u0010I\u001e~O\u0012Gu";
      h[32] = ">J\r\"8Kk@\tiGK3z\u0015(&Q;!\u00008?F,[\u00033>RT";
      h[33] = "PW\u0011!PbSUH\")Ƿ=[M8K-Q\u0012\u0013eU\u0013\u0003T\u001cg\u0015/[\f\u00100)";
      h[34] = "!\u0006w\u000b\u0006{3\u0003t\u0005`2(\u001ef\t!,=dt\u000e\u0018;9\u001ew\u0005\u0019/A\u0005wX\u000f(xY#]\u0000J";
      h[35] = "H36M~\u000b\u00109#L\u001b\u0007\u0015;.PaiJ;=]w\r\rf2M\u001bU\u0018;\"Xy\r\u0012.#=";
      h[36] = "Y$\u0003\b.V\u0000}\u000f]\u001fĐfv\t\u0002}\n\n?W_c4";
      h[37] = "B\u0012\u0015I\fVOUOY`MCR\u001eC\f\u007f\u0014\u001fG\u001b_(DE\u001aT\u001fT\u0011O\u001e\u001f`";
      h[38] = "+?\n%g{(=S&\u001eԋF3V<|4*z\bab\n";
      h[39] = "C*4T:\u001aNmnDV\u0001Bj?^:3\u0015'f\u0006gdC*4T:\u001aNmnDV\u000eDr/F*[Nvd9:XD{3G7\u001f\u001ek_";
      h[40] = "Md\u00058*\u0004\u001cx\u0005yDT#t\u000105\u0000Yw\n1!xJw\u00139<\u0002I|\u0012-D";
      h[41] = "\u001b\u001aE~.KN\u0010A5QR\u001c\rAi=`HK\u00114`7\u0018\u001bY\u007f)M\u001b\u0010XkQ]\u001a\u0015Qq-\b\u0010\u0011\u001a\u000e";
      h[42] = "7&\u0011N%Qey\u0018FZԚ\f,\u0006E:\u0006rf\u001eU+o";
      h[43] = "\u007f\nFpj\u0014|\u0001Gd\u0012\u0012q$Y~\u007f\u0014]\tEl\u0012\u0007|\u0018Oyh\u0004w\u0019[\u0001";
      h[44] = "\u007f\n\u0015\u0006l##H\u0006\u0014\tϛE\u0002\u0019\u0014t.4H\u0013\u00038D,Y\f\u000fq>/R\r\u001b\t.\u007fBLFw//\nE~";
      h[45] = "o\u0013*Ma\"}\u00166\n\nwa\u00145\u001f]%9CoN\nu<\u0012<\u001ftx{H,";
      h[46] = "^\u0011>]\u0010N\fN7UoǅeLpF\u0002\u001c\u001bA7\u001c\u0012p\nY-\u0015\u0006O\u001d_2@o";
      h[47] = "*eL\b\u000e}s<@]?ò\u00157F\u0002]!y~\u0018_C\u001f";
      h[48] = "\u0002(Iq\u0005\u0002\u0015.V$l\\\u0016\u001cM1\u0010Lma\u0013/\u000e\u0003\u0001(Mr\u0010=";
      h[49] = "M\u000f}g>xN\u0004|sFiC\u0003y\u007f'd_eoi|i\\\u000egz82$U>p$<H\u001c`-:\u0002";
      h[50] = "T@>\u0018\u0013K\u001eX.\tzP\u0002Y%\u001f\u0016bS\u001bzEF5SI!\b\u001fW\u000bC4\tz";
      h[51] = "\u0000\u00065\u0006\u001d\rX\f \u0007x\nU\u0012QF\n\u0013\u0000\u0012=\u0014\u0013V\\jm\u001a\u001c\u001fY\b5\u0010\t\u001e<";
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
               var12 = f(134441310475458L, 0L);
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
               var23 = f(134441310475458L, 0L);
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
               var23 = f(134441310475458L, 0L);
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
         if (var8 != 234 && var8 != 213 && var8 != 192 && var8 != 196) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 252) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 237) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 234) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 213) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 192) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_2BED50" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
