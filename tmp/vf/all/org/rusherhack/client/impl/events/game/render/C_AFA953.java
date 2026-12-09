package org.rusherhack.client.impl.events.game.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import net.minecraft.class_332;
import net.minecraft.class_5684;
import net.minecraft.class_8000;
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.local.LocalAccess;

public final class C_AFA953 extends EventCancellable {
   private final int ǘ;
   private final class_8000 Ʋ;
   private final int Ֆ;
   private final class_332 Ȗ;
   private final List<class_5684> Ј;
   private static final long a = C_D10D50.a(6331767877143531831L, 8031816076895869851L, MethodHandles.lookup().lookupClass()).a(33208666160110L);
   private static final Object[] b = new Object[15];
   private static final String[] e = new String[15];

   public int ӏ() {
      long var1 = a ^ 133052832149025L;
      long var10001 = -5683706820600254382L;
      return this.ǘ;
   }

   public C_AFA953(class_332 var1, List<class_5684> var2, int var3, int var4, class_8000 var5) {
      this.Ȗ = var1;
      this.Ј = var2;
      this.ǘ = var3;
      this.Ֆ = var4;
      this.Ʋ = var5;
   }

   public class_332 ƾ() {
      long var1 = a ^ 77061034526291L;
      long var10001 = -7391379788837290404L;
      return this.Ȗ;
   }

   public Matrix3x2fStack θ() {
      long var1 = a ^ 89975935426269L;
      long var10001 = 135843550463289042L;
      var10001 = 135738063291696676L;
      return this.Ȗ.method_51448();
   }

   public int Ȇ() {
      long var1 = a ^ 21815087816588L;
      long var10001 = 50368489002225431L;
      return this.Ֆ;
   }

   @Override
   public Stage getPreferredStage() {
      long var1 = a ^ 58195370640880L;
      long var10000 = 6543648344532580650L;
      return Stage.POST;
   }

   public class_8000 Ժ() {
      long var1 = a ^ 137848104715974L;
      long var10001 = -2740395225997422448L;
      return this.Ʋ;
   }

   public List<class_5684> Ա() {
      long var1 = a ^ 17651278573623L;
      long var10001 = 3388964316500487133L;
      return this.Ј;
   }

   static {
      c();
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (e[var4] != null) {
         return var4;
      } else {
         Object var5 = b[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 31;
               case 1 -> 41;
               case 2 -> 53;
               case 3 -> 49;
               case 4 -> 60;
               case 5 -> 3;
               case 6 -> 10;
               case 7 -> 33;
               case 8 -> 8;
               case 9 -> 27;
               case 10 -> 6;
               case 11 -> 52;
               case 12 -> 30;
               case 13 -> 29;
               case 14 -> 9;
               case 15 -> 23;
               case 16 -> 25;
               case 17 -> 46;
               case 18 -> 5;
               case 19 -> 4;
               case 20 -> 7;
               case 21 -> 62;
               case 22 -> 35;
               case 23 -> 48;
               case 24 -> 28;
               case 25 -> 20;
               case 26 -> 57;
               case 27 -> 43;
               case 28 -> 32;
               case 29 -> 51;
               case 30 -> 11;
               case 31 -> 54;
               case 32 -> 15;
               case 33 -> 55;
               case 34 -> 63;
               case 35 -> 61;
               case 36 -> 22;
               case 37 -> 26;
               case 38 -> 56;
               case 39 -> 50;
               case 40 -> 24;
               case 41 -> 59;
               case 42 -> 34;
               case 43 -> 40;
               case 44 -> 39;
               case 45 -> 37;
               case 46 -> 12;
               case 47 -> 44;
               case 48 -> 2;
               case 49 -> 13;
               case 50 -> 42;
               case 51 -> 16;
               case 52 -> 36;
               case 53 -> 1;
               case 54 -> 0;
               case 55 -> 58;
               case 56 -> 17;
               case 57 -> 45;
               case 58 -> 38;
               case 59 -> 47;
               case 60 -> 21;
               case 61 -> 14;
               case 62 -> 18;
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

            e[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      b[0] = "?h,qB\t#r.-X\u001d3qe<\\\u00155t?qY\u0011 ve:F\u0019>n8qW\u001d=\u007fe-U\u00124\u007f9qК";
      b[1] = int.class;
      e[1] = "java/lang/Integer";
      b[2] = "J`I/8AJ`^s4NP+^m4[WZ\u00051e\u0018";
      b[3] = "A;\u0012M^eA;\u0005\u0011Rj[p\u0005\u000fR\u007f\\\u0001UP\u0001";
      b[4] = "[\u000e\u00058<\u0007Y\u0010L[7\u001cF\u0015\u001a%.ZR/\u0016w5\u0003";
      b[5] = "o$RX0\u0000q,H\u0017R\u001cv1";
      b[6] = ";f\u0013\u0004\u001c2'|\u0011X\u0006&7\u007fZI\u000151:\u0011\\\u000b) :\u0007^\u000f 1:'^\u000f 1";
      b[7] = "c,;'M\u0012h#*h,\u001cc(.2";
      b[8] = "\"AA \u0011Z{SQ?|Du_N)\u0010v%\u001a\u0012rL!\"QB)\u0010N#O\u0012r|";
      b[9] = "\u000e7h/<N\u0013/rEё/P9y#jR\u00041r.";
      b[10] = "3VuXr\u0012.No2ȁslKd\\r\b5YtC";
      b[11] = "l?dN%Y/a?N\u0015m\u0017\u0003R4)R:\">Xj\fa\"";
      b[12] = "tX\b3\u0014#i@\u0012YǃB(B\u0018$\u001c3i\u001c\u00198";
      b[13] = "HO\u0002}:BUW\u0018\u0017Ƈ#]\\\u0013z4\u001d@L\u0013";
      b[14] = "\"Cr\u0017\u0018m?[h}ԫ\f7Pc\u0010\u00162*@c";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(e[var4]);
            b[var4] = var5;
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = e[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               b[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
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
               var12 = j(555107275389584L, 0L);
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = e[var4];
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
               b[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j(555107275389584L, 0L);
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
               var23 = j(555107275389584L, 0L);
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
         if (var8 != 193 && var8 != 'l' && var8 != 241 && var8 != 162) {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'f') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'Z') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 193) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'l') {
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
         throw new RuntimeException("org/rusherhack/client/impl/events/game/render/C_AFA953" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
