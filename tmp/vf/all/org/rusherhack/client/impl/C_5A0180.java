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

public final class C_5A0180 extends Setting_68FECE {
   private static final long a = C_D10D50.a(-2348951366638335171L, 4370344978775289443L, MethodHandles.lookup().lookupClass()).a(184647517963044L);
   private static final Object[] p = new Object[27];
   private static final String[] q = new String[27];

   public C_5A0180(Module_2AAF25 var1) {
      this.ƒ = var1;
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
      // 000: getstatic org/rusherhack/client/impl/C_5A0180.a J
      // 003: ldc2_w 68102382461271
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -3908830158185878211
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
      // 018: ldc2_w -3908371000019759150
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 021: ldc2_w -3908283205115030417
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual net/minecraft/class_310.method_1560 ()Lnet/minecraft/class_1297;
      // 02a: ldc2_w -3908767938760368235
      // 02d: lload 2
      // 02e: pop2
      // 02f: pop2
      // 030: invokevirtual net/minecraft/class_1297.equals (Ljava/lang/Object;)Z
      // 033: aload 4
      // 035: ifnull 0af
      // 038: ifeq 0ab
      // 03b: goto 04b
      // 03e: ldc2_w -3908264962858315796
      // 041: lload 2
      // 042: pop2
      // 043: pop2
      // 044: checkcast net/minecraft/class_151
      // 047: invokestatic org/rusherhack/client/impl/C_5A0180.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04a: athrow
      // 04b: ldc2_w -3908371000019759150
      // 04e: lload 2
      // 04f: pop2
      // 050: pop2
      // 051: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 054: ldc2_w -3907800136679467398
      // 057: lload 2
      // 058: pop2
      // 059: pop2
      // 05a: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 05d: ldc2_w -3908586708925675423
      // 060: lload 2
      // 061: pop2
      // 062: pop2
      // 063: invokevirtual net/minecraft/class_315.method_31044 ()Lnet/minecraft/class_5498;
      // 066: ldc2_w -3908524483428563390
      // 069: lload 2
      // 06a: pop2
      // 06b: pop2
      // 06c: invokevirtual net/minecraft/class_5498.method_31034 ()Z
      // 06f: aload 4
      // 071: ifnull 0af
      // 074: goto 084
      // 077: ldc2_w -3908264962858315796
      // 07a: lload 2
      // 07b: pop2
      // 07c: pop2
      // 07d: checkcast net/minecraft/class_151
      // 080: invokestatic org/rusherhack/client/impl/C_5A0180.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 083: athrow
      // 084: ifeq 0ab
      // 087: goto 097
      // 08a: ldc2_w -3908264962858315796
      // 08d: lload 2
      // 08e: pop2
      // 08f: pop2
      // 090: checkcast net/minecraft/class_151
      // 093: invokestatic org/rusherhack/client/impl/C_5A0180.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 096: athrow
      // 097: bipush 3
      // 098: bipush 4
      // 099: iand
      // 09a: bipush 1
      // 09b: dup
      // 09c: pop2
      // 09d: ireturn
      // 09e: ldc2_w -3908264962858315796
      // 0a1: lload 2
      // 0a2: pop2
      // 0a3: pop2
      // 0a4: checkcast net/minecraft/class_151
      // 0a7: invokestatic org/rusherhack/client/impl/C_5A0180.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0aa: athrow
      // 0ab: aload 0
      // 0ac: instanceof net/minecraft/class_1531
      // 0af: aload 4
      // 0b1: ifnull 102
      // 0b4: ifeq 0fd
      // 0b7: goto 0c7
      // 0ba: ldc2_w -3908264962858315796
      // 0bd: lload 2
      // 0be: pop2
      // 0bf: pop2
      // 0c0: checkcast net/minecraft/class_151
      // 0c3: invokestatic org/rusherhack/client/impl/C_5A0180.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c6: athrow
      // 0c7: aload 1
      // 0c8: ldc2_w -3908025242150389156
      // 0cb: lload 2
      // 0cc: pop2
      // 0cd: pop2
      // 0ce: getfield org/rusherhack/client/impl/C_5A0180.ƒ Lorg/rusherhack/client/impl/Module_2AAF25;
      // 0d1: ldc2_w -3908468361399279571
      // 0d4: lload 2
      // 0d5: pop2
      // 0d6: pop2
      // 0d7: getfield org/rusherhack/client/impl/Module_2AAF25.ƣ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0da: ldc2_w -3908105518547733040
      // 0dd: lload 2
      // 0de: pop2
      // 0df: pop2
      // 0e0: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0e3: checkcast java/lang/Boolean
      // 0e6: ldc2_w -3908162683121378447
      // 0e9: lload 2
      // 0ea: pop2
      // 0eb: pop2
      // 0ec: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0ef: ireturn
      // 0f0: ldc2_w -3908264962858315796
      // 0f3: lload 2
      // 0f4: pop2
      // 0f5: pop2
      // 0f6: checkcast net/minecraft/class_151
      // 0f9: invokestatic org/rusherhack/client/impl/C_5A0180.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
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
               case 0 -> 53;
               case 1 -> 36;
               case 2 -> 31;
               case 3 -> 32;
               case 4 -> 63;
               case 5 -> 13;
               case 6 -> 12;
               case 7 -> 6;
               case 8 -> 0;
               case 9 -> 28;
               case 10 -> 60;
               case 11 -> 24;
               case 12 -> 56;
               case 13 -> 38;
               case 14 -> 11;
               case 15 -> 7;
               case 16 -> 19;
               case 17 -> 52;
               case 18 -> 51;
               case 19 -> 46;
               case 20 -> 45;
               case 21 -> 8;
               case 22 -> 20;
               case 23 -> 22;
               case 24 -> 16;
               case 25 -> 3;
               case 26 -> 10;
               case 27 -> 55;
               case 28 -> 43;
               case 29 -> 29;
               case 30 -> 34;
               case 31 -> 14;
               case 32 -> 27;
               case 33 -> 5;
               case 34 -> 58;
               case 35 -> 35;
               case 36 -> 44;
               case 37 -> 41;
               case 38 -> 21;
               case 39 -> 9;
               case 40 -> 30;
               case 41 -> 42;
               case 42 -> 4;
               case 43 -> 23;
               case 44 -> 62;
               case 45 -> 18;
               case 46 -> 25;
               case 47 -> 1;
               case 48 -> 39;
               case 49 -> 49;
               case 50 -> 57;
               case 51 -> 33;
               case 52 -> 47;
               case 53 -> 54;
               case 54 -> 40;
               case 55 -> 61;
               case 56 -> 15;
               case 57 -> 2;
               case 58 -> 50;
               case 59 -> 26;
               case 60 -> 17;
               case 61 -> 59;
               case 62 -> 37;
               default -> 48;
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
      p[0] = "*h\u001f}i\u00166r\u001d!s\u0002&qV0w\n t\f}r\u000e5vVŪ";
      p[1] = ";%V\u0004x\u0012;%AXt\u001d!nAFt\b&\u001f\u0013\u001f$";
      p[2] = "%]'yk\"9G%%q6)Dn4u>/A4yp::CnՍ";
      p[3] = "\u0003\tnW\u0011d\u001f\u0013l\u000b\u000bp\u000f\u0010'\u001a\fc\tUz\u001c\u0017e\u0005\u0015nW0t\u0018\u000f`\u0017\u0004";
      p[4] = "A$\u0000sT<J+\u0011<52A \u0015f";
      p[5] = "}\u0010\u0016@b\u0018}\u0010\u0001\u001cn\u0017g[\u0001\u0002n\u0002`*S\\6F";
      p[6] = boolean.class;
      q[6] = "java/lang/Boolean";
      p[7] = "{N=4WOgT?hM[wWtyISqR.4LWdPtͪ";
      p[8] = "dPwLL\u0007o_f\u00031\u001f|XoJ";
      p[9] = "\u0002\u001bC\u0011y\u0011\u0002\u001bTMu\u001e\u0018PTSu\u000b\u001f!\u0004\u000e$";
      p[10] = "0f34/Y0f$h#V*-$v#C-\\t+w";
      p[11] = "6`\\I\u007f6=oM\u0006\u001353mOI?";
      p[12] = "`:i\u001d\u007f\u0002| kAe\u0016l# Pb\u0005jf}Vy\u0003f&i\u001dO\u0018`$kRc$j<zZc\u0010";
      p[13] = "\u001b\u001d^\b=L\u001b\u001dIT1C\u0001VIJ1V\u0006'\u001f\u0012i\u001d";
      p[14] = "Lx(\u001d~OPb*Ad[@aaP`SFd;\u001dmJJ$\b_cXBf<";
      p[15] = "@!Vde\u007f\u0000+\u000f|\u0006j\u001f4SqQ=@h\u000f\u001d94@(Yfz`\u0002)";
      p[16] = "K\u0001[Wi\u0019\n\u000fFH\u0011H\u001cXOYxD%VOI|\"GEI^rP\u001eFML\u0011";
      p[17] = "uR^7\u000bh!\u0002NG\u001f\u0015k\\\r+Ne|[JG\u0004q T\f7\u0013vg8";
      p[18] = "RP&\\K\u0007\u0006\u00006,Ƭz\u0007G\"NJ\u0010\u0005QvN";
      p[19] = "W%\u0017-=\b\b8W}V\u001a\u000082+2\b\u0000DW.o\u0019]5]~:\u0004m";
      p[20] = "\u0012\u000e:\bC,\u0010\u0018n\b?ǭ+C)\u0015\u000e)\u001a\u0013:\rA";
      p[21] = "H\u001b=)\u0002>H\u0005\")z5\u0014\u00070,\u0016\u0007BBhpFPE\u00012!\u0019\"\u001c\u000263z";
      p[22] = "_}(nsv\u001fwqv\u0010h\fy)p|ZX8w/\u00106\u0002b9vk0\u001f;2\u0017";
      p[23] = "%TT\u0000#k*_\u0010\u001aG5'eQ\u0005&)/\u001e\u0011\u000f\u007f1";
      p[24] = "IWlko_OJ5`\u000eI\u000bIb\u007fu$IX2w>UC\bgj\u000e\u0018\bVax|A\u000bRs\u001b";
      p[25] = "\u000f^Q\u0012Ai^BM_/ԟ3\u0012UAO-\u0002HZN\u0017P";
      p[26] = "A3C\u000f\bb\u0002g\u0001\u000ef|\u0013\u007f\u001d\u0019\nNE:EBZ\u0019Oc\u0010\u001c\u001ewO}\u000f\u001cf";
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
               var12 = v(341461502398582L, 0L);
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
               var23 = v(341461502398582L, 0L);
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
               var23 = v(341461502398582L, 0L);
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
         if (var8 != 'v' && var8 != 238 && var8 != 223 && var8 != 229) {
            var11 = x(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'L') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 186) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = w(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'v') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 238) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 223) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_5A0180" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
