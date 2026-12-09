package org.rusherhack.client.impl.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import net.minecraft.class_10017;
import net.minecraft.class_1058;
import net.minecraft.class_1087;
import net.minecraft.class_11785;
import net.minecraft.class_11791;
import net.minecraft.class_12075;
import net.minecraft.class_151;
import net.minecraft.class_1921;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_3879;
import net.minecraft.class_4587;
import net.minecraft.class_5481;
import net.minecraft.class_630;
import net.minecraft.class_777;
import net.minecraft.class_811;
import net.minecraft.class_10017.class_10018;
import net.minecraft.class_10017.class_11680;
import net.minecraft.class_10444.class_10445;
import net.minecraft.class_11659.class_11660;
import net.minecraft.class_11659.class_11947;
import net.minecraft.class_11683.class_11792;
import net.minecraft.class_327.class_6415;
import org.jetbrains.annotations.Nullable;
import org.joml.Quaternionf;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public final class C_36600A implements class_11785 {
   private final class_11785 ʩ;
   private static final long a = C_D10D50.a(5000298765715147067L, -4119292274519427217L, MethodHandles.lookup().lookupClass()).a(189943043652705L);
   private static final Object[] b = new Object[54];
   private static final String[] c = new String[54];

   public void method_73484(class_4587 var1, class_1921 var2, class_1087 var3, float var4, float var5, float var6, int var7, int var8, int var9) {
      long var10 = a ^ 5284393295492L;
      a<"B">(a<"ò">(this, -2045028220877550005L, var10), var1, var2, var3, var4, var5, var6, var7, var8, var9, -2046513881433838348L, var10);
   }

   public void method_73486(class_4587 var1, class_10018 var2) {
      long var3 = a ^ 114704666942841L;
      a<"B">(a<"ò">(this, 2333978651004898742L, var3), var1, var2, 2334503710633720305L, var3);
   }

   public void method_73481(class_4587 var1, class_2680 var2, int var3, int var4, int var5) {
      long var6 = a ^ 110307905842734L;
      long var10001 = 5995691015788855009L;
      a<"B">(this.ʩ, var1, var2, var3, var4, var5, 5996307346936069786L, var6);
   }

   public void method_73488(class_4587 var1, class_10017 var2, Quaternionf var3) {
      long var4 = a ^ 33951902625555L;
      a<"B">(a<"ò">(this, 1299714572034981852L, var4), var1, var2, var3, 1301006177608592294L, var4);
   }

   public void method_74315(class_11947 var1) {
      long var2 = a ^ 12805741542611L;
      long var10001 = -9094572217810834404L;
      long var10002 = -9094649736130288185L;
      this.ʩ.method_74315(var1);
   }

   public void method_73483(class_4587 param1, class_1921 param2, class_11660 param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/render/C_36600A.a J
      // 03: ldc2_w 30842418903568
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w 5119249931842454380
      // 0c: lload 4
      // 0e: pop2
      // 0f: pop2
      // 10: invokestatic org/rusherhack/client/impl/render/C_A57604.Ԑ ()Ljava/lang/String;
      // 13: astore 6
      // 15: aload 0
      // 16: aload 3
      // 17: astore 0
      // 18: astore 3
      // 19: aload 3
      // 1a: ldc2_w 5119046211680037599
      // 1d: lload 4
      // 1f: pop2
      // 20: pop2
      // 21: getfield org/rusherhack/client/impl/render/C_36600A.ʩ Lnet/minecraft/class_11785;
      // 24: aload 1
      // 25: aload 3
      // 26: ldc2_w 5119709433844892944
      // 29: lload 4
      // 2b: pop2
      // 2c: pop2
      // 2d: getfield org/rusherhack/client/impl/render/C_36600A.Ĝ Lorg/rusherhack/client/impl/render/C_A9D0D1;
      // 30: aload 6
      // 32: ifnull 6f
      // 35: ldc2_w 5118535889332778741
      // 38: lload 4
      // 3a: pop2
      // 3b: pop2
      // 3c: getfield org/rusherhack/client/impl/render/C_A9D0D1.Љ Z
      // 3f: ifeq 81
      // 42: goto 53
      // 45: ldc2_w 5118941765310853873
      // 48: lload 4
      // 4a: pop2
      // 4b: pop2
      // 4c: checkcast net/minecraft/class_151
      // 4f: invokestatic org/rusherhack/client/impl/render/C_36600A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 52: athrow
      // 53: aload 3
      // 54: ldc2_w 5119709433844892944
      // 57: lload 4
      // 59: pop2
      // 5a: pop2
      // 5b: getfield org/rusherhack/client/impl/render/C_36600A.Ĝ Lorg/rusherhack/client/impl/render/C_A9D0D1;
      // 5e: goto 6f
      // 61: ldc2_w 5118941765310853873
      // 64: lload 4
      // 66: pop2
      // 67: pop2
      // 68: checkcast net/minecraft/class_151
      // 6b: invokestatic org/rusherhack/client/impl/render/C_36600A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6e: athrow
      // 6f: aload 2
      // 70: ldc2_w 5119357107593133871
      // 73: lload 4
      // 75: pop2
      // 76: pop2
      // 77: checkcast net/minecraft/class_1921
      // 7a: invokevirtual org/rusherhack/client/impl/render/C_A9D0D1.Ƹ (Lnet/minecraft/class_1921;)Lnet/minecraft/class_1921;
      // 7d: aload 0
      // 7e: goto 83
      // 81: aload 2
      // 82: aload 0
      // 83: ldc2_w 5118675956810983273
      // 86: lload 4
      // 88: pop2
      // 89: pop2
      // 8a: checkcast net/minecraft/class_11659$class_11660
      // 8d: checkcast net/minecraft/class_1921
      // 90: checkcast net/minecraft/class_4587
      // 93: invokeinterface net/minecraft/class_11785.method_73483 (Lnet/minecraft/class_4587;Lnet/minecraft/class_1921;Lnet/minecraft/class_11659$class_11660;)V 4
      // 98: return
   }

   public void method_73482(class_4587 var1, @Nullable class_243 var2, int var3, class_2561 var4, boolean var5, int var6, double var7, class_12075 var9) {
      long var10 = a ^ 29341668373793L;
      a<"B">(a<"ò">(this, 593217081729295854L, var10), var1, var2, var3, var4, var5, var6, var7, var9, 592389809357655517L, var10);
   }

   public <S> void method_73490(
      class_3879<? super S> var1,
      S var2,
      class_4587 var3,
      class_1921 var4,
      int var5,
      int var6,
      int var7,
      @Nullable class_1058 var8,
      int var9,
      @Nullable class_11792 var10
   ) {
      long var11 = a ^ 130929244366865L;
      C_A9D0D1 var15 = a<"ò">(this, -7706301611575912687L, var11);
      long var10002 = -7706808566202844962L;
      a<"B">(var15, this.ʩ, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, -7707324298085353486L, var11);
   }

   public void method_73478(class_4587 var1, float var2, float var3, class_5481 var4, boolean var5, class_6415 var6, int var7, int var8, int var9, int var10) {
      long var11 = a ^ 21093402655593L;
      a<"B">(a<"ò">(this, -4146814381715952730L, var11), var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, -4146360751966427305L, var11);
   }

   public void method_73479(class_4587 var1, float var2, List<class_11680> var3) {
      long var4 = a ^ 130508741089580L;
      long var10001 = 7221218362187336163L;
      long var10004 = 7221133950268327733L;
      this.ʩ.method_73479(var1, var2, (class_4587)var3);
   }

   public void method_73494(
      class_630 var1,
      class_4587 var2,
      class_1921 var3,
      int var4,
      int var5,
      @Nullable class_1058 var6,
      boolean var7,
      boolean var8,
      int var9,
      @Nullable class_11792 var10,
      int var11
   ) {
      long var12 = a ^ 68684393333475L;
      C_A9D0D1 var16 = a<"ò">(this, -4611687255004971549L, var12);
      long var10002 = -4613477043406990804L;
      a<"B">(var16, this.ʩ, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, -4613665639468062071L, var12);
   }

   public void method_73480(class_4587 var1, class_811 var2, int var3, int var4, int var5, int[] var6, List<class_777> var7, class_1921 var8, class_10445 var9) {
      long var10 = a ^ 97907668878117L;
      long var10002 = 9095469818369653797L;
      var10002 = 9097205752044475370L;
      a<"B">(this.Ĝ, this.ʩ, var1, var2, var3, var4, var5, var6, var7, var8, var9, 9095358263165301403L, var10);
   }

   private C_36600A(C_A9D0D1 var1, class_11785 var2) {
      this.Ĝ = var1;
      this.ʩ = var2;
   }

   public void method_73485(class_4587 var1, class_11791 var2) {
      long var3 = a ^ 139373700718467L;
      a<"B">(a<"ò">(this, 7104960194148257612L, var3), var1, var2, 7105143800615858672L, var3);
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
               case 0 -> 15;
               case 1 -> 41;
               case 2 -> 30;
               case 3 -> 32;
               case 4 -> 19;
               case 5 -> 17;
               case 6 -> 44;
               case 7 -> 55;
               case 8 -> 33;
               case 9 -> 34;
               case 10 -> 56;
               case 11 -> 60;
               case 12 -> 59;
               case 13 -> 13;
               case 14 -> 25;
               case 15 -> 20;
               case 16 -> 12;
               case 17 -> 36;
               case 18 -> 42;
               case 19 -> 0;
               case 20 -> 54;
               case 21 -> 21;
               case 22 -> 23;
               case 23 -> 27;
               case 24 -> 53;
               case 25 -> 45;
               case 26 -> 2;
               case 27 -> 52;
               case 28 -> 38;
               case 29 -> 22;
               case 30 -> 3;
               case 31 -> 1;
               case 32 -> 10;
               case 33 -> 47;
               case 34 -> 14;
               case 35 -> 57;
               case 36 -> 46;
               case 37 -> 4;
               case 38 -> 61;
               case 39 -> 35;
               case 40 -> 7;
               case 41 -> 37;
               case 42 -> 62;
               case 43 -> 6;
               case 44 -> 50;
               case 45 -> 40;
               case 46 -> 8;
               case 47 -> 48;
               case 48 -> 31;
               case 49 -> 11;
               case 50 -> 18;
               case 51 -> 16;
               case 52 -> 5;
               case 53 -> 51;
               case 54 -> 28;
               case 55 -> 29;
               case 56 -> 9;
               case 57 -> 24;
               case 58 -> 58;
               case 59 -> 26;
               case 60 -> 49;
               case 61 -> 43;
               case 62 -> 39;
               default -> 63;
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
      b[0] = ":ao\bVV:axTZY *xJZL'[*\u0017\f\u0007a";
      b[1] = "SN\u0016\u001bWtSN\u0001G[{I\u0005\u0001Y[nNtV\u0000\u0002*";
      b[2] = "\u001d~nXF\u001a\u001d~y\u0004J\u0015\u00075y\u001aJ\u0000\u0000D(@\u0013C";
      b[3] = int.class;
      c[3] = "java/lang/Integer";
      b[4] = void.class;
      c[4] = "java/lang/Void";
      b[5] = "i]i[w\u000fuGk\u0007m\u001beD \u0016i\u0013cAz[l\u0017vC \u0007`\u0014bJ|[ҕ";
      b[6] = "\u0001OBS\u0004\u000b\u001dU@\u000f\u001e\u001f\rV\u000b\u001e\u001a\u0017\u000bSQS\u001f\u0013\u001eQ\u000b\u000f\u0013\u0010\nXWSƌ";
      b[7] = boolean.class;
      c[7] = "java/lang/Boolean";
      b[8] = "\"\u0010!\u0003\u0019R\"\u00106_\u0015]8[6A\u0015H?*d\u0014F\n";
      b[9] = "%\u001c\u0002H\u0017|%\u001c\u0015\u0014\u001bs?W\u0015\n\u001bf8&GWL r]\u0015\n\u001bf8&GWL#{";
      b[10] = "`O5S4\u0001`O\"\u000f8\u000ez\u0004\"\u00118\u001b}upHh";
      b[11] = "\t6K':#\u0015,I{ 7\u0005/\u0002j$?\u0003*X'!;\u0016(\u0002{-8\u0002!^'š";
      b[12] = "\u000b0I\n\u001e\u0010\u0000?XEc\b\u00138Q\f";
      b[13] = "Zb}z$%Zbj&(*@)j8(?GX?gy";
      b[14] = "rX[3R\u001frXLo^\u0010h\u0013Lq^\u0005ob\u001e-\nN";
      b[15] = "4\u0013b4$V4\u0013uh(Y.Xuv(L))'+\u007f\u0007iRuv(L))'+~\u0006h";
      b[16] = "l<N$\u001b\u0017l<Yx\u0017\u0018vwYf\u0017\rq\u0006\u000b;AG3";
      b[17] = "duz\u0007Gndum[Ka~>mEKtyO6\u0018\u001b";
      b[18] = "0m";
      b[19] = "\u0010=\r\u001aml\u000e5\u0017U\u000fp\t(";
      b[20] = "e2CGt\fe2T\u001bx\u0003\u007fyT\u0005x\u0016x\b\u0006Y-Q?sT\u0005x\u0016x\b\u0006Y-Q>";
      b[21] = float.class;
      c[21] = "java/lang/Float";
      b[22] = "\u0003I\u0006\u001f\u0000j\u0003I\u0011C\fe\u0019\u0002\u0011]\fp\u001esG\u0005U2";
      b[23] = "L<\u0006UAhL<\u0011\tMgVw\u0011\u0017MrQ\u0006AI\u001b%A5\u0013\b_^\u0014mCN";
      b[24] = "OtRw\u0014\bOtE+\u0018\u0007U?E5\u0018\u0012RN\u0017iIP\u00165E5\u0018\u0012RN\u0017iIP\u0019";
      b[25] = "[?xTux[?o\bywAto\u0016ybF\u0005=K.$\f~o\u0016ybF\u0005=K!%\u0002";
      b[26] = "4\u001ev\u0012g24\u001eaNk=.UaPk()$3\f2l";
      b[27] = "_\u0015 \u007fxE_\u00157#tJE^7=t_B/fe&";
      b[28] = "s.;?\u000b[s.,c\u0007Tie,}\u0007An\u0014}$P\u0003";
      b[29] = double.class;
      c[29] = "java/lang/Double";
      b[30] = "\u001fyR<Ur\u001fyE`Y}\u00052E~Yh\u0002C\u0017 \b,D";
      b[31] = "}%Sf\u0003P}%D:\u000f_gnD$\u000fJ`\u001f\u0016x^\b$";
      b[32] = "9p\u007f4'\u0017;n6K8\u0019\"gjt$\u00178d";
      b[33] = "OC@(\u0000\\OCWt\fSU\bWj\fFRy\u0007>Z\f";
      b[34] = "QEKQ;\nZJZ\u001eZ\u0004QA^D";
      b[35] = "h\u0002 \u0000,\u001b;T%\u0007PѣTY%\u00069\u001fe\u0015!\u0019!";
      b[36] = "i}0&Ih;~;\u001aTg.&lvf5iz;#13nwveTq<%b\u001a\bd?8o'Hq9*\u000b \r7cz2pKl0F1&\f;n\u007fa`WhR|7'\u00006k,q|S\nix;wL:5|rc1";
      b[37] = "\u0005',\rl/W$'1q B|p]Cr\u0005 '\n\u0014t\u0002-jNq6P\u007f~1)4Nm/\u000e~.\\m\u0017\u000f%/A|*Lu*N\u001c,\u000f$ C,p\u000bm4>";
      b[38] = ",^%{s*~].Gn%k\u0005y+\\w,Y.z\u000bq+Tc8n3y\u0006wGa-u\u0019n vyn\\\u001e|5xz\u0018. 11ne";
      b[39] = "l\u001aDh\u0003>>\u0019OT\u001e1+A\u00188,cl\u001dOn{ek\u0010\u0002+\u001e'9B\u0016T\u00191gK\r/\u001dg0[\u007fnGaf\u001dF>\u0001:5!\u001d+\u001d8g\u0018\u0004/\u0002bW\u001d\u0000*\u0012!fQ\u00045\n\\m\u001dBeGe=[\u00196{?<J\u0014$\u00170,\u001c\u001bT\u001fl7HE>\u001e$m\u0018\u007foEl:\\O3A%.!";
      b[40] = "D]'q}#\u0016^,M`,\u0003\u0006{!R~C]%p\u0005!\u0006\u001ap)jx\u0002ZqM>\u007fO\u000ba}b{\u0006\u001f\u001c";
      b[41] = "^\u0014?(5i]\u00056;^=eZ0+;4Y\b&=;TZ\t-?>h\b\u001f;?^";
      b[42] = "Cqb\fL\u0015\u0011ri0Q\u001a\u0004*>\\cHCvf\u00014ND{$OQ\f\u0016)00Y\u0014A.<\bJ\nBwY\\\u0005H\u0013reOJ\u001c\u0012Jb\u000e\u0004\u001a\u0005z>\nM\u000ex";
      b[43] = "\u0004\u0005*\u0013S\u0001\u0007\u0014#\u00008ʝ?OrZ\u0004D]\u001dqQ";
      b[44] = "V\u0013#fS$\u0005E&a/ĆjOb%\u0013%\b\u001da./;\u0007\f&a\u0012#Q\u000e'\u001eI/\u0003\u001b\"gVf[\u0012Y'\u0013l\u0017\u000b<eA>\u0003tdg_,RK3}M,jNe#\u001eaS\u001e#xM]PHd/\u0013d\u0000\u000e?|/gVIh\"\u00167\u0010\u0012;\u001eF1\bI`o\u00146\u0004\u001dY$\u0013`[H`tU;\bt0aW WH`aE1jOg.B Z\u0013cgV]";
      b[45] = "!\u0019u,g\u001ajBj6\u0000ռ\u0011\u0010g&dTk\\\u007f&=d";
      b[46] = "^_}\u0005W\u0002\r\tx\u0002+Ɗb\u0003<F\u0017\u0003\u0000Q?M+J\u0001\u0002\u007f\u0000A\u0011\u0013Cv}\u0012GSEx\u0018P\u0015\u0001Q\u0007@R\u000b\u0013\u00008\u0017H\u0019\u00138=A\u0016J^\u0001m\u0007M\u0019b\u0002;@\u001aG[R}\u001bI{\u000bTe@\u0012\nYSi\u0014+G\u001dFn\u0000\u001a\u000b\u0019Yv}\u0017\u0004\u001cQzL[\u0000\u0003I\u0007G\u0017FS\u0004>\u0017Q\u001d\u00008n\u0002S\u0006_\u0004>\u0002A\u0017b\u0002;@\u001aG[R}\u001bI{Y\u00067\u0010VK\u0005\u0002~\u0004+";
      b[47] = "$$$uB\u0004wr!r>Ǎ\u0018~'}OE')=oO}%:.|\u0006Br <|>";
      b[48] = "v\u0012\u001a\u001a\u0004t%D\u001f\u001dxұJN[YDu(\u001cXRx4vD\u001d\u001d\u001dv$\u0016\tb\u0013g!J\u001c\u0000\u0013nt\u0011`XD0{IY\b\u0002k(uZ^E<vL\n\u0018\u001eoJO\\_I1s\u001f\u001a\u0004\u001a\r!\u0014\u001e\u000b\u0012g'LP\u0019xa{J\u000bZDr4\u001e\nbEt:\u0004X]\u0012n(\u0004`\u000f\u0016c4\u0007]\u000eC`#u[\\H`7E\u0007X\u0001tJ";
      b[49] = "\t,D\u0018|\u0012[/O$a\u001dNw\u0018HSO\t+@\u0014\u0004I\u000e&\u0002[a\u000b\\t\u0016$i\u0013\u000bs\u001a\u001cz\r\b*\u007fIgIVrGZyJ\u000f\u0017\u0011McJTg\u0010\u001e`\r2+\u0000Zm\r\u0003g\u0004Eup]t\u0011\u001eo\u0013T(\u001fG\u0004J\u000e*N\u0018=\u001aHq\u001d$>L\u000f&C\u001dn\nTu\u007f\u001e8M\u0003+FN~\u0016P\u0017E\u00189A\u000e.\u0015^b\u00122,A\u0014i\r\u0002pE]}p";
      b[50] = "-)J\u007f%g.8ClNŎ\u0016dNw6&o7\u0018r1";
      b[51] = "$r\u0012X^yvq\u0019dCvc)N\bq$$u\u0019Z&\"#xT\u001bC`q*@dIc#sOX\u0019r~8)_\u0018+r4\u0019\u0003\u001cbfI";
      b[52] = "6k\r\u0010z&dh\u0006,g)q0Q@U{6l\u0006\u0010\u0002}1aKSg?c3_,?=}!\u000e\u0013h'o!6Mozw7\fC~|lP[O; hhHQ8y\r=U\u0015f!5.K\u0016?D`3\u000fHg|s-\f\u0011\u0002~1m\u0007\u0010;.w6T,8x0a\n\u0015h>k26\u0016>y<l\u000fFx\"oP\r\u00122)p`Q\u0016{=\r";
      b[53] = "\u0012v \u000bO\u001b@u+7R\u0014U-|[`F\u0012q+\u00077@\u0015|fHR\u0002G.r7S\u0007U!&HZ\t\u0014!\u001bRS\bOq&UWG\u0019M \t\u0007\u0014T}|\rN\u0000)";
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
               var12 = b(2435438058233099L, 0L);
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
               var23 = b(2435438058233099L, 0L);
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
               var23 = b(2435438058233099L, 0L);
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
         if (var8 != 242 && var8 != 222 && var8 != 'i' && var8 != 'v') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'B') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 251) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 242) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 222) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'i') {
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
         throw new RuntimeException("org/rusherhack/client/impl/render/C_36600A" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
