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
import net.minecraft.class_151;
import org.rusherhack.client.api.system.IFieldRegistry;
import org.rusherhack.client.api.system.IFieldRegistry$Accessor;
import org.rusherhack.local.LocalAccess;

public final class C_95D639 implements IFieldRegistry {
   private final HashMap<Object, HashMap<String, IFieldRegistry$Accessor>> ǣ = new HashMap<>();
   private static String[] ͷ;
   private static final long a = C_D10D50.a(-7647044923165626325L, -1588303696242076394L, MethodHandles.lookup().lookupClass()).a(235238895935942L);
   private static final Object[] b = new Object[19];
   private static final String[] c = new String[19];

   @Override
   public void registerField(Object param1, String param2, IFieldRegistry$Accessor param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_95D639.a J
      // 03: ldc2_w 135177731637210
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w 1599874650509523230
      // 0c: lload 4
      // 0e: pop2
      // 0f: pop2
      // 10: invokestatic org/rusherhack/client/impl/C_95D639.ӧ ()[Ljava/lang/String;
      // 13: astore 6
      // 15: aload 0
      // 16: aload 1
      // 17: astore 0
      // 18: astore 1
      // 19: aload 1
      // 1a: ldc2_w 1599435889800473725
      // 1d: lload 4
      // 1f: pop2
      // 20: pop2
      // 21: getfield org/rusherhack/client/impl/C_95D639.ǣ Ljava/util/HashMap;
      // 24: aload 0
      // 25: aload 6
      // 27: ifnonnull 86
      // 2a: ldc2_w 1599764979786384283
      // 2d: lload 4
      // 2f: pop2
      // 30: pop2
      // 31: invokevirtual java/util/HashMap.containsKey (Ljava/lang/Object;)Z
      // 34: ifne 7a
      // 37: goto 48
      // 3a: ldc2_w 1599587613437274581
      // 3d: lload 4
      // 3f: pop2
      // 40: pop2
      // 41: checkcast net/minecraft/class_151
      // 44: invokestatic org/rusherhack/client/impl/C_95D639.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 47: athrow
      // 48: aload 1
      // 49: ldc2_w 1599435889800473725
      // 4c: lload 4
      // 4e: pop2
      // 4f: pop2
      // 50: getfield org/rusherhack/client/impl/C_95D639.ǣ Ljava/util/HashMap;
      // 53: new java/util/HashMap
      // 56: aload 0
      // 57: dup_x1
      // 58: dup
      // 59: pop2
      // 5a: dup
      // 5b: invokespecial java/util/HashMap.<init> ()V
      // 5e: ldc2_w 1600433885551361328
      // 61: lload 4
      // 63: pop2
      // 64: pop2
      // 65: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 68: pop
      // 69: goto 7a
      // 6c: ldc2_w 1599587613437274581
      // 6f: lload 4
      // 71: pop2
      // 72: pop2
      // 73: checkcast net/minecraft/class_151
      // 76: invokestatic org/rusherhack/client/impl/C_95D639.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 79: athrow
      // 7a: aload 1
      // 7b: ldc2_w 1599435889800473725
      // 7e: lload 4
      // 80: pop2
      // 81: pop2
      // 82: getfield org/rusherhack/client/impl/C_95D639.ǣ Ljava/util/HashMap;
      // 85: aload 0
      // 86: ldc2_w 1600250854414121020
      // 89: lload 4
      // 8b: pop2
      // 8c: pop2
      // 8d: invokevirtual java/util/HashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 90: checkcast java/util/HashMap
      // 93: aload 2
      // 94: aload 3
      // 95: ldc2_w 1600433885551361328
      // 98: lload 4
      // 9a: pop2
      // 9b: pop2
      // 9c: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 9f: pop
      // a0: ldc2_w 1599513992840413769
      // a3: lload 4
      // a5: pop2
      // a6: pop2
      // a7: invokestatic org/rusherhack/core/setting/Setting.ϓ ()Z
      // aa: ifne cc
      // ad: bipush 3
      // ae: anewarray 45
      // b1: ldc2_w 1600256075249935203
      // b4: lload 4
      // b6: invokedynamic K (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_95D639.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bb: goto cc
      // be: ldc2_w 1599587613437274581
      // c1: lload 4
      // c3: pop2
      // c4: pop2
      // c5: checkcast net/minecraft/class_151
      // c8: invokestatic org/rusherhack/client/impl/C_95D639.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // cb: athrow
      // cc: return
   }

   @Override
   public <T> T accessField(Object param1, String param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_95D639.a J
      // 03: ldc2_w 12462772416259
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -8724998460375946809
      // 0b: lload 3
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_95D639.ӧ ()[Ljava/lang/String;
      // 11: astore 5
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: ldc2_w -8724836063641404252
      // 1b: lload 3
      // 1c: pop2
      // 1d: pop2
      // 1e: getfield org/rusherhack/client/impl/C_95D639.ǣ Ljava/util/HashMap;
      // 21: aload 0
      // 22: aload 5
      // 24: ifnonnull 5d
      // 27: ldc2_w -8724897025386835134
      // 2a: lload 3
      // 2b: pop2
      // 2c: pop2
      // 2d: invokevirtual java/util/HashMap.containsKey (Ljava/lang/Object;)Z
      // 30: ifne 52
      // 33: goto 43
      // 36: ldc2_w -8724719523351447284
      // 39: lload 3
      // 3a: pop2
      // 3b: pop2
      // 3c: checkcast net/minecraft/class_151
      // 3f: invokestatic org/rusherhack/client/impl/C_95D639.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 42: athrow
      // 43: aconst_null
      // 44: areturn
      // 45: ldc2_w -8724719523351447284
      // 48: lload 3
      // 49: pop2
      // 4a: pop2
      // 4b: checkcast net/minecraft/class_151
      // 4e: invokestatic org/rusherhack/client/impl/C_95D639.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 51: athrow
      // 52: aload 1
      // 53: ldc2_w -8724836063641404252
      // 56: lload 3
      // 57: pop2
      // 58: pop2
      // 59: getfield org/rusherhack/client/impl/C_95D639.ǣ Ljava/util/HashMap;
      // 5c: aload 0
      // 5d: ldc2_w -8724516978772023067
      // 60: lload 3
      // 61: pop2
      // 62: pop2
      // 63: invokevirtual java/util/HashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 66: checkcast java/util/HashMap
      // 69: dup
      // 6a: astore 0
      // 6b: aload 2
      // 6c: aload 5
      // 6e: ifnonnull 9e
      // 71: ldc2_w -8724897025386835134
      // 74: lload 3
      // 75: pop2
      // 76: pop2
      // 77: invokevirtual java/util/HashMap.containsKey (Ljava/lang/Object;)Z
      // 7a: ifne 9c
      // 7d: goto 8d
      // 80: ldc2_w -8724719523351447284
      // 83: lload 3
      // 84: pop2
      // 85: pop2
      // 86: checkcast net/minecraft/class_151
      // 89: invokestatic org/rusherhack/client/impl/C_95D639.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8c: athrow
      // 8d: aconst_null
      // 8e: areturn
      // 8f: ldc2_w -8724719523351447284
      // 92: lload 3
      // 93: pop2
      // 94: pop2
      // 95: checkcast net/minecraft/class_151
      // 98: invokestatic org/rusherhack/client/impl/C_95D639.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9b: athrow
      // 9c: aload 0
      // 9d: aload 2
      // 9e: ldc2_w -8724516978772023067
      // a1: lload 3
      // a2: pop2
      // a3: pop2
      // a4: invokevirtual java/util/HashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // a7: checkcast org/rusherhack/client/api/system/IFieldRegistry$Accessor
      // aa: ldc2_w -8724756717476084237
      // ad: lload 3
      // ae: pop2
      // af: pop2
      // b0: invokeinterface org/rusherhack/client/api/system/IFieldRegistry$Accessor.getValue ()Ljava/lang/Object; 1
      // b5: areturn
   }

   public static void ɾ(String[] var0) {
      ͷ = var0;
   }

   public static String[] ӧ() {
      return ͷ;
   }

   static {
      long var0 = a ^ 125071009262349L;
      a();
      long var10000 = -4403132072399639095L;
      if (ӧ() != null) {
         a<"K">(new String[2], -4403874619131021388L, var0);
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (c[var4] != null) {
         return var4;
      } else {
         Object var5 = b[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 44;
               case 1 -> 3;
               case 2 -> 46;
               case 3 -> 36;
               case 4 -> 51;
               case 5 -> 0;
               case 6 -> 40;
               case 7 -> 57;
               case 8 -> 47;
               case 9 -> 34;
               case 10 -> 18;
               case 11 -> 22;
               case 12 -> 12;
               case 13 -> 33;
               case 14 -> 23;
               case 15 -> 26;
               case 16 -> 62;
               case 17 -> 45;
               case 18 -> 25;
               case 19 -> 20;
               case 20 -> 60;
               case 21 -> 41;
               case 22 -> 32;
               case 23 -> 38;
               case 24 -> 49;
               case 25 -> 19;
               case 26 -> 35;
               case 27 -> 58;
               case 28 -> 4;
               case 29 -> 52;
               case 30 -> 30;
               case 31 -> 54;
               case 32 -> 24;
               case 33 -> 10;
               case 34 -> 29;
               case 35 -> 50;
               case 36 -> 61;
               case 37 -> 16;
               case 38 -> 8;
               case 39 -> 53;
               case 40 -> 7;
               case 41 -> 31;
               case 42 -> 55;
               case 43 -> 15;
               case 44 -> 42;
               case 45 -> 6;
               case 46 -> 63;
               case 47 -> 27;
               case 48 -> 37;
               case 49 -> 21;
               case 50 -> 1;
               case 51 -> 13;
               case 52 -> 2;
               case 53 -> 11;
               case 54 -> 17;
               case 55 -> 9;
               case 56 -> 56;
               case 57 -> 43;
               case 58 -> 28;
               case 59 -> 5;
               case 60 -> 48;
               case 61 -> 39;
               case 62 -> 14;
               default -> 59;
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

            c[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      b[0] = "[Kl0`\u0014GQnlz\u0000WR%}~\bQW\u007f0{\fDU%ƶ";
      b[1] = "i\u0011\u001f\u001a{Rw\u0019\u0005U\u001dFp\u0018$\u001a%";
      b[2] = "-,O+2)-,Xw>&7gXi>30\u0016\n0n";
      b[3] = "*f.[\u0017g6|,\u0007\rs&\u007fg\u0016\n` ::\u0010\u0011f,z.[6w1` \u001b\u0002";
      b[4] = boolean.class;
      c[4] = "java/lang/Boolean";
      b[5] = "M=1\u0017_JF2 X>DM9$\u0002";
      b[6] = "!BX\u001f\u0018DTbS\u0010\t\u000b)z@\u0017\u0000BA";
      b[7] = "w~ag,|\u0002^jh=3\u007fFyo4z\u0017";
      b[8] = void.class;
      c[8] = "java/lang/Void";
      b[9] = "W\u0004\b5GGK\u001e\ni]S[\u001dAxY[]\u0018\u001b5TBQX\u001cbFF]\u001bARs[]\u001a\u000bIPUQ\u0005\u001biL\u0016y\u0015\f~FAW\u0004";
      b[10] = "H^2-%@SQ$\\ҳ-\u0017\\yb>\u0010\u0014\u0002p;\\";
      b[11] = "]y\u0006d\u0004\bZqZl{\u0011\u0003sB}\u001a\u001c\u001fVSe{A\u0016d_r@\u0017\u001d.C\u0014@\u0013^eGh@\u0003\u0000%>";
      b[12] = "[8U\u0015\"N@7Cdư#\u00004\u0017\u0014$Q\u0007<K\u001c";
      b[13] = "\u00171j!1\u0017P:6 X\u0002D(\u00047<\u0010DTa,)\fOo7'c\u0010)";
      b[14] = "\u0010Sv5\u0016)\u000b\\`D\u0006DKJ=9\u0015tJ\u000fb<o}\u000b\u0002q>_|N]tD";
      b[15] = "Cd>Y\u000fW\u0003>z\u0016eϮya,\u0013\u0015L\u0005a<MU5";
      b[16] = "\bs>=JF\u0013|(LɅ+WqurQ\u0016T/|+3\u0016\t,ut\r\u0016Zv.L";
      b[17] = "xIziK\u0017\u007fA&a4\n,YB\"F\u0014 CytM^<%ykE\u0004'\u001e/`\u000f\u0018A";
      b[18] = "q}R-I\u0013vu\u000e%6\u00195mjfD\u0010)wQ0OZ5\u0011Q/G\u0000.*\u0007$\r\u001cH*\u0018,W\u0007s|\u0013fKa";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4]);
            b[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field b(Class var0, String var1, Class var2) {
      Field var3 = a(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = b(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = c[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               b[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     b[var4] = var13;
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
               var12 = b(406123676875434L, 0L);
            }
         }
      }
   }

   private static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method b(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = a(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = b(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = c[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = b(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = a(var23, var10, var15, var13, var14);
            if (var26 != null) {
               b[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(406123676875434L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = b(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     b[var4] = var19;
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
               var23 = b(406123676875434L, 0L);
            }
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'H' && var8 != 'B' && var8 != 'y' && var8 != 201) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'M') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'K') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'H') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'B') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'y') {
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

   private static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_95D639" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
