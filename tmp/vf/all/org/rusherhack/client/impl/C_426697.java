package org.rusherhack.client.impl;

import java.awt.Color;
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
import net.minecraft.class_151;
import org.rusherhack.client.C_D4316F;
import org.rusherhack.client.api.events.client.screen.EventScreen$Initialize;
import org.rusherhack.client.api.events.internal.EventRusherHack$PostInit;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.theme.ITheme;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.local.LocalAccess;

public final class C_426697 extends ҿ<C_5AFF98> {
   private final List<C_5AFF98> Ċ;
   private static final long b = C_D10D50.a(155867260159610878L, -2899512548909487705L, MethodHandles.lookup().lookupClass()).a(174575365667124L);
   private static final Object[] f = new Object[51];
   private static final String[] n = new String[51];

   @Subscribe
   private void ӆ(EventScreen$Initialize var1) {
      long var2 = b ^ 140270755172784L;
      long var10001 = -2784919905479824776L;
      var10001 = -2785412272010307077L;
      super.Ǉ.restart();
      int var10002 = 5 >> 2;
      int var10004 = 3 >> 2;
      boolean var10006 = true;
      long var10005 = -2786378335043297748L;
      this.ӣ((boolean)var10004);
      boolean var5 = true;
      long var10003 = -2786378335043297748L;
      this.ӣ((boolean)var10002);
   }

   @Subscribe
   private void Ѕ(EventRusherHack$PostInit var1) {
      long var2 = b ^ 64477852144424L;
      C_426697 var6 = this;
      long var10000 = 2002866052365879096L;
      long var10001 = 2003962866958636897L;
      C_00B3D6 var7 = C_D4316F.π.ę();
      var10001 = 2003958029713448443L;
      Iterable var8 = var7.getFeatures();
      var10001 = 2003600697597562326L;
      Iterator var5;
      Iterator var9 = var5 = var8.iterator();

      while (true) {
         var10001 = 2003803274564106176L;
         if (!var9.hasNext()) {
            return;
         }

         var10001 = 2003832504492214494L;
         Window var4 = (Window)var5.next();
         var9 = var5;
         long var10002 = 1999876333555566020L;
         List var14 = var6.Ċ;
         C_5AFF98 var15 = new C_5AFF98(var6, var6, var4);
         long var10003 = 2002986791211705790L;
         var14.add(var15);
      }
   }

   @Override
   public List<C_5AFF98> ϵ() {
      long var1 = b ^ 117234463119581L;
      long var10001 = -8055342321921372623L;
      return this.Ċ;
   }

   public C_426697(int var1) {
      long var2 = b ^ 57374059961333L;
      super(var1);
      this.Ċ = new ArrayList<>();
      long var6 = -7849699793940434654L;
      long var10002 = -7846116402314308586L;
      C_D4316F.Վ.subscribe(this);
   }

   private double ա() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_426697.b J
      // 03: ldc2_w 11873531352203
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 8
      // 0b: ldc2_w 6658682570919066434
      // 0e: lload 1
      // 0f: pop2
      // 10: pop2
      // 11: invokestatic org/rusherhack/client/impl/C_75C3F6.l ()[I
      // 14: aload 8
      // 16: ldc2_w 6660415586713190357
      // 19: lload 1
      // 1a: pop2
      // 1b: pop2
      // 1c: invokevirtual org/rusherhack/client/impl/C_426697.ĵ ()D
      // 1f: ldc2_w 4.0
      // 22: dadd
      // 23: aload 8
      // 25: dup_x2
      // 26: ldc2_w 6659915104535002064
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: getfield org/rusherhack/client/impl/C_399573.e I
      // 2f: bipush 2
      // 30: bipush 1
      // 31: dup
      // 32: pop2
      // 33: imul
      // 34: i2d
      // 35: dadd
      // 36: dstore 4
      // 38: dconst_0
      // 39: dstore 6
      // 3b: ldc2_w 6657389546166878823
      // 3e: lload 1
      // 3f: pop2
      // 40: pop2
      // 41: getfield org/rusherhack/client/impl/C_426697.Ċ Ljava/util/List;
      // 44: ldc2_w 6660170259443622430
      // 47: lload 1
      // 48: pop2
      // 49: pop2
      // 4a: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 4f: astore 0
      // 50: astore 3
      // 51: aload 0
      // 52: ldc2_w 6660190662300741731
      // 55: lload 1
      // 56: pop2
      // 57: pop2
      // 58: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 5d: ifeq dd
      // 60: aload 0
      // 61: ldc2_w 6659763245987172221
      // 64: lload 1
      // 65: pop2
      // 66: pop2
      // 67: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 6c: checkcast org/rusherhack/client/impl/C_5AFF98
      // 6f: astore 9
      // 71: aload 8
      // 73: ldc2_w 6660075854044758251
      // 76: lload 1
      // 77: pop2
      // 78: pop2
      // 79: invokeinterface org/rusherhack/client/api/render/IRenderable2D.getFontRenderer ()Lorg/rusherhack/client/api/render/font/IFontRenderer; 1
      // 7e: aload 9
      // 80: ldc2_w 6660495823803640387
      // 83: lload 1
      // 84: pop2
      // 85: pop2
      // 86: getfield org/rusherhack/client/impl/C_5AFF98.І Lorg/rusherhack/client/api/feature/window/Window;
      // 89: ldc2_w 6660279923078581832
      // 8c: lload 1
      // 8d: pop2
      // 8e: pop2
      // 8f: invokevirtual org/rusherhack/client/api/feature/window/Window.getDisplayName ()Ljava/lang/String;
      // 92: ldc2_w 6657343945410115428
      // 95: lload 1
      // 96: pop2
      // 97: pop2
      // 98: checkcast java/lang/String
      // 9b: invokeinterface org/rusherhack/client/api/render/font/IFontRenderer.getStringWidth (Ljava/lang/String;)D 2
      // a0: ldc2_w 0.8
      // a3: dmul
      // a4: dup2
      // a5: dstore 10
      // a7: aload 3
      // a8: ifnull d7
      // ab: dload 6
      // ad: aload 3
      // ae: ifnull e3
      // b1: goto c1
      // b4: ldc2_w 6658640739496809302
      // b7: lload 1
      // b8: pop2
      // b9: pop2
      // ba: checkcast net/minecraft/class_151
      // bd: invokestatic org/rusherhack/client/impl/C_426697.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // c0: athrow
      // c1: dcmpl
      // c2: ifle 51
      // c5: goto d5
      // c8: ldc2_w 6658640739496809302
      // cb: lload 1
      // cc: pop2
      // cd: pop2
      // ce: checkcast net/minecraft/class_151
      // d1: invokestatic org/rusherhack/client/impl/C_426697.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // d4: athrow
      // d5: dload 10
      // d7: dstore 6
      // d9: aload 3
      // da: ifnonnull 51
      // dd: dload 4
      // df: dload 6
      // e1: dadd
      // e2: dup2
      // e3: dstore 4
      // e5: dreturn
   }

   @Override
   public Color þ() {
      long var1 = b ^ 117131317428748L;
      long var10000 = 5399759000711288348L;
      long var10001 = 5396513610262647222L;
      C_B4FC8B var3 = C_D4316F.π.Է();
      var10001 = 5397736133706148397L;
      ITheme var4 = var3.getWindowsTheme();
      var10001 = 5397604864456353868L;
      return var4.getPrimaryColor();
   }

   private double ĵ() {
      return 18.0;
   }

   static {
      c();
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (n[var4] != null) {
         return var4;
      } else {
         Object var5 = f[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 48;
               case 1 -> 60;
               case 2 -> 1;
               case 3 -> 6;
               case 4 -> 10;
               case 5 -> 16;
               case 6 -> 25;
               case 7 -> 53;
               case 8 -> 40;
               case 9 -> 2;
               case 10 -> 21;
               case 11 -> 44;
               case 12 -> 28;
               case 13 -> 47;
               case 14 -> 9;
               case 15 -> 56;
               case 16 -> 4;
               case 17 -> 34;
               case 18 -> 14;
               case 19 -> 24;
               case 20 -> 58;
               case 21 -> 13;
               case 22 -> 30;
               case 23 -> 35;
               case 24 -> 52;
               case 25 -> 8;
               case 26 -> 49;
               case 27 -> 42;
               case 28 -> 12;
               case 29 -> 15;
               case 30 -> 32;
               case 31 -> 50;
               case 32 -> 38;
               case 33 -> 7;
               case 34 -> 27;
               case 35 -> 23;
               case 36 -> 39;
               case 37 -> 63;
               case 38 -> 33;
               case 39 -> 36;
               case 40 -> 46;
               case 41 -> 51;
               case 42 -> 55;
               case 43 -> 61;
               case 44 -> 41;
               case 45 -> 3;
               case 46 -> 19;
               case 47 -> 31;
               case 48 -> 18;
               case 49 -> 22;
               case 50 -> 59;
               case 51 -> 29;
               case 52 -> 0;
               case 53 -> 26;
               case 54 -> 54;
               case 55 -> 20;
               case 56 -> 11;
               case 57 -> 43;
               case 58 -> 37;
               case 59 -> 62;
               case 60 -> 17;
               case 61 -> 5;
               case 62 -> 45;
               default -> 57;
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

            n[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      f[0] = ">\f s\u001b.\"\u0016\"/\u0001:2\u0015i>\u000524\u00103s\u00006!\u0012iү";
      f[1] = "1GXJCN-]Z\u0016YZ=^\u0011\u0007^I;\u001b^\nXV?AV\u000b_\u0015\u001f[V\tPO7ZQ";
      f[2] = boolean.class;
      n[2] = "java/lang/Boolean";
      f[3] = void.class;
      n[3] = "java/lang/Void";
      f[4] = "B qb7N^:s>-ZN98/)RH<bb,V]>8ӳ";
      f[5] = int.class;
      n[5] = "java/lang/Integer";
      f[6] = "vV~RPejL|\u000eJqzO7\u001fNy|JmRK}iH7£";
      f[7] = double.class;
      n[7] = "java/lang/Double";
      f[8] = "7d;r\u0019\u001b+~9.\u0003\u000f;}r?\u0007\u0007=x(r\u0002\u0003(zrѲ";
      f[9] = "\u001b8\u0000S\u00104\u0007\"\u0002\u000f\n \u0017!I\u001e\u000e(\u0011$\u0013S\u00031\u001dd\u0001\u0018\u00035\u00018\u0002S\u0015(\u001a.\b\nL\u0016\u001d$\u0003\u0012\u0015";
      f[10] = ".s4X[j2i6\u0004A~\"j}\u0015Ev$o'XHo(/!\u0013G{$s}\u0010Fq5/\u001a0Fq5S6\u0018Mz3d!";
      f[11] = "6'LK\u0005k=(]\u0004xs./TM";
      f[12] = "x\u000eX&\u000b{f\u0006Biiga\u001b";
      f[13] = "\ts.v\u0004y\u0017{49cx\u0006`9cE~";
      f[14] = "v@=\u001b~.}O,T\u001f vD(\u000e";
      f[15] = "\n:\u0012w%}\u0016 \u0010+?i\u0006#[:;a\u0000&\u0001w6x\ff\u0007<9l\u0000:[\u0010\u0005m\u000b,\u0010+6j\t-G\u001d";
      f[16] = "G@2\u0000\u0005\u001cG@%\\\t\u0013]\u000b%B\t\u0006Zzw\u001bY";
      f[17] = "\u0002\u0012\u0003U]n\u001e\b\u0001\tGz\u000e\u000bJ\u0018Cr\b\u000e\u0010UFv\u001d\fJГ";
      f[18] = "H~";
      f[19] = "J\u0014(\"R/V\u000e*~H;F\raoL3@\b;\"ѿ";
      f[20] = "C,P[EP_6R\u0007_DO5\u0019\u0016[LI0C[^H\\2\u0019ӕ";
      f[21] = "`v@0d\u0011|lBl~\u0005lo\t}z\rjjS0w\u0014f*Rw8\u0010gaJ{8-[lBss";
      f[22] = "q:7Z\u001c3l/ox]>t)";
      f[23] = "T\u0006IP\u000b7H\u001cK\f\u0011#X\u001f\u0000\u001d\u00160^ZK\b\u001c,OZk\b\u001c,O6[\r";
      f[24] = "z1 \u0004I\u0004f+\"XS\u0010v(iIW\u0018p-3\u0004R\u001ce/iǛ";
      f[25] = "FCmj}RML|%\u001aJIPzi?[";
      f[26] = "\u007f\u001f}D\u000bCqCmyƤ,'\u0013uG\u0016\u001c{\b&\u0001";
      f[27] = ")=Y^\t5~#\u0003\u001di,;7I\b\u00136,02\nQ(<mH\tTf']\b\u0002X&=%\u000e[U5F";
      f[28] = "P\u001b'\u0016mYGMu\u0014\tԗ<\u0019(H7WR\u0017:Y4(";
      f[29] = "5\"^;\u0007-i9\r}zga2@l\u0000a\fpWgD`<,L4\u0002\u001d";
      f[30] = "X8\u0012?M*\u0002`\u0002.=8\nx93G6\u0001k=.Q+\u0007\u0004Rw\u0001l\u001a~_,E:g9\u000btV,\u001bzZ>AW";
      f[31] = "h]s/\u0007\u0010dQ~.?ŴT\u0004y,M\u0007,_}<A";
      f[32] = "T\u0015lN\u0007X\u0002Kg_~\u0007\b\n+3\u0017Y\u001a\u0000gI\u0014\\T\u001bW";
      f[33] = ",Ccu\u0015O9IkeuJ.EKb\u001cY>ChtuE%Y=`\u000bI$Sa\u000f";
      f[34] = "P&}m\u0012rGp/ovĒ<&j5\fcV3`=\u001c\u0003";
      f[35] = ";oVkz\u001f<$Xc\u001e\u001e\u0000mC<\"\u000ezn\u00156}";
      f[36] = "7l~lw\u0003;mt0\u0018\u001c+gd=d\u001a-\n/;#\u0000.3ye(\u0011W";
      f[37] = "<lj,\u007f\u0016>ge+\u0007\u00028pB6a\u0011\u000faj=j\u00178v\fn;\u001d%|q4c\r4\f";
      f[38] = "<$HHDKg XD5Rp3^SITv^\u0015U\u000eNugC\u000b\u0005_\f";
      f[39] = "|(5mZk*v>|#2$<H}S.M~u I#6$er\u0012R";
      f[40] = "uPd\u0017b :Xw\u0013\u0007p&EB\b|g/P\u007f/nz&9>Q;$6C3\n\u007frK";
      f[41] = "Sq(*NoD'z(*\u0558?q%\u007f\u0017~]&;%T";
      f[42] = "Pl6\u0013t@\\`;\u0012Lěl8/G']\u0010{~\r0&";
      f[43] = "0}*XVPb{\"\u0013&ѯ\u000e{,BX\u000414$Q\\";
      f[44] = "/Ay*59tEi&D(sW\u00151|>e\u000bo2yp~;,#t+n@v3&p\u001f";
      f[45] = "@\"\u0016Q~\nK&\u0010\u0004\u001b\u001aCb!\u0014z\u0010Gd\b%|\u0011Idy\u0000eHKb\tS%L^\u001e";
      f[46] = "AU9\u0006o\u000bO\t);Ӥd\u0019IcQ~\u001fCY1\n\u000f^A\u0003\"@wX\u0018\u000e1;";
      f[47] = ":\u0000-8\\^4\u0012<;#_:\u001e\u0012gE\\0\u001d6ZC]2\u000fMh\u001f_h\u00072c\u001bY=b";
      f[48] = "6&|AR\u0018:*q@j\u0017\n%fJ\u0000\u0005nr0VS~`%hD\u0011\u001a7st\u0017j";
      f[49] = "\\CG4_2H\bF7#o6^\u0004kSa\nVXpZ\u000b";
      f[50] = "[\u0007\u000bG\u00169LQYEr\u03807\u0004\t\u0014L,F\u0013_FN";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(n[var4]);
            f[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field g(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field h(Class var0, String var1, Class var2) {
      Field var3 = g(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = h(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field o(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = n[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = g(var12, var10, var11);
            if (var13 != null) {
               f[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = h(var14[var15], var10, var11);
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
               var12 = n(1018166522657382L, 0L);
            }
         }
      }
   }

   private static Method g(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method h(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = g(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = h(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method p(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = n[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = n(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = g(var23, var10, var15, var13, var14);
            if (var26 != null) {
               f[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = n(1018166522657382L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = h(var27[var18], var10, var15, var13, var14);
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
               var23 = n(1018166522657382L, 0L);
            }
         }
      }
   }

   private static MethodHandle d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 195 && var8 != 244 && var8 != 't' && var8 != 255) {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'V') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 233) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 195) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 244) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 't') {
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

   private static Object d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = d(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_426697" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
