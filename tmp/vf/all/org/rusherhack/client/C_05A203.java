package org.rusherhack.client;

import it.unimi.dsi.fastutil.ints.Int2IntMap;
import it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_1657;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.world.EventEntity$Remove;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.client.impl.events.game.C_C02A9B;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.local.LocalAccess;

public final class C_05A203 implements Globals {
   public static final C_05A203 ճ;
   private final Int2IntMap ӹ = new Int2IntOpenHashMap();
   private static final long a = C_D10D50.a(6724085470375077587L, 2153551942325897322L, MethodHandles.lookup().lookupClass()).a(6129585678242L);
   private static final long b;
   private static final Object[] c = new Object[40];
   private static final String[] d = new String[40];

   @Subscribe(
      priority = 1000
   )
   private void ͱ(EventEntity$Remove var1) {
      long var2 = a ^ 59164172828929L;
      long var10001 = -2926815257510249161L;
      Int2IntMap var6 = this.ӹ;
      long var10002 = -2926719562596804654L;
      class_1297 var7 = var1.getEntity();
      var10002 = -2923529796438721612L;
      int var8 = var7.method_5628();
      var10002 = -2923805163061700377L;
      var6.remove(var8);
   }

   static {
      b();
      long var0 = a ^ 94810230127711L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = -9221476919518039749L;
      byte[] var6 = var2.doFinal(
         new byte[]{
            (byte)((int)(var4 >>> 56)),
            (byte)((int)(var4 >>> 48)),
            (byte)((int)(var4 >>> 40)),
            (byte)((int)(var4 >>> 32)),
            (byte)((int)(var4 >>> 24)),
            (byte)((int)(var4 >>> 16)),
            (byte)((int)(var4 >>> 8)),
            (byte)((int)var4)
         }
      );
      long var7 = ((long)var6[0] & 255L) << 56
         | ((long)var6[1] & 255L) << 48
         | ((long)var6[2] & 255L) << 40
         | ((long)var6[3] & 255L) << 32
         | ((long)var6[4] & 255L) << 24
         | ((long)var6[5] & 255L) << 16
         | ((long)var6[6] & 255L) << 8
         | (long)var6[7] & 255L;
      byte var10001 = -1;
      b = var7;
      ճ = new C_05A203();
   }

   public int ģ(class_1297 var1) {
      long var2 = a ^ 89169251086966L;
      long var10001 = -6622901891164533184L;
      Int2IntMap var6 = this.ӹ;
      long var10002 = -6621718662636664637L;
      int var7 = var1.method_5628();
      int var8 = 3 >> 2;
      boolean var10004 = true;
      long var10003 = -6621836569081805818L;
      return var6.getOrDefault(var7, var8);
   }

   @Subscribe(
      priority = 1000
   )
   private void ӳ(C_C02A9B var1) {
      long var2 = a ^ 92410138061961L;
      long var10001 = 8856817689752686783L;
      Int2IntMap var6 = this.ӹ;
      long var10002 = 8857098240573308888L;
      int var7 = var1.ɋ();
      long var10004 = 8855243002777832021L;
      class_1657 var10003 = var1.Ä();
      var10004 = 8857325654612702052L;
      int var8 = this.ģ((class_1297)var10003);
      int var10005 = 5 >> 2;
      int var9 = var8 + (5 >> 2);
      long var10 = 8857218006359811651L;
      var6.put(var7, var9);
   }

   @Subscribe(
      priority = 1000
   )
   private void ѓ(EventPacket$Receive param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/C_05A203.a J
      // 03: ldc2_w 98459886646210
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -1899741114960822981
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/C_A5B9D1.Վ ()I
      // 11: istore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 0
      // 18: ldc2_w -1899990529043910503
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 21: dup
      // 22: astore 5
      // 24: iload 4
      // 26: ifne 51
      // 29: instanceof net/minecraft/class_2663
      // 2c: ifeq fe
      // 2f: goto 3f
      // 32: ldc2_w -1896219578328173205
      // 35: lload 2
      // 36: pop2
      // 37: pop2
      // 38: checkcast net/minecraft/class_151
      // 3b: invokestatic org/rusherhack/client/C_05A203.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3e: athrow
      // 3f: aload 5
      // 41: goto 51
      // 44: ldc2_w -1896219578328173205
      // 47: lload 2
      // 48: pop2
      // 49: pop2
      // 4a: checkcast net/minecraft/class_151
      // 4d: invokestatic org/rusherhack/client/C_05A203.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 50: athrow
      // 51: checkcast net/minecraft/class_2663
      // 54: dup
      // 55: astore 0
      // 56: iload 4
      // 58: ifne 8f
      // 5b: ldc2_w -1900300435370870566
      // 5e: lload 2
      // 5f: pop2
      // 60: pop2
      // 61: invokevirtual net/minecraft/class_2663.method_11470 ()B
      // 64: getstatic org/rusherhack/client/C_05A203.b J
      // 67: l2i
      // 68: bipush 1
      // 69: dup
      // 6a: pop2
      // 6b: if_icmpne fe
      // 6e: goto 7e
      // 71: ldc2_w -1896219578328173205
      // 74: lload 2
      // 75: pop2
      // 76: pop2
      // 77: checkcast net/minecraft/class_151
      // 7a: invokestatic org/rusherhack/client/C_05A203.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7d: athrow
      // 7e: aload 0
      // 7f: goto 8f
      // 82: ldc2_w -1896219578328173205
      // 85: lload 2
      // 86: pop2
      // 87: pop2
      // 88: checkcast net/minecraft/class_151
      // 8b: invokestatic org/rusherhack/client/C_05A203.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8e: athrow
      // 8f: ldc2_w -1896101806003494795
      // 92: lload 2
      // 93: pop2
      // 94: pop2
      // 95: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 98: ldc2_w -1900412600308853323
      // 9b: lload 2
      // 9c: pop2
      // 9d: pop2
      // 9e: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // a1: ldc2_w -1896501198762309795
      // a4: lload 2
      // a5: pop2
      // a6: pop2
      // a7: checkcast net/minecraft/class_1937
      // aa: invokevirtual net/minecraft/class_2663.method_11469 (Lnet/minecraft/class_1937;)Lnet/minecraft/class_1297;
      // ad: dup
      // ae: astore 5
      // b0: iload 4
      // b2: ifne dd
      // b5: instanceof net/minecraft/class_1657
      // b8: ifeq fe
      // bb: goto cb
      // be: ldc2_w -1896219578328173205
      // c1: lload 2
      // c2: pop2
      // c3: pop2
      // c4: checkcast net/minecraft/class_151
      // c7: invokestatic org/rusherhack/client/C_05A203.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // ca: athrow
      // cb: aload 5
      // cd: goto dd
      // d0: ldc2_w -1896219578328173205
      // d3: lload 2
      // d4: pop2
      // d5: pop2
      // d6: checkcast net/minecraft/class_151
      // d9: invokestatic org/rusherhack/client/C_05A203.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // dc: athrow
      // dd: checkcast net/minecraft/class_1657
      // e0: astore 0
      // e1: ldc2_w -1896566685897344100
      // e4: lload 2
      // e5: pop2
      // e6: pop2
      // e7: getstatic org/rusherhack/client/C_D4316F.Վ Lorg/rusherhack/core/event/EventBus;
      // ea: new org/rusherhack/client/impl/events/game/C_C02A9B
      // ed: dup
      // ee: aload 0
      // ef: invokespecial org/rusherhack/client/impl/events/game/C_C02A9B.<init> (Lnet/minecraft/class_1657;)V
      // f2: ldc2_w -1900204738585028201
      // f5: lload 2
      // f6: pop2
      // f7: pop2
      // f8: checkcast org/rusherhack/core/event/type/Event
      // fb: invokevirtual org/rusherhack/core/event/EventBus.post (Lorg/rusherhack/core/event/type/Event;)V
      // fe: return
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (d[var4] != null) {
         return var4;
      } else {
         Object var5 = c[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 40;
               case 1 -> 21;
               case 2 -> 58;
               case 3 -> 15;
               case 4 -> 20;
               case 5 -> 4;
               case 6 -> 45;
               case 7 -> 0;
               case 8 -> 27;
               case 9 -> 29;
               case 10 -> 31;
               case 11 -> 12;
               case 12 -> 1;
               case 13 -> 38;
               case 14 -> 33;
               case 15 -> 63;
               case 16 -> 9;
               case 17 -> 48;
               case 18 -> 18;
               case 19 -> 47;
               case 20 -> 11;
               case 21 -> 43;
               case 22 -> 49;
               case 23 -> 42;
               case 24 -> 3;
               case 25 -> 53;
               case 26 -> 55;
               case 27 -> 2;
               case 28 -> 13;
               case 29 -> 46;
               case 30 -> 22;
               case 31 -> 30;
               case 32 -> 25;
               case 33 -> 62;
               case 34 -> 50;
               case 35 -> 6;
               case 36 -> 52;
               case 37 -> 26;
               case 38 -> 28;
               case 39 -> 56;
               case 40 -> 60;
               case 41 -> 5;
               case 42 -> 35;
               case 43 -> 34;
               case 44 -> 8;
               case 45 -> 37;
               case 46 -> 23;
               case 47 -> 19;
               case 48 -> 44;
               case 49 -> 36;
               case 50 -> 17;
               case 51 -> 41;
               case 52 -> 61;
               case 53 -> 54;
               case 54 -> 32;
               case 55 -> 59;
               case 56 -> 51;
               case 57 -> 57;
               case 58 -> 10;
               case 59 -> 16;
               case 60 -> 7;
               case 61 -> 24;
               case 62 -> 39;
               default -> 14;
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

            d[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      c[0] = "x ?TX\u000ed:=\bB\u001at9v\u0019F\u0012r<,TѬ";
      c[1] = int.class;
      d[1] = "java/lang/Integer";
      c[2] = "\u0016RLJ2\u0014\nHN\u0016(\u0000\u001aK\u0005\u0007/\u0013\u001c\u000eN\u0012%\u000f\r\u000en\u0012%\u000f\rb^\u0017";
      c[3] = "p\u0000!q;1l\u001a#-!%|\u0019h<&6z\\#),*k\\2&9!170:'0";
      c[4] = void.class;
      d[4] = "java/lang/Void";
      c[5] = ",nS4]D0tQhGP w\u001ayCX&r@4NA*2QlJ_7o\u001atJE4sFq\u0001t5yZn\u007fP wQn";
      c[6] = "R\u0013Z\u0002x8R\u0013M^t7HXM@t\"O)\u001c\u0019,g";
      c[7] = "sZ\u0011?a\u000esZ\u0006cm\u0001i\u0011\u0006}m\u0014n`V <";
      c[8] = "SS\u001bm(3SS\f1$<I\u0018\f/$)NiYp}";
      c[9] = "!\u0019wx}/!\u0019`$q ;R`:q5<#1`&u";
      c[10] = byte.class;
      d[10] = "java/lang/Byte";
      c[11] = "s\u000b3\u007f\u00182o\u00111#\u0002&\u007f\u0012z2\u0006.y\u0017 \u007fɸ";
      c[12] = "5=j3L\u00145=}o@\u001b/v}q@\u000e(\u0007/(\u0010";
      c[13] = "\u0005\u000f\u0000u\u0004t\u0019\u0015\u0002)\u001e`\t\u0016I8\u001ah\u000f\u0013\u0013u\u0017q\u0003S 7\u0019c\u000b\u0011\u0014";
      c[14] = "s680\u0018Uo,:l\u0002A\u007f/q}\u0006Iy*+0е";
      c[15] = "\u0019fENsT\u0019fR\u0012\u007f[\u0003-R\f\u007fN\u0004\\\u0000Y-\n";
      c[16] = "?\u001e)Q%(?\u001e>\r)'%U>\u0013)2\"$lMqv";
      c[17] = "\u00179\u0004d\u007f:\u0013$\u0004ub:P+Kbe&\n$F?x=\n>\u0004X\u007f'L\u0004De\\2\u000e";
      c[18] = "\\\u00168>V8@\f:bL,P\u000fqsH$V\n+>M C\bquR(]\u0010,>C,^\u0001qĮ";
      c[19] = "F\u0002*\u001dc\u0013F\u0002=Ao\u001c\\I=_o\t[8o\u0005;M";
      c[20] = "$${\u001fjJ8>yCp^(=2RtV.8h\u001fyO\"xyG}Q?%2FwM'22tnZ%\"Y_lV?/";
      c[21] = "b_UNj<iPD\u0001\u000b2b[@[";
      c[22] = "\u0010s\u0006\u0006DYEm\f\t9Ӊ/\u007fNFKB\u0015~\u0011M\u0003";
      c[23] = "\u001d`\u0017o(\u000fJsHS՟tC2\u000f=\"\u001b\u001emM2\u0019";
      c[24] = "uY:\u001dTw/S2\u0019kk+F6&Q-.\u00027@\u0007)(\u0004J\u001d\u0004w6\u0007t\u001e\u001bs-=";
      c[25] = ":\u000f\t\u0015\u0019ZoR\u001f\rpJ:N#\b\fD+Cn\u0004@Tn\u0002\u0015\u0002N\u001c<2";
      c[26] = "nQa0\rxj_5n`ə\u0005\u001acq\u000e!jG<3\u0001\u001a";
      c[27] = "c\u0001\u000bftc([\u0013p\u000bp5\u001f4i`|5\u001fl<v'3\u000e\u0014\u007fvg`c";
      c[28] = "iX-d\bBh\u0007&,r\u0000\u007f\u0014\u001c/N\u0005lSsr\u0011Gch%*\u000f\u00169\u0007xuM\u0019\u0002Q k\u001cCm\f\u007f)\u0013x";
      c[29] = "PS\u0003e=\u0014\u001f\u000fCeB\u001a\f\u000f\u001f1\u0015MSRD]\u007f\fP\u001aD3#JV\u001e";
      c[30] = "e\rh[.90\u0013bTSųZ\u0000 [jh!\u0006.\u00138XcVmDh7>\t/KS";
      c[31] = "Ky$$KqMn!)w/\u0018h<\"\u001b\u001dL-`zOJJw\"+\b.\u001ao.(w";
      c[32] = "#r<$\u0005R'|hzhüHlm%\u0013\u0000xg\u007f(\u00110";
      c[33] = "I8 z\u0002K\u001c&*u\u007fCvo&6\u0005TH 1z\u001a*F!eq\u0001\u0014\t6)n\u007f";
      c[34] = "\u0010k#3\u001dNAe8\"`BJ\u0006yb\u0018\u001f^f6>X\u001f";
      c[35] = "v\f$\u001a\nnwS/Rp.pYr\u0016\u001dT$\u0000h\u0006K;y_*\tpm!A{S\u001f0~\u0003th";
      c[36] = "C+}O\u0011UL !] թ*)\u007fQ\u001b\u0010NsuY\u001f";
      c[37] = "L\u001c1*/cJ\u000b4'\u0013=\u001f\r),\u007f\u000fKHuu\"X\u001b\u0000$!t&\u0003\n 0\u00132B\u0000p{h4LH\"K";
      c[38] = "\u00109ZT~S\u0011fQ\u001c\u0004\u0006\u0016u,\\H\u0004\u0015`\u0016BxiB5\u0016H?\u0006\u001fjTG\u0004PGt\u0005\u001dk\r\u00186\n&=U\u0006gPI`\nDhk";
      c[39] = "\"R\u0012_s1$\\Z\rC/%\u001e\u0003\u0001/\u001du\\YVCst\u001f\r],.+]\u0002f";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4]);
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
         String var6 = d[var4];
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
               var12 = f(1536802820684158L, 0L);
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
         String var6 = d[var4];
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
               var23 = f(1536802820684158L, 0L);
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
               var23 = f(1536802820684158L, 0L);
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
         if (var8 != 186 && var8 != 's' && var8 != 240 && var8 != 218) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'y') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'U') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 186) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 's') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 240) {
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
         throw new RuntimeException("org/rusherhack/client/C_05A203" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
