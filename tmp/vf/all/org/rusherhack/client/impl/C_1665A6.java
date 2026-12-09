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

public final class C_1665A6 extends ColorSetting {
   private static final long a = C_D10D50.a(-2177728604438758044L, 6527090734188295350L, MethodHandles.lookup().lookupClass()).a(210625379428446L);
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
      // 00: getstatic org/rusherhack/client/impl/C_1665A6.a J
      // 03: ldc2_w 70349377585973
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -932418993415816598
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_7A0C66.ʊ ()[Lorg/rusherhack/core/setting/Setting;
      // 11: astore 3
      // 12: ldc2_w -934202305964669387
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: invokestatic org/rusherhack/client/api/RusherHackAPI.getHudManager ()Lorg/rusherhack/client/api/system/IHudManager;
      // 1b: ldc2_w -932689391592592129
      // 1e: lload 1
      // 1f: pop2
      // 20: pop2
      // 21: invokeinterface org/rusherhack/client/api/system/IHudManager.isThemeColorSynced ()Z 1
      // 26: aload 3
      // 27: ifnonnull 55
      // 2a: ifeq 51
      // 2d: goto 3d
      // 30: ldc2_w -932614188319491287
      // 33: lload 1
      // 34: pop2
      // 35: pop2
      // 36: checkcast net/minecraft/class_151
      // 39: invokestatic org/rusherhack/client/impl/C_1665A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3c: athrow
      // 3d: bipush 2
      // 3e: bipush 3
      // 3f: ixor
      // 40: dup
      // 41: dup
      // 42: pop2
      // 43: ireturn
      // 44: ldc2_w -932614188319491287
      // 47: lload 1
      // 48: pop2
      // 49: pop2
      // 4a: checkcast net/minecraft/class_151
      // 4d: invokestatic org/rusherhack/client/impl/C_1665A6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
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
      // 00: getstatic org/rusherhack/client/impl/C_1665A6.a J
      // 03: ldc2_w 58741563646244
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 5845227332754659451
      // 0b: lload 1
      // 0c: invokedynamic Å (JJ)[Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/impl/C_1665A6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: ldc2_w 5843422047249736740
      // 15: lload 1
      // 16: invokedynamic Å (JJ)Lorg/rusherhack/client/api/system/IHudManager; bsm=org/rusherhack/client/impl/C_1665A6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 3
      // 1c: ifnonnull 4e
      // 1f: ldc2_w 5845393012266412764
      // 22: lload 1
      // 23: invokedynamic h (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_1665A6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: ifeq 6b
      // 2b: goto 38
      // 2e: ldc2_w 5845596183386102072
      // 31: lload 1
      // 32: invokedynamic Å (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_1665A6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: ldc2_w 5843422047249736740
      // 3b: lload 1
      // 3c: invokedynamic Å (JJ)Lorg/rusherhack/client/api/system/IHudManager; bsm=org/rusherhack/client/impl/C_1665A6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: goto 4e
      // 44: ldc2_w 5845596183386102072
      // 47: lload 1
      // 48: invokedynamic Å (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_1665A6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: ldc2_w 5843694670636106919
      // 51: lload 1
      // 52: invokedynamic h (Ljava/lang/Object;JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_1665A6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: aload 0
      // 58: ldc2_w 5843500030916893736
      // 5b: lload 1
      // 5c: invokedynamic h (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_1665A6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: ldc2_w 5843612461267602074
      // 64: lload 1
      // 65: invokedynamic Å (Ljava/lang/Object;IJJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_1665A6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: areturn
      // 6b: aload 0
      // 6c: invokespecial org/rusherhack/client/api/setting/ColorSetting.getValue ()Ljava/awt/Color;
      // 6f: areturn
   }

   public C_1665A6(C_E8093B var1, String var2, Color var3) {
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
               case 0 -> 61;
               case 1 -> 40;
               case 2 -> 6;
               case 3 -> 53;
               case 4 -> 12;
               case 5 -> 35;
               case 6 -> 20;
               case 7 -> 49;
               case 8 -> 41;
               case 9 -> 43;
               case 10 -> 34;
               case 11 -> 50;
               case 12 -> 8;
               case 13 -> 55;
               case 14 -> 52;
               case 15 -> 21;
               case 16 -> 39;
               case 17 -> 30;
               case 18 -> 10;
               case 19 -> 63;
               case 20 -> 24;
               case 21 -> 7;
               case 22 -> 60;
               case 23 -> 1;
               case 24 -> 45;
               case 25 -> 37;
               case 26 -> 33;
               case 27 -> 38;
               case 28 -> 58;
               case 29 -> 11;
               case 30 -> 18;
               case 31 -> 15;
               case 32 -> 29;
               case 33 -> 51;
               case 34 -> 26;
               case 35 -> 25;
               case 36 -> 5;
               case 37 -> 4;
               case 38 -> 28;
               case 39 -> 54;
               case 40 -> 48;
               case 41 -> 9;
               case 42 -> 14;
               case 43 -> 31;
               case 44 -> 3;
               case 45 -> 57;
               case 46 -> 0;
               case 47 -> 23;
               case 48 -> 42;
               case 49 -> 13;
               case 50 -> 56;
               case 51 -> 17;
               case 52 -> 2;
               case 53 -> 19;
               case 54 -> 22;
               case 55 -> 16;
               case 56 -> 27;
               case 57 -> 47;
               case 58 -> 32;
               case 59 -> 44;
               case 60 -> 62;
               case 61 -> 36;
               case 62 -> 59;
               default -> 46;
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
      m[0] = "Y$\u0010}g\u0012E>\u0012!}\u0006U=Y0y\u000eS8\u0003}|\nF:Y҇";
      m[1] = "b-\u0014[{N\u007f8Ly:Cg>";
      m[2] = ")\u000fh6\u0012@5\u0015jj\bT%\u0016!{\f\\#\u0013{6\u0001E/S]m\u0013]#\u000fGy\u0003^\u0007-F";
      m[3] = "\u0010M\u000b:\nd\fW\tf\u0010p\u001cTBw\u0014x\u001aQ\u0018:\u0019a\u0016\u0011\u001fm\u000be\u001aRB]0d\u001br\rz\u0019v\u001aM";
      m[4] = boolean.class;
      n[4] = "java/lang/Boolean";
      m[5] = "~\u0011G\f\f ~\u0011PP\u0000/dZPN\u0000:c+\u0002\u0017P";
      m[6] = "\u001cfD\u0010\u000bf\u0000|FL\u0011r\u0010\u007f\r]\u0015z\u0016zW\u0010\u0010~\u0003x\rЛ";
      m[7] = "\u0003BR\u0002+\u000b*{N\u0018)W0o^\u001bbF7|X^?@,zT\u001e+\u000b\u000bkI\u0004%K?5";
      m[8] = ")5\u001e\u001aE\u00055/\u001cF_\u0011%,WW[\u0019#)\r\u001aV\u0000/i\nQC\u0004/)\u001e\u001at\u001f*(\u000bgR\u00042.\u0017S";
      m[9] = int.class;
      n[9] = "java/lang/Integer";
      m[10] = "@mOb}!\\wM>g5Lt\u0006/`&J1]8f8\\1k#c;]J\\%c'";
      m[11] = "\u0004N\\Wn\f\u000fAM\u0018\u000f\u0002\u0004JIB";
      m[12] = "k\u0012\u001e\u0014\u0007J7\b\u0015\u0006m\u0019;\u001f&\f\u0015\u0016?cQ\u0001\u0003\u000b)\b\u0012\r\t\u0019V";
      m[13] = "&=zh&Baf. DFr&Tl(lv<}~)S\u001f`*t#M|\"x\u007f8)";
      m[14] = ".\u001c.(xNlN%3\u001cBy^\u0010\"wJrN\"5mfsF,5\u001c\u0014*D50-\\%@3O";
      m[15] = "\u001c\u0019?b/\u0017D\u00184h\u001f\u0015Y\u001e;yg\u0000Y\u001a;ini\u001aI;|`XRF?z\u001fWJ\u0019 }t\u0014F\u00132\u0002&WE\t\"3nXA\u000f]";
      m[16] = "8-_Gx!z\u007fT\\\u001c#yOZMy/It^Gf\u0019suQMpB9\u007fG\\u dqQ]\u001c";
      m[17] = ":5d:5Bxgo!Q@{De:;Hd@f96[[zg6<M\u00000m -Hbmc6,!";
      m[18] = "D~}\u000er\u0003J?yt#\u0004Q\u0011v\u00101\u0004-v!\u00122\u0016\u001c>.\u00164i";
      m[19] = "rCFCT\u0017|\u0002B9\u0003}'KN@\u0000\raI\u0015FjA\"\u0018]S\u001a\u0007 C[9";
      m[20] = "\n\u00126b\bBQ\fdwhʤ6W)}\u0001\\NS4-\u0015&";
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
               var12 = j(823352660375052L, 0L);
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
               var23 = j(823352660375052L, 0L);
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
               var23 = j(823352660375052L, 0L);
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
         if (var8 != 'd' && var8 != 193 && var8 != 'b' && var8 != 254) {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'h') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 197) {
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
            } else if (var8 == 193) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'b') {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_1665A6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
