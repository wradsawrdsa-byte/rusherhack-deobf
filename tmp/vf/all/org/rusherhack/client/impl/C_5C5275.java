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

public final class C_5C5275 extends ColorSetting {
   private static final long a = C_D10D50.a(1017057753564117302L, -7481998160152901907L, MethodHandles.lookup().lookupClass()).a(53186386115731L);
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
      // 00: getstatic org/rusherhack/client/impl/C_5C5275.a J
      // 03: ldc2_w 77509926408464
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -932443517271309294
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_7A0C66.ʊ ()[Lorg/rusherhack/core/setting/Setting;
      // 11: astore 3
      // 12: ldc2_w -934038142832201496
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: invokestatic org/rusherhack/client/api/RusherHackAPI.getHudManager ()Lorg/rusherhack/client/api/system/IHudManager;
      // 1b: ldc2_w -932539285785183904
      // 1e: lload 1
      // 1f: pop2
      // 20: pop2
      // 21: invokeinterface org/rusherhack/client/api/system/IHudManager.isThemeColorSynced ()Z 1
      // 26: aload 3
      // 27: ifnonnull 55
      // 2a: ifeq 51
      // 2d: goto 3d
      // 30: ldc2_w -934171515821258273
      // 33: lload 1
      // 34: pop2
      // 35: pop2
      // 36: checkcast net/minecraft/class_151
      // 39: invokestatic org/rusherhack/client/impl/C_5C5275.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3c: athrow
      // 3d: bipush 3
      // 3e: bipush 5
      // 3f: iand
      // 40: dup
      // 41: dup
      // 42: pop2
      // 43: ireturn
      // 44: ldc2_w -934171515821258273
      // 47: lload 1
      // 48: pop2
      // 49: pop2
      // 4a: checkcast net/minecraft/class_151
      // 4d: invokestatic org/rusherhack/client/impl/C_5C5275.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 50: athrow
      // 51: aload 0
      // 52: invokespecial org/rusherhack/client/api/setting/ColorSetting.isThemeSync ()Z
      // 55: ireturn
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
      // 00: getstatic org/rusherhack/client/impl/C_5C5275.a J
      // 03: ldc2_w 84563678262017
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 5845180938116146691
      // 0b: lload 1
      // 0c: invokedynamic ä (JJ)[Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/impl/C_5C5275.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: ldc2_w 5843609450689303289
      // 15: lload 1
      // 16: invokedynamic ä (JJ)Lorg/rusherhack/client/api/system/IHudManager; bsm=org/rusherhack/client/impl/C_5C5275.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 3
      // 1c: ifnonnull 4e
      // 1f: ldc2_w 5845601530026911740
      // 22: lload 1
      // 23: invokedynamic æ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_5C5275.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: ifeq 6b
      // 2b: goto 38
      // 2e: ldc2_w 5843470420200532942
      // 31: lload 1
      // 32: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_5C5275.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: ldc2_w 5843609450689303289
      // 3b: lload 1
      // 3c: invokedynamic ä (JJ)Lorg/rusherhack/client/api/system/IHudManager; bsm=org/rusherhack/client/impl/C_5C5275.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: goto 4e
      // 44: ldc2_w 5843470420200532942
      // 47: lload 1
      // 48: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_5C5275.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: ldc2_w 5845494276696196704
      // 51: lload 1
      // 52: invokedynamic æ (Ljava/lang/Object;JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_5C5275.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: aload 0
      // 58: ldc2_w 5843691302841618757
      // 5b: lload 1
      // 5c: invokedynamic æ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_5C5275.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: ldc2_w 5845434556535301213
      // 64: lload 1
      // 65: invokedynamic ä (Ljava/lang/Object;IJJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_5C5275.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: areturn
      // 6b: aload 0
      // 6c: invokespecial org/rusherhack/client/api/setting/ColorSetting.getValue ()Ljava/awt/Color;
      // 6f: areturn
   }

   public C_5C5275(C_FB1C4B var1, String var2, Color var3) {
      super(var2, var3);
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
               case 0 -> 63;
               case 1 -> 35;
               case 2 -> 8;
               case 3 -> 41;
               case 4 -> 20;
               case 5 -> 1;
               case 6 -> 14;
               case 7 -> 59;
               case 8 -> 33;
               case 9 -> 0;
               case 10 -> 37;
               case 11 -> 31;
               case 12 -> 11;
               case 13 -> 36;
               case 14 -> 38;
               case 15 -> 32;
               case 16 -> 43;
               case 17 -> 22;
               case 18 -> 58;
               case 19 -> 13;
               case 20 -> 39;
               case 21 -> 19;
               case 22 -> 2;
               case 23 -> 18;
               case 24 -> 7;
               case 25 -> 9;
               case 26 -> 47;
               case 27 -> 62;
               case 28 -> 26;
               case 29 -> 42;
               case 30 -> 5;
               case 31 -> 12;
               case 32 -> 60;
               case 33 -> 53;
               case 34 -> 28;
               case 35 -> 25;
               case 36 -> 6;
               case 37 -> 50;
               case 38 -> 15;
               case 39 -> 46;
               case 40 -> 16;
               case 41 -> 61;
               case 42 -> 17;
               case 43 -> 55;
               case 44 -> 45;
               case 45 -> 3;
               case 46 -> 27;
               case 47 -> 54;
               case 48 -> 48;
               case 49 -> 10;
               case 50 -> 49;
               case 51 -> 4;
               case 52 -> 40;
               case 53 -> 30;
               case 54 -> 23;
               case 55 -> 56;
               case 56 -> 51;
               case 57 -> 29;
               case 58 -> 52;
               case 59 -> 34;
               case 60 -> 44;
               case 61 -> 57;
               case 62 -> 24;
               default -> 21;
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
      m[0] = "j\bhO\u0014\u0011v\u0012j\u0013\u000e\u0005f\u0011!\u0002\n\r`\u0014{O\u000f\tu\u0016!ҧ";
      m[1] = "\u0005m\u001c(@:\u0005m\u000btL5\u001f&\u000bjL \u0018WY3\u001c";
      m[2] = "\u0003\u0017\u0017\u0019\u0004-\u001f\r\u0015E\u001e9\u000f\u000e^T\u001a1\t\u000b\u0004\u0019\u0017(\u0005K\"B\u00050\t\u00178V\u00153-59";
      m[3] = "K^\t\f\u0017vWD\u000bP\rbGG@A\tjAB\u001a\f\u0004sM\u0002\u001d[\u0016wAA@k-v@a\u000fL\u0004dA^";
      m[4] = boolean.class;
      n[4] = "java/lang/Boolean";
      m[5] = "\u0002\t\u0018;#\u001e\u001e\u0013\u001ag9\n\u000e\u0010Qv=\u0002\b\u0015\u000b;8\u0006\u001d\u0017Qа";
      m[6] = "\u0014-\u001dU?\u0004=\u0014\u0001O=X'\u0000\u0011LvI \u0013\u0017\t+O;\u0015\u001bI?\u0004\u001c\u0004\u0006S1D(Z";
      m[7] = "gD\u0003o\u0012_{^\u00013\bKk]J\"\fCmX\u0010o\u0001Za\u0018\u0017$\u0014^aX\u0003o#EdY\u0016\u0012\u0005^|_\n&";
      m[8] = int.class;
      n[8] = "java/lang/Integer";
      m[9] = "\u001d\u0000-s\u001d\u0016\u0000\u0015uQ\\\u001b\u0018\u0013";
      m[10] = "i\rk|Kju\u0017i Q~e\u0014\"1VmcQy&PsuQO=Upt*x;Ul";
      m[11] = "|\tZ\u00058?w\u0006KJY1|\rO\u0010";
      m[12] = "~P>pIKiWQ|CG]\u00015nC;=\n;m@D2\u0004 c.";
      m[13] = "shH1)^do';N\u00177<^?.Gh+\u001aRw\u0017b)J2'Hum'";
      m[14] = "\u0010lN\u0001=\\P#J\u0005[VAbi\u0000#YE\u001e\u001e_\"AHgG\u0006<W,";
      m[15] = "p9Ih]yq)]dm'$>g(\u0001\r $N:\u00002IxD(]w$'\u001ck\u0011H";
      m[16] = "\u007fa9B\u0017\b 9z\u000e(\n(~\u001f\u001fC\u0002#n-\bY.\"f#\b(['h:\u001cWT)s4r";
      m[17] = "mh9#\u0014E/v1(kK(o5*\u0013^(k5:\u001a7ld9/\u0005Hcj\"!k\ti\u007f+5\u0012P0a=QUU8x=.Z[#vS";
      m[18] = "\u0018\u001d\u0012_N*GEQ\u0013q&Y\"\u000f\u0002\u0014*i\u0019\u000b\b\u000b\u001cS\u0018\u0004\u0002\u001dG\u0019DU\u000e\u0017x\u001d\f\nTq";
      m[19] = "`)R~b*?q\u00112]&!\u0005K)7.>\u0001H*:=\u0001;I%0+Zq\u0015t<!eu]+fG";
      m[20] = "$c+.9\r'gwfC˿\u001f p(<Bbqs:?}";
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
               var12 = j(824361690963061L, 0L);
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
               var23 = j(824361690963061L, 0L);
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
               var23 = j(824361690963061L, 0L);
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
         if (var8 != 'K' && var8 != 211 && var8 != 181 && var8 != 235) {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 230) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 228) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'K') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 211) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 181) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_5C5275" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
