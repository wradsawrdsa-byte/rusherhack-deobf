package org.rusherhack.client.api.ui.window.view;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import net.minecraft.class_309;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.component.ParagraphComponent;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public final class RichTextView$RichTextComponent extends ParagraphComponent {
   private final class_2561 ә;
   private static final long d = C_D10D50.a(-7614622809048240279L, -1477534992530093068L, MethodHandles.lookup().lookupClass()).a(229110305074750L);
   private static final String e;
   private static final Object[] j = new Object[38];
   private static final String[] k = new String[38];

   public RichTextView$RichTextComponent(Window var1, class_2561 var2) {
      super(var1, ChatUtils.stripFormatting(var2.getString()));
      this.ә = var2;
   }

   @Nullable
   @Override
   public List<ContextAction> getContextMenu() {
      long var1 = d ^ 38100258954031L;
      ArrayList var4 = new ArrayList();
      long var10004 = -5051228194871333359L;
      ContextAction var10001 = new ContextAction(ItemUtils.$(e), () -> {
         long var1x = d ^ 39766056845025L;
         long var10000 = 2028336735038518203L;
         long var10001x = 2029830052031277931L;
         class_309 var3 = Globals.mc.field_1774;
         long var10002x = 2028556096523033878L;
         String var4x = this.getText();
         var10002x = 2029748498260238563L;
         var3.method_1455(var4x);
      });
      long var10002 = -5051318378452252518L;
      var4.add(var10001);
      return var4;
   }

   public RichTextView$RichTextComponent(Window var1, String var2) {
      super(var1, var2);
      this.ә = null;
   }

   @Override
   public void renderContent(double param1, double param3, WindowView param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/ui/window/view/RichTextView$RichTextComponent.d J
      // 03: ldc2_w 112878800302930
      // 06: lxor
      // 07: lstore 6
      // 09: ldc2_w 5880198302387554310
      // 0c: lload 6
      // 0e: invokedynamic E (JJ)Z bsm=org/rusherhack/client/api/ui/window/view/RichTextView$RichTextComponent.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: istore 8
      // 15: aload 0
      // 16: aload 5
      // 18: astore 0
      // 19: astore 5
      // 1b: aload 5
      // 1d: iload 8
      // 1f: ifne ca
      // 22: ldc2_w 5880076226642438591
      // 25: lload 6
      // 27: invokedynamic I (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=org/rusherhack/client/api/ui/window/view/RichTextView$RichTextComponent.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: ifnull c8
      // 2f: goto 3d
      // 32: ldc2_w 5880571504549973080
      // 35: lload 6
      // 37: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/window/view/RichTextView$RichTextComponent.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: aload 5
      // 3f: dup
      // 40: aload 0
      // 41: ldc2_w 5880147120750048558
      // 44: lload 6
      // 46: invokedynamic G (Ljava/lang/Object;Lorg/rusherhack/client/api/ui/window/view/WindowView;JJ)V bsm=org/rusherhack/client/api/ui/window/view/RichTextView$RichTextComponent.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: ldc2_w 5878831142875289618
      // 4e: lload 6
      // 50: invokedynamic ÿ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/font/IFontRenderer; bsm=org/rusherhack/client/api/ui/window/view/RichTextView$RichTextComponent.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: aload 5
      // 57: ldc2_w 5880076226642438591
      // 5a: lload 6
      // 5c: invokedynamic I (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=org/rusherhack/client/api/ui/window/view/RichTextView$RichTextComponent.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: aload 5
      // 63: dup_x2
      // 64: ldc2_w 5879694798151787192
      // 67: lload 6
      // 69: invokedynamic I (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/view/RichTextView$RichTextComponent.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: aload 5
      // 70: ldc2_w 5878610814007444662
      // 73: lload 6
      // 75: invokedynamic I (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/view/RichTextView$RichTextComponent.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: aload 5
      // 7c: dup
      // 7d: ldc2_w 5878408361384890111
      // 80: lload 6
      // 82: invokedynamic I (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/api/ui/window/view/RichTextView$RichTextComponent.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87: swap
      // 88: ldc2_w 5880147120750048558
      // 8b: lload 6
      // 8d: invokedynamic I (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/view/WindowView; bsm=org/rusherhack/client/api/ui/window/view/RichTextView$RichTextComponent.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: ldc2_w 5878358467684544719
      // 95: lload 6
      // 97: invokedynamic ÿ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/view/RichTextView$RichTextComponent.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c: aload 5
      // 9e: ldc2_w 5879601595698147699
      // a1: lload 6
      // a3: invokedynamic I (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/view/RichTextView$RichTextComponent.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a8: ldc2_w 5880270853161399185
      // ab: lload 6
      // ad: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;DDIDDJJ)D bsm=org/rusherhack/client/api/ui/window/view/RichTextView$RichTextComponent.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b2: ldc2_w 5880442556916596890
      // b5: lload 6
      // b7: invokedynamic G (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/api/ui/window/view/RichTextView$RichTextComponent.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bc: return
      // bd: ldc2_w 5880571504549973080
      // c0: lload 6
      // c2: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/window/view/RichTextView$RichTextComponent.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c7: athrow
      // c8: aload 5
      // ca: dload 1
      // cb: dload 3
      // cc: aload 0
      // cd: invokespecial org/rusherhack/client/api/ui/window/content/component/ParagraphComponent.renderContent (DDLorg/rusherhack/client/api/ui/window/view/WindowView;)V
      // d0: return
   }

   static {
      d();
      long var0 = d ^ 30175176326290L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("\u0007¶CfN\u0013\n\u0013".getBytes("ISO-8859-1"));
      String var5 = a(var4).intern();
      byte var10001 = -1;
      e = var5;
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

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      } else {
         Object var5 = j[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 31;
               case 1 -> 1;
               case 2 -> 39;
               case 3 -> 35;
               case 4 -> 3;
               case 5 -> 59;
               case 6 -> 33;
               case 7 -> 62;
               case 8 -> 11;
               case 9 -> 57;
               case 10 -> 38;
               case 11 -> 14;
               case 12 -> 25;
               case 13 -> 23;
               case 14 -> 0;
               case 15 -> 50;
               case 16 -> 9;
               case 17 -> 52;
               case 18 -> 58;
               case 19 -> 20;
               case 20 -> 61;
               case 21 -> 27;
               case 22 -> 43;
               case 23 -> 30;
               case 24 -> 22;
               case 25 -> 15;
               case 26 -> 7;
               case 27 -> 5;
               case 28 -> 24;
               case 29 -> 17;
               case 30 -> 29;
               case 31 -> 49;
               case 32 -> 55;
               case 33 -> 41;
               case 34 -> 44;
               case 35 -> 45;
               case 36 -> 53;
               case 37 -> 51;
               case 38 -> 40;
               case 39 -> 47;
               case 40 -> 63;
               case 41 -> 26;
               case 42 -> 18;
               case 43 -> 2;
               case 44 -> 48;
               case 45 -> 28;
               case 46 -> 34;
               case 47 -> 4;
               case 48 -> 12;
               case 49 -> 16;
               case 50 -> 37;
               case 51 -> 19;
               case 52 -> 36;
               case 53 -> 6;
               case 54 -> 8;
               case 55 -> 60;
               case 56 -> 21;
               case 57 -> 46;
               case 58 -> 13;
               case 59 -> 10;
               case 60 -> 42;
               case 61 -> 32;
               case 62 -> 54;
               default -> 56;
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

            k[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void d() {
      j[0] = "\u0010yv\u0013y\u0017\u0010yaOu\u0018\n2aQu\r\rC1\r-";
      j[1] = "\u001d@\b8m\u0013\u0016O\u0019w\u0010\u000b\u0005H\u0010>";
      j[2] = void.class;
      k[2] = "java/lang/Void";
      j[3] = "kM\u0003>}\u0018kM\u0014bq\u0017q\u0006\u0014|q\u0002vwD! ";
      j[4] = "v\u007fW%.ljeUy4xzf\u001eh0p|cD%=ip#wg3{xaC";
      j[5] = "\u0016$Ks[N\n>I/AZ\u001a=\u0002>ER\u001c8XsHK\u0010xY4\u0007L\u00108H2^\u0015\u001a9B)LU\rxO2DK\u00168I3]\u0015-3T)jT\u0014&C3LU\r";
      j[6] = "~'\u0019B?\t`/\u0003\r]\u0015g2";
      j[7] = "A_7}a;JP&2\u00005A[\"h";
      j[8] = boolean.class;
      k[8] = "java/lang/Boolean";
      j[9] = "\u0012f$>k\u0014\u000e|&bq\u0000\u001e\u007fmsu\b\u0018z7>x\u0011\u0014:6dp\r\u000e:\nd|\f(`*|j";
      j[10] = "()\b2\rh43\nn\u0017|$0A\u007f\u0013t\"5\u001b2\u001em.u\u001auQj.5\u000bs\b3$4\u0001h\u001as3u8u\u0011y(,,s\u0011i\"5\u001b";
      j[11] = double.class;
      k[11] = "java/lang/Double";
      j[12] = "\u0006NGSm[\u001aTE\u000fwO\nW\u000e\u001esG\fRTS~^\u0000\u0012U\u00141Y\u0000RD\u0012h\u0000\nSN\tz@\u001d\u0012C\u0012r^\u0006RE\u0013k\u00009]R\u001cx\\\bLH>pC\u0019SN\u0018qZ";
      j[13] = "Q\u0007\u000f*\u0002QM\u001d\rv\u0018E]\u001eFg\u001cM[\u001b\u001c*\u0011TW[\u001dm^SW\u001b\fk\u0007\nH\u001c\rs^vW\u0016\u0000P\u0015\\J#\u0001a\u0007\u0000l\u001c\u000bl$AF\u0001+k\u001dTQ\u001b\rj\u0004";
      j[14] = "\u0003\u0005_87X\u0003\u0005Hd;W\u0019NHz;B\u001e?\u001a#k";
      j[15] = "n7&@\u0003Wr-$\u001c\u0019Cb.o\r\u001dKd+5@\u0010Rhk4\u0007_Uh+%\u0001\u0006\fw,$\u0019_uh+%\u0001\u0006th 6";
      j[16] = "\u0001\u007f\u001a-AR\u0001\u007f\rqM]\u001b4\roMH\u001cE\\6\u001a\n";
      j[17] = "w\u0004u\u0003PSk\u001ew_JG{\u001d<NNO}\u0018f\u0003CVqX`HLB}\u0004<KMHlX[kMHl$wCFCj\u0013`";
      j[18] = "\u001eK~^V5\u001eKi\u0002Z:\u0004\u0000i\u001cZ/\u0003q?C\u000fd";
      j[19] = int.class;
      k[19] = "java/lang/Integer";
      j[20] = "oCWT\u001a}hKm\u0000\u0013>dT\u00012G~9\u000em\\\u0015>b\u000b\u000b\u0007D-k3T\u0018\u0003=bA\u0014XBy\u0004";
      j[21] = "q\u0005GM\u0000\u000bu\u0004^OoX*\u000eAS8\u000ft\\\u0019?\u0004FqRA\u0000\u0003N";
      j[22] = "e\u001clV_G`\u0014,\u00069\bZ\u0013!\rX\u00006T3VV";
      j[23] = "(8uGW'`84\u000692y=d'A?s:o\u00139ih<h\u0004U.zgf";
      j[24] = "\tsVFEZIbC\u0015/^Yc=\u0015PH\u000f4MVRSW\u000f\u0003\u0013\u0013]\\7R\u0018PN5";
      j[25] = "\u001c?\nu\u0019Q_?\u0007q(F\"j\rqNRD1\\bGj\u001b8\u001ak\u0010\f@i\tb(";
      j[26] = "r\u000f\u0017Lj%.\f\u000fA\u0003tC\nW\u0013qt'\u0019\u0014Th\u001d*YR^jy9\u001a\u0015G\u0003";
      j[27] = "g\rQ\u0019\u001b\u001b/\r\u0010Xu\n:\u000fBB\t!>\u0005MOuU'\tLZ\u0019\u00125RB";
      j[28] = "\u001c0\u0005WTeT0D\u0016:lE)\u0014\nF\u0014E6@\rP,L!\u0004T";
      j[29] = "  x)>!|#`$Wӈ\u0011&2qo)k,g/m";
      j[30] = "\u0012>\b.@\u001d\u001f}\u000e+\"\u0016\u0002*\u0015JX\u0013\u0000;\u0007y~\u0017\b?jy\u001f\u0001\u0013<\u000er^\u0017\u001fCUeE\u001b\u0000/\u0012w\u001e\u0015x|\u001arC\u0002\u0014;\b)Mz\u0014/\f*O\u0013\u001e\u007f\u0016,\"E\b$\u000bmN\u0002\u001a\u007f\u0005\u0015\u001d\n\u001f\"\u0012yZ\u0018D,j*R\u001d\u0019;\u0006m@F\u0017C";
      j[31] = "z\u001b(7g]s\fln\rĉ\u0013@+jg\f+\u0011 )te";
      j[32] = "f!\u0007\u0003N.b5\u0007\u0010,77PV\u001dN 3mR\u001cW\"";
      j[33] = ">S\u0010k\u001eF;[P;x\b\u0001\\]0\u0019\u0001m\u001bOk\u0017";
      j[34] = "\u0017\u0003\u0012\u000f2o\u0012\u000bR_T?EOaT2,r^I_9*EI/Y)2\u0013QHTj4\u00163";
      j[35] = "!W\u001a8I\u0018 \u0007O;pIp\u0012zj\u0000Z\u001dWM{\u0016\u001e{\f\u001ch\u001f&";
      j[36] = "\u0010woVy:Xw.\u0017\u0017 Gpt\u0017\u0017'Lr,\u0000~-\u001ch*";
      j[37] = "7$\u000bug%>3O,\rr3=lu`b\u0001 ^hm\u001da1Uuuq&#\u000e{\r";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4]);
            j[var4] = var5;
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = k[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = g(var12, var10, var11);
            if (var13 != null) {
               j[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = h(var14[var15], var10, var11);
                  if (var13 != null) {
                     j[var4] = var13;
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
               var12 = n(499027588886503L, 0L);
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = k[var4];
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
               j[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = n(499027588886503L, 0L);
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
                     j[var4] = var19;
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
               var23 = n(499027588886503L, 0L);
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
         if (var8 != 'I' && var8 != 'G' && var8 != 246 && var8 != 'c') {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 255) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'E') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'I') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'G') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 246) {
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

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/ui/window/view/RichTextView$RichTextComponent" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
