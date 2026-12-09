package org.rusherhack.client.impl;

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
import org.rusherhack.client.C_D4316F;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.local.LocalAccess;

public final class C_98F851 implements IArg<C_17A0D4> {
   private static final long a = C_D10D50.a(-8638109915794246591L, -3117650965717413614L, MethodHandles.lookup().lookupClass()).a(101230044329294L);
   private static final String c;
   private static final Object[] d = new Object[27];
   private static final String[] e = new String[27];

   @Override
   public List<String> getSuggestions(CommandProcessingSink var1, CommandData$ArgumentData var2, String var3) {
      long var4 = a ^ 78670389472018L;
      long var10000 = -4830395390071342L;
      boolean var11 = C_4E6970.Ĭ();
      ArrayList var10 = new ArrayList();
      boolean var6 = var11;
      var10000 = -5052883820460535L;
      long var10001 = -5531070525025129L;
      C_A4B63F var13 = C_D4316F.π.ѐ();
      var10001 = -5704361463756618L;
      List var14 = var13.Ŭ();
      var10001 = -5234162652321771L;
      Iterator var9 = var14.iterator();

      while (true) {
         var10001 = -5197403315039932L;
         if (!var9.hasNext()) {
            break;
         }

         var10001 = -5405851704376003L;
         C_17A0D4 var7;
         C_17A0D4 var15 = var7 = (C_17A0D4)var9.next();

         label25: {
            try {
               var10001 = -5314786846266301L;
               String var16 = var15.getName();
               var10001 = -5487309646118247L;
               String var17 = var16.toLowerCase();
               long var10002 = -5487309646118247L;
               String var26 = var3.toLowerCase();
               var10002 = -5119185802268275L;
               boolean var18 = var17.contains(var26);
               if (var6) {
                  break label25;
               }

               if (!var18) {
                  continue;
               }
            } catch (class_151 var8) {
               var10001 = -5687140987669452L;
               throw a(var8);
            }

            long var29 = -5314786846266301L;
            String var27 = var7.getName();
            var29 = -5562868035914693L;
            var10.add(var27);
         }

         if (var6) {
            break;
         }
      }

      return var10;
   }

   public C_17A0D4 µ(CommandProcessingSink param1, String param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_98F851.a J
      // 03: ldc2_w 132313562650810
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 884650690421366394
      // 0b: lload 3
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_4E6970.Ĭ ()Z
      // 11: istore 5
      // 13: aload 0
      // 14: aload 2
      // 15: astore 0
      // 16: astore 2
      // 17: ldc2_w 884451240190326177
      // 1a: lload 3
      // 1b: pop2
      // 1c: pop2
      // 1d: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 20: ldc2_w 883943985286489919
      // 23: lload 3
      // 24: pop2
      // 25: pop2
      // 26: invokevirtual org/rusherhack/client/C_D4316F.ѐ ()Lorg/rusherhack/client/impl/C_A4B63F;
      // 29: aload 0
      // 2a: ldc2_w 883568721345570947
      // 2d: lload 3
      // 2e: pop2
      // 2f: pop2
      // 30: checkcast java/lang/String
      // 33: invokevirtual org/rusherhack/client/impl/C_A4B63F.ҝ (Ljava/lang/String;)Lorg/rusherhack/client/impl/C_17A0D4;
      // 36: dup
      // 37: astore 1
      // 38: iload 5
      // 3a: ifne 70
      // 3d: ifnonnull 6f
      // 40: goto 50
      // 43: ldc2_w 883818546463541148
      // 46: lload 3
      // 47: pop2
      // 48: pop2
      // 49: checkcast net/minecraft/class_151
      // 4c: invokestatic org/rusherhack/client/impl/C_98F851.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4f: athrow
      // 50: new org/rusherhack/core/command/exceptions/ArgumentException
      // 53: dup
      // 54: aload 0
      // 55: getstatic org/rusherhack/client/impl/C_98F851.c Ljava/lang/String;
      // 58: swap
      // 59: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 5e: invokespecial org/rusherhack/core/command/exceptions/ArgumentException.<init> (Ljava/lang/String;)V
      // 61: athrow
      // 62: ldc2_w 883818546463541148
      // 65: lload 3
      // 66: pop2
      // 67: pop2
      // 68: checkcast net/minecraft/class_151
      // 6b: invokestatic org/rusherhack/client/impl/C_98F851.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6e: athrow
      // 6f: aload 1
      // 70: areturn
   }

   static {
      b();
      long var0 = a ^ 96961856817258L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("§¢ÿÈ´+]I\u0095P<cTAèe".getBytes("ISO-8859-1"));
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
               case 0 -> 10;
               case 1 -> 13;
               case 2 -> 33;
               case 3 -> 20;
               case 4 -> 1;
               case 5 -> 57;
               case 6 -> 23;
               case 7 -> 19;
               case 8 -> 2;
               case 9 -> 54;
               case 10 -> 30;
               case 11 -> 29;
               case 12 -> 39;
               case 13 -> 40;
               case 14 -> 38;
               case 15 -> 50;
               case 16 -> 55;
               case 17 -> 51;
               case 18 -> 12;
               case 19 -> 28;
               case 20 -> 47;
               case 21 -> 7;
               case 22 -> 9;
               case 23 -> 36;
               case 24 -> 5;
               case 25 -> 61;
               case 26 -> 6;
               case 27 -> 44;
               case 28 -> 3;
               case 29 -> 49;
               case 30 -> 58;
               case 31 -> 56;
               case 32 -> 34;
               case 33 -> 11;
               case 34 -> 59;
               case 35 -> 62;
               case 36 -> 46;
               case 37 -> 16;
               case 38 -> 25;
               case 39 -> 18;
               case 40 -> 15;
               case 41 -> 63;
               case 42 -> 41;
               case 43 -> 45;
               case 44 -> 8;
               case 45 -> 60;
               case 46 -> 0;
               case 47 -> 37;
               case 48 -> 48;
               case 49 -> 52;
               case 50 -> 24;
               case 51 -> 21;
               case 52 -> 17;
               case 53 -> 43;
               case 54 -> 53;
               case 55 -> 27;
               case 56 -> 14;
               case 57 -> 42;
               case 58 -> 26;
               case 59 -> 22;
               case 60 -> 4;
               case 61 -> 31;
               case 62 -> 32;
               default -> 35;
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
      d[0] = "jNHY\u0012HvTJ\u0005\b\\fW\u0001\u0014\fT`R[Y\tPuP\u0001ǝ";
      d[1] = "==\u001b\r0I==\fQ<F'v\fO<S \u0007^\u0016l";
      d[2] = "bXFf\u001fB~BD:\u0005VnA\u000f+\u0001^hDUf\u0004Z}F\u000fϡ";
      d[3] = "\u0003\"\u0013tzV\u001d*\t;\u0018J\u001a7";
      d[4] = "hF\u0019\u001fy\u0016t\\\u001bCc\u0002d_PRg\nbZ\n\u001fє";
      d[5] = "sxUR\u001eIxwD\u001d\u007fGs|@G";
      d[6] = boolean.class;
      e[6] = "java/lang/Boolean";
      d[7] = "E8>AV+[0$\u000e1*J+)T\u0017,";
      d[8] = "\u001c\u001b\b\"Cs\u0017\u0014\u0019m>k\u0004\u0013\u0010$";
      d[9] = "0+\u0001%ot,1\u0003yu`<2Hhqh:7\u0012%tl/5Hǰ";
      d[10] = "^/j8G\u0001U {w*\u0005U<O<\u0018\u0018Q \u007f<";
      d[11] = ":\u0018X\u0012mg&\u0002ZNws6\u0001\u0011_s{0\u0004K\u0012v\u007f%\u0006\u0011Ҙ";
      d[12] = "JXc)u\u0016VBauo\u0002FA*dh\u0011@\u0004ghj\u000eDD`)w\u0011JIatt\nKM*Dh\u000eHKjcW\u0011JIatt\nKMWni\b";
      d[13] = "6c\u0013\bdh>nSU\u001aґ\u000f>T\t |v{\u0010Vw\u000410\u0014\u0002gyma\u0001\u000b\u001a";
      d[14] = "`;6\u0004jv&|Y\u0002Ph,*>W.v5,Y\u0016\"x9{'\b;~^";
      d[15] = "^\u0017y\u000b5WV\u001a9VKşgNbP E\u001e\u0013`\b*;";
      d[16] = "\u001cr`8\u001e9\u0017/nx&Ї'wo}B!K\u007fb=\u001f_";
      d[17] = "w\u0016K\u0004\u001eU*\u0014\u0013\u000e`E!\u001ctT\u0006Qp\u0001\u000e\bYG.pH\n[G#\n\r\u0003\rRM";
      d[18] = "~L\u0003^Ln1\u0010NO>x.\u0004C5\u0005x>INOY'(\u0017?";
      d[19] = "\u00010p\"\u0014*Dt/ul/XNrg\u0001)tcnulm\u0005o/`\u0015(A0x\u0018";
      d[20] = "G_:\u0016x-\u001a]b\u001c\u00065\u0001T\u007f\u0014z3\u000798E:?\u000fIw\u0019w.}";
      d[21] = "++\u001d(Q]wz\b!,Oxg!/IM\u0015%]#\u0016Xl`\u0019|A ";
      d[22] = "\b9\u001e{\u00071M}A,\u007f#Qe\u0007(\u001e.M\u0003D}\u0001,Tg\u0004:\u000e*6?\u001ez\u0014&Lz\u0017,\u0001H";
      d[23] = "{\u000fRfIz4S\u001fw;j/L(`KvF\u000b\u000b6Pd<N\u0002`E\n";
      d[24] = "%\u0013\u00068I\tcTiêsZd\r\u00000\u0012\u0006bS\u0013WMP~U\u0011.\b\u0014!\u0002iiC\u0010u\u0012\u00145\u0012\u0005|o";
      d[25] = "VUb%^2]\blefΜmR2q^l\u000bYo\u007f\u001e";
      d[26] = "\u0007&0\u001cRWN\"=B,Ė7pe\u0019G\\M5lOR2";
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
               var12 = f(371929309032404L, 0L);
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
               var23 = f(371929309032404L, 0L);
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
               var23 = f(371929309032404L, 0L);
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
         if (var8 != 243 && var8 != 'c' && var8 != 198 && var8 != 221) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 203) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 200) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 243) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'c') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 198) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_98F851" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
