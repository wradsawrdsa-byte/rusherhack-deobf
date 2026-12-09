package org.rusherhack.client.api.ui.panel;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_151;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public abstract class PanelItemBase<T extends IPanelItem> implements IPanelItem {
   public final T parent;
   public final List<T> subItems = new ArrayList<>();
   public final PanelBase<?> panel;
   private static int f;
   private static final long b = C_D10D50.a(9208156886397955816L, -4813913003434861170L, MethodHandles.lookup().lookupClass()).a(148810267086583L);
   private static final Object[] F = new Object[14];
   private static final String[] G = new String[14];

   public PanelBase<?> getPanel() {
      long var1 = b ^ 52047597868074L;
      long var10001 = -4268453563024236002L;
      return this.panel;
   }

   public PanelItemBase(PanelBase<?> var1, T var2) {
      this.panel = var1;
      this.parent = (T)var2;
   }

   public List<T> getSubItemList() {
      long var1 = b ^ 4829243950638L;
      long var10001 = 1641112321559394148L;
      return this.subItems;
   }

   public void addSubItem(T var1) {
      long var2 = b ^ 127918913110072L;
      long var10001 = -8011878700801920654L;
      long var10002 = -8011367157105190449L;
      this.subItems.add((T)var1);
   }

   public T getParent() {
      long var1 = b ^ 93041539132969L;
      long var10001 = 9133400040721178412L;
      return this.parent;
   }

   public static void Ɔ(int var0) {
      f = var0;
   }

   public static int ʘ() {
      return f;
   }

   public static int ϯ() {
      int var0 = ʘ();

      try {
         return var0 == 0 ? 126 : 0;
      } catch (class_151 var1) {
         throw c(var1);
      }
   }

   static {
      long var0 = b ^ 103026437328009L;
      b();
      long var10000 = -2566904854215121110L;
      if (ʘ() == 0) {
         long var10001 = -2566661509886862229L;
         Ɔ(26);
      }
   }

   private static class_151 c(class_151 var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (G[var4] != null) {
         return var4;
      } else {
         Object var5 = F[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 27;
               case 1 -> 6;
               case 2 -> 3;
               case 3 -> 47;
               case 4 -> 13;
               case 5 -> 56;
               case 6 -> 29;
               case 7 -> 14;
               case 8 -> 9;
               case 9 -> 26;
               case 10 -> 42;
               case 11 -> 23;
               case 12 -> 36;
               case 13 -> 61;
               case 14 -> 40;
               case 15 -> 52;
               case 16 -> 51;
               case 17 -> 7;
               case 18 -> 50;
               case 19 -> 11;
               case 20 -> 1;
               case 21 -> 38;
               case 22 -> 22;
               case 23 -> 24;
               case 24 -> 20;
               case 25 -> 5;
               case 26 -> 16;
               case 27 -> 10;
               case 28 -> 54;
               case 29 -> 31;
               case 30 -> 18;
               case 31 -> 39;
               case 32 -> 55;
               case 33 -> 48;
               case 34 -> 2;
               case 35 -> 28;
               case 36 -> 33;
               case 37 -> 4;
               case 38 -> 30;
               case 39 -> 15;
               case 40 -> 63;
               case 41 -> 41;
               case 42 -> 62;
               case 43 -> 43;
               case 44 -> 58;
               case 45 -> 12;
               case 46 -> 53;
               case 47 -> 34;
               case 48 -> 57;
               case 49 -> 32;
               case 50 -> 19;
               case 51 -> 25;
               case 52 -> 17;
               case 53 -> 60;
               case 54 -> 49;
               case 55 -> 35;
               case 56 -> 21;
               case 57 -> 45;
               case 58 -> 44;
               case 59 -> 46;
               case 60 -> 8;
               case 61 -> 59;
               case 62 -> 37;
               default -> 0;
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

            G[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      F[0] = "\t\u001d;t[\u0019\u0015\u00079(A\r\u0005\u0004r9E\u0005\u0003\u0001(tH\u001c\u000fA)3\u0007\u001c\u0007\u000196\u0007<\u0007\u000196`\u0018\u0003\u0002\u001e;Z\t";
      F[1] = "6i;Vw.*s9\nm::pr\u001bi2<u(Vd+05)\u0011++8u9\u0014+\u0012\tz2\u001di\u0012-~1";
      F[2] = "l\u0007e(hbr\u000f\u007fg\n~u\u0012";
      F[3] = "PkD\u001cZc[dUS;mPoQ\t";
      F[4] = boolean.class;
      G[4] = "java/lang/Boolean";
      F[5] = "HW\u000eu*NTM\f)0ZDNG84RBK\u001du9KN\u000b\u001c2vKFK\f7vkFK\f7\u001aZT@";
      F[6] = int.class;
      G[6] = "java/lang/Integer";
      F[7] = void.class;
      G[7] = "java/lang/Void";
      F[8] = "W\u0003vBM\u000eM?uWO\rQC\r\u0007\n\tI\u0005v\u0007R\u001cW";
      F[9] = ">5nB22$\tmW,1:\t.X%d9pk\\w;";
      F[10] = "L\u000e`7{i\u000fVe$\u0006y\u001a[\u001afkn\u000eVv%\u007f,L7 \"t|\u000eSelayv";
      F[11] = "\u0011e\u0012^\u0015Q\u000bY˹\"QD\r&\u0010[\u0010T\u00105i";
      F[12] = "Kqd03*QMƑLw?W2f56/J!\u001fqw)U2v}%<\u0017M";
      F[13] = "\"pP)Cw8LP(QX>!N.;#{6@(B`#3S";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = F[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(G[var4]);
            F[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = d(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = F[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = G[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               F[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     F[var4] = var13;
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
               var12 = f(245100272159666L, 0L);
            }
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = d(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = F[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = G[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = c(var23, var10, var15, var13, var14);
            if (var26 != null) {
               F[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(245100272159666L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = d(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     F[var4] = var19;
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
               var23 = f(245100272159666L, 0L);
            }
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'A' && var8 != 202 && var8 != 249 && var8 != 221) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 225) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 193) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'A') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 202) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 249) {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/ui/panel/PanelItemBase" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
