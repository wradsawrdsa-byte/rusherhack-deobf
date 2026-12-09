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
import org.rusherhack.local.LocalAccess;

public final class C_814FD0 extends C_0737C0 {
   private static final long a = C_D10D50.a(8507477280029817661L, 7545229379072199713L, MethodHandles.lookup().lookupClass()).a(269224007818127L);
   private static final String c;
   private static final Object[] d = new Object[13];
   private static final String[] e = new String[13];

   public C_814FD0(Module_17DEAA var1, String var2) {
      super(var2);
   }

   @Override
   public String ə() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_814FD0.a J
      // 03: ldc2_w 15806733389269
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 3738469725907287697
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_0737C0.ʋ ()[Lorg/rusherhack/core/setting/Setting;
      // 11: astore 3
      // 12: aload 0
      // 13: astore 4
      // 15: ldc2_w 3738312837792346553
      // 18: lload 1
      // 19: pop2
      // 1a: pop2
      // 1b: invokestatic org/rusherhack/client/api/utils/objects/Dimension.getLoaded ()Lorg/rusherhack/client/api/utils/objects/Dimension;
      // 1e: dup
      // 1f: astore 0
      // 20: aload 3
      // 21: ifnull 55
      // 24: ifnonnull 54
      // 27: goto 37
      // 2a: ldc2_w 3738499786064061791
      // 2d: lload 1
      // 2e: pop2
      // 2f: pop2
      // 30: checkcast net/minecraft/class_151
      // 33: invokestatic org/rusherhack/client/impl/C_814FD0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 36: athrow
      // 37: getstatic org/rusherhack/client/impl/C_814FD0.c Ljava/lang/String;
      // 3a: ldc2_w 3738402236065837409
      // 3d: lload 1
      // 3e: pop2
      // 3f: pop2
      // 40: checkcast java/lang/String
      // 43: invokestatic org/rusherhack/client/impl/C_7B66BF.Ӿ (Ljava/lang/String;)Ljava/lang/String;
      // 46: areturn
      // 47: ldc2_w 3738499786064061791
      // 4a: lload 1
      // 4b: pop2
      // 4c: pop2
      // 4d: checkcast net/minecraft/class_151
      // 50: invokestatic org/rusherhack/client/impl/C_814FD0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 53: athrow
      // 54: aload 0
      // 55: ldc2_w 3738114097438471237
      // 58: lload 1
      // 59: pop2
      // 5a: pop2
      // 5b: invokevirtual org/rusherhack/client/api/utils/objects/Dimension.getDisplayName ()Ljava/lang/String;
      // 5e: areturn
   }

   static {
      b();
      long var0 = a ^ 124663249464020L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("^\u0001%t}Ô\u0019L".getBytes("ISO-8859-1"));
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
               case 0 -> 43;
               case 1 -> 56;
               case 2 -> 47;
               case 3 -> 40;
               case 4 -> 29;
               case 5 -> 9;
               case 6 -> 12;
               case 7 -> 2;
               case 8 -> 37;
               case 9 -> 49;
               case 10 -> 17;
               case 11 -> 31;
               case 12 -> 1;
               case 13 -> 28;
               case 14 -> 11;
               case 15 -> 27;
               case 16 -> 38;
               case 17 -> 7;
               case 18 -> 14;
               case 19 -> 13;
               case 20 -> 22;
               case 21 -> 44;
               case 22 -> 54;
               case 23 -> 5;
               case 24 -> 48;
               case 25 -> 45;
               case 26 -> 3;
               case 27 -> 36;
               case 28 -> 4;
               case 29 -> 63;
               case 30 -> 50;
               case 31 -> 62;
               case 32 -> 18;
               case 33 -> 33;
               case 34 -> 35;
               case 35 -> 51;
               case 36 -> 8;
               case 37 -> 57;
               case 38 -> 55;
               case 39 -> 52;
               case 40 -> 42;
               case 41 -> 61;
               case 42 -> 41;
               case 43 -> 15;
               case 44 -> 25;
               case 45 -> 16;
               case 46 -> 10;
               case 47 -> 24;
               case 48 -> 19;
               case 49 -> 60;
               case 50 -> 46;
               case 51 -> 30;
               case 52 -> 23;
               case 53 -> 20;
               case 54 -> 59;
               case 55 -> 21;
               case 56 -> 58;
               case 57 -> 53;
               case 58 -> 39;
               case 59 -> 26;
               case 60 -> 0;
               case 61 -> 32;
               case 62 -> 6;
               default -> 34;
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
      d[0] = "8\r\"I\b\u000f$\u0017 \u0015\u0012\u001b4\u0014k\u0004\u0016\u00132\u00111I\u001b\n>Q0\u0013\u0013\u0016$Q*\u0005\u0010\u001f4\u000b6I>\u0013:\u001a+\u0014\u0013\u00159";
      d[1] = "j\u0013pb\u000f@v\tr>\u0015Tf\n9/\u0011\\`\u000fcb\u0014Xu\r9ӑ";
      d[2] = "CAaf.HCAv:\"GY\nv$\"R^{$}r";
      d[3] = "lE\u0006v!.p_\u0004*;:`\\O;?2fY\u0015v:6s[Oȁ";
      d[4] = "\u0016^\u0018\u0007\"v?g\u0004\u001d *%s\u0014\u001ek;\"`\u0012[6=9f\u001e\u001b\"v\u001ew\u0003\u0001,6*)";
      d[5] = "\"+\u0013\u0004N4>1\u0011XT .2ZIP((7\u0000\u0004U,=5Zë";
      d[6] = "FFWG*7MIF\bW/^NOA";
      d[7] = "9g\u0014TEJ2h\u0005\u001b$D9c\u0001A";
      d[8] = "W\u0002xR[\u0017\u0011\u000ft\u0004aҘl\\w\u0006\u0005\u0016\f_}\u001f\u001enP\u0005{\u000b\u0019\u000eS\u000fb\u0010a";
      d[9] = ">\u0014w\u001b{$b\u0005#qf2 +*\u0018e20o/\n35.\u0014s\u001bg_";
      d[10] = "\u0017\u001ff-\u001de\u0002Zs_\u0018\u0000R\u0013}0\u000fm\u0015\u0006z#q9\u001a\u001dm!\u001c~\u000f\u001a~_";
      d[11] = "UoyVl\u001bW;y\u0011\u001c˧oi\u007f\nu\u001f\u0010m \u0001!d";
      d[12] = "\tr]k\u000exUc\t\u0001\u0013n\u0017E\u0006z\u0004g\u0002x!h\u0019nk5\u0002h\u0018{\u000b6\bq\u0003\u0003";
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
               var12 = f(544713783624384L, 0L);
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
               var23 = f(544713783624384L, 0L);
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
               var23 = f(544713783624384L, 0L);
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
         if (var8 != 'O' && var8 != 206 && var8 != 163 && var8 != 'E') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'G') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'M') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'O') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 206) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 163) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_814FD0" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
