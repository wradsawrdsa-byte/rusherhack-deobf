package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.function.Consumer;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.local.LocalAccess;

public final class C_86236B extends ListView<C_8FCD42> {
   public final String[] ɖ;
   private static final long c = C_D10D50.a(6016813678867949059L, -2676622765087070492L, MethodHandles.lookup().lookupClass()).a(10789560863997L);
   private static final Object[] d = new Object[29];
   private static final String[] f = new String[29];

   public C_86236B(String var1, Window var2, List<C_8FCD42> var3, List var4) {
      long var5 = c ^ 27025444171307L;
      C_86236B var12 = this;
      long var16 = 307843878125803321L;
      boolean var17 = C_1842E9.Д();
      super(var2, var3, var4);
      long var10002 = 308490388897844298L;
      var10002 = 307371059594655270L;
      ListSetting var10 = (ListSetting)var1.ǩ.Ց();
      long var10005 = 307520845308246413L;
      this.ɖ = var10.getElementAttributes(null);
      var10002 = 308324721575664817L;
      String[] var11 = this.ɖ;
      int var13 = this.ɖ.length;
      boolean var7 = var17;
      int var18 = 3 >> 2;
      boolean var23 = true;
      int var14 = var18;

      while (true) {
         if (var18 >= var13) {
            var10002 = 307896811812746667L;
            int var26 = 2 & 5;
            boolean var10004 = true;
            long var10003 = 307998326040380303L;
            ListView$Column var19 = var12.columns.get(var26);
            var10002 = 307602712105987607L;
            var12.sortByColumn(var19);
            Consumer var20 = C_8FCD42::onDoubleClick;
            var10002 = 308403629671699437L;
            var12.setDeleteCallback(var20);
            break;
         }

         String var15 = var11[var14];

         try {
            var14++;
            var10002 = 307465478538099270L;
            var12.addColumn(var15);
            if (!var7) {
               break;
            }

            var18 = var14;
         } catch (class_151 var8) {
            long var10001 = 308262202819054952L;
            throw a(var8);
         }
      }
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
      if (f[var4] != null) {
         return var4;
      } else {
         Object var5 = d[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 29;
               case 1 -> 27;
               case 2 -> 46;
               case 3 -> 61;
               case 4 -> 62;
               case 5 -> 36;
               case 6 -> 8;
               case 7 -> 37;
               case 8 -> 48;
               case 9 -> 40;
               case 10 -> 32;
               case 11 -> 41;
               case 12 -> 44;
               case 13 -> 13;
               case 14 -> 23;
               case 15 -> 18;
               case 16 -> 56;
               case 17 -> 11;
               case 18 -> 24;
               case 19 -> 10;
               case 20 -> 42;
               case 21 -> 49;
               case 22 -> 58;
               case 23 -> 15;
               case 24 -> 54;
               case 25 -> 63;
               case 26 -> 14;
               case 27 -> 28;
               case 28 -> 3;
               case 29 -> 50;
               case 30 -> 38;
               case 31 -> 51;
               case 32 -> 25;
               case 33 -> 17;
               case 34 -> 1;
               case 35 -> 12;
               case 36 -> 35;
               case 37 -> 47;
               case 38 -> 43;
               case 39 -> 60;
               case 40 -> 31;
               case 41 -> 21;
               case 42 -> 59;
               case 43 -> 45;
               case 44 -> 7;
               case 45 -> 22;
               case 46 -> 0;
               case 47 -> 2;
               case 48 -> 52;
               case 49 -> 34;
               case 50 -> 53;
               case 51 -> 39;
               case 52 -> 16;
               case 53 -> 6;
               case 54 -> 55;
               case 55 -> 4;
               case 56 -> 5;
               case 57 -> 9;
               case 58 -> 19;
               case 59 -> 57;
               case 60 -> 20;
               case 61 -> 26;
               case 62 -> 30;
               default -> 33;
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

            f[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void d() {
      d[0] = "\u001bQ#zII\u0007K!&S]\u0017Hj7WU\u0011M0zRQ\u0004Ojɷ";
      d[1] = boolean.class;
      f[1] = "java/lang/Boolean";
      d[2] = "N$o`\u0001!R>m<\u001b5B=&-\u001f=D8|`\u0012$Hx}']#H8l!\u0004zW?m9]\u0018H%|\u0018\u001a1V";
      d[3] = "  \u0001]Kz+/\u0010\u00126b8(\u0019[";
      d[4] = "\u0012\u0016^]a\u0003\u000e\f\\\u0001{\u0017\u001e\u000f\u0017\u0010\u007f\u001f\u0018\nM]r\u0006\u0014JL\u001a=\u0001\u0014\n]\u001cdX\u000b\r\\\u0004=:\u0014\u0017M%z\u0013\n@z\u001c\u007f\u0003\u0010\n";
      d[5] = "\u0005O5\f9G\u0019U7P#S\tV|A$@\u000f\u0013!G?F\u0003S5\f\u0007[\u0019I\u0001G?F\u0003S5";
      d[6] = "\\\u0001\f-QHW\u000e\u001db0F\\\u0005\u00198";
      d[7] = "y\u0005_\r\u0004\u0000\f%T\u0002\u0015Oq=G\u0005\u001c\u0006\u0019";
      d[8] = void.class;
      f[8] = "java/lang/Void";
      d[9] = "j\u0004\u001a\u0015BGv\u001e\u0018IXSf\u001dSX\\[`\u0018\t\u0015Y_u\u001aSA";
      d[10] = "-0Y^R\u001c-0N\u0002^\u00137{N\u001c^\u00060\n\u001cE\u000e";
      d[11] = "$E\u001d)r)Qe\u0016&cf,}\u0005!j/D";
      d[12] = "\u001a\u001bLz\u0011\u0011\u0004\u0013V5s\r\u0003\u000e";
      d[13] = int.class;
      f[13] = "java/lang/Integer";
      d[14] = "I\fo(\u001d\u0019U\u0016mt\u0007\rE\u0015&e\u0003\u0005C\u0010|(\u0006\u0001V\u0012&ԇ";
      d[15] = "CHIR\u001a*_RK\u000e\u0000>OQ\u0000\u001f\u0007-I\u0014]\u0019\u001c+ETIR;:XNG\u0012\u000f";
      d[16] = "\u007f J?^(a(Pp\u0016({\"H7\u001f3;\u0002S0\u0003(x$N";
      d[17] = "\u001eS#I\u001c\u001e\u0002I!\u0015\u0006\n\u0012Jj\u0004\u0002\u0002\u0014O0I\u0007\u0006\u0001MjЈ";
      d[18] = "\u0005#\u001a$\u0016\u0004\u0010/\u001bMб\u007fUb@0RN\u0013`@)-";
      d[19] = "jyJ\f?8*1\u001d\u0002M/4m\fX+?S9\u001e_=5-2ICp";
      d[20] = "\u001b\u0015cUD\r\u0017Ga\f4ծrAsJRL\u0014\u0010t\u0007\n7";
      d[21] = "Z;zs\u0003p\u001as-}qe\u000f'\n%\u0015q\u0006-Ax\u0013o\\)? \u0011q\u0013K{>\u0014}\u001f08.\u0013hc";
      d[22] = "=\u001c@\u000f{gxSAZFxk\u001e<\u0007+rk\u0004\r*:k|\u0003\u001b\u001e:z}bMS}xz\u0003K\n\"g\u0006RK]9y~\u0003N\u0000<\u0017";
      d[23] = "\u001fSj_@H_\u001b=Q2OAY-$C\u007fAG,\u000bT4\u001c_4\u001fNO_O3\n2\tZ\u001d7W^_C\u001eln";
      d[24] = "\u0000\u0011\u001ap`\u0001A\u0005\u001cu]\r>QI%:\u0006@\u0001\u001a'md\u0001^E~?\u001aQ\rG)]";
      d[25] = "b.\n\u0000\u0013\b#:\f\u0005.ȳ\\aSWQ\u0003$0V\nT";
      d[26] = "\ng\u001c:YTJ/K4+S^kkfOEOzlbOLY~Lh+B\u000e&\u001fpZG]l@\u000b\u0016T\rq\u001eg@M\u000e*'";
      d[27] = "?\\!v?t*P \u001fǥ\u000f<S/nje0Po\"";
      d[28] = "uW\u0004p\u0013_~\u0000\u0018=bN(Df1]\u001c=S\u001e1\\\u001fx8Z0YN9Y\\i\u0006QE";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = d[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4]);
            d[var4] = var5;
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = f[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = g(var12, var10, var11);
            if (var13 != null) {
               d[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = h(var14[var15], var10, var11);
                  if (var13 != null) {
                     d[var4] = var13;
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
               var12 = n(429080410802229L, 0L);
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = f[var4];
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
               d[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = n(429080410802229L, 0L);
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
                     d[var4] = var19;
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
               var23 = n(429080410802229L, 0L);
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
         if (var8 != 'i' && var8 != 223 && var8 != 'C' && var8 != 164) {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 230) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 162) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'i') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 223) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'C') {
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

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_86236B" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
