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
import org.rusherhack.client.api.system.IRusherHackRegistry;
import org.rusherhack.core.interfaces.IReferenceable;
import org.rusherhack.local.LocalAccess;

public final class C_9A59AA implements IRusherHackRegistry {
   private final HashMap<String, IReferenceable> Ӱ = new HashMap<>();
   private static final long a = C_D10D50.a(4110715209825300116L, -8202744380379229552L, MethodHandles.lookup().lookupClass()).a(163718820328744L);
   private static final Object[] b = new Object[29];
   private static final String[] c = new String[29];

   @Override
   public void register(IReferenceable param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_9A59AA.a J
      // 003: ldc2_w 28884472434268
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 1758589819461087761
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_95D639.ӧ ()[Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 5
      // 018: ldc2_w 1757561817549697340
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/C_9A59AA.Ӱ Ljava/util/HashMap;
      // 021: aload 1
      // 022: ldc2_w 1758207525495479476
      // 025: lload 2
      // 026: pop2
      // 027: pop2
      // 028: invokeinterface org/rusherhack/core/interfaces/IReferenceable.getReferenceKey ()Ljava/lang/String; 1
      // 02d: aload 1
      // 02e: dup_x2
      // 02f: ldc2_w 1758024265348618758
      // 032: lload 2
      // 033: pop2
      // 034: pop2
      // 035: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 038: pop
      // 039: aload 4
      // 03b: ifnonnull 065
      // 03e: instanceof org/rusherhack/core/feature/IFeatureConfigurable
      // 041: ifeq 121
      // 044: goto 054
      // 047: ldc2_w 1758340245064141413
      // 04a: lload 2
      // 04b: pop2
      // 04c: pop2
      // 04d: checkcast net/minecraft/class_151
      // 050: invokestatic org/rusherhack/client/impl/C_9A59AA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 053: athrow
      // 054: aload 1
      // 055: goto 065
      // 058: ldc2_w 1758340245064141413
      // 05b: lload 2
      // 05c: pop2
      // 05d: pop2
      // 05e: checkcast net/minecraft/class_151
      // 061: invokestatic org/rusherhack/client/impl/C_9A59AA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 064: athrow
      // 065: checkcast org/rusherhack/core/feature/IFeatureConfigurable
      // 068: ldc2_w 1758278769570168430
      // 06b: lload 2
      // 06c: pop2
      // 06d: pop2
      // 06e: invokeinterface org/rusherhack/core/feature/IFeatureConfigurable.getSettings ()Ljava/util/List; 1
      // 073: ldc2_w 1758139944146021479
      // 076: lload 2
      // 077: pop2
      // 078: pop2
      // 079: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 07e: astore 1
      // 07f: aload 1
      // 080: ldc2_w 1757854816830420379
      // 083: lload 2
      // 084: pop2
      // 085: pop2
      // 086: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 08b: ifeq 121
      // 08e: aload 1
      // 08f: ldc2_w 1758510093045986399
      // 092: lload 2
      // 093: pop2
      // 094: pop2
      // 095: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 09a: checkcast org/rusherhack/core/setting/Setting
      // 09d: astore 0
      // 09e: ldc2_w 1757996963955888575
      // 0a1: lload 2
      // 0a2: pop2
      // 0a3: pop2
      // 0a4: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 0a7: ldc2_w 1756616332160483811
      // 0aa: lload 2
      // 0ab: pop2
      // 0ac: pop2
      // 0ad: invokevirtual org/rusherhack/client/C_D4316F.Ĥ ()Lorg/rusherhack/client/impl/C_9A59AA;
      // 0b0: aload 0
      // 0b1: ldc2_w 1758563464121314628
      // 0b4: lload 2
      // 0b5: pop2
      // 0b6: pop2
      // 0b7: checkcast org/rusherhack/core/interfaces/IReferenceable
      // 0ba: invokevirtual org/rusherhack/client/impl/C_9A59AA.register (Lorg/rusherhack/core/interfaces/IReferenceable;)V
      // 0bd: aload 0
      // 0be: ldc2_w 1757936933534145026
      // 0c1: lload 2
      // 0c2: pop2
      // 0c3: pop2
      // 0c4: invokevirtual org/rusherhack/core/setting/Setting.getAllSubSettings ()Ljava/util/List;
      // 0c7: ldc2_w 1758139944146021479
      // 0ca: lload 2
      // 0cb: pop2
      // 0cc: pop2
      // 0cd: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0d2: dup
      // 0d3: astore 0
      // 0d4: ldc2_w 1757854816830420379
      // 0d7: lload 2
      // 0d8: pop2
      // 0d9: pop2
      // 0da: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0df: ifeq 07f
      // 0e2: aload 0
      // 0e3: ldc2_w 1758510093045986399
      // 0e6: lload 2
      // 0e7: pop2
      // 0e8: pop2
      // 0e9: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0ee: checkcast org/rusherhack/core/setting/Setting
      // 0f1: astore 6
      // 0f3: ldc2_w 1757996963955888575
      // 0f6: lload 2
      // 0f7: pop2
      // 0f8: pop2
      // 0f9: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 0fc: ldc2_w 1756616332160483811
      // 0ff: lload 2
      // 100: pop2
      // 101: pop2
      // 102: invokevirtual org/rusherhack/client/C_D4316F.Ĥ ()Lorg/rusherhack/client/impl/C_9A59AA;
      // 105: aload 6
      // 107: ldc2_w 1758563464121314628
      // 10a: lload 2
      // 10b: pop2
      // 10c: pop2
      // 10d: checkcast org/rusherhack/core/interfaces/IReferenceable
      // 110: invokevirtual org/rusherhack/client/impl/C_9A59AA.register (Lorg/rusherhack/core/interfaces/IReferenceable;)V
      // 113: aload 0
      // 114: aload 4
      // 116: ifnonnull 09a
      // 119: aload 4
      // 11b: ifnonnull 080
      // 11e: goto 0d4
      // 121: return
   }

   @Override
   public IReferenceable get(String var1) {
      long var2 = a ^ 64624442015931L;
      long var10001 = 1622208093310418907L;
      long var10002 = 1621313116920267124L;
      return this.Ӱ.get(var1);
   }

   static {
      a();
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
               case 0 -> 48;
               case 1 -> 40;
               case 2 -> 35;
               case 3 -> 8;
               case 4 -> 10;
               case 5 -> 49;
               case 6 -> 26;
               case 7 -> 39;
               case 8 -> 21;
               case 9 -> 33;
               case 10 -> 28;
               case 11 -> 58;
               case 12 -> 7;
               case 13 -> 36;
               case 14 -> 0;
               case 15 -> 57;
               case 16 -> 43;
               case 17 -> 14;
               case 18 -> 23;
               case 19 -> 52;
               case 20 -> 15;
               case 21 -> 22;
               case 22 -> 55;
               case 23 -> 60;
               case 24 -> 2;
               case 25 -> 3;
               case 26 -> 32;
               case 27 -> 38;
               case 28 -> 62;
               case 29 -> 63;
               case 30 -> 12;
               case 31 -> 42;
               case 32 -> 19;
               case 33 -> 61;
               case 34 -> 53;
               case 35 -> 54;
               case 36 -> 5;
               case 37 -> 1;
               case 38 -> 30;
               case 39 -> 18;
               case 40 -> 20;
               case 41 -> 6;
               case 42 -> 51;
               case 43 -> 44;
               case 44 -> 16;
               case 45 -> 56;
               case 46 -> 47;
               case 47 -> 50;
               case 48 -> 45;
               case 49 -> 27;
               case 50 -> 17;
               case 51 -> 13;
               case 52 -> 34;
               case 53 -> 25;
               case 54 -> 37;
               case 55 -> 31;
               case 56 -> 11;
               case 57 -> 59;
               case 58 -> 46;
               case 59 -> 24;
               case 60 -> 9;
               case 61 -> 41;
               case 62 -> 29;
               default -> 4;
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
      b[0] = "\u0015_7)1A\tE5u+U\u0019F~d/]\u001fC$)М";
      b[1] = " f}8^8<|\u007fdD,,\u007f4u@$*zn8E ?x4Ȋ";
      b[2] = "\u001f\u0001\u0007\\O \u0001\t\u001d\u0013(!\u0010\u0012\u0010I\u000e'";
      b[3] = ">\u0007y,<b5\bhc]l>\u0003l9";
      b[4] = "*\u000b\bN\u001eZ6\u0011\n\u0012\u0004N&\u0012A\u0003\u0003] W\u0006\u000e\u0018J7\u001f\u000e\u0003\t\\k0=\u0005\nJ7\u001c\u0001\u0003\tN'\u0015\n";
      b[5] = void.class;
      c[5] = "java/lang/Void";
      b[6] = "L/8/^1P5:sD%@6qb@-F3+/E)S1qƩ";
      b[7] = "f\u0019Tw\n@\u00139_x\u001b\u000fn!L\u007f\u0012F\u0006";
      b[8] = "V%<5;}H-&zYaO0";
      b[9] = "_];=1^TR*rLFGU#;";
      b[10] = "*\\\u0012sT\u000e6F\u0010/N\u001a&E[>I\t \u0000\u00138G\u000f0\\\u0010so= O\u0001(T\u001e\u0006A\u001b;O\u001c0\\\u0014?J\u001e";
      b[11] = "(l\u0001a^U(l\u0016=RZ2'\u0016#RO5VDz\u0002";
      b[12] = boolean.class;
      c[12] = "java/lang/Boolean";
      b[13] = "4[\b1}3(A\nmg'8BA|`4>\u0007\u001cz{22G\b1\\#/]\u0006qh";
      b[14] = "\u0000uU\u0013\u001e/\u001e}O\\x;\u0019|n\u0013@";
      b[15] = "e7\u007f7\u0010\u0014o6`VČ}%/<2X\u000210~V";
      b[16] = "\u0018gW\u0003O\nE*T\u0007/\u000fDj0\u0001OYQqIP\u0014\u0001I\u0016\n[\u0016\u0018No[\u0000N\u0000)";
      b[17] = "4V?O\u0011|oP1\u001b)k`Z-$\u0013m4R6]B6lJQ";
      b[18] = "mPJ\u000bD\u0006yO\boF\u0014rC\t\u0013Q\u0003\u001d\u0019\u0018\u0002[\u0002#AK\u0005Ey&R\u0000\nR\u0003zN\u000b\u0011<";
      b[19] = "%_1\u007fsYy\u0004%}\u0011Ӑ\u0019\u00079x~\u000fe\u0007$<i?";
      b[20] = "[8\u000e\u00070\u0014\u000fa\u000e\u0004M\b\u001a3\tV1\u000e\u001c^JC#\u0002^/\u0011E-Vf";
      b[21] = "\u0018P\u0011<\u0001v@\u0003\u0016\"z'NF&6\u0014%YW\u001a0\u0017\u000bNK|eK/\u001dC\u001d8\u0014(\u0012:";
      b[22] = "\u0004kY0rmYh\u0011,\u001f?V-;&c,Z7\u000f0\u001fm],X6b9\u0004,[K";
      b[23] = "F\rX,\u0007.R\u0012\u001aH\u0016Q\t\r\u001dyGmT\u0006^&\u007fnD\u0002QpC3OA\u000eH";
      b[24] = "\"_\u001ed\u0003)yY\u00100;8rX6bK$\u001b\u0013\u0001}\u0006bvCA~\u0006X";
      b[25] = "O\u00149Y\u0018=\u0017\u0017+^}5\u0013T\u000b\u0007\u0019\u0001\u0003B\u0019\u000e\u0001&\u001fN-\u0018}g\u0018Uz\u001e\u00003AUyc";
      b[26] = "%K7\u0001fF/J(`Ξ/%K7\u0001fF/J(";
      b[27] = "U\fO}\u00118\bALyq*\u0019\u0001(\u007f\u0011k\u001c\u001aQ.J3\u0004}\u0012%H*\u0003\u0004C~\u00102dGH|\t5\u001d\u0016\u0013$\u0011R";
      b[28] = "I4(*iQ]+jNө.\b7wvqDUztr";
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
               var12 = b(251213060908745L, 0L);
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
               var23 = b(251213060908745L, 0L);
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
               var23 = b(251213060908745L, 0L);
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
         if (var8 != 255 && var8 != 220 && var8 != 229 && var8 != 'Y') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'Z') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 249) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 255) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 220) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 229) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_9A59AA" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
