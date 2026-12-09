package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import net.minecraft.class_1703;
import org.rusherhack.local.LocalAccess;

public final class C_D3C10E extends C_900602 {
   private static final long a = C_D10D50.a(5665982823581735439L, -94865347208959528L, MethodHandles.lookup().lookupClass()).a(116564760474522L);
   private static final Object[] c = new Object[55];
   private static final String[] f = new String[55];

   public C_D3C10E(Module_8EDE0D var1) {
      long var2 = a ^ 12089226108230L;
      this.Û = var1;
      long var10002 = 8297066788830258562L;
      long var10005 = 8297265242556348745L;
      var10005 = 8296604110789635299L;
      long var10007 = 8296507942632684899L;
      var10007 = 8295797650207767563L;
      super(var1, Enum_B10162.STEAL, var1.ϫ, var1.Ȉ, var1.ǆ, var1.ζ);
   }

   @Override
   public void ӊ(class_1703 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_D3C10E.a J
      // 03: ldc2_w 24169878558781
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -695281230964746700
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_95FCAA.Ӆ ()I
      // 11: istore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: iload 4
      // 19: ifeq 84
      // 1c: aload 0
      // 1d: ldc2_w -695616145659252259
      // 20: lload 2
      // 21: pop2
      // 22: pop2
      // 23: checkcast net/minecraft/class_1703
      // 26: invokestatic org/rusherhack/client/api/utils/ContainerUtils.isContainerEmpty (Lnet/minecraft/class_1703;)Z
      // 29: ifne 58
      // 2c: goto 3c
      // 2f: ldc2_w -695376786664830200
      // 32: lload 2
      // 33: pop2
      // 34: pop2
      // 35: checkcast net/minecraft/class_151
      // 38: invokestatic org/rusherhack/client/impl/C_D3C10E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3b: athrow
      // 3c: ldc2_w -694917090292433967
      // 3f: lload 2
      // 40: pop2
      // 41: pop2
      // 42: invokestatic org/rusherhack/client/api/utils/InventoryUtils.isInventoryFull ()Z
      // 45: ifeq 85
      // 48: goto 58
      // 4b: ldc2_w -695376786664830200
      // 4e: lload 2
      // 4f: pop2
      // 50: pop2
      // 51: checkcast net/minecraft/class_151
      // 54: invokestatic org/rusherhack/client/impl/C_D3C10E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 57: athrow
      // 58: aload 1
      // 59: ldc2_w -695552930061610296
      // 5c: lload 2
      // 5d: pop2
      // 5e: pop2
      // 5f: getfield org/rusherhack/client/impl/C_D3C10E.Û Lorg/rusherhack/client/impl/Module_8EDE0D;
      // 62: ldc2_w -693777547902896540
      // 65: lload 2
      // 66: pop2
      // 67: pop2
      // 68: getstatic org/rusherhack/client/impl/Enum_B10162.OFF Lorg/rusherhack/client/impl/Enum_B10162;
      // 6b: ldc2_w -696422946448131685
      // 6e: lload 2
      // 6f: pop2
      // 70: pop2
      // 71: putfield org/rusherhack/client/impl/Module_8EDE0D.ͷ Lorg/rusherhack/client/impl/Enum_B10162;
      // 74: goto 84
      // 77: ldc2_w -695376786664830200
      // 7a: lload 2
      // 7b: pop2
      // 7c: pop2
      // 7d: checkcast net/minecraft/class_151
      // 80: invokestatic org/rusherhack/client/impl/C_D3C10E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 83: athrow
      // 84: return
      // 85: aload 0
      // 86: aload 1
      // 87: aload 0
      // 88: invokedynamic apply (Lorg/rusherhack/client/impl/C_D3C10E;Lnet/minecraft/class_1703;)Ljava/util/function/BiFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, org/rusherhack/client/impl/C_D3C10E.lambda$tick$0 (Lnet/minecraft/class_1703;Ljava/lang/Integer;Lnet/minecraft/class_1799;)Ljava/lang/Boolean;, (Ljava/lang/Integer;Lnet/minecraft/class_1799;)Ljava/lang/Boolean; ]
      // 8d: ldc2_w -695099454965698397
      // 90: lload 2
      // 91: pop2
      // 92: pop2
      // 93: checkcast java/util/function/BiFunction
      // 96: checkcast net/minecraft/class_1703
      // 99: invokestatic org/rusherhack/client/api/utils/ContainerUtils.loopContainer (Lnet/minecraft/class_1703;Ljava/util/function/BiFunction;)V
      // 9c: return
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
      if (f[var4] != null) {
         return var4;
      } else {
         Object var5 = c[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 56;
               case 1 -> 29;
               case 2 -> 4;
               case 3 -> 41;
               case 4 -> 43;
               case 5 -> 63;
               case 6 -> 10;
               case 7 -> 31;
               case 8 -> 26;
               case 9 -> 18;
               case 10 -> 58;
               case 11 -> 49;
               case 12 -> 35;
               case 13 -> 53;
               case 14 -> 32;
               case 15 -> 7;
               case 16 -> 2;
               case 17 -> 6;
               case 18 -> 13;
               case 19 -> 51;
               case 20 -> 57;
               case 21 -> 42;
               case 22 -> 45;
               case 23 -> 22;
               case 24 -> 8;
               case 25 -> 0;
               case 26 -> 1;
               case 27 -> 5;
               case 28 -> 16;
               case 29 -> 36;
               case 30 -> 24;
               case 31 -> 47;
               case 32 -> 27;
               case 33 -> 15;
               case 34 -> 20;
               case 35 -> 54;
               case 36 -> 3;
               case 37 -> 25;
               case 38 -> 39;
               case 39 -> 14;
               case 40 -> 19;
               case 41 -> 46;
               case 42 -> 33;
               case 43 -> 17;
               case 44 -> 21;
               case 45 -> 44;
               case 46 -> 40;
               case 47 -> 60;
               case 48 -> 12;
               case 49 -> 34;
               case 50 -> 37;
               case 51 -> 9;
               case 52 -> 52;
               case 53 -> 28;
               case 54 -> 30;
               case 55 -> 11;
               case 56 -> 38;
               case 57 -> 62;
               case 58 -> 23;
               case 59 -> 50;
               case 60 -> 61;
               case 61 -> 48;
               case 62 -> 55;
               default -> 59;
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

            f[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      c[0] = "P[#\"6.LA!~,:\\Bjo(2ZG0\"-6OEjͰ";
      c[1] = int.class;
      f[1] = "java/lang/Integer";
      c[2] = "h;Xl\r\u0007t!Z0\u0017\u0013d\"\u0011!\u0013\u001bb'Kl\u0016\u001fw%\u0011Ӄ";
      c[3] = "N#5\u0000\u001f\"R97\\\u00056B:|M\u0001>D?&\u0000\u0004:Q=|Ȃ";
      c[4] = "\u00185/\u007f#B\u0004/-#9V\u0014,f2=^\u0012)<\u007f8Z\u0007+fĢ";
      c[5] = "[vzc\u0005\u0018[vm?\t\u0017A=m!\t\u0002FL?xY";
      c[6] = "OE-\u0011 HS_/M:\\C\\d\\>TEY>\u00113MI\u0019?K;QS\u0019\tP<IA^$Z hT^&L";
      c[7] = "\u0002sf`in\u0002sq<ea\u00188q\"et\u001fI#y44";
      c[8] = "\u0001\u0019D\"i0\u001f\u0011^m!0\u0005\u001bF*(+E:[\u00052+\b\f[,)";
      c[9] = void.class;
      f[9] = "java/lang/Void";
      c[10] = "wa\u0004L'_k{\u0006\u0010=K{xM\u00019C}}\u0017L4Zq=\u0016\u0016<Fk=*\f#Ovg\f\u0010,\u007flz\u000f\u0011";
      c[11] = boolean.class;
      f[11] = "java/lang/Boolean";
      c[12] = "\u000b]^\u000e\u0018H\u0017G\\R\u0002\\\u0007D\u0017C\u0005O\u0001\u0001JE\u001eI\rA^\u000e/S\u0011BjE\u001eI\rA^";
      c[13] = "e\u0004\u0010@#ky\u001e\u0012\u001c9\u007fi\u001dY\r>loX\u0004\u000b%jc\u0018\u0010@\u001fkg\u0014\u0012\u001c\u0002{~\u0002\u001e\u00006";
      c[14] = "\u0018\u001b\u001d\\ O\u0004\u0001\u001f\u0000:[\u0014\u0002T\u0011=H\u0012G\t\u0017&N\u001e\u0007\u001d\\\u001eS\u0004\u001d)\u0017&N\u001e\u0007\u001d";
      c[15] = "<Dqa\\E ^s=FQ0]8,BY6XbaG]#Z8\u009e";
      c[16] = "\n\u001dQ<\fR\u0016\u0007S`\u0016F\u0006\u0004\u0018q\u0011U\u0000ACf\u0017K\u0016Ab{\u0013B\u0017";
      c[17] = "7Aw:;#7A`f7,-\n`x79*{2#os";
      c[18] = "\u0002\u0003//\u001bb\u0002\u00038s\u0017m\u0018H8m\u0017x\u001f9h0F";
      c[19] = "\u0013\u00060\u0005M:\u0013\u0006'YA5\tM'GA \u000e<s\u001f\u0016";
      c[20] = "'zwN\\\u0007;`u\u0012F\u0013+c>\u0003A\u0000-&c\u0005Z\u0006!fwN}\u0017<|y\u000eI";
      c[21] = "l\"\u0011Ts\u0002g-\u0000\u001b\u0012\fl&\u0004A";
      c[22] = "{?R\u000b\u0007Hp0CDkK~2A\u000bG";
      c[23] = "O=5,FLO=\"pJCUv\"nJVR\u0007w1\u001d";
      c[24] = "S[\u000eC4AXT\u001f\fSCM_\u001fGh";
      c[25] = "\u0018\u0010\u0010ZG8\u0018\u0010\u0007\u0006K7\u0002[\u0007\u0018K\"\u0005*UC\u001bb";
      c[26] = "ta;\u001e\u0018;ta,B\u00144n*,\\\u0014!i[~\u0006@e";
      c[27] = "Ij6\u0000!xUp4\\;lEs\u007fM?dCv%\u00002}O6\u0016B<oGt\"";
      c[28] = "Gm\u001bhH\t@g^auз.|\u001fiI\\\u001e+BfI";
      c[29] = "\u0006b\u001c\\\u0011K\u0001hYU,ѥorNG\u0013\u0006WrMI\u0013{_#LE\u0012\u0002\u001fg\u0016K,";
      c[30] = "\bsr2\tH\f7pup͕2sy5H@\fp 7\u0013";
      c[31] = "\u0016\\QT0FQ\u001cC\u0005\n\u0015KN^\t]D\u0015\u001d\u0001es\u0017I^Q\u001c;\tG";
      c[32] = "\u001b\u0010\u000eZO}\u0001\u001a_Xp|\u0011\u001eV\u000b'+OI\u000eg\u001cj\u001b\u001cN\r\t\"\u000f\u001c";
      c[33] = "\u0003&fk>\u0011\u0014{~b[\u0015\u00037Fs?\u0007\u0003Kuda\u0007S1#we\u0011n";
      c[34] = "\u001cY\u001c\u0012\u0007}\u0017\u0005\u0001wƾ\u001e\u0005\u000f\u001a\n\u0005gM\u0011\u0014w";
      c[35] = "\u000ea3+D;Jr+iy9Um!\u001e\u001e;Nc83\u0014'26&>Hg\u000fqf,\u0019]\f788\u0014b\nc6hycNui3\u0006 N43U";
      c[36] = "\u0007\u00160Xx~\u001d\u001caZG\u007f\r\u0018h\t\u0010(SK5e(q\u000fNjZ'h\u000b\u0004";
      c[37] = "S\u0014w\n\u001c&WO4\u001dd=\u0017hm\u0005\t:\u0010Nq\n*!\bM\u000bK^7\u0005\u0017r\u000b\u001am\u000b)";
      c[38] = "E\r36=@F\b,'AHCO\r1%TH3*4\"TNJb*,)";
      c[39] = "\u001f+BN\u001b\u0004\u001bo@\tbϘ% \u0019\u0014\u0010W\u001f|\u001e\f\f";
      c[40] = "uxI;I)q<K|0ɋO+LjN+%#\u0010hB";
      c[41] = "EDsb\u0003JA\u0000q%zǦ\u007f\u0017v3\u0004H\u0015\u001f*1\b";
      c[42] = "\u0000\n<^Y5A\u0000=\u0013<Þ;YzY\u0002tY]>[E";
      c[43] = "UR\u0006Fm6\u0011A\u001e\u0004P1\u0012r\u000b^,9\b_\u0001B\u001d5\u0011E\u001d8l/\u0002\bV\u0005+o\u0010Yl\bj;\u0000\u0007\u0015H.a\u000e9";
      c[44] = ".\"}\t.ny\u007fr\tK$)faIK`8b<S4#8#f5";
      c[45] = "/]\nM@<x\u0000\u0005M%p$\t\u0018\n}e>\u0019\u0016\u001d%u)\u0001\u0006\u001a\\=7\u000f{A\u001fg,\\\u0002\u0001[=\"b";
      c[46] = "q\b'PM9zT:5өZh^!HO# @/5";
      c[47] = ")v2^+\u0016h|3\u0013NG\u0012#tX)\u0015\"v'\\2..%t\u0005u\u001e{vp\u001eN";
      c[48] = "!\u001fL{?\\,\u0004\u0018{FG&\u0018\u000b(\u0001WOLL./\u00076\f\bt!9!\u001fL{?\\,\u0004\u0018{F";
      c[49] = "]\n{T\u0016D^Sy\u000f|!;w\u000b(|@W\u0003z\u0006BC\u000e\u0001!";
      c[50] = "\u0018I`$t;\u001c\rbc\rκ\"C%end\\J$j`";
      c[51] = "\\?m\r\u000b3S&iGmi^#nQ\u0001[\tn6\bmu_<s]\u0014=A2\u000eO\u0001oN4w\u0007\u001fa3&bU\u0010gJn|[mlH95\u0006\t~\f>w6\f0\f&s]\u00120Ce\u000e\b\u0011s\u00039qK\u00112Y_";
      c[52] = "V\u000eq\u0014!gDJvV\u0011mW\u0018sCF<\tD+/qxPN'Kc<W\f";
      c[53] = "$v}c\u001a\u0018'/\u007f8paP\bDa@\u001f&,zb\u0019\u001d}";
      c[54] = "\u0004\u001e($@\u0007\u0002\u001a6+9\u0006\r!;*\u0005^YN! T\\";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4]);
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = f[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               c[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     c[var4] = var13;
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
               var12 = f(1509516180126084L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = f[var4];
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
               c[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(1509516180126084L, 0L);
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
                     c[var4] = var19;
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
               var23 = f(1509516180126084L, 0L);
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
         if (var8 != 235 && var8 != 'q' && var8 != 217 && var8 != 'L') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 198) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'g') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 235) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'q') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 217) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_D3C10E" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
