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
import org.rusherhack.local.LocalAccess;

public final class C_D4F171 extends C_06A278 {
   private static final long b = C_D10D50.a(-4612947791546460273L, 8343901783343954004L, MethodHandles.lookup().lookupClass()).a(179005475982835L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final Object[] k = new Object[11];
   private static final String[] l = new String[11];

   public C_D4F171(C_2EDE41 var1) {
      super(var1);
   }

   @Override
   public boolean ǖ(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_D4F171.b J
      // 03: ldc2_w 87558500255443
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 6404528341907290974
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_2EDE41.і ()[Lorg/rusherhack/core/setting/Setting;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 0
      // 18: ldc2_w 6404582046274523257
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 21: sipush 24976
      // 24: ldc2_w 5747567089330306368
      // 27: lload 2
      // 28: lxor
      // 29: pop2
      // 2a: pop
      // 2b: ldc "feature_module_toggle_"
      // 2d: ldc2_w 6404409789512451543
      // 30: lload 2
      // 31: pop2
      // 32: pop2
      // 33: checkcast java/lang/String
      // 36: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 39: aload 4
      // 3b: ifnull b3
      // 3e: ifne af
      // 41: goto 51
      // 44: ldc2_w 6404939792547931893
      // 47: lload 2
      // 48: pop2
      // 49: pop2
      // 4a: checkcast net/minecraft/class_151
      // 4d: invokestatic org/rusherhack/client/impl/C_D4F171.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 50: athrow
      // 51: aload 0
      // 52: ldc2_w 6404582046274523257
      // 55: lload 2
      // 56: pop2
      // 57: pop2
      // 58: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 5b: sipush 23786
      // 5e: ldc2_w 2451739604895531067
      // 61: lload 2
      // 62: lxor
      // 63: pop2
      // 64: pop
      // 65: ldc "macro_"
      // 67: ldc2_w 6404409789512451543
      // 6a: lload 2
      // 6b: pop2
      // 6c: pop2
      // 6d: checkcast java/lang/String
      // 70: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 73: aload 4
      // 75: ifnull b3
      // 78: goto 88
      // 7b: ldc2_w 6404939792547931893
      // 7e: lload 2
      // 7f: pop2
      // 80: pop2
      // 81: checkcast net/minecraft/class_151
      // 84: invokestatic org/rusherhack/client/impl/C_D4F171.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 87: athrow
      // 88: ifne af
      // 8b: goto 9b
      // 8e: ldc2_w 6404939792547931893
      // 91: lload 2
      // 92: pop2
      // 93: pop2
      // 94: checkcast net/minecraft/class_151
      // 97: invokestatic org/rusherhack/client/impl/C_D4F171.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9a: athrow
      // 9b: bipush 3
      // 9c: bipush 1
      // 9d: ishr
      // 9e: dup
      // 9f: dup
      // a0: pop2
      // a1: ireturn
      // a2: ldc2_w 6404939792547931893
      // a5: lload 2
      // a6: pop2
      // a7: pop2
      // a8: checkcast net/minecraft/class_151
      // ab: invokestatic org/rusherhack/client/impl/C_D4F171.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // ae: athrow
      // af: bipush 0
      // b0: bipush 1
      // b1: dup
      // b2: pop2
      // b3: ireturn
   }

   static {
      b();
      long var0 = b ^ 32262124211812L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[2];
      int var7 = 0;
      String var6 = "H\u0095£/\u001c\u0090ßÄÔù)J\u0084)\"ô(h\u00adé\u008f\u0004u\"¹:\u0017=ØoAC´r\u00adÔ0¶WtÂ´+,\u0090HqÁ¶î¤Ê´?\u001a¹þ";
      int var8 = "H\u0095£/\u001c\u0090ßÄÔù)J\u0084)\"ô(h\u00adé\u008f\u0004u\"¹:\u0017=ØoAC´r\u00adÔ0¶WtÂ´+,\u0090HqÁ¶î¤Ê´?\u001a¹þ".length();
      char var5 = 16;
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = b(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            f = var9;
            g = new String[2];
            return;
         }

         var5 = var6.charAt(var4);
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static String b(byte[] var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 1074;
      if (g[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])h.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               h.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_D4F171", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = f[var5].getBytes("ISO-8859-1");
         g[var5] = b(((Cipher)var4[0]).doFinal(var9));
      }

      return g[var5];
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
         throw new RuntimeException("org/rusherhack/client/impl/C_D4F171" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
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
               case 0 -> 26;
               case 1 -> 35;
               case 2 -> 37;
               case 3 -> 44;
               case 4 -> 0;
               case 5 -> 34;
               case 6 -> 4;
               case 7 -> 29;
               case 8 -> 55;
               case 9 -> 12;
               case 10 -> 60;
               case 11 -> 33;
               case 12 -> 25;
               case 13 -> 17;
               case 14 -> 20;
               case 15 -> 3;
               case 16 -> 30;
               case 17 -> 50;
               case 18 -> 59;
               case 19 -> 47;
               case 20 -> 53;
               case 21 -> 42;
               case 22 -> 19;
               case 23 -> 54;
               case 24 -> 31;
               case 25 -> 16;
               case 26 -> 9;
               case 27 -> 46;
               case 28 -> 41;
               case 29 -> 52;
               case 30 -> 40;
               case 31 -> 6;
               case 32 -> 2;
               case 33 -> 57;
               case 34 -> 36;
               case 35 -> 45;
               case 36 -> 38;
               case 37 -> 10;
               case 38 -> 61;
               case 39 -> 18;
               case 40 -> 58;
               case 41 -> 63;
               case 42 -> 48;
               case 43 -> 27;
               case 44 -> 1;
               case 45 -> 32;
               case 46 -> 62;
               case 47 -> 24;
               case 48 -> 23;
               case 49 -> 49;
               case 50 -> 11;
               case 51 -> 22;
               case 52 -> 7;
               case 53 -> 51;
               case 54 -> 21;
               case 55 -> 14;
               case 56 -> 15;
               case 57 -> 8;
               case 58 -> 13;
               case 59 -> 43;
               case 60 -> 39;
               case 61 -> 5;
               case 62 -> 28;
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

            l[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      k[0] = "\u001e{^(bt\u0002a\\tx`\u0012b\u0017e|h\u0014gM(yl\u0001e\u0017Ɓ";
      k[1] = "N\u0019a83QN\u0019vd?^TRvz?KS#$#o";
      k[2] = "~K\u0015*\u001f\u007fbQ\u0017v\u0005krR\\g\u0001ctW\u0006*\u0004gaU\\Ą";
      k[3] = "mQ6\u001dC5Dh*\u0007Ai^|:\u0004\nxYo<AW~Bi0\u0001C5ex-\u001bMuQ&";
      k[4] = "\u001fG\u0004twy\u0014H\u0015;\na\u0007O\u001cr";
      k[5] = boolean.class;
      l[5] = "java/lang/Boolean";
      k[6] = "D\\\u000b\u0000|]OS\u001aO\u001dSDX\u001e\u0015";
      k[7] = "[bd7c[P\u007fp\t4gCv9t\"\u001cR~h\t%\u001f\u000bsvr4\u0017Z\u000e";
      k[8] = "(q7.C[t$6&2Gosq;IcrfkG\tW/sz U\u0002.{\u000b|IXsub7\f\\/\u001a";
      k[9] = "P*ggim\u0014*rd\u0011љj(l$ic\u0001\"=.j\u0007";
      k[10] = "&S\u0018\"\u0000mz\u0006\u0019*qvz|C4\u001cpVQ_&q1v\u0004M:\u0016m#\u0005EK";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = l[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               k[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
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
               var12 = f(452310107391982L, 0L);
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = l[var4];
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
               k[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(452310107391982L, 0L);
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
               var23 = f(452310107391982L, 0L);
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
         if (var8 != 253 && var8 != 'u' && var8 != 'x' && var8 != 222) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'U') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 233) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 253) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'u') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'x') {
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

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_D4F171" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
