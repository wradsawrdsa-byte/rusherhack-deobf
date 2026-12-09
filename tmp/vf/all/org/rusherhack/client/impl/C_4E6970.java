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
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.C_D4316F;
import org.rusherhack.client.api.system.waypoint.Waypoint;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.local.LocalAccess;

public final class C_4E6970 implements IArg<Waypoint> {
   private static boolean ɫ;
   private static final long a = C_D10D50.a(-2020577002240724326L, 2443529123169987108L, MethodHandles.lookup().lookupClass()).a(244744050529258L);
   private static final String c;
   private static final Object[] d = new Object[44];
   private static final String[] e = new String[44];

   @Override
   public List<String> getSuggestions(CommandProcessingSink var1, CommandData$ArgumentData var2, String var3) {
      long var4 = a ^ 128471590937162L;
      long var10000 = -8637935617387806L;
      boolean var11 = å();
      ArrayList var10 = new ArrayList();
      boolean var6 = var11;
      var10000 = -8420260002258644L;
      long var10001 = -8168156096397156L;
      C_74E8E5 var13 = C_D4316F.π.Ǿ();
      var10001 = -5010685871794243L;
      long var10002 = -8658419746235997L;
      String var20 = C_A3BEC9.ѣ.getServerIP();
      var10002 = -8962864988818312L;
      List var14 = var13.getWaypointsForServer(var20);
      var10001 = -4790351934882406L;
      Iterator var9 = var14.iterator();

      while (true) {
         var10001 = -4784473963706287L;
         if (!var9.hasNext()) {
            break;
         }

         var10001 = -5090675445508879L;
         Waypoint var7;
         Waypoint var15 = var7 = (Waypoint)var9.next();

         label25: {
            try {
               var10001 = -5139419039327580L;
               String var16 = var15.getName();
               var10001 = -8731352509131468L;
               String var17 = var16.toLowerCase();
               var10002 = -8731352509131468L;
               String var27 = var3.toLowerCase();
               var10002 = -8450679647687041L;
               boolean var18 = var17.contains(var27);
               if (!var6) {
                  break label25;
               }

               if (!var18) {
                  continue;
               }
            } catch (class_151 var8) {
               var10001 = -8845552409704867L;
               throw a(var8);
            }

            var10002 = -5139419039327580L;
            String var28 = var7.getName();
            var10002 = -8905936811234673L;
            var10.add(var28);
         }

         if (!var6) {
            break;
         }
      }

      return var10;
   }

   public Waypoint m(CommandProcessingSink param1, String param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_4E6970.a J
      // 03: ldc2_w 32350699539600
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 1241628332262439992
      // 0b: lload 3
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_4E6970.å ()Z
      // 11: istore 5
      // 13: aload 0
      // 14: aload 2
      // 15: astore 0
      // 16: astore 2
      // 17: ldc2_w 1240878472014385142
      // 1a: lload 3
      // 1b: pop2
      // 1c: pop2
      // 1d: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 20: ldc2_w 1240902976870641222
      // 23: lload 3
      // 24: pop2
      // 25: pop2
      // 26: invokevirtual org/rusherhack/client/C_D4316F.Ǿ ()Lorg/rusherhack/client/impl/C_74E8E5;
      // 29: ldc2_w 1239716380953622887
      // 2c: lload 3
      // 2d: pop2
      // 2e: pop2
      // 2f: getstatic org/rusherhack/client/impl/C_A3BEC9.ѣ Lorg/rusherhack/client/impl/C_A3BEC9;
      // 32: ldc2_w 1241679042458646393
      // 35: lload 3
      // 36: pop2
      // 37: pop2
      // 38: invokevirtual org/rusherhack/client/impl/C_A3BEC9.getServerIP ()Ljava/lang/String;
      // 3b: ldc2_w 1241377104538704546
      // 3e: lload 3
      // 3f: pop2
      // 40: pop2
      // 41: checkcast java/lang/String
      // 44: invokevirtual org/rusherhack/client/impl/C_74E8E5.getWaypointsForServer (Ljava/lang/String;)Ljava/util/List;
      // 47: ldc2_w 1241825893145500369
      // 4a: lload 3
      // 4b: pop2
      // 4c: pop2
      // 4d: invokeinterface java/util/Collection.stream ()Ljava/util/stream/Stream; 1
      // 52: aload 0
      // 53: invokedynamic test (Ljava/lang/String;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/C_4E6970.lambda$parse$0 (Ljava/lang/String;Lorg/rusherhack/client/api/system/waypoint/Waypoint;)Z, (Lorg/rusherhack/client/api/system/waypoint/Waypoint;)Z ]
      // 58: ldc2_w 1240067405437323819
      // 5b: lload 3
      // 5c: pop2
      // 5d: pop2
      // 5e: checkcast java/util/function/Predicate
      // 61: invokeinterface java/util/stream/Stream.filter (Ljava/util/function/Predicate;)Ljava/util/stream/Stream; 2
      // 66: ldc2_w 1240448354877457702
      // 69: lload 3
      // 6a: pop2
      // 6b: pop2
      // 6c: invokeinterface java/util/stream/Stream.findFirst ()Ljava/util/Optional; 1
      // 71: dup
      // 72: astore 1
      // 73: iload 5
      // 75: ifeq ae
      // 78: ldc2_w 1239648885730596167
      // 7b: lload 3
      // 7c: pop2
      // 7d: pop2
      // 7e: invokevirtual java/util/Optional.isPresent ()Z
      // 81: ifeq b2
      // 84: goto 94
      // 87: ldc2_w 1241580283039967367
      // 8a: lload 3
      // 8b: pop2
      // 8c: pop2
      // 8d: checkcast net/minecraft/class_151
      // 90: invokestatic org/rusherhack/client/impl/C_4E6970.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 93: athrow
      // 94: aload 1
      // 95: ldc2_w 1239887470147853307
      // 98: lload 3
      // 99: pop2
      // 9a: pop2
      // 9b: invokevirtual java/util/Optional.get ()Ljava/lang/Object;
      // 9e: goto ae
      // a1: ldc2_w 1241580283039967367
      // a4: lload 3
      // a5: pop2
      // a6: pop2
      // a7: checkcast net/minecraft/class_151
      // aa: invokestatic org/rusherhack/client/impl/C_4E6970.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // ad: athrow
      // ae: checkcast org/rusherhack/client/api/system/waypoint/Waypoint
      // b1: areturn
      // b2: new org/rusherhack/core/command/exceptions/ArgumentException
      // b5: dup
      // b6: getstatic org/rusherhack/client/impl/C_4E6970.c Ljava/lang/String;
      // b9: ldc2_w 1240502947956607944
      // bc: lload 3
      // bd: pop2
      // be: pop2
      // bf: checkcast java/lang/String
      // c2: invokestatic org/rusherhack/client/api/utils/ItemUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // c5: bipush 2
      // c6: bipush 3
      // c7: ixor
      // c8: dup
      // c9: dup
      // ca: pop2
      // cb: anewarray 5
      // ce: bipush 1
      // cf: dup
      // d0: pop2
      // d1: dup
      // d2: bipush 3
      // d3: bipush 2
      // d4: ishr
      // d5: bipush 1
      // d6: dup
      // d7: pop2
      // d8: aload 0
      // d9: aastore
      // da: ldc2_w 1240809193117542550
      // dd: lload 3
      // de: invokedynamic p (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_4E6970.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e3: invokespecial org/rusherhack/core/command/exceptions/ArgumentException.<init> (Ljava/lang/String;)V
      // e6: athrow
   }

   public static void ԟ(boolean var0) {
      ɫ = var0;
   }

   public static boolean Ĭ() {
      return ɫ;
   }

   public static boolean å() {
      boolean var0 = Ĭ();

      try {
         return !var0;
      } catch (class_151 var1) {
         throw a(var1);
      }
   }

   static {
      long var3 = a ^ 94325742615195L;
      b();
      long var10000 = -1783819670963594378L;
      if (Ĭ()) {
         long var10001 = -1786913369817865677L;
         ԟ(true);
      }

      Cipher var0;
      Cipher var5 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var3 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var3 << var1 * 8 >>> 56));
      }

      var5.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var2 = var0.doFinal("Ïq\rÿ\u0095õw\t}g\u0003\u0017ÏÒ\u0001\u0010\\k\u008aÇ<µÆG".getBytes("ISO-8859-1"));
      String var7 = a(var2).intern();
      byte var6 = -1;
      c = var7;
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
               case 0 -> 9;
               case 1 -> 18;
               case 2 -> 63;
               case 3 -> 46;
               case 4 -> 31;
               case 5 -> 1;
               case 6 -> 36;
               case 7 -> 61;
               case 8 -> 56;
               case 9 -> 48;
               case 10 -> 2;
               case 11 -> 33;
               case 12 -> 39;
               case 13 -> 29;
               case 14 -> 26;
               case 15 -> 13;
               case 16 -> 23;
               case 17 -> 32;
               case 18 -> 16;
               case 19 -> 58;
               case 20 -> 40;
               case 21 -> 28;
               case 22 -> 21;
               case 23 -> 8;
               case 24 -> 47;
               case 25 -> 41;
               case 26 -> 55;
               case 27 -> 42;
               case 28 -> 45;
               case 29 -> 35;
               case 30 -> 3;
               case 31 -> 44;
               case 32 -> 52;
               case 33 -> 11;
               case 34 -> 22;
               case 35 -> 6;
               case 36 -> 38;
               case 37 -> 30;
               case 38 -> 34;
               case 39 -> 57;
               case 40 -> 7;
               case 41 -> 50;
               case 42 -> 24;
               case 43 -> 54;
               case 44 -> 53;
               case 45 -> 62;
               case 46 -> 17;
               case 47 -> 14;
               case 48 -> 15;
               case 49 -> 60;
               case 50 -> 51;
               case 51 -> 12;
               case 52 -> 25;
               case 53 -> 5;
               case 54 -> 19;
               case 55 -> 37;
               case 56 -> 0;
               case 57 -> 10;
               case 58 -> 49;
               case 59 -> 59;
               case 60 -> 27;
               case 61 -> 43;
               case 62 -> 20;
               default -> 4;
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
      d[0] = "fhR{\u000e\u0011x`H4l\r\u007f}";
      d[1] = "gS/[\u001f2l\\>\u0014~<gW:N";
      d[2] = boolean.class;
      e[2] = "java/lang/Boolean";
      d[3] = " ~t\u0006>N<dvZ$Z,g=K R*bg\u0006%V?`=ԟ";
      d[4] = "'(\u0011\u001c\u0010P,'\u0000SmH? \t\u001a";
      d[5] = "\u001d\u0004no\u0000\u001a\u0003\ft g\u001b\u0012\u0017yzA\u001d";
      d[6] = "9_u+\u000e0%Eww\u0014$5F<f\u0010,3Cf+\u001d5?\u0003a|\u000f13@<r\u001d<&B{k\bk\u0001Lku\u0013,8Y";
      d[7] = "\u00013Q0i5\u001d)Sls!\r*\u0018}w)\u000b/B0r-\u001e-\u0018Һ";
      d[8] = "A.V\u0016|LA.AJpC[eATpV\\\u0014\u0013\r ";
      d[9] = "Zp)}\u000e&Fj+!\u00142Vi`0\u0010:Pl:}\u0015>En`ɬ";
      d[10] = "\u0019~\u0014\u000e2u\u0012q\u0005A_q\u0012m1\nml\u0016q\u0001\n";
      d[11] = "6Co\u0005ng*YmYts:Z&Hp{<_|\u0005у";
      d[12] = "%E\u0015\\\u0001\t;M\u000f\u0013\\\b=A\u0002P\u0001/;V\u0006\\B";
      d[13] = "kvyK[\u001au~c\u0004:\u001fu~`D\u0014\u0003";
      d[14] = "aOtTAq}Uv\b[emV=\u0019_mkSgTRtg\u0013f\u000eZh}\u0013Z\u000eVi[Iz\u0016@";
      d[15] = "\u001cxE(eWiXN't\u0018\bVE,pB|";
      d[16] = "t}~`\u0017[jud/_[p\u007f|hV@0Lzd]G}}|d";
      d[17] = ")A|Oid5[~\u0013sp%X5\u0002tc#\u001dx\u000ev|']\u007fOkc)P~\u0012hx(T5\"t|+Ru\u0005Kc)P~\u0012hx(TH\buz";
      d[18] = void.class;
      e[18] = "java/lang/Void";
      d[19] = "diG\u00048Ndr\u0006X\u0005\u001f5uT(d\u000b/o8WbN:p\u0007\ti\b&\u0013";
      d[20] = "kx<d\u0013'(||pufZ?}u\u0007v&hrt\u0010J`x`gI67wapu";
      d[21] = "P=!\u000ehd\u00072 \u0019Tu\u0013=(\u0018/Y\u0005&&\u00069S\u0003;,|ne\n2}\u00009j\u000b%AE/}\u0004$%\u0011.f\u0006@";
      d[22] = "(%\u0001Y\"<|9\u0015AC`~3\u0017+z8i9[M?~q(k";
      d[23] = "\u0003xc\u0007\u0001B\u0001i)\u001c9TRy\u0014\u0017\\V??/\u001eK\u0007Ch \u001f\\;";
      d[24] = "V\fL+\u000ff\b\u0007\n7l8\u001c3\t(\u00174\u0001\u0017s|\u0017<\t\u000f\u0017(\u0016'\u000bk";
      d[25] = "\u0000%\u0004@<)\\\"\u0003\u0017@Ю>xZ\u0011,9R$]\u0016{";
      d[26] = "\t\u0013\u001bdU:SEET\u000f \u0006\u0002J(\t&kCE>\u001c=Q\u0017Y*\u0004\\";
      d[27] = "!gP~\u0011\u0019\u007fl\u0016brI}|o)L\\j0\tl\nD{\u0000";
      d[28] = "S\u0007n\u0006-O\u0013\u00113\u0010\u0017Cn\u0004'\u0018uE\u0000\u00107@s&T\u00135\u000f+Z\u0003\u001c4\u0018\u0017\u001a\u0013_,En\u0018\u0002\u00157}";
      d[29] = "\u007f3rL,=+/fTMg-.^S={Dlc[#c 8b@!\u0007";
      d[30] = "us\u0005|HWuhD u\u0006$m\u0006s\u000fh/q\u001el\u0007\u001385\u0017quX?v\u0018#JX$7D\u001e";
      d[31] = "S\u0012,\u001aA+\u0013\u0004q\f{ŦnBl\u0004\u0015&\n\u0016m\u001f\u0017B";
      d[32] = "Wmk\u00170.\r;5'b$Y\u0006j\u0019q2\u0005`/_i#5?(Be,Qk)YgH";
      d[33] = "\u007f\u001be\u0017\u0003\u0003~\u001b4\u0012\u007f\u0017(\b\u000b\u001d\u000e\u0000\"\u00152\b\u00046\"\u000e\u000f\u0019\u0005\u0006(\u000eTN\u0002\u00187H(\u0019\r\u0019 t6\u001fGH~\u0012lI\u0019x";
      d[34] = "/p!\b\u0003Jx\u007f \u001f?JrI&\u0005RL^d:\u0017?\fhm3FC[gl$z";
      d[35] = "6\u001atX]Pv\f)NgP\u000bN3S\u000e\u0005n\u001dp[\u000396\u000f?J[\\eL7Gg";
      d[36] = "Pm\u0019#\u00103\u0010{D5*·m=Y=D>\tiX&FZ";
      d[37] = "/AUYPGsFR\u000e,D|^3XVU|X)m,\u0011lB\u001a\tPFcC\r5";
      d[38] = "7L0S1\r`C1D\r\u001ajW,Hl\u0017v1nQ}J`Tm\u001cf\u001d\r\b+Dc\u0015i\\*_aq";
      d[39] = "\u0004P\u001bRAP^\u0006Eb\u0001J\u001cVJ\u0007z\u0006\u001cDA_E\u0006\u0007\u0005\u001db";
      d[40] = "QZ>!m~\u0006U?6Ql\f];:-\u0002QZ>!m~\u0006U?6Qk\tZ<+ap\u001bK#Sk\u007f\u000bUb/<p\nB^";
      d[41] = "mY\fBV+i_\u0005Y2\u0381R\u001d\u001eIP-0\u0019\u0018@K";
      d[42] = "Q\u0004Ye\f<U\u0002P~hƨnE_6\u000b\"\u0015D_g\u000e^";
      d[43] = "\rTJ\u00197dMB\u0017\u000f\rԚ0\u0004\n\u0007ciTP\u000b\u001ca\r\\\u0006J\u0019<`I\u0007\u0015\u0000\r";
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
               var12 = f(120661745413512L, 0L);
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
               var23 = f(120661745413512L, 0L);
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
               var23 = f(120661745413512L, 0L);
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
         if (var8 != 163 && var8 != 242 && var8 != 165 && var8 != 245) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 218) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'p') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 163) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 242) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 165) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_4E6970" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
