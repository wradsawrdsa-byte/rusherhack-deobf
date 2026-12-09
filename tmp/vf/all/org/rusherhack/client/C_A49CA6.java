package org.rusherhack.client;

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
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_151;
import net.minecraft.class_2960;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public class C_A49CA6 implements AutoCloseable {
   public static int Ϋ;
   public class_2960 Ѵ;
   public int ɘ;
   public int ȫ;
   public class_1043 ѕ;
   private static int[] ɔ;
   private static final long b = C_D10D50.a(-3449030424338293107L, -5444460262370219826L, MethodHandles.lookup().lookupClass()).a(142949446975304L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final Object[] l = new Object[32];
   private static final String[] m = new String[32];

   static {
      long var9 = b ^ 61932918444988L;
      a();
      int[] var10000 = new int[3];
      d<"o">(var10000, 8740166406195035594L, var9);
      Cipher var0;
      Cipher var12 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var9 << var1 * 8 >>> 56));
      }

      var12.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[2];
      int var5 = 0;
      String var4 = "~ÎoG3:F\u008a¯Ý\u0011\u0099Ê\u0002ãßN%¶M\u0087\u0086oÑ\u0080Êa¸>\u0006Ã¥0YCÁ=¦\u001a\u0099f\u0096\u0000Ài\u000f\u009cPÄí\u007f¤ÎQp\f$FKË\u0016À\u001f\u0086Dþp\u008el\u0007Ñ!\u0010¼Å\u0012},S÷æ";
      int var6 = "~ÎoG3:F\u008a¯Ý\u0011\u0099Ê\u0002ãßN%¶M\u0087\u0086oÑ\u0080Êa¸>\u0006Ã¥0YCÁ=¦\u001a\u0099f\u0096\u0000Ài\u000f\u009cPÄí\u007f¤ÎQp\f$FKË\u0016À\u001f\u0086Dþp\u008el\u0007Ñ!\u0010¼Å\u0012},S÷æ"
         .length();
      char var3 = ' ';
      int var2 = -1;

      while (true) {
         byte[] var8 = var0.doFinal(var4.substring(++var2, var2 + var3).getBytes("ISO-8859-1"));
         String var16 = a(var8).intern();
         byte var10001 = -1;
         var7[var5++] = var16;
         if ((var2 += var3) >= var6) {
            c = var7;
            d = new String[2];
            int var13 = 3 >> 2;
            boolean var18 = true;
            long var15 = 8739750470178970496L;
            Ϋ = var13;
            return;
         }

         var3 = var4.charAt(var2);
      }
   }

   public class_1043 ԑ() {
      long var1 = b ^ 118567906930417L;
      long var10001 = -8933238493489324047L;
      return this.ѕ;
   }

   public C_A49CA6() {
      long var1 = b ^ 113062301007595L;
      int var10001 = 3 & 4;
      int var10003 = 3 >> 2;
      super();
      long var10008 = 1449261783063302123L;
      this.ѕ = null;
      long var10006 = 1449581974432705390L;
      this.Ѵ = null;
      boolean var10005 = true;
      long var10004 = 1449516519095767740L;
      this.ȫ = var10003;
      boolean var3 = true;
      long var10002 = 1450141566008094149L;
      this.ɘ = var10001;
   }

   public int ӝ() {
      long var1 = b ^ 68423570233448L;
      long var10001 = -964710413585347770L;
      return this.ɘ;
   }

   public class_2960 и() {
      long var1 = b ^ 100359684141617L;
      long var10001 = 6397309062618654644L;
      return this.Ѵ;
   }

   public void ƪ(class_1011 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/C_A49CA6.b J
      // 003: ldc2_w 135768501333948
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -4230986007060666216
      // 00b: lload 2
      // 00c: invokedynamic o (JJ)[I bsm=org/rusherhack/client/C_A49CA6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 5
      // 018: aload 4
      // 01a: ifnull 059
      // 01d: ldc2_w -4230056224595681604
      // 020: lload 2
      // 021: invokedynamic M (Ljava/lang/Object;JJ)Lnet/minecraft/class_1043; bsm=org/rusherhack/client/C_A49CA6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: ifnull 057
      // 029: goto 036
      // 02c: ldc2_w -4230714490459431204
      // 02f: lload 2
      // 030: invokedynamic o (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/C_A49CA6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: athrow
      // 036: aload 5
      // 038: ldc2_w -4230056224595681604
      // 03b: lload 2
      // 03c: invokedynamic M (Ljava/lang/Object;JJ)Lnet/minecraft/class_1043; bsm=org/rusherhack/client/C_A49CA6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: ldc2_w -4230181911223658240
      // 044: lload 2
      // 045: invokedynamic Ü (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/C_A49CA6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: goto 057
      // 04d: ldc2_w -4230714490459431204
      // 050: lload 2
      // 051: invokedynamic o (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/C_A49CA6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: athrow
      // 057: aload 5
      // 059: bipush 3
      // 05a: bipush 2
      // 05b: ishr
      // 05c: aload 5
      // 05e: dup_x1
      // 05f: aload 5
      // 061: aconst_null
      // 062: dup_x1
      // 063: ldc2_w -4230306600170276295
      // 066: lload 2
      // 067: invokedynamic þ (Ljava/lang/Object;Lnet/minecraft/class_2960;JJ)V bsm=org/rusherhack/client/C_A49CA6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: ldc2_w -4230056224595681604
      // 06f: lload 2
      // 070: invokedynamic þ (Ljava/lang/Object;Lnet/minecraft/class_1043;JJ)V bsm=org/rusherhack/client/C_A49CA6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: bipush 1
      // 076: dup
      // 077: pop2
      // 078: dup_x1
      // 079: ldc2_w -4230870451813729134
      // 07c: lload 2
      // 07d: invokedynamic þ (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/C_A49CA6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: ldc2_w -4230381744886299669
      // 085: lload 2
      // 086: invokedynamic þ (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/C_A49CA6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: aload 4
      // 08d: ifnull 0d5
      // 090: aload 1
      // 091: ifnonnull 0ac
      // 094: goto 0a1
      // 097: ldc2_w -4230714490459431204
      // 09a: lload 2
      // 09b: invokedynamic o (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/C_A49CA6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: athrow
      // 0a1: return
      // 0a2: ldc2_w -4230714490459431204
      // 0a5: lload 2
      // 0a6: invokedynamic o (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/C_A49CA6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: athrow
      // 0ac: aload 5
      // 0ae: dup
      // 0af: aload 1
      // 0b0: dup_x1
      // 0b1: ldc2_w -4231126035740192181
      // 0b4: lload 2
      // 0b5: invokedynamic Ü (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/C_A49CA6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: ldc2_w -4230381744886299669
      // 0bd: lload 2
      // 0be: invokedynamic þ (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/C_A49CA6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: ldc2_w -4229536223929459952
      // 0c6: lload 2
      // 0c7: invokedynamic Ü (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/C_A49CA6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: ldc2_w -4230870451813729134
      // 0cf: lload 2
      // 0d0: invokedynamic þ (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/C_A49CA6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: ldc2_w -4230683697319008384
      // 0d8: lload 2
      // 0d9: invokedynamic ¢ (JJ)I bsm=org/rusherhack/client/C_A49CA6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: dup
      // 0df: bipush 3
      // 0e0: bipush 1
      // 0e1: ishr
      // 0e2: dup
      // 0e3: dup
      // 0e4: pop2
      // 0e5: iadd
      // 0e6: ldc2_w -4230683697319008384
      // 0e9: lload 2
      // 0ea: invokedynamic Þ (IJJ)V bsm=org/rusherhack/client/C_A49CA6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: sipush 12021
      // 0f2: ldc2_w 5954237021283018988
      // 0f5: lload 2
      // 0f6: lxor
      // 0f7: pop2
      // 0f8: pop
      // 0f9: ldc_w "rusherhack-dynamic-texture/"
      // 0fc: swap
      // 0fd: invokedynamic makeConcatWithConstants (Ljava/lang/String;I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 102: astore 0
      // 103: sipush 646
      // 106: ldc2_w 166047815760168094
      // 109: lload 2
      // 10a: lxor
      // 10b: pop2
      // 10c: pop
      // 10d: ldc_w "<enc:2375cb0e>"
      // 110: aload 5
      // 112: dup_x1
      // 113: dup_x1
      // 114: new net/minecraft/class_1043
      // 117: aload 5
      // 119: dup
      // 11a: pop2
      // 11b: dup
      // 11c: aload 0
      // 11d: aload 5
      // 11f: dup
      // 120: ldc2_w -4230381744886299669
      // 123: lload 2
      // 124: invokedynamic M (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/C_A49CA6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: swap
      // 12a: ldc2_w -4230870451813729134
      // 12d: lload 2
      // 12e: invokedynamic M (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/C_A49CA6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: bipush 3
      // 134: bipush 5
      // 135: iand
      // 136: dup
      // 137: dup
      // 138: pop2
      // 139: invokespecial net/minecraft/class_1043.<init> (Ljava/lang/String;IIZ)V
      // 13c: ldc2_w -4230056224595681604
      // 13f: lload 2
      // 140: invokedynamic þ (Ljava/lang/Object;Lnet/minecraft/class_1043;JJ)V bsm=org/rusherhack/client/C_A49CA6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: aload 0
      // 146: ldc2_w -4230097676046882216
      // 149: lload 2
      // 14a: invokedynamic o (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2960; bsm=org/rusherhack/client/C_A49CA6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: ldc2_w -4230306600170276295
      // 152: lload 2
      // 153: invokedynamic þ (Ljava/lang/Object;Lnet/minecraft/class_2960;JJ)V bsm=org/rusherhack/client/C_A49CA6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: ldc2_w -4230815575879052815
      // 15b: lload 2
      // 15c: invokedynamic ¢ (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/C_A49CA6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: ldc2_w -4231021289867728125
      // 164: lload 2
      // 165: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_1060; bsm=org/rusherhack/client/C_A49CA6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16a: aload 5
      // 16c: dup_x2
      // 16d: ldc2_w -4230306600170276295
      // 170: lload 2
      // 171: invokedynamic M (Ljava/lang/Object;JJ)Lnet/minecraft/class_2960; bsm=org/rusherhack/client/C_A49CA6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 176: aload 5
      // 178: ldc2_w -4230056224595681604
      // 17b: lload 2
      // 17c: invokedynamic M (Ljava/lang/Object;JJ)Lnet/minecraft/class_1043; bsm=org/rusherhack/client/C_A49CA6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: ldc2_w -4230604617368856096
      // 184: lload 2
      // 185: invokedynamic Ü (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/C_A49CA6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: ldc2_w -4230056224595681604
      // 18d: lload 2
      // 18e: invokedynamic M (Ljava/lang/Object;JJ)Lnet/minecraft/class_1043; bsm=org/rusherhack/client/C_A49CA6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 193: aload 1
      // 194: ldc2_w -4230510485981215309
      // 197: lload 2
      // 198: invokedynamic Ü (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/C_A49CA6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19d: ldc2_w -4230056224595681604
      // 1a0: lload 2
      // 1a1: invokedynamic M (Ljava/lang/Object;JJ)Lnet/minecraft/class_1043; bsm=org/rusherhack/client/C_A49CA6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: ldc2_w -4230475808004792865
      // 1a9: lload 2
      // 1aa: invokedynamic Ü (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/C_A49CA6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af: return
   }

   @Override
   public void close() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/C_A49CA6.b J
      // 03: ldc2_w 61972977951876
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -3571135141002796128
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/C_A49CA6.ȉ ()[I
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnull 57
      // 17: ldc2_w -3570350235167861372
      // 1a: lload 1
      // 1b: pop2
      // 1c: pop2
      // 1d: getfield org/rusherhack/client/C_A49CA6.ѕ Lnet/minecraft/class_1043;
      // 20: ifnull 56
      // 23: goto 33
      // 26: ldc2_w -3571010700055915036
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/client/C_A49CA6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: aload 0
      // 34: ldc2_w -3570350235167861372
      // 37: lload 1
      // 38: pop2
      // 39: pop2
      // 3a: getfield org/rusherhack/client/C_A49CA6.ѕ Lnet/minecraft/class_1043;
      // 3d: ldc2_w -3570478395833314760
      // 40: lload 1
      // 41: pop2
      // 42: pop2
      // 43: invokevirtual net/minecraft/class_1043.close ()V
      // 46: goto 56
      // 49: ldc2_w -3571010700055915036
      // 4c: lload 1
      // 4d: pop2
      // 4e: pop2
      // 4f: checkcast net/minecraft/class_151
      // 52: invokestatic org/rusherhack/client/C_A49CA6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 55: athrow
      // 56: aload 0
      // 57: dup
      // 58: bipush 3
      // 59: bipush 4
      // 5a: iand
      // 5b: bipush 1
      // 5c: dup
      // 5d: pop2
      // 5e: dup_x1
      // 5f: ldc2_w -3571162522269567062
      // 62: lload 1
      // 63: pop2
      // 64: pop2
      // 65: putfield org/rusherhack/client/C_A49CA6.ɘ I
      // 68: ldc2_w -3570535294054938413
      // 6b: lload 1
      // 6c: pop2
      // 6d: pop2
      // 6e: putfield org/rusherhack/client/C_A49CA6.ȫ I
      // 71: return
   }

   public int Ԁ() {
      long var1 = b ^ 129598057488670L;
      long var10001 = -3753569342027707063L;
      return this.ȫ;
   }

   public static void ҟ(int[] var0) {
      ɔ = var0;
   }

   public static int[] ȉ() {
      return ɔ;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 854;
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
            throw new RuntimeException("org/rusherhack/client/C_A49CA6", var10);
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
         throw new RuntimeException("org/rusherhack/client/C_A49CA6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (m[var4] != null) {
         return var4;
      } else {
         Object var5 = l[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 5;
               case 1 -> 8;
               case 2 -> 57;
               case 3 -> 6;
               case 4 -> 59;
               case 5 -> 24;
               case 6 -> 63;
               case 7 -> 37;
               case 8 -> 17;
               case 9 -> 31;
               case 10 -> 55;
               case 11 -> 38;
               case 12 -> 23;
               case 13 -> 36;
               case 14 -> 54;
               case 15 -> 26;
               case 16 -> 14;
               case 17 -> 41;
               case 18 -> 62;
               case 19 -> 9;
               case 20 -> 42;
               case 21 -> 47;
               case 22 -> 32;
               case 23 -> 60;
               case 24 -> 34;
               case 25 -> 49;
               case 26 -> 28;
               case 27 -> 61;
               case 28 -> 22;
               case 29 -> 48;
               case 30 -> 46;
               case 31 -> 52;
               case 32 -> 45;
               case 33 -> 29;
               case 34 -> 58;
               case 35 -> 19;
               case 36 -> 39;
               case 37 -> 35;
               case 38 -> 15;
               case 39 -> 43;
               case 40 -> 30;
               case 41 -> 53;
               case 42 -> 12;
               case 43 -> 3;
               case 44 -> 20;
               case 45 -> 18;
               case 46 -> 10;
               case 47 -> 56;
               case 48 -> 51;
               case 49 -> 2;
               case 50 -> 1;
               case 51 -> 16;
               case 52 -> 11;
               case 53 -> 21;
               case 54 -> 50;
               case 55 -> 0;
               case 56 -> 27;
               case 57 -> 4;
               case 58 -> 44;
               case 59 -> 40;
               case 60 -> 13;
               case 61 -> 7;
               case 62 -> 33;
               default -> 25;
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

            m[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      l[0] = "\u0007W@\u0003\u001b5\u0007WW_\u0017:\u001d\u001cWA\u0017/\u001am\u0005\u001dGm";
      l[1] = int.class;
      m[1] = "java/lang/Integer";
      l[2] = ")/7\u001e\u0006{)/ B\nt3d \\\na4\u0015r\u0000_!";
      l[3] = void.class;
      m[3] = "java/lang/Void";
      l[4] = "\u001eT\u0018\u0013\u00109\u0002N\u001aO\n-\u0012MQ^\u000e%\u0014H\u000b\u0013ɹ";
      l[5] = "02\u0011e\u0003w02\u00069\u000fx*y\u0006'\u000fm-\bWrX.";
      l[6] = "|oZo'1w`K Z)dgBi";
      l[7] = "aUA9;\u001daUVe7\u0012{\u001eV{7\u0007|o\u0006&f";
      l[8] = "0~\fT6\u001c0~\u001b\b:\u0013*5\u001b\u0016:\u0006-DIJmE";
      l[9] = "P\u0012";
      l[10] = "*\b\u0016$1\u000f*\b\u0001x=\u00000C\u0001f=\u001572S?m";
      l[11] = "\u001cM\u0001q_O\u0000W\u0003-E[\u0010TH<AS\u0016Q\u0012qLJ\u001a\u0011!3BX\u0012S\u0015";
      l[12] = "Pr\\~+TPrK\"'[J9K<'NMH\u0019`r\t";
      l[13] = "KC";
      l[14] = "I\u0006Q\u0018*AB\t@WKOI\u0002D\r";
      l[15] = "\u0012%PLsTX$\buyS_8P\u0019K\u0002\u0018b\fu%\u000eH2IN'R\u0013;7";
      l[16] = "T\u001a\n\u0003\u001a'\u0007N\u0003@~;\u0000\t\rU\u0012\tQHW\u000e~d\u000eL\u001dLC&\u000b\u0005\r2";
      l[17] = "Jb\"=\u0007\u0016\u00196+~c\n\u001eq%k\u000f8O0\u007f2c^\u000ej|c\t\u0014\u000f2E6\u0000V\u0003sxt\u0005\u001f\u0013\r";
      l[18] = "j.\u0018\u0011\u0017\u001cl`\u000e\u000bzПPk\u0014\u0003C\u001b*;D\u0013\b";
      l[19] = "yJ\u0014(\u0000\n\u007f\u0004\u00022mɖC\rI=\u0007\u000bx\u000f\u0015f\u000e";
      l[20] = "='x\t\u0015~nsqJql`/dUq=gqoFL\u007fb8\u007f8";
      l[21] = "A2>7.1G|(-Cә{}k,><\u0005qc;)NA/j9=s\u0003*#)C";
      l[22] = "h!i}q8no\u007fg\u001cКRfkd-#+5?mn";
      l[23] = "H\u0012\u000fZB\u0018\u0018B\u001f\u0011:\u0007\u001e\u000f\u0003\u0004V5MK]^\u0007bO\u0010\u0006ZG\f\u000fK\u0000Y:^\u0010\u0016Z\u001eT\u001eK\u0010Yc\u0001\u0003\u001fJ\u001b\u0019QS\u000f\u0001c";
      l[24] = "&\tFP#\u0004&_\fYCQvI\\[/c\"\b\u0007\u0005C\tiX\\Y(\f'\u000b_<";
      l[25] = "7\u000e$\u0012G\u0015}\u000f|+M\u0012z\u0013$G\u007fC=K|+\u0011Om\u0019=\u0010\u0013\u00136\u0010C";
      l[26] = "DO\u0011I\u0002'B\u0001\u0007SoȈ~\bL\\\u0005&E\n\u0010\u0007\f";
      l[27] = "\\S\r&MTZ\u001d\u001b< Ȫf\u001cX=]Y\u0018\u0010P*J+";
      l[28] = "\u001f/8Zx\u000f\u0019a.@\u0015\u0019%n?\u001fmAW5<\u001d-p\u001a;n\\$\u0002A8l\u001c\u0015";
      l[29] = "\u0019c8m>~J=qy\u0001rB^>?{{In>i1r";
      l[30] = "\u0003gQ4G|\u0006)\u00027\"rSi\\3N@\u0002+\u0005j\",_y\u0005,X|\u000fiNT\u0012|\u0003)]$I,_|<nA.Nk\u0001,Dg^\u0015";
      l[31] = "\u000e+\u007ft_4\bein2Ϩ4l\"aX5\u000fn~:Q";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = l[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(m[var4]);
            l[var4] = var5;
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
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = m[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               l[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     l[var4] = var13;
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
               var12 = b(1048311693887287L, 0L);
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
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = m[var4];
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
               l[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(1048311693887287L, 0L);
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
                     l[var4] = var19;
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
               var23 = b(1048311693887287L, 0L);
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
         if (var8 != 'M' && var8 != 254 && var8 != 162 && var8 != 222) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 220) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'o') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'M') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 254) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 162) {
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

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/C_A49CA6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
