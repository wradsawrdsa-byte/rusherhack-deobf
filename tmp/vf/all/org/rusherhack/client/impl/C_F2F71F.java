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

public final class C_F2F71F extends ColorSetting {
   private static final long a = C_D10D50.a(4695078811143809236L, 4703873515106127776L, MethodHandles.lookup().lookupClass()).a(130670961252976L);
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
      // 00: getstatic org/rusherhack/client/impl/C_F2F71F.a J
      // 03: ldc2_w 43620577382068
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -934093314999335772
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_3677EA.Ϸ ()[Ljava/lang/String;
      // 11: astore 3
      // 12: ldc2_w -933940772307547567
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: invokestatic org/rusherhack/client/api/RusherHackAPI.getHudManager ()Lorg/rusherhack/client/api/system/IHudManager;
      // 1b: ldc2_w -932701926476158539
      // 1e: lload 1
      // 1f: pop2
      // 20: pop2
      // 21: invokeinterface org/rusherhack/client/api/system/IHudManager.isThemeColorSynced ()Z 1
      // 26: aload 3
      // 27: ifnonnull 55
      // 2a: ifeq 51
      // 2d: goto 3d
      // 30: ldc2_w -932772557399000022
      // 33: lload 1
      // 34: pop2
      // 35: pop2
      // 36: checkcast net/minecraft/class_151
      // 39: invokestatic org/rusherhack/client/impl/C_F2F71F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3c: athrow
      // 3d: bipush 5
      // 3e: bipush 2
      // 3f: ishr
      // 40: dup
      // 41: dup
      // 42: pop2
      // 43: ireturn
      // 44: ldc2_w -932772557399000022
      // 47: lload 1
      // 48: pop2
      // 49: pop2
      // 4a: checkcast net/minecraft/class_151
      // 4d: invokestatic org/rusherhack/client/impl/C_F2F71F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 50: athrow
      // 51: aload 0
      // 52: invokespecial org/rusherhack/client/api/setting/ColorSetting.isThemeSync ()Z
      // 55: ireturn
   }

   public C_F2F71F(C_3677EA var1, String var2, Color var3) {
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
      // 00: getstatic org/rusherhack/client/impl/C_F2F71F.a J
      // 03: ldc2_w 49734087912613
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 5843532132374570677
      // 0b: lload 1
      // 0c: invokedynamic e (JJ)[Ljava/lang/String; bsm=org/rusherhack/client/impl/C_F2F71F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: ldc2_w 5843688004710524992
      // 15: lload 1
      // 16: invokedynamic e (JJ)Lorg/rusherhack/client/api/system/IHudManager; bsm=org/rusherhack/client/impl/C_F2F71F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 3
      // 1c: ifnonnull 4e
      // 1f: ldc2_w 5845578434864875344
      // 22: lload 1
      // 23: invokedynamic Ý (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_F2F71F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: ifeq 6b
      // 2b: goto 38
      // 2e: ldc2_w 5845437960234622523
      // 31: lload 1
      // 32: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_F2F71F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: ldc2_w 5843688004710524992
      // 3b: lload 1
      // 3c: invokedynamic e (JJ)Lorg/rusherhack/client/api/system/IHudManager; bsm=org/rusherhack/client/impl/C_F2F71F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: goto 4e
      // 44: ldc2_w 5845437960234622523
      // 47: lload 1
      // 48: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_F2F71F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: ldc2_w 5845620440823424630
      // 51: lload 1
      // 52: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_F2F71F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: aload 0
      // 58: ldc2_w 5843421660734664966
      // 5b: lload 1
      // 5c: invokedynamic Ý (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_F2F71F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: ldc2_w 5843627735872979473
      // 64: lload 1
      // 65: invokedynamic e (Ljava/lang/Object;IJJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_F2F71F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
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
               case 0 -> 19;
               case 1 -> 34;
               case 2 -> 24;
               case 3 -> 12;
               case 4 -> 59;
               case 5 -> 61;
               case 6 -> 2;
               case 7 -> 44;
               case 8 -> 26;
               case 9 -> 56;
               case 10 -> 41;
               case 11 -> 58;
               case 12 -> 47;
               case 13 -> 37;
               case 14 -> 0;
               case 15 -> 6;
               case 16 -> 9;
               case 17 -> 38;
               case 18 -> 39;
               case 19 -> 1;
               case 20 -> 31;
               case 21 -> 63;
               case 22 -> 18;
               case 23 -> 32;
               case 24 -> 42;
               case 25 -> 50;
               case 26 -> 4;
               case 27 -> 52;
               case 28 -> 30;
               case 29 -> 17;
               case 30 -> 29;
               case 31 -> 22;
               case 32 -> 3;
               case 33 -> 57;
               case 34 -> 7;
               case 35 -> 8;
               case 36 -> 51;
               case 37 -> 55;
               case 38 -> 21;
               case 39 -> 25;
               case 40 -> 16;
               case 41 -> 36;
               case 42 -> 33;
               case 43 -> 35;
               case 44 -> 15;
               case 45 -> 10;
               case 46 -> 53;
               case 47 -> 46;
               case 48 -> 20;
               case 49 -> 45;
               case 50 -> 5;
               case 51 -> 23;
               case 52 -> 54;
               case 53 -> 60;
               case 54 -> 43;
               case 55 -> 27;
               case 56 -> 48;
               case 57 -> 28;
               case 58 -> 40;
               case 59 -> 13;
               case 60 -> 11;
               case 61 -> 14;
               case 62 -> 49;
               default -> 62;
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
      m[0] = "\u001e&YQ0 \u0002<[\r*4\u0012?\u0010\u001c.<\u0014:JQ#%\u0018zl\n1=\u0014&v\u001e!>0\u0004w";
      m[1] = "\nw\u0016uK\n\u0016m\u0014)Q\u001e\u0006n_8U\u0016\u0000k\u0005uX\u000f\f+\u0002\"J\u000b\u0000h_\u0012q\n\u0001H\u00105X\u0018\u0000w";
      m[2] = "[i\u0004wOqGs\u0006+UeWpM:QmQu\u0017wTiDwM˨";
      m[3] = "\u001er\u000fbp{\u001er\u0018>|t\u00049\u0018 |a\u0003HJy,";
      m[4] = "B\u007f\u0012~\u0015g^e\u0010\"\u000fsNf[3\u000b{Hc\u0001~\u000e\u007f]a[Ҏ";
      m[5] = "o7R\u00057b\u001a\u0017Y\n&-g\u000fJ\r/d\u000f";
      m[6] = boolean.class;
      n[6] = "java/lang/Boolean";
      m[7] = "#9\u0002?\n\u0002?#\u0000c\u0010\u0016/ Kr\u0014\u001e)%\u0011?\u0019\u0007%e\u0016t\f\u0003%%\u0002?;\u0018 $\u0017B\u001d\u00038\"\u000bv";
      m[8] = int.class;
      n[8] = "java/lang/Integer";
      m[9] = "\u0012\u0010\u0013@y@\u000f\u0005Kb8M\u0017\u0003";
      m[10] = "\u0017e\u0015\u00125y\u000b\u007f\u0017N/m\u001b|\\_(~\u001d9\u0007H.`\u000b91S+c\nB\u0006U+\u007f";
      m[11] = "Q\n K\u0011MZ\u00051\u0004pCQ\u000e5^";
      m[12] = "=\u0006I7/{f\u0000\u0017n]ϣ\u0007A\u0011lcsh\u0018Eq\"\u001c";
      m[13] = "'\\lG.\u0010&Ss\u0014\u0012\u0010w\u001e^\u001dj\u001fsb*\u001c~\u0016q\\q\u0016n\u001e\u001a";
      m[14] = "T\u000f`0\u0011&\t[2Z\u000f4\u0013\u007f~6%0\tVl7\u001aYV\u000421\u00190T]>6`";
      m[15] = "Qw\u001bN\u0004nQp\u001cX}-\u0014t\u0001\\\u00058\u0014p\u0001L\fQPr\u0016B\u00032^$\u001a@}l\u000bq\u000eLC7\u0001a\u0006'C>\u001fx\u0019DMh\u0013zg";
      m[16] = "\u0011\u0000TY\nd\u0013YX^slSg\u0005_\u0016`c\\\u0001U\tVY]\u000e_\u001f\r\u0014G\u0003R\u000e7I\u0004\u001c\rs";
      m[17] = "?\u0004vf\\\b|\u001b}nb\r\u0006[n\"Y\u0019c\r4n\u0013d<\u000b:'\u001f\u0001jQvmb";
      m[18] = "}@\u001a\u0000FW\u007f\u0019\u0016\u0007?Q)\u0007s\u0011^[-\u0001Z XZ#\u0001+UPO!\u0005H[\u0006C#{";
      m[19] = "\fR.\u001fn_\u000e\u000b\"\u0018\u0017WN&{\u0013}_Q\"x\u0010pLn\u0018y\u001fzZ5Uc\u0012wK\u000f\b \r(6";
      m[20] = "/K|\n\n\u0002lTw\u00024\u0001{RP\u0019P\u0013{.0\u001fE\u000bhM>II\t\u0016";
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
               var12 = j(824941019522606L, 0L);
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
               var23 = j(824941019522606L, 0L);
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
               var23 = j(824941019522606L, 0L);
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
         if (var8 != 'a' && var8 != 238 && var8 != 208 && var8 != 'y') {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 221) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'e') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'a') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 238) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 208) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_F2F71F" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
