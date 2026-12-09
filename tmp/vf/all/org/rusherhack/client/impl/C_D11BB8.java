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
import net.minecraft.class_2248;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.api.utils.registry.BlockRegistry;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.exceptions.ArgumentException;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.local.LocalAccess;

public final class C_D11BB8 implements IArg<BlockReference> {
   private static final long a = C_D10D50.a(-2485530229631046123L, 496221401667191535L, MethodHandles.lookup().lookupClass()).a(44303599403722L);
   private static final String c;
   private static final Object[] d = new Object[30];
   private static final String[] e = new String[30];

   @Override
   public List<String> getSuggestions(CommandProcessingSink param1, CommandData$ArgumentData param2, String param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_D11BB8.a J
      // 003: ldc2_w 110824144968380
      // 006: lxor
      // 007: lstore 4
      // 009: aload 0
      // 00a: aload 2
      // 00b: astore 0
      // 00c: astore 2
      // 00d: ldc2_w -4754404767343911
      // 010: lload 4
      // 012: pop2
      // 013: pop2
      // 014: invokestatic org/rusherhack/client/impl/C_4E6970.Ĭ ()Z
      // 017: new java/util/ArrayList
      // 01a: dup
      // 01b: invokespecial java/util/ArrayList.<init> ()V
      // 01e: astore 1
      // 01f: istore 6
      // 021: ldc2_w -4979354168114722
      // 024: lload 4
      // 026: pop2
      // 027: pop2
      // 028: getstatic org/rusherhack/client/api/utils/registry/BlockRegistry.WILD_CARDS Ljava/util/HashMap;
      // 02b: ldc2_w -4918049195669792
      // 02e: lload 4
      // 030: pop2
      // 031: pop2
      // 032: invokevirtual java/util/HashMap.keySet ()Ljava/util/Set;
      // 035: ldc2_w -4802838012664665
      // 038: lload 4
      // 03a: pop2
      // 03b: pop2
      // 03c: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 041: astore 0
      // 042: aload 0
      // 043: ldc2_w -5004063205018735
      // 046: lload 4
      // 048: pop2
      // 049: pop2
      // 04a: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 04f: ifeq 0f5
      // 052: aload 0
      // 053: ldc2_w -5472869927101716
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
      // 06c: bipush 5
      // 06d: bipush 3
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
      // 087: ldc2_w -5271492083692006
      // 08a: lload 4
      // 08c: pop2
      // 08d: pop2
      // 08e: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 091: aload 3
      // 092: ldc2_w -5271492083692006
      // 095: lload 4
      // 097: pop2
      // 098: pop2
      // 099: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 09c: ldc2_w -5178863892515262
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
      // 0b9: ldc2_w -5335266230730442
      // 0bc: lload 4
      // 0be: pop2
      // 0bf: pop2
      // 0c0: checkcast net/minecraft/class_151
      // 0c3: invokestatic org/rusherhack/client/impl/C_D11BB8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c6: athrow
      // 0c7: aload 1
      // 0c8: aload 11
      // 0ca: ldc2_w -5618886498586495
      // 0cd: lload 4
      // 0cf: pop2
      // 0d0: pop2
      // 0d1: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0d6: pop
      // 0d7: iload 6
      // 0d9: ifeq 042
      // 0dc: goto 0ed
      // 0df: ldc2_w -5335266230730442
      // 0e2: lload 4
      // 0e4: pop2
      // 0e5: pop2
      // 0e6: checkcast net/minecraft/class_151
      // 0e9: invokestatic org/rusherhack/client/impl/C_D11BB8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ec: athrow
      // 0ed: iinc 10 1
      // 0f0: iload 10
      // 0f2: goto 07a
      // 0f5: ldc2_w -5401323956053239
      // 0f8: lload 4
      // 0fa: pop2
      // 0fb: pop2
      // 0fc: getstatic org/rusherhack/client/api/utils/registry/BlockRegistry.BLOCKS Ljava/util/Map;
      // 0ff: ldc2_w -5084115988707960
      // 102: lload 4
      // 104: pop2
      // 105: pop2
      // 106: invokeinterface java/util/Map.keySet ()Ljava/util/Set; 1
      // 10b: ldc2_w -4802838012664665
      // 10e: lload 4
      // 110: pop2
      // 111: pop2
      // 112: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 117: astore 0
      // 118: aload 0
      // 119: ldc2_w -5004063205018735
      // 11c: lload 4
      // 11e: pop2
      // 11f: pop2
      // 120: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 125: ifeq 181
      // 128: aload 0
      // 129: ldc2_w -5472869927101716
      // 12c: lload 4
      // 12e: pop2
      // 12f: pop2
      // 130: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 135: checkcast java/lang/String
      // 138: dup
      // 139: astore 7
      // 13b: aload 3
      // 13c: ldc2_w -5271492083692006
      // 13f: lload 4
      // 141: pop2
      // 142: pop2
      // 143: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 146: ldc2_w -5178863892515262
      // 149: lload 4
      // 14b: pop2
      // 14c: pop2
      // 14d: checkcast java/lang/CharSequence
      // 150: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 153: iload 6
      // 155: ifne 17b
      // 158: ifeq 118
      // 15b: goto 16c
      // 15e: ldc2_w -5335266230730442
      // 161: lload 4
      // 163: pop2
      // 164: pop2
      // 165: checkcast net/minecraft/class_151
      // 168: invokestatic org/rusherhack/client/impl/C_D11BB8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 16b: athrow
      // 16c: aload 1
      // 16d: aload 7
      // 16f: ldc2_w -5618886498586495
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

   public BlockReference ү(CommandProcessingSink var1, String var2) {
      long var3 = a ^ 37871264536851L;
      String var6 = var2;
      long var10001 = -269329579157022305L;
      class_2248[] var7;
      class_2248[] var10000 = var7 = BlockRegistry.getBlocks(var2);

      try {
         if (var10000.length == 0) {
            throw new ArgumentException(c + var6);
         }
      } catch (class_151 var5) {
         var10001 = -269568226495102311L;
         throw a(var5);
      }

      return new BlockReference(var7, var2);
   }

   static {
      b();
      long var0 = a ^ 54795217231072L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("\u000bY\f\u0007-Ó\f¹\u009b\u007fÂ£\u0010ù£ç".getBytes("ISO-8859-1"));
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
               case 0 -> 45;
               case 1 -> 9;
               case 2 -> 18;
               case 3 -> 49;
               case 4 -> 22;
               case 5 -> 31;
               case 6 -> 10;
               case 7 -> 40;
               case 8 -> 15;
               case 9 -> 46;
               case 10 -> 6;
               case 11 -> 52;
               case 12 -> 43;
               case 13 -> 1;
               case 14 -> 33;
               case 15 -> 34;
               case 16 -> 57;
               case 17 -> 48;
               case 18 -> 63;
               case 19 -> 5;
               case 20 -> 42;
               case 21 -> 14;
               case 22 -> 47;
               case 23 -> 16;
               case 24 -> 26;
               case 25 -> 59;
               case 26 -> 39;
               case 27 -> 7;
               case 28 -> 30;
               case 29 -> 4;
               case 30 -> 44;
               case 31 -> 58;
               case 32 -> 60;
               case 33 -> 28;
               case 34 -> 2;
               case 35 -> 55;
               case 36 -> 19;
               case 37 -> 24;
               case 38 -> 21;
               case 39 -> 56;
               case 40 -> 53;
               case 41 -> 12;
               case 42 -> 0;
               case 43 -> 13;
               case 44 -> 23;
               case 45 -> 27;
               case 46 -> 32;
               case 47 -> 36;
               case 48 -> 61;
               case 49 -> 8;
               case 50 -> 17;
               case 51 -> 37;
               case 52 -> 41;
               case 53 -> 62;
               case 54 -> 11;
               case 55 -> 51;
               case 56 -> 38;
               case 57 -> 3;
               case 58 -> 20;
               case 59 -> 35;
               case 60 -> 29;
               case 61 -> 25;
               case 62 -> 54;
               default -> 50;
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
      d[0] = "\u0001\b*_+\u001d\u001d\u0012(\u00031\t\r\u0011c\u00125\u0001\u000b\u00149_0\u0005\u001e\u0016că";
      d[1] = "\u0015E?W\u0007\u000e\t_=\u000b\u001d\u001a\u0019\\v\u001a\u001a\t\u001f\u0019;\u0016\u0018\u0016\u001bY<W\u0005\t\u0015T=\n\u0006\u0012\u0014Pv:\u001a\u0016\u0017V6\u001d%\t\u0015T=\n\u0006\u0012\u0014P\u000b\u0010\u001b\u0010";
      d[2] = "\u0000Yphl\u0001\u000bVa'\u0011\u0019\u0018Qhn";
      d[3] = "gX2Q\ny{B0\r\u0010mkA{\u001c\u0014emD!Q\u0019|a\u00043\u001a\u0019x}X0Q\u001bceG4\u0011\u001c\"iX2Q:`gI>-\u001djmX0\u0011\u001bi";
      d[4] = "hZ-\u0004YpvR7K;lqO";
      d[5] = "\u0010\u0012\u0006\u0001_+\u001b\u001d\u0017N>%\u0010\u0016\u0013\u0014";
      d[6] = boolean.class;
      e[6] = "java/lang/Boolean";
      d[7] = "b3T\u000e\tx~)VR\u0013ln*\u001dC\u0017dh/G\u000e\u001a}doFT\u0012a~oAE\u001cd~5AYUOa.PK)hj(@T\tt";
      d[8] = "\u0018\r\u0014`\u0012\u0004\u0006\u0005\u000e/q\u0010\u0002";
      d[9] = "(\u0015x0\u001e36\u001db\u007fy2'\u0006o%_4";
      d[10] = "0!\f5$Z0!\u001bi(U*j\u001bw(@-\u001bI.x";
      d[11] = "\u0003u~|\f \u001d}d3q0\u001d";
      d[12] = "DH#iM:OG2& >O[\u0006m\u0012#KG6m";
      d[13] = "\u0006\u000bB}L\f\u0018\u0003X2*\u0018\u001f\u0002y}\u0012";
      d[14] = "URWtJ\u000bIHU(P\u001fYK\u001e9T\u0017_NDtQ\u0013JL\u001eӾ";
      d[15] = "Dh8\u0019\u001f\u001crM8\u0019\b@~B\"R\b^~W%#Y\u0000+\u001cm";
      d[16] = "qM\rBxJ6B\u001bC\u0012@!_,JuD/Xf\u0017uT)D\u001a@*\u0012!#\u000fI*Q6]\u001aSw\u0012L";
      d[17] = "+9\u0014T\u0000@~yF\u0006kO|ky\u0002\rK kA\u0006\u0000O!\u0007E\t\u0016Op\u007f\u0017B\u0002K\u0010";
      d[18] = "WOI9vA\u0010@_8\u001cn.fi\u0016G$T\u001e\u001c;\u007fUZ\\G/";
      d[19] = "5#\u001d/Q=7$\u0013\u007f,0f*\u0003N\u00170fj\u0013v\u0013=bk\u007f";
      d[20] = "\u007fjWy2\u0018(5\u0011qU\u0018!IKc8\u001e\rdWqU]!vI{)\n~0A\u001c";
      d[21] = "o6g%sQ8'wT#+n=034K)?j=J\u00143ai**S1;gT";
      d[22] = "\u0019\u0015pqWQ\u0017W+e4CJ[\u0015rH \u0017\u0014)u]QJ\u001a4n4";
      d[23] = "rbmU\u0015e%=+]rr,cjY\u0013\u007f0\u0005&V\u001bxp:m\u000fIhK9&M\u001by3kmY\u001f\u0019";
      d[24] = "J11#\u000fJ\r>'\"ep6\u001b\u0016\u0018.f-\u0013\u0001OTJ\u001b.f1\tOJ/";
      d[25] = "Y\u0012\u00148\u007f\b[\u0015\u001ah\u0002\u0003\u000e\u001004r\u001fgWF$k\u0003\u001f\u0005\r0oc";
      d[26] = "XJ\\P\u001bj\u0005DAKrz\u0014\u0019AS\u000e|\u0012t\u0005C\u0010z\u0015\u001f\u0007D\u001e*h";
      d[27] = "KT\u00007j\u0002\u0016QQ6V\u001f\u0017@7+*|J\u000f\u000b,?\r\u0017\u0001\u00167V";
      d[28] = "A=;,H[\u0016,+]Ӗ!\u0001jb0\u001aL\u0014$)]HF\u000415!\u001f\u0019B9RgMEOo\"cKF\u001cT";
      d[29] = "vA\u001d#2\u0015%\u0003\u0010+Nā\u001fDL''Eg\u0016\u00073#%";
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
               var12 = f(370680696835569L, 0L);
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
               var23 = f(370680696835569L, 0L);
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
               var23 = f(370680696835569L, 0L);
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
         if (var8 != 200 && var8 != 234 && var8 != 181 && var8 != 'f') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'o') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'K') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 200) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 234) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 181) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_D11BB8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
