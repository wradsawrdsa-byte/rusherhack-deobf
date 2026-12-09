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

public final class C_A12A17 extends C_0737C0 {
   private static final long a = C_D10D50.a(3390573720877755945L, -1744329436683066440L, MethodHandles.lookup().lookupClass()).a(265426775373674L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final Object[] h = new Object[20];
   private static final String[] i = new String[20];

   public C_A12A17(Module_17DEAA var1, String var2) {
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
      // 00: getstatic org/rusherhack/client/impl/C_A12A17.a J
      // 03: ldc2_w 26947020070657
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 3739965873846816356
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_0737C0.ʋ ()[Lorg/rusherhack/core/setting/Setting;
      // 11: astore 3
      // 12: ldc2_w 3738172665547407762
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1b: aload 3
      // 1c: ifnull 67
      // 1f: ldc2_w 3738111996356194068
      // 22: lload 1
      // 23: pop2
      // 24: pop2
      // 25: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 28: ifnonnull 5e
      // 2b: goto 3b
      // 2e: ldc2_w 3738217434892024088
      // 31: lload 1
      // 32: pop2
      // 33: pop2
      // 34: checkcast net/minecraft/class_151
      // 37: invokestatic org/rusherhack/client/impl/C_A12A17.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3a: athrow
      // 3b: sipush 23415
      // 3e: ldc2_w 1288144746473384578
      // 41: lload 1
      // 42: lxor
      // 43: pop2
      // 44: pop
      // 45: ldc "Unknown"
      // 47: ldc2_w 3740186424471516195
      // 4a: lload 1
      // 4b: pop2
      // 4c: pop2
      // 4d: checkcast java/lang/String
      // 50: areturn
      // 51: ldc2_w 3738217434892024088
      // 54: lload 1
      // 55: pop2
      // 56: pop2
      // 57: checkcast net/minecraft/class_151
      // 5a: invokestatic org/rusherhack/client/impl/C_A12A17.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5d: athrow
      // 5e: ldc2_w 3738172665547407762
      // 61: lload 1
      // 62: pop2
      // 63: pop2
      // 64: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 67: ldc2_w 3740097565941960375
      // 6a: lload 1
      // 6b: pop2
      // 6c: pop2
      // 6d: invokevirtual net/minecraft/class_310.method_1558 ()Lnet/minecraft/class_642;
      // 70: aload 3
      // 71: ifnull bf
      // 74: ifnonnull ad
      // 77: goto 87
      // 7a: ldc2_w 3738217434892024088
      // 7d: lload 1
      // 7e: pop2
      // 7f: pop2
      // 80: checkcast net/minecraft/class_151
      // 83: invokestatic org/rusherhack/client/impl/C_A12A17.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 86: athrow
      // 87: sipush 18790
      // 8a: ldc2_w 1654221121444214930
      // 8d: lload 1
      // 8e: lxor
      // 8f: pop2
      // 90: pop
      // 91: ldc "OOrApClJ}_yT"
      // 93: ldc2_w 3740152608738692718
      // 96: lload 1
      // 97: pop2
      // 98: pop2
      // 99: checkcast java/lang/String
      // 9c: pop
      // 9d: ldc "Singleplayer"
      // 9f: areturn
      // a0: ldc2_w 3738217434892024088
      // a3: lload 1
      // a4: pop2
      // a5: pop2
      // a6: checkcast net/minecraft/class_151
      // a9: invokestatic org/rusherhack/client/impl/C_A12A17.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // ac: athrow
      // ad: ldc2_w 3738172665547407762
      // b0: lload 1
      // b1: pop2
      // b2: pop2
      // b3: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // b6: ldc2_w 3740097565941960375
      // b9: lload 1
      // ba: pop2
      // bb: pop2
      // bc: invokevirtual net/minecraft/class_310.method_1558 ()Lnet/minecraft/class_642;
      // bf: ldc2_w 3737994718802862629
      // c2: lload 1
      // c3: pop2
      // c4: pop2
      // c5: getfield net/minecraft/class_642.field_3761 Ljava/lang/String;
      // c8: areturn
   }

   static {
      b();
      long var0 = a ^ 10914422714479L;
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
      String var6 = "\u0013\u00174\u0097¦ã+¡\u008dJÓªfÆ¹Ï\u0018Bâ\u0096±³¦e\u000by\u001aÕ¿´\u008c:_hÄø¬Éä\u0091©";
      int var8 = "\u0013\u00174\u0097¦ã+¡\u008dJÓªfÆ¹Ï\u0018Bâ\u0096±³¦e\u000by\u001aÕ¿´\u008c:_hÄø¬Éä\u0091©".length();
      char var5 = 16;
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = a(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            c = var9;
            d = new String[2];
            return;
         }

         var5 = var6.charAt(var4);
      }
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 534;
      if (d[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_A12A17", var10);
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
         d[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return d[var5];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_A12A17" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      } else {
         Object var5 = h[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 42;
               case 1 -> 36;
               case 2 -> 35;
               case 3 -> 1;
               case 4 -> 5;
               case 5 -> 62;
               case 6 -> 43;
               case 7 -> 63;
               case 8 -> 10;
               case 9 -> 59;
               case 10 -> 23;
               case 11 -> 57;
               case 12 -> 17;
               case 13 -> 6;
               case 14 -> 39;
               case 15 -> 4;
               case 16 -> 15;
               case 17 -> 21;
               case 18 -> 31;
               case 19 -> 8;
               case 20 -> 3;
               case 21 -> 38;
               case 22 -> 40;
               case 23 -> 22;
               case 24 -> 61;
               case 25 -> 24;
               case 26 -> 53;
               case 27 -> 2;
               case 28 -> 25;
               case 29 -> 7;
               case 30 -> 50;
               case 31 -> 46;
               case 32 -> 55;
               case 33 -> 51;
               case 34 -> 58;
               case 35 -> 33;
               case 36 -> 9;
               case 37 -> 56;
               case 38 -> 13;
               case 39 -> 34;
               case 40 -> 52;
               case 41 -> 26;
               case 42 -> 37;
               case 43 -> 0;
               case 44 -> 11;
               case 45 -> 19;
               case 46 -> 12;
               case 47 -> 20;
               case 48 -> 54;
               case 49 -> 47;
               case 50 -> 32;
               case 51 -> 27;
               case 52 -> 18;
               case 53 -> 29;
               case 54 -> 60;
               case 55 -> 41;
               case 56 -> 45;
               case 57 -> 30;
               case 58 -> 48;
               case 59 -> 28;
               case 60 -> 44;
               case 61 -> 14;
               case 62 -> 49;
               default -> 16;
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

            i[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      h[0] = "mjH\u0013\n\u007fmj_O\u0006pw!_Q\u0006epP\n\tU";
      h[1] = ">Pn\u0019\\\u00195_\u007fV!\u0001&Xv\u001f";
      h[2] = "wqu3\u001dqwqbo\u0011~m:bq\u0011kjK2,@";
      h[3] = "qau5LJm{wiV^}x<xRV{}f5WRn\u007f<ɂ";
      h[4] = "\u0017?v\u0014\u00195>\u0006j\u000e\u001bi$\u0012z\rPx#\u0001|H\r~8\u0007p\b\u00195\u001f\u0016m\u0012\u0017u+H";
      h[5] = "\u0005&\u0010/\r;\u0019<\u0012s\u0017/\t?Yb\u0010<\u000fz\u0014n\u0012#\u000b:\u0013/\u001a6\t1\u0007u\u0016!\u0004'YE\u0016=\u001a5\u0003b\u0017\u000b\u00127\u0012q\u000b'\u0005:";
      h[6] = "2`b\u0000Vc.z`\\Lw>y+MKd8<pZMz.<HOP~\bflBW";
      h[7] = ".\u001d\u0015&>8.\u001d\u0002z274V\u0002d2\"3'W;k";
      h[8] = "\u0004s}_Bn\u0018i\u007f\u0003Xz\bj4\u0012\\r\u000eon_Yv\u001bm4γ";
      h[9] = "\u0003\fYbrQ\u0003\fN>~^\u0019GN ~K\u001e6\u001cy.";
      h[10] = "\u0010K\u000fg\u0014$\fQ\r;\u000e0\u001cRF*\n8\u001aW\u001cg\u0007!\u0016\u0017/%\t3\u001eU\u001b";
      h[11] = "k\u0002(\u000by\u0005`\r9D\u0018\u000bk\u0006=\u001e";
      h[12] = "Lr 9L\u000b\n6`j=\u0015\u0014bt7jBK?/[\u0001\u0004Lha'\f\u001bEi";
      h[13] = "+z\u00161mA|j\u0010PbN(a\u0000\u00077\u0010{<l,cP7;R?4L";
      h[14] = ")Q\u0013\u0013\t6tS\u0003\u001c{8\u0014\n\u0007\u001a\u001a(iQ\u0017^\u0019Q*]VC\u0002,qM\u0012@{";
      h[15] = ">[#b*1>Ps'N>j? \"~9pOff>j";
      h[16] = "]JD5\u0010;\u001b\u000e\u0004fa.\tK\u00140\r\u001c]\nIga%\u001bM\u00156\u000fr\u000bKt";
      h[17] = "\u0017d.\u00048\u0011G&/\u001eTˣ-&9]=\u0010Ra3\u001d?`";
      h[18] = "\u0013\u00136T+|E\u00180\u0006P-(\u001d9\u0013\"?\u0016\u000en\u000fP}G\u001e$Rnn\u0010\u0002V";
      h[19] = "\u001b*)6\b\u0011F~80cY'9,t\u0011K\u0019*{hc\tH:15]\u001a\u001f&C";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4]);
            h[var4] = var5;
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               h[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     h[var4] = var13;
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
               var12 = f(797077468740102L, 0L);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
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
               h[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(797077468740102L, 0L);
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
                     h[var4] = var19;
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
               var23 = f(797077468740102L, 0L);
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
         if (var8 != 'V' && var8 != 'n' && var8 != 195 && var8 != 'e') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 232) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 230) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'V') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'n') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 195) {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_A12A17" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
