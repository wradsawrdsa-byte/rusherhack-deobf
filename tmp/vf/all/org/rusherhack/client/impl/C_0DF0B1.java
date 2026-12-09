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
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_151;
import net.minecraft.class_332;
import org.rusherhack.client.C_D4316F;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.graphic.IGraphic;
import org.rusherhack.client.api.render.graphic.VectorGraphic;
import org.rusherhack.client.api.ui.window.WindowHandlerBase;
import org.rusherhack.core.logging.Logger;
import org.rusherhack.local.LocalAccess;

public final class C_0DF0B1 extends C_93551E {
   public static IGraphic Ⱥ;
   public static IGraphic Ŏ;
   private static final long a = C_D10D50.a(-2639786874432115005L, -8178354746086365634L, MethodHandles.lookup().lookupClass()).a(131037799122782L);
   private static final String[] d;
   private static final String[] e;
   private static final Map f = new HashMap(13);
   private static final long[] g;
   private static final Integer[] h;
   private static final Map i;
   private static final Object[] l = new Object[69];
   private static final String[] m = new String[69];

   static {
      long var20 = a ^ 20549052872288L;
      c();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)((int)(var20 << var12 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[4];
      int var16 = 0;
      String var15 = "£Å)þR`\r\r\u009b\u0094\u000eË\u009b\u000eÚei\u00ad]ÀZ\u0012VYëþH^*À\u000e»\u0006Å\u0087\u0016ÿ!Ó\u0011\u0094cÕ\u009d\t;Ò\u000fj\u009dî¯ªñDbHKÁA\rìc)<Qk£Dz2\u0095¡¥×gõ}ªÿÅüÞBºEO\u0002ÏCKÀfDv\u009b!\u0080kn¹bît^ëÛ\u0087÷p:\u009bó¥\fZ@m\u0096\u001e\u008fqÃ·³Ýµæ\b";
      int var17 = "£Å)þR`\r\r\u009b\u0094\u000eË\u009b\u000eÚei\u00ad]ÀZ\u0012VYëþH^*À\u000e»\u0006Å\u0087\u0016ÿ!Ó\u0011\u0094cÕ\u009d\t;Ò\u000fj\u009dî¯ªñDbHKÁA\rìc)<Qk£Dz2\u0095¡¥×gõ}ªÿÅüÞBºEO\u0002ÏCKÀfDv\u009b!\u0080kn¹bît^ëÛ\u0087÷p:\u009bó¥\fZ@m\u0096\u001e\u008fqÃ·³Ýµæ\b"
         .length();
      char var14 = '8';
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var15.substring(++var24, var24 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var25.getBytes("ISO-8859-1"));
            String var38 = b(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var38;
                  if ((var24 += var14) >= var17) {
                     d = var18;
                     e = new String[4];
                     i = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var20 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[4];
                     int var3 = 0;
                     String var4 = "\u0084õMø?=\"\u008eze'àj\u0001OØ";
                     int var5 = "\u0084õMø?=\"\u008eze'àj\u0001OØ".length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var10001 = var3++;
                        long var42 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var45 = -1;

                        while (true) {
                           long var8 = var42;
                           byte[] var10 = var0.doFinal(
                              new byte[]{
                                 (byte)((int)(var8 >>> 56)),
                                 (byte)((int)(var8 >>> 48)),
                                 (byte)((int)(var8 >>> 40)),
                                 (byte)((int)(var8 >>> 32)),
                                 (byte)((int)(var8 >>> 24)),
                                 (byte)((int)(var8 >>> 16)),
                                 (byte)((int)(var8 >>> 8)),
                                 (byte)((int)var8)
                              }
                           );
                           long var47 = ((long)var10[0] & 255L) << 56
                              | ((long)var10[1] & 255L) << 48
                              | ((long)var10[2] & 255L) << 40
                              | ((long)var10[3] & 255L) << 32
                              | ((long)var10[4] & 255L) << 24
                              | ((long)var10[5] & 255L) << 16
                              | ((long)var10[6] & 255L) << 8
                              | (long)var10[7] & 255L;
                           switch (var45) {
                              case 0:
                                 var28[var10001] = var47;
                                 if (var2 >= var5) {
                                    g = var6;
                                    h = new Integer[4];
                                    long var35 = 1718090048966756801L;
                                    Ŏ = null;
                                    long var36 = 1716256045028963627L;
                                    Ⱥ = null;
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var47;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "{è\u008f;®¶Î\u0096IÞèE~é$w";
                                 var5 = "{è\u008f;®¶Î\u0096IÞèE~é$w".length();
                                 var2 = 0;
                           }

                           byte var34 = var2;
                           var2 += 8;
                           var7 = var4.substring(var34, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var10001 = var3++;
                           var42 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var45 = 0;
                        }
                     }
                  }

                  var14 = var15.charAt(var24);
                  break;
               default:
                  var18[var16++] = var38;
                  if ((var24 += var14) < var17) {
                     var14 = var15.charAt(var24);
                     continue label54;
                  }

                  var15 = "\u0098Í\u007fç¶O\u00ad\u0013\u008dÿ5\u009b~¹yv\u009c\u0097\u0005\u008dfúØ\u001an\u0092¥\u00136õrWëD¢\u0005qÈtD\u0099*\u0001\u0097Õ¹\u0089\u009cBÍ¤[¼(\u0005\u008b1@\u0093\tp]]E\u00104×\u009b¢ç\\\u001e\"\u0092ª¨y\u0013:v§";
                  var17 = "\u0098Í\u007fç¶O\u00ad\u0013\u008dÿ5\u009b~¹yv\u009c\u0097\u0005\u008dfúØ\u001an\u0092¥\u00136õrWëD¢\u0005qÈtD\u0099*\u0001\u0097Õ¹\u0089\u009cBÍ¤[¼(\u0005\u008b1@\u0093\tp]]E\u00104×\u009b¢ç\\\u001e\"\u0092ª¨y\u0013:v§"
                     .length();
                  var14 = '@';
                  var24 = -1;
            }

            var25 = var15.substring(++var24, var24 + var14);
            var10001 = 0;
         }
      }
   }

   @Override
   public boolean method_25421() {
      int var10000 = 2 & 5;
      boolean var10002 = true;
      return (boolean)var10000;
   }

   public void method_16014(double var1, double var3) {
      long var5 = a ^ 133934787610122L;
      super.method_16014(var1, var3);
      long var10000 = 7468500689774341780L;
      long var10001 = 7472265657643421012L;
      C_B4FC8B var7 = C_D4316F.π.Է();
      var10001 = 7474913702320995297L;
      WindowHandlerBase var8 = var7.getWindowHandler();
      long var10003 = 7475866260427981440L;
      var8.mouseMoved(var1, var3);
   }

   @Override
   public void method_25426() {
      super.method_25426();
   }

   @Override
   public void method_25419() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_0DF0B1.a J
      // 03: ldc2_w 30892817105015
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 4
      // 0b: ldc2_w -2177542127326032137
      // 0e: lload 1
      // 0f: pop2
      // 10: pop2
      // 11: invokestatic org/rusherhack/client/impl/C_93551E.ϵ ()I
      // 14: aload 4
      // 16: invokespecial org/rusherhack/client/impl/C_93551E.method_25419 ()V
      // 19: istore 3
      // 1a: ldc2_w -2172964802344654615
      // 1d: lload 1
      // 1e: pop2
      // 1f: pop2
      // 20: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 23: ldc2_w -2179551278741881749
      // 26: lload 1
      // 27: pop2
      // 28: pop2
      // 29: invokevirtual org/rusherhack/client/C_D4316F.ę ()Lorg/rusherhack/client/impl/C_00B3D6;
      // 2c: ldc2_w -2178547927752388845
      // 2f: lload 1
      // 30: pop2
      // 31: pop2
      // 32: invokevirtual org/rusherhack/client/impl/C_00B3D6.getVisibleWindows ()Ljava/util/List;
      // 35: ldc2_w -2179005025512674481
      // 38: lload 1
      // 39: pop2
      // 3a: pop2
      // 3b: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 40: dup
      // 41: astore 0
      // 42: ldc2_w -2178884697707475340
      // 45: lload 1
      // 46: pop2
      // 47: pop2
      // 48: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 4d: ifeq 96
      // 50: aload 0
      // 51: ldc2_w -2179691442122657112
      // 54: lload 1
      // 55: pop2
      // 56: pop2
      // 57: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 5c: checkcast org/rusherhack/client/api/feature/window/Window
      // 5f: ldc2_w -2179449200856570667
      // 62: lload 1
      // 63: pop2
      // 64: pop2
      // 65: invokevirtual org/rusherhack/client/api/feature/window/Window.getRootView ()Lorg/rusherhack/client/api/ui/window/view/WindowView;
      // 68: ldc2_w -2179633436044742541
      // 6b: lload 1
      // 6c: pop2
      // 6d: pop2
      // 6e: invokevirtual org/rusherhack/client/api/ui/window/view/WindowView.unfocus ()V
      // 71: iload 3
      // 72: ifeq c1
      // 75: goto 85
      // 78: ldc2_w -2179155878013996764
      // 7b: lload 1
      // 7c: pop2
      // 7d: pop2
      // 7e: checkcast net/minecraft/class_151
      // 81: invokestatic org/rusherhack/client/impl/C_0DF0B1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 84: athrow
      // 85: aload 0
      // 86: goto 42
      // 89: ldc2_w -2179155878013996764
      // 8c: lload 1
      // 8d: pop2
      // 8e: pop2
      // 8f: checkcast net/minecraft/class_151
      // 92: invokestatic org/rusherhack/client/impl/C_0DF0B1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 95: athrow
      // 96: aload 4
      // 98: new net/minecraft/class_11909
      // 9b: dup
      // 9c: dconst_0
      // 9d: dup2
      // 9e: new net/minecraft/class_11910
      // a1: dup
      // a2: bipush 3
      // a3: bipush 2
      // a4: ishr
      // a5: bipush 1
      // a6: dup
      // a7: pop2
      // a8: bipush 5
      // a9: bipush 3
      // aa: ishr
      // ab: bipush 1
      // ac: dup
      // ad: pop2
      // ae: invokespecial net/minecraft/class_11910.<init> (II)V
      // b1: invokespecial net/minecraft/class_11909.<init> (DDLnet/minecraft/class_11910;)V
      // b4: ldc2_w -2178650644753283990
      // b7: lload 1
      // b8: pop2
      // b9: pop2
      // ba: checkcast net/minecraft/class_11909
      // bd: invokevirtual org/rusherhack/client/impl/C_0DF0B1.method_25406 (Lnet/minecraft/class_11909;)Z
      // c0: pop
      // c1: return
   }

   @Override
   public boolean method_25402(class_11909 var1, boolean var2) {
      long var3 = a ^ 731759080461L;
      long var10004 = 6176772239864406743L;
      double var5 = var1.comp_4798();
      long var10003 = 6178745258241275806L;
      double var7 = var1.comp_4799();
      long var10002 = 6170726819953759554L;
      int var9 = var1.method_74245();
      boolean var14;
      if (!(var14 = super.method_25402(var1, var2))) {
         long var21 = 6170504011952643219L;
         long var29 = 6176031016837381971L;
         C_B4FC8B var22 = C_D4316F.π.Է();
         var29 = 6177605062463310310L;
         WindowHandlerBase var13 = var22.getWindowHandler();
         long var10005 = 6178858217813762409L;
         var13.mouseClicked(var5, var7, var9);
         return var14;
      } else {
         long var16 = 6170504011952643219L;
         long var10001 = 6177444565453752337L;
         C_00B3D6 var17 = C_D4316F.π.ę();
         var10001 = 6178413678048148329L;
         List var18 = var17.getVisibleWindows();
         var10001 = 6176830700714991413L;
         Iterator var12;
         Iterator var19 = var12 = var18.iterator();

         try {
            while (true) {
               var10001 = 6176994046909757966L;
               if (!var19.hasNext()) {
                  return var14;
               }

               var10001 = 6177305485479200466L;
               Window var20 = (Window)var12.next();
               int var28 = 2 & 5;
               boolean var32 = true;
               var10002 = 6177152155129459067L;
               var20.setFocused((boolean)var28);
               var19 = var12;
            }
         } catch (class_151 var10) {
            var10001 = 6176697836401050974L;
            throw a(var10);
         }
      }
   }

   public boolean method_25400(class_11905 var1) {
      long var2 = a ^ 130167814098043L;
      long var10003 = 3299719547561750400L;
      int var5 = var1.comp_4793();
      long var10002 = 3299345156791067211L;
      var1.comp_4794();
      long var10001 = 3302403504989021413L;
      var10002 = 3297723124007405349L;
      C_B4FC8B var6 = C_D4316F.π.Է();
      var10002 = 3300353318805090704L;
      WindowHandlerBase var7 = var6.getWindowHandler();
      char var10 = (char)var5;
      var10003 = 3299792635092301050L;
      var7.charTyped(var10);
      return super.method_25400(var1);
   }

   @Override
   public void method_25394(class_332 var1, int var2, int var3, float var4) {
      long var5 = a ^ 65652931050227L;
      super.method_25394(var1, var2, var3, var4);
      WindowHandlerBase var7 = d<"W">(d<"W">(d<"ÿ">(1971507536315028077L, var5), 1966824406483055021L, var5), 1965108816313354008L, var5);
      RenderContext var9 = new RenderContext(var1, var4);
      d<"W">(var7, var9, (double)var2, (double)var3, 1965620812321079800L, var5);
   }

   @Override
   public void method_25393() {
      long var1 = a ^ 16808925455583L;
      long var10000 = -4219864780473250751L;
      long var10001 = -4222225122253574271L;
      C_B4FC8B var3 = C_D4316F.π.Է();
      var10001 = -4221758576957499084L;
      WindowHandlerBase var4 = var3.getWindowHandler();
      var10001 = -4220926495450741244L;
      var4.tick();
      super.method_25393();
   }

   public C_0DF0B1() {
      long var1 = a ^ 126190118159522L;
      C_0DF0B1 var3 = this;
      short var10001 = 13877;
      long var10002 = 5049647982642289814L ^ var1;
      super("Windows");

      try {
         int var10003 = 18902;
         long var24 = 1887786176559194996L ^ var1;
         var24 = -1940371270048551133L;
         String var17 = C_78E698.ġ("u t=b'o4d>(2u4w=n6tzt6u0b;tzp<i1h\"t{t#`");
         int var26 = b<"m">(755, 3345814412361451721L ^ var1);
         boolean var29 = true;
         int var10005 = b<"m">(30907, 5551972118054548099L ^ var1);
         boolean var10007 = true;
         VectorGraphic var9 = new VectorGraphic(var17, var26, var10005);
         long var18 = -1939501405377529085L;
         Ŏ = var9;
         var10002 = -1939764453088360224L;
         var3.R(var9);
         short var15 = 29930;
         long var19 = 891578633276399179L ^ var1;
         long var20 = -1942162769267453241L;
         String var16 = "rusherhack/graphics/windows/default_icon.svg";
         var10003 = b<"m">(5502, 3265920990260420421L ^ var1);
         boolean var28 = true;
         int var27 = b<"m">(20973, 4722770606913788884L ^ var1);
         var29 = true;
         VectorGraphic var6 = new VectorGraphic(var16, var10003, var27);
         long var10 = -1940139174446987287L;
         Ⱥ = var6;
      } catch (Throwable var4) {
         long var10000 = -1939654660566465933L;
         Logger var5 = C_D4316F.Ԥ;
         var10001 = 2039;
         var10002 = 3086022607033134423L ^ var1;
         var10002 = -1940371270048551133L;
         String var8 = C_78E698.ġ("A4n9b1'!huk:f1'\"n;c:pun6h;to'");
         int var10004 = 3 & 5;
         Object[] var13 = new Object[3 & 5];
         int var22 = 1;
         var22 = 5 >> 3;
         boolean var10006 = true;
         var13[var22] = var4;
         d<"W">(var5, var8, var13, -1940527654281077820L, var1);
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
      // 00: getstatic org/rusherhack/client/impl/C_0DF0B1.a J
      // 03: ldc2_w 68932382901340
      // 06: lxor
      // 07: lstore 9
      // 09: ldc2_w 7344511524995140316
      // 0c: lload 9
      // 0e: pop2
      // 0f: pop2
      // 10: invokestatic org/rusherhack/client/impl/C_93551E.ϵ ()I
      // 13: aload 0
      // 14: dload 1
      // 15: dload 3
      // 16: dload 5
      // 18: dload 7
      // 1a: invokespecial org/rusherhack/client/impl/C_93551E.method_25401 (DDDD)Z
      // 1d: istore 5
      // 1f: istore 11
      // 21: ldc2_w 7346275543349750978
      // 24: lload 9
      // 26: pop2
      // 27: pop2
      // 28: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 2b: ldc2_w 7342157562444107522
      // 2e: lload 9
      // 30: pop2
      // 31: pop2
      // 32: invokevirtual org/rusherhack/client/C_D4316F.Է ()Lorg/rusherhack/client/impl/C_B4FC8B;
      // 35: ldc2_w 7343819620472125879
      // 38: lload 9
      // 3a: pop2
      // 3b: pop2
      // 3c: invokevirtual org/rusherhack/client/impl/C_B4FC8B.getWindowHandler ()Lorg/rusherhack/client/api/ui/window/WindowHandlerBase;
      // 3f: dload 1
      // 40: dload 3
      // 41: dload 7
      // 43: ldc2_w 7344534819995974041
      // 46: lload 9
      // 48: pop2
      // 49: pop2
      // 4a: invokevirtual org/rusherhack/client/api/ui/ElementHandlerBase.mouseScrolled (DDD)Z
      // 4d: iload 11
      // 4f: ifeq 7d
      // 52: ifeq 7b
      // 55: goto 66
      // 58: ldc2_w 7343462167403099407
      // 5b: lload 9
      // 5d: pop2
      // 5e: pop2
      // 5f: checkcast net/minecraft/class_151
      // 62: invokestatic org/rusherhack/client/impl/C_0DF0B1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 65: athrow
      // 66: bipush 4
      // 67: bipush 5
      // 68: ixor
      // 69: dup
      // 6a: dup
      // 6b: pop2
      // 6c: ireturn
      // 6d: ldc2_w 7343462167403099407
      // 70: lload 9
      // 72: pop2
      // 73: pop2
      // 74: checkcast net/minecraft/class_151
      // 77: invokestatic org/rusherhack/client/impl/C_0DF0B1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7a: athrow
      // 7b: iload 5
      // 7d: ireturn
   }

   @Override
   public boolean method_25406(class_11909 var1) {
      long var2 = a ^ 2633253167449L;
      long var10004 = -9156856603289356413L;
      double var4 = var1.comp_4798();
      long var10003 = -9157134312326667574L;
      double var6 = var1.comp_4799();
      long var10002 = -9153898749478436842L;
      int var9 = var1.method_74245();
      super.method_25406(var1);
      long var10001 = -9154117665970943545L;
      var10002 = -9159853578242676217L;
      C_B4FC8B var10 = C_D4316F.π.Է();
      var10002 = -9156027097479373646L;
      WindowHandlerBase var11 = var10.getWindowHandler();
      long var10005 = -9157601847626041553L;
      var11.mouseReleased(var4, var6, var9);
      int var14 = 3 & 5;
      return (boolean)(3 & 5);
   }

   public boolean method_25404(class_11908 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_0DF0B1.a J
      // 03: ldc2_w 119527735720943
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: astore 7
      // 0b: ldc2_w 6511818182049229097
      // 0e: lload 2
      // 0f: pop2
      // 10: pop2
      // 11: invokestatic org/rusherhack/client/impl/C_93551E.Ғ ()I
      // 14: aload 1
      // 15: dup
      // 16: dup_x1
      // 17: ldc2_w 6511254085195124100
      // 1a: lload 2
      // 1b: pop2
      // 1c: pop2
      // 1d: invokevirtual net/minecraft/class_11908.comp_4795 ()I
      // 20: istore 5
      // 22: ldc2_w 6503249691486445536
      // 25: lload 2
      // 26: pop2
      // 27: pop2
      // 28: invokevirtual net/minecraft/class_11908.comp_4796 ()I
      // 2b: istore 6
      // 2d: ldc2_w 6509836668285153867
      // 30: lload 2
      // 31: pop2
      // 32: pop2
      // 33: invokevirtual net/minecraft/class_11908.comp_4797 ()I
      // 36: istore 0
      // 37: istore 4
      // 39: ldc2_w 6503308548020654961
      // 3c: lload 2
      // 3d: pop2
      // 3e: pop2
      // 3f: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 42: ldc2_w 6509891015349235889
      // 45: lload 2
      // 46: pop2
      // 47: pop2
      // 48: invokevirtual org/rusherhack/client/C_D4316F.Է ()Lorg/rusherhack/client/impl/C_B4FC8B;
      // 4b: ldc2_w 6510286470140446212
      // 4e: lload 2
      // 4f: pop2
      // 50: pop2
      // 51: invokevirtual org/rusherhack/client/impl/C_B4FC8B.getWindowHandler ()Lorg/rusherhack/client/api/ui/window/WindowHandlerBase;
      // 54: iload 5
      // 56: iload 6
      // 58: iload 0
      // 59: ldc2_w 6503419217909073253
      // 5c: lload 2
      // 5d: pop2
      // 5e: pop2
      // 5f: invokevirtual org/rusherhack/client/api/ui/window/WindowHandlerBase.keyTyped (III)Z
      // 62: iload 4
      // 64: ifne 94
      // 67: ifeq 8e
      // 6a: goto 7a
      // 6d: ldc2_w 6510628272376433340
      // 70: lload 2
      // 71: pop2
      // 72: pop2
      // 73: checkcast net/minecraft/class_151
      // 76: invokestatic org/rusherhack/client/impl/C_0DF0B1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 79: athrow
      // 7a: bipush 3
      // 7b: bipush 5
      // 7c: iand
      // 7d: dup
      // 7e: dup
      // 7f: pop2
      // 80: ireturn
      // 81: ldc2_w 6510628272376433340
      // 84: lload 2
      // 85: pop2
      // 86: pop2
      // 87: checkcast net/minecraft/class_151
      // 8a: invokestatic org/rusherhack/client/impl/C_0DF0B1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8d: athrow
      // 8e: aload 7
      // 90: aload 1
      // 91: invokespecial org/rusherhack/client/impl/C_93551E.method_25404 (Lnet/minecraft/class_11908;)Z
      // 94: ireturn
   }

   @Override
   public float Ǩ() {
      long var1 = a ^ 39177792920214L;
      long var10000 = 4267490223125705224L;
      long var10001 = 4264495943093686728L;
      C_B4FC8B var3 = C_D4316F.π.Է();
      var10001 = 4260510909133531005L;
      WindowHandlerBase var4 = var3.getWindowHandler();
      var10001 = 4261572822346247402L;
      return var4.getScale();
   }

   @Override
   public boolean method_25403(class_11909 var1, double var2, double var4) {
      return super.method_25403(var1, var2, var4);
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static String b(byte[] var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 4029;
      if (e[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])f.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               f.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_0DF0B1", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = d[var5].getBytes("ISO-8859-1");
         e[var5] = b(((Cipher)var4[0]).doFinal(var9));
      }

      return e[var5];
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
         throw new RuntimeException("org/rusherhack/client/impl/C_0DF0B1" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 12071;
      if (h[var3] == null) {
         byte[] var4 = new byte[]{
            (byte)((int)(var1 >>> 56)),
            (byte)((int)(var1 >>> 48)),
            (byte)((int)(var1 >>> 40)),
            (byte)((int)(var1 >>> 32)),
            (byte)((int)(var1 >>> 24)),
            (byte)((int)(var1 >>> 16)),
            (byte)((int)(var1 >>> 8)),
            (byte)((int)var1)
         };
         long var5 = g[var3];
         byte[] var7 = new byte[]{
            (byte)((int)(var5 >>> 56)),
            (byte)((int)(var5 >>> 48)),
            (byte)((int)(var5 >>> 40)),
            (byte)((int)(var5 >>> 32)),
            (byte)((int)(var5 >>> 24)),
            (byte)((int)(var5 >>> 16)),
            (byte)((int)(var5 >>> 8)),
            (byte)((int)var5)
         };
         Long var8 = Thread.currentThread().threadId();
         Object[] var9 = (Object[])i.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               i.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/C_0DF0B1", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         h[var3] = var15;
      }

      return h[var3];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_0DF0B1" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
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
               case 0 -> 10;
               case 1 -> 54;
               case 2 -> 53;
               case 3 -> 8;
               case 4 -> 4;
               case 5 -> 37;
               case 6 -> 9;
               case 7 -> 57;
               case 8 -> 39;
               case 9 -> 28;
               case 10 -> 58;
               case 11 -> 46;
               case 12 -> 60;
               case 13 -> 18;
               case 14 -> 12;
               case 15 -> 26;
               case 16 -> 43;
               case 17 -> 27;
               case 18 -> 22;
               case 19 -> 48;
               case 20 -> 14;
               case 21 -> 15;
               case 22 -> 63;
               case 23 -> 1;
               case 24 -> 50;
               case 25 -> 11;
               case 26 -> 13;
               case 27 -> 34;
               case 28 -> 49;
               case 29 -> 30;
               case 30 -> 25;
               case 31 -> 55;
               case 32 -> 19;
               case 33 -> 38;
               case 34 -> 24;
               case 35 -> 21;
               case 36 -> 32;
               case 37 -> 23;
               case 38 -> 7;
               case 39 -> 6;
               case 40 -> 45;
               case 41 -> 52;
               case 42 -> 20;
               case 43 -> 41;
               case 44 -> 40;
               case 45 -> 59;
               case 46 -> 35;
               case 47 -> 31;
               case 48 -> 42;
               case 49 -> 62;
               case 50 -> 33;
               case 51 -> 56;
               case 52 -> 5;
               case 53 -> 29;
               case 54 -> 44;
               case 55 -> 0;
               case 56 -> 16;
               case 57 -> 2;
               case 58 -> 17;
               case 59 -> 36;
               case 60 -> 3;
               case 61 -> 47;
               case 62 -> 61;
               default -> 51;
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

   private static void c() {
      l[0] = "C\u001f/2\u0002k_\u0005-n\u0018\u007fO\u0006f\u007f\u001cwI\u0003<2Я";
      l[1] = "\bCL(Xm\u0014YNtBy\u0004Z\u0005eFq\u0002__(Cu\u0017]\u0005Ҧ";
      l[2] = "@>'\u001by\u0018\\$%Gc\fL'nVg\u0004J\"4\u001bj\u001dFb5\\%\u001aF\"$Z|Cx%.Qd\u001ag-.Qg\b]\u000e!Fn";
      l[3] = "TB>4{(HX<ha<X[wye4^^-4h-R\u001e,s'\u0018WU4\u007fg)sQ7~e8Ir8il";
      l[4] = "6\u001c#M\u0014f*\u0006!\u0011\u000er:\u0005j\u0000\nz<\u00000M\u0007c0@6\u0006\bw<\u001cj1\u0003}=\u000b6 \t}-\u000b<\u0017";
      l[5] = double.class;
      m[5] = "java/lang/Double";
      l[6] = void.class;
      m[6] = "java/lang/Void";
      l[7] = "Tm/\u000b\u0014\u0013Tm8W\u0018\u001cN&8I\u0018\tIWj\u0014@J\u0003";
      l[8] = int.class;
      m[8] = "java/lang/Integer";
      l[9] = float.class;
      m[9] = "java/lang/Float";
      l[10] = "j/Wi\bnv5U5\u0012zf6\u001e$\u0016r`3Di\u0013vu1\u001eƶ";
      l[11] = "c[N>q\u0014}STq\u0013\bzN";
      l[12] = "[\u0007:\u001fnaG\u001d8CtuW\u001esRp}Q\u001b)\u001f}d][(X2c]\u001b9^k:B\u001c8F2C]\u001b9^kB]\u0010*";
      l[13] = "OHkqBFQ@q>%G@[|d\u0003A";
      l[14] = "P%3\u001e\t\u0019[*\"Qh\u0017P!&\u000b";
      l[15] = "5aG\u0005'q){EY=e9x\u000eH9m?}T\u00054t3=FN4p/aE\u0005\"m4wO\\{S3}DD\"";
      l[16] = "E<2\u0015y<Y&0Ic(I%{Xg O !\u0015b$Z\"{́";
      l[17] = "_R(f~u_R?:rzE\u0019?$roBhm}\"";
      l[18] = boolean.class;
      m[18] = "java/lang/Boolean";
      l[19] = "SwQ\u0017g%OmSK}1_n\u0018Zy9YkB\u0017|=Li\u0018Ī";
      l[20] = "J#<G:\bJ#+\u001b6\u0007Ph+\u00056\u0012W\u0019yXnQ\u0011";
      l[21] = char.class;
      m[21] = "java/lang/Character";
      l[22] = ".T#\u001a&0.T4F*?4\u001f4X**3nf\u0005rix";
      l[23] = "q\u0019|76nm\u0003~k,z}\u00005z(r{\u0005o7%kwEi|*\u007f{\u00195~6zn\u0003rzjRY\u0019zi,r}";
      l[24] = "\b\u0016F\f[K\u0014\fDPA_\u0004\u000f\u000fAFL\u0002JMMNY\u000e\nF\f`r\b\u0003";
      l[25] = "I\u000fg\r/9B\u0000vBR!Q\u0007\u007f\u000b";
      l[26] = ":ZmsZ\u007fOzf|K0.tmwOjZ";
      l[27] = "\u000f\u0011%<o\u0000\u0013\u000b'`u\u0014\u0003\blqr\u0007\u0005M.}z\u0012\t\r%<Q\u001a\u0007\u0004'`";
      l[28] = "]\u0007|};qA\u001d~!!eQ\u001e50%mW\u001bo} iB\u00195į";
      l[29] = "s\u000b2/V`o\u00110sLt\u007f\u0012{bH|y\u0017!/EeuW h\nPp\u001c8dJa^\u0018&d";
      l[30] = "\u000bH{F\u001f\nYQ{V/\u0011\u0002Sxj\u0013ET\t\u0000\u0000I\u0017\u001a\f1@U\n\u00056";
      l[31] = "}hj~R\u0018'kjGԕ&h+ .IGsm<G";
      l[32] = "\u0011\\O&\u0002e\u001fV]=atGVF.\u001cr!\u0004Nx\u0011sQJP'Z\t";
      l[33] = "TB`P~c\u0015\u001c*A\u0013;\b\u000e'!\"'\u0014@2^rl^\u0000[";
      l[34] = "\u007f@x\fi\u0007qO`\f\u0000Ĥ\u0015O4K}\rkNu\u00198";
      l[35] = "jU@\u001dI\u00170V@$Ġ)1\bA^VM~\u0016MA1";
      l[36] = "]59\u0010xFFs%ytJP\u0010\"\u001fw@S\u000f*\u001fwCA5CC#^\u0014s)\u0006tCWO";
      l[37] = "&\u001bH\u0016<C)\u0013\u0004HW\u0015\"\u001dbL0\u0006\u0011\u0000UTWJ+\u000f[H;D!\u001d@+";
      l[38] = "\u001f\u001f\u0011\u0000\u0016u\u001a\n\u0003\u0004(\u0010s\u001b^_U%\r\u001a\u001f\r\u0010JO\u001b]\u0010R:\u0001\u0005\u0002[(";
      l[39] = "Dn\u0001|9_\u001em\u0001EխaA/U#*YK=\u000f#";
      l[40] = "#W\u0013\u001cU,aW\u000b\u001am?yP\u0001-Qk/\u0005yA\t7e\n\u0013APh{5";
      l[41] = "vcC\u0015A\u0006xl[\u0015(\n\u001ciCTV[}sJ\fYcvq\b\u0013\u0010\u0002lxP\u001c(";
      l[42] = "FpxfE>\u0010$|y*`\u001b<~mob\u0002,i\u0000\u0011a\u001f::j\u00118@$\u0005;Nf\u0007~o;\u00179\u0019A9o\u0017u\u00061wqH>|";
      l[43] = "mVH{MYm\u0007Mxp\u0003!\u0004Y-\f\u0005'i\u0012xK\u00130WS&\u0001\u0002]";
      l[44] = "PwO3~+\u0006#K,\u0011j\u0007 ^8k\u0010P:S-ro\u000e&@9\u0011+\u000e%Ij{+WzWU*t\t=\r?*-V#2i~-\u001a<B'`rQF";
      l[45] = ",g./Q'm9d><yt S3Le\u001d0i3Mfp'vf[\u0019";
      l[46] = "r=$GVc|2<G?cu!6XSQ\"`j\u0007\u0001\u0006%?<Y\u0007~g?$_?md0'@Rz{e1?";
      l[47] = "*L+!%w%Dg\u007fN5.J\u0015{%38[7\u001c%2.G$q2-{Q[ !s3L+n?,x6";
      l[48] = "j4\u0013#I9/c\u000e`u/1g\t\u001bI<m|\u0010k\u0007\"27j";
      l[49] = "jZ\u0006<PQ%D\n#7Z8Bi'LT?ZZ\u0019VS9YH=7\u0005jU\b{\f\u0005;P\u000bF";
      l[50] = "pg3]CX\"~3MsCy|0qO\u0017/$H\u001b\u0015Ea#y[\tX~\u0019";
      l[51] = "J\u0006\u0002q3dTL\bzHy_\u000e\fdHtN\u0016\b!/~A\u0017\u0014\u001e)*^\u0018R{)nA\rk\"')U\u000e\u001bl9v\u001et";
      l[52] = "FU\nW>\u0006\u0004U\u0012Q\u0006\u0015\u001cR\u0018f:AJ\u0006`\nb\u001d\u0000\b\n\n;B\u001e7";
      l[53] = "ZD\u001c8F\u0006\f\u0010\u0018')R\r\t:5@Y\ru_7H^XO\u000b#QE`";
      l[54] = "<%v\u0002z\u0006/8d\f\u0004\u001f6-w'8K`t\u000fMb\u0019.r>\r~\u00041H";
      l[55] = "P\u0015Q|>x\u0006AUcQ&\rYWw\u001a'\u000bOOw=CQ@Oan)Q\u0019\u0010\u007fQx\u000eGW%;xW\u0018I\u001al%\u0007[\u0016+,9\u001aD,q-.\u001b[Af2{\r$";
      l[56] = "%xyL]\u0006+waL4ɑOw5\u000bI\f1vtY\f";
      l[57] = "DqWZqk\u0012%SE\u001e5\u0019=QQE;\u0004'NXs<~{N_eo\u0014{\u0017\u0000{PE$IG!:E}\u0016Y\u001ek\u001a#Q\u0003tkC|O<u,\u00131UQb3F'*";
      l[58] = "AmS\u0001iEDxA\u0005WӠ-;D\f(@\u001c{X\u00117z";
      l[59] = "Z<73\u0011]I!%=oDP46\u0016S\u0010\u0006jN|\tBHk\u007f<\u0015_WQ";
      l[60] = "XqV 9{\u001d&Kc\u0005z\u0002 UDti\u000f%/uu-]/\u0012ic~\u0001IDdh`\u001d$S{=vb";
      l[61] = "n\flE\u0017kw\u000b\u007f\u0012lį\rV~J\u000f9j\\qK\u0013\u0006m]wKSagRvWl";
      l[62] = "\u007f<v\"a\u000fz)d&_ύ\u0013ja/ \n\"*}2?0";
      l[63] = "!vs\u0000[%w\"w\u001f4{|:u\u000bns\u007f*g\u001dYr\u001b|j\u0005O!q|3ZQ\u001e #m\u001d\u000bt z2\u00034#}*q\\\u0005ca7nf\bq&7t\u0016Foy|\u000e";
      l[64] = "A\u0014]V^s\u0013\r]FnhH\u000f^zR<\u001eT&\u0010\bnPP\u0017P\u0014sOj";
      l[65] = "P<\u0011\u0002a\u0016\n?\u0011;ϑ(P<\u0011\u0002a\u0016\n?\u0011";
      l[66] = "/Z$Fk:mZ<@S'\u007fD.G?\u0015-\u0004t\u001cnB/^#_isoB>@S";
      l[67] = "M%/\u0005\u000fP\br2F3Y\u001al\nLKW\u001b\u001dk[^EM,+GCZw 0PL\u0000F`,MS:J{;B\t\u000b\ng&]3Q\u000bp'B^F\u0014%1=";
      l[68] = "\u007f\u0011\u0012\u001bXIx\u001f\u0010Y=\u0004\u001c\u001d\u0005\u000b^\u0017{\u0017\n\nB(|\u0016\f\n\u0002Ov\u0019\r\u0016=";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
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

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = f(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = m[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               l[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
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
               var12 = j(992887679051419L, 0L);
            }
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = f(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = m[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = e(var23, var10, var15, var13, var14);
            if (var26 != null) {
               l[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j(992887679051419L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = f(var27[var18], var10, var15, var13, var14);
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
               var23 = j(992887679051419L, 0L);
            }
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 243 && var8 != 218 && var8 != 255 && var8 != 163) {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'W') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'Z') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 243) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 218) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 255) {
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_0DF0B1" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
