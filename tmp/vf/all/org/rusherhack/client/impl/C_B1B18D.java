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
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.local.LocalAccess;

public final class C_B1B18D implements IArg<IModule> {
   private static final long a = C_D10D50.a(5115687677344403139L, -7958132318211415201L, MethodHandles.lookup().lookupClass()).a(211711701594693L);
   private static final String c;
   private static final Object[] d = new Object[37];
   private static final String[] e = new String[37];

   @Override
   public List<String> getSuggestions(CommandProcessingSink param1, CommandData$ArgumentData param2, String param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_B1B18D.a J
      // 03: ldc2_w 33109669471028
      // 06: lxor
      // 07: lstore 4
      // 09: aload 0
      // 0a: astore 9
      // 0c: ldc2_w -8819060294649317
      // 0f: lload 4
      // 11: pop2
      // 12: pop2
      // 13: invokestatic org/rusherhack/client/impl/C_4E6970.Ĭ ()Z
      // 16: new java/util/ArrayList
      // 19: dup
      // 1a: invokespecial java/util/ArrayList.<init> ()V
      // 1d: astore 1
      // 1e: istore 6
      // 20: ldc2_w -4863380971576780
      // 23: lload 4
      // 25: pop2
      // 26: pop2
      // 27: invokestatic org/rusherhack/client/api/RusherHackAPI.getModuleManager ()Lorg/rusherhack/core/feature/IFeatureManager;
      // 2a: ldc2_w -8629582913212722
      // 2d: lload 4
      // 2f: pop2
      // 30: pop2
      // 31: invokeinterface org/rusherhack/core/feature/IFeatureManager.getFeatures ()Ljava/lang/Iterable; 1
      // 36: ldc2_w -5017114318688803
      // 39: lload 4
      // 3b: pop2
      // 3c: pop2
      // 3d: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 42: astore 2
      // 43: aload 2
      // 44: ldc2_w -8950932942155213
      // 47: lload 4
      // 49: pop2
      // 4a: pop2
      // 4b: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 50: ifeq f6
      // 53: aload 2
      // 54: ldc2_w -5193975658278868
      // 57: lload 4
      // 59: pop2
      // 5a: pop2
      // 5b: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 60: checkcast org/rusherhack/client/api/feature/module/IModule
      // 63: ldc2_w -4646512207958028
      // 66: lload 4
      // 68: pop2
      // 69: pop2
      // 6a: invokeinterface org/rusherhack/core/interfaces/INamed.getAliases ()[Ljava/lang/String; 1
      // 6f: dup
      // 70: astore 7
      // 72: arraylength
      // 73: istore 8
      // 75: bipush 5
      // 76: bipush 3
      // 77: ishr
      // 78: bipush 1
      // 79: dup
      // 7a: pop2
      // 7b: dup
      // 7c: istore 0
      // 7d: iload 8
      // 7f: if_icmpge 43
      // 82: aload 7
      // 84: iload 0
      // 85: aaload
      // 86: dup
      // 87: astore 10
      // 89: ldc2_w -4933816089869325
      // 8c: lload 4
      // 8e: pop2
      // 8f: pop2
      // 90: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 93: aload 3
      // 94: ldc2_w -4933816089869325
      // 97: lload 4
      // 99: pop2
      // 9a: pop2
      // 9b: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 9e: ldc2_w -4610917467399781
      // a1: lload 4
      // a3: pop2
      // a4: pop2
      // a5: checkcast java/lang/CharSequence
      // a8: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // ab: iload 6
      // ad: ifne 50
      // b0: iload 6
      // b2: ifne f3
      // b5: ifeq ef
      // b8: goto c9
      // bb: ldc2_w -8920442206417849
      // be: lload 4
      // c0: pop2
      // c1: pop2
      // c2: checkcast net/minecraft/class_151
      // c5: invokestatic org/rusherhack/client/impl/C_B1B18D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // c8: athrow
      // c9: aload 1
      // ca: aload 10
      // cc: ldc2_w -5113174672434930
      // cf: lload 4
      // d1: pop2
      // d2: pop2
      // d3: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // d8: pop
      // d9: iload 6
      // db: ifeq 43
      // de: goto ef
      // e1: ldc2_w -8920442206417849
      // e4: lload 4
      // e6: pop2
      // e7: pop2
      // e8: checkcast net/minecraft/class_151
      // eb: invokestatic org/rusherhack/client/impl/C_B1B18D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // ee: athrow
      // ef: iinc 0 1
      // f2: iload 0
      // f3: goto 7d
      // f6: aload 1
      // f7: areturn
   }

   public IModule Ċ(CommandProcessingSink param1, String param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_B1B18D.a J
      // 03: ldc2_w 107081063257737
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 5355539461956774786
      // 0b: lload 3
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_4E6970.å ()Z
      // 11: istore 5
      // 13: aload 0
      // 14: aload 2
      // 15: astore 0
      // 16: astore 2
      // 17: ldc2_w 5355843978491238281
      // 1a: lload 3
      // 1b: pop2
      // 1c: pop2
      // 1d: invokestatic org/rusherhack/client/api/RusherHackAPI.getModuleManager ()Lorg/rusherhack/core/feature/IFeatureManager;
      // 20: aload 0
      // 21: ldc2_w 5355305369037986346
      // 24: lload 3
      // 25: pop2
      // 26: pop2
      // 27: checkcast java/lang/String
      // 2a: invokeinterface org/rusherhack/core/feature/IFeatureManager.getFeature (Ljava/lang/String;)Ljava/util/Optional; 2
      // 2f: dup
      // 30: astore 1
      // 31: iload 5
      // 33: ifeq 6c
      // 36: ldc2_w 5355772628155086018
      // 39: lload 3
      // 3a: pop2
      // 3b: pop2
      // 3c: invokevirtual java/util/Optional.isPresent ()Z
      // 3f: ifeq 70
      // 42: goto 52
      // 45: ldc2_w 5358493662720735738
      // 48: lload 3
      // 49: pop2
      // 4a: pop2
      // 4b: checkcast net/minecraft/class_151
      // 4e: invokestatic org/rusherhack/client/impl/C_B1B18D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 51: athrow
      // 52: aload 1
      // 53: ldc2_w 5355439158350340844
      // 56: lload 3
      // 57: pop2
      // 58: pop2
      // 59: invokevirtual java/util/Optional.get ()Ljava/lang/Object;
      // 5c: goto 6c
      // 5f: ldc2_w 5358493662720735738
      // 62: lload 3
      // 63: pop2
      // 64: pop2
      // 65: checkcast net/minecraft/class_151
      // 68: invokestatic org/rusherhack/client/impl/C_B1B18D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6b: athrow
      // 6c: checkcast org/rusherhack/client/api/feature/module/IModule
      // 6f: areturn
      // 70: new org/rusherhack/core/command/exceptions/ArgumentException
      // 73: dup
      // 74: getstatic org/rusherhack/client/impl/C_B1B18D.c Ljava/lang/String;
      // 77: ldc2_w 5354809338128684344
      // 7a: lload 3
      // 7b: pop2
      // 7c: pop2
      // 7d: checkcast java/lang/String
      // 80: invokestatic org/rusherhack/core/animation/Animation.$ (Ljava/lang/String;)Ljava/lang/String;
      // 83: bipush 5
      // 84: bipush 2
      // 85: ishr
      // 86: dup
      // 87: dup
      // 88: pop2
      // 89: anewarray 5
      // 8c: bipush 1
      // 8d: dup
      // 8e: pop2
      // 8f: dup
      // 90: bipush 2
      // 91: bipush 5
      // 92: iand
      // 93: bipush 1
      // 94: dup
      // 95: pop2
      // 96: aload 0
      // 97: aastore
      // 98: ldc2_w 5358637173302375013
      // 9b: lload 3
      // 9c: invokedynamic Í (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_B1B18D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a1: invokespecial org/rusherhack/core/command/exceptions/ArgumentException.<init> (Ljava/lang/String;)V
      // a4: athrow
   }

   static {
      b();
      long var0 = a ^ 9721494650259L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("n9l\u009e°\u000e\u0098,!×\u0007\u0006èª@|\u000bÎ\u0094\u0004ý\u0098\u0080d".getBytes("ISO-8859-1"));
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
               case 0 -> 27;
               case 1 -> 4;
               case 2 -> 40;
               case 3 -> 39;
               case 4 -> 18;
               case 5 -> 55;
               case 6 -> 41;
               case 7 -> 21;
               case 8 -> 30;
               case 9 -> 1;
               case 10 -> 62;
               case 11 -> 14;
               case 12 -> 6;
               case 13 -> 25;
               case 14 -> 53;
               case 15 -> 12;
               case 16 -> 20;
               case 17 -> 19;
               case 18 -> 37;
               case 19 -> 63;
               case 20 -> 42;
               case 21 -> 38;
               case 22 -> 60;
               case 23 -> 33;
               case 24 -> 43;
               case 25 -> 57;
               case 26 -> 29;
               case 27 -> 8;
               case 28 -> 13;
               case 29 -> 45;
               case 30 -> 5;
               case 31 -> 54;
               case 32 -> 24;
               case 33 -> 3;
               case 34 -> 47;
               case 35 -> 52;
               case 36 -> 16;
               case 37 -> 9;
               case 38 -> 36;
               case 39 -> 44;
               case 40 -> 7;
               case 41 -> 10;
               case 42 -> 48;
               case 43 -> 15;
               case 44 -> 31;
               case 45 -> 58;
               case 46 -> 51;
               case 47 -> 61;
               case 48 -> 34;
               case 49 -> 56;
               case 50 -> 0;
               case 51 -> 22;
               case 52 -> 17;
               case 53 -> 50;
               case 54 -> 28;
               case 55 -> 32;
               case 56 -> 26;
               case 57 -> 11;
               case 58 -> 59;
               case 59 -> 23;
               case 60 -> 35;
               case 61 -> 2;
               case 62 -> 46;
               default -> 49;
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
      d[0] = "H\u0018Jwq\u001aT\u0002H+k\u000eD\u0001\u0003:o\u0006B\u0004Ywj\u0002W\u0006\u0003м";
      d[1] = ")-lV\t557n\n\u0013!%4%\u001b\u00142#qh\u0017\u0016-'1oV\u000b2)<n\u000b\b)(8%;\u0014-+>e\u001c+2)<n\u000b\b)(8X\u0011\u0015+";
      d[2] = "\f(<,kU\u0007'-c\u0016M\u0014 $*";
      d[3] = "\u0018Oo4\u0018\u0012\u0004Umh\u0002\u0006\u0014V&y\u0006\u000e\u0012S|4\u000b\u0017\u001e\u0013n\u007f\u000b\u0013\u0002Om4\u0007\b\u0013Hd\u007fD.:Rlo\u0006\u0002";
      d[4] = "EoCs\u0018\b[gY<z\u0014\\z";
      d[5] = "&MhuEw-By:$y&I}`";
      d[6] = boolean.class;
      e[6] = "java/lang/Boolean";
      d[7] = "?\u007f\u0010\u0013:=!w\n\\]<0l\u0007\u0006{:";
      d[8] = "xpAL3as\u007fP\u0003TywcVOqh";
      d[9] = "\u0017\u001e\u0004\u001b\\\u0004\u000b\u0004\u0006GF\u0010\u001b\u0007MVB\u0018\u001d\u0002\u0017\u001bO\u0001\u0011B1@]\u0019\u001d\u001e+TM\u001a9<*";
      d[10] = "\\ie{ \u001f@sg':\u000bPp,6=\u0018V5d03\u001eFig{\u001b,Vzv  \u000f~zl45\u000fA";
      d[11] = "\u0007v+\u0000+\r\u001bl)\\1\u0019\u000bobM6\n\r*%@-\u001d\u001ab-M<\u000bFM\u0002O4\u001d\f";
      d[12] = "ps*O`;\u0005S!@qtxK2Gx=\u0010";
      d[13] = "<N?^&\u000b7A.\u0011K\u000f7]\u001aZy\u00123A*Z";
      d[14] = "?m\u001cu8d?m\u000b)4k%&\u000b74~\"WYnd";
      d[15] = "aQs%jw}KqypcmH:htkkM`%qo~O:ү";
      d[16] = "7hzRZF)``\u001d;C)`c]\u0015_";
      d[17] = "\u0005FE[uA\u0019\\G\u0007oU\t_\f\u0016hF\u000f\u001aC\u001bnY\u000b@K\u001ai\u001a+ZK\u0018f@\u0003[L";
      d[18] = "\u0013HbtH#fhi{Yl\u0007fbp]6s";
      d[19] = "*\u0018edi]g\u001ezz\u0002\u000ex\u0007Jgk\u001dh\u0001i\n;\u0000jF9d8\\iJ\u0004`f\u0003k\u0005gs|\ne{";
      d[20] = "Tz\u0010y~$Qs\u001e2\u001ea?-A=#pQ.\u001d>/M\u0006u_\u007f##\u0005)\\s\u001e";
      d[21] = "QX(\u000fLnK\u000e/rĮ\u001c\u0002\u0002-\u000fN}JSs\u000e,%ZAqOB&\u0006B}r\u0016v\u0007@=\u0018\u0014x\u0006ZL";
      d[22] = "\u00124xGy_\u0011j}G\u0012REbG\u0011v\u0004Yb~\u0014y\u0004\u0015\u000e{IbGS>7F|^)";
      d[23] = "~\u0003\u001a\b<H(\u001d\u0015GMD/\f\fwvF}\f\u001cNsI}@p";
      d[24] = "\bl\u0015st\u0002\u000b0\u0016\u007fI\u0010VI\r1$\u0016zd\u0011#IUPrWs'V\fq[N";
      d[25] = "StzX{Y\u000fs#C\u0018H\u0011#bLdN\u0017N$ZrV\u001c$rD}\u0019m";
      d[26] = "+h< \u0002e8r5.|g:T$3\u0007k'p^b\u001fv=vn.\u0010h$\f";
      d[27] = "{f~\u000fmB:k?\u0018\u0001M(f\u0004\u000em_!w\u0004\u0000gK*w;i>A$t*UsG;jA";
      d[28] = "-f$k;9,(5q\u0006mp%\u001dtgkf4/\u00106i#?7q8:t5T";
      d[29] = "\u00046x3HM\u0017,q=6A\u0003.\u001avR\u0011\u001e>#s]\u0011RR";
      d[30] = "(iGrH*$fR54µA6^~H\"qzQ`QX";
      d[31] = "9!\u001bJ\u001c6:}\u0018F!3g&\u0018\u001e@>{@UFB'o2^\u0007\u001a8\u0000|\u0007\u0007]\"00\b\u0019DX";
      d[32] = "\u007fM+\u0010!ke\u001b,m(\u0019$Q4\t\u007f&x\u0014!QA(oP+S~t*Esm";
      d[33] = "U&R)CX\u00038]f2R\u0000\"~;BNie[&NHY)T8W2";
      d[34] = "0HBJS@3\u0014AFn@nSX\u001e\u0012.0HBJS@3\u0014AFnEuCQH\u0013GmHXwWOv\u0014\u0000\u0019T\u0013u\u0018=";
      d[35] = "-QXv'A!^M1[ėD\u000eAz'ItBNd>3";
      d[36] = "c\u0010d\t\u000eE.\u0016{\u0017e\u00161\u000fK\n\f\u0005!\th\u001ceGf\u0011x\u0004\u0015\u001baHcg";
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
               var12 = f(364544349063232L, 0L);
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
               var23 = f(364544349063232L, 0L);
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
               var23 = f(364544349063232L, 0L);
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
         if (var8 != 236 && var8 != 186 && var8 != 'X' && var8 != 246) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 228) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 205) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 236) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 186) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'X') {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_B1B18D" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
