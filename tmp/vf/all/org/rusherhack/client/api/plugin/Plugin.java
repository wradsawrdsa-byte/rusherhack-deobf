package org.rusherhack.client.api.plugin;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.logging.ILogger;
import org.rusherhack.local.LocalAccess;

public abstract class Plugin implements IPlugin {
   public final ILogger logger;
   private static int m;
   private static final long a = C_D10D50.a(-4923067058401871882L, -6571745794722380685L, MethodHandles.lookup().lookupClass()).a(97323474725197L);
   private static final Object[] b = new Object[19];
   private static final String[] c = new String[19];

   @Override
   public ILogger getLogger() {
      long var1 = a ^ 122829992254183L;
      long var10001 = -8799599274495974527L;
      return this.logger;
   }

   public Plugin() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/plugin/Plugin.a J
      // 03: ldc2_w 140323943496918
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -2028889927958284835
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/plugin/Plugin.ӡ ()I
      // 11: aload 0
      // 12: dup
      // 13: dup_x1
      // 14: invokespecial java/lang/Object.<init> ()V
      // 17: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 1a: ldc2_w -2029154018753879462
      // 1d: lload 1
      // 1e: pop2
      // 1f: pop2
      // 20: invokevirtual java/lang/Class.getSimpleName ()Ljava/lang/String;
      // 23: ldc2_w -2031081679898177111
      // 26: lload 1
      // 27: pop2
      // 28: pop2
      // 29: checkcast java/lang/String
      // 2c: invokestatic org/rusherhack/client/api/RusherHackAPI.createLogger (Ljava/lang/String;)Lorg/rusherhack/core/logging/ILogger;
      // 2f: putfield org/rusherhack/client/api/plugin/Plugin.logger Lorg/rusherhack/core/logging/ILogger;
      // 32: istore 3
      // 33: iload 3
      // 34: ifeq 6e
      // 37: ldc2_w -2028953101835488393
      // 3a: lload 1
      // 3b: pop2
      // 3c: pop2
      // 3d: invokestatic org/rusherhack/core/setting/Setting.ϓ ()Z
      // 40: ifeq 64
      // 43: goto 53
      // 46: ldc2_w -2029115823281173883
      // 49: lload 1
      // 4a: pop2
      // 4b: pop2
      // 4c: checkcast net/minecraft/class_151
      // 4f: invokestatic org/rusherhack/client/api/plugin/Plugin.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 52: athrow
      // 53: bipush 0
      // 54: goto 65
      // 57: ldc2_w -2029115823281173883
      // 5a: lload 1
      // 5b: pop2
      // 5c: pop2
      // 5d: checkcast net/minecraft/class_151
      // 60: invokestatic org/rusherhack/client/api/plugin/Plugin.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 63: athrow
      // 64: bipush 1
      // 65: ldc2_w -2029019474375468887
      // 68: lload 1
      // 69: pop2
      // 6a: pop2
      // 6b: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 6e: return
   }

   public static void Ӟ(int var0) {
      m = var0;
   }

   public static int ȣ() {
      return m;
   }

   public static int ӡ() {
      int var0 = ȣ();

      try {
         return var0 == 0 ? 3 : 0;
      } catch (class_151 var1) {
         throw a(var1);
      }
   }

   static {
      long var0 = a ^ 114521833518355L;
      a();
      long var10000 = 7643445208693554200L;
      if (ӡ() != 0) {
         long var10001 = 7644097846758266618L;
         Ӟ(13);
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (c[var4] != null) {
         return var4;
      } else {
         Object var5 = b[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 17;
               case 1 -> 32;
               case 2 -> 31;
               case 3 -> 54;
               case 4 -> 40;
               case 5 -> 10;
               case 6 -> 43;
               case 7 -> 24;
               case 8 -> 16;
               case 9 -> 45;
               case 10 -> 39;
               case 11 -> 26;
               case 12 -> 3;
               case 13 -> 22;
               case 14 -> 37;
               case 15 -> 61;
               case 16 -> 36;
               case 17 -> 35;
               case 18 -> 11;
               case 19 -> 57;
               case 20 -> 0;
               case 21 -> 53;
               case 22 -> 1;
               case 23 -> 29;
               case 24 -> 59;
               case 25 -> 42;
               case 26 -> 19;
               case 27 -> 44;
               case 28 -> 23;
               case 29 -> 48;
               case 30 -> 15;
               case 31 -> 8;
               case 32 -> 5;
               case 33 -> 46;
               case 34 -> 50;
               case 35 -> 30;
               case 36 -> 28;
               case 37 -> 12;
               case 38 -> 25;
               case 39 -> 51;
               case 40 -> 41;
               case 41 -> 55;
               case 42 -> 2;
               case 43 -> 38;
               case 44 -> 47;
               case 45 -> 14;
               case 46 -> 49;
               case 47 -> 13;
               case 48 -> 6;
               case 49 -> 20;
               case 50 -> 62;
               case 51 -> 33;
               case 52 -> 18;
               case 53 -> 4;
               case 54 -> 58;
               case 55 -> 60;
               case 56 -> 34;
               case 57 -> 9;
               case 58 -> 27;
               case 59 -> 63;
               case 60 -> 56;
               case 61 -> 52;
               case 62 -> 7;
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

            c[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      b[0] = "Ew\bI,+Ym\n\u00156?InA\u000427Ok\u001bI?.C+\u001f\u000b+9CkA72+Ml\u0001";
      b[1] = "\u0006D8+\u0002o\u001a^:w\u0018{\n]qf\u001fh\f\u00183j\u0017}\u0000X8+9V\u0006Q8`\u0002";
      b[2] = "^w\u0006\u0019\u0012!Ux\u0017V\u007f!Ue\u0003";
      b[3] = "mxC<\rOfwRspWup[:";
      b[4] = "iO\bN\u001b\u0005iO\u001f\u0012\u0017\ns\u0004\u001f\f\u0017\u001ftuMUG";
      b[5] = "\tz4&UO\u0015`6zO[\u0005c}kHH\u0003& mSN\u000ff4&t_\u0012|:f@";
      b[6] = boolean.class;
      c[6] = "java/lang/Boolean";
      b[7] = int.class;
      c[7] = "java/lang/Integer";
      b[8] = "e\u0015t-F:y\u000fvq\\.i\f=`X&o\tg-U?cIAvG'o\u0015[bW$K7Z";
      b[9] = void.class;
      c[9] = "java/lang/Void";
      b[10] = "\b\u0000<\u001b\u0019$\u0003\u000f-Tx*\b\u0004)\u000e";
      b[11] = "vT09\u0013\u0003qZw j\n\"OU<\u000f\u001d+^H4\u000f\bO\t4/\u0012\u0014v\u000b32\u0012e";
      b[12] = "j2m|\\Eoss\u0011K!:6n}\u001a\u0010zv`n\"\u001b|6~)\u0013[<8m\u0011";
      b[13] = "\u0002\u001c\u007f5\r\u0015I\u0011|bcƞ9Dg6\u000e\u0018\u0002\n=5\bz\u0007H}0\u0000\u0014\\\u0000acc";
      b[14] = "0\b\u0017D\u0015\u0012{\u0005\u0014\u0013{Φ\u000bP\u000fG\u0016\u001f0\u001eUD\u0010}";
      b[15] = "H\u0019-\u0018\u0006!MX3uґE\u001e\u001f0\u001fEy^\u001c5Mx";
      b[16] = "\u001d\u0001\u001c_4\u001d\u001d\u0001X[R\u0010Z\u000e\n\u001b??G\f\f\n({\u001aY\u0011\u001f#B\u0018^\f\u001fR\u0003\u001b\u0011RVk\u0012^Yc";
      b[17] = "jf=\u0007;So'#jғ7<` \u0000x\u000b|c%RE\t0g~\t+Rx{-j";
      b[18] = "\nS\u0017b<\u000e\u000f\u0012\t\u000f&\r\u000fD\u0005uB\u0012[YY>{\u0003\u001e\u0011";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4]);
            b[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field b(Class var0, String var1, Class var2) {
      Field var3 = a(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = b(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = c[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               b[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     b[var4] = var13;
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
               var12 = b(713176090621178L, 0L);
            }
         }
      }
   }

   private static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method b(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = a(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = b(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = c[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = b(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = a(var23, var10, var15, var13, var14);
            if (var26 != null) {
               b[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(713176090621178L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = b(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     b[var4] = var19;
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
               var23 = b(713176090621178L, 0L);
            }
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 162 && var8 != 201 && var8 != 227 && var8 != 193) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 234) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'k') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 162) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 201) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 227) {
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

   private static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/plugin/Plugin" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
