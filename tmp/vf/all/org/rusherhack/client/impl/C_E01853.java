package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_10185;
import net.minecraft.class_151;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_299;
import net.minecraft.class_310;
import net.minecraft.class_3469;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_744;
import net.minecraft.class_746;
import org.rusherhack.local.LocalAccess;

public final class C_E01853 extends class_746 {
   private static final long a = C_D10D50.a(2654829796910315536L, -8069457628741511851L, MethodHandles.lookup().lookupClass()).a(252275473832992L);
   private static final Object[] b = new Object[45];
   private static final String[] c = new String[45];

   public boolean method_5675() {
      int var10000 = 3 >> 2;
      boolean var10002 = true;
      return (boolean)var10000;
   }

   public boolean method_7340() {
      int var10000 = 3 >> 2;
      boolean var10002 = true;
      return (boolean)var10000;
   }

   public C_E01853() {
      long var1 = a ^ 70898260875372L;
      int var10001 = 3 & 5;
      class_310 var10005 = a<"r">(6470903058029210421L, var1);
      class_638 var10006 = a<"ý">(a<"r">(6470903058029210421L, var1), 6471589312959760548L, var1);
      class_634 var10007 = a<"r">(6470903058029210421L, var1).method_1562();
      class_3469 var10008 = new class_3469();
      class_299 var10009 = a<"ý">(a<"r">(6470903058029210421L, var1), 6467293964887457037L, var1).method_3130();
      class_10185 var10010 = a<"r">(6470885129093077082L, var1);
      int var10011 = 3 >> 2;
      boolean var10013 = true;
      super(var10005, var10006, var10007, var10008, var10009, var10010, (boolean)var10011);
      a<"û">(this, new class_744(), 6467544529457596920L, var1);
      a<"z">(this, a<"ý">(a<"r">(6470903058029210421L, var1), 6467293964887457037L, var1), 6467486456173457214L, var1);
      boolean var10003 = true;
      a<"û">(this, (boolean)var10001, 6471488171135632899L, var1);
   }

   public boolean method_7325() {
      int var10002 = 5 >> 2;
      return (boolean)(5 >> 2);
   }

   public void method_5773() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_E01853.a J
      // 003: ldc2_w 128963491113317
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 6
      // 00b: ldc2_w 7549758268968041149
      // 00e: lload 1
      // 00f: invokedynamic Q (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_E01853.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 014: aload 6
      // 016: dup
      // 017: bipush 2
      // 018: bipush 3
      // 019: ixor
      // 01a: dup
      // 01b: dup
      // 01c: pop2
      // 01d: ldc2_w 7549841696362247946
      // 020: lload 1
      // 021: invokedynamic û (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/C_E01853.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: ldc2_w 7550390647470127345
      // 029: lload 1
      // 02a: invokedynamic ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_744; bsm=org/rusherhack/client/impl/C_E01853.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: ldc2_w 7550277267740277383
      // 032: lload 1
      // 033: invokedynamic z (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_E01853.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: ldc2_w 7550512487279656941
      // 03b: lload 1
      // 03c: invokedynamic r (JJ)Lorg/rusherhack/client/impl/Module_E42AA4; bsm=org/rusherhack/client/impl/C_E01853.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: ldc2_w 7549960269908051315
      // 044: lload 1
      // 045: invokedynamic ý (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/C_E01853.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: ldc2_w 7550768872267121077
      // 04d: lload 1
      // 04e: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_E01853.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: checkcast java/lang/Double
      // 056: ldc2_w 7550109194532144110
      // 059: lload 1
      // 05a: invokedynamic z (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_E01853.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: dstore 4
      // 061: astore 3
      // 062: aload 6
      // 064: dup
      // 065: dup_x1
      // 066: ldc2_w 7549360761305404855
      // 069: lload 1
      // 06a: invokedynamic z (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_E01853.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: dload 4
      // 071: ldc2_w 7550013214536573418
      // 074: lload 1
      // 075: invokedynamic Q (Ljava/lang/Object;FDJJ)[D bsm=org/rusherhack/client/impl/C_E01853.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: astore 0
      // 07b: ldc2_w 7550390647470127345
      // 07e: lload 1
      // 07f: invokedynamic ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_744; bsm=org/rusherhack/client/impl/C_E01853.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: ldc2_w 7550453390394645677
      // 087: lload 1
      // 088: invokedynamic ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_10185; bsm=org/rusherhack/client/impl/C_E01853.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: ldc2_w 7549453319790036456
      // 090: lload 1
      // 091: invokedynamic z (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_E01853.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: aload 3
      // 097: ifnull 0d6
      // 09a: ifeq 0b9
      // 09d: goto 0aa
      // 0a0: ldc2_w 7549377581812743095
      // 0a3: lload 1
      // 0a4: invokedynamic Q (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_E01853.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: athrow
      // 0aa: dload 4
      // 0ac: goto 0ea
      // 0af: ldc2_w 7549377581812743095
      // 0b2: lload 1
      // 0b3: invokedynamic Q (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_E01853.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: athrow
      // 0b9: aload 6
      // 0bb: ldc2_w 7550390647470127345
      // 0be: lload 1
      // 0bf: invokedynamic ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_744; bsm=org/rusherhack/client/impl/C_E01853.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: ldc2_w 7550453390394645677
      // 0c7: lload 1
      // 0c8: invokedynamic ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_10185; bsm=org/rusherhack/client/impl/C_E01853.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: ldc2_w 7550176710550549963
      // 0d0: lload 1
      // 0d1: invokedynamic z (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_E01853.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: ifeq 0e9
      // 0d9: dload 4
      // 0db: dneg
      // 0dc: goto 0ea
      // 0df: ldc2_w 7549377581812743095
      // 0e2: lload 1
      // 0e3: invokedynamic Q (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_E01853.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: athrow
      // 0e9: dconst_0
      // 0ea: dstore 7
      // 0ec: aload 6
      // 0ee: ldc2_w 7550812503191442294
      // 0f1: lload 1
      // 0f2: invokedynamic r (JJ)Lnet/minecraft/class_1313; bsm=org/rusherhack/client/impl/C_E01853.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: new net/minecraft/class_243
      // 0fa: dup
      // 0fb: aload 0
      // 0fc: bipush 5
      // 0fd: bipush 3
      // 0fe: ishr
      // 0ff: bipush 1
      // 100: dup
      // 101: pop2
      // 102: daload
      // 103: dload 7
      // 105: aload 0
      // 106: bipush 5
      // 107: bipush 2
      // 108: ishr
      // 109: dup
      // 10a: dup
      // 10b: pop2
      // 10c: daload
      // 10d: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 110: ldc2_w 7550630244221637931
      // 113: lload 1
      // 114: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_E01853.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: return
   }

   public boolean method_3134() {
      int var10000 = 2 & 5;
      boolean var10002 = true;
      return (boolean)var10000;
   }

   public boolean method_30632(class_2338 var1, class_2680 var2) {
      int var10000 = 3 >> 2;
      boolean var10002 = true;
      return (boolean)var10000;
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
               case 0 -> 39;
               case 1 -> 51;
               case 2 -> 58;
               case 3 -> 63;
               case 4 -> 34;
               case 5 -> 55;
               case 6 -> 6;
               case 7 -> 52;
               case 8 -> 27;
               case 9 -> 40;
               case 10 -> 57;
               case 11 -> 11;
               case 12 -> 20;
               case 13 -> 7;
               case 14 -> 41;
               case 15 -> 1;
               case 16 -> 60;
               case 17 -> 47;
               case 18 -> 21;
               case 19 -> 46;
               case 20 -> 61;
               case 21 -> 17;
               case 22 -> 48;
               case 23 -> 19;
               case 24 -> 56;
               case 25 -> 32;
               case 26 -> 28;
               case 27 -> 0;
               case 28 -> 36;
               case 29 -> 22;
               case 30 -> 15;
               case 31 -> 25;
               case 32 -> 62;
               case 33 -> 33;
               case 34 -> 44;
               case 35 -> 16;
               case 36 -> 38;
               case 37 -> 5;
               case 38 -> 12;
               case 39 -> 53;
               case 40 -> 49;
               case 41 -> 9;
               case 42 -> 45;
               case 43 -> 14;
               case 44 -> 35;
               case 45 -> 50;
               case 46 -> 3;
               case 47 -> 13;
               case 48 -> 29;
               case 49 -> 8;
               case 50 -> 18;
               case 51 -> 10;
               case 52 -> 4;
               case 53 -> 54;
               case 54 -> 2;
               case 55 -> 43;
               case 56 -> 24;
               case 57 -> 59;
               case 58 -> 37;
               case 59 -> 31;
               case 60 -> 23;
               case 61 -> 42;
               case 62 -> 26;
               default -> 30;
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
      b[0] = "Oy$(yTSc&tc@C`megHEe7(bLPgmϼ";
      b[1] = "O\u0006/\u000bF@O\u00068WJOUM8IJZR<j\u0017\u0012\u001e";
      b[2] = void.class;
      c[2] = "java/lang/Void";
      b[3] = " 0B/~9 0Usr6:{Umr#=\n\u00015'";
      b[4] = "gk\u0002\u001d\u0016bgk\u0015A\u001am} \u0015_\u001axzQE\u0002K";
      b[5] = "BRkE/\rBR|\u0019#\u0002X\u0019|\u0007#\u0017_h(_t";
      b[6] = boolean.class;
      c[6] = "java/lang/Boolean";
      b[7] = "\u0011\u001dy\u001047\u0011\u001dnL88\u000bVnR8-\f';\ra";
      b[8] = "uA?\u0015\u0007_uA(I\u000bPo\n(W\u000bEh{z\u000b[\u000e.";
      b[9] = "Xc.~CWDy,\"YCTzg3]KR\u007f=~PR^?\u000e<^@V}:";
      b[10] = "\u0018vHa\u0003\u0017\u0004lJ=\u0019\u0003\u0014o\u0001,\u001d\u000b\u0012j[a\u0018\u000f\u0007h\u0001˓";
      b[11] = "#p~TSn#pi\b_a9;i\u0016_t>J;I\u000f4";
      b[12] = "\u000fY\u007f+5;\u000fYhw94\u0015\u0012hi9!\u0012c91k";
      b[13] = "}jPC(\u001eapR\u001f2\nqs\u0019\u000e5\u0019w6D\b.\u001f{vPC\t\u000efl^\u0003=";
      b[14] = "x|:nE>ss+!$0xx/{";
      b[15] = "(M\u00135\u0014]4W\u0011i\u000eI$TZx\nA\"Q\u00005\u000fE7SZͫ";
      b[16] = "2B\u0001YBP9M\u0010\u0016?H*J\u0019_";
      b[17] = "wc&\u0003u\u0005ky$_o\u0011{zoNh\u0002}?2Hs\u0004q\u007f&\u0003I\u0005us$_T\u0015le(C`";
      b[18] = "egro6\u001dy}p3,\ti~;\"(\u0001o{ao%\u0018c;`5-\u0004y;E-%\u0011og@5-\u0004y";
      b[19] = float.class;
      c[19] = "java/lang/Float";
      b[20] = double.class;
      c[20] = "java/lang/Double";
      b[21] = "cW";
      b[22] = "+k,\u001e%\u001c d=QO\u001f4h6\u001a";
      b[23] = ",iI;*',i^g&(6\"^y&=1S\f v";
      b[24] = "8/}\u001b#9em8e?;!7e\t\rkbn3e*=\"-z\u0001%-4W;\b4=4/\u007f\u001b9?]";
      b[25] = "T%7m~I\tgr\u0013iG\\9$D<\u0017\bfH)i\u0019M-9,=^W";
      b[26] = "h\u0006C<\",mR\u0004&R33\u0005\u0018,\u0005`nQA}RclW\u001f'(l>\u0019C";
      b[27] = "1y\u0012duqe,Z!\u001cչ\u000ez\u0017g&h~.B/c";
      b[28] = "+O/\rMAv\rjsQC2W7\u001fc\u0013q\u0007ls\u000bI<\t`ONQ3QPCLNwKaC\fG/7i\u001eZE'O-\rWGN";
      b[29] = "\u0000Cj\n\u0014ITH<O-@[UbZz\u0017\u0005\u0002:6\u0016UW\\h\u0007O\u0015\u0002\u0007";
      b[30] = "\u0003_\u0004o:\bX\\\u0005>J\f_O<l.\u001e_3\u000b5)\u0001\f\b\\et\u000f2";
      b[31] = "/c]Gj'j{R\u001fZuqiK\u0015\r%+<\u001fye|b:\u001fE dmb";
      b[32] = "Q42,\\Q_,;\u007feջ885 \u0015NAkh&^4";
      b[33] = "^\u0018\tm~s\u0003ZL\u0013i}V\u0004\u001aD:-\u0005Xv/9|F\u0012MhjyW";
      b[34] = "\u0003n$\"A^WergxWXx,r/\u0000\u0007%w\u001eDIIwuz\u001cZGv";
      b[35] = "\u000eF\u0011N]fZ\u0013Y\u000b4ʞ1\u0011\u0015\u0014HrU\u0000L\fW";
      b[36] = "\u00062^\u001dk\u001a\u0006k^\u0004\u0019D\u0007rt\u001dcF\u0001rY\u001b\u007fB\u000eU@\u0011tGj5C\u0011}E[l\u0003D&+\u0006>EMc\u0011Ws[\u0017\u0019F\u0005hHAd@\u00146\u0001|t[\fw_\u001c!G\u000es8";
      b[37] = "_UQ4p?@S\u0006?MkVVV! YXOA(Mj^MLx0lO\u0013\u0005E";
      b[38] = "~2D6b*q`\nj\u0005;'i\u0003\u0002>i~0{i;0=~@.h5,\f";
      b[39] = "n\u001eM9bFkJ\n#\u0012R9\f\u0012\"~`oIHt\u0012\u000e9\u001e\u0019,jJ*\u0013\u001bE";
      b[40] = "HGGC\u0000{G\u0015\t\u001fgo\u0017\u0014\u001cL0<JAI\u0010g?HF\u001bG\u001d0\u001a\bG";
      b[41] = "\u0003\bsj\u0007w\u0002\u0015ll>.Ve$tRw\u0004\u0002p\u007f\u00042";
      b[42] = "\u001f#|\u001fM\\Ba9aQ^\u0006;d\rc\bDg>]4_J&2\u001b\u000e\u000e\u00078ha";
      b[43] = "j3'5~\u00057qbKnj`r%*f\tm;<0\u0007\u0005669*d\b\u007f/#K";
      b[44] = "\u000fA[!6W\u0000\u0013\u0015}QFV\u001a\u001c\u0015j\u0014\u000fDd~oML\r_9<H]\u007f";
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
               var12 = b(1039777456228213L, 0L);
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
               var23 = b(1039777456228213L, 0L);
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
               var23 = b(1039777456228213L, 0L);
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
         if (var8 != 253 && var8 != 251 && var8 != 'r' && var8 != 217) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'z') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'Q') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 253) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 251) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'r') {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_E01853" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
