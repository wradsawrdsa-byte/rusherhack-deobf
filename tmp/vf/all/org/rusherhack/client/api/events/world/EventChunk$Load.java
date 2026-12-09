package org.rusherhack.client.api.events.world;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import net.minecraft.class_1923;
import net.minecraft.class_2818;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.local.LocalAccess;

public final class EventChunk$Load extends EventChunk {
   private final class_2818 r;
   private static final long b = C_D10D50.a(-6317032259793142258L, 6612517313157612988L, MethodHandles.lookup().lookupClass()).a(254664578513172L);
   private static final Object[] g = new Object[16];
   private static final String[] i = new String[16];

   @Override
   public Stage getStage() {
      return super.getStage();
   }

   public class_2818 getChunk() {
      long var1 = b ^ 16949612661829L;
      long var10001 = 9059478396221311781L;
      return this.r;
   }

   public EventChunk$Load(class_1923 param1, class_2818 param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/events/world/EventChunk$Load.b J
      // 03: ldc2_w 79177452985844
      // 06: lxor
      // 07: lstore 3
      // 08: aload 0
      // 09: aload 2
      // 0a: astore 0
      // 0b: astore 2
      // 0c: ldc2_w -6050236511314113085
      // 0f: lload 3
      // 10: pop2
      // 11: pop2
      // 12: invokestatic org/rusherhack/client/api/events/world/EventEntity.Ж ()[I
      // 15: aload 0
      // 16: aload 2
      // 17: dup_x1
      // 18: aload 1
      // 19: invokespecial org/rusherhack/client/api/events/world/EventChunk.<init> (Lnet/minecraft/class_1923;)V
      // 1c: putfield org/rusherhack/client/api/events/world/EventChunk$Load.r Lnet/minecraft/class_2818;
      // 1f: astore 5
      // 21: aload 5
      // 23: ifnonnull 5d
      // 26: ldc2_w -6050436578070762495
      // 29: lload 3
      // 2a: pop2
      // 2b: pop2
      // 2c: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // 2f: ifeq 53
      // 32: goto 42
      // 35: ldc2_w -6050045377756508273
      // 38: lload 3
      // 39: pop2
      // 3a: pop2
      // 3b: checkcast net/minecraft/class_151
      // 3e: invokestatic org/rusherhack/client/api/events/world/EventChunk$Load.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 41: athrow
      // 42: bipush 0
      // 43: goto 54
      // 46: ldc2_w -6050045377756508273
      // 49: lload 3
      // 4a: pop2
      // 4b: pop2
      // 4c: checkcast net/minecraft/class_151
      // 4f: invokestatic org/rusherhack/client/api/events/world/EventChunk$Load.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 52: athrow
      // 53: bipush 1
      // 54: ldc2_w -6050220635921717875
      // 57: lload 3
      // 58: pop2
      // 59: pop2
      // 5a: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 5d: return
   }

   @Override
   public Stage getPreferredStage() {
      long var1 = b ^ 54989169650483L;
      long var10000 = 6543380599989345099L;
      return Stage.POST;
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
      if (i[var4] != null) {
         return var4;
      } else {
         Object var5 = g[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 32;
               case 1 -> 39;
               case 2 -> 46;
               case 3 -> 60;
               case 4 -> 21;
               case 5 -> 22;
               case 6 -> 40;
               case 7 -> 14;
               case 8 -> 31;
               case 9 -> 29;
               case 10 -> 1;
               case 11 -> 3;
               case 12 -> 26;
               case 13 -> 8;
               case 14 -> 52;
               case 15 -> 38;
               case 16 -> 51;
               case 17 -> 45;
               case 18 -> 59;
               case 19 -> 53;
               case 20 -> 58;
               case 21 -> 18;
               case 22 -> 19;
               case 23 -> 63;
               case 24 -> 50;
               case 25 -> 9;
               case 26 -> 62;
               case 27 -> 23;
               case 28 -> 41;
               case 29 -> 34;
               case 30 -> 20;
               case 31 -> 7;
               case 32 -> 36;
               case 33 -> 5;
               case 34 -> 16;
               case 35 -> 6;
               case 36 -> 30;
               case 37 -> 15;
               case 38 -> 13;
               case 39 -> 12;
               case 40 -> 28;
               case 41 -> 17;
               case 42 -> 61;
               case 43 -> 42;
               case 44 -> 54;
               case 45 -> 56;
               case 46 -> 24;
               case 47 -> 0;
               case 48 -> 2;
               case 49 -> 11;
               case 50 -> 10;
               case 51 -> 44;
               case 52 -> 27;
               case 53 -> 57;
               case 54 -> 37;
               case 55 -> 4;
               case 56 -> 25;
               case 57 -> 33;
               case 58 -> 55;
               case 59 -> 49;
               case 60 -> 47;
               case 61 -> 48;
               case 62 -> 35;
               default -> 43;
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

            i[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      g[0] = "M\u0002}\b\u001dnQ\u0018\u007fT\u0007zA\u001b4E\u0000iG^\u007fP\nuV^iR\u000e|G^IR\u000e|G";
      g[1] = "\\\u0013\u0002Dl\t@\t\u0000\u0018v\u001dP\nK\tq\u000eVO\u0016\u000fj\bZ\u000f\u0002DM\u0019G\u0015\f\u0004y";
      g[2] = boolean.class;
      i[2] = "java/lang/Boolean";
      g[3] = "r\u0013qwW|n\ts+Mh~\n8:I`x\u000fbwDytOs/@gi\u00128.J{q\u00058\u001cSls\u0015U1PgvEZ6Dm";
      g[4] = "\"\rr@%0\"\re\u001c)?8Fe\u0002)*?77[y";
      g[5] = "N@,93xRZ.e)lBYet-dD\\?9 }H\u001c.a$cUAe`.\u007fMVeR7hOF\u000ey5dUK";
      g[6] = "G<";
      g[7] = void.class;
      i[7] = "java/lang/Void";
      g[8] = "|\u0011Pitn|\u0011G5xafZG+xta+\u0016\u007f(?";
      g[9] = "v\u0002\u0012A}\u0004}\r\u0003\u000e\u001c\nv\u0006\u0007T";
      g[10] = "_BB1+\u0010\u0016Q\u0014nTծf\u0017\u001405P\u001b@\u0012,4o";
      g[11] = "b\u007f\u001c\u0007:\b2f\u000f\u001cB\tX9M\u001as\u001f;aK\u001c.";
      g[12] = ",jz\u0006n$~ey\u0011\u0007Ѓ\u00175hJ`ei5;F|\u001d";
      g[13] = "\u0017\nb\u0002/;^\u00194]PƠ._4\u00031{S\b2\u001f0D\u0013_`\u001c).QZ`\u001fP";
      g[14] = "}qK\u001aekh\u007fOaSIA\u001c+\u0006:na.N\u00134j";
      g[15] = "Q/~Nf'\u00016mU\u001e5klzO%7\u000b=}Gt\\P=i\ru<\u0001:a\\\u001e";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4]);
            g[var4] = var5;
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               g[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
                  if (var13 != null) {
                     g[var4] = var13;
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
               var12 = j(674201646820977L, 0L);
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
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
               g[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j(674201646820977L, 0L);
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
                     g[var4] = var19;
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
               var23 = j(674201646820977L, 0L);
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
         if (var8 != 164 && var8 != 196 && var8 != 241 && var8 != 225) {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'd') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 235) {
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
            } else if (var8 == 196) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 241) {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/events/world/EventChunk$Load" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
