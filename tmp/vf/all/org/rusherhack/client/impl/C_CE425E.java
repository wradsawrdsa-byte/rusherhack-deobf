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
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.window.PopupWindow;
import org.rusherhack.local.LocalAccess;

public final class C_CE425E extends PopupWindow {
   private static final long b = C_D10D50.a(-7628065465694439192L, -1324462246289937194L, MethodHandles.lookup().lookupClass()).a(131997624434464L);
   private static final String[] c;
   private static final String[] e;
   private static final Map j = new HashMap(13);
   private static final Object[] k = new Object[54];
   private static final String[] l = new String[54];

   public C_CE425E(C_D41B8A param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_CE425E.b J
      // 003: ldc2_w 12966402389219
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -5327034010517034747
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_4DBC7D.ę ()Z
      // 011: istore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: dup
      // 019: sipush 31650
      // 01c: ldc2_w 5856108688574447871
      // 01f: lload 2
      // 020: lxor
      // 021: pop2
      // 022: pop
      // 023: ldc "Create Profile"
      // 025: aload 0
      // 026: ldc2_w 130.0
      // 029: ldc2_w 80.0
      // 02c: invokespecial org/rusherhack/client/api/feature/window/PopupWindow.<init> (Ljava/lang/String;Lorg/rusherhack/client/api/feature/window/Window;DD)V
      // 02f: ldc2_w -5326424965358264159
      // 032: lload 2
      // 033: pop2
      // 034: pop2
      // 035: getfield org/rusherhack/client/api/feature/window/PopupWindow.rootView Lorg/rusherhack/client/api/ui/window/view/WindowView;
      // 038: dup
      // 039: astore 5
      // 03b: iload 4
      // 03d: ifne 068
      // 040: instanceof org/rusherhack/client/api/ui/window/view/SimpleView
      // 043: ifeq 079
      // 046: goto 056
      // 049: ldc2_w -5325595544256862782
      // 04c: lload 2
      // 04d: pop2
      // 04e: pop2
      // 04f: checkcast net/minecraft/class_151
      // 052: invokestatic org/rusherhack/client/impl/C_CE425E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 055: athrow
      // 056: aload 5
      // 058: goto 068
      // 05b: ldc2_w -5325595544256862782
      // 05e: lload 2
      // 05f: pop2
      // 060: pop2
      // 061: checkcast net/minecraft/class_151
      // 064: invokestatic org/rusherhack/client/impl/C_CE425E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 067: athrow
      // 068: checkcast org/rusherhack/client/api/ui/window/view/SimpleView
      // 06b: dup
      // 06c: astore 0
      // 06d: ldc2_w 10.0
      // 070: ldc2_w -5326380749606940727
      // 073: lload 2
      // 074: pop2
      // 075: pop2
      // 076: invokevirtual org/rusherhack/client/api/ui/window/view/SimpleView.setContentPadding (D)V
      // 079: new org/rusherhack/client/api/ui/window/content/ComboContent
      // 07c: dup
      // 07d: aload 1
      // 07e: invokespecial org/rusherhack/client/api/ui/window/content/ComboContent.<init> (Lorg/rusherhack/client/api/feature/window/Window;)V
      // 081: astore 0
      // 082: new org/rusherhack/client/api/ui/window/content/component/TextFieldComponent
      // 085: dup
      // 086: aload 1
      // 087: ldc2_w 100.0
      // 08a: invokespecial org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.<init> (Lorg/rusherhack/client/api/feature/window/Window;D)V
      // 08d: astore 5
      // 08f: aload 1
      // 090: aload 5
      // 092: aload 0
      // 093: dup_x1
      // 094: new org/rusherhack/client/api/ui/window/content/component/TextComponent
      // 097: aload 0
      // 098: dup
      // 099: pop2
      // 09a: dup
      // 09b: aload 1
      // 09c: sipush 16308
      // 09f: ldc2_w 370388286310466792
      // 0a2: lload 2
      // 0a3: lxor
      // 0a4: pop2
      // 0a5: pop
      // 0a6: ldc "Name: "
      // 0a8: ldc2_w -5324964847678306422
      // 0ab: lload 2
      // 0ac: pop2
      // 0ad: pop2
      // 0ae: checkcast java/lang/String
      // 0b1: invokespecial org/rusherhack/client/api/ui/window/content/component/TextComponent.<init> (Lorg/rusherhack/client/api/feature/window/Window;Ljava/lang/String;)V
      // 0b4: ldc2_w -5325208382915565522
      // 0b7: lload 2
      // 0b8: pop2
      // 0b9: pop2
      // 0ba: checkcast org/rusherhack/client/api/ui/window/content/WindowContent
      // 0bd: invokevirtual org/rusherhack/client/api/ui/window/content/ComboContent.addContent (Lorg/rusherhack/client/api/ui/window/content/WindowContent;)V
      // 0c0: ldc2_w -5325208382915565522
      // 0c3: lload 2
      // 0c4: pop2
      // 0c5: pop2
      // 0c6: checkcast org/rusherhack/client/api/ui/window/content/WindowContent
      // 0c9: invokevirtual org/rusherhack/client/api/ui/window/content/ComboContent.addContent (Lorg/rusherhack/client/api/ui/window/content/WindowContent;)V
      // 0cc: aload 0
      // 0cd: ldc2_w -5326326461645583858
      // 0d0: lload 2
      // 0d1: pop2
      // 0d2: pop2
      // 0d3: checkcast org/rusherhack/client/api/ui/window/content/WindowContent
      // 0d6: invokevirtual org/rusherhack/client/api/feature/window/PopupWindow.addContent (Lorg/rusherhack/client/api/ui/window/content/WindowContent;)V
      // 0d9: new org/rusherhack/client/api/ui/window/content/component/CheckBoxComponent
      // 0dc: dup
      // 0dd: aload 1
      // 0de: dup_x2
      // 0df: sipush 20339
      // 0e2: ldc2_w 4798322824593028139
      // 0e5: lload 2
      // 0e6: lxor
      // 0e7: pop2
      // 0e8: pop
      // 0e9: ldc "Copy Current"
      // 0eb: ldc2_w -5326842952401581690
      // 0ee: lload 2
      // 0ef: pop2
      // 0f0: pop2
      // 0f1: checkcast java/lang/String
      // 0f4: bipush 3
      // 0f5: bipush 1
      // 0f6: ishr
      // 0f7: dup
      // 0f8: dup
      // 0f9: pop2
      // 0fa: invokespecial org/rusherhack/client/api/ui/window/content/component/CheckBoxComponent.<init> (Lorg/rusherhack/client/api/feature/window/Window;Ljava/lang/String;Z)V
      // 0fd: dup
      // 0fe: astore 0
      // 0ff: ldc2_w -5326326461645583858
      // 102: lload 2
      // 103: pop2
      // 104: pop2
      // 105: checkcast org/rusherhack/client/api/ui/window/content/WindowContent
      // 108: invokevirtual org/rusherhack/client/api/feature/window/PopupWindow.addContent (Lorg/rusherhack/client/api/ui/window/content/WindowContent;)V
      // 10b: new org/rusherhack/client/api/ui/window/content/component/ButtonComponent
      // 10e: dup
      // 10f: sipush 32418
      // 112: ldc2_w 8757935466579789307
      // 115: lload 2
      // 116: lxor
      // 117: pop2
      // 118: pop
      // 119: ldc "Create"
      // 11b: ldc2_w -5324964847678306422
      // 11e: lload 2
      // 11f: pop2
      // 120: pop2
      // 121: checkcast java/lang/String
      // 124: aload 1
      // 125: dup_x1
      // 126: aload 5
      // 128: aload 0
      // 129: invokedynamic run (Lorg/rusherhack/client/impl/C_CE425E;Lorg/rusherhack/client/api/ui/window/content/component/TextFieldComponent;Lorg/rusherhack/client/api/ui/window/content/component/CheckBoxComponent;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, org/rusherhack/client/impl/C_CE425E.lambda$new$0 (Lorg/rusherhack/client/api/ui/window/content/component/TextFieldComponent;Lorg/rusherhack/client/api/ui/window/content/component/CheckBoxComponent;)V, ()V ]
      // 12e: invokespecial org/rusherhack/client/api/ui/window/content/component/ButtonComponent.<init> (Lorg/rusherhack/client/api/feature/window/Window;Ljava/lang/String;Ljava/lang/Runnable;)V
      // 131: astore 0
      // 132: aload 1
      // 133: aload 0
      // 134: ldc2_w -5326326461645583858
      // 137: lload 2
      // 138: pop2
      // 139: pop2
      // 13a: checkcast org/rusherhack/client/api/ui/window/content/WindowContent
      // 13d: invokevirtual org/rusherhack/client/api/feature/window/PopupWindow.addContent (Lorg/rusherhack/client/api/ui/window/content/WindowContent;)V
      // 140: return
   }

   static {
      i();
      long var0 = b ^ 54327019746353L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[6];
      int var7 = 0;
      String var6 = "ßm\u001f\u000f]Ý\u001fÓ<|¨ù,¤F`\u0018`U ^wÊªï\u0006pf\u0088\u0016ÝèPp\u0012\u0089Ë\u009f\u007f×$\u0010\u001e3\\\u0011{\u0007\u008d\u008bRÚìÞ.q\u008bE\u0010['&£Ç\u0017üKõPxAhâ\u0015²";
      int var8 = "ßm\u001f\u000f]Ý\u001fÓ<|¨ù,¤F`\u0018`U ^wÊªï\u0006pf\u0088\u0016ÝèPp\u0012\u0089Ë\u009f\u007f×$\u0010\u001e3\\\u0011{\u0007\u008d\u008bRÚìÞ.q\u008bE\u0010['&£Ç\u0017üKõPxAhâ\u0015²"
         .length();
      char var5 = 16;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = d(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     c = var9;
                     e = new String[6];
                     return;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var19;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label27;
                  }

                  var6 = "\u0016è\rÊ)ué\u0003É\u001cÃ¢ÊÚãJ7zaå\u001eSãÒ\u0084Ó\"\u0088ÐÓé\u0011\u0010F\u008aq\u0003\u009dSÀÖ\u0088N\u008er\u0086^¹\u001a";
                  var8 = "\u0016è\rÊ)ué\u0003É\u001cÃ¢ÊÚãJ7zaå\u001eSãÒ\u0084Ó\"\u0088ÐÓé\u0011\u0010F\u008aq\u0003\u009dSÀÖ\u0088N\u008er\u0086^¹\u001a"
                     .length();
                  var5 = ' ';
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static String d(byte[] var0) {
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

   private static String b(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 19778;
      if (e[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])j.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               j.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_CE425E", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = c[var5].getBytes("ISO-8859-1");
         e[var5] = d(((Cipher)var4[0]).doFinal(var9));
      }

      return e[var5];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_CE425E" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int G(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (l[var4] != null) {
         return var4;
      } else {
         Object var5 = k[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 54;
               case 1 -> 61;
               case 2 -> 21;
               case 3 -> 59;
               case 4 -> 14;
               case 5 -> 18;
               case 6 -> 58;
               case 7 -> 35;
               case 8 -> 27;
               case 9 -> 11;
               case 10 -> 12;
               case 11 -> 30;
               case 12 -> 43;
               case 13 -> 19;
               case 14 -> 40;
               case 15 -> 52;
               case 16 -> 42;
               case 17 -> 47;
               case 18 -> 16;
               case 19 -> 57;
               case 20 -> 34;
               case 21 -> 2;
               case 22 -> 32;
               case 23 -> 49;
               case 24 -> 48;
               case 25 -> 62;
               case 26 -> 15;
               case 27 -> 13;
               case 28 -> 55;
               case 29 -> 53;
               case 30 -> 46;
               case 31 -> 51;
               case 32 -> 56;
               case 33 -> 5;
               case 34 -> 6;
               case 35 -> 39;
               case 36 -> 31;
               case 37 -> 29;
               case 38 -> 10;
               case 39 -> 38;
               case 40 -> 33;
               case 41 -> 41;
               case 42 -> 4;
               case 43 -> 44;
               case 44 -> 23;
               case 45 -> 22;
               case 46 -> 20;
               case 47 -> 28;
               case 48 -> 36;
               case 49 -> 9;
               case 50 -> 45;
               case 51 -> 7;
               case 52 -> 1;
               case 53 -> 8;
               case 54 -> 0;
               case 55 -> 25;
               case 56 -> 37;
               case 57 -> 26;
               case 58 -> 3;
               case 59 -> 24;
               case 60 -> 50;
               case 61 -> 60;
               case 62 -> 63;
               default -> 17;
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

            l[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void i() {
      k[0] = "0\u0014dqts,\u000ef-ng<\r-<jo:\bwqgv6Hv6(q6\bg0q(<\tm+ch+H@0kd0%l1rc1\u0012";
      k[1] = "#\u0003\u001f6S\u007f?\u0019\u001djIk/\u001aV{Mc)\u001f\f6@z%_\rq\u000f}%\u001f\u001cwV$/\u001e\u0016lDd8_/qOn#\u0006;wO~)\u001f\f";
      k[2] = void.class;
      l[2] = "java/lang/Void";
      k[3] = "Z)\u0012M\u0005dF3\u0010\u0011\u001fpV0[\u0000\u001bxP5\u0001M\u0016a\\u\u0007\u0006\u0019uP)[1\u0012\u007fQ>\u0007 \u0018\u007fA>\r\u0017";
      k[4] = "nu@\u000fH8ezQ@5 v}X\t";
      k[5] = "\u001d\u001e?*Y*\u0001\u0004=vC>\u0011\u0007vgG6\u0017\u0002,*J/\u001bB-m\u0005(\u001b\u0002<k\\q\u0004\u0005=s\u0005\f\u001b\u0001(hN\t\u001b\t/";
      k[6] = double.class;
      l[6] = "java/lang/Double";
      k[7] = "\u0006)*k\u001d\\\u001a3(7\u0007H\n0c&\u0003@\f59k\u000eY\u0000u+ \u000e]\u001c)(k\u0018@\u0007?\"2Ay\u0006+858@\u0007?\"2";
      k[8] = "\u0000|G\u0006Dn\u001cfEZ^z\fe\u000eKZr\n`T\u0006Wk\u0006 UA\u0018l\u0006`DGA5\u0019gE_\u0018L\u0006`DGAM\u0006kW";
      k[9] = "&gi:(\n:}kf2\u001e*~ w6\u0016,{z:3\u00129y ҟ";
      k[10] = ">>f(3w>>qt?x$uqj?m#\u0004#3o";
      k[11] = "\"\u001b*J)\u0017>\u0001(\u00163\u0003.\u0002c\u00077\u000b(\u00079J2\u000f=\u0005cη";
      k[12] = boolean.class;
      l[12] = "java/lang/Boolean";
      k[13] = "H\u00028)+\u0016T\u0018:u1\u0002D\u001bqd5\nB\u001e+)8\u0013N^9b8\u0017R\u0002:):\fJ\u001d>i=MF\u00028)\t\u000fF\t:u\u000b\u0006A\u0015-b7\u0000B";
      k[14] = "]\u0012T:\u001c]A\bVf\u0006IQ\u000b\u001dw\u0002AW\u000eG:\u000fX[NUq\u000f\\G\u0012V:\u0003GV\u0015_q@|]\u0007Tx\u000bIP\fVY\u0001LG\fV";
      k[15] = "f&\u0014e1(z<\u00169+<j?](/4l:\u0007e\"-`z\u0006\"m*`:\u0017$4sj;\u001d?&3}z\u0010$.-f:\u0016%7s]1\u000b?\u00054l8\u0017\b,0y;\u001d.-)";
      k[16] = ">%y\rzQ\"?{Q`E2<0@dM49j\riT8yxFiP$%{\reK5\"rF&i>3kOmg0#{DgV(";
      k[17] = "\u0012\u001frp`\u000e\u0017PBx\"\u0002";
      k[18] = "\u0017|bl\u00135\u000bf`0\t!\u001be+!\r)\u001d`ql\b-\bb+˃";
      k[19] = "oVDweNq^^8\u0007RvC";
      k[20] = "Yfj6e\tGnpy\u0002\bVu}#$\u000e";
      k[21] = "\u001c\u0016\u0010xl/\u0017\u0019\u00017\r!\u001c\u0012\u0005m";
      k[22] = "J\u0005!\f/{A\n0CB\u007fA\u0016\u0004\bpbE\n4\b";
      k[23] = "A\t}A\u0016\u0004]\u0013\u007f\u001d\f\u0010M\u00104\f\b\u0018K\u0015nA\u0005\u0001GUo\u0006J\u0006G\u0015~\u0000\u0013_M\u0014t\u001b\u0001\u001fZUy\u0000\t\u0001A\u0015\u007f\u0001\u0010_m\u0013\u007f\f\u000f3A\u0003Y\u0000\t\u0001A\u0015\u007f\u0001\u0010";
      k[24] = "Vc\u0019pKsJy\u001b,QgZzP=Vt\\?\u0018;XrLc\u001bpp@\\p\n+Kcz~\u00108PaLc\u001f<Uc";
      k[25] = "d2\u0006=H\bx(\u0004aR\u001ch+OpV\u0014n.\u0015=[\rbn\u0007v[\t~2\u0004=W\u0012o5\rv\u00144F/\u0005fV\u0018";
      k[26] = "\u001ej\u001b0gW\u0002p\u0019l}C\u0012sR}yK\u0014v\b0ъ";
      k[27] = "\u001a)\u0005!f\u001d\u0011w\u00127X\u000f\u001eo>47\u001b\u0017~\u000eSh\t\t,\u0007je\u001b\u0018sbj#\u0005\ta_-;\u0015\f\u0013";
      k[28] = "?B\u0006\u007f>}+F\u0019<_+;]9o;9;!\\9<t/K\u000e\u007f\"tV";
      k[29] = "\"\u007f*U46)(-ele\u007fR1\u0003ydueV\\iwv}*\u001b<i\"\u0019o\u001etsa$(\u0006dv\u0013";
      k[30] = "\"biFP\r\u007fhpD2O\u0018<-A\u0002\u001arnk_\u0002c#8q\u0012K\tq~o\u00122";
      k[31] = "Lb\u001a\u0014Ek\u0019\u007f\u000b\u00199|Kn6\u001f\\~&)O\u0015\tjL{\t\u000b\t\u0013";
      k[32] = "\u0011\u0019dg\u000fcC_zgvdS[n3\rHE@`-\u001bBC]jWM6I\u0016~=\u001fpW\u0016\u0007g\u000bs\u0015C>j\u0019bJ&";
      k[33] = "JH\u0002\b6\u0015\u0011\u0011\u0001Q\u000f´!G@\u0002b\u0004\u001a\u0016Y\u00026g";
      k[34] = "rD<;_lfR&46urY9R[wcWuhVidHE";
      k[35] = "&\tH$\u0018xa\u0015D&hμ\u0019@G>Wr MU/\b\u0017";
      k[36] = "Rf>ZEh\u0000  Z<x\u0004!9\u0003Woi7:\u0011Ec\u0006)'\u0013\u0007\u0002\u0007>&\u0013]m\u0019#$Q<9V:m\u0013Vk\u0010$mj";
      k[37] = "f?w}\u001b77&w)xmv*gy\u0004kpGp}\u0001ec8dk\u001bj\n";
      k[38] = "_r6.|\u0018\u0000rmr@\u0016]n\f}$\u0004]\u0012bi:FU+o{+\u00190";
      k[39] = "\u0002C$Wl1D\u0002(Q\u0005#<\u0001|Qo!A\u0007wPbJ\u0003\u000f6@n7\u0005\u00047M\u0005";
      k[40] = "C<>\b:~W*$\u0007SaG*\u0001\f#}.a:\u001bld\u0017l(\n3\u0001";
      k[41] = "1\u0004g7\u001br\"\u0011x:zT\u001f\"N\u001a&\u001f1\u0004g7\u001br\"\u0011x:";
      k[42] = "6\u0012o[\"\u001as\fj@OX`\u0012@A)_`\bw~&Oa\u000fmIO\u001fbP{\\(HkR4&vX|\u0014y\u001b1@l\u0011\u000b";
      k[43] = "J\u0012YS\u000bfL\u001eY\u0002yq\u0011\u0005F=\u0018f\tb\u0004^\u001fq\u0016\u0010C\f\tu";
      k[44] = "\u001cq}9*pG(~`\u0013ҷw~?3~aL/&3*\u0002";
      k[45] = "\u0000'\fu=:\u0006+\f$O>P;$\")+Q1\u0013Ev;B2\u000b91n\\fo|4&F%R;,6CW";
      k[46] = ",W\u0018|Trw\u000e\u001b%mǾG\u000f\u001d\u007f]y-][a]\u0000wIX#\b9z[I|m9<EXnP~$U]\u001c";
      k[47] = "~\u0010X|\u001cr)\u0013\u000e0-p|\u0015^p-:l\u0014\fi\u00147~\u0005S\f";
      k[48] = "^n\u0014PMDG4I\u0017-\u0014Sp=EQ\u0016Qk\f]-\u0011Yh\u001dM@\u0002Lw\u0010,";
      k[49] = "N \u007f[q\u0005\u0015;,X\nĎ/*%\u0003jU]q|\u00003l";
      k[50] = "\u0017\u0004: \u001f~L\u001fi#dϟv\u0004b{\u0006l\u001f_y(\u0005";
      k[51] = "B\u0011\u0019*F|\u0005\r\u0015(6Ă}X\u00160\tvDU\u0004!V\u0013";
      k[52] = "\u0011d1$\u0003j@km'b' >4xRrJlrfR\u000b\u001b:h+\u001baI|v+b";
      k[53] = ";E\u001aO{4=I\u001a\u001e\t>a~\u001d\u0018r4\u0007\f\u0002\u000es+:K\u001a\u001evY";
   }

   private static Class H(long var0, long var2) {
      Class var5 = null;
      int var4 = G(var0, var2);
      Object var6 = k[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(l[var4]);
            k[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field q(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field r(Class var0, String var1, Class var2) {
      Field var3 = q(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = r(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field I(long var0, long var2) {
      int var4 = G(var0, var2);
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = l[var4];
         int var7 = var6.indexOf(8);
         Class var8 = H(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = H(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = q(var12, var10, var11);
            if (var13 != null) {
               k[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = r(var14[var15], var10, var11);
                  if (var13 != null) {
                     k[var4] = var13;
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
               var12 = H(1483423230343410L, 0L);
            }
         }
      }
   }

   private static Method q(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method r(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = q(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = r(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method J(long var0, long var2) {
      int var4 = G(var0, var2);
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = l[var4];
         int var7 = var6.indexOf(8);
         Class var8 = H(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = H(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = q(var23, var10, var15, var13, var14);
            if (var26 != null) {
               k[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = H(1483423230343410L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = r(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     k[var4] = var19;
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
               var23 = H(1483423230343410L, 0L);
            }
         }
      }
   }

   private static MethodHandle i(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 236 && var8 != 240 && var8 != 230 && var8 != 163) {
            var11 = J(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 241) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'f') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = I(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 236) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 240) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 230) {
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

   private static Object i(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = i(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("i".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_CE425E" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
