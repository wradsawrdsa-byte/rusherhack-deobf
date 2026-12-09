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

public final class ListHudElement$1 extends ColorSetting {
   private static final long a = C_D10D50.a(3487426851342997419L, -7564100452936322403L, MethodHandles.lookup().lookupClass()).a(236263155557284L);
   private static final Object[] m = new Object[21];
   private static final String[] n = new String[21];

   @Override
   public Color getValue() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/feature/hud/ListHudElement$1.a J
      // 03: ldc2_w 56510663358299
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 5845574535130016687
      // 0b: lload 1
      // 0c: invokedynamic ú (JJ)[I bsm=org/rusherhack/client/api/feature/hud/ListHudElement$1.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: ldc2_w 5843697718288913594
      // 15: lload 1
      // 16: invokedynamic ú (JJ)Lorg/rusherhack/client/api/system/IHudManager; bsm=org/rusherhack/client/api/feature/hud/ListHudElement$1.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 3
      // 1c: ifnonnull 4e
      // 1f: ldc2_w 5845616963106618200
      // 22: lload 1
      // 23: invokedynamic ø (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/hud/ListHudElement$1.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: ifeq 6b
      // 2b: goto 38
      // 2e: ldc2_w 5843492768537255548
      // 31: lload 1
      // 32: invokedynamic ú (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/feature/hud/ListHudElement$1.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: ldc2_w 5843697718288913594
      // 3b: lload 1
      // 3c: invokedynamic ú (JJ)Lorg/rusherhack/client/api/system/IHudManager; bsm=org/rusherhack/client/api/feature/hud/ListHudElement$1.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: goto 4e
      // 44: ldc2_w 5843492768537255548
      // 47: lload 1
      // 48: invokedynamic ú (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/feature/hud/ListHudElement$1.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: ldc2_w 5843597531939093178
      // 51: lload 1
      // 52: invokedynamic ø (Ljava/lang/Object;JJ)Ljava/awt/Color; bsm=org/rusherhack/client/api/feature/hud/ListHudElement$1.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: aload 0
      // 58: ldc2_w 5843436150551470874
      // 5b: lload 1
      // 5c: invokedynamic ø (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/api/feature/hud/ListHudElement$1.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: ldc2_w 5845479970916068967
      // 64: lload 1
      // 65: invokedynamic ú (Ljava/lang/Object;IJJ)Ljava/awt/Color; bsm=org/rusherhack/client/api/feature/hud/ListHudElement$1.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: areturn
      // 6b: aload 0
      // 6c: invokespecial org/rusherhack/client/api/setting/ColorSetting.getValue ()Ljava/awt/Color;
      // 6f: areturn
   }

   public ListHudElement$1(ListHudElement var1, String var2, Color var3) {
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
      // 00: getstatic org/rusherhack/client/api/feature/hud/ListHudElement$1.a J
      // 03: ldc2_w 63714793510218
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -932617281213576770
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/feature/hud/HudElement.ŗ ()[I
      // 11: astore 3
      // 12: ldc2_w -933944371999492437
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: invokestatic org/rusherhack/client/api/RusherHackAPI.getHudManager ()Lorg/rusherhack/client/api/system/IHudManager;
      // 1b: ldc2_w -932754491105811006
      // 1e: lload 1
      // 1f: pop2
      // 20: pop2
      // 21: invokeinterface org/rusherhack/client/api/system/IHudManager.isThemeColorSynced ()Z 1
      // 26: aload 3
      // 27: ifnonnull 55
      // 2a: ifeq 51
      // 2d: goto 3d
      // 30: ldc2_w -934132838979355539
      // 33: lload 1
      // 34: pop2
      // 35: pop2
      // 36: checkcast net/minecraft/class_151
      // 39: invokestatic org/rusherhack/client/api/feature/hud/ListHudElement$1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3c: athrow
      // 3d: bipush 3
      // 3e: bipush 5
      // 3f: iand
      // 40: dup
      // 41: dup
      // 42: pop2
      // 43: ireturn
      // 44: ldc2_w -934132838979355539
      // 47: lload 1
      // 48: pop2
      // 49: pop2
      // 4a: checkcast net/minecraft/class_151
      // 4d: invokestatic org/rusherhack/client/api/feature/hud/ListHudElement$1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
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
               case 0 -> 38;
               case 1 -> 52;
               case 2 -> 45;
               case 3 -> 43;
               case 4 -> 11;
               case 5 -> 21;
               case 6 -> 39;
               case 7 -> 49;
               case 8 -> 44;
               case 9 -> 47;
               case 10 -> 50;
               case 11 -> 32;
               case 12 -> 25;
               case 13 -> 61;
               case 14 -> 63;
               case 15 -> 13;
               case 16 -> 6;
               case 17 -> 19;
               case 18 -> 34;
               case 19 -> 17;
               case 20 -> 2;
               case 21 -> 26;
               case 22 -> 29;
               case 23 -> 24;
               case 24 -> 28;
               case 25 -> 18;
               case 26 -> 53;
               case 27 -> 62;
               case 28 -> 37;
               case 29 -> 51;
               case 30 -> 4;
               case 31 -> 9;
               case 32 -> 41;
               case 33 -> 27;
               case 34 -> 42;
               case 35 -> 10;
               case 36 -> 35;
               case 37 -> 59;
               case 38 -> 12;
               case 39 -> 54;
               case 40 -> 33;
               case 41 -> 55;
               case 42 -> 36;
               case 43 -> 3;
               case 44 -> 48;
               case 45 -> 16;
               case 46 -> 56;
               case 47 -> 46;
               case 48 -> 1;
               case 49 -> 60;
               case 50 -> 57;
               case 51 -> 23;
               case 52 -> 22;
               case 53 -> 31;
               case 54 -> 7;
               case 55 -> 58;
               case 56 -> 20;
               case 57 -> 14;
               case 58 -> 0;
               case 59 -> 30;
               case 60 -> 5;
               case 61 -> 15;
               case 62 -> 40;
               default -> 8;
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
      m[0] = "p\u000fG :}l\u0015E| i|\u0016\u000em$az\u0013T )xvSr{;`z\u000fho+c^-i";
      m[1] = "!\"\u001d;\u001e*=8\u001fg\u0004>-;Tv\u00006+>\u000e;\r/'~\tl\u001f++=T\\$**\u001d\u001b{\r8+\"";
      m[2] = "\t\r2jJ@\u0015\u001706PT\u0005\u0014{'T\\\u0003\u0011!jYE\u000fQ3!YA\u0013\r0jP@\u0002Q\u001d1\\p\n\u001a8!VA";
      m[3] = "\u0017:";
      m[4] = "H9\u001cH7@T#\u001e\u0014-TD U\u0005)\\B%\u000fH$ENe\u001d\u0003$AR9\u001eH-@Ce7\u000f6Ao>\u001f#)PJ.\u0015\u0012a\u0004";
      m[5] = "Qr9'~%Qr.{r*K9.er?LH|<\"";
      m[6] = boolean.class;
      n[6] = "java/lang/Boolean";
      m[7] = "\u0010G\u001f\u000bX\\\f]\u001dWBH\u001c^VFF@\u001a[\f\u000bKY\u0016\u001b\u000b@^]\u0016[\u001f\u000biF\u0013Z\nvO]\u000b\\\u0016B";
      m[8] = int.class;
      n[8] = "java/lang/Integer";
      m[9] = "\u000e\u0006n\u0012M:\u0013\u001360\f7\u000b\u0015";
      m[10] = "\u001e\u0003[\u001am^\u0002\u0019YFwJ\u0012\u001a\u0012WpY\u0014_I@vG\u0002_\u007f[sD\u0003$H]sX";
      m[11] = "O#\n\u0017qvD,\u001bX\u0010xO'\u001f\u0002";
      m[12] = "H\u007f\u0016W\u0006A\u0010zH@bRs.ZD\u0012\u0002\u0016,[\\\r;HhN][^JiVBb";
      m[13] = "\tqbD hPxc\u0011J8YaG\u001027]\u001d0J6fU&g\u0006r%4";
      m[14] = "\bJcm2Z\u001b^ \u001d4\f\u0016g%q\u001e\b\fN7p!aSM\"m%Y\u0005D=w[";
      m[15] = "I3\u0012+?#\u001f:\r1At\u001d%36*|\u00165\u0001!0P\u0017=\u000f!A%\u00174Q`y&Hd\u0013[";
      m[16] = "\u0011\u0011U\u001c\u0003\u0003CA^Xa\u0013TCC^\u0019\u0006TGCN\u0010o\u0010MH\u001cZW\u0013\u0012\u0018^aQ\u0010V\u0014DZ\u0006\\\u0012W%_\bC\u0013\u001e\u001d\\W\u0013Q%";
      m[17] = "b\u0010-CR\u000f4\u00192Y,V &7^IZ\u0010\u001d3TVl*\u001c<^@7g\u001e0\r\u001dS0\u001ejV,";
      m[18] = "3o\u0019=\\)ef\u0006'\"pqJ\u0007*HxnN\u0004)EkQt\u0005&O}\n9\u0007*\u001c nn\u0007pG\u0011";
      m[19] = "V\u007f\u000fZ\u0010F\u000eo\\Yiŷo(\t\\\u0011E\u0017xQRT(";
      m[20] = "LUS$h\u0011\u0014P\r3\f\u0004\u001aC<7h\u0016\u001a?\\9aRL\u0007_f1\u0010w";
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
               var12 = j(801975897649953L, 0L);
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
               var23 = j(801975897649953L, 0L);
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
               var23 = j(801975897649953L, 0L);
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
         if (var8 != 226 && var8 != 235 && var8 != 236 && var8 != 231) {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 248) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 250) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 226) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 235) {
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
         throw new RuntimeException("org/rusherhack/client/api/feature/hud/ListHudElement$1" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
