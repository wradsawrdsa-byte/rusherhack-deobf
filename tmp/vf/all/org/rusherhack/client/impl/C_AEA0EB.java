package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_1792;
import org.rusherhack.client.api.feature.command.arg.ItemReference;
import org.rusherhack.client.api.utils.registry.ItemRegistry;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.exceptions.ArgumentException;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.local.LocalAccess;

public final class C_AEA0EB implements IArg<ItemReference> {
   private static final long a = C_D10D50.a(-2082765525220568068L, -2234286567025616518L, MethodHandles.lookup().lookupClass()).a(271938685260416L);
   private static final String c;
   private static final Object[] d = new Object[30];
   private static final String[] e = new String[30];

   public ItemReference Ȧ(CommandProcessingSink var1, String var2) {
      long var3 = a ^ 40011711511467L;
      String var6 = var2;
      long var10001 = -1254469667206552878L;
      class_1792[] var7;
      class_1792[] var10000 = var7 = ItemRegistry.getItems(var2);

      try {
         if (var10000.length == 0) {
            throw new ArgumentException(c + var6);
         }
      } catch (class_151 var5) {
         var10001 = -1254890174628931045L;
         throw a(var5);
      }

      return new ItemReference(var7, var2);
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
      // 000: getstatic org/rusherhack/client/impl/C_AEA0EB.a J
      // 003: ldc2_w 41331974531792
      // 006: lxor
      // 007: lstore 4
      // 009: aload 0
      // 00a: aload 2
      // 00b: astore 0
      // 00c: astore 2
      // 00d: new java/util/ArrayList
      // 010: dup
      // 011: invokespecial java/util/ArrayList.<init> ()V
      // 014: astore 1
      // 015: ldc2_w -4707010938351140
      // 018: lload 4
      // 01a: pop2
      // 01b: pop2
      // 01c: invokestatic org/rusherhack/client/impl/C_4E6970.Ĭ ()Z
      // 01f: ldc2_w -4783397523185355
      // 022: lload 4
      // 024: pop2
      // 025: pop2
      // 026: getstatic org/rusherhack/client/api/utils/registry/ItemRegistry.WILD_CARDS Ljava/util/HashMap;
      // 029: ldc2_w -5051846572972597
      // 02c: lload 4
      // 02e: pop2
      // 02f: pop2
      // 030: invokevirtual java/util/HashMap.keySet ()Ljava/util/Set;
      // 033: ldc2_w -4978249728686966
      // 036: lload 4
      // 038: pop2
      // 039: pop2
      // 03a: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 03f: astore 0
      // 040: istore 6
      // 042: aload 0
      // 043: ldc2_w -5145059981558349
      // 046: lload 4
      // 048: pop2
      // 049: pop2
      // 04a: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 04f: ifeq 0f5
      // 052: aload 0
      // 053: ldc2_w -5393809035400178
      // 056: lload 4
      // 058: pop2
      // 059: pop2
      // 05a: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 05f: checkcast [Ljava/lang/String;
      // 062: dup
      // 063: astore 7
      // 065: astore 8
      // 067: aload 8
      // 069: arraylength
      // 06a: istore 9
      // 06c: bipush 3
      // 06d: bipush 2
      // 06e: ishr
      // 06f: bipush 1
      // 070: dup
      // 071: pop2
      // 072: iload 6
      // 074: ifne 125
      // 077: dup
      // 078: istore 10
      // 07a: iload 9
      // 07c: if_icmpge 042
      // 07f: aload 8
      // 081: iload 10
      // 083: aaload
      // 084: dup
      // 085: astore 11
      // 087: ldc2_w -5419832519704590
      // 08a: lload 4
      // 08c: pop2
      // 08d: pop2
      // 08e: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 091: aload 3
      // 092: ldc2_w -5419832519704590
      // 095: lload 4
      // 097: pop2
      // 098: pop2
      // 099: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 09c: ldc2_w -5102791403395423
      // 09f: lload 4
      // 0a1: pop2
      // 0a2: pop2
      // 0a3: checkcast java/lang/CharSequence
      // 0a6: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 0a9: iload 6
      // 0ab: ifne 04f
      // 0ae: iload 6
      // 0b0: ifne 0f2
      // 0b3: ifeq 0ed
      // 0b6: goto 0c7
      // 0b9: ldc2_w -4857658353104032
      // 0bc: lload 4
      // 0be: pop2
      // 0bf: pop2
      // 0c0: checkcast net/minecraft/class_151
      // 0c3: invokestatic org/rusherhack/client/impl/C_AEA0EB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c6: athrow
      // 0c7: aload 1
      // 0c8: aload 11
      // 0ca: ldc2_w -5494549936533366
      // 0cd: lload 4
      // 0cf: pop2
      // 0d0: pop2
      // 0d1: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0d6: pop
      // 0d7: iload 6
      // 0d9: ifeq 042
      // 0dc: goto 0ed
      // 0df: ldc2_w -4857658353104032
      // 0e2: lload 4
      // 0e4: pop2
      // 0e5: pop2
      // 0e6: checkcast net/minecraft/class_151
      // 0e9: invokestatic org/rusherhack/client/impl/C_AEA0EB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ec: athrow
      // 0ed: iinc 10 1
      // 0f0: iload 10
      // 0f2: goto 07a
      // 0f5: ldc2_w -4817924846226144
      // 0f8: lload 4
      // 0fa: pop2
      // 0fb: pop2
      // 0fc: getstatic org/rusherhack/client/api/utils/registry/ItemRegistry.ITEMS Ljava/util/Map;
      // 0ff: ldc2_w -5242515403642476
      // 102: lload 4
      // 104: pop2
      // 105: pop2
      // 106: invokeinterface java/util/Map.keySet ()Ljava/util/Set; 1
      // 10b: ldc2_w -4978249728686966
      // 10e: lload 4
      // 110: pop2
      // 111: pop2
      // 112: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 117: astore 0
      // 118: aload 0
      // 119: ldc2_w -5145059981558349
      // 11c: lload 4
      // 11e: pop2
      // 11f: pop2
      // 120: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 125: ifeq 181
      // 128: aload 0
      // 129: ldc2_w -5393809035400178
      // 12c: lload 4
      // 12e: pop2
      // 12f: pop2
      // 130: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 135: checkcast java/lang/String
      // 138: dup
      // 139: astore 7
      // 13b: aload 3
      // 13c: ldc2_w -5419832519704590
      // 13f: lload 4
      // 141: pop2
      // 142: pop2
      // 143: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 146: ldc2_w -5102791403395423
      // 149: lload 4
      // 14b: pop2
      // 14c: pop2
      // 14d: checkcast java/lang/CharSequence
      // 150: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 153: iload 6
      // 155: ifne 17b
      // 158: ifeq 118
      // 15b: goto 16c
      // 15e: ldc2_w -4857658353104032
      // 161: lload 4
      // 163: pop2
      // 164: pop2
      // 165: checkcast net/minecraft/class_151
      // 168: invokestatic org/rusherhack/client/impl/C_AEA0EB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 16b: athrow
      // 16c: aload 1
      // 16d: aload 7
      // 16f: ldc2_w -5494549936533366
      // 172: lload 4
      // 174: pop2
      // 175: pop2
      // 176: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 17b: pop
      // 17c: iload 6
      // 17e: ifeq 118
      // 181: aload 1
      // 182: areturn
   }

   static {
      b();
      long var0 = a ^ 31837861949376L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("Õ0\u000bB\u0001\u0018\u0010áS\u0018¿\u001brGE¦".getBytes("ISO-8859-1"));
      String var5 = a(var4).intern();
      byte var10001 = -1;
      c = var5;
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

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (e[var4] != null) {
         return var4;
      } else {
         Object var5 = d[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 21;
               case 1 -> 38;
               case 2 -> 52;
               case 3 -> 16;
               case 4 -> 40;
               case 5 -> 22;
               case 6 -> 39;
               case 7 -> 45;
               case 8 -> 18;
               case 9 -> 13;
               case 10 -> 29;
               case 11 -> 25;
               case 12 -> 12;
               case 13 -> 6;
               case 14 -> 54;
               case 15 -> 19;
               case 16 -> 33;
               case 17 -> 15;
               case 18 -> 43;
               case 19 -> 3;
               case 20 -> 60;
               case 21 -> 27;
               case 22 -> 4;
               case 23 -> 44;
               case 24 -> 17;
               case 25 -> 61;
               case 26 -> 28;
               case 27 -> 0;
               case 28 -> 8;
               case 29 -> 55;
               case 30 -> 5;
               case 31 -> 30;
               case 32 -> 46;
               case 33 -> 11;
               case 34 -> 24;
               case 35 -> 63;
               case 36 -> 26;
               case 37 -> 37;
               case 38 -> 53;
               case 39 -> 7;
               case 40 -> 56;
               case 41 -> 48;
               case 42 -> 31;
               case 43 -> 49;
               case 44 -> 36;
               case 45 -> 51;
               case 46 -> 9;
               case 47 -> 59;
               case 48 -> 2;
               case 49 -> 42;
               case 50 -> 58;
               case 51 -> 50;
               case 52 -> 23;
               case 53 -> 34;
               case 54 -> 62;
               case 55 -> 10;
               case 56 -> 32;
               case 57 -> 47;
               case 58 -> 14;
               case 59 -> 41;
               case 60 -> 20;
               case 61 -> 57;
               case 62 -> 35;
               default -> 1;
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

            e[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      d[0] = "N0_g}\u007fP8E(\u001fcW%";
      d[1] = "?\u001ap O\u000b4\u0015ao.\u0005?\u001ee5";
      d[2] = boolean.class;
      e[2] = "java/lang/Boolean";
      d[3] = ":\u001a-E\u00126$\u00127\nu75\t:PS1";
      d[4] = "\u001b\u001a)\u001b{-\u0010\u00158T\u00065\u0003\u00121\u001d";
      d[5] = "fe44@cxm.{#w|";
      d[6] = "|,f\u0002&{b$|M[kb";
      d[7] = "\u000fF9Y+F\u0004I(\u0016FB\u0004U\u001c]t_\u0000I,]";
      d[8] = "rH\u0011q&}l@\u000b>@ikA*qx";
      d[9] = "w\\/\u001c\u000f.kF-@\u0015:{EfQ\u00112}@<\u001c\u001c+q\u0000=F\u00147k\u0000:W\u001a2kZ:KS\u0012lK%`\u0018<q]<@\u0004";
      d[10] = "N\\\u0011\"\fpRF\u0013~\u0016dBEXo\u0012lD@\u0002\"\u0017hQBXў";
      d[11] = "A\u0018*<LwA\u0018=`@x[S=~@m\\\"o'\u0010";
      d[12] = "\u00118o5\u0007\u0018\r\"mi\u001d\f\u001d!&x\u0019\u0004\u001b$|5\u001c\u0000\u000e&&ҿ";
      d[13] = "r\fBX\u001e>n\u0016@\u0004\u0004*~\u0015\u000b\u0015\u00039xPF\u0019\u0001&|\u0010AX\u001c9r\u001d@\u0005\u001f\"s\u0019\u000b5\u0003&p\u001fK\u0012<9r\u001d@\u0005\u001f\"s\u0019v\u001f\u0002 ";
      d[14] = "Z\u0006u\u00148\u001dF\u001cwH\"\tV\u001f<Y&\u0001P\u001af\u0014+\u0018\\Zt_+\u001c@\u0006w\u0014)\u0007X\u0019sT.FT\u0006u\u0014\u0003\u001cP\u0019@_,\rG\u0011|Y/";
      d[15] = "w\u000fb] *A*b]7vM%x\u00167hM0\u007fge3\u0015q7";
      d[16] = "-P\r5, \u007f\u000fTY)(~n\u00043>yuUZ48t\u0012WY;y<|\u0003G3%D";
      d[17] = "MDh \u0004\u0013MAf$uA\u001e@Y&\u0018K\b<#1M\u0011IMb;\u0016RsUj<\u000bM\f^&0\u0015.";
      d[18] = "\u0011\u001fV'w8P\u0019\rl\u00163F\u0004AU/?UIZnq8SD=";
      d[19] = ")~\u001b1[zht@rawuQDq\fqY|Xca0y-\u001c4\u0010qsv_\u000e";
      d[20] = "9k \u001dD\nh7.\u001d(\u001bh#\u0007ITx94;]T\u001ay<#J(";
      d[21] = "P3G-HX\u000b3\u0003e(Ȍo`Xw\u0018F\r`\u0004{\u0012\"T:\u0004+\u0012S\u00150_h(\u0013\u00152\u0003lIY\u001d!B\u0014";
      d[22] = "Qa1F<\\\u0010kj\u0005\u0006F\rlu\u0010gK\u0011\n4CfT\u0005nq\u001ccNj3m\u001b?U\u0004gs\u0013c-";
      d[23] = "`~\u0007&\u000b\\!x\\mjQ3n*9\u001aMZ,\b6SI4x\u0016>\u000f1";
      d[24] = "o/K\u0013\u0017%/'S\u0004k&/$V\u0003\u0017 )I\u0016\u0001\u000052$W\u0007[~S";
      d[25] = "\u000eG\u0003\u001f\u0014z\u0002DIF+y^D#\u0012W\u001a\u000fS\u001f\u0006WxO[\u0007\u0011+";
      d[26] = "S~cq/<S{mu^@1KVP^=Tz*g,l\bt*";
      d[27] = "v\r\\Z:\u0003-\r\u0018\u0012Z\u0010I_\u0018\u0013`\u00172\u0002F\u00010yyPWY4\u0002$\u000eE\tZ";
      d[28] = "#AN4I.iW\u001a;7Ļ\u0013\u0017\u00149\u000eg}C\n1R\u001f";
      d[29] = "a-K\u007fDha(E{5\n\u001e\u0011wR~\u001c\u0005\u0019`\u0005\b'$5\u0004e\u0004$nl";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = d[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(e[var4]);
            d[var4] = var5;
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = e[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               d[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     d[var4] = var13;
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
               var12 = f(135033796014956L, 0L);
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = e[var4];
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
               d[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(135033796014956L, 0L);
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
                     d[var4] = var19;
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
               var23 = f(135033796014956L, 0L);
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
         if (var8 != 226 && var8 != 164 && var8 != 'j' && var8 != 198) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 206) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'v') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 226) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 164) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'j') {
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

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_AEA0EB" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
