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

public final class C_5F1AD5 extends C_0737C0 {
   private static final long a = C_D10D50.a(2240429813147257876L, 3219210867222656559L, MethodHandles.lookup().lookupClass()).a(211508005244554L);
   private static final String c;
   private static final Object[] d = new Object[20];
   private static final String[] e = new String[20];

   @Override
   public String ə() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_5F1AD5.a J
      // 03: ldc2_w 108563644804238
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 3739973292950272021
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_0737C0.ʋ ()[Lorg/rusherhack/core/setting/Setting;
      // 11: astore 3
      // 12: ldc2_w 3740059642731558572
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1b: ldc2_w 3738207917249769011
      // 1e: lload 1
      // 1f: pop2
      // 20: pop2
      // 21: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 24: aload 3
      // 25: ifnull 6a
      // 28: ifnonnull 58
      // 2b: goto 3b
      // 2e: ldc2_w 3738140351668465831
      // 31: lload 1
      // 32: pop2
      // 33: pop2
      // 34: checkcast net/minecraft/class_151
      // 37: invokestatic org/rusherhack/client/impl/C_5F1AD5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3a: athrow
      // 3b: getstatic org/rusherhack/client/impl/C_5F1AD5.c Ljava/lang/String;
      // 3e: ldc2_w 3740139897057697954
      // 41: lload 1
      // 42: pop2
      // 43: pop2
      // 44: checkcast java/lang/String
      // 47: invokestatic org/rusherhack/client/api/utils/objects/Scrollbar.$ (Ljava/lang/String;)Ljava/lang/String;
      // 4a: areturn
      // 4b: ldc2_w 3738140351668465831
      // 4e: lload 1
      // 4f: pop2
      // 50: pop2
      // 51: checkcast net/minecraft/class_151
      // 54: invokestatic org/rusherhack/client/impl/C_5F1AD5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 57: athrow
      // 58: ldc2_w 3740059642731558572
      // 5b: lload 1
      // 5c: pop2
      // 5d: pop2
      // 5e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 61: ldc2_w 3738207917249769011
      // 64: lload 1
      // 65: pop2
      // 66: pop2
      // 67: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 6a: ldc2_w 3738063140222604595
      // 6d: lload 1
      // 6e: pop2
      // 6f: pop2
      // 70: invokevirtual net/minecraft/class_1657.method_7344 ()Lnet/minecraft/class_1702;
      // 73: ldc2_w 3738009334566691462
      // 76: lload 1
      // 77: pop2
      // 78: pop2
      // 79: invokevirtual net/minecraft/class_1702.method_7589 ()F
      // 7c: ldc2_w 3740229293743121652
      // 7f: lload 1
      // 80: pop2
      // 81: pop2
      // 82: invokestatic java/lang/String.valueOf (F)Ljava/lang/String;
      // 85: areturn
   }

   public C_5F1AD5(Module_17DEAA var1, String var2) {
      super(var2);
   }

   static {
      b();
      long var0 = a ^ 28184802801226L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("Ó=Mò\u0081\u009b)#".getBytes("ISO-8859-1"));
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
               case 0 -> 58;
               case 1 -> 38;
               case 2 -> 14;
               case 3 -> 43;
               case 4 -> 40;
               case 5 -> 32;
               case 6 -> 59;
               case 7 -> 44;
               case 8 -> 25;
               case 9 -> 26;
               case 10 -> 11;
               case 11 -> 7;
               case 12 -> 3;
               case 13 -> 1;
               case 14 -> 16;
               case 15 -> 23;
               case 16 -> 35;
               case 17 -> 29;
               case 18 -> 54;
               case 19 -> 0;
               case 20 -> 52;
               case 21 -> 50;
               case 22 -> 30;
               case 23 -> 27;
               case 24 -> 28;
               case 25 -> 19;
               case 26 -> 37;
               case 27 -> 53;
               case 28 -> 46;
               case 29 -> 22;
               case 30 -> 49;
               case 31 -> 20;
               case 32 -> 17;
               case 33 -> 12;
               case 34 -> 61;
               case 35 -> 34;
               case 36 -> 18;
               case 37 -> 5;
               case 38 -> 48;
               case 39 -> 45;
               case 40 -> 60;
               case 41 -> 6;
               case 42 -> 33;
               case 43 -> 42;
               case 44 -> 51;
               case 45 -> 31;
               case 46 -> 56;
               case 47 -> 8;
               case 48 -> 24;
               case 49 -> 2;
               case 50 -> 39;
               case 51 -> 55;
               case 52 -> 47;
               case 53 -> 10;
               case 54 -> 36;
               case 55 -> 21;
               case 56 -> 15;
               case 57 -> 13;
               case 58 -> 4;
               case 59 -> 57;
               case 60 -> 63;
               case 61 -> 62;
               case 62 -> 9;
               default -> 41;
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
      d[0] = "\\\u0004K-N5\\\u0004\\qB:FO\\oB/A>\u000e4\u0013n";
      d[1] = float.class;
      e[1] = "java/lang/Float";
      d[2] = "gEA>(.gEVb$!}\u000eV|$4z\u007f\u0006!u";
      d[3] = "+\u000elFU/+\u000e{\u001aY 1E{\u0004Y564/\\\u000e";
      d[4] = "W\u0014\u0001\u0017R\tK\u000e\u0003KH\u001d[\rHZL\u0015]\b\u0012\u0017I\u0011H\nHɠ";
      d[5] = "?,\u0001\b\u0013c\u0016\u0015\u001d\u0012\u0011?\f\u0001\r\u0011Z.\u000b\u0012\u000bT\u0007(\u0010\u0014\u0007\u0014\u0013c7\u0005\u001a\u000e\u001d#\u0003[";
      d[6] = "&5lkH\u0012-:}$5\n>=tm";
      d[7] = "\rqs\u0016_\u007f\u0011kqJEk\u0001h:[Ac\u0007m`\u0016Dg\u0012o:ů";
      d[8] = "pcSiB\u000fpcD5N\u0000j(D+N\u0015mY\u0016r\u001e";
      d[9] = "GXTVOV[BV\nUBKA\u001d\u001bQJMDGV\\SA\u0004t\u0014RAIF@";
      d[10] = "\u0010@~t(\u000b\fZ|(2\u001f\u001cY796\u0017\u001a\\mt;\u000e\u0016\u001cl.3\u0012\f\u001cv80\u001b\u001cFjt\t\u001d\r]u68\u001f\r";
      d[11] = "rP4\u007f\u0017\u001ay_%0v\u0014rT!j";
      d[12] = "\u0017\u001a\u000e}W+N\u0001\u0004}7/@\f\ny[\u001d\u0012KV\"7(AJU\"\u00072O\u0002j";
      d[13] = "PeO&3rJk\u0007\u0019j/Ni\u0012uX}\u000f9D\u00196yLiI}i<\u00039u";
      d[14] = ",8\u0019g\u0019'i`\u0019v'\"t7Ffpu*`\u001e\n\u001d&q9BkD={9";
      d[15] = "M\u0011\u0002\\q,\t\u0010\u001cY\f#q\\\r\u00065#\r\u001d\u0007\u001f|JL\u0013\u0019Ye6\r\u0019\u0000\u0010\f";
      d[16] = "3c\u0012TVR}\u007f\u0005UjJf\u0007PMQB3l\u0015\u0015QS";
      d[17] = "Kc\u000fJ\u001d`\u001er\u0000\u001a|˘q%\u001eEL \u0014f\u0003@B[";
      d[18] = "\u000b[.\u0000\u00039[\b-\u0019~)^Sj\u0013997\u000e,\u0000\u001ekSQiONW\u000b[.\u0000\u00039[\b-\u0019~";
      d[19] = ">{\u0004\u0006\u0014H:>\u0011\u000e*\u0019\u0001x\u0004RTHo(WQM5=(Q\u0015W[m{R\f*";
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
               var12 = f(834215525956532L, 0L);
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
               var23 = f(834215525956532L, 0L);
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
               var23 = f(834215525956532L, 0L);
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
         if (var8 != 'R' && var8 != 'P' && var8 != 224 && var8 != 'p') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 254) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 252) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'R') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'P') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 224) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_5F1AD5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
