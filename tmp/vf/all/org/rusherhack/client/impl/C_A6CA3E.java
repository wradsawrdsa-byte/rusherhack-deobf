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

public final class C_A6CA3E extends C_0737C0 {
   private static final long a = C_D10D50.a(6240146048237930742L, -3145990560290190036L, MethodHandles.lookup().lookupClass()).a(117043336005280L);
   private static final String c;
   private static final Object[] d = new Object[15];
   private static final String[] e = new String[15];

   public C_A6CA3E(Module_17DEAA var1, String var2) {
      super(var2);
      this.Ɓ = var1;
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
      // 00: getstatic org/rusherhack/client/impl/C_A6CA3E.a J
      // 03: ldc2_w 73211478490447
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 3738122894972618089
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_0737C0.ʋ ()[Lorg/rusherhack/core/setting/Setting;
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w 3738314383469491771
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: getfield org/rusherhack/client/impl/C_A6CA3E.Ɓ Lorg/rusherhack/client/impl/Module_17DEAA;
      // 1c: ldc2_w 3738220091853247723
      // 1f: lload 1
      // 20: pop2
      // 21: pop2
      // 22: getfield org/rusherhack/client/impl/Module_17DEAA.ɸ I
      // 25: aload 3
      // 26: ifnull 70
      // 29: bipush -1
      // 2a: bipush 1
      // 2b: dup
      // 2c: pop2
      // 2d: if_icmpne 5d
      // 30: goto 40
      // 33: ldc2_w 3738517150414052965
      // 36: lload 1
      // 37: pop2
      // 38: pop2
      // 39: checkcast net/minecraft/class_151
      // 3c: invokestatic org/rusherhack/client/impl/C_A6CA3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3f: athrow
      // 40: getstatic org/rusherhack/client/impl/C_A6CA3E.c Ljava/lang/String;
      // 43: ldc2_w 3737994227328761106
      // 46: lload 1
      // 47: pop2
      // 48: pop2
      // 49: checkcast java/lang/String
      // 4c: invokestatic org/rusherhack/core/command/exceptions/DispatchException.$ (Ljava/lang/String;)Ljava/lang/String;
      // 4f: areturn
      // 50: ldc2_w 3738517150414052965
      // 53: lload 1
      // 54: pop2
      // 55: pop2
      // 56: checkcast net/minecraft/class_151
      // 59: invokestatic org/rusherhack/client/impl/C_A6CA3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5c: athrow
      // 5d: aload 0
      // 5e: ldc2_w 3738314383469491771
      // 61: lload 1
      // 62: pop2
      // 63: pop2
      // 64: getfield org/rusherhack/client/impl/C_A6CA3E.Ɓ Lorg/rusherhack/client/impl/Module_17DEAA;
      // 67: ldc2_w 3738220091853247723
      // 6a: lload 1
      // 6b: pop2
      // 6c: pop2
      // 6d: getfield org/rusherhack/client/impl/Module_17DEAA.ɸ I
      // 70: ldc2_w 3738460581433792592
      // 73: lload 1
      // 74: pop2
      // 75: pop2
      // 76: invokestatic java/lang/String.valueOf (I)Ljava/lang/String;
      // 79: areturn
   }

   static {
      b();
      long var0 = a ^ 37201969170289L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("\u0094ÖõÔc\u0095\u0004ç".getBytes("ISO-8859-1"));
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
               case 0 -> 13;
               case 1 -> 41;
               case 2 -> 5;
               case 3 -> 30;
               case 4 -> 20;
               case 5 -> 31;
               case 6 -> 14;
               case 7 -> 40;
               case 8 -> 57;
               case 9 -> 8;
               case 10 -> 46;
               case 11 -> 21;
               case 12 -> 49;
               case 13 -> 3;
               case 14 -> 56;
               case 15 -> 34;
               case 16 -> 15;
               case 17 -> 4;
               case 18 -> 44;
               case 19 -> 58;
               case 20 -> 25;
               case 21 -> 0;
               case 22 -> 9;
               case 23 -> 17;
               case 24 -> 59;
               case 25 -> 50;
               case 26 -> 26;
               case 27 -> 6;
               case 28 -> 2;
               case 29 -> 18;
               case 30 -> 32;
               case 31 -> 62;
               case 32 -> 28;
               case 33 -> 22;
               case 34 -> 39;
               case 35 -> 63;
               case 36 -> 47;
               case 37 -> 11;
               case 38 -> 1;
               case 39 -> 42;
               case 40 -> 12;
               case 41 -> 43;
               case 42 -> 16;
               case 43 -> 27;
               case 44 -> 36;
               case 45 -> 29;
               case 46 -> 53;
               case 47 -> 52;
               case 48 -> 37;
               case 49 -> 60;
               case 50 -> 38;
               case 51 -> 48;
               case 52 -> 51;
               case 53 -> 24;
               case 54 -> 7;
               case 55 -> 33;
               case 56 -> 23;
               case 57 -> 45;
               case 58 -> 61;
               case 59 -> 19;
               case 60 -> 35;
               case 61 -> 10;
               case 62 -> 55;
               default -> 54;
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
      d[0] = "!6\u0005\u0007K\u001c*9\u0014H6\u00049>\u001d\u0001";
      d[1] = int.class;
      e[1] = "java/lang/Integer";
      d[2] = "OJrk[]SPp7AICS;&EAEVak@EPT;Ȝ";
      d[3] = "n,*\u0004D@G\u00156\u001eF\u001c]\u0001&\u001d\r\rZ\u0012 XP\u000bA\u0014,\u0018D@f\u00051\u0002J\u0000R[";
      d[4] = "\u001f;\u0002\u001f\u0004.\u0003!\u0000C\u001e:\u0013\"KR\u0019)\u0015g\u0006^\u001b6\u0011'\u0001\u001f\u0013#\u0013,\u0015E\u001f4\u001e:Ku\u001f(\u0000(\u0011R\u001e\u001e\b*\u0000A\u00022\u001f'";
      d[5] = "\u0014\u001cze%\n\b\u0006x9?\u001e\u0018\u00053(;\u0016\u001e\u0000ie>\u0012\u000b\u00023̶";
      d[6] = "\u0013J<\u0017)_\u000fP>K3K\u001fSuZ7C\u0019V/\u00172G\fTuԤ";
      d[7] = "1dg,\u001d$1dpp\u0011++/pn\u0011>,^\"7A";
      d[8] = "NJj\n\u0011\u0012EE{Ep\u001cNN\u007f\u001f";
      d[9] = "fXyJ.HfY)LQƧZ\u0005 Uh_d\u000f!E;";
      d[10] = "B]p-7\u0005B\\ +H\n~\u0006ru$[\u000f\u00035.xcC\u0002q#p\u0012FE*\u007fH";
      d[11] = "\"eCP-d$i\u000e>6}'rRy&\u0014<1N\u0007)jz?]>)~?aZN/rr\u000f";
      d[12] = "J\u007f(e_r\u0002<,lbʌs=5e\u0010k\u00179h~\u0002\u000f";
      d[13] = "A|y#\u0014!K/dyyaz\"j8\u0017(\n$fuy,\u0010?n!\t*\u001cr\u0000";
      d[14] = "\u00124\u0011\u007f]h\u00185\u0001,,Ȧ))R7\u00157Wo\\$";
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
               var12 = f(570016393409575L, 0L);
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
               var23 = f(570016393409575L, 0L);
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
               var23 = f(570016393409575L, 0L);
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
         if (var8 != 214 && var8 != 241 && var8 != 'F' && var8 != 193) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 194) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'b') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 214) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 241) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'F') {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_A6CA3E" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
