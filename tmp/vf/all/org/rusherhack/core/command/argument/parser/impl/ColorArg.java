package org.rusherhack.core.command.argument.parser.impl;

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
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.local.LocalAccess;

public final class ColorArg implements IArg<Color> {
   private static final long a = C_D10D50.a(562827247882182231L, -2689522930636966733L, MethodHandles.lookup().lookupClass()).a(261692870034435L);
   private static final String c;
   private static final Object[] d = new Object[24];
   private static final String[] e = new String[24];

   public Color parse(CommandProcessingSink param1, String param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/command/argument/parser/impl/ColorArg.a J
      // 03: ldc2_w 64799991413409
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -2954741142218123925
      // 0b: lload 3
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/core/command/argument/parser/impl/StringCapturerArg.Ռ ()I
      // 11: istore 5
      // 13: aload 0
      // 14: aload 2
      // 15: astore 0
      // 16: astore 2
      // 17: aload 0
      // 18: ldc2_w -2956412879175602135
      // 1b: lload 3
      // 1c: pop2
      // 1d: pop2
      // 1e: checkcast java/lang/String
      // 21: invokestatic org/rusherhack/core/utils/ColorUtils.parseColor (Ljava/lang/String;)Ljava/awt/Color;
      // 24: dup
      // 25: astore 1
      // 26: iload 5
      // 28: ifeq 5e
      // 2b: ifnonnull 5d
      // 2e: goto 3e
      // 31: ldc2_w -2954618943888900363
      // 34: lload 3
      // 35: pop2
      // 36: pop2
      // 37: checkcast net/minecraft/class_151
      // 3a: invokestatic org/rusherhack/core/command/argument/parser/impl/ColorArg.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3d: athrow
      // 3e: new org/rusherhack/core/command/exceptions/ArgumentException
      // 41: dup
      // 42: aload 0
      // 43: getstatic org/rusherhack/core/command/argument/parser/impl/ColorArg.c Ljava/lang/String;
      // 46: swap
      // 47: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 4c: invokespecial org/rusherhack/core/command/exceptions/ArgumentException.<init> (Ljava/lang/String;)V
      // 4f: athrow
      // 50: ldc2_w -2954618943888900363
      // 53: lload 3
      // 54: pop2
      // 55: pop2
      // 56: checkcast net/minecraft/class_151
      // 59: invokestatic org/rusherhack/core/command/argument/parser/impl/ColorArg.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5c: athrow
      // 5d: aload 1
      // 5e: areturn
   }

   @Override
   public List<String> getSuggestions(CommandProcessingSink var1, CommandData$ArgumentData var2, String var3) {
      long var4 = a ^ 81133359469490L;
      ArrayList var7 = new ArrayList();
      long var10000 = -5738444876077620L;
      long var10001 = -5250450451026373L;
      Set var9 = ColorUtils.COLOR_MAP.keySet();
      var10001 = -5451189371120316L;
      Iterator var6;
      Iterator var10 = var6 = var9.iterator();

      while (true) {
         var10001 = -5381475758465695L;
         if (!var10.hasNext()) {
            return var7;
         }

         var10001 = -5178881295325135L;
         String[] var8 = (String[])var6.next();
         var10 = var6;
         int var10003 = 2 & 5;
         boolean var10005 = true;
         String var10002 = var8[var10003];
         long var14 = -5625794102705097L;
         var7.add(var10002);
      }
   }

   static {
      b();
      long var0 = a ^ 6844329653275L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("øh^Ë-&\u0082\u008a¯\u008c\u0088Æê\u00adle".getBytes("ISO-8859-1"));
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
               case 0 -> 49;
               case 1 -> 5;
               case 2 -> 40;
               case 3 -> 59;
               case 4 -> 52;
               case 5 -> 32;
               case 6 -> 12;
               case 7 -> 27;
               case 8 -> 7;
               case 9 -> 30;
               case 10 -> 2;
               case 11 -> 63;
               case 12 -> 60;
               case 13 -> 53;
               case 14 -> 35;
               case 15 -> 26;
               case 16 -> 31;
               case 17 -> 54;
               case 18 -> 29;
               case 19 -> 33;
               case 20 -> 0;
               case 21 -> 10;
               case 22 -> 36;
               case 23 -> 8;
               case 24 -> 6;
               case 25 -> 21;
               case 26 -> 28;
               case 27 -> 61;
               case 28 -> 57;
               case 29 -> 46;
               case 30 -> 16;
               case 31 -> 11;
               case 32 -> 23;
               case 33 -> 43;
               case 34 -> 56;
               case 35 -> 15;
               case 36 -> 45;
               case 37 -> 24;
               case 38 -> 55;
               case 39 -> 14;
               case 40 -> 3;
               case 41 -> 58;
               case 42 -> 47;
               case 43 -> 42;
               case 44 -> 9;
               case 45 -> 38;
               case 46 -> 39;
               case 47 -> 41;
               case 48 -> 19;
               case 49 -> 44;
               case 50 -> 51;
               case 51 -> 4;
               case 52 -> 37;
               case 53 -> 25;
               case 54 -> 18;
               case 55 -> 13;
               case 56 -> 20;
               case 57 -> 34;
               case 58 -> 1;
               case 59 -> 17;
               case 60 -> 50;
               case 61 -> 62;
               case 62 -> 48;
               default -> 22;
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
      d[0] = "\"q\\\u0016zs>k^J`g.h\u0015[gt(-XWek,m_\u0016it*vV]frcsZJ{c?-RUxjc@TTgt\fq\\";
      d[1] = ")a|\u0002\u0007H5{~^\u001d\\%x5O\u001aO#=xC\u0018P'}\u007f\u0002\u0005O)p~_\u0006T(t5o\u001aP+ruH%O)p~_\u0006T(tHE\u001bV";
      d[2] = "`L#\u0000?xkC2OB`xD;\u0006";
      d[3] = "Ut\u0004\u000e?\u0003Ha\\,~\u000ePg";
      d[4] = "d;U&\u0017yx!Wz\rmh\"\u001ck\n~ngG|\f`xgqg\tcy\u001cFa\t\u007f";
      d[5] = "\u0016Kq#20\u0016Kf\u007f>?\f\u0000fa>*\u000bq48n";
      d[6] = "_`{8J,CzydP8Sy2uW+U<\u007fyU4Q|x8Y+WgqsV-\u001eb}dK<B<u{H5\u001eAhdQ7WQ}fL,BwnWJ>";
      d[7] = int.class;
      e[7] = "java/lang/Integer";
      d[8] = "H'\u000e\n^UV/\u0014E8AQ.5\n\u0000";
      d[9] = "\u0019kp){\u0018\u0007cjf\u0019\u0004\u0000~";
      d[10] = "/S\u001d1zW$\\\f~\u001bY/W\b$";
      d[11] = boolean.class;
      e[11] = "java/lang/Boolean";
      d[12] = "gB+*j\u0007yJ1e\r\u0006hQ<?+\u0000";
      d[13] = "F_\u0010\u0015w\u0001XW\nZ\n\u0011X";
      d[14] = "*\u0014w1vB-\b~8\u0016Sy\u0012n5]Lt\u000foX/Tl\u0018nhq\u001azQ\u0015b{L/\u0015i!f\u0015/h";
      d[15] = "z\u0012%Dj\u0013}\u000e,M\n1\u0007*\u0000w]?\t6G\u00134J{\u0013x\u0010:\u001e.";
      d[16] = "d(M&LRo~\u0001IIn?<O6\u001e_f3Y, Uy>Ow\u0011\fv(UI";
      d[17] = "y\u007f*+^R6bn72C+pUp\nFvw,%]\u0013}\u001ceq\r\u001a\u007fum>CWG";
      d[18] = "~\u001aE\nN\u0000)\nJ\u001b>\u0012'\u0000h\u0017N\u000eNK\u0010E\u000eJ'C_\u000bCr";
      d[19] = "'B\u00194$\\s\u0014\n7YAj\u0012\u001cg%Gl\u007fVo2Pf\r\u0001\u007f=A\u0016";
      d[20] = "\r\u0012e\u001f\u001b)\u000e\u001c1Jfu^]\u000eI\u001a\u0016\u0002\u0011*\u001e\u001bjVG9\u001df";
      d[21] = "\u000fw\u00030gC\u0004!O_s\u0016\u0015e\u0013_2G\u0013\"\u001d6f\u000e_#~ft\u0003\u001feN8:\u0015V\u001eD2l@\u0012b\u0007/5@o";
      d[22] = "\u001eZ:}U\u0006\u001eZ*$hԥ\"Wn\"\u0012\rB\u0018=>\u0012a";
      d[23] = "'J<2\tapZ3#yuz[+BF+{\u001a<;\u0013|.\u0011W";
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
               var12 = f(711958791651302L, 0L);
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
               var23 = f(711958791651302L, 0L);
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
               var23 = f(711958791651302L, 0L);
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
         if (var8 != 'm' && var8 != 'C' && var8 != 'V' && var8 != 'W') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 193) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 255) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'm') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'C') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'V') {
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
         throw new RuntimeException("org/rusherhack/core/command/argument/parser/impl/ColorArg" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
