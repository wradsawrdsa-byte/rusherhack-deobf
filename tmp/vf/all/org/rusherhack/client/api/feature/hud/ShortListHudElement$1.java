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

public final class ShortListHudElement$1 extends ColorSetting {
   private static final long a = C_D10D50.a(-8804329553114459093L, 4987238203384543002L, MethodHandles.lookup().lookupClass()).a(176308302206694L);
   private static final Object[] m = new Object[21];
   private static final String[] n = new String[21];

   public ShortListHudElement$1(ShortListHudElement var1, String var2, Color var3) {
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
      // 00: getstatic org/rusherhack/client/api/feature/hud/ShortListHudElement$1.a J
      // 03: ldc2_w 43206105964551
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 5845237483344431202
      // 0b: lload 1
      // 0c: invokedynamic Ö (JJ)[I bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement$1.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: ldc2_w 5843654398789157625
      // 15: lload 1
      // 16: invokedynamic Ö (JJ)Lorg/rusherhack/client/api/system/IHudManager; bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement$1.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 3
      // 1c: ifnonnull 4e
      // 1f: ldc2_w 5845626145799094233
      // 22: lload 1
      // 23: invokedynamic ÿ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement$1.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: ifeq 6b
      // 2b: goto 38
      // 2e: ldc2_w 5843528167336349264
      // 31: lload 1
      // 32: invokedynamic Ö (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement$1.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: ldc2_w 5843654398789157625
      // 3b: lload 1
      // 3c: invokedynamic Ö (JJ)Lorg/rusherhack/client/api/system/IHudManager; bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement$1.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: goto 4e
      // 44: ldc2_w 5843528167336349264
      // 47: lload 1
      // 48: invokedynamic Ö (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement$1.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: ldc2_w 5845428677877576303
      // 51: lload 1
      // 52: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/awt/Color; bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement$1.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: aload 0
      // 58: ldc2_w 5843452339445373751
      // 5b: lload 1
      // 5c: invokedynamic ÿ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement$1.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: ldc2_w 5843584092634832552
      // 64: lload 1
      // 65: invokedynamic Ö (Ljava/lang/Object;IJJ)Ljava/awt/Color; bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement$1.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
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
      // 00: getstatic org/rusherhack/client/api/feature/hud/ShortListHudElement$1.a J
      // 03: ldc2_w 50423439852054
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -932387981444339085
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/feature/hud/HudElement.ŗ ()[I
      // 11: astore 3
      // 12: ldc2_w -933971212804316952
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: invokestatic org/rusherhack/client/api/RusherHackAPI.getHudManager ()Lorg/rusherhack/client/api/system/IHudManager;
      // 1b: ldc2_w -932671328011247650
      // 1e: lload 1
      // 1f: pop2
      // 20: pop2
      // 21: invokeinterface org/rusherhack/client/api/system/IHudManager.isThemeColorSynced ()Z 1
      // 26: aload 3
      // 27: ifnonnull 55
      // 2a: ifeq 51
      // 2d: goto 3d
      // 30: ldc2_w -934097251231126463
      // 33: lload 1
      // 34: pop2
      // 35: pop2
      // 36: checkcast net/minecraft/class_151
      // 39: invokestatic org/rusherhack/client/api/feature/hud/ShortListHudElement$1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3c: athrow
      // 3d: bipush 3
      // 3e: bipush 5
      // 3f: iand
      // 40: dup
      // 41: dup
      // 42: pop2
      // 43: ireturn
      // 44: ldc2_w -934097251231126463
      // 47: lload 1
      // 48: pop2
      // 49: pop2
      // 4a: checkcast net/minecraft/class_151
      // 4d: invokestatic org/rusherhack/client/api/feature/hud/ShortListHudElement$1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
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
               case 0 -> 14;
               case 1 -> 8;
               case 2 -> 53;
               case 3 -> 19;
               case 4 -> 44;
               case 5 -> 46;
               case 6 -> 4;
               case 7 -> 7;
               case 8 -> 48;
               case 9 -> 20;
               case 10 -> 24;
               case 11 -> 30;
               case 12 -> 5;
               case 13 -> 28;
               case 14 -> 52;
               case 15 -> 51;
               case 16 -> 6;
               case 17 -> 54;
               case 18 -> 62;
               case 19 -> 25;
               case 20 -> 41;
               case 21 -> 34;
               case 22 -> 39;
               case 23 -> 0;
               case 24 -> 35;
               case 25 -> 60;
               case 26 -> 63;
               case 27 -> 57;
               case 28 -> 49;
               case 29 -> 13;
               case 30 -> 22;
               case 31 -> 21;
               case 32 -> 9;
               case 33 -> 38;
               case 34 -> 42;
               case 35 -> 32;
               case 36 -> 1;
               case 37 -> 31;
               case 38 -> 26;
               case 39 -> 29;
               case 40 -> 47;
               case 41 -> 37;
               case 42 -> 3;
               case 43 -> 59;
               case 44 -> 40;
               case 45 -> 11;
               case 46 -> 61;
               case 47 -> 55;
               case 48 -> 33;
               case 49 -> 58;
               case 50 -> 17;
               case 51 -> 2;
               case 52 -> 45;
               case 53 -> 18;
               case 54 -> 27;
               case 55 -> 50;
               case 56 -> 23;
               case 57 -> 36;
               case 58 -> 15;
               case 59 -> 43;
               case 60 -> 12;
               case 61 -> 16;
               case 62 -> 10;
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

            n[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      m[0] = "}/vk6 a5t7,4q6?&(<w3ek%%{sw %!g/tk, vsB-+'f\u0011x60\u001dg9T)!8w3eau";
      m[1] = "!p<ES\u0012!p+\u0019_\u001d;;+\u0007_\b<Jy^\u000f";
      m[2] = "Dw\u001czz\u0011Xm\u001e&`\u0005HnU7d\rNk\u000fzi\u0014B+\b1|\u0010Bk\u001czK\u000bGj\t\u0007m\u0010_l\u00153";
      m[3] = int.class;
      n[3] = "java/lang/Integer";
      m[4] = "U:\u001f1\u000eBI \u001dm\u0014VY#V|\u0010^_&\f1\u001dGSf*j\u000f__:0~\u001f\\{\u00181";
      m[5] = ">g\u0011&\u001f\u0015\"}\u0013z\u0005\u00012~Xk\u0001\t4{\u0002&\f\u00108;\u0005q\u001e\u00144xXA%\u00155X\u0017f\f\u00074g";
      m[6] = "-7\u0012SR00\"Jq\u0013=($";
      m[7] = "\"\u0004fA\u001d,>\u001ed\u001d\u00078.\u001d/\f\u00030(\u0018uA\u000e)$Xg\n\u000e-8\u0004dA\u0007,)XI\u001a\u000b\u001c!\u0013l\n\u0001-";
      m[8] = "3\n";
      m[9] = "s!\u001f\u0014a\u0005o;\u001dH{\u0011\u007f8VY|\u0002y}\rNz\u001co};U\u007f\u001fn\u0006\fS\u007f\u0003";
      m[10] = boolean.class;
      n[10] = "java/lang/Boolean";
      m[11] = "Kp'=\u0011\u0016@\u007f6rp\u0018Kt2(";
      m[12] = "uu\u0003\u0017\u001cNf*NoK?!+X\bR\u0003'{]\u0014\"\u0006'rY\u001f\u001e\u0000wwEo";
      m[13] = "Q\u0013\u001c\u007f\u00047\u0011\u0012\u001c7eb\u0005\bn\"\u001dm\u0001t\u001d<\bh\n\u0016Y(\u0001jh";
      m[14] = "=<\u001f2G\u0014<`\u0015>.\u0006k,d-B,o6M?C\u0013\u0006l\u0019;M\b`1\u0015.\u001fi";
      m[15] = "b4an\u0004`!2(fzr& wl\u0002g&$w|\u000b\u000e`4rf\u0003u=v{|z4&$tu\u0018p2-v\u0017Fs?8hl\u001b16\"\u0011";
      m[16] = "\u000f\u0010.\u0013=!R\u001c;A\\&Hq%\u001d9*xJ!\u0017&\u001cBK.\u001d0G\fL:\u0001'|P\u0010%\u000e\\";
      m[17] = ",G+\u0006cVqK>T\u0002_}\u0006\u0018\u001fcUy\u00001.eTw\u0000@Y\u007fSa\u0003;\u0004=Z{z";
      m[18] = "l#R\u00075/1/GUT(+Q]\u0003> 4U^\u000033\u000bo_\u000f9%P!X\u001b%2k}\u0004\u0004*I";
      m[19] = ",Xy@um?\u000748$q=g-\\6qA\u00059[:e:X{R \u001c";
      m[20] = "0\u001f\b+[Gl\u0019Ei%ģ\f\\\u0006zBL4\u0007\u0003a\u0015|";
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
               var12 = j(825062403994917L, 0L);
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
               var23 = j(825062403994917L, 0L);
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
               var23 = j(825062403994917L, 0L);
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
         if (var8 != 164 && var8 != 'V' && var8 != 205 && var8 != 226) {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 255) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 214) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 164) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'V') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 205) {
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
         throw new RuntimeException("org/rusherhack/client/api/feature/hud/ShortListHudElement$1" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
