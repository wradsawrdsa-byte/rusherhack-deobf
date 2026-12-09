package org.rusherhack.client.impl;

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.local.LocalAccess;

public final class C_8A9AA8 extends ColorSetting {
   private static final long a = C_D10D50.a(456421205125906969L, -9132455197599390017L, MethodHandles.lookup().lookupClass()).a(111458505259271L);
   private static final Object[] m = new Object[21];
   private static final String[] n = new String[21];

   @Override
   public boolean isThemeSync() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_8A9AA8.a J
      // 03: ldc2_w 85648811544541
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -932429983387045934
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_7A0C66.ʊ ()[Lorg/rusherhack/core/setting/Setting;
      // 11: astore 3
      // 12: ldc2_w -934003152232077678
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: invokestatic org/rusherhack/client/api/RusherHackAPI.getHudManager ()Lorg/rusherhack/client/api/system/IHudManager;
      // 1b: ldc2_w -932719245443689963
      // 1e: lload 1
      // 1f: pop2
      // 20: pop2
      // 21: invokeinterface org/rusherhack/client/api/system/IHudManager.isThemeColorSynced ()Z 1
      // 26: aload 3
      // 27: ifnonnull 55
      // 2a: ifeq 51
      // 2d: goto 3d
      // 30: ldc2_w -932637289771314451
      // 33: lload 1
      // 34: pop2
      // 35: pop2
      // 36: checkcast net/minecraft/class_151
      // 39: invokestatic org/rusherhack/client/impl/C_8A9AA8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3c: athrow
      // 3d: bipush 4
      // 3e: bipush 5
      // 3f: ixor
      // 40: dup
      // 41: dup
      // 42: pop2
      // 43: ireturn
      // 44: ldc2_w -932637289771314451
      // 47: lload 1
      // 48: pop2
      // 49: pop2
      // 4a: checkcast net/minecraft/class_151
      // 4d: invokestatic org/rusherhack/client/impl/C_8A9AA8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 50: athrow
      // 51: aload 0
      // 52: invokespecial org/rusherhack/client/api/setting/ColorSetting.isThemeSync ()Z
      // 55: ireturn
   }

   public C_8A9AA8(C_DAE861 var1, String var2, Color var3) {
      super(var2, var3);
   }

   @Override
   public Color getValue() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_8A9AA8.a J
      // 03: ldc2_w 78554974744012
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 5845211936197381571
      // 0b: lload 1
      // 0c: invokedynamic M (JJ)[Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/impl/C_8A9AA8.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: ldc2_w 5843644281352160387
      // 15: lload 1
      // 16: invokedynamic M (JJ)Lorg/rusherhack/client/api/system/IHudManager; bsm=org/rusherhack/client/impl/C_8A9AA8.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 3
      // 1c: ifnonnull 4e
      // 1f: ldc2_w 5845642953028310508
      // 22: lload 1
      // 23: invokedynamic o (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_8A9AA8.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: ifeq 6b
      // 2b: goto 38
      // 2e: ldc2_w 5845551113109270780
      // 31: lload 1
      // 32: invokedynamic M (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_8A9AA8.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: ldc2_w 5843644281352160387
      // 3b: lload 1
      // 3c: invokedynamic M (JJ)Lorg/rusherhack/client/api/system/IHudManager; bsm=org/rusherhack/client/impl/C_8A9AA8.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: goto 4e
      // 44: ldc2_w 5845551113109270780
      // 47: lload 1
      // 48: invokedynamic M (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_8A9AA8.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: ldc2_w 5845421199447612984
      // 51: lload 1
      // 52: invokedynamic o (Ljava/lang/Object;JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_8A9AA8.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: aload 0
      // 58: ldc2_w 5843462994293292648
      // 5b: lload 1
      // 5c: invokedynamic o (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_8A9AA8.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: ldc2_w 5843624654763403667
      // 64: lload 1
      // 65: invokedynamic M (Ljava/lang/Object;IJJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_8A9AA8.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: areturn
      // 6b: aload 0
      // 6c: invokespecial org/rusherhack/client/api/setting/ColorSetting.getValue ()Ljava/awt/Color;
      // 6f: areturn
   }

   static {
      c();
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (n[var4] != null) {
         return var4;
      } else {
         Object var5 = m[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 59;
               case 1 -> 8;
               case 2 -> 14;
               case 3 -> 21;
               case 4 -> 54;
               case 5 -> 15;
               case 6 -> 41;
               case 7 -> 23;
               case 8 -> 5;
               case 9 -> 40;
               case 10 -> 6;
               case 11 -> 48;
               case 12 -> 30;
               case 13 -> 33;
               case 14 -> 28;
               case 15 -> 20;
               case 16 -> 25;
               case 17 -> 44;
               case 18 -> 26;
               case 19 -> 57;
               case 20 -> 1;
               case 21 -> 58;
               case 22 -> 18;
               case 23 -> 27;
               case 24 -> 62;
               case 25 -> 51;
               case 26 -> 56;
               case 27 -> 32;
               case 28 -> 12;
               case 29 -> 22;
               case 30 -> 37;
               case 31 -> 43;
               case 32 -> 19;
               case 33 -> 34;
               case 34 -> 11;
               case 35 -> 46;
               case 36 -> 4;
               case 37 -> 3;
               case 38 -> 35;
               case 39 -> 50;
               case 40 -> 36;
               case 41 -> 31;
               case 42 -> 0;
               case 43 -> 42;
               case 44 -> 16;
               case 45 -> 9;
               case 46 -> 55;
               case 47 -> 24;
               case 48 -> 47;
               case 49 -> 38;
               case 50 -> 10;
               case 51 -> 2;
               case 52 -> 17;
               case 53 -> 60;
               case 54 -> 52;
               case 55 -> 53;
               case 56 -> 39;
               case 57 -> 49;
               case 58 -> 13;
               case 59 -> 29;
               case 60 -> 7;
               case 61 -> 45;
               case 62 -> 61;
               default -> 63;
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

            n[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      m[0] = "d1dKIcx+f\u0017Swh(-\u0006W\u007fn-wKR{{/-\u008f";
      m[1] = "\u0018o\u0018\u0018)r\u0005z@:h\u007f\u001d|";
      m[2] = "?x:\u0017$e#b8K>q3asZ:y5d)\u00177`9$.\\\"d9d:\u0017\u0015\u007f<e/j3d$c3^";
      m[3] = int.class;
      n[3] = "java/lang/Integer";
      m[4] = "yC\\_\u0018\u001deY^\u0003\u0002\tuZ\u0015\u0012\u0006\u0001s_O_\u000b\u0018\u007f\u001fi\u0004\u0019\u0000sCs\u0010\t\u0003War";
      m[5] = "S\u000e%p5\u001fO\u0014',/\u000b_\u0017l=+\u0003Y\u00126p&\u001aUR1'4\u001eY\u0011l\u0017\u000f\u001fX1#0&\rY\u000e";
      m[6] = "^hyT\u0002\u0017Br{\b\u0018\u0003Rq0\u0019\u001f\u0010T4k\u000e\u0019\u000eB4]\u0015\u001c\rCOj\u0013\u001c\u0011";
      m[7] = boolean.class;
      n[7] = "java/lang/Boolean";
      m[8] = "l\u000bAbz\\l\u000bV>vSv@V vFq1\u0004y&";
      m[9] = "=|\"DQ+!f \u0018K?1ek\tO77`1DJ3\"bkя";
      m[10] = "FQ|fj\u0013oh`|hOu|p\u007f#^rov:~Xiizzj\u0013Nxg`dSz&";
      m[11] = "JYgy\u0016\u0004AVv6w\nJ]rl";
      m[12] = "\u0006\u0019\u00145!\\\u0016\fO_w\t\u001a9\u0018;e\tf\u001fK/u\u0004Y\u0006Kc\u0018";
      m[13] = "=d-aC\u0002k5!k(Rj\"\u0006dP]n^uiG@be3;FC\u0007";
      m[14] = "\t\"2#\u000f\u0012Ofazu\r^ \u0019b\u0019'Z:0p\u0018\u00183g(m\u0013\u000bSmap\u001cb";
      m[15] = "Y\u000f7M[0\b\u0002-\t:=\u001f\f0\rB(\u001f\b0\u001dKA\u001d_&\u001bZ~\u0004_jv\u0000(\n\u00183MFz\u000b\u001bV\u000e\u00001\b\u0005i\u0017\u0000}e";
      m[16] = "\b9]\u0010J`\u0002p@\u001f#aH\u0014O\u001bFmx/K\u0011Y[B.D\u001bO\u0000\u000f8U\u0012\u00181MqB\u0018#";
      m[17] = "|.9Ib`vg$F\u000bo*#\u0013Uje.%:dld %KW1p*?tN1<G";
      m[18] = "?&\f\u0011\u0004;5o\u0011\u001em:\u007f\u0018\u001a\u0010\u00072`\u001c\u0019\u0013\n!_&\u0018\u001c\u00007\u0004k\u000e\r\t`5)G\u001a\u0003[";
      m[19] = "\rNA\u00066\u001b\u001d[\u001alf#PB\u0014\u0013jC\u0002RM\u001e\u000f\u001e\u001f\u0000[\toL\u000fYVl";
      m[20] = "1\u001d6\u0012`\u001d~No\u0013\u0018ʥ\u000f@b\u0013vZv\u0003jEz'";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = m[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(n[var4]);
            m[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = f(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = m[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = n[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               m[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
                  if (var13 != null) {
                     m[var4] = var13;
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
               var12 = j(793351666951417L, 0L);
            }
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = f(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = m[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = n[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = e(var23, var10, var15, var13, var14);
            if (var26 != null) {
               m[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j(793351666951417L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = f(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     m[var4] = var19;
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
               var23 = j(793351666951417L, 0L);
            }
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'V' && var8 != 'W' && var8 != 'L' && var8 != 'K') {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'o') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'M') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'V') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'W') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'L') {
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_8A9AA8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
