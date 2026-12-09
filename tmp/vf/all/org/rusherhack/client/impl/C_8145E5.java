package org.rusherhack.client.impl;

import java.awt.Font;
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
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.impl.render.C_38AFA6;
import org.rusherhack.client.impl.render.C_89BE2A;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.local.LocalAccess;

public final class C_8145E5 implements IArg<Font> {
   private static final long a = C_D10D50.a(3079487462596128318L, -3994914220860881466L, MethodHandles.lookup().lookupClass()).a(232660685487773L);
   private static final String c;
   private static final Object[] d = new Object[31];
   private static final String[] e = new String[31];

   @Override
   public List<String> getSuggestions(CommandProcessingSink var1, CommandData$ArgumentData var2, String var3) {
      long var4 = a ^ 39297829647851L;
      ArrayList var10 = new ArrayList();
      long var10000 = -4521110402480381L;
      boolean var11 = C_4E6970.Ĭ();
      long var10001 = -5464480985920690L;
      Iterable var16 = C_38AFA6.Ǫ();
      long var10002 = -5110422373498664L;
      Iterator var9 = var16.iterator();
      boolean var6 = var11;

      while (true) {
         var10001 = -4851900747006537L;
         if (!var9.hasNext()) {
            break;
         }

         var10001 = -5249503965119909L;
         C_89BE2A var7;
         C_89BE2A var12 = var7 = (C_89BE2A)var9.next();

         label25: {
            try {
               var10001 = -5493284342020144L;
               String var13 = var12.getName();
               var10001 = -5288929775632165L;
               String var14 = var13.toLowerCase();
               var10002 = -5288929775632165L;
               String var22 = var3.toLowerCase();
               var10002 = -5065692526939061L;
               boolean var15 = var14.contains(var22);
               if (var6) {
                  break label25;
               }

               if (!var15) {
                  continue;
               }
            } catch (class_151 var8) {
               var10001 = -4872882545068248L;
               throw a(var8);
            }

            var10002 = -5493284342020144L;
            String var23 = var7.getName();
            var10002 = -5365544245465648L;
            var10.add(var23);
         }

         if (var6) {
            break;
         }
      }

      return var10;
   }

   public Font ĳ(CommandProcessingSink param1, String param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_8145E5.a J
      // 03: ldc2_w 120557837793036
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 9009660008040613348
      // 0b: lload 3
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_4E6970.Ĭ ()Z
      // 11: istore 5
      // 13: aload 0
      // 14: aload 2
      // 15: astore 0
      // 16: astore 2
      // 17: aload 0
      // 18: ldc2_w 9010243678999754805
      // 1b: lload 3
      // 1c: pop2
      // 1d: pop2
      // 1e: checkcast java/lang/String
      // 21: invokestatic org/rusherhack/client/impl/render/C_38AFA6.Ĉ (Ljava/lang/String;)Lorg/rusherhack/client/impl/render/C_89BE2A;
      // 24: dup
      // 25: astore 1
      // 26: iload 5
      // 28: ifne 81
      // 2b: ifnonnull 80
      // 2e: goto 3e
      // 31: ldc2_w 9010012061789058511
      // 34: lload 3
      // 35: pop2
      // 36: pop2
      // 37: checkcast net/minecraft/class_151
      // 3a: invokestatic org/rusherhack/client/impl/C_8145E5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3d: athrow
      // 3e: new org/rusherhack/core/command/exceptions/ArgumentException
      // 41: dup
      // 42: getstatic org/rusherhack/client/impl/C_8145E5.c Ljava/lang/String;
      // 45: ldc2_w 9010375997953569165
      // 48: lload 3
      // 49: pop2
      // 4a: pop2
      // 4b: checkcast java/lang/String
      // 4e: invokestatic org/rusherhack/client/impl/C_86EDD6.p (Ljava/lang/String;)Ljava/lang/String;
      // 51: bipush 4
      // 52: bipush 5
      // 53: ixor
      // 54: dup
      // 55: dup
      // 56: pop2
      // 57: anewarray 5
      // 5a: bipush 1
      // 5b: dup
      // 5c: pop2
      // 5d: dup
      // 5e: bipush 2
      // 5f: bipush 5
      // 60: iand
      // 61: bipush 1
      // 62: dup
      // 63: pop2
      // 64: aload 0
      // 65: aastore
      // 66: ldc2_w 9009545736532695072
      // 69: lload 3
      // 6a: invokedynamic ¤ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_8145E5.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: invokespecial org/rusherhack/core/command/exceptions/ArgumentException.<init> (Ljava/lang/String;)V
      // 72: athrow
      // 73: ldc2_w 9010012061789058511
      // 76: lload 3
      // 77: pop2
      // 78: pop2
      // 79: checkcast net/minecraft/class_151
      // 7c: invokestatic org/rusherhack/client/impl/C_8145E5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7f: athrow
      // 80: aload 1
      // 81: ldc2_w 9009502348604777008
      // 84: lload 3
      // 85: pop2
      // 86: pop2
      // 87: invokevirtual org/rusherhack/client/impl/render/C_89BE2A.Ĺ ()Ljava/awt/Font;
      // 8a: areturn
   }

   static {
      b();
      long var0 = a ^ 13948929629856L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("Øóg£\u0092D\u0082\u0004É\u0000\u001dÔ0Ô\u0005 \u0001S`Ü.\u0087r9".getBytes("ISO-8859-1"));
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
               case 0 -> 55;
               case 1 -> 44;
               case 2 -> 31;
               case 3 -> 16;
               case 4 -> 56;
               case 5 -> 47;
               case 6 -> 1;
               case 7 -> 51;
               case 8 -> 15;
               case 9 -> 54;
               case 10 -> 37;
               case 11 -> 41;
               case 12 -> 40;
               case 13 -> 35;
               case 14 -> 34;
               case 15 -> 49;
               case 16 -> 61;
               case 17 -> 27;
               case 18 -> 24;
               case 19 -> 36;
               case 20 -> 3;
               case 21 -> 9;
               case 22 -> 21;
               case 23 -> 46;
               case 24 -> 0;
               case 25 -> 48;
               case 26 -> 43;
               case 27 -> 52;
               case 28 -> 25;
               case 29 -> 22;
               case 30 -> 19;
               case 31 -> 50;
               case 32 -> 18;
               case 33 -> 60;
               case 34 -> 30;
               case 35 -> 59;
               case 36 -> 57;
               case 37 -> 38;
               case 38 -> 12;
               case 39 -> 32;
               case 40 -> 6;
               case 41 -> 62;
               case 42 -> 8;
               case 43 -> 39;
               case 44 -> 4;
               case 45 -> 20;
               case 46 -> 13;
               case 47 -> 10;
               case 48 -> 33;
               case 49 -> 42;
               case 50 -> 58;
               case 51 -> 28;
               case 52 -> 5;
               case 53 -> 2;
               case 54 -> 17;
               case 55 -> 14;
               case 56 -> 23;
               case 57 -> 63;
               case 58 -> 53;
               case 59 -> 45;
               case 60 -> 7;
               case 61 -> 26;
               case 62 -> 11;
               default -> 29;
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
      d[0] = "Z^\u0012)\u0011`FD\u0010u\u000btVG[d\u000f|PB\u0001)\nxE@[u\u0006{QI\u0007)Ű";
      d[1] = "#\"<V\u0000\n(--\u0019}\u0012;*$P";
      d[2] = ")As\u0013Gf7Ii\\%z0T";
      d[3] = "YSr7\u0002]R\\cxcSYWg\"";
      d[4] = boolean.class;
      e[4] = "java/lang/Boolean";
      d[5] = "\u0018\u0017XSx^\u0004\rZ\u000fbJ\u0014\u000e\u0011\u001efB\u0012\u000bKScF\u0007\t\u0011\u000foE\u0013\u0000MSƦ";
      d[6] = "\u0015\u001e\u0004j\tO\u001e\u0011\u0015%nW\u001a\r\u0013iKF";
      d[7] = ">\u007f\u000fysZ w\u00156\u0014[1l\u0018l2]";
      d[8] = "!w\u0013j\u0014$*x\u0002%y *d6nK=.x\u0006n";
      d[9] = "3j\u0001S*W/p\u0003\u000f0C?sH\u001e4K9v\u0012S1O,tHť";
      d[10] = "\u0001\u001e\u007f\u0002x0\u0001\u001eh^t?\u001bUh@t*\u001c$:\u0019$";
      d[11] = "nJ\u0000=n\u0013rP\u0002at\u0007bSIpp\u000fdV\u0013=u\u000bqTIҷ";
      d[12] = "s?of\\mo%m:Fy\u007f&&+Bqy#|fGul!&π";
      d[13] = "-L@h\u0019\u00190Y\u0018OX\u00163";
      d[14] = "8dz`\u001c<MDqo\rs,Jzd\t)X";
      d[15] = "r\u0015C+y'n\u000fAwc3~\f\nfd xIGjf?|\t@+{ r\u0004Avx;s\u0000\nFd?p\u0006Ja[ r\u0004Avx;s\u0000wle9";
      d[16] = "]>R\u000b0s\u0019$\u0005y&l\u0018\u0012\\\u001c$\u0001\u001bh\f@vk\u00149Ey";
      d[17] = "`\u00068U\u0014`i\u0016=\u0013f'P\u0017:P_`:\u0018k\u0019f lQ?V\f/=\u0018\u0006";
      d[18] = "tfm\u0002`+!}!\u0001\fy!p\\\u0002c/)r:\bvlq\u001cfGw.}y<Cu+M";
      d[19] = ")\u001d\u0012D6v)\u001e\u0016FVǱ\u0012P\u0003D0q}W\u0012\u001d.\u0013";
      d[20] = "\u0004\u001a\u0013\u0016]j\u0004\u0004\u0002G`~T\b\u0003{Zw\u0006\u001c\u0011\u001dPbED\u007f";
      d[21] = "L\u0002`x^|CS)A\u001dqwY&,\u001b]ZE4A\u001e*\n\u0007f+\u0011{C>";
      d[22] = "dcj{\u0000{cr3ebu$r-t\u001es\"\u001fj\u007f\u000eyemja\u001f(X";
      d[23] = "\u0002\u007f\u001d?k^\u0002|\u0019=\u000bĻ9qL;2\u0004S~\u001dr\u000b\u0002Si\u0002{yFI>p";
      d[24] = "uW;.g#/[>i\u0000ŦKT8pp&uW0xe]4\u0001c(?7;P*\u00111a)G7wq2/FZ";
      d[25] = "<:[9T\r3k\u0012\u0000\u0000\u0000%z\u000ba\r\u001cC8Za\u0001Z-w]r\u000bgyy\u0019>[\u0002#}\u001b;k";
      d[26] = "lz[EhBldJ\u0014UP8cqE%LQ\"HSk\u00004xLQn0";
      d[27] = "c\u0017\u0014\u000blD9\u001b\u0011L\u000bS]B\u0018T7\\8\u0012\b\u000b6:b\u0010\u0015\bm_2\u0000J\t\u000b";
      d[28] = "Q&\u000e%_U\u0015<YWė'Yp\u000b-KA\u0019#\r,&";
      d[29] = "&jZ\b\u0003{);\u00131Rv#3\nM<neoZ\u000eVa4&cX\u0002*&3X\b\u0005u)V\u001c\r\u0005(f<\u0013\\L\u0011";
      d[30] = "}GSK>?(\u0011\f\u0001YŧMGIAgs(\u001dMCbC";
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
               var12 = f(248852879466952L, 0L);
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
               var23 = f(248852879466952L, 0L);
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
               var23 = f(248852879466952L, 0L);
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
         if (var8 != 254 && var8 != 'i' && var8 != 'D' && var8 != 196) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'h') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 164) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 254) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'i') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'D') {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_8145E5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
