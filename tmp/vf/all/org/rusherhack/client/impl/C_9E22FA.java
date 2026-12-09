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
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import org.rusherhack.client.api.feature.hud.ShortListHudElement;
import org.rusherhack.local.LocalAccess;

public final class C_9E22FA extends ShortListHudElement {
   private static final long e = C_D10D50.a(5014382123364640738L, -607632419193836070L, MethodHandles.lookup().lookupClass()).a(6805832164140L);
   private static final String[] g;
   private static final String[] o;
   private static final Map p = new HashMap(13);
   private static final Object[] q = new Object[40];
   private static final String[] u = new String[40];

   public C_9E22FA() {
      long var1 = e ^ 68047947635956L;
      short var10001 = 2498;
      long var10002 = 6909623753284783763L ^ var1;
      super("FastBreakQueue");
   }

   @Override
   public class_2561[] getComponents() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_9E22FA.e J
      // 003: ldc2_w 123435234823502
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 4
      // 00b: ldc2_w -6804051430515727006
      // 00e: lload 1
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/Enum_1306B5.λ ()Z
      // 014: ldc2_w -6801458734907224398
      // 017: lload 1
      // 018: pop2
      // 019: pop2
      // 01a: invokestatic org/rusherhack/client/api/RusherHackAPI.getModuleManager ()Lorg/rusherhack/core/feature/IFeatureManager;
      // 01d: sipush 1176
      // 020: ldc2_w 7740542268981908082
      // 023: lload 1
      // 024: lxor
      // 025: pop2
      // 026: pop
      // 027: ldc "g,R9c?D,J"
      // 029: ldc2_w -6801531087245585124
      // 02c: lload 1
      // 02d: pop2
      // 02e: pop2
      // 02f: checkcast java/lang/String
      // 032: ldc2_w -6800745842540843524
      // 035: lload 1
      // 036: pop2
      // 037: pop2
      // 038: checkcast java/lang/String
      // 03b: invokeinterface org/rusherhack/core/feature/IFeatureManager.getFeature (Ljava/lang/String;)Ljava/util/Optional; 2
      // 040: ldc2_w -6803916429682801609
      // 043: lload 1
      // 044: pop2
      // 045: pop2
      // 046: invokevirtual java/util/Optional.get ()Ljava/lang/Object;
      // 049: checkcast org/rusherhack/client/api/feature/module/IModule
      // 04c: astore 0
      // 04d: istore 3
      // 04e: ldc2_w -6804365118499611507
      // 051: lload 1
      // 052: pop2
      // 053: pop2
      // 054: invokestatic org/rusherhack/client/api/RusherHackAPI.getFieldRegistry ()Lorg/rusherhack/client/api/system/IFieldRegistry;
      // 057: aload 0
      // 058: sipush 18952
      // 05b: ldc2_w 8630123438530059488
      // 05e: lload 1
      // 05f: lxor
      // 060: pop2
      // 061: pop
      // 062: ldc "packetMineQueue"
      // 064: ldc2_w -6801092736150807823
      // 067: lload 1
      // 068: pop2
      // 069: pop2
      // 06a: checkcast java/lang/String
      // 06d: invokestatic org/rusherhack/client/api/ui/window/context/ContextAction.$ (Ljava/lang/String;)Ljava/lang/String;
      // 070: ldc2_w -6801367956297937190
      // 073: lload 1
      // 074: pop2
      // 075: pop2
      // 076: checkcast java/lang/String
      // 079: invokeinterface org/rusherhack/client/api/system/IFieldRegistry.accessField (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object; 3
      // 07e: checkcast java/util/LinkedList
      // 081: dup
      // 082: astore 0
      // 083: ifnonnull 0a0
      // 086: bipush 5
      // 087: bipush 3
      // 088: ishr
      // 089: bipush 1
      // 08a: dup
      // 08b: pop2
      // 08c: anewarray 106
      // 08f: bipush 1
      // 090: dup
      // 091: pop2
      // 092: areturn
      // 093: ldc2_w -6801247691184130884
      // 096: lload 1
      // 097: pop2
      // 098: pop2
      // 099: checkcast net/minecraft/class_151
      // 09c: invokestatic org/rusherhack/client/impl/C_9E22FA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 09f: athrow
      // 0a0: new java/util/ArrayList
      // 0a3: dup
      // 0a4: invokespecial java/util/ArrayList.<init> ()V
      // 0a7: astore 5
      // 0a9: aload 0
      // 0aa: ldc2_w -6803854178379381112
      // 0ad: lload 1
      // 0ae: pop2
      // 0af: pop2
      // 0b0: invokevirtual java/util/AbstractSequentialList.iterator ()Ljava/util/Iterator;
      // 0b3: dup
      // 0b4: astore 0
      // 0b5: ldc2_w -6804236843664187754
      // 0b8: lload 1
      // 0b9: pop2
      // 0ba: pop2
      // 0bb: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0c0: ifeq 0fd
      // 0c3: aload 0
      // 0c4: ldc2_w -6801002350135792909
      // 0c7: lload 1
      // 0c8: pop2
      // 0c9: pop2
      // 0ca: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0cf: checkcast net/minecraft/class_2338
      // 0d2: astore 6
      // 0d4: aload 0
      // 0d5: aload 5
      // 0d7: aload 6
      // 0d9: ldc2_w -6804231573165946857
      // 0dc: lload 1
      // 0dd: pop2
      // 0de: pop2
      // 0df: invokevirtual net/minecraft/class_2382.method_23854 ()Ljava/lang/String;
      // 0e2: ldc2_w -6804012001481089513
      // 0e5: lload 1
      // 0e6: pop2
      // 0e7: pop2
      // 0e8: checkcast java/lang/String
      // 0eb: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 0ee: ldc2_w -6801190117000654548
      // 0f1: lload 1
      // 0f2: pop2
      // 0f3: pop2
      // 0f4: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0f9: pop
      // 0fa: goto 0b5
      // 0fd: aload 5
      // 0ff: bipush 2
      // 100: bipush 5
      // 101: iand
      // 102: bipush 1
      // 103: dup
      // 104: pop2
      // 105: anewarray 106
      // 108: bipush 1
      // 109: dup
      // 10a: pop2
      // 10b: ldc2_w -6804115491487146554
      // 10e: lload 1
      // 10f: invokedynamic Ö (Ljava/lang/Object;Ljava/lang/Object;JJ)[Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_9E22FA.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: checkcast [Lnet/minecraft/class_2561;
      // 117: ldc2_w -6800791097931932488
      // 11a: lload 1
      // 11b: pop2
      // 11c: pop2
      // 11d: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // 120: ifeq 152
      // 123: iload 3
      // 124: ifeq 148
      // 127: goto 137
      // 12a: ldc2_w -6801247691184130884
      // 12d: lload 1
      // 12e: pop2
      // 12f: pop2
      // 130: checkcast net/minecraft/class_151
      // 133: invokestatic org/rusherhack/client/impl/C_9E22FA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 136: athrow
      // 137: bipush 0
      // 138: goto 149
      // 13b: ldc2_w -6801247691184130884
      // 13e: lload 1
      // 13f: pop2
      // 140: pop2
      // 141: checkcast net/minecraft/class_151
      // 144: invokestatic org/rusherhack/client/impl/C_9E22FA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 147: athrow
      // 148: bipush 1
      // 149: ldc2_w -6801293428409855426
      // 14c: lload 1
      // 14d: pop2
      // 14e: pop2
      // 14f: invokestatic org/rusherhack/client/impl/Enum_1306B5.Ŋ (Z)V
      // 152: areturn
   }

   static {
      l();
      long var0 = e ^ 6201860819303L;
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
      String var6 = "LF\u00974¿\u0014¾ÎUÓ5ÌÃ^´4£\u0090Æ\u0090Ã\u00008Â üë.¬\u0094\u0084iy\u0083\u009btÖcTøÑAüè\u0084_Âã¹ô1\"³\u0003÷RÒ fä_æZ|TP¯]/\u000e÷\u0083\\\u0080=«¢VúI\u008e·ËúKN$)ï1";
      int var8 = "LF\u00974¿\u0014¾ÎUÓ5ÌÃ^´4£\u0090Æ\u0090Ã\u00008Â üë.¬\u0094\u0084iy\u0083\u009btÖcTøÑAüè\u0084_Âã¹ô1\"³\u0003÷RÒ fä_æZ|TP¯]/\u000e÷\u0083\\\u0080=«¢VúI\u008e·ËúKN$)ï1"
         .length();
      char var5 = 24;
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = e(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            g = var9;
            o = new String[3];
            return;
         }

         var5 = var6.charAt(var4);
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static String e(byte[] var0) {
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

   private static String c(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 14193;
      if (o[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])p.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               p.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_9E22FA", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = g[var5].getBytes("ISO-8859-1");
         o[var5] = e(((Cipher)var4[0]).doFinal(var9));
      }

      return o[var5];
   }

   private static Object c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = c(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_9E22FA" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int S(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (u[var4] != null) {
         return var4;
      } else {
         Object var5 = q[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 26;
               case 1 -> 39;
               case 2 -> 62;
               case 3 -> 50;
               case 4 -> 16;
               case 5 -> 28;
               case 6 -> 33;
               case 7 -> 14;
               case 8 -> 21;
               case 9 -> 3;
               case 10 -> 63;
               case 11 -> 34;
               case 12 -> 25;
               case 13 -> 38;
               case 14 -> 30;
               case 15 -> 49;
               case 16 -> 45;
               case 17 -> 31;
               case 18 -> 55;
               case 19 -> 42;
               case 20 -> 53;
               case 21 -> 32;
               case 22 -> 5;
               case 23 -> 58;
               case 24 -> 52;
               case 25 -> 1;
               case 26 -> 17;
               case 27 -> 56;
               case 28 -> 36;
               case 29 -> 59;
               case 30 -> 57;
               case 31 -> 40;
               case 32 -> 24;
               case 33 -> 22;
               case 34 -> 51;
               case 35 -> 29;
               case 36 -> 47;
               case 37 -> 13;
               case 38 -> 8;
               case 39 -> 27;
               case 40 -> 11;
               case 41 -> 35;
               case 42 -> 4;
               case 43 -> 15;
               case 44 -> 43;
               case 45 -> 46;
               case 46 -> 54;
               case 47 -> 9;
               case 48 -> 19;
               case 49 -> 60;
               case 50 -> 6;
               case 51 -> 41;
               case 52 -> 48;
               case 53 -> 44;
               case 54 -> 10;
               case 55 -> 61;
               case 56 -> 37;
               case 57 -> 18;
               case 58 -> 23;
               case 59 -> 0;
               case 60 -> 7;
               case 61 -> 2;
               case 62 -> 20;
               default -> 12;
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

            u[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void l() {
      q[0] = "<\u001f?&\u001e\u0014 \u0005=z\u0004\u00000\u0006vk\u0003\u00136C+m\u0018\u0015:\u0003?&?\u0004'\u00191f\u000b";
      q[1] = boolean.class;
      u[1] = "java/lang/Boolean";
      q[2] = "R\nJcsnN\u0010H?iz^\u0013\u0003.niXVK(`oH\nHcH]X\u0019Y8s~p\u0019C,f~O";
      q[3] = "S\u0004n\u001fIKX\u000b\u007fP4SK\fv\u0019";
      q[4] = "\u0003\u0002\u001d#yW\u001d\n\u0007l\u0018R\u001d\n\u0004,6N";
      q[5] = "\u007f\bu6\f@c\u0012wj\u0016Ts\u0011<{\u0012\\u\u0014f6\u0017X`\u0016<Ź";
      q[6] = "f\u0019-\u001cJxf\u0019:@Fw|R:^Fb{#h\u0007\u0016";
      q[7] = "*<+h*S441'HO3)";
      q[8] = "G\\l$4MLS}kUCGXy1";
      q[9] = "\u001cjS#uR\u0000pQ\u007foF\u0010s\u001ankN\u0016v@#fW\u001a6Ad)P\u001avPbp\t\u0010wZyb_\u00076wbiS\u0016`@LdS\u001awZ";
      q[10] = ".-{9mA0%av\n@!>l,,F";
      q[11] = "7[K^k\u0000+AI\u0002q\u0014;B\u0002\u0013v\u0007=\u0007O\u001ft\u00189GH^Z\u001a5DM\u001e} ,@@\u0003";
      q[12] = "W`\"rLJKz .V^[yk?RV]|1r_OQ<\u0017)MW]`\r=]TyB\f";
      q[13] = "\u000bdy#)J\u0017~{\u007f3^\u0007}0n7V\u0001xj#:O\r8mt(K\u0001{0D\u001dV\u0001zz_>X\rej\u007f\"";
      q[14] = ";[\u0002FN\u0001'A\u0000\u001aT\u00157BK\u000bP\u001d1G\u0011FU\u0019$EKԯ";
      q[15] = void.class;
      u[15] = "java/lang/Void";
      q[16] = "_f\\\u0004\u001f._fKX\u0013!E-KF\u00134B\\\u001a\u001fDv";
      q[17] = "Gw>C\f\u0000Gw)\u001f\u0000\u000f]<)\u0001\u0000\u001aZM\u007f_TY";
      q[18] = "\r?[ `#\u00137Ao\u0002?\t5H%\u0002?\u0014*";
      q[19] = "a;\u000f\u0017\u0001\u001fa;\u0018K\r\u0010{p\u0018U\r\u0005|\u0001I\n_N";
      q[20] = "kNw%l\u001f\u001en|*}P\u007f`w!y\n\u000b";
      q[21] = "\t50,cK|\u0015;#r\u0004\u001d\u001b0(v^i";
      q[22] = "y\u0000\nHB(l\u0002\u00078ո\u0012.\u0015C\u0005\t{/A\u0001\u0005y";
      q[23] = "M\u001f\tL?3NJ\u000bU\u000e2\u0019\f(@g!\t\n\u000b-4c\rM\u000b\u0014qdH\u001cf\u0017p1\u001f\u001d\rT6#Hp";
      q[24] = "1W\u0013xyr`HUa\u0014x\n\u0014\u000fq~rzC\u0006~%\u00116L\u0006vwaaE\t-\u0014";
      q[25] = "c/L\u0000\u001da.}\t\u0016$c2.rG\\g`r\u000f\b\u0019w4BK\u0013\\7.+JG\u001e7^";
      q[26] = "L\u0013WzGQ\u001e\u0018\u0004+zBrM\u00068G\u0003K\b\u0001}\u0016nHIA|\u0017W\rN\u0004-z";
      q[27] = "\u001ffdH<nG6m\u0015\u00022M)ar?,Mg-\u000fpi]3\u001d";
      q[28] = "\u0010kQ,#\u001c\u001ev[o@B/*\u0017'}\u0003\u0016o\u0010b,n\u0015.Pc-WP)\u00152@";
      q[29] = "`$*\n]\u001c9y\u007f\u0004,\b=9\u0001\u0011@\u001a4(\u0001\u001fJ\u000e?(>v\u0015\b?$u\u0018\u0016]==D";
      q[30] = "\fbe\u0014(_LogRGSVjxT<t\\lqCG\u0007El+\u001f:H\u0000|\u007f/}\u0004D<x\u00168\u0003\u0001m\u0015\u0012?W\u00031h]zGW\u0001";
      q[31] = "\u007faO\t\u0002fq~D\u0013hŔN&F\tUf''\u0012KU\u0016$'\u001fH\u0018j5%U\u000eh";
      q[32] = "t\"\u000e3d\u000ez=\u0005)\u000eύEe\u000733\u000e,dSq3~";
      q[33] = "G\u001d\u0017B:&HMPH@8@\u0001\rJ,\n\u0011FQ\u0012x]\u0017C\u0014\u0010-dRDQA@6G\u001a\u001dH84AM\u0011-";
      q[34] = "\\\u0017X\f%B\u001fQJ[HF\u000b\u00154Z0DXYI\u0015uT\fi";
      q[35] = "\u00006W_p?\rtS\u0012L`\u0017&PJ0f\u0011K\u0015\u001c5;UqML<fk";
      q[36] = "q?s\u001aE+(b&\u00144?,\"S\u0007Y4-\u0004p\tU+=$lf\u000531er\u0003E>3#\u001d";
      q[37] = "s\u0016Z5`W+FSh^\r%Reb.\u0011L\u0010Jwc\u001d%\u0011\u001e5cm";
      q[38] = "Y\u0005F2\fEQ\u0011O43\u0019X\u0017B4_+\u000fP\u0012n\u000f|\u000fU[n^EJR\u001e?3";
      q[39] = "-Dr|I>`\u00167jp)w`6|\u0019$\u0010D)|Me.Q,kIU}L6;@khI!?p";
   }

   private static Class T(long var0, long var2) {
      Class var5 = null;
      int var4 = S(var0, var2);
      Object var6 = q[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(u[var4]);
            q[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field w(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field x(Class var0, String var1, Class var2) {
      Field var3 = w(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = x(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field U(long var0, long var2) {
      int var4 = S(var0, var2);
      Object var5 = q[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = u[var4];
         int var7 = var6.indexOf(8);
         Class var8 = T(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = T(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = w(var12, var10, var11);
            if (var13 != null) {
               q[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = x(var14[var15], var10, var11);
                  if (var13 != null) {
                     q[var4] = var13;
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
               var12 = T(579438225778259L, 0L);
            }
         }
      }
   }

   private static Method w(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method x(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = w(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = x(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method V(long var0, long var2) {
      int var4 = S(var0, var2);
      Object var5 = q[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = u[var4];
         int var7 = var6.indexOf(8);
         Class var8 = T(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = T(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = w(var23, var10, var15, var13, var14);
            if (var26 != null) {
               q[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = T(579438225778259L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = x(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     q[var4] = var19;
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
               var23 = T(579438225778259L, 0L);
            }
         }
      }
   }

   private static MethodHandle l(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 234 && var8 != 230 && var8 != 'E' && var8 != 'O') {
            var11 = V(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 214) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 181) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = U(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 234) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 230) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'E') {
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

   private static Object l(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = l(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("l".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_9E22FA" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
