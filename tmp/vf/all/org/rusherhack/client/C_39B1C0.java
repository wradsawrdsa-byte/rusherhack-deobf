package org.rusherhack.client;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import net.minecraft.class_1657;
import net.minecraft.class_745;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public class C_39B1C0 extends class_745 implements Globals {
   private boolean Ӆ;
   private static final long b = C_D10D50.a(-8778644404123022169L, 41545694985271282L, MethodHandles.lookup().lookupClass()).a(186084917848565L);
   private static final Object[] f = new Object[44];
   private static final String[] g = new String[44];

   public C_39B1C0(@Nullable class_1657 param1, String param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/C_39B1C0.b J
      // 003: ldc2_w 48229431857487
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w -5519165936300941424
      // 00b: lload 3
      // 00c: invokedynamic º (JJ)[I bsm=org/rusherhack/client/C_39B1C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 5
      // 013: aload 0
      // 014: aload 2
      // 015: astore 0
      // 016: astore 2
      // 017: aload 1
      // 018: aload 2
      // 019: ldc2_w -5519265086380298149
      // 01c: lload 3
      // 01d: invokedynamic T (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/C_39B1C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 022: ldc2_w -5518693692740774085
      // 025: lload 3
      // 026: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/C_39B1C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: new com/mojang/authlib/GameProfile
      // 02e: dup
      // 02f: invokestatic java/util/UUID.randomUUID ()Ljava/util/UUID;
      // 032: aload 0
      // 033: invokespecial com/mojang/authlib/GameProfile.<init> (Ljava/util/UUID;Ljava/lang/String;)V
      // 036: invokespecial net/minecraft/class_745.<init> (Lnet/minecraft/class_638;Lcom/mojang/authlib/GameProfile;)V
      // 039: aload 5
      // 03b: ifnull 042
      // 03e: ifnull 162
      // 041: aload 1
      // 042: aload 5
      // 044: ifnull 0a5
      // 047: ldc2_w -5519369235429477197
      // 04a: lload 3
      // 04b: invokedynamic þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=org/rusherhack/client/C_39B1C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: ldc2_w -5520212340340020972
      // 053: lload 3
      // 054: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/C_39B1C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: aload 0
      // 05a: ldc2_w -5519601335968119569
      // 05d: lload 3
      // 05e: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/C_39B1C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: ifeq 0a4
      // 066: goto 073
      // 069: ldc2_w -5518093134098763577
      // 06c: lload 3
      // 06d: invokedynamic º (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/C_39B1C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: athrow
      // 073: aload 2
      // 074: checkcast org/rusherhack/client/api/accessors/entity/IMixinAbstractClientPlayer
      // 077: new net/minecraft/class_640
      // 07a: dup
      // 07b: aload 1
      // 07c: ldc2_w -5519503296030854824
      // 07f: lload 3
      // 080: invokedynamic þ (Ljava/lang/Object;JJ)Lcom/mojang/authlib/GameProfile; bsm=org/rusherhack/client/C_39B1C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: bipush 3
      // 086: bipush 2
      // 087: ishr
      // 088: bipush 1
      // 089: dup
      // 08a: pop2
      // 08b: invokespecial net/minecraft/class_640.<init> (Lcom/mojang/authlib/GameProfile;Z)V
      // 08e: ldc2_w -5520225777275394701
      // 091: lload 3
      // 092: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/C_39B1C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: goto 0a4
      // 09a: ldc2_w -5518093134098763577
      // 09d: lload 3
      // 09e: invokedynamic º (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/C_39B1C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: athrow
      // 0a4: aload 1
      // 0a5: ldc2_w -5519042759012357537
      // 0a8: lload 3
      // 0a9: invokedynamic þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1661; bsm=org/rusherhack/client/C_39B1C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: astore 0
      // 0af: bipush 2
      // 0b0: bipush 5
      // 0b1: iand
      // 0b2: bipush 1
      // 0b3: dup
      // 0b4: pop2
      // 0b5: dup
      // 0b6: istore 6
      // 0b8: aload 0
      // 0b9: ldc2_w -5520130729551971762
      // 0bc: lload 3
      // 0bd: invokedynamic þ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/C_39B1C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: if_icmpge 112
      // 0c5: aload 2
      // 0c6: ldc2_w -5520010408643827257
      // 0c9: lload 3
      // 0ca: invokedynamic þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1661; bsm=org/rusherhack/client/C_39B1C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: aload 0
      // 0d0: iload 6
      // 0d2: dup_x1
      // 0d3: iinc 6 1
      // 0d6: ldc2_w -5518668564275153757
      // 0d9: lload 3
      // 0da: invokedynamic þ (Ljava/lang/Object;IJJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/client/C_39B1C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: ldc2_w -5519006985819498080
      // 0e2: lload 3
      // 0e3: invokedynamic þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/client/C_39B1C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: ldc2_w -5519711316213885117
      // 0eb: lload 3
      // 0ec: invokedynamic þ (Ljava/lang/Object;ILjava/lang/Object;JJ)V bsm=org/rusherhack/client/C_39B1C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: aload 5
      // 0f3: ifnull 162
      // 0f6: goto 103
      // 0f9: ldc2_w -5518093134098763577
      // 0fc: lload 3
      // 0fd: invokedynamic º (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/C_39B1C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: athrow
      // 103: iload 6
      // 105: goto 0b8
      // 108: ldc2_w -5518093134098763577
      // 10b: lload 3
      // 10c: invokedynamic º (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/C_39B1C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: athrow
      // 112: aload 2
      // 113: dup
      // 114: aload 1
      // 115: dup_x1
      // 116: aload 1
      // 117: aload 2
      // 118: dup_x1
      // 119: ldc2_w -5520010408643827257
      // 11c: lload 3
      // 11d: invokedynamic þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1661; bsm=org/rusherhack/client/C_39B1C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: aload 0
      // 123: ldc2_w -5519138582701809981
      // 126: lload 3
      // 127: invokedynamic þ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/C_39B1C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: ldc2_w -5519378273108047141
      // 12f: lload 3
      // 130: invokedynamic þ (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/C_39B1C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: ldc2_w -5518756046367182146
      // 138: lload 3
      // 139: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/C_39B1C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: ldc2_w -5518822819527763639
      // 141: lload 3
      // 142: invokedynamic Ó (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/C_39B1C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: ldc2_w -5518277022666764234
      // 14a: lload 3
      // 14b: invokedynamic þ (Ljava/lang/Object;FJJ)V bsm=org/rusherhack/client/C_39B1C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: ldc2_w -5518931768710877662
      // 153: lload 3
      // 154: invokedynamic þ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/C_39B1C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: ldc2_w -5519551063746095573
      // 15c: lload 3
      // 15d: invokedynamic þ (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/C_39B1C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: return
   }

   public boolean method_5810() {
      int var10000 = 3 ^ 3;
      boolean var10002 = true;
      return (boolean)var10000;
   }

   public boolean ī() {
      long var1 = b ^ 135089632349683L;
      return b<"Ó">(this, 8059128795159048021L, var1);
   }

   public C_39B1C0(@NotNull class_1657 var1) {
      this(var1, var1.method_5477().getString());
   }

   public void Á(boolean var1) {
      long var2 = b ^ 25854607831896L;
      b<"X">(this, var1, -3351615258494496258L, var2);
   }

   static {
      b();
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      } else {
         Object var5 = f[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 49;
               case 1 -> 19;
               case 2 -> 16;
               case 3 -> 27;
               case 4 -> 4;
               case 5 -> 18;
               case 6 -> 51;
               case 7 -> 62;
               case 8 -> 24;
               case 9 -> 63;
               case 10 -> 26;
               case 11 -> 43;
               case 12 -> 22;
               case 13 -> 34;
               case 14 -> 6;
               case 15 -> 33;
               case 16 -> 57;
               case 17 -> 55;
               case 18 -> 2;
               case 19 -> 17;
               case 20 -> 13;
               case 21 -> 58;
               case 22 -> 9;
               case 23 -> 48;
               case 24 -> 41;
               case 25 -> 8;
               case 26 -> 59;
               case 27 -> 3;
               case 28 -> 56;
               case 29 -> 28;
               case 30 -> 38;
               case 31 -> 1;
               case 32 -> 52;
               case 33 -> 47;
               case 34 -> 53;
               case 35 -> 50;
               case 36 -> 12;
               case 37 -> 31;
               case 38 -> 14;
               case 39 -> 54;
               case 40 -> 42;
               case 41 -> 37;
               case 42 -> 39;
               case 43 -> 30;
               case 44 -> 25;
               case 45 -> 45;
               case 46 -> 15;
               case 47 -> 46;
               case 48 -> 23;
               case 49 -> 10;
               case 50 -> 29;
               case 51 -> 61;
               case 52 -> 21;
               case 53 -> 40;
               case 54 -> 11;
               case 55 -> 36;
               case 56 -> 20;
               case 57 -> 0;
               case 58 -> 5;
               case 59 -> 60;
               case 60 -> 35;
               case 61 -> 44;
               case 62 -> 7;
               default -> 32;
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

            g[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      f[0] = "\u0017\u0018>ByH\u000b\u0002<\u001ec\\\u001b\u0001w\u000fgT\u001d\u0004-Bʭ";
      f[1] = boolean.class;
      g[1] = "java/lang/Boolean";
      f[2] = float.class;
      g[2] = "java/lang/Float";
      f[3] = void.class;
      g[3] = "java/lang/Void";
      f[4] = "6\fQZM\u00166\fF\u0006A\u0019,GF\u0018A\f+6\u0014A\u0011";
      f[5] = "LUvO\"_LUa\u0013.PV\u001ea\r.EQo3Wz\u0001";
      f[6] = "I\u00127\u0000a[I\u0012 \\mTSY BmAT(r\u0018:\u0003";
      f[7] = int.class;
      g[7] = "java/lang/Integer";
      f[8] = "M\u0017gv^+M\u0017p*R$W\\p4R1P-\"o\n{";
      f[9] = "\u0004I&&Xg\u0004I1zTh\u001e\u00021dT}\u0019sc:\f9";
      f[10] = "\\\u0014lN9v\\\u0014{\u00125yF_{\f5lA.+Qd";
      f[11] = "BbwTC`Bb`\bOoX)`\u0016Oz_X5I\u0016";
      f[12] = "0_,B3j;P=\rNr(W4D";
      f[13] = "``|l\\@kom#=N`diy";
      f[14] = "h\u0004ZI{ma\nY\u00008c~\u001f_\u000b\u007f`%,V\nsRy\u0004Q\u000ezg";
      f[15] = "5\u0016;6&M5\u0016,j*B/],t*W(,}-}\u0015";
      f[16] = "\\X\u000bH\u001e\u0007@B\t\u0014\u0004\u0013PAB\u0005\u0000\u001bVD\u0018Hɷ";
      f[17] = "u\n";
      f[18] = "D3,\u001fWJX).CM^H*eRIVN/?\u001fDOBo\f]J]J-8";
      f[19] = "x3P\u0006x]d)RZbIt*\u0019KfAr/C\u0006kX~oVKiMd2XZy\u0006r/CA~Q9\bzArAy\u0000U[~Zv\"CkfAr/CxfIn$E";
      f[20] = "\u001a0\u0010fp\u000b\u001a0\u0007:|\u0004\u0000{\u0007$|\u0011\u0007\nR|-";
      f[21] = "CP\f\u000eKzDC\u0017~P*\u0003O\u0013\u0012bzO\u0013K~\f*NU\u0013\u0003S?BUtDP(\u000e\u0011\u0016GM\"\u0018/";
      f[22] = "xb_\u0012,I\u007fqDb;t~b\u0019_c\u0015*d\u001b\u001cRN;#\u001aS3\u001a=!Yb";
      f[23] = "F[|&\n7AHgVҹ\nCHa+\rxK_f-";
      f[24] = "T?k\u0017ZgW:|\u001a(r\u0005xe\u001eD@S=8E\u0018\u0017Tjc\u0005M&Syo\u001a(";
      f[25] = "P)B\u0016MKW:N\t(\u001f\u0001;D\rD-Rx\u0019Q\u0012zQ-\u001e\nC\u0010P,N\u000e(";
      f[26] = "FR\n<fVEW\u001d1\u0014C\u0017\u0015\u00045xqGV]o\u0014\u001f\u0016\f\u0019+f\u0017\u0001\u000b\u001fR";
      f[27] = "W\u001eVSQ_\r\u0013ZD:F\u0007\u001eG_VtUS\u0018\u0002:\u001e\u0016\u0013LSFD\u001b\u001f[8";
      f[28] = "K;>%\u001e\u0000L(%U\u0005P\u000b$!97\u0000H}wU^\r\u0007*'.\u000e[H>Fo\u0005R\u0006z$l\u0018X\u0010D";
      f[29] = "P0r<9nS5e1Kp\rfx>\u001c V7%Rrs]q{/-fQq";
      f[30] = "jV\n*\f&mE\u00065ir;D\f1\u0005@k\u0004Wfi*<\u0002\f=\u0003+=R\bVTk'S\u0007*\u000ef+Dl";
      f[31] = "LQi?\u0013[\u0003\u0004=.(K\u0012\u000433\u007f\u001cMYh_\u0017TB\u001318\u0019B\u0014\u0005";
      f[32] = "W\u001du\u0016\u0002\u001a\u0004N:\u000fc\u0018\u001e\r#\u000f\u0018uV\u00161\u0002\u001f\u0017\u0017LsZcL\u000b\u00157\u0012\u0011D\u001c\u00121k";
      f[33] = "`*`*A(g9l5$|18f1HNax:i$$6~f=N%7.bV\u0019e-/m*Ch!8\u0006lAv-zdo\\|;D";
      f[34] = "]\u0017PY-q^\u0012GT_d\fP^P3V^\u0017\u0005\u000b_hZPB\u000fb1\bWX7";
      f[35] = "\u0010.Ru@\u0004\u0017=I\u0005[TP1Mii\u0004\u0012o\u0012\u0005\u0007UI,Sw\u000fBN**?[V]oH<F\\KQ";
      f[36] = "\u0007jA\u0005\u0014D\u0004oV\bfQV-O\f\nc\u0006m\u0010Tf]G8^\u0014YYKiLk";
      f[37] = "\u001c!z&QG\u001b2v94\u0013M3|=X!\u001ev k\nv\u001d%&:_\u001c\u001c$v>4LE mdVOX*{Z";
      f[38] = "&\u0005J\\\u001e~s^CV\"ɆL\u0004\u000e]\u001a*v\u0011P\u0000\u001eG";
      f[39] = "}t\u0006\u0004\u001br/s\u0004\u0002j|zL[\u0006Ty*2\u0014S\u0000h";
      f[40] = "eJmMYCaF<_&\u0013aJ_@\\\u001djY\u0004\fKCqWk_\u0018\fh6";
      f[41] = "\u0017|%KY/@,:O\"h\u0016?\u0002FKb\u00169\u001bDLt{.eC\u001bq\u00073%IK\u0013A&5S\u001cqB;?E\"";
      f[42] = "v`{XpOqs`(k\u001f6\u007fdDYIs\"?\u0018\u000eN$y\u007fM?I7u`(";
      f[43] = "+lQC\u0002D,\u007f]\\g\u0010z~WX\u000b\"*>\f\u000egH}8WT\rI|hS?";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4]);
            f[var4] = var5;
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               f[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     f[var4] = var13;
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
               var12 = f(981142889281965L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = g[var4];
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
               f[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(981142889281965L, 0L);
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
                     f[var4] = var19;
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
               var23 = f(981142889281965L, 0L);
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
         if (var8 != 211 && var8 != 'X' && var8 != 'T' && var8 != 'l') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 254) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 186) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 211) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'X') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'T') {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/C_39B1C0" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
