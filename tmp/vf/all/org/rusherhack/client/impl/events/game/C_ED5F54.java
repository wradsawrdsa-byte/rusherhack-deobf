package org.rusherhack.client.impl.events.game;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class C_ED5F54 extends EventCancellable {
   @Nullable
   private final class_2350 ǎ;
   private final class_2338 Ƙ;
   private static Setting[] ǫ;
   private static final long a = C_D10D50.a(3383259442277315048L, 2279121144146672401L, MethodHandles.lookup().lookupClass()).a(100973913964165L);
   private static final Object[] i = new Object[11];
   private static final String[] k = new String[11];

   public class_2350 Ȕ() {
      long var1 = a ^ 36458176663412L;
      long var10001 = -9115076027098753752L;
      return this.ǎ;
   }

   public class_2338 ͳ() {
      long var1 = a ^ 33770413493549L;
      long var10001 = -4333933358154308863L;
      return this.Ƙ;
   }

   public C_ED5F54(class_2338 var1, class_2350 var2) {
      this.Ƙ = var1;
      this.ǎ = var2;
   }

   public static void ɢ(Setting[] var0) {
      ǫ = var0;
   }

   public static Setting[] j() {
      return ǫ;
   }

   static {
      long var0 = a ^ 15853029677637L;
      c();
      long var10000 = 1491003061689415623L;
      if (j() != null) {
         c<"â">(new Setting[1], 1491074490455864437L, var0);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      } else {
         Object var5 = i[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 12;
               case 1 -> 1;
               case 2 -> 40;
               case 3 -> 22;
               case 4 -> 8;
               case 5 -> 44;
               case 6 -> 49;
               case 7 -> 18;
               case 8 -> 48;
               case 9 -> 3;
               case 10 -> 27;
               case 11 -> 46;
               case 12 -> 33;
               case 13 -> 57;
               case 14 -> 29;
               case 15 -> 15;
               case 16 -> 19;
               case 17 -> 6;
               case 18 -> 37;
               case 19 -> 5;
               case 20 -> 31;
               case 21 -> 38;
               case 22 -> 10;
               case 23 -> 13;
               case 24 -> 30;
               case 25 -> 63;
               case 26 -> 53;
               case 27 -> 56;
               case 28 -> 28;
               case 29 -> 0;
               case 30 -> 59;
               case 31 -> 7;
               case 32 -> 42;
               case 33 -> 52;
               case 34 -> 39;
               case 35 -> 58;
               case 36 -> 43;
               case 37 -> 55;
               case 38 -> 51;
               case 39 -> 23;
               case 40 -> 2;
               case 41 -> 9;
               case 42 -> 61;
               case 43 -> 36;
               case 44 -> 45;
               case 45 -> 16;
               case 46 -> 20;
               case 47 -> 34;
               case 48 -> 32;
               case 49 -> 25;
               case 50 -> 60;
               case 51 -> 62;
               case 52 -> 14;
               case 53 -> 21;
               case 54 -> 35;
               case 55 -> 24;
               case 56 -> 17;
               case 57 -> 11;
               case 58 -> 47;
               case 59 -> 26;
               case 60 -> 41;
               case 61 -> 54;
               case 62 -> 4;
               default -> 50;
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

            k[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      i[0] = "~@\u0007@\u0017NbZ\u0005\u001c\rZrYN\r\tRt\\\u0014@\fVa^N\u000b\u0013^\u007fF\u0013@\u0002Z|WN\u0082";
      i[1] = "V+?A6\u0016V+(\u001d:\u0019L`(\u0003:\fK\u0011y\\hG";
      i[2] = "0qduh\u007f0qs)dp*:s7de-K\"h0&";
      i[3] = "\u0015!H6<\u0005<\u0018T,>Y&\fD/uH!\u001fBj(N:\u0019N*<\u0005\u001d\bS02E)V";
      i[4] = void.class;
      k[4] = "java/lang/Void";
      i[5] = "$\u001d9Fqv\r$%\\s*\u001705_8;\u0010#3\u001ae=\u000b%?Zqv,4\"@\u007f6\u0018j";
      i[6] = "`/!\u0010\b\u0002k 0_i\f`+4\u0005";
      i[7] = "\"H\r+]-u^lƅ/qq@\u0001z\u0016-3\u0006P";
      i[8] = "-\u001d\u0015Sl)z\u000bt\u000f\u001ew9\u001d\u000b\n/t{\u000bMm";
      i[9] = "9\u0011\u0016axjn\u0007wȵ\n4-\u0011\b8;7o\u0007N_17<\f\r/hm1Zw";
      i[10] = "\u0012Z*u\u0016\u0000ELKƍd\\\u001fE',\bX\bP7";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4]);
            i[var4] = var5;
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = k[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               i[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
                  if (var13 != null) {
                     i[var4] = var13;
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
               var12 = j(441658202597529L, 0L);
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = k[var4];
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
               i[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j(441658202597529L, 0L);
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
                     i[var4] = var19;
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
               var23 = j(441658202597529L, 0L);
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
         if (var8 != 195 && var8 != 241 && var8 != 219 && var8 != 248) {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'S') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 226) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 195) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 241) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 219) {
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
         throw new RuntimeException("org/rusherhack/client/impl/events/game/C_ED5F54" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
