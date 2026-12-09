package org.rusherhack.client.api.ui.window.view;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Comparator;
import java.util.function.Function;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.local.LocalAccess;

public final class ListView$Column implements INamed {
   private final String ԏ;
   private final double Չ;
   private Comparator<T> Զ;
   private static final long a = C_D10D50.a(-4844349815383330477L, -3210387146081980565L, MethodHandles.lookup().lookupClass()).a(37658444463872L);
   private static final Object[] b = new Object[12];
   private static final String[] c = new String[12];

   public ListView$Column(ListView var1, String var2, double var3) {
      long var5 = a ^ 33204336178018L;
      this(var1, var2, null, var3);
      Function var10001 = var1x -> {
         long var2x = a ^ 6060414657880L;
         long var10002x = -3530907728760162124L;
         return var1x.getAsString(this);
      };
      long var10002 = -7438250207636850003L;
      Comparator var9 = Comparator.comparing(var10001);
      var10002 = -7438110658554718196L;
      this.setComparator(var9);
   }

   public ListView$Column(ListView var1, String var2) {
      this(var1, var2, 1.0);
   }

   public ListView$Column(String var1, Comparator<T> var2, double var3, double param5) {
      long var6 = a ^ 52579300803015L;
      super();
      this.ԏ = var2;
      long var10004 = 3054412263767017410L;
      this.Զ = var3;
      this.Չ = var4;
   }

   public void setComparator(Comparator<T> var1) {
      long var2 = a ^ 76138866648890L;
      long var10002 = -8314180201416515265L;
      this.Զ = var1;
   }

   @Override
   public String getName() {
      long var1 = a ^ 90460204611215L;
      long var10001 = -7121406828548550585L;
      return this.ԏ;
   }

   public Comparator<T> getComparator() {
      long var1 = a ^ 75428715289943L;
      long var10001 = -652150525757367470L;
      return this.Զ;
   }

   static {
      a();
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
               case 0 -> 2;
               case 1 -> 10;
               case 2 -> 14;
               case 3 -> 30;
               case 4 -> 44;
               case 5 -> 54;
               case 6 -> 60;
               case 7 -> 38;
               case 8 -> 24;
               case 9 -> 43;
               case 10 -> 52;
               case 11 -> 47;
               case 12 -> 18;
               case 13 -> 59;
               case 14 -> 15;
               case 15 -> 41;
               case 16 -> 26;
               case 17 -> 8;
               case 18 -> 55;
               case 19 -> 4;
               case 20 -> 56;
               case 21 -> 11;
               case 22 -> 39;
               case 23 -> 13;
               case 24 -> 5;
               case 25 -> 42;
               case 26 -> 20;
               case 27 -> 31;
               case 28 -> 28;
               case 29 -> 17;
               case 30 -> 63;
               case 31 -> 33;
               case 32 -> 3;
               case 33 -> 50;
               case 34 -> 36;
               case 35 -> 57;
               case 36 -> 37;
               case 37 -> 48;
               case 38 -> 19;
               case 39 -> 32;
               case 40 -> 27;
               case 41 -> 9;
               case 42 -> 34;
               case 43 -> 0;
               case 44 -> 25;
               case 45 -> 23;
               case 46 -> 46;
               case 47 -> 35;
               case 48 -> 7;
               case 49 -> 12;
               case 50 -> 1;
               case 51 -> 21;
               case 52 -> 29;
               case 53 -> 16;
               case 54 -> 53;
               case 55 -> 51;
               case 56 -> 6;
               case 57 -> 62;
               case 58 -> 22;
               case 59 -> 49;
               case 60 -> 61;
               case 61 -> 58;
               case 62 -> 45;
               default -> 40;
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
      b[0] = "z6\\$\u0012Uf,^x\bAv/\u0015i\fIp*O$\u0001P|jNcNW|*_e\u0017\u000ec-^}Nl|7O\\\tEb`xe\fUx*";
      b[1] = "\u0012%Td}\u0005\f-N+\u0010\u001f\u00154Cw2\u0004\u00176";
      b[2] = "+D*B\u000b\u0010 K;\rv\b3L2D";
      b[3] = void.class;
      c[3] = "java/lang/Void";
      b[4] = "s\u0004;hs\fm\f!';\fw\u00069`2\u00177#8g>\rp\n#";
      b[5] = ")/\\s\u0002>55^/\u0018*%6\u0015>\u001c\"#3Os\u0011;/sN4^</3_2\u0007e%2U)\u0015%2sw4\u0003?\u000f)^03$()^3\u0004";
      b[6] = "?fGAY\u00044iV\u000e8\n?bRT";
      b[7] = "F4\f|d\u0004D?\u0015,_R\u00103#g\u0004A\u0007.\fs_\u0002D#\fs\"S\u001e$j%\"Z\u00013\u0003yePCO";
      b[8] = "f[+\u0007W\r7\u0001,aԆp!\\y\u0018\u0007\u000f2\u0000:";
      b[9] = ".r\u0013\u0017\b\u0013=.Pn\\\u000b34D\u0014V\n9L\u0016VU\\<}\u0014P\u000f\u0002V4\u0013PNS)'O\u00137";
      b[10] = "\b6_\u001c\u000fIYlXzէ4\u000erT\u0006\u001c]R5^D";
      b[11] = "M]Tl\u001c7\u001c\u0007S\n\b'\u000e/_o\u000b#\b\rDm\tJ\nZ\u0006sL5\u0019\u0006E\nI'\u001d\u0018V6\u001eu\u001b\u000f8";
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
               var12 = b(465029116346481L, 0L);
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
               var23 = b(465029116346481L, 0L);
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
               var23 = b(465029116346481L, 0L);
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
         if (var8 != 197 && var8 != 'O' && var8 != 249 && var8 != 165) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 229) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 202) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 197) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'O') {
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
         throw new RuntimeException("org/rusherhack/client/api/ui/window/view/ListView$Column" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
