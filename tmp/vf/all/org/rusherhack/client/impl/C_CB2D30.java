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
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.animation.Easing;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class C_CB2D30 extends C_86E016 {
   public final Animation x = new Animation();
   private static Setting[] З;
   private static final long g = C_D10D50.a(-1502414625560533714L, 4143537876486430369L, MethodHandles.lookup().lookupClass()).a(73826116756351L);
   private static final long t;
   private static final Object[] L = new Object[48];
   private static final String[] M = new String[48];

   @Override
   public Color ď(boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_CB2D30.g J
      // 03: ldc2_w 106614344524015
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -2193250719792499394
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_C07718.ɝ ()[Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: iload 1
      // 15: istore 0
      // 16: astore 1
      // 17: aload 1
      // 18: ldc2_w -2192557769916220631
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: invokevirtual org/rusherhack/client/impl/C_CB2D30.ф ()Z
      // 21: aload 4
      // 23: ifnull 4d
      // 26: ifeq 4c
      // 29: goto 39
      // 2c: ldc2_w -2188862069171563907
      // 2f: lload 2
      // 30: pop2
      // 31: pop2
      // 32: checkcast net/minecraft/class_151
      // 35: invokestatic org/rusherhack/client/impl/C_CB2D30.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 38: athrow
      // 39: aload 1
      // 3a: iload 0
      // 3b: invokespecial org/rusherhack/client/impl/C_86E016.ď (Z)Ljava/awt/Color;
      // 3e: areturn
      // 3f: ldc2_w -2188862069171563907
      // 42: lload 2
      // 43: pop2
      // 44: pop2
      // 45: checkcast net/minecraft/class_151
      // 48: invokestatic org/rusherhack/client/impl/C_CB2D30.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4b: athrow
      // 4c: iload 0
      // 4d: ifeq 67
      // 50: ldc2_w -2189315234245120389
      // 53: lload 2
      // 54: pop2
      // 55: pop2
      // 56: getstatic org/rusherhack/client/impl/C_007646.Ը Ljava/awt/Color;
      // 59: areturn
      // 5a: ldc2_w -2188862069171563907
      // 5d: lload 2
      // 5e: pop2
      // 5f: pop2
      // 60: checkcast net/minecraft/class_151
      // 63: invokestatic org/rusherhack/client/impl/C_CB2D30.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 66: athrow
      // 67: ldc2_w -2192701756131845050
      // 6a: lload 2
      // 6b: pop2
      // 6c: pop2
      // 6d: getstatic org/rusherhack/client/impl/C_007646.Ą Ljava/awt/Color;
      // 70: areturn
   }

   public boolean Ѣ() {
      int var10002 = 5 >> 2;
      return (boolean)(5 >> 2);
   }

   public void с() {
      long var1 = g ^ 71360109253077L;
      long var10001 = 5811545052505630257L;
      var10001 = 5811420250730454440L;
      long var10002 = 5811302113149973396L;
      Animation var10000 = this.x.setTween(Easing.SINE_PULSE);
      var10001 = 5811539224975966064L;
      var10000 = var10000.restart();
      var10002 = 5811644966038875672L;
      var10000 = var10000.setDuration(t);
      int var8 = 3 ^ 3;
      boolean var10003 = true;
      var10002 = 5811713536233371322L;
      var10000 = var10000.setDirection((boolean)var8);
      var10001 = 5812169552432956409L;
      var10000.play();
   }

   @Override
   public int ԏ(double param1, double param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_CB2D30.g J
      // 03: ldc2_w 129272434174621
      // 06: lxor
      // 07: lstore 5
      // 09: ldc2_w 7773801688221318988
      // 0c: lload 5
      // 0e: pop2
      // 0f: pop2
      // 10: invokestatic org/rusherhack/client/impl/C_C07718.ɝ ()[Ljava/lang/String;
      // 13: astore 7
      // 15: aload 0
      // 16: ldc2_w 7777422005308284281
      // 19: lload 5
      // 1b: pop2
      // 1c: pop2
      // 1d: getfield org/rusherhack/client/impl/C_CB2D30.x Lorg/rusherhack/core/animation/Animation;
      // 20: ldc2_w 7777618991020055000
      // 23: lload 5
      // 25: pop2
      // 26: pop2
      // 27: invokevirtual org/rusherhack/core/animation/Animation.isPlaying ()Z
      // 2a: aload 7
      // 2c: ifnull b0
      // 2f: ifeq aa
      // 32: goto 43
      // 35: ldc2_w 7777027085688985615
      // 38: lload 5
      // 3a: pop2
      // 3b: pop2
      // 3c: checkcast net/minecraft/class_151
      // 3f: invokestatic org/rusherhack/client/impl/C_CB2D30.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 42: athrow
      // 43: new java/awt/Color
      // 46: dup
      // 47: bipush 1
      // 48: dup
      // 49: pop2
      // 4a: bipush 1
      // 4b: dup
      // 4c: pop2
      // 4d: bipush 2
      // 4e: bipush 5
      // 4f: iand
      // 50: bipush 1
      // 51: dup
      // 52: pop2
      // 53: bipush 5
      // 54: bipush 3
      // 55: ishr
      // 56: dup_x1
      // 57: dup_x2
      // 58: bipush 1
      // 59: dup
      // 5a: pop2
      // 5b: invokespecial java/awt/Color.<init> (IIII)V
      // 5e: ldc2_w 7773740788629644452
      // 61: lload 5
      // 63: pop2
      // 64: pop2
      // 65: invokevirtual java/awt/Color.getRGB ()I
      // 68: ldc2_w 7773372510610177449
      // 6b: lload 5
      // 6d: pop2
      // 6e: pop2
      // 6f: getstatic java/awt/Color.RED Ljava/awt/Color;
      // 72: ldc2_w 7773740788629644452
      // 75: lload 5
      // 77: pop2
      // 78: pop2
      // 79: invokevirtual java/awt/Color.getRGB ()I
      // 7c: aload 0
      // 7d: ldc2_w 7777422005308284281
      // 80: lload 5
      // 82: pop2
      // 83: pop2
      // 84: getfield org/rusherhack/client/impl/C_CB2D30.x Lorg/rusherhack/core/animation/Animation;
      // 87: ldc2_w 7773600330836959016
      // 8a: lload 5
      // 8c: pop2
      // 8d: pop2
      // 8e: invokevirtual org/rusherhack/core/animation/Animation.get ()D
      // 91: ldc2_w 7773964541598803629
      // 94: lload 5
      // 96: pop2
      // 97: pop2
      // 98: invokestatic org/rusherhack/core/utils/ColorUtils.interpolateColor (IID)I
      // 9b: ireturn
      // 9c: ldc2_w 7777027085688985615
      // 9f: lload 5
      // a1: pop2
      // a2: pop2
      // a3: checkcast net/minecraft/class_151
      // a6: invokestatic org/rusherhack/client/impl/C_CB2D30.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a9: athrow
      // aa: aload 0
      // ab: dload 1
      // ac: dload 3
      // ad: invokespecial org/rusherhack/client/impl/C_86E016.ԏ (DD)I
      // b0: ireturn
   }

   public abstract boolean ф();

   public C_CB2D30(PanelBase<?> var1, C_007646 var2) {
      super(var1, var2);
   }

   @Override
   public void render(RenderContext var1, double var2, double var4) {
      long var6 = g ^ 45469138380838L;
      long var10000 = -6243876143006433801L;
      String[] var8 = C_C07718.ɝ();
      C_CB2D30 var10 = this;
      long var10002 = -6244899682059345982L;
      var10002 = -6243611307594572397L;
      this.x.get();
      long var10001 = -6244899682059345982L;
      var10001 = -6245090205476922525L;
      if (!this.x.isPlaying()) {
      }

      label22: {
         label21: {
            try {
               var13 = var10;
               if (var8 == null) {
                  break label22;
               }

               var10001 = -6243756690470017698L;
               if (!var10.Ѣ()) {
                  break label21;
               }
            } catch (class_151 var11) {
               var10001 = -6244574971184112972L;
               throw e(var11);
            }

            long var10003 = -6243587485471320380L;
            PanelBase var18 = this.getPanel();
            var10003 = -6244017646136913650L;
            IRenderer2D var9 = var18.getRenderer();
            long var10004 = -6244783533776676899L;
            int var19 = this.ԏ(var2, var4);
            var10003 = -6244997478427122223L;
            super.Ƈ = var19;
            int var12 = var19;
            var10004 = -6244180914406330261L;
            double var22 = this.getWidth();
            int var10005 = 5 >> 3;
            boolean var10007 = true;
            long var10006 = -6243290378014304777L;
            double var24 = this.getHeight((boolean)var10005);
            var10006 = -6243406025864676317L;
            var9.drawRectangle(0.0, 0.0, var22, var24, var12);
         }

         var13 = this;
      }

      var13.render(var1, var2, var4);
   }

   public static void Q(Setting[] var0) {
      З = var0;
   }

   public static Setting[] դ() {
      return З;
   }

   static {
      long var5 = g ^ 11402930503572L;
      g();
      long var10000 = -77908102543021045L;
      if (դ() != null) {
         i<"Ú">(new Setting[1], -78142048904138378L, var5);
      }

      Cipher var0;
      Cipher var7 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var5 << var1 * 8 >>> 56));
      }

      var7.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 1428802881762632323L;
      byte[] var4 = var0.doFinal(
         new byte[]{
            (byte)((int)(var2 >>> 56)),
            (byte)((int)(var2 >>> 48)),
            (byte)((int)(var2 >>> 40)),
            (byte)((int)(var2 >>> 32)),
            (byte)((int)(var2 >>> 24)),
            (byte)((int)(var2 >>> 16)),
            (byte)((int)(var2 >>> 8)),
            (byte)((int)var2)
         }
      );
      long var8 = ((long)var4[0] & 255L) << 56
         | ((long)var4[1] & 255L) << 48
         | ((long)var4[2] & 255L) << 40
         | ((long)var4[3] & 255L) << 32
         | ((long)var4[4] & 255L) << 24
         | ((long)var4[5] & 255L) << 16
         | ((long)var4[6] & 255L) << 8
         | (long)var4[7] & 255L;
      byte var10001 = -1;
      t = var8;
   }

   private static class_151 e(class_151 var0) {
      return var0;
   }

   private static int u(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (M[var4] != null) {
         return var4;
      } else {
         Object var5 = L[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 38;
               case 1 -> 3;
               case 2 -> 9;
               case 3 -> 61;
               case 4 -> 54;
               case 5 -> 57;
               case 6 -> 40;
               case 7 -> 52;
               case 8 -> 39;
               case 9 -> 51;
               case 10 -> 13;
               case 11 -> 27;
               case 12 -> 0;
               case 13 -> 16;
               case 14 -> 1;
               case 15 -> 8;
               case 16 -> 25;
               case 17 -> 26;
               case 18 -> 30;
               case 19 -> 7;
               case 20 -> 12;
               case 21 -> 49;
               case 22 -> 36;
               case 23 -> 44;
               case 24 -> 31;
               case 25 -> 32;
               case 26 -> 11;
               case 27 -> 63;
               case 28 -> 46;
               case 29 -> 50;
               case 30 -> 23;
               case 31 -> 48;
               case 32 -> 18;
               case 33 -> 19;
               case 34 -> 58;
               case 35 -> 22;
               case 36 -> 34;
               case 37 -> 55;
               case 38 -> 33;
               case 39 -> 56;
               case 40 -> 20;
               case 41 -> 15;
               case 42 -> 14;
               case 43 -> 2;
               case 44 -> 5;
               case 45 -> 45;
               case 46 -> 35;
               case 47 -> 47;
               case 48 -> 4;
               case 49 -> 60;
               case 50 -> 17;
               case 51 -> 62;
               case 52 -> 29;
               case 53 -> 28;
               case 54 -> 43;
               case 55 -> 37;
               case 56 -> 59;
               case 57 -> 10;
               case 58 -> 42;
               case 59 -> 24;
               case 60 -> 41;
               case 61 -> 21;
               case 62 -> 6;
               default -> 53;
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

            M[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void g() {
      L[0] = "a\u0002N^&v}\u0018L\u0002<bm\u001b\u0007\u0013;qk^H\u001e=no\u0004@\u001f:-O\u001e@\u001d5wg\u001fG";
      L[1] = "\u00163&qAo\n)$-[{\u001a*o<\\h\u001co 1Zw\u00185(0]4< 26]}";
      L[2] = "Ep@59*YjBi#>Ii\tx'6OlS5\"2Zn\tA";
      L[3] = long.class;
      M[3] = "java/lang/Long";
      L[4] = boolean.class;
      M[4] = "java/lang/Boolean";
      L[5] = double.class;
      M[5] = "java/lang/Double";
      L[6] = int.class;
      M[6] = "java/lang/Integer";
      L[7] = "%.4I&*946\u0015<>)7}\u000486/2'I5/#r&\u000ez/+26\u000bz\u000f+26\u000b\u001d+/1\u0011\u0006':";
      L[8] = "5^o\\J\u0013)Dm\u0000P\u00079G&\u0011T\u000f?B|\\Y\u00163\u0002}\u001b\u0016\u0016;Bm\u001e\u00166;Bm\u001ez\u0007)I";
      L[9] = "*\u0019\u000bIU\\*\u0019\u001c\u0015YS0R\u001c\u000bYF7#NR\t";
      L[10] = "4\b /\n\f(\u0012\"s\u0010\u00188\u0011ib\u0014\u0010>\u00143/\u0011\u0014+\u0016iȣ";
      L[11] = "n\u0019\t\u007fw0r\u0003\u000b#m$b\u0000@2i,d\u0005\u001a\u007fd5hE\u001c4k!d\u0019@\u0018W o\u000f\u000b#`73/";
      L[12] = void.class;
      M[12] = "java/lang/Void";
      L[13] = "pk\\'\u0002\u0013lq^{\u0018\u0007|r\u0015j\u001c\u000fzwO'\u0019\u000bou\u0015ù";
      L[14] = "0(x\t\u001dLE\bs\u0006\f\u00038\u0010`\u0001\u0005JP";
      L[15] = "OA@op<S[B3j(CX\t\"n E]Sok$P_\tĜ";
      L[16] = "<.'_\u0014\u000f\u0015\u0017;E\u0016S\u000f\u0003+F]B\b\u0010-\u0003\u0000D\u0013\u0016!C\u0014\u000f4\u0007<Y\u001aO\u0000Y";
      L[17] = "*J:\u001cq^\u0003s&\u0006s\u0002\u0019g6\u00058\u0013\u001et0@e\u0015\u0005r<\u0000q^\"c!\u001a\u007f\u001e\u0016=";
      L[18] = "'*?l!`:?gN`m\"9";
      L[19] = "`\u001bu$ny|\u0001wxtml\u0002<is~jGg~u`|GQepc}<fcp\u007f";
      L[20] = "e\u0000>6!:n\u000f/y@4e\u0004+#";
      L[21] = "\\\u0014x\u0013\u00155\u0018M*\fzԌeMcCFu[\u000f-\u0015\u001d\u000b^\u0006,@\u00045\u001cHz\u001bz7\u0019\u0018+AEl\u0015Il|";
      L[22] = "\u0015\u0015mQ>oQL?NQ<,I~Y4kF\u001di[*Q\u0012\u000fa[k;F\u0018cEQ";
      L[23] = "\u0014:#EIz\u000f=#9Bz\r^;TTqq~!]\u0006w\u001a>z\b9rIe8ITiNeD";
      L[24] = "\r\rn\u0007g\u0004R\u001e-T\u0001ǵ2_kX9G\r\u0004g\t~";
      L[25] = "$)\r\t\u0006?drX6=\u0015\u001e\u0001>n;\u0010\u0003\u0001iJ\u00030g,\u0002\nXe";
      L[26] = "n;!l%+u<!\u0010/+p\u007f/j)Fn;!l%+u<!\u0010";
      L[27] = ">TwB7Bz\r%]X\f\u0007S$J$\fjH#J";
      L[28] = "&=\u0000\\8\u001e=:\u0000 3\u001e?I\u001aZ!\u000f\"b\u0001 r\u0018#b\u0002FuK=>gEp\u0014?u\n^w\u0014C";
      L[29] = "[ORXV\u0019@HR$]\u0019B;T^K\u001fB\u0016RB&N@\n\b\u0019_LX\u000b\f$CLY\u000bEIXKYw";
      L[30] = "X\u000eMG*{C\tM;;meRCJ;pR6\u0010E'+\u0000O\u0012]&/=";
      L[31] = "\u0010V{d\u0005R\u0013\u000ezfiԛyXy`\r\u001bC\r!u\u000f";
      L[32] = "puG+5\rs-F)Y\u001btl`<8\u001byl k'\t$-Yi?\b \u0010\u001b!fHg.Yo0\u0013\u0019";
      L[33] = "Z\u0002,5p#\u001e[~*\u001fёcZ9'\" \u001aX!&&\u001d";
      L[34] = "<b*zG&i:?xwF\u001aKTu\u0012b37n Jw1";
      L[35] = "o<:y\u0004Jt;:\u0005\fCcu]`L@vt0{K@\n";
      L[36] = "D%b\u0016\u000bb\u001c(?\u001dzm\u0014;X\u0013\u001co\u001dG=\u001c\u0004f\u0000 :\u0005\u001ahy";
      L[37] = "fzZ\u001e7C}}Zb(C\u007fB\u0006\u0012x\u0012}|D\\.I\u0003";
      L[38] = "~c\u000b&p<9f\u0001>\u001c>;uE\u0007q9=u\\2x?A'Jb ,\u007fe\u00044{Rzl\u0005abl8\"S:\u001ci1#\u0006#\"+\u007fu]]'\"~ Dcel({:a`<y!\u0005:lm>\u001c\n'pl}!\u0007d\u007f(A";
      L[39] = "\u00113oIZ\"DkzKjw\u0017*Kb \u0018F*\u007f\u0015W'\u001d&.Rj";
      L[40] = "xs\u0016h\u0019L,2Z,!ɹI~Vk]N'0D\u007fS,";
      L[41] = "{z h\u0001\u001d?#rwnՏBsunQJ~dv<\r#";
      L[42] = ",\u0017CU3\u001d%\u0019I\u000f\fF&\tD\u0017t@$\u001cU\u0000G@$\u0012Sm0[.M\u0014RkW\u007f\n)QpIxH\u0016\n|\u0018?u\u0012\u001d3\u001b>KPSe@@IU\u00034\u001a\u007f\u0012YRs'";
      L[43] = "\b\u0015\r~s?LL_a\u001cѫ1M\u0018l!<HO\u0000m%\u0001";
      L[44] = "!Fx)y e\u001f*6\u0016G\u0018O-/)w$X.}u\u001e(^\u007fx*#%\u001dp<\u0016";
      L[45] = "\u0001SL\u0006O@\u0002\u000bM\u0004#V\u0005Jt\u001dOE\b6\u0010\f\u001c\u0005\u0016\bRBJ^h";
      L[46] = "g\bHI\u001a7`\u0011VGc?7\u0012l@\u0005<7\u0014[Wco%_MA\r( UU-";
      L[47] = "\rq\t6[Q\u000e)\b47Ĥd\u007f\u000b2S\u0018^*S'Q";
   }

   private static Class v(long var0, long var2) {
      Class var5 = null;
      int var4 = u(var0, var2);
      Object var6 = L[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(M[var4]);
            L[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field k(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field l(Class var0, String var1, Class var2) {
      Field var3 = k(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = l(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field w(long var0, long var2) {
      int var4 = u(var0, var2);
      Object var5 = L[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = M[var4];
         int var7 = var6.indexOf(8);
         Class var8 = v(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = v(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = k(var12, var10, var11);
            if (var13 != null) {
               L[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = l(var14[var15], var10, var11);
                  if (var13 != null) {
                     L[var4] = var13;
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
               var12 = v(1431845998961679L, 0L);
            }
         }
      }
   }

   private static Method k(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method l(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = k(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = l(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method x(long var0, long var2) {
      int var4 = u(var0, var2);
      Object var5 = L[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = M[var4];
         int var7 = var6.indexOf(8);
         Class var8 = v(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = v(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = k(var23, var10, var15, var13, var14);
            if (var26 != null) {
               L[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = v(1431845998961679L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = l(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     L[var4] = var19;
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
               var23 = v(1431845998961679L, 0L);
            }
         }
      }
   }

   private static MethodHandle f(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'p' && var8 != 'h' && var8 != 254 && var8 != 'z') {
            var11 = x(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'W') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 218) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = w(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'p') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'h') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 254) {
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

   private static Object f(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = f(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite i(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("f".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_CB2D30" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
