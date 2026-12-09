package org.rusherhack.client.impl;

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
import net.minecraft.class_2561;
import org.rusherhack.client.api.feature.hud.ListHudElement;
import org.rusherhack.client.api.feature.hud.ListHudElement$ListItem;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.local.LocalAccess;

public final class C_85DAD7 extends ListHudElement$ListItem {
   private final ToggleableModule μ;
   private static final long b = C_D10D50.a(4272560233344968864L, -2918918622147997873L, MethodHandles.lookup().lookupClass()).a(228546990897834L);
   private static final String c;
   private static final Object[] d = new Object[37];
   private static final String[] e = new String[37];

   @Override
   public int getColor(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_85DAD7.b J
      // 03: ldc2_w 96068985981999
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -7445489424140965800
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_C38417.Ԟ ()Z
      // 11: istore 4
      // 13: aload 0
      // 14: iload 1
      // 15: istore 0
      // 16: astore 1
      // 17: aload 1
      // 18: ldc2_w -7444871409077361444
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: getfield org/rusherhack/client/impl/C_85DAD7.μ Lorg/rusherhack/client/api/feature/module/ToggleableModule;
      // 21: ldc2_w -7447970647591729274
      // 24: lload 2
      // 25: pop2
      // 26: pop2
      // 27: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 2a: iload 4
      // 2c: ifeq 9a
      // 2f: ifeq 75
      // 32: goto 42
      // 35: ldc2_w -7444943251147420323
      // 38: lload 2
      // 39: pop2
      // 3a: pop2
      // 3b: checkcast net/minecraft/class_151
      // 3e: invokestatic org/rusherhack/client/impl/C_85DAD7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 41: athrow
      // 42: aload 1
      // 43: ldc2_w -7444787508637423076
      // 46: lload 2
      // 47: pop2
      // 48: pop2
      // 49: getfield org/rusherhack/client/impl/C_85DAD7.ͺ Lorg/rusherhack/client/impl/C_94A121;
      // 4c: ldc2_w -7444877807163774200
      // 4f: lload 2
      // 50: pop2
      // 51: pop2
      // 52: getfield org/rusherhack/client/impl/C_94A121.ձ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 55: ldc2_w -7444560257931929404
      // 58: lload 2
      // 59: pop2
      // 5a: pop2
      // 5b: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValue ()Ljava/awt/Color;
      // 5e: ldc2_w -7445082198626053609
      // 61: lload 2
      // 62: pop2
      // 63: pop2
      // 64: invokevirtual java/awt/Color.getRGB ()I
      // 67: ireturn
      // 68: ldc2_w -7444943251147420323
      // 6b: lload 2
      // 6c: pop2
      // 6d: pop2
      // 6e: checkcast net/minecraft/class_151
      // 71: invokestatic org/rusherhack/client/impl/C_85DAD7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 74: athrow
      // 75: aload 1
      // 76: ldc2_w -7444787508637423076
      // 79: lload 2
      // 7a: pop2
      // 7b: pop2
      // 7c: getfield org/rusherhack/client/impl/C_85DAD7.ͺ Lorg/rusherhack/client/impl/C_94A121;
      // 7f: ldc2_w -7448255997102478372
      // 82: lload 2
      // 83: pop2
      // 84: pop2
      // 85: getfield org/rusherhack/client/impl/C_94A121.փ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 88: ldc2_w -7444560257931929404
      // 8b: lload 2
      // 8c: pop2
      // 8d: pop2
      // 8e: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValue ()Ljava/awt/Color;
      // 91: ldc2_w -7445082198626053609
      // 94: lload 2
      // 95: pop2
      // 96: pop2
      // 97: invokevirtual java/awt/Color.getRGB ()I
      // 9a: ireturn
   }

   @Override
   public boolean shouldRemove() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_85DAD7.b J
      // 03: ldc2_w 98645994767933
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 1350587552042902090
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_C38417.Ԟ ()Z
      // 11: istore 3
      // 12: aload 0
      // 13: dup
      // 14: ldc2_w 1350169340075581454
      // 17: lload 1
      // 18: pop2
      // 19: pop2
      // 1a: getfield org/rusherhack/client/impl/C_85DAD7.ͺ Lorg/rusherhack/client/impl/C_94A121;
      // 1d: swap
      // 1e: ldc2_w 1350110178645241550
      // 21: lload 1
      // 22: pop2
      // 23: pop2
      // 24: getfield org/rusherhack/client/impl/C_85DAD7.μ Lorg/rusherhack/client/api/feature/module/ToggleableModule;
      // 27: ldc2_w 1350759559002262093
      // 2a: lload 1
      // 2b: pop2
      // 2c: pop2
      // 2d: checkcast org/rusherhack/client/api/feature/module/ToggleableModule
      // 30: invokevirtual org/rusherhack/client/impl/C_94A121.ϙ (Lorg/rusherhack/client/api/feature/module/ToggleableModule;)Z
      // 33: iload 3
      // 34: ifeq 62
      // 37: ifne 5e
      // 3a: goto 4a
      // 3d: ldc2_w 1350008306165876559
      // 40: lload 1
      // 41: pop2
      // 42: pop2
      // 43: checkcast net/minecraft/class_151
      // 46: invokestatic org/rusherhack/client/impl/C_85DAD7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 49: athrow
      // 4a: bipush 4
      // 4b: bipush 5
      // 4c: ixor
      // 4d: dup
      // 4e: dup
      // 4f: pop2
      // 50: ireturn
      // 51: ldc2_w 1350008306165876559
      // 54: lload 1
      // 55: pop2
      // 56: pop2
      // 57: checkcast net/minecraft/class_151
      // 5a: invokestatic org/rusherhack/client/impl/C_85DAD7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5d: athrow
      // 5e: bipush 0
      // 5f: bipush 1
      // 60: dup
      // 61: pop2
      // 62: ireturn
   }

   @Override
   public class_2561 getText() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_85DAD7.b J
      // 03: ldc2_w 57522874196443
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 4
      // 0b: ldc2_w -5379499315526548052
      // 0e: lload 1
      // 0f: pop2
      // 10: pop2
      // 11: invokestatic org/rusherhack/client/impl/C_C38417.Ԟ ()Z
      // 14: aload 4
      // 16: ldc2_w -5378736205464057560
      // 19: lload 1
      // 1a: pop2
      // 1b: pop2
      // 1c: getfield org/rusherhack/client/impl/C_85DAD7.μ Lorg/rusherhack/client/api/feature/module/ToggleableModule;
      // 1f: ldc2_w -5379166673397267590
      // 22: lload 1
      // 23: pop2
      // 24: pop2
      // 25: invokevirtual org/rusherhack/client/api/feature/module/Module.getName ()Ljava/lang/String;
      // 28: astore 0
      // 29: istore 3
      // 2a: ldc2_w -5379609683305742128
      // 2d: lload 1
      // 2e: pop2
      // 2f: pop2
      // 30: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 33: ldc2_w -5379735077249002400
      // 36: lload 1
      // 37: pop2
      // 38: pop2
      // 39: invokevirtual org/rusherhack/client/C_D4316F.ӡ ()Lorg/rusherhack/client/impl/C_2EDE41;
      // 3c: ldc2_w -5379239481636213934
      // 3f: lload 1
      // 40: pop2
      // 41: pop2
      // 42: invokevirtual org/rusherhack/core/bind/BindManagerBase.getBindRegistry ()Lit/unimi/dsi/fastutil/objects/Object2ObjectMap;
      // 45: aload 4
      // 47: ldc2_w -5378736205464057560
      // 4a: lload 1
      // 4b: pop2
      // 4c: pop2
      // 4d: getfield org/rusherhack/client/impl/C_85DAD7.μ Lorg/rusherhack/client/api/feature/module/ToggleableModule;
      // 50: ldc2_w -5379276348959816291
      // 53: lload 1
      // 54: pop2
      // 55: pop2
      // 56: invokeinterface it/unimi/dsi/fastutil/objects/Object2ObjectFunction.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 5b: checkcast org/rusherhack/core/bind/key/IKey
      // 5e: dup
      // 5f: astore 5
      // 61: ifnull cf
      // 64: aload 0
      // 65: aload 5
      // 67: dup
      // 68: instanceof org/rusherhack/client/api/bind/key/KeyboardKey
      // 6b: iload 3
      // 6c: ifeq a9
      // 6f: goto 7f
      // 72: ldc2_w -5378885100016918359
      // 75: lload 1
      // 76: pop2
      // 77: pop2
      // 78: checkcast net/minecraft/class_151
      // 7b: invokestatic org/rusherhack/client/impl/C_85DAD7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7e: athrow
      // 7f: ifne a8
      // 82: goto 92
      // 85: ldc2_w -5378885100016918359
      // 88: lload 1
      // 89: pop2
      // 8a: pop2
      // 8b: checkcast net/minecraft/class_151
      // 8e: invokestatic org/rusherhack/client/impl/C_85DAD7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 91: athrow
      // 92: bipush 3
      // 93: bipush 5
      // 94: iand
      // 95: dup
      // 96: dup
      // 97: pop2
      // 98: goto ac
      // 9b: ldc2_w -5378885100016918359
      // 9e: lload 1
      // 9f: pop2
      // a0: pop2
      // a1: checkcast net/minecraft/class_151
      // a4: invokestatic org/rusherhack/client/impl/C_85DAD7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a7: athrow
      // a8: bipush 0
      // a9: bipush 1
      // aa: dup
      // ab: pop2
      // ac: ldc2_w -5379685122193637364
      // af: lload 1
      // b0: pop2
      // b1: pop2
      // b2: invokeinterface org/rusherhack/core/bind/key/IKey.getLabel (Z)Ljava/lang/String; 2
      // b7: getstatic org/rusherhack/client/impl/C_85DAD7.c Ljava/lang/String;
      // ba: swap
      // bb: ldc "]"
      // bd: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // c2: ldc2_w -5379049362413259762
      // c5: lload 1
      // c6: pop2
      // c7: pop2
      // c8: checkcast java/lang/String
      // cb: invokevirtual java/lang/String.concat (Ljava/lang/String;)Ljava/lang/String;
      // ce: astore 0
      // cf: aload 0
      // d0: ldc2_w -5379410053904942213
      // d3: lload 1
      // d4: pop2
      // d5: pop2
      // d6: checkcast java/lang/String
      // d9: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // dc: areturn
   }

   public C_85DAD7(C_94A121 var1, ListHudElement var2, ToggleableModule var3) {
      super(this.ͺ = var1, var2);
      this.μ = var3;
   }

   static {
      b();
      long var0 = b ^ 87125688474692L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("¸Tî\u001a+L\u000e\u0088".getBytes("ISO-8859-1"));
      String var5 = a(var4).intern();
      byte var10001 = -1;
      c = var5;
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
               case 0 -> 14;
               case 1 -> 25;
               case 2 -> 57;
               case 3 -> 17;
               case 4 -> 19;
               case 5 -> 59;
               case 6 -> 61;
               case 7 -> 12;
               case 8 -> 45;
               case 9 -> 10;
               case 10 -> 13;
               case 11 -> 35;
               case 12 -> 21;
               case 13 -> 33;
               case 14 -> 30;
               case 15 -> 41;
               case 16 -> 7;
               case 17 -> 11;
               case 18 -> 31;
               case 19 -> 29;
               case 20 -> 43;
               case 21 -> 0;
               case 22 -> 47;
               case 23 -> 50;
               case 24 -> 20;
               case 25 -> 28;
               case 26 -> 49;
               case 27 -> 53;
               case 28 -> 18;
               case 29 -> 38;
               case 30 -> 1;
               case 31 -> 15;
               case 32 -> 58;
               case 33 -> 56;
               case 34 -> 62;
               case 35 -> 54;
               case 36 -> 55;
               case 37 -> 4;
               case 38 -> 3;
               case 39 -> 36;
               case 40 -> 27;
               case 41 -> 6;
               case 42 -> 63;
               case 43 -> 52;
               case 44 -> 60;
               case 45 -> 39;
               case 46 -> 24;
               case 47 -> 51;
               case 48 -> 8;
               case 49 -> 37;
               case 50 -> 5;
               case 51 -> 44;
               case 52 -> 9;
               case 53 -> 46;
               case 54 -> 16;
               case 55 -> 2;
               case 56 -> 22;
               case 57 -> 42;
               case 58 -> 23;
               case 59 -> 40;
               case 60 -> 26;
               case 61 -> 34;
               case 62 -> 32;
               default -> 48;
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
      d[0] = "ft&\u0000\u000b5zn$\\\u0011!jmoM\u0015)lh5\u0000\u0010-yjoГ";
      d[1] = "VU`\u001aA|VUwFMsL\u001ewXMfKo%\u0001\u001d";
      d[2] = "\tR(ft>\u0015H*:n*\u0005Ka+j\"\u0003N;fg;\u000f\u000e)-g?\u0013R*fk$\u0002U#-(\u001f\tG($c*\u0004L*\u0005i/\u0013L*";
      d[3] = "\\2BXA\r@(@\u0004[\u0019P+\u000b\u0015\\\nVnG\u001f]\u001c\u001d\u0002L\u0018W5R.D\u0011V\nq!V\u0013";
      d[4] = "mnW}<\u001disWl!\u001d*|\u0018{&\u0001ps\u0015&=\u0016n\u007f\u001a|!ZKx\u0013m1\u00006U\u001bb7\u0017pW\u0018x";
      d[5] = "%M<\r`|9W>Qzh)Tu@~`/Q/\rsy#\u0011=Fs}?M>\r\u007ff.J7F<D%[.Ow";
      d[6] = "Cb\u0012\u0018\"wHm\u0003W_o[j\n\u001e";
      d[7] = "F]\u0014HL\\ZG\u0016\u0014VHJD]\u0005R@LA\u0007HWDYC]Ũ";
      d[8] = boolean.class;
      e[8] = "java/lang/Boolean";
      d[9] = "1jWi\u0012R1j@5\u001e]+!@+\u001eH,P\u0011rI\n";
      d[10] = "R\u001c19\u00023R\u001c&e\u000e<HW&{\u000e)O&p%Zj";
      d[11] = "l!\u001d\u0013Deg.\f\\%kl%\b\u0006";
      d[12] = "\"KA2QK>QCnK_.R\b\u007fOW(WR2Ѽ";
      d[13] = "$N\f\u001c5x8T\u000e@/l(WEQ+d.R\u001f\u001c.`;PEĲ";
      d[14] = "h?E@\u0005Lt%G\u001c\u001fXd&\f\r\u0018Kbc@\u0007\u0019])&G\u0017YpL([";
      d[15] = "H\"H\u0002CZT8J^YND;\u0001O]FB>[\u0002XBW<\u0001Ӝ";
      d[16] = "Ty\r>5\u0007Hc\u000fb/\u0013X`Ds+\u001b^e\u001e>&\u0002R%\u0019u3\u0006Re\r>\u0004\u001dWd\u0018C\"\u0006Ob\u0004w";
      d[17] = "\u0018UJb;x\u0005@\u0012@zu\u001dF";
      d[18] = int.class;
      e[18] = "java/lang/Integer";
      d[19] = "h:C`\u0011>k2\u0006tx8o)`c\u001c*oUTv\u0019-c4\u0001s\b,\u0002";
      d[20] = "\u0007\u000eWq13^\u001eQ$Aմn\u0018\u0006h+d\u0007\u001b\u000e-?";
      d[21] = "`H0&u\noC%I}o9\u00127*l\u00119]64\u0014V=S(1jVrR6I";
      d[22] = "b\tWMFlm\u0002B\"͕\tk\u0012\u0012FW72\u0002\u0014\u0013";
      d[23] = "\u001a\u0012ah\u0019\u0002\u0015\u0019t\u0007όgC\u0005\"aE\u001e\u0002\u0015'<";
      d[24] = "\u0011e[=g[M?\u0007#\u0016\bF}*=p\u000bql\u000f=m\u001bQp`g}\u0007Tz\u001f9n\u000eW\u0001";
      d[25] = "Hmjg>{\u0015 phUq\u001elGe0ss,dm+c\u0015`x~8\u001e";
      d[26] = "k\u0013h\u007f2k>\u0016y~Sel\u0013SJ\u0019\nj\u00177e?kz\u0013qeS";
      d[27] = "\u000e\u001e[=-IB\u0002H.PDU\u001dQ*,/\u000e\u001e[=-IB\u0002H.P\u0013W\u001aD>6_K\tWC";
      d[28] = "\u001e\\49f\u0015G\n=$Xռ#\fre!\u0016Z\t467j";
      d[29] = "\u0002H\u0013T\rK\u0001\u001f\u0001Wb\u001fQ^\u0018]\u000e-\u0000\u0019D\u0005Zz\u0000G\u0019D\u001f\u001cL[\nWbE\u0007CH\u0005\u0019\u0000\u0004I\u0007:";
      d[30] = "\u0016x\u0001\t\u0002\u000bOh\u0007\\rϤ\u007f=OU\u0014\b\u0006|_PI5A9\u0000\u0014\u000eLD\u007fS\u0002r";
      d[31] = "1qX-\"EobQ.YUgf8bcPzq\u0001 0U2\u001a\bh3Ja#J;6\u0002\n";
      d[32] = "KWn$ u\nGky\u001dm\t{1-rh\u001fKV| 3\u000b[/yf`\u001d'";
      d[33] = "zl\u0011vm.rjNo\u0014ӸKe\u0015$h-)o^,,\u0011";
      d[34] = ",y\u0001_\u0010<o}G\u0011l*py{\n\u0006(y\u0005\u0001^S<a|\u0004\u0018\u0000*\u001d9Z\u0002\u00128{uF\u0011\u0001E";
      d[35] = "(tr\u001f%O r-\u0006\\θ\u0019}wA?\t&uq\u001e&";
      d[36] = "u(qV0o,8w\u0003@ך\u001c> O*8u=(\n>";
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
               var12 = f(819056441704608L, 0L);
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
               var23 = f(819056441704608L, 0L);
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
               var23 = f(819056441704608L, 0L);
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
         if (var8 != 251 && var8 != 228 && var8 != 'L' && var8 != 'W') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 255) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'A') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 251) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 228) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'L') {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_85DAD7" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
