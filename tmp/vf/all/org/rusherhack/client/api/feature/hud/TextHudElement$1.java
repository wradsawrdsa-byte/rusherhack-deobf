package org.rusherhack.client.api.feature.hud;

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
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public final class TextHudElement$1 extends ColorSetting {
   private static final long a = C_D10D50.a(4865815251916182883L, 5473017099735584108L, MethodHandles.lookup().lookupClass()).a(16056203937656L);
   private static final Object[] m = new Object[21];
   private static final String[] n = new String[21];

   public TextHudElement$1(TextHudElement var1, String var2, Color var3) {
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
      // 00: getstatic org/rusherhack/client/api/feature/hud/TextHudElement$1.a J
      // 03: ldc2_w 81952142470262
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 5845236126107505870
      // 0b: lload 1
      // 0c: invokedynamic J (JJ)[I bsm=org/rusherhack/client/api/feature/hud/TextHudElement$1.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: ldc2_w 5843583205501680509
      // 15: lload 1
      // 16: invokedynamic J (JJ)Lorg/rusherhack/client/api/system/IHudManager; bsm=org/rusherhack/client/api/feature/hud/TextHudElement$1.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 3
      // 1c: ifnonnull 4e
      // 1f: ldc2_w 5845596858453221759
      // 22: lload 1
      // 23: invokedynamic b (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/hud/TextHudElement$1.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: ifeq 6b
      // 2b: goto 38
      // 2e: ldc2_w 5843495906048285857
      // 31: lload 1
      // 32: invokedynamic J (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/feature/hud/TextHudElement$1.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: ldc2_w 5843583205501680509
      // 3b: lload 1
      // 3c: invokedynamic J (JJ)Lorg/rusherhack/client/api/system/IHudManager; bsm=org/rusherhack/client/api/feature/hud/TextHudElement$1.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: goto 4e
      // 44: ldc2_w 5843495906048285857
      // 47: lload 1
      // 48: invokedynamic J (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/feature/hud/TextHudElement$1.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: ldc2_w 5845634413906641602
      // 51: lload 1
      // 52: invokedynamic b (Ljava/lang/Object;JJ)Ljava/awt/Color; bsm=org/rusherhack/client/api/feature/hud/TextHudElement$1.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: aload 0
      // 58: ldc2_w 5843695443247025997
      // 5b: lload 1
      // 5c: invokedynamic b (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/api/feature/hud/TextHudElement$1.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: ldc2_w 5845501147303462530
      // 64: lload 1
      // 65: invokedynamic J (Ljava/lang/Object;IJJ)Ljava/awt/Color; bsm=org/rusherhack/client/api/feature/hud/TextHudElement$1.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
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
      // 00: getstatic org/rusherhack/client/api/feature/hud/TextHudElement$1.a J
      // 03: ldc2_w 70503296831079
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -932392602793494817
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/feature/hud/HudElement.ŗ ()[I
      // 11: astore 3
      // 12: ldc2_w -934046804453090964
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: invokestatic org/rusherhack/client/api/RusherHackAPI.getHudManager ()Lorg/rusherhack/client/api/system/IHudManager;
      // 1b: ldc2_w -932763074679308749
      // 1e: lload 1
      // 1f: pop2
      // 20: pop2
      // 21: invokeinterface org/rusherhack/client/api/system/IHudManager.isThemeColorSynced ()Z 1
      // 26: aload 3
      // 27: ifnonnull 55
      // 2a: ifeq 51
      // 2d: goto 3d
      // 30: ldc2_w -934129654290923856
      // 33: lload 1
      // 34: pop2
      // 35: pop2
      // 36: checkcast net/minecraft/class_151
      // 39: invokestatic org/rusherhack/client/api/feature/hud/TextHudElement$1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3c: athrow
      // 3d: bipush 3
      // 3e: bipush 5
      // 3f: iand
      // 40: dup
      // 41: dup
      // 42: pop2
      // 43: ireturn
      // 44: ldc2_w -934129654290923856
      // 47: lload 1
      // 48: pop2
      // 49: pop2
      // 4a: checkcast net/minecraft/class_151
      // 4d: invokestatic org/rusherhack/client/api/feature/hud/TextHudElement$1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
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
               case 0 -> 26;
               case 1 -> 50;
               case 2 -> 6;
               case 3 -> 42;
               case 4 -> 34;
               case 5 -> 2;
               case 6 -> 40;
               case 7 -> 21;
               case 8 -> 41;
               case 9 -> 17;
               case 10 -> 57;
               case 11 -> 52;
               case 12 -> 54;
               case 13 -> 30;
               case 14 -> 23;
               case 15 -> 7;
               case 16 -> 15;
               case 17 -> 58;
               case 18 -> 46;
               case 19 -> 13;
               case 20 -> 47;
               case 21 -> 49;
               case 22 -> 4;
               case 23 -> 51;
               case 24 -> 10;
               case 25 -> 12;
               case 26 -> 32;
               case 27 -> 35;
               case 28 -> 61;
               case 29 -> 16;
               case 30 -> 60;
               case 31 -> 48;
               case 32 -> 44;
               case 33 -> 63;
               case 34 -> 14;
               case 35 -> 33;
               case 36 -> 43;
               case 37 -> 3;
               case 38 -> 24;
               case 39 -> 25;
               case 40 -> 19;
               case 41 -> 0;
               case 42 -> 31;
               case 43 -> 5;
               case 44 -> 22;
               case 45 -> 20;
               case 46 -> 62;
               case 47 -> 8;
               case 48 -> 18;
               case 49 -> 1;
               case 50 -> 45;
               case 51 -> 39;
               case 52 -> 38;
               case 53 -> 36;
               case 54 -> 37;
               case 55 -> 11;
               case 56 -> 27;
               case 57 -> 28;
               case 58 -> 53;
               case 59 -> 59;
               case 60 -> 55;
               case 61 -> 9;
               case 62 -> 56;
               default -> 29;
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
      m[0] = "\tl\u0016Z\u0003\u0015\u0015v\u0014\u0006\u0019\u0001\u0005u_\u0017\u001d\t\u0003p\u0005Z\u0010\u0010\u000f0\u0017\u0011\u0010\u0014\u0013l\u0014Z\u0019\u0015\u00020%\u0011\t\u0014.k\u00151\u001d\u0005\u000b{\u001f\u0000UQ";
      m[1] = "YH5h\u0017>D]mJV3\\[";
      m[2] = "s+\u0018zDSo1\u001a&^G\u007f2Q7ZOy7\u000bzWVuw\f1BRu7\u0018zuIp6\r\u0007SRh0\u00113";
      m[3] = int.class;
      n[3] = "java/lang/Integer";
      m[4] = "\u0006\tt\fE\u0019\u001a\u0013vP_\r\n\u0010=A[\u0005\f\u0015g\fV\u001c\u0000UAWD\u0004\f\t[CT\u0007(+Z";
      m[5] = "\u0018\u0000\u0002\u0007N9\u0004\u001a\u0000[T-\u0014\u0019KJP%\u0012\u001c\u0011\u0007]<\u001e\\\u0016PO8\u0012\u001fK`t9\u0013?\u0004G]+\u0012\u0000";
      m[6] = "\u0002\bdw]z\u001e\u0012f+Gn\u000e\u0011-:Cf\b\u0014wwN\u007f\u0004Te<N{\u0018\bfwGz\tTK,KJ\u0001\u001fn<A{";
      m[7] = "#\u0006";
      m[8] = "s9z H9s9m|D6irmbD#n\u0003?;\u0014";
      m[9] = "Ri\u0015D\u0000dNs\u0017\u0018\u001ap^p\\\t\u001dcX5\u0007\u001e\u001b}N51\u0005\u001e~ON\u0006\u0003\u001eb";
      m[10] = boolean.class;
      n[10] = "java/lang/Boolean";
      m[11] = ";]RgpJ0RC(\u0011D;YGr";
      m[12] = "Gh-9jZ\u0014\u00176C4W\u0007x''gC\u0002&_~vV\u0016o;-bSH\u0017";
      m[13] = "]\u0007\u0010U\u00032\u000ex\rB\u001c\u001e\n\u001c\u001fB`y\\E\u000bH\u00188\u0000\u001f\u0013/";
      m[14] = "a\r\u000f1\u0002'gJ\u0003`<)5\u000f)nD&1sZiD?3\u000b\u001ezX9X";
      m[15] = "p\u0002UJJr;]@S8%&A|VT\u000f\"[UDU0K\u0006ZE\u0004$q^\u0001AFJ";
      m[16] = "\\\u001e_\u001en\u0015\u001eC\n\u0002\u000e\u0004\u0018\u0017\\\u0018v\u0011\u0018\u0013\\\b\u007fx[A\u0007\ni\u0000\u001a\u001d]\u0012\u000eB\u0001\u0006C\bv\u0006\u0012\u001aEc7G_\u0017]\u001bv\u001b\u0005\u000f:";
      m[17] = "y\u0019$\u001ah\u001f!B X\u0006D9#*KcH\t\u0018.A|~3\u0019!Kj%}Dp\u0019iD&\u001c-I\u0006";
      m[18] = "\"BA|isz\u0019E>\u0007&tXw:f,p^^\u000b`-~^/y8tpCW8d.h$";
      m[19] = "fD@\u001f%u>\u001fD]K.&mJD!&9iIG,5\u0006SHH&#]\u001d\u0015\u0019t <FMD$O";
      m[20] = "fvu\u000b\u0004\u000f>c.\teŠZ%#\t\u001aZ(bs\u001b\u001d?";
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
               var12 = j(818273330317787L, 0L);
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
               var23 = j(818273330317787L, 0L);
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
               var23 = j(818273330317787L, 0L);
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
         if (var8 != 'd' && var8 != 226 && var8 != 254 && var8 != 'w') {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'b') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'J') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'd') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 226) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 254) {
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
         throw new RuntimeException("org/rusherhack/client/api/feature/hud/TextHudElement$1" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
