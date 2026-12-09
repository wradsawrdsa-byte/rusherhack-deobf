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

public final class C_72A448 extends Setting_68FECE {
   private static final long a = C_D10D50.a(-232147908511620081L, 1137369963575742851L, MethodHandles.lookup().lookupClass()).a(186606747050248L);
   private static final Object[] p = new Object[18];
   private static final String[] q = new String[18];

   @Override
   public boolean f(class_1297 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_72A448.a J
      // 003: ldc2_w 3862775933048
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -3907735021999859229
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_9862F5.ƒ ()[I
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: ldc2_w -3907926197621159514
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: invokevirtual net/minecraft/class_1297.method_5805 ()Z
      // 021: aload 4
      // 023: ifnonnull 0cd
      // 026: ifeq 0c9
      // 029: goto 039
      // 02c: ldc2_w -3908171198725635133
      // 02f: lload 2
      // 030: pop2
      // 031: pop2
      // 032: checkcast net/minecraft/class_151
      // 035: invokestatic org/rusherhack/client/impl/C_72A448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 038: athrow
      // 039: aload 0
      // 03a: instanceof net/minecraft/class_1531
      // 03d: aload 4
      // 03f: ifnonnull 0cd
      // 042: goto 052
      // 045: ldc2_w -3908171198725635133
      // 048: lload 2
      // 049: pop2
      // 04a: pop2
      // 04b: checkcast net/minecraft/class_151
      // 04e: invokestatic org/rusherhack/client/impl/C_72A448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 051: athrow
      // 052: ifeq 0c9
      // 055: goto 065
      // 058: ldc2_w -3908171198725635133
      // 05b: lload 2
      // 05c: pop2
      // 05d: pop2
      // 05e: checkcast net/minecraft/class_151
      // 061: invokestatic org/rusherhack/client/impl/C_72A448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 064: athrow
      // 065: aload 1
      // 066: ldc2_w -3908218514856968916
      // 069: lload 2
      // 06a: pop2
      // 06b: pop2
      // 06c: getfield org/rusherhack/client/impl/C_72A448.Λ Lorg/rusherhack/client/impl/Module_03EAC8;
      // 06f: ldc2_w -3907952719739023724
      // 072: lload 2
      // 073: pop2
      // 074: pop2
      // 075: getfield org/rusherhack/client/impl/Module_03EAC8.Խ Lorg/rusherhack/core/setting/BooleanSetting;
      // 078: ldc2_w -3907819139238339227
      // 07b: lload 2
      // 07c: pop2
      // 07d: pop2
      // 07e: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 081: checkcast java/lang/Boolean
      // 084: ldc2_w -3907550793785162554
      // 087: lload 2
      // 088: pop2
      // 089: pop2
      // 08a: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 08d: aload 4
      // 08f: ifnonnull 0cd
      // 092: goto 0a2
      // 095: ldc2_w -3908171198725635133
      // 098: lload 2
      // 099: pop2
      // 09a: pop2
      // 09b: checkcast net/minecraft/class_151
      // 09e: invokestatic org/rusherhack/client/impl/C_72A448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a1: athrow
      // 0a2: ifeq 0c9
      // 0a5: goto 0b5
      // 0a8: ldc2_w -3908171198725635133
      // 0ab: lload 2
      // 0ac: pop2
      // 0ad: pop2
      // 0ae: checkcast net/minecraft/class_151
      // 0b1: invokestatic org/rusherhack/client/impl/C_72A448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b4: athrow
      // 0b5: bipush 4
      // 0b6: bipush 5
      // 0b7: ixor
      // 0b8: dup
      // 0b9: dup
      // 0ba: pop2
      // 0bb: ireturn
      // 0bc: ldc2_w -3908171198725635133
      // 0bf: lload 2
      // 0c0: pop2
      // 0c1: pop2
      // 0c2: checkcast net/minecraft/class_151
      // 0c5: invokestatic org/rusherhack/client/impl/C_72A448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c8: athrow
      // 0c9: aload 0
      // 0ca: instanceof net/minecraft/class_1676
      // 0cd: aload 4
      // 0cf: ifnonnull 14d
      // 0d2: ifeq 148
      // 0d5: goto 0e5
      // 0d8: ldc2_w -3908171198725635133
      // 0db: lload 2
      // 0dc: pop2
      // 0dd: pop2
      // 0de: checkcast net/minecraft/class_151
      // 0e1: invokestatic org/rusherhack/client/impl/C_72A448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e4: athrow
      // 0e5: aload 0
      // 0e6: checkcast net/minecraft/class_1676
      // 0e9: dup
      // 0ea: astore 5
      // 0ec: instanceof net/minecraft/class_1678
      // 0ef: aload 4
      // 0f1: ifnonnull 14d
      // 0f4: ifne 148
      // 0f7: goto 107
      // 0fa: ldc2_w -3908171198725635133
      // 0fd: lload 2
      // 0fe: pop2
      // 0ff: pop2
      // 100: checkcast net/minecraft/class_151
      // 103: invokestatic org/rusherhack/client/impl/C_72A448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 106: athrow
      // 107: aload 5
      // 109: instanceof net/minecraft/class_1674
      // 10c: aload 4
      // 10e: ifnonnull 14d
      // 111: goto 121
      // 114: ldc2_w -3908171198725635133
      // 117: lload 2
      // 118: pop2
      // 119: pop2
      // 11a: checkcast net/minecraft/class_151
      // 11d: invokestatic org/rusherhack/client/impl/C_72A448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 120: athrow
      // 121: ifne 148
      // 124: goto 134
      // 127: ldc2_w -3908171198725635133
      // 12a: lload 2
      // 12b: pop2
      // 12c: pop2
      // 12d: checkcast net/minecraft/class_151
      // 130: invokestatic org/rusherhack/client/impl/C_72A448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 133: athrow
      // 134: bipush 3
      // 135: bipush 3
      // 136: ixor
      // 137: bipush 1
      // 138: dup
      // 139: pop2
      // 13a: ireturn
      // 13b: ldc2_w -3908171198725635133
      // 13e: lload 2
      // 13f: pop2
      // 140: pop2
      // 141: checkcast net/minecraft/class_151
      // 144: invokestatic org/rusherhack/client/impl/C_72A448.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 147: athrow
      // 148: aload 1
      // 149: aload 0
      // 14a: invokespecial org/rusherhack/client/impl/Setting_68FECE.f (Lnet/minecraft/class_1297;)Z
      // 14d: ireturn
   }

   public C_72A448(Module_03EAC8 var1) {
      this.Λ = var1;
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
               case 0 -> 57;
               case 1 -> 19;
               case 2 -> 53;
               case 3 -> 47;
               case 4 -> 48;
               case 5 -> 52;
               case 6 -> 17;
               case 7 -> 56;
               case 8 -> 18;
               case 9 -> 16;
               case 10 -> 20;
               case 11 -> 61;
               case 12 -> 13;
               case 13 -> 4;
               case 14 -> 41;
               case 15 -> 11;
               case 16 -> 30;
               case 17 -> 5;
               case 18 -> 60;
               case 19 -> 22;
               case 20 -> 3;
               case 21 -> 37;
               case 22 -> 9;
               case 23 -> 49;
               case 24 -> 35;
               case 25 -> 34;
               case 26 -> 63;
               case 27 -> 43;
               case 28 -> 55;
               case 29 -> 54;
               case 30 -> 8;
               case 31 -> 15;
               case 32 -> 2;
               case 33 -> 40;
               case 34 -> 7;
               case 35 -> 28;
               case 36 -> 58;
               case 37 -> 59;
               case 38 -> 51;
               case 39 -> 27;
               case 40 -> 36;
               case 41 -> 31;
               case 42 -> 38;
               case 43 -> 46;
               case 44 -> 33;
               case 45 -> 24;
               case 46 -> 0;
               case 47 -> 10;
               case 48 -> 14;
               case 49 -> 62;
               case 50 -> 42;
               case 51 -> 25;
               case 52 -> 39;
               case 53 -> 12;
               case 54 -> 50;
               case 55 -> 6;
               case 56 -> 26;
               case 57 -> 29;
               case 58 -> 1;
               case 59 -> 45;
               case 60 -> 44;
               case 61 -> 23;
               case 62 -> 21;
               default -> 32;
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
      p[0] = "M{2^\u007f Qa0\u0002e4Ab{\u0013b'G'&\u0015y!Kg2^^0V}<\u001ej";
      p[1] = "M@{R\u001d6FOj\u001d|8MDnG";
      p[2] = "\b8\u0016\u00124[\u0014\"\u0014N.O\u0004!__*G\u0002$\u0005\u0012/C\u0017&_Ğ";
      p[3] = ":\u001fq_Hv:\u001ff\u0003Dy Tf\u001dDl'%4D\u0014";
      p[4] = "s\u000bpfwbx\u0004a)\u001bav\u0006cf7";
      p[5] = boolean.class;
      q[5] = "java/lang/Boolean";
      p[6] = "5O<yWc5O+%[l/\u0004+;[y(uye\u0003=";
      p[7] = "+\u0019<&an7\u0003>z{z'\u0000uk\u007fr!\u0005/&zv4\u0007uǸ";
      p[8] = "FQVD\u001e+ZKT\u0018\u0004?JH\u001f\t\u0003,L\rB\u000f\u0018*@MVD.1FOT\u000b\u0002\rLWE\u0003\u00029";
      p[9] = "x\u0017j\u000fd\u0013d\rhS~\u0007t\u000e#Bz\u000fr\u000by\u000f\u007f\u000bg\t#ƌ";
      p[10] = "q{";
      p[11] = "\u0010(TsH\u001eAt\tnu\u0006LwQr\u001c\nuyQb\u0018l\u0010a\t&E\u0016Pu\u0005.u";
      p[12] = "13\t \u0007-}mS%{9`+X=\u0017\u000b0g\u0000g{g|k\u0001j\u0001'hg\tZ";
      p[13] = " agNk+`86\u001a\rշ\u001dl(\u000fqzp09\u0004n";
      p[14] = "u\u0019\u0007Wt1!\u001d\u0005\r\rƛKL\u0012E3`*\n\bSm\u0001";
      p[15] = "\u0013k#Fg\nA*>=e\u001eS\u000b.Yw\u001e/lwF{\u000e@e:Xrs";
      p[16] = ")\u000b[U\f'/\u0013\b\u0010l5\u0010JS\u0011Qf}\u0015XW\u0017\\*@\u001eQV1uKX\u0017l";
      p[17] = "`\"Pd\f\u0015f:\u0003!lϽYdXmT\b0$\u0001<\u0000";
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
               var12 = v(126398884394257L, 0L);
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
               var23 = v(126398884394257L, 0L);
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
               var23 = v(126398884394257L, 0L);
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
         if (var8 != 253 && var8 != 211 && var8 != 'y' && var8 != 206) {
            var11 = x(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'b') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'K') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = w(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 253) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 211) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_72A448" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
