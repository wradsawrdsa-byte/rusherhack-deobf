package org.rusherhack.client.api.utils;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.http.HttpRequest.BodyPublisher;
import java.net.http.HttpRequest.BodyPublishers;
import java.util.LinkedHashMap;
import net.minecraft.class_151;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public final class WebUtils$FormBuilder {
   private final LinkedHashMap<String, String> Ƚ = new LinkedHashMap<>();
   private static final long a = C_D10D50.a(2911835699488942170L, -1516296101554268970L, MethodHandles.lookup().lookupClass()).a(98083060322294L);
   private static final Object[] b = new Object[37];
   private static final String[] c = new String[37];

   public WebUtils$FormBuilder add(String var1, String var2) {
      long var3 = a ^ 53530452175258L;
      long var10002 = -3697770794389478703L;
      long var10004 = -3701858250574349447L;
      this.Ƚ.put(var1, var2);
      return this;
   }

   public static WebUtils$FormBuilder create() {
      return new WebUtils$FormBuilder();
   }

   public BodyPublisher buildPublisher() {
      long var1 = a ^ 7441801575993L;
      long var10001 = -7277240493912473418L;
      String var10000 = this.build();
      var10001 = -7277135956644679184L;
      return BodyPublishers.ofString(var10000);
   }

   private WebUtils$FormBuilder() {
   }

   public String build() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/utils/WebUtils$FormBuilder.a J
      // 003: ldc2_w 5467797522955
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 4
      // 00b: ldc2_w -1210859379390498869
      // 00e: lload 1
      // 00f: invokedynamic ä (JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/utils/WebUtils$FormBuilder.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 014: new java/lang/StringBuilder
      // 017: dup
      // 018: invokespecial java/lang/StringBuilder.<init> ()V
      // 01b: astore 0
      // 01c: astore 3
      // 01d: aload 4
      // 01f: ldc2_w -1207011586981576384
      // 022: lload 1
      // 023: invokedynamic w (Ljava/lang/Object;JJ)Ljava/util/LinkedHashMap; bsm=org/rusherhack/client/api/utils/WebUtils$FormBuilder.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028: ldc2_w -1210781063861550668
      // 02b: lload 1
      // 02c: invokedynamic É (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=org/rusherhack/client/api/utils/WebUtils$FormBuilder.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: ldc2_w -1207119798823420925
      // 034: lload 1
      // 035: invokedynamic É (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/api/utils/WebUtils$FormBuilder.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: dup
      // 03b: astore 5
      // 03d: ldc2_w -1207184861319226116
      // 040: lload 1
      // 041: invokedynamic É (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/utils/WebUtils$FormBuilder.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: ifeq 11b
      // 049: aload 5
      // 04b: ldc2_w -1211158103542155147
      // 04e: lload 1
      // 04f: invokedynamic É (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/utils/WebUtils$FormBuilder.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: checkcast java/util/Map$Entry
      // 057: astore 6
      // 059: aload 0
      // 05a: aload 3
      // 05b: ifnonnull 11c
      // 05e: aload 3
      // 05f: ifnonnull 115
      // 062: goto 06f
      // 065: ldc2_w -1210922654998194949
      // 068: lload 1
      // 069: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/utils/WebUtils$FormBuilder.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: athrow
      // 06f: ldc2_w -1207503358939916423
      // 072: lload 1
      // 073: invokedynamic É (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/utils/WebUtils$FormBuilder.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: ifne 0ab
      // 07b: goto 088
      // 07e: ldc2_w -1210922654998194949
      // 081: lload 1
      // 082: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/utils/WebUtils$FormBuilder.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: athrow
      // 088: aload 0
      // 089: ldc "g"
      // 08b: ldc2_w -1210666942773642113
      // 08e: lload 1
      // 08f: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/utils/WebUtils$FormBuilder.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: ldc2_w -1210976495221137746
      // 097: lload 1
      // 098: invokedynamic É (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=org/rusherhack/client/api/utils/WebUtils$FormBuilder.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: pop
      // 09e: goto 0ab
      // 0a1: ldc2_w -1210922654998194949
      // 0a4: lload 1
      // 0a5: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/utils/WebUtils$FormBuilder.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: athrow
      // 0ab: aload 0
      // 0ac: aload 6
      // 0ae: ldc2_w -1211281191193000869
      // 0b1: lload 1
      // 0b2: invokedynamic É (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/utils/WebUtils$FormBuilder.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: checkcast java/lang/String
      // 0ba: ldc2_w -1210733003283640411
      // 0bd: lload 1
      // 0be: invokedynamic g (JJ)Ljava/nio/charset/Charset; bsm=org/rusherhack/client/api/utils/WebUtils$FormBuilder.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: ldc2_w -1207043287065109605
      // 0c6: lload 1
      // 0c7: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/utils/WebUtils$FormBuilder.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: ldc2_w -1210976495221137746
      // 0cf: lload 1
      // 0d0: invokedynamic É (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=org/rusherhack/client/api/utils/WebUtils$FormBuilder.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: aload 0
      // 0d6: ldc "K"
      // 0d8: ldc2_w -1211255979837158779
      // 0db: lload 1
      // 0dc: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/utils/WebUtils$FormBuilder.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: ldc2_w -1210976495221137746
      // 0e4: lload 1
      // 0e5: invokedynamic É (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=org/rusherhack/client/api/utils/WebUtils$FormBuilder.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: pop2
      // 0eb: aload 0
      // 0ec: aload 6
      // 0ee: ldc2_w -1210415746983810910
      // 0f1: lload 1
      // 0f2: invokedynamic É (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/utils/WebUtils$FormBuilder.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: checkcast java/lang/String
      // 0fa: ldc2_w -1210733003283640411
      // 0fd: lload 1
      // 0fe: invokedynamic g (JJ)Ljava/nio/charset/Charset; bsm=org/rusherhack/client/api/utils/WebUtils$FormBuilder.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: ldc2_w -1207043287065109605
      // 106: lload 1
      // 107: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/utils/WebUtils$FormBuilder.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: ldc2_w -1210976495221137746
      // 10f: lload 1
      // 110: invokedynamic É (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=org/rusherhack/client/api/utils/WebUtils$FormBuilder.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: pop
      // 116: aload 5
      // 118: goto 03d
      // 11b: aload 0
      // 11c: ldc2_w -1210373977488545118
      // 11f: lload 1
      // 120: invokedynamic É (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/utils/WebUtils$FormBuilder.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: areturn
   }

   static {
      a();
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (c[var4] != null) {
         return var4;
      } else {
         Object var5 = b[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 4;
               case 1 -> 47;
               case 2 -> 59;
               case 3 -> 61;
               case 4 -> 36;
               case 5 -> 43;
               case 6 -> 18;
               case 7 -> 38;
               case 8 -> 0;
               case 9 -> 51;
               case 10 -> 17;
               case 11 -> 6;
               case 12 -> 28;
               case 13 -> 15;
               case 14 -> 9;
               case 15 -> 50;
               case 16 -> 20;
               case 17 -> 33;
               case 18 -> 30;
               case 19 -> 1;
               case 20 -> 16;
               case 21 -> 42;
               case 22 -> 21;
               case 23 -> 14;
               case 24 -> 34;
               case 25 -> 57;
               case 26 -> 3;
               case 27 -> 13;
               case 28 -> 2;
               case 29 -> 52;
               case 30 -> 62;
               case 31 -> 7;
               case 32 -> 53;
               case 33 -> 37;
               case 34 -> 11;
               case 35 -> 48;
               case 36 -> 5;
               case 37 -> 58;
               case 38 -> 46;
               case 39 -> 26;
               case 40 -> 32;
               case 41 -> 12;
               case 42 -> 27;
               case 43 -> 49;
               case 44 -> 19;
               case 45 -> 60;
               case 46 -> 41;
               case 47 -> 35;
               case 48 -> 44;
               case 49 -> 63;
               case 50 -> 54;
               case 51 -> 45;
               case 52 -> 56;
               case 53 -> 25;
               case 54 -> 22;
               case 55 -> 24;
               case 56 -> 8;
               case 57 -> 40;
               case 58 -> 23;
               case 59 -> 10;
               case 60 -> 55;
               case 61 -> 31;
               case 62 -> 29;
               default -> 39;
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

            c[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      b[0] = "Do\"R#1Zg8\u001d@%^*\u0011]y6W";
      b[1] = "G9\tD\u0006\u007fL6\u0018\u000bgqG=\u001cQ";
      b[2] = "I^,\u001fB!BQ=P?9QV4\u0019.8JS>\u001b\u001e";
      b[3] = "FCbqQ*MLs>,2^Kzw";
      b[4] = "\u0019.sb\bG\u00054q>\u0012S\u00157:/\u0016[\u00132`b\u001bB\u001fra8\u0013^\u0005r]8\u001f_#(} \t";
      b[5] = "BPd\u000fE\\\\X~@'@FZw\n#H[Y_\u000f\u001b";
      b[6] = "a -\n\u0018F\u007f(7EeV\u007f";
      b[7] = "n)9ZHOm'aX\u000e@v;*OHrp)!_\u0007S`\u000b'Z\u0014Ra<<";
      b[8] = "\u001fk_w\n5\u001ce\u0007uL:\u0007yLb\n\u0018\u001dk[eA/";
      b[9] = "K\u000b=BY\u0002W\u0011?\u001eC\u0016G\u0012t\u000fG\u001eA\u0017.BJ\u0007MW/\u0018B\u001bWW5\u000eA\u0012G\r)B{\u001bE\u0000?\u001ef\u0012W\n;\u000bN";
      b[10] = "cB\u0003hW{}J\u0019'0zlQ\u0014}\u0016|";
      b[11] = "R5mi5;N/o5//^,$$+'X)~i&>Ti\u007f3.\"Ni]\"%\u001bI.f4c\bR5g\u00052'Q#o5";
      b[12] = "4\u0011OJ0a4\u0011X\u0016<n.ZX\b<{)+\nQl";
      b[13] = "#Yb6-W?C`j7C/@+{3K)Eq6>R%\u0005c}>V9Y`6<M!Fdv;\f-Yb6\u0016V)FW}9G>Nk{:";
      b[14] = boolean.class;
      c[14] = "java/lang/Boolean";
      b[15] = "0+?>BH?>g\n>j\u001f$*0\bC(";
      b[16] = "!\u000fbod-.\u001a:f>7;@\\z>3\u0019\u000be{/0?JVa.:\u001b\u001bvb#0#\u000bf}";
      b[17] = "m,P7\u001d0b9\b>G*wcn\"G.U(W#V-sid9W'W8D:Z-o(T";
      b[18] = "\u0013qLsQ\u0010M*N\u001f\u0006\u0002P\u001f@{\u0014\u0002,xBn\u0019\u001d\\}Q{\fo";
      b[19] = "e\u0016f\r?>1V\"QD\";7$\u0012%83lb\u0001-=l\nb\b$7\\";
      b[20] = "6^c-@Ic\u001d(o|Ґ\r_3}\u001f\u0007k_:t\u00157";
      b[21] = "\u0003j aK/Vv9u;<^h*m`<D\u0014l|\u0002a\u0004e v\u000158";
      b[22] = "vL<\u0004wP4\u0007'\n\u0010<\u00178\u0011[\u0010\\1\u000f\"\t{\u001d!\u0017+";
      b[23] = "\f\u0015o\nM\u0019H\u00077\u0013w\u00052Cc\u0019\u0014\u0019TCj\u0010\u001e)\b\u0010c\u0013GO\b\u0019j\u0019w";
      b[24] = "1M\u001co\b!u\u001aC8t~c\u0003ZWMs\u007f\u0003T'H`j\u0016&";
      b[25] = "QjFR)7\u0004v_FY1\u0017h6\u001628\u001afF\u0013!-\u000f\u0014\u000fD(9\u0018d\nW=,j-]^);\u001a(NK<I";
      b[26] = "UM+LF\u0003\u0001\ro\u0010=\n\u0014OxOQcV^|J\r\u0005VWu@=Z\u0016\tpR]\u000eVM,)";
      b[27] = "bn\u0007S'Y5i\u001d\u0013VRRa\fNiC9:\r\u001dk;b \u0011\u001d.P9!B\u001fV";
      b[28] = "\u001d\u00105\u0017_HJ\u0017/W.@PN+\n.\u0010DF,VH\u0010MO&f";
      b[29] = "-X\u001axl\u00185\u001e\\d\\\u001b)<\u0018a=\u001a(g^r5\u001fw\u0001^{<\u0015G\f[a1\u00168\\\u0000t<|";
      b[30] = "9^\u007fV\u0016Kg\u0005}:AYz-wK.\rm\u001fjH^\b~\n\u007f:";
      b[31] = "\tydqN\u007f]61-+.8|h~H2^|awB\u0002\u0002/ht\u001bd\u0002&a~+";
      b[32] = "hv\u0014u7\u0016,!K\"KO>3h ;SW!D*2T-8Qvz/";
      b[33] = "OY9RHs\u0003S:\u0006tc\u000fTz\u000b\be\t9?\\N:\u000f\u0000{\u000b\u0011ms";
      b[34] = "0v57)x)w#|Gw?~6**\u001ac|8%w|cu1/G'#l5$,f3t<F}s0va }z9|Q";
      b[35] = "!\u0003D(\\*v\u0004^h-ɽ\u0011\u0007@)P8oR\\0D";
      b[36] = ",z\fl'Zx:H0\\[nMWq K\u0015iXn%AopM2m:";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4]);
            b[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field b(Class var0, String var1, Class var2) {
      Field var3 = a(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = b(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = c[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               b[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     b[var4] = var13;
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
               var12 = b(138151662917530L, 0L);
            }
         }
      }
   }

   private static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method b(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = a(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = b(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = c[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = b(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = a(var23, var10, var15, var13, var14);
            if (var26 != null) {
               b[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(138151662917530L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = b(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     b[var4] = var19;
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
               var23 = b(138151662917530L, 0L);
            }
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'w' && var8 != 209 && var8 != 'g' && var8 != 242) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 201) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 228) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'w') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 209) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'g') {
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

   private static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/utils/WebUtils$FormBuilder" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
