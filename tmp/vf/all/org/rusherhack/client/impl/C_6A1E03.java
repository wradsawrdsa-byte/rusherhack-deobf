package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_11910;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;
import org.rusherhack.client.C_D4316F;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.ui.window.WindowHandlerBase;
import org.rusherhack.local.LocalAccess;

public final class C_6A1E03 extends C_00B5FB {
   private final Window ƕ;
   private static final long b = C_D10D50.a(2253508099236993837L, 218218588531110644L, MethodHandles.lookup().lookupClass()).a(136104740444671L);
   private static final Object[] h = new Object[50];
   private static final String[] i = new String[50];

   public void method_16014(double var1, double var3) {
      long var5 = b ^ 135128790853341L;
      super.method_16014(var1, var3);
      long var10000 = -1909655825483667886L;
      long var10001 = -1913515907333318504L;
      C_B4FC8B var7 = C_D4316F.π.Է();
      var10001 = -1913241260773921912L;
      WindowHandlerBase var8 = var7.getWindowHandler();
      long var10003 = -1913059668489495772L;
      var8.mouseMoved(var1, var3);
   }

   public boolean method_25406(class_11909 var1) {
      long var2 = b ^ 132961787852680L;
      long var10004 = 3757747552678728238L;
      double var4 = var1.comp_4798();
      long var10003 = 3758406842326756433L;
      double var6 = var1.comp_4799();
      long var10002 = 3759034887834838834L;
      int var9 = var1.method_74245();
      super.method_25406(var1);
      long var10001 = 3758966576409982727L;
      var10002 = 3757358200134257101L;
      C_B4FC8B var10 = C_D4316F.π.Է();
      var10002 = 3758200280370576093L;
      WindowHandlerBase var11 = var10.getWindowHandler();
      long var10005 = 3758841130153002805L;
      var11.mouseReleased(var4, var6, var9);
      int var14 = 2 ^ 3;
      return (boolean)(2 ^ 3);
   }

   public boolean method_25404(class_11908 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_6A1E03.b J
      // 03: ldc2_w 118996598473535
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: astore 7
      // 0b: ldc2_w 4655845186702108330
      // 0e: lload 2
      // 0f: pop2
      // 10: pop2
      // 11: invokestatic org/rusherhack/client/impl/C_93551E.ϵ ()I
      // 14: aload 1
      // 15: dup
      // 16: dup_x1
      // 17: ldc2_w 4656517403750266977
      // 1a: lload 2
      // 1b: pop2
      // 1c: pop2
      // 1d: invokevirtual net/minecraft/class_11908.comp_4795 ()I
      // 20: istore 5
      // 22: ldc2_w 4655994448990994295
      // 25: lload 2
      // 26: pop2
      // 27: pop2
      // 28: invokevirtual net/minecraft/class_11908.comp_4796 ()I
      // 2b: istore 6
      // 2d: ldc2_w 4653138288585051952
      // 30: lload 2
      // 31: pop2
      // 32: pop2
      // 33: invokevirtual net/minecraft/class_11908.comp_4797 ()I
      // 36: istore 0
      // 37: istore 4
      // 39: ldc2_w 4656050182706873264
      // 3c: lload 2
      // 3d: pop2
      // 3e: pop2
      // 3f: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 42: ldc2_w 4653280232814296442
      // 45: lload 2
      // 46: pop2
      // 47: pop2
      // 48: invokevirtual org/rusherhack/client/C_D4316F.Է ()Lorg/rusherhack/client/impl/C_B4FC8B;
      // 4b: ldc2_w 4652460212531990122
      // 4e: lload 2
      // 4f: pop2
      // 50: pop2
      // 51: invokevirtual org/rusherhack/client/impl/C_B4FC8B.getWindowHandler ()Lorg/rusherhack/client/api/ui/window/WindowHandlerBase;
      // 54: iload 5
      // 56: iload 6
      // 58: iload 0
      // 59: ldc2_w 4655036750899227308
      // 5c: lload 2
      // 5d: pop2
      // 5e: pop2
      // 5f: invokevirtual org/rusherhack/client/api/ui/window/WindowHandlerBase.keyTyped (III)Z
      // 62: iload 4
      // 64: ifeq 94
      // 67: ifeq 8e
      // 6a: goto 7a
      // 6d: ldc2_w 4653239386363799032
      // 70: lload 2
      // 71: pop2
      // 72: pop2
      // 73: checkcast net/minecraft/class_151
      // 76: invokestatic org/rusherhack/client/impl/C_6A1E03.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 79: athrow
      // 7a: bipush 3
      // 7b: bipush 1
      // 7c: ishr
      // 7d: dup
      // 7e: dup
      // 7f: pop2
      // 80: ireturn
      // 81: ldc2_w 4653239386363799032
      // 84: lload 2
      // 85: pop2
      // 86: pop2
      // 87: checkcast net/minecraft/class_151
      // 8a: invokestatic org/rusherhack/client/impl/C_6A1E03.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8d: athrow
      // 8e: aload 7
      // 90: aload 1
      // 91: invokespecial org/rusherhack/client/impl/C_00B5FB.method_25404 (Lnet/minecraft/class_11908;)Z
      // 94: ireturn
   }

   public boolean method_25402(class_11909 var1, boolean var2) {
      long var3 = b ^ 30807604238777L;
      long var10004 = -7343304374213477345L;
      double var5 = var1.comp_4798();
      long var10003 = -7342573880459656608L;
      double var7 = var1.comp_4799();
      long var10002 = -7342095851711461117L;
      int var9 = var1.method_74245();
      boolean var14;
      if (!(var14 = super.method_25402(var1, var2))) {
         long var21 = -7342014431995946698L;
         long var29 = -7343764016058341380L;
         C_B4FC8B var22 = C_D4316F.π.Է();
         var29 = -7343493201901234964L;
         WindowHandlerBase var13 = var22.getWindowHandler();
         long var10005 = -7342681081931376547L;
         var13.mouseClicked(var5, var7, var9);
         return var14;
      } else {
         long var16 = -7342014431995946698L;
         long var10001 = -7343467709049468380L;
         C_00B3D6 var17 = C_D4316F.π.ę();
         var10001 = -7342764473857220102L;
         List var18 = var17.getVisibleWindows();
         var10001 = -7343215596800216329L;
         Iterator var12;
         Iterator var19 = var12 = var18.iterator();

         try {
            while (true) {
               var10001 = -7343049366809594976L;
               if (!var19.hasNext()) {
                  return var14;
               }

               var10001 = -7343649818726252567L;
               Window var20 = (Window)var12.next();
               int var28 = 5 >> 3;
               boolean var32 = true;
               var10002 = -7342900059436349428L;
               var20.setFocused((boolean)var28);
               var19 = var12;
            }
         } catch (class_151 var10) {
            var10001 = -7343734164658061442L;
            throw b(var10);
         }
      }
   }

   public boolean method_25401(double param1, double param3, double param5, double param7) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_6A1E03.b J
      // 03: ldc2_w 74217062444325
      // 06: lxor
      // 07: lstore 9
      // 09: ldc2_w -5870779399690221392
      // 0c: lload 9
      // 0e: pop2
      // 0f: pop2
      // 10: invokestatic org/rusherhack/client/impl/C_93551E.ϵ ()I
      // 13: aload 0
      // 14: dload 1
      // 15: dload 3
      // 16: dload 5
      // 18: dload 7
      // 1a: invokespecial org/rusherhack/client/impl/C_00B5FB.method_25401 (DDDD)Z
      // 1d: istore 5
      // 1f: istore 11
      // 21: ldc2_w -5870526489430250070
      // 24: lload 9
      // 26: pop2
      // 27: pop2
      // 28: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 2b: ldc2_w -5869903294635060384
      // 2e: lload 9
      // 30: pop2
      // 31: pop2
      // 32: invokevirtual org/rusherhack/client/C_D4316F.Է ()Lorg/rusherhack/client/impl/C_B4FC8B;
      // 35: ldc2_w -5869610523384586128
      // 38: lload 9
      // 3a: pop2
      // 3b: pop2
      // 3c: invokevirtual org/rusherhack/client/impl/C_B4FC8B.getWindowHandler ()Lorg/rusherhack/client/api/ui/window/WindowHandlerBase;
      // 3f: dload 1
      // 40: dload 3
      // 41: dload 7
      // 43: ldc2_w -5870947233003847590
      // 46: lload 9
      // 48: pop2
      // 49: pop2
      // 4a: invokevirtual org/rusherhack/client/api/ui/ElementHandlerBase.mouseScrolled (DDD)Z
      // 4d: iload 11
      // 4f: ifeq 7d
      // 52: ifeq 7b
      // 55: goto 66
      // 58: ldc2_w -5870003222654104606
      // 5b: lload 9
      // 5d: pop2
      // 5e: pop2
      // 5f: checkcast net/minecraft/class_151
      // 62: invokestatic org/rusherhack/client/impl/C_6A1E03.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 65: athrow
      // 66: bipush 4
      // 67: bipush 5
      // 68: ixor
      // 69: dup
      // 6a: dup
      // 6b: pop2
      // 6c: ireturn
      // 6d: ldc2_w -5870003222654104606
      // 70: lload 9
      // 72: pop2
      // 73: pop2
      // 74: checkcast net/minecraft/class_151
      // 77: invokestatic org/rusherhack/client/impl/C_6A1E03.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7a: athrow
      // 7b: iload 5
      // 7d: ireturn
   }

   public Window ç() {
      long var1 = b ^ 49975741053479L;
      long var10001 = -467809345748322243L;
      return this.ƕ;
   }

   @Override
   public void method_25393() {
      long var1 = b ^ 6651406712491L;
      long var10000 = -213368141493666268L;
      long var10001 = -214009488179560210L;
      C_B4FC8B var3 = C_D4316F.π.Է();
      var10001 = -214851308977703938L;
      WindowHandlerBase var4 = var3.getWindowHandler();
      var10001 = -213189567764859294L;
      var4.tick();
      super.method_25393();
   }

   @Override
   public void method_25419() {
      long var1 = b ^ 49246912134857L;
      super.method_25419();
      long var10001 = 4425912917106293971L;
      var10001 = 4424308379441817180L;
      this.ƕ.onClose();
      int var10007 = 3 ^ 3;
      boolean var10009 = true;
      int var10008 = 3 & 4;
      boolean var10010 = true;
      class_11909 var4 = new class_11909(0.0, 0.0, new class_11910(var10007, var10008));
      long var10002 = 4424774133609657348L;
      this.method_25406(var4);
   }

   public boolean method_25400(class_11905 var1) {
      long var2 = b ^ 60389815125368L;
      long var10002 = -8729326473134832101L;
      char var5 = (char)var1.comp_4793();
      long var10001 = -8729447024817928713L;
      var10002 = -8731178538037675203L;
      C_B4FC8B var6 = C_D4316F.π.Է();
      var10002 = -8730367243724371923L;
      WindowHandlerBase var7 = var6.getWindowHandler();
      long var10003 = -8729112970735863906L;
      var7.charTyped(var5);
      return super.method_25400(var1);
   }

   public void method_25426() {
      super.method_25426();
   }

   public C_6A1E03(Window var1, class_437 var2) {
      super(class_2561.method_43470(var1.getDisplayName()), var2);
      this.ƕ = var1;
   }

   @Override
   public boolean method_25421() {
      int var10000 = 3 & 4;
      boolean var10002 = true;
      return (boolean)var10000;
   }

   @Override
   public void method_25394(class_332 var1, int var2, int var3, float var4) {
      long var5 = b ^ 70602415491980L;
      super.method_25394(var1, var2, var3, var4);
      WindowHandlerBase var8 = c<"j">(c<"j">(c<"Þ">(5201289183938530051L, var5), 5197410963097138633L, var5), 5198270960813573849L, var5);
      c<"j">(var8, new RenderContext(var1, var4), (double)var2, (double)var3, 5200854762508391243L, var5);
   }

   static {
      b();
   }

   private static class_151 b(class_151 var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      } else {
         Object var5 = h[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 35;
               case 1 -> 20;
               case 2 -> 11;
               case 3 -> 6;
               case 4 -> 19;
               case 5 -> 31;
               case 6 -> 50;
               case 7 -> 57;
               case 8 -> 41;
               case 9 -> 12;
               case 10 -> 42;
               case 11 -> 63;
               case 12 -> 32;
               case 13 -> 53;
               case 14 -> 0;
               case 15 -> 51;
               case 16 -> 44;
               case 17 -> 37;
               case 18 -> 30;
               case 19 -> 14;
               case 20 -> 28;
               case 21 -> 22;
               case 22 -> 26;
               case 23 -> 10;
               case 24 -> 17;
               case 25 -> 15;
               case 26 -> 1;
               case 27 -> 43;
               case 28 -> 2;
               case 29 -> 40;
               case 30 -> 7;
               case 31 -> 3;
               case 32 -> 38;
               case 33 -> 9;
               case 34 -> 45;
               case 35 -> 54;
               case 36 -> 46;
               case 37 -> 59;
               case 38 -> 60;
               case 39 -> 62;
               case 40 -> 8;
               case 41 -> 55;
               case 42 -> 61;
               case 43 -> 48;
               case 44 -> 56;
               case 45 -> 39;
               case 46 -> 36;
               case 47 -> 16;
               case 48 -> 33;
               case 49 -> 4;
               case 50 -> 58;
               case 51 -> 21;
               case 52 -> 23;
               case 53 -> 29;
               case 54 -> 27;
               case 55 -> 34;
               case 56 -> 5;
               case 57 -> 52;
               case 58 -> 13;
               case 59 -> 25;
               case 60 -> 49;
               case 61 -> 24;
               case 62 -> 18;
               default -> 47;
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

            i[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      h[0] = "iyPaLUucR=VAe`\u0019,RIceCaѡ";
      h[1] = "$\u001b%4Xt8\u0001'hB`(\u0002lyFh.\u000764Cl;\u0005lҺ";
      h[2] = "\\$NH\u0017[@>L\u0014\rOP=\u0007\u0005\tGV8]H\u0004^Zx\\\u000fKYZ8M\t\u0012\u0000d?G\u0002\nY{7G\u0002\tKA\u0014H\u0015\u0000";
      h[3] = void.class;
      i[3] = "java/lang/Void";
      h[4] = "j_\u0003LR5vE\u0001\u0010H!fFJ\u0001L)`C\u0010LA0l\u0003\u0002\u0007A4p_\u0001LW)kI\u000b\u0015\u000e\u0017lC\u0000\rW";
      h[5] = "De<9N\u0006X\u007f>eT\u0012H|utP\u001aNy/9U\u001e[{ue";
      h[6] = "p\u007fDI\u0004\u000bp\u007fS\u0015\b\u0004j4S\u000b\b\u0011mE\u0001VPR'";
      h[7] = boolean.class;
      i[7] = "java/lang/Boolean";
      h[8] = "i#Rc\u001d\u0004i#E?\u0011\u000bshE!\u0011\u001et\u0019\u0017|I]2";
      h[9] = int.class;
      i[9] = "java/lang/Integer";
      h[10] = char.class;
      i[10] = "java/lang/Character";
      h[11] = double.class;
      i[11] = "java/lang/Double";
      h[12] = "X>f8\u0012bD$dd\bvT'/u\f~R\"u8\u0001g^bt\u007fNR[)ls\u000ec\u007f-or\frE\u000e`e\u0005";
      h[13] = "jNy\"#\u0016vT{~9\u0002fW0o=\n`Rj\"0\u0013l\u0012li?\u0007`N0^4\raYlO>\rqYfx";
      h[14] = "<IA\u000e[\u000b<IVRW\u0004&\u0002VLW\u0011!s\u0004\u0015\u0007";
      h[15] = "e\u0002G<)\u0002y\u0018E`3\u0016i\u001b\u000eq7\u001eo\u001eT<2\u001az\u001c\u000eā";
      h[16] = "9ZrfR!%@p:H55C;+L=3FafI9&D;ƹ";
      h[17] = "&\u001d\u000bk\f\u00138\u0015\u0011$n\u000f?\b";
      h[18] = "wWNvywi_T9\u001evxDYc8p";
      h[19] = "\u0000?\u0017z#!\u000b0\u00065B/\u0000;\u0002o";
      h[20] = "\u0007]JKDr\u0007]]\u0017H}\u001d\u0016]\tHh\u001ag\u000fT\u0010+Q";
      h[21] = "RL#\"g>X\n>6\u000biX\u0013!\b7=\u000eIYam~O\u0010&%b?Ov";
      h[22] = "\u00187fqL>\\t&&+%#!%s\u0016rX.r\"ZOJvv#\u00164E!'o+";
      h[23] = "k\u0007{\u0000\r'=\u0002q~Փ]nFs\u0001V>m\u0001a\u0007l";
      h[24] = "\u007f3\u007fDl8 #eN\fe\"\u0014}RwoDec\u0004r2\":kDa\u0002";
      h[25] = "\u0007V\u001cZs\u0011\u0001M\u001b\u0002L\u001c\u0001A]e \u0006\tX^T2\u0016\u0000V!";
      h[26] = "DI+\u0015\u0000\u000f\u0012L!kŰu\u0012M>P\u001a\u0010\u001cV Sa";
      h[27] = "\u0019b.q:\f\u001a%<w\u0000\u0000M#\u001eof\u0003G \u0001gf\u0003D2;\u000e9\bD21o:\u0014\u001c&A";
      h[28] = "!\bL\u000f\u001eZd\tS\u0016$\fzST&\u0018X,\u0006,A\u0014\u001cp\r\u0015\u0003X\u0002c6";
      h[29] = "v9,\u0006J6!:l[r#!;(\u000e7!8+?cBv=+hZ\u0000:#8SSB=+}j\u0011\u000e#8Fi\u0019C8v 6\u0011\u0003+F";
      h[30] = "q\u0015\fXe%5VL\u000f\u00021'\u0016\u0011Pn\u0003pWM\u000f<TvT\u0011I8i3U\u000eP\u0002h8\u0017MGx/'\u0015H7";
      h[31] = "[\u001dH(K*\\\u001d\u0010{4;LO\f#H=J\"\u001d-\te\u000fI\u001b6\u000e=0";
      h[32] = "y\u0007AqMM.\u0004\u0001,uG$\u001eRy\u000f=xHS\u007f\u0005Y6\u0017S-u\ry\u0003S/LO5\u001d@\u0014E\r2\u0015\u0005-\u0007A,\u0006>.\u000f\f7HXq\u0007L$x";
      h[33] = "~\u0003I_\u000eux\u0018N\u00071~|\u001f2\rAb\u0015X\u0006\u001d\rno\u001f\u0019\u001f\b\u001e";
      h[34] = "\u0015,);t&J<31\u0014gC<\u0001-\u007faU-#J(nS|?0oqQyOpn-Pp)/fmC@";
      h[35] = "]C\\\u007f\u001aE^_\u0004kjX\u0005O[\u0012P^UZ\bt\u000fV\u0015I8";
      h[36] = "jOj*\u00183dTt)c9mKFp\u00187jSuN\u00020lPgjc=?\tzn\u0013:?Q)\u0011";
      h[37] = "\u0004k;q1o\u000e-&e]8\u000e49[alXlA2;/\u00197>v4n\u0019Q";
      h[38] = "8(9s1v})&j\u000b cs!Z7t5'Y=;0i-`\u007fw.z\u0016";
      h[39] = "DNh=G8\u0013M(`\u007f-\u0013Ll54,\u0015Zt5\u0013HD\u0001l5Dq\u0006Mr&\u007fxDJzcF:\bTiXA.\bAq'\u0005!IA\u0017d\r5HAm#\u00127M1";
      h[40] = "&.\u0010\u0000g(q-P]_=q,\u0014\b\u00043l6\u000b\u000124\u0016a_\u001e2c/#\u0013\u0000!X&a\u0014\bdad-\n\u001b_h&*\u0002^f*j4\u0011ec*km\u001f\u001f$5iho";
      h[41] = "hX[A\u0010 iCS\fv$2C\u0012*Jpd\u001djC\u00103%@\u0015\u0007\u001fr%&";
      h[42] = "\u0007\u0014VIFB\u0004\b\u000e]6H^\u001aHxG[S\u001f2\u001bTM\u0007\u001d\u000e\u0019YZYs\u000eVK\u001fN\tIII\u001a>";
      h[43] = "\u0019\u001aIzY\u001c\r\u0002\fw<ϑpF\u0010dLJ\u000f\u0002\u001f%L,";
      h[44] = "A#\u0013\u0005w\r\u0016 SXO\u0018\u0016!\u0017\r\u0015\u0010\u00151\u0005\u001b\"\u0011ql\\\u001b\"FH.\u0010\u00051}Al\u0017\rtD\u0003 \t\u001eOC\u0017 \u001c\u00060\u0007\u0018a\u001c`u\u0007@\"\\\u0006*\u000f\u00001l";
      h[45] = "cFO4\u0018ji\u0000R t=i\u0019M\u001eHi?B5w\u0012*~\u001aJ3\u001dk~|";
      h[46] = "\u0006&U'0\u000bP#_YΙq\u0006&U'0\u000bP#_";
      h[47] = "8=%\"\u0010:}<:;*bi\u007f%;FP;?\u007f`\u0017\u0007:e9,Lx~jx,*";
      h[48] = "8P\u001c\rMr;LD\u0019=plF$\u0011E~m7F\u0006AcgH\u0002\t\u0000c\u0001\t\u001e\u001cMu~M\u0011]M\u0013?Q\u0004\u0010[l{^E\u0010=/sJD\u0010GhlHA`";
      h[49] = "\f<|:\u0002dH\u007f<meƈ7xm3\u0014u\r'})\u001e";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4]);
            h[var4] = var5;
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               h[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     h[var4] = var13;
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
               var12 = f(1403839354936956L, 0L);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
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
               h[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(1403839354936956L, 0L);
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
                     h[var4] = var19;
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
               var23 = f(1403839354936956L, 0L);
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
         if (var8 != 163 && var8 != 'T' && var8 != 222 && var8 != 234) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'j') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'I') {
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
            } else if (var8 == 'T') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 222) {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_6A1E03" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
