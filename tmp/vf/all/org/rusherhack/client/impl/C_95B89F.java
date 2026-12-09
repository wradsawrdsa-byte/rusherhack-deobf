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

public final class C_95B89F extends ColorSetting {
   private static final long a = C_D10D50.a(-1424872095230496765L, -4458989285124094328L, MethodHandles.lookup().lookupClass()).a(228252061373697L);
   private static final Object[] m = new Object[21];
   private static final String[] n = new String[21];

   public C_95B89F(C_87C01E var1, String var2, Color var3) {
      super(var2, var3);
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
      // 00: getstatic org/rusherhack/client/impl/C_95B89F.a J
      // 03: ldc2_w 72497201682414
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -932428831987967143
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_7A0C66.ʊ ()[Lorg/rusherhack/core/setting/Setting;
      // 11: astore 3
      // 12: ldc2_w -934003832784186486
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: invokestatic org/rusherhack/client/api/RusherHackAPI.getHudManager ()Lorg/rusherhack/client/api/system/IHudManager;
      // 1b: ldc2_w -932718878073423340
      // 1e: lload 1
      // 1f: pop2
      // 20: pop2
      // 21: invokeinterface org/rusherhack/client/api/system/IHudManager.isThemeColorSynced ()Z 1
      // 26: aload 3
      // 27: ifnonnull 55
      // 2a: ifeq 51
      // 2d: goto 3d
      // 30: ldc2_w -934097486801181643
      // 33: lload 1
      // 34: pop2
      // 35: pop2
      // 36: checkcast net/minecraft/class_151
      // 39: invokestatic org/rusherhack/client/impl/C_95B89F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3c: athrow
      // 3d: bipush 3
      // 3e: bipush 1
      // 3f: ishr
      // 40: dup
      // 41: dup
      // 42: pop2
      // 43: ireturn
      // 44: ldc2_w -934097486801181643
      // 47: lload 1
      // 48: pop2
      // 49: pop2
      // 4a: checkcast net/minecraft/class_151
      // 4d: invokestatic org/rusherhack/client/impl/C_95B89F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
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
      // 00: getstatic org/rusherhack/client/impl/C_95B89F.a J
      // 03: ldc2_w 82979746854399
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 5845200064416840008
      // 0b: lload 1
      // 0c: invokedynamic I (JJ)[Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/impl/C_95B89F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: ldc2_w 5843643587915035035
      // 15: lload 1
      // 16: invokedynamic I (JJ)Lorg/rusherhack/client/api/system/IHudManager; bsm=org/rusherhack/client/impl/C_95B89F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 3
      // 1c: ifnonnull 4e
      // 1f: ldc2_w 5845569398249035756
      // 22: lload 1
      // 23: invokedynamic W (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_95B89F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: ifeq 6b
      // 2b: goto 38
      // 2e: ldc2_w 5843528128026166820
      // 31: lload 1
      // 32: invokedynamic I (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_95B89F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: ldc2_w 5843643587915035035
      // 3b: lload 1
      // 3c: invokedynamic I (JJ)Lorg/rusherhack/client/api/system/IHudManager; bsm=org/rusherhack/client/impl/C_95B89F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: goto 4e
      // 44: ldc2_w 5843528128026166820
      // 47: lload 1
      // 48: invokedynamic I (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_95B89F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: ldc2_w 5845617874269842750
      // 51: lload 1
      // 52: invokedynamic W (Ljava/lang/Object;JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_95B89F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: aload 0
      // 58: ldc2_w 5843460403666219958
      // 5b: lload 1
      // 5c: invokedynamic W (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_95B89F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: ldc2_w 5843613832538381809
      // 64: lload 1
      // 65: invokedynamic I (Ljava/lang/Object;IJJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_95B89F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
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
               case 0 -> 38;
               case 1 -> 1;
               case 2 -> 41;
               case 3 -> 23;
               case 4 -> 55;
               case 5 -> 26;
               case 6 -> 14;
               case 7 -> 52;
               case 8 -> 2;
               case 9 -> 42;
               case 10 -> 46;
               case 11 -> 47;
               case 12 -> 7;
               case 13 -> 36;
               case 14 -> 28;
               case 15 -> 25;
               case 16 -> 50;
               case 17 -> 22;
               case 18 -> 9;
               case 19 -> 17;
               case 20 -> 44;
               case 21 -> 35;
               case 22 -> 39;
               case 23 -> 58;
               case 24 -> 5;
               case 25 -> 19;
               case 26 -> 43;
               case 27 -> 37;
               case 28 -> 49;
               case 29 -> 45;
               case 30 -> 11;
               case 31 -> 59;
               case 32 -> 8;
               case 33 -> 27;
               case 34 -> 10;
               case 35 -> 33;
               case 36 -> 40;
               case 37 -> 4;
               case 38 -> 18;
               case 39 -> 32;
               case 40 -> 31;
               case 41 -> 34;
               case 42 -> 63;
               case 43 -> 12;
               case 44 -> 0;
               case 45 -> 30;
               case 46 -> 61;
               case 47 -> 16;
               case 48 -> 21;
               case 49 -> 20;
               case 50 -> 53;
               case 51 -> 15;
               case 52 -> 62;
               case 53 -> 3;
               case 54 -> 48;
               case 55 -> 29;
               case 56 -> 56;
               case 57 -> 6;
               case 58 -> 57;
               case 59 -> 13;
               case 60 -> 51;
               case 61 -> 24;
               case 62 -> 54;
               default -> 60;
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
      m[0] = "*JA34c6PCo.w&S\b~*\u007f VR3/{5T\bʛ";
      m[1] = "\u0007\\ 3U\u001d\u0007\\7oY\u0012\u001d\u00177qY\u0007\u001afe(\t";
      m[2] = "S'H,H7O=JpR#_>\u0001aV+Y;[,[2U{}wI*Y'gcY)}\u0005f";
      m[3] = "[TN\nh\bGNLVr\u001cWM\u0007Gv\u0014QH]\n{\r]\bZ]i\tQK\u0007mR\bPkHJ{\u001aQT";
      m[4] = boolean.class;
      n[4] = "java/lang/Boolean";
      m[5] = "\"sz-pf>ixqjr.j3`nz(oi-k~=m3Ц";
      m[6] = "6(\u001a\u001cAD\u001f\u0011\u0006\u0006C\u0018\u0005\u0005\u0016\u0005\b\t\u0002\u0016\u0010@U\u000f\u0019\u0010\u001c\u0000AD>\u0001\u0001\u001aO\u0004\n_";
      m[7] = "\u0005cMq\u0018f\u0018v\u0015SYk\u0000p";
      m[8] = "AOJb\u0017&]UH>\r2MV\u0003/\t:KSYb\u0004#G\u0013^)\u0011'GSJb&<BR_\u001f\u0000'ZTC+";
      m[9] = int.class;
      n[9] = "java/lang/Integer";
      m[10] = "M\u0010.O%4Q\n,\u0013? A\tg\u000283GL<\u0015>-QL\n\u000e;.P7=\b;2";
      m[11] = "JJ}h\u0006\u0004AEl'g\nJNh}";
      m[12] = "L\u007f\u001c?rx\u001cy_\u0000e\u001d\u0001qZ:kf\u001bj\u000e\u0000}|J*\u0007{gg\u001e\u0010";
      m[13] = "9#tQ,Lh3-THOi X\r0@m\\/\u000f:Idf \r/@\u0004";
      m[14] = "\u0015\u007fDNCfBmF\f(8A~v\rD\u0012Ed_\u001fE-,8\u0006\u001aU=RbM\u001a\u0010W";
      m[15] = "\u001d\tD\u0012R[E\u001f\u0017\u0007hEX\u000e\u001f\f\u0010PX\n\u001f\u001c\u00199\u001f\u000bH\u0014\u000fY_\u0001E\u0014h\u0007D\u0015\u0010\u0017R\bF\u0000\u0019wUU\u0013\u0004\u001e\u0017\u0015_\u001e\u0004y";
      m[16] = "\u0006< \t<\u001c\\w LV\u0003GP*\u00193\u000fwk.\u0013,9Mj!\u0019:b\u0006|/\u001a)\u0004Y~t\u0004V";
      m[17] = "`\u00195;6!0\u001fv\u0004') ( `5)\\K%5+#<\u000b/8+D";
      m[18] = "~S^V\fm$\u0018^\u0013f|)\u001flQ\u0007v-\u0019E`\u0001w#\u00194\u0016\n\"'\u0004TV\u0000/'c";
      m[19] = "}PBRe\u0007'\u001bB\u0017\u000f\u0018</LHe\u0010#+OKh\u0003\u001c\u0011NDb\u0015GZXJa\u0006!\u0005Z\u0011\u007fy";
      m[20] = "\u000f0_aDO\fpC&>ʳ4|]dPNF?\u0019`[1";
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
               var12 = j(823995968887541L, 0L);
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
               var23 = j(823995968887541L, 0L);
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
               var23 = j(823995968887541L, 0L);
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
         if (var8 != 218 && var8 != 'F' && var8 != 236 && var8 != 243) {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'W') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'I') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 218) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'F') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 236) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_95B89F" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
