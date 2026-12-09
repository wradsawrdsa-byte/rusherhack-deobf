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

public final class C_52019D extends ColorSetting {
   private static final long a = C_D10D50.a(-4789223090176923736L, -835203176318364186L, MethodHandles.lookup().lookupClass()).a(39641540477370L);
   private static final Object[] m = new Object[20];
   private static final String[] n = new String[20];

   public C_52019D(C_C38417 var1, String var2, Color var3) {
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
      // 00: getstatic org/rusherhack/client/impl/C_52019D.a J
      // 03: ldc2_w 29935067264100
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 5843869279281604020
      // 0b: lload 1
      // 0c: invokedynamic x (JJ)Z bsm=org/rusherhack/client/impl/C_52019D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: ldc2_w 5843677071192881495
      // 15: lload 1
      // 16: invokedynamic x (JJ)Lorg/rusherhack/client/api/system/IHudManager; bsm=org/rusherhack/client/impl/C_52019D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: iload 3
      // 1c: ifeq 4e
      // 1f: ldc2_w 5845549819637871048
      // 22: lload 1
      // 23: invokedynamic Ä (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_52019D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: ifeq 6b
      // 2b: goto 38
      // 2e: ldc2_w 5843622370655130307
      // 31: lload 1
      // 32: invokedynamic x (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_52019D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: ldc2_w 5843677071192881495
      // 3b: lload 1
      // 3c: invokedynamic x (JJ)Lorg/rusherhack/client/api/system/IHudManager; bsm=org/rusherhack/client/impl/C_52019D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: goto 4e
      // 44: ldc2_w 5843622370655130307
      // 47: lload 1
      // 48: invokedynamic x (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_52019D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: ldc2_w 5845603985426062328
      // 51: lload 1
      // 52: invokedynamic Ä (Ljava/lang/Object;JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_52019D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: aload 0
      // 58: ldc2_w 5843448827065370664
      // 5b: lload 1
      // 5c: invokedynamic Ä (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_52019D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: ldc2_w 5845471812563262658
      // 64: lload 1
      // 65: invokedynamic x (Ljava/lang/Object;IJJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_52019D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: areturn
      // 6b: aload 0
      // 6c: invokespecial org/rusherhack/client/api/setting/ColorSetting.getValue ()Ljava/awt/Color;
      // 6f: areturn
   }

   @Override
   public boolean isThemeSync() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_52019D.a J
      // 03: ldc2_w 19440744617589
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -934335629162690651
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_C38417.Ԟ ()Z
      // 11: istore 3
      // 12: ldc2_w -933965023709340858
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: invokestatic org/rusherhack/client/api/RusherHackAPI.getHudManager ()Lorg/rusherhack/client/api/system/IHudManager;
      // 1b: ldc2_w -932751676248006130
      // 1e: lload 1
      // 1f: pop2
      // 20: pop2
      // 21: invokeinterface org/rusherhack/client/api/system/IHudManager.isThemeColorSynced ()Z 1
      // 26: iload 3
      // 27: ifeq 55
      // 2a: ifeq 51
      // 2d: goto 3d
      // 30: ldc2_w -934007629270912814
      // 33: lload 1
      // 34: pop2
      // 35: pop2
      // 36: checkcast net/minecraft/class_151
      // 39: invokestatic org/rusherhack/client/impl/C_52019D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3c: athrow
      // 3d: bipush 2
      // 3e: bipush 3
      // 3f: ixor
      // 40: dup
      // 41: dup
      // 42: pop2
      // 43: ireturn
      // 44: ldc2_w -934007629270912814
      // 47: lload 1
      // 48: pop2
      // 49: pop2
      // 4a: checkcast net/minecraft/class_151
      // 4d: invokestatic org/rusherhack/client/impl/C_52019D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 50: athrow
      // 51: aload 0
      // 52: invokespecial org/rusherhack/client/api/setting/ColorSetting.isThemeSync ()Z
      // 55: ireturn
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
               case 0 -> 46;
               case 1 -> 14;
               case 2 -> 48;
               case 3 -> 18;
               case 4 -> 33;
               case 5 -> 63;
               case 6 -> 9;
               case 7 -> 30;
               case 8 -> 23;
               case 9 -> 42;
               case 10 -> 56;
               case 11 -> 41;
               case 12 -> 19;
               case 13 -> 10;
               case 14 -> 44;
               case 15 -> 31;
               case 16 -> 7;
               case 17 -> 38;
               case 18 -> 2;
               case 19 -> 25;
               case 20 -> 22;
               case 21 -> 52;
               case 22 -> 27;
               case 23 -> 0;
               case 24 -> 4;
               case 25 -> 26;
               case 26 -> 35;
               case 27 -> 62;
               case 28 -> 50;
               case 29 -> 29;
               case 30 -> 37;
               case 31 -> 17;
               case 32 -> 3;
               case 33 -> 36;
               case 34 -> 49;
               case 35 -> 8;
               case 36 -> 47;
               case 37 -> 15;
               case 38 -> 57;
               case 39 -> 45;
               case 40 -> 16;
               case 41 -> 55;
               case 42 -> 21;
               case 43 -> 11;
               case 44 -> 39;
               case 45 -> 6;
               case 46 -> 12;
               case 47 -> 51;
               case 48 -> 5;
               case 49 -> 20;
               case 50 -> 40;
               case 51 -> 61;
               case 52 -> 32;
               case 53 -> 1;
               case 54 -> 59;
               case 55 -> 58;
               case 56 -> 60;
               case 57 -> 54;
               case 58 -> 24;
               case 59 -> 28;
               case 60 -> 34;
               case 61 -> 53;
               case 62 -> 43;
               default -> 13;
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
      m[0] = "1VLM4T-LN\u0011.@=O\u0005\u0000*H;J_M'Q7\nX\u00062U7JLM\u0005N2KY0#U*ME\u0004";
      m[1] = int.class;
      n[1] = "java/lang/Integer";
      m[2] = "9\\\n\u001b[`%F\bGAt5ECVE|3@\u0019\u001bHe?\u0000?@Z}3\\%TJ~\u0017~$";
      m[3] = "JY\u000400?VC\u0006l*+F@M}.#@E\u00170#:L\u0005\u0010g1>@FMW\n?Af\u0002p#-@Y";
      m[4] = "eM6o\u001fTxXnM^Y`^";
      m[5] = "cf C\u000ea\u007f|\"\u001f\u0014uo\u007fi\u000e\u0010}iz3C\u0015y|xiţ";
      m[6] = boolean.class;
      n[6] = "java/lang/Boolean";
      m[7] = "2\u0004V\u0000\u0006\u0016.\u001eT\\\u001c\u0002>\u001d\u001fM\u0018\n8\u0018E\u0000\u001d\u000e-\u001a\u001fȴ";
      m[8] = "x`-\t+Qx`:U'^b+:K'KeZh\u0012w";
      m[9] = "f\u0004c7T8z\u001eakN,j\u001d*zI?lXqmO!zXGvJ\"{#ppJ>";
      m[10] = "$iVb\u001d\u001d/fG-|\u0013$mCw";
      m[11] = "W\u0007h\u0006_F\u0013D6\u0014'իk\u0007~\u0003_\u0016R\u0007iTN}";
      m[12] = "\u0005^2CBR\t\n\"Y{GU\u001d\u0000Z\u001fUUadH\u001aXF\u00104I\u0005N8";
      m[13] = "J8iBV\u0000O:v'UVZ\u000em_ZR&<9JB\u0000Z(rY:";
      m[14] = "\u001an.!-&@/*tM&M+\u0003f!\fI1*t 3 m) &%C:;b/I";
      m[15] = "|~\u001b\u0018TDp*\u000b\u0002mWA\u007fIV\t]z;\u001cV\u0006>\u007f\u007fI\f\u000e\u0005;*I\u0003m";
      m[16] = "-\u0004nlb7\u007fZby\u00013i\fa}y&i\bampO)\u001efv\u007f>y\u001fy`\u00014#\b\u007f=} h\u001b\u0007<z.c\u001bvl{1ue";
      m[17] = "#21>u\u0018t s7\u0019\u001ab\u0004j8|\u0016R?n2c h>a8u{%!m-rB%6:<\u0019";
      m[18] = "L\u000f\u0012\u0000\u0015T\u001b\u001dP\tyX\u001b\u0019q\u0011\u0018R\u001f\u001fX \u001eS\u0011\u001f)Q\u0002V\u0006\u001bX\u0001\u0003I\u0010e";
      m[19] = "8','$9o5n.H;y\u0002s+\"3f\u0006p(/ Y<q'%6\u0002qn+01;qy|!Z";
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
               var12 = j(751077417165830L, 0L);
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
               var23 = j(751077417165830L, 0L);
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
               var23 = j(751077417165830L, 0L);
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
         if (var8 != 'O' && var8 != 'd' && var8 != 'F' && var8 != 165) {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 196) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'x') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'O') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'd') {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_52019D" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
