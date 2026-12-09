package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.local.LocalAccess;

public abstract class C_A218D7 extends C_8509E6 {
   private static final long c = C_D10D50.a(4175832638891994624L, 6449049647036302530L, MethodHandles.lookup().lookupClass()).a(179899648932113L);
   private static final Object[] e = new Object[12];
   private static final String[] f = new String[12];

   @Override
   public double getWidth() {
      long var1 = c ^ 104123829516900L;
      long var10001 = 8411995974571655076L;
      IFontRenderer var10000 = this.getFontRenderer();
      long var10002 = 8412343519247442287L;
      String var3 = this.ɤ();
      var10002 = 8412081887009668285L;
      return var10000.getStringWidth(var3) + 4.0;
   }

   @Override
   public void render(RenderContext var1, double var2, double var4) {
      long var6 = c ^ 106199002654600L;
      IFontRenderer var10000 = a<"M">(this, -6246114586549738936L, var6);
      String var10001 = a<"M">(this, -6245758237593338749L, var6);
      boolean var10006 = true;
      a<"M">(var10000, var10001, 2.0, 1.5, -1, -6246184712834275737L, var6);
   }

   @Override
   public double getHeight() {
      long var1 = c ^ 71456637734798L;
      long var10001 = -4515008661188818354L;
      IFontRenderer var10000 = this.getFontRenderer();
      var10001 = -4514917393906565667L;
      return var10000.getFontHeight() + 2.0;
   }

   public C_A218D7(C_399573 var1) {
      super(var1);
   }

   public abstract String ɤ();

   static {
      b();
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      } else {
         Object var5 = e[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 19;
               case 1 -> 13;
               case 2 -> 49;
               case 3 -> 63;
               case 4 -> 23;
               case 5 -> 35;
               case 6 -> 56;
               case 7 -> 22;
               case 8 -> 51;
               case 9 -> 20;
               case 10 -> 52;
               case 11 -> 24;
               case 12 -> 17;
               case 13 -> 48;
               case 14 -> 25;
               case 15 -> 7;
               case 16 -> 30;
               case 17 -> 3;
               case 18 -> 28;
               case 19 -> 42;
               case 20 -> 31;
               case 21 -> 9;
               case 22 -> 15;
               case 23 -> 59;
               case 24 -> 45;
               case 25 -> 50;
               case 26 -> 2;
               case 27 -> 12;
               case 28 -> 34;
               case 29 -> 55;
               case 30 -> 44;
               case 31 -> 18;
               case 32 -> 60;
               case 33 -> 61;
               case 34 -> 46;
               case 35 -> 58;
               case 36 -> 37;
               case 37 -> 41;
               case 38 -> 40;
               case 39 -> 21;
               case 40 -> 54;
               case 41 -> 62;
               case 42 -> 32;
               case 43 -> 27;
               case 44 -> 10;
               case 45 -> 0;
               case 46 -> 57;
               case 47 -> 38;
               case 48 -> 47;
               case 49 -> 11;
               case 50 -> 1;
               case 51 -> 53;
               case 52 -> 33;
               case 53 -> 43;
               case 54 -> 29;
               case 55 -> 5;
               case 56 -> 16;
               case 57 -> 8;
               case 58 -> 26;
               case 59 -> 6;
               case 60 -> 36;
               case 61 -> 4;
               case 62 -> 14;
               default -> 39;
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

   private static void b() {
      e[0] = "r\nc\u0019/Jn\u0010aE5^~\u0013*T1Vx\u0016p\u00194Rm\u0014*Ä";
      e[1] = "Q\u000e\u000e}D8M\u0014\f!^,]\u0017G0Z$[\u0012\u001d}W=WR\u001b6X)[\u000eG5Y#JR \u0015Y#J.\f=R(L\u0019\u001b";
      e[2] = "\u001a>#\r\u0003H\u001112B~P\u00026;\u000b";
      e[3] = double.class;
      f[3] = "java/lang/Double";
      e[4] = "j\u000bIBQ?v\u0011K\u001eK+f\u0012\u0000\u000fO#`\u0017ZBJ'u\u0015\u0000Ц";
      e[5] = int.class;
      f[5] = "java/lang/Integer";
      e[6] = "?-B\u0007T+4\"SH5%?)W\u0012";
      e[7] = "\u000b\u001e\u0016K-!C\u0005\u0019E\u0013Ȥ1[\u0017Wu1P\u001c\u0005R*H";
      e[8] = "U8{f\nfQ\"n\n\u0019fF\u0015cl\nQW=hg\ff@[~`O6]`ei\t\u000b";
      e[9] = "zWh~\u001e4a^.C\u0015uiB\n?\u0003nfRQz\u001acfD0=\bf9=k.@e`Q1x\u0016?\u0000\u0007<z\u0013ol]j,I\u000f;D:%@d\u007f[!!y5m\u0004;#\u0015o;RaC";
      e[10] = "7\u00057\u0000;P,\fq=3\u00061!i[ + \u000ea] kw\u00027W<\u0007-Ta\r\\";
      e[11] = "\u0019tnI\u0003m\u0002}(t\u000b;\u001fE+\u000e\u00050\fA6\u0018\u00186c'4\u0018\u0002/\u0002`&\u001d]VYsn\u001e\u0004:\u0003%8Dd";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4]);
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = f[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               e[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     e[var4] = var13;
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
               var12 = f(470242186857831L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = f[var4];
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
               e[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(470242186857831L, 0L);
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
                     e[var4] = var19;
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
               var23 = f(470242186857831L, 0L);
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
         if (var8 != 199 && var8 != 204 && var8 != 't' && var8 != 228) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'M') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'Q') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 199) {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_A218D7" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
