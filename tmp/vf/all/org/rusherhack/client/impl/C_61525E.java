package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import org.rusherhack.local.LocalAccess;

public final class C_61525E extends Setting_68FECE {
   private static final long a = C_D10D50.a(7108665567516981768L, 2234767137297381853L, MethodHandles.lookup().lookupClass()).a(193198965875733L);
   private static final Object[] p = new Object[27];
   private static final String[] q = new String[27];

   public C_61525E(Module_4CD29A var1) {
      this.ȗ = var1;
   }

   @Override
   public boolean f(class_1297 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_61525E.a J
      // 003: ldc2_w 57328579871772
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -3908801478571408295
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_1796C2.Շ ()Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: ldc2_w -3908381087094903090
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 021: ldc2_w -3908331503555615239
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual net/minecraft/class_310.method_1560 ()Lnet/minecraft/class_1297;
      // 02a: ldc2_w -3908749081743691378
      // 02d: lload 2
      // 02e: pop2
      // 02f: pop2
      // 030: invokevirtual net/minecraft/class_1297.equals (Ljava/lang/Object;)Z
      // 033: aload 4
      // 035: ifnull 0af
      // 038: ifeq 0ab
      // 03b: goto 04b
      // 03e: ldc2_w -3908031794773566550
      // 041: lload 2
      // 042: pop2
      // 043: pop2
      // 044: checkcast net/minecraft/class_151
      // 047: invokestatic org/rusherhack/client/impl/C_61525E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04a: athrow
      // 04b: ldc2_w -3908381087094903090
      // 04e: lload 2
      // 04f: pop2
      // 050: pop2
      // 051: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 054: ldc2_w -3908145020219515644
      // 057: lload 2
      // 058: pop2
      // 059: pop2
      // 05a: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 05d: ldc2_w -3908562976462496020
      // 060: lload 2
      // 061: pop2
      // 062: pop2
      // 063: invokevirtual net/minecraft/class_315.method_31044 ()Lnet/minecraft/class_5498;
      // 066: ldc2_w -3908536109488870047
      // 069: lload 2
      // 06a: pop2
      // 06b: pop2
      // 06c: invokevirtual net/minecraft/class_5498.method_31034 ()Z
      // 06f: aload 4
      // 071: ifnull 0af
      // 074: goto 084
      // 077: ldc2_w -3908031794773566550
      // 07a: lload 2
      // 07b: pop2
      // 07c: pop2
      // 07d: checkcast net/minecraft/class_151
      // 080: invokestatic org/rusherhack/client/impl/C_61525E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 083: athrow
      // 084: ifeq 0ab
      // 087: goto 097
      // 08a: ldc2_w -3908031794773566550
      // 08d: lload 2
      // 08e: pop2
      // 08f: pop2
      // 090: checkcast net/minecraft/class_151
      // 093: invokestatic org/rusherhack/client/impl/C_61525E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 096: athrow
      // 097: bipush 3
      // 098: bipush 3
      // 099: ixor
      // 09a: bipush 1
      // 09b: dup
      // 09c: pop2
      // 09d: ireturn
      // 09e: ldc2_w -3908031794773566550
      // 0a1: lload 2
      // 0a2: pop2
      // 0a3: pop2
      // 0a4: checkcast net/minecraft/class_151
      // 0a7: invokestatic org/rusherhack/client/impl/C_61525E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0aa: athrow
      // 0ab: aload 0
      // 0ac: instanceof net/minecraft/class_1533
      // 0af: aload 4
      // 0b1: ifnull 102
      // 0b4: ifeq 0fd
      // 0b7: goto 0c7
      // 0ba: ldc2_w -3908031794773566550
      // 0bd: lload 2
      // 0be: pop2
      // 0bf: pop2
      // 0c0: checkcast net/minecraft/class_151
      // 0c3: invokestatic org/rusherhack/client/impl/C_61525E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c6: athrow
      // 0c7: aload 1
      // 0c8: ldc2_w -3907854580285613304
      // 0cb: lload 2
      // 0cc: pop2
      // 0cd: pop2
      // 0ce: getfield org/rusherhack/client/impl/C_61525E.ȗ Lorg/rusherhack/client/impl/Module_4CD29A;
      // 0d1: ldc2_w -3908483290337120024
      // 0d4: lload 2
      // 0d5: pop2
      // 0d6: pop2
      // 0d7: getfield org/rusherhack/client/impl/Module_4CD29A.ɦ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0da: ldc2_w -3908075398413628452
      // 0dd: lload 2
      // 0de: pop2
      // 0df: pop2
      // 0e0: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0e3: checkcast java/lang/Boolean
      // 0e6: ldc2_w -3908261034243454453
      // 0e9: lload 2
      // 0ea: pop2
      // 0eb: pop2
      // 0ec: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0ef: ireturn
      // 0f0: ldc2_w -3908031794773566550
      // 0f3: lload 2
      // 0f4: pop2
      // 0f5: pop2
      // 0f6: checkcast net/minecraft/class_151
      // 0f9: invokestatic org/rusherhack/client/impl/C_61525E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0fc: athrow
      // 0fd: aload 1
      // 0fe: aload 0
      // 0ff: invokespecial org/rusherhack/client/impl/Setting_68FECE.f (Lnet/minecraft/class_1297;)Z
      // 102: ireturn
   }

   static {
      f();
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int u(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (q[var4] != null) {
         return var4;
      } else {
         Object var5 = p[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 24;
               case 1 -> 14;
               case 2 -> 57;
               case 3 -> 12;
               case 4 -> 38;
               case 5 -> 61;
               case 6 -> 37;
               case 7 -> 2;
               case 8 -> 35;
               case 9 -> 19;
               case 10 -> 32;
               case 11 -> 42;
               case 12 -> 22;
               case 13 -> 13;
               case 14 -> 33;
               case 15 -> 7;
               case 16 -> 39;
               case 17 -> 49;
               case 18 -> 43;
               case 19 -> 62;
               case 20 -> 25;
               case 21 -> 45;
               case 22 -> 8;
               case 23 -> 11;
               case 24 -> 52;
               case 25 -> 34;
               case 26 -> 26;
               case 27 -> 59;
               case 28 -> 28;
               case 29 -> 15;
               case 30 -> 46;
               case 31 -> 40;
               case 32 -> 17;
               case 33 -> 44;
               case 34 -> 36;
               case 35 -> 16;
               case 36 -> 20;
               case 37 -> 51;
               case 38 -> 56;
               case 39 -> 50;
               case 40 -> 10;
               case 41 -> 60;
               case 42 -> 5;
               case 43 -> 30;
               case 44 -> 47;
               case 45 -> 18;
               case 46 -> 23;
               case 47 -> 3;
               case 48 -> 4;
               case 49 -> 0;
               case 50 -> 6;
               case 51 -> 58;
               case 52 -> 1;
               case 53 -> 31;
               case 54 -> 63;
               case 55 -> 41;
               case 56 -> 53;
               case 57 -> 54;
               case 58 -> 9;
               case 59 -> 55;
               case 60 -> 48;
               case 61 -> 29;
               case 62 -> 21;
               default -> 27;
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

            q[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void f() {
      p[0] = "7w'\u0015<s+m%I&g;nnX!t=+3^:r1k'\u0015\u001dc,q)U)";
      p[1] = "XUqYe\u001bSZ`\u0016\u0004\u0015XQdL";
      p[2] = "^\u001e\u0000(6JB\u0004\u0002t,^R\u0007Ie(VT\u0002\u0013(-RA\u0000IǗ";
      p[3] = "iF4GUMu\\6\u001bOYe_}\nHJc\u001a \fSLoZ4GeWiX6\bIkc@'\u0000I_";
      p[4] = "\u001eO\u001e+\u0001T\u001eO\tw\r[\u0004\u0004\ti\rN\u0003u[7U\n";
      p[5] = boolean.class;
      q[5] = "java/lang/Boolean";
      p[6] = "\u0001\u001f,\u0018\u0010\u0013\u001d\u0005.D\n\u0007\r\u0006eU\u000e\u000f\u000b\u0003?\u0018\u000b\u000b\u001e\u0001e͆";
      p[7] = "Az\u001c\u0000zyJu\rO\u0007aYr\u0004\u0006";
      p[8] = "#0oG.\u0010?*m\u001b4\u0004/)&\n0\f),|G5\b<.&ս";
      p[9] = "\u000e'W\u001b\\)\u000e'@GP&\u0014l@YP3\u0013\u001d\u0010\u0004\u0001";
      p[10] = "Bu\u0012W\u007fmBu\u0005\u000bsbX>\u0005\u0015sw_OUH'";
      p[11] = "\u000f?4o\u0017\u000b\u00040% {\b\n2'oW";
      p[12] = "\u0014[7\u0006<r\u0014[ Z0}\u000e\u0010 D0h\tar\u001d`";
      p[13] = "I{F\f\u0000|I{QP\fsS0QN\ffTA\u0007\u0016T-";
      p[14] = "a\u0015`;5&}\u000fbg/2m\f)v+:k\ts;&#gI@y(1o\u000bt";
      p[15] = "s}O#\u001bk2\"X7}ȈN!Y%\r~*eG?\u000f";
      p[16] = "\u000eH*z\tp^C\u007f(xlQGr|/;\u000e\u001b.\u0010GiIMynF`Q\u001a";
      p[17] = "umI\u0013es84B\u000b[z\"2T\u00062v\u001b<T\u00166\u0010~0\u000b\u00158i''^\u0011[";
      p[18] = "Hq~!~-\t.i5\u00188u$h~g6K+}8jQE{=;\u007foJn{6\u0018";
      p[19] = "\u000e\u0018|z\u0004pVM)J\u0019p\u0012xx.\u000bpn_( Oo\r\u0019{;v";
      p[20] = "\u000e$po\u0004NJ:jmmɄ7q-$\bFE+\u007ffS";
      p[21] = "\u00109Q/\u00110M(\f&/iL$TyC[\u001aa\f%\u0013\f\u001a=\u000f`LuC*Zd/";
      p[22] = "2\n!67Nb\u0001tdFYa\u0014};*k5U#dF\u0007`\u0014w=zUh\u0005x\\";
      p[23] = "mK\u001c]\u001d\u0006x\u0007\u0000C'\u0007oz\\Y\u001b\bu\b\fRNZ";
      p[24] = "Ac|e4\u0002\u0013kmjUS\u0003rik.>\u00036j6']Eeq\u000fn[Aqcv7L\u0014u\u0000";
      p[25] = "W\u00067U\u000b\u0017\u0010\u001e&\u0015fԶkQxW\u001e\u0000W\u001c$W\u0000y";
      p[26] = "ZYc2ym[P{e\u0016v\bNz2zD^\u000b\"i*\u0013TS\u007fd(/\tB\"m\u0016";
   }

   private static Class v(long var0, long var2) {
      Class var5 = null;
      int var4 = u(var0, var2);
      Object var6 = p[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(q[var4]);
            p[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field k(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field l(Class var0, String var1, Class var2) {
      Field var3 = k(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = l(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field w(long var0, long var2) {
      int var4 = u(var0, var2);
      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = q[var4];
         int var7 = var6.indexOf(8);
         Class var8 = v(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = v(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = k(var12, var10, var11);
            if (var13 != null) {
               p[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = l(var14[var15], var10, var11);
                  if (var13 != null) {
                     p[var4] = var13;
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
               var12 = v(73451286559006L, 0L);
            }
         }
      }
   }

   private static Method k(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method l(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = k(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = l(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method x(long var0, long var2) {
      int var4 = u(var0, var2);
      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = q[var4];
         int var7 = var6.indexOf(8);
         Class var8 = v(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = v(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = k(var23, var10, var15, var13, var14);
            if (var26 != null) {
               p[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = v(73451286559006L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = l(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     p[var4] = var19;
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
               var23 = v(73451286559006L, 0L);
            }
         }
      }
   }

   private static MethodHandle f(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 207 && var8 != 227 && var8 != 'S' && var8 != 'y') {
            var11 = x(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 193) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'l') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = w(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 207) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 227) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'S') {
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

   private static Object f(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = f(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite g(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("f".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_61525E" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
