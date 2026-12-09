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

public final class TextHudElement$2 extends ColorSetting {
   private static final long a = C_D10D50.a(7476287198529417933L, -4067234857325650824L, MethodHandles.lookup().lookupClass()).a(1451617284681L);
   private static final Object[] m = new Object[21];
   private static final String[] n = new String[21];

   public TextHudElement$2(TextHudElement var1, String var2, Color var3) {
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
      // 00: getstatic org/rusherhack/client/api/feature/hud/TextHudElement$2.a J
      // 03: ldc2_w 23918477183874
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 5845572653380406610
      // 0b: lload 1
      // 0c: invokedynamic ñ (JJ)[I bsm=org/rusherhack/client/api/feature/hud/TextHudElement$2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: ldc2_w 5843680352169624284
      // 15: lload 1
      // 16: invokedynamic ñ (JJ)Lorg/rusherhack/client/api/system/IHudManager; bsm=org/rusherhack/client/api/feature/hud/TextHudElement$2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 3
      // 1c: ifnonnull 4e
      // 1f: ldc2_w 5845648890406951061
      // 22: lload 1
      // 23: invokedynamic Ä (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/hud/TextHudElement$2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: ifeq 6b
      // 2b: goto 38
      // 2e: ldc2_w 5845212116245665431
      // 31: lload 1
      // 32: invokedynamic ñ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/feature/hud/TextHudElement$2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: ldc2_w 5843680352169624284
      // 3b: lload 1
      // 3c: invokedynamic ñ (JJ)Lorg/rusherhack/client/api/system/IHudManager; bsm=org/rusherhack/client/api/feature/hud/TextHudElement$2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: goto 4e
      // 44: ldc2_w 5845212116245665431
      // 47: lload 1
      // 48: invokedynamic ñ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/feature/hud/TextHudElement$2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: ldc2_w 5843598890220996870
      // 51: lload 1
      // 52: invokedynamic Ä (Ljava/lang/Object;JJ)Ljava/awt/Color; bsm=org/rusherhack/client/api/feature/hud/TextHudElement$2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: aload 0
      // 58: ldc2_w 5843422001026898761
      // 5b: lload 1
      // 5c: invokedynamic Ä (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/api/feature/hud/TextHudElement$2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: ldc2_w 5845530183389330103
      // 64: lload 1
      // 65: invokedynamic ñ (Ljava/lang/Object;IJJ)Ljava/awt/Color; bsm=org/rusherhack/client/api/feature/hud/TextHudElement$2.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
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
      // 00: getstatic org/rusherhack/client/api/feature/hud/TextHudElement$2.a J
      // 03: ldc2_w 34460132682131
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -932614778841747645
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/feature/hud/HudElement.ŗ ()[I
      // 11: astore 3
      // 12: ldc2_w -933961709094068019
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: invokestatic org/rusherhack/client/api/RusherHackAPI.getHudManager ()Lorg/rusherhack/client/api/system/IHudManager;
      // 1b: ldc2_w -932803945664186617
      // 1e: lload 1
      // 1f: pop2
      // 20: pop2
      // 21: invokeinterface org/rusherhack/client/api/system/IHudManager.isThemeColorSynced ()Z 1
      // 26: aload 3
      // 27: ifnonnull 55
      // 2a: ifeq 51
      // 2d: goto 3d
      // 30: ldc2_w -932429956883909498
      // 33: lload 1
      // 34: pop2
      // 35: pop2
      // 36: checkcast net/minecraft/class_151
      // 39: invokestatic org/rusherhack/client/api/feature/hud/TextHudElement$2.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3c: athrow
      // 3d: bipush 4
      // 3e: bipush 5
      // 3f: ixor
      // 40: dup
      // 41: dup
      // 42: pop2
      // 43: ireturn
      // 44: ldc2_w -932429956883909498
      // 47: lload 1
      // 48: pop2
      // 49: pop2
      // 4a: checkcast net/minecraft/class_151
      // 4d: invokestatic org/rusherhack/client/api/feature/hud/TextHudElement$2.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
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
               case 0 -> 45;
               case 1 -> 22;
               case 2 -> 13;
               case 3 -> 48;
               case 4 -> 8;
               case 5 -> 43;
               case 6 -> 33;
               case 7 -> 38;
               case 8 -> 36;
               case 9 -> 32;
               case 10 -> 55;
               case 11 -> 59;
               case 12 -> 10;
               case 13 -> 58;
               case 14 -> 50;
               case 15 -> 3;
               case 16 -> 20;
               case 17 -> 25;
               case 18 -> 61;
               case 19 -> 6;
               case 20 -> 24;
               case 21 -> 26;
               case 22 -> 16;
               case 23 -> 56;
               case 24 -> 11;
               case 25 -> 44;
               case 26 -> 0;
               case 27 -> 1;
               case 28 -> 15;
               case 29 -> 5;
               case 30 -> 23;
               case 31 -> 60;
               case 32 -> 27;
               case 33 -> 39;
               case 34 -> 9;
               case 35 -> 28;
               case 36 -> 46;
               case 37 -> 51;
               case 38 -> 49;
               case 39 -> 2;
               case 40 -> 17;
               case 41 -> 4;
               case 42 -> 40;
               case 43 -> 52;
               case 44 -> 34;
               case 45 -> 35;
               case 46 -> 42;
               case 47 -> 7;
               case 48 -> 63;
               case 49 -> 54;
               case 50 -> 12;
               case 51 -> 47;
               case 52 -> 14;
               case 53 -> 29;
               case 54 -> 21;
               case 55 -> 57;
               case 56 -> 31;
               case 57 -> 41;
               case 58 -> 30;
               case 59 -> 18;
               case 60 -> 37;
               case 61 -> 53;
               case 62 -> 62;
               default -> 19;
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
      m[0] = "\u0005&`m]7\u0019<b1G#\t?) C+\u000f:smN2\u0003za&N6\u001f&bmG7\u000ezS&W6\"!c\u0006C'\u00071i7\u000bp";
      m[1] = "\u0019<U(\nJ\u0004)\r\nKG\u001c/";
      m[2] = "0\u000bGG$r,\u0011E\u001b>f<\u0012\u000e\n:n:\u0017TG7w6Wr\u001c%o:\u000bh\b5l\u001e)i";
      m[3] = "x\u0019{:5\u0006d\u0003yf/\u0012t\u00002w+\u001ar\u0005h:&\u0003~Eom4\u0007r\u00062]\u000f\u0006s&}z&\u0014r\u0019";
      m[4] = "]wrDRTAmp\u0018H@Qn;\tLHWkaDAQ[+s\u000fAUGwpDHTV+]\u001fDd^`x\u000fNU";
      m[5] = "\u001d$";
      m[6] = boolean.class;
      n[6] = "java/lang/Boolean";
      m[7] = "\r\u0015DTZ\u0013\r\u0015S\bV\u001c\u0017^S\u0016V\t\u0010/\u0001O\u0006";
      m[8] = "\u0000\u0000YN1_\u001c\u001a[\u0012+K\f\u0019\u0010\u0003/C\n\u001cJN\"Z\u0006\\M\u00057^\u0006\u001cYN\u0000E\u0003\u001dL3&^\u001b\u001bP\u0007";
      m[9] = int.class;
      n[9] = "java/lang/Integer";
      m[10] = "Le$/\"|P\u007f&s8h@|mb?{F96u9eP9\u0000n<fQB7h<z";
      m[11] = "P]JIt\f[R[\u0006\u0015\u0002PY_\\";
      m[12] = "\u0007+\u0005cqV\u0005g\u0003Xx@\u0016H\u0013<j@j/E?o\u0016\u0014,\bgz-";
      m[13] = ",kv\u0015\u0016I)cb\ts^|gE\u0010\u000bQx\u001b2\u000fM[{kkL\u0013\n\u0011";
      m[14] = "Zi\re\u000fq\u001bi\u0017`wx\u000eq2|\u001bR\nk\u001bn\u001amc7I\u007f\rr[i\u001f>\u0012\u0017";
      m[15] = "\u0007A6ijDY\u0017wv\u000f\u0013P\u0006\u0013~d\u001b[\u0016!i~7Z\u001e/i\u000fE\u0002\u001d0(qFOE%\u0013";
      m[16] = "+ctxC\u000figs)-\u000en4{jU\u001bn0{z\\r-bzi\u0016\f./\"|-Locw{]\u0015,=&\u0011\u0014Ms%&o\u0017\u0000+0\u001d";
      m[17] = "\u001f\u000f[*o7AY\u001a5\nn^hE=obnSA7pTTRN=f\u000f\u0019TZook\u0018L\u00152\n";
      m[18] = ")Jj|2jw\u001c+cW3h>pa=;w:sb0(H\u0000rm:>\u0013Mtyh7wLl65R";
      m[19] = " W^\bvZ$YF^\u0011Ž\u001bR@Lr\u001d`\fS\\z\"";
      m[20] = "sW\u0019&\u0000\u0018q\u001b\u001f\u001d\u000fc#\u0003Y|\u0003\\w\u001bXbf^wU\u0007xY\noT\u0019\u001d";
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
               var12 = j(821084657138814L, 0L);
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
               var23 = j(821084657138814L, 0L);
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
               var23 = j(821084657138814L, 0L);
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
         if (var8 != 'F' && var8 != 204 && var8 != 't' && var8 != 219) {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 196) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 241) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'F') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 204) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 't') {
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
         throw new RuntimeException("org/rusherhack/client/api/feature/hud/TextHudElement$2" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
