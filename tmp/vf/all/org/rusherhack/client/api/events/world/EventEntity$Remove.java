package org.rusherhack.client.api.events.world;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_1297.class_5529;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EventEntity$Remove extends EventEntity {
   private final class_5529 ʌ;
   private static final long b = C_D10D50.a(-6442505057570201083L, 2140435960489073022L, MethodHandles.lookup().lookupClass()).a(147714352266154L);
   private static final Object[] k = new Object[17];
   private static final String[] l = new String[17];

   public class_5529 getReason() {
      long var1 = b ^ 111619665411966L;
      long var10001 = -195791542411980241L;
      return this.ʌ;
   }

   public EventEntity$Remove(class_1297 var1, class_5529 var2) {
      long var3 = b ^ 115746181975711L;
      long var9 = -3697967921096012156L;
      EventEntity.Ж();
      super(var1);
      this.ʌ = var2;

      try {
         var9 = -3697860388289082694L;
         if (!Setting.ϓ()) {
            d<"ç">(new int[5], -3697531291047338110L, var3);
         }
      } catch (class_151 var6) {
         long var10001 = -3697925758398375606L;
         throw a(var6);
      }
   }

   @Override
   public Stage getStage() {
      return super.getStage();
   }

   @Override
   public Stage getPreferredStage() {
      long var1 = b ^ 132323350681855L;
      long var10000 = 6543396057093560959L;
      return Stage.PRE;
   }

   static {
      d();
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (l[var4] != null) {
         return var4;
      } else {
         Object var5 = k[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 40;
               case 1 -> 13;
               case 2 -> 48;
               case 3 -> 5;
               case 4 -> 42;
               case 5 -> 34;
               case 6 -> 55;
               case 7 -> 27;
               case 8 -> 38;
               case 9 -> 51;
               case 10 -> 33;
               case 11 -> 41;
               case 12 -> 26;
               case 13 -> 15;
               case 14 -> 19;
               case 15 -> 23;
               case 16 -> 32;
               case 17 -> 11;
               case 18 -> 10;
               case 19 -> 52;
               case 20 -> 28;
               case 21 -> 9;
               case 22 -> 59;
               case 23 -> 53;
               case 24 -> 30;
               case 25 -> 37;
               case 26 -> 21;
               case 27 -> 46;
               case 28 -> 47;
               case 29 -> 7;
               case 30 -> 24;
               case 31 -> 39;
               case 32 -> 58;
               case 33 -> 0;
               case 34 -> 12;
               case 35 -> 20;
               case 36 -> 22;
               case 37 -> 25;
               case 38 -> 57;
               case 39 -> 63;
               case 40 -> 43;
               case 41 -> 61;
               case 42 -> 6;
               case 43 -> 18;
               case 44 -> 36;
               case 45 -> 3;
               case 46 -> 14;
               case 47 -> 50;
               case 48 -> 44;
               case 49 -> 29;
               case 50 -> 31;
               case 51 -> 1;
               case 52 -> 62;
               case 53 -> 2;
               case 54 -> 54;
               case 55 -> 4;
               case 56 -> 8;
               case 57 -> 16;
               case 58 -> 17;
               case 59 -> 35;
               case 60 -> 45;
               case 61 -> 60;
               case 62 -> 56;
               default -> 49;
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

            l[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void d() {
      k[0] = "4p@<?H(jB`%\\8i\tq\"O>,Bd(S/,Tf,Z>,tf,Z>";
      k[1] = "A?\u000f\u001buz]%\rGonM&FVkfK#\u001c\u001bf\u007fGc\rCbaZ>FBh}B)Fpqj@9-[sfZ4LgbbA;\r";
      k[2] = "(%Hn\u0014v(%_2\u0018y2n_,\u0018l5\u001f\rr@(b#P!\nl\u0019u\tr@";
      k[3] = "C+eD~9_1g\u0018d-O2,\t`%I7vDm<Ewg\u001ci\"X*,\u001dc>@=,/z)B-G\u0004x%X ";
      k[4] = "\u0003\u0015";
      k[5] = void.class;
      l[5] = "java/lang/Void";
      k[6] = "qeKZ:Zm\u007fI\u0006 N}|\u0002\u0017']{9_\u0011<[wyKZ\u001bJjcE\u001a/";
      k[7] = boolean.class;
      l[7] = "java/lang/Boolean";
      k[8] = "d\u001b9\bADd\u001b.TMK~P.JM^y!|\u0013\u001d";
      k[9] = "!\u001c";
      k[10] = "\u000eP`>8-\u0005_qqY#\u000eTu+";
      k[11] = "b(\u0017.T\u001b3q\u000b ,ƫXs\u001d*^Y#'\r+B%c)\u0015)ST)*\u0016?,";
      k[12] = "KD\fs!8\u0016\u0018\n(\u00105rC\u0001yt L\u0000\u0015|-\\O\u0018\u000bqlb\f\f\u000e(\u0010";
      k[13] = "$\u0018j\u0000\u0014?uAv\u000elП\u001eC`\u0004\u001e}e\u0017p\u0005\u0002\u0001";
      k[14] = "#NM:\u0006HiHE@?r_$\u001e*\u0005RsDT,\r";
      k[15] = "@\u000b93ov\u0007V9g\fϜ|\b/ow;\u001a\r,s1\u0007";
      k[16] = "c\u001dV\t\u0017_>APR&ʿZ\u001eG\u001e]C:MF\u0015I";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = k[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(l[var4]);
            k[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field g(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field h(Class var0, String var1, Class var2) {
      Field var3 = g(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = h(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field o(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = l[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = g(var12, var10, var11);
            if (var13 != null) {
               k[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = h(var14[var15], var10, var11);
                  if (var13 != null) {
                     k[var4] = var13;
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
               var12 = n(704747124713595L, 0L);
            }
         }
      }
   }

   private static Method g(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method h(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = g(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = h(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method p(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = l[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = n(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = g(var23, var10, var15, var13, var14);
            if (var26 != null) {
               k[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = n(704747124713595L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = h(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     k[var4] = var19;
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
               var23 = n(704747124713595L, 0L);
            }
         }
      }
   }

   private static MethodHandle d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'k' && var8 != 197 && var8 != 194 && var8 != 211) {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'U') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 231) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'k') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 197) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 194) {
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

   private static Object d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = d(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/events/world/EventEntity$Remove" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
