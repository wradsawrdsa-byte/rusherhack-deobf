package org.rusherhack.client.api.events.client.input;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import org.rusherhack.client.api.utils.InputUtils;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EventMouse$Key extends EventMouse {
   private final int ʱ;
   private final int έ;
   private final int ǩ;
   private static final long b = C_D10D50.a(156167788285740186L, -8539845245192454284L, MethodHandles.lookup().lookupClass()).a(66273985793670L);
   private static final Object[] k = new Object[17];
   private static final String[] l = new String[17];

   @Override
   public Stage getStage() {
      return super.getStage();
   }

   public int getAction() {
      long var1 = b ^ 51387358792471L;
      long var10001 = 537084642044076202L;
      return this.ʱ;
   }

   public int getButton() {
      long var1 = b ^ 24572207442983L;
      long var10001 = 6936420836597790929L;
      return this.ǩ;
   }

   public EventMouse$Key(int var1, int var2, int var3) {
      long var4 = b ^ 64112801658242L;
      long var10 = -439401854814363811L;
      EventMouse.ϋ();
      super(InputUtils.getMouseX(), InputUtils.getMouseY());
      this.ǩ = var1;
      this.ʱ = var2;
      this.έ = var3;

      try {
         var10 = -439491505163277627L;
         if (!Setting.ϓ()) {
            d<"ð">(new int[2], -439215402981323356L, var4);
         }
      } catch (class_151 var7) {
         long var10001 = -439574461707924637L;
         throw a(var7);
      }
   }

   public int getModifiers() {
      long var1 = b ^ 119610182565401L;
      long var10001 = 3637936840873234663L;
      return this.έ;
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
               case 0 -> 44;
               case 1 -> 20;
               case 2 -> 28;
               case 3 -> 16;
               case 4 -> 14;
               case 5 -> 40;
               case 6 -> 0;
               case 7 -> 22;
               case 8 -> 38;
               case 9 -> 13;
               case 10 -> 19;
               case 11 -> 32;
               case 12 -> 59;
               case 13 -> 37;
               case 14 -> 25;
               case 15 -> 34;
               case 16 -> 31;
               case 17 -> 15;
               case 18 -> 17;
               case 19 -> 30;
               case 20 -> 5;
               case 21 -> 43;
               case 22 -> 4;
               case 23 -> 8;
               case 24 -> 21;
               case 25 -> 57;
               case 26 -> 3;
               case 27 -> 6;
               case 28 -> 10;
               case 29 -> 58;
               case 30 -> 48;
               case 31 -> 35;
               case 32 -> 51;
               case 33 -> 62;
               case 34 -> 2;
               case 35 -> 41;
               case 36 -> 54;
               case 37 -> 60;
               case 38 -> 42;
               case 39 -> 1;
               case 40 -> 55;
               case 41 -> 61;
               case 42 -> 24;
               case 43 -> 50;
               case 44 -> 39;
               case 45 -> 33;
               case 46 -> 7;
               case 47 -> 18;
               case 48 -> 52;
               case 49 -> 11;
               case 50 -> 26;
               case 51 -> 47;
               case 52 -> 36;
               case 53 -> 46;
               case 54 -> 9;
               case 55 -> 49;
               case 56 -> 56;
               case 57 -> 23;
               case 58 -> 27;
               case 59 -> 63;
               case 60 -> 29;
               case 61 -> 53;
               case 62 -> 45;
               default -> 12;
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
      k[0] = "C\"+uI\u001d_8))S\tO;b8W\u0001I>8uZ\u0018E~)-^\u0006X#b8W\u0001I>8uR\u0006\\%8u~\u001eI>8\u0016T\u001d_5h\u0010^\u0011";
      k[1] = int.class;
      l[1] = "java/lang/Integer";
      k[2] = "p\rNp<]l\u0017L,&I|\u0014\u0007=!ZzQZ;:\\v\u0011Np\u001dMk\u000b@0)";
      k[3] = boolean.class;
      l[3] = "java/lang/Boolean";
      k[4] = "3#^\u0015\bo/9\\I\u0012{?:\u0017X\u0016s9?M\u0015\u001bj5\u007f\\M\u001ft(\"\u0017X\u0016s9?M\u0015\u0013t,$M\u0015?l9?Mv\u0015o/4";
      k[5] = "}\b";
      k[6] = void.class;
      l[6] = "java/lang/Void";
      k[7] = ";yzR\u0014`;ym\u000e\u0018o!2m\u0010\u0018z&C?IH";
      k[8] = "#p";
      k[9] = "_>gp\u0000zT1v?at_:re";
      k[10] = "Ib\r\u000e\b!\u001b3\u0018\noır6\b\u0003_$\f;\u0010\u0004\nHNoN\u0013\u00169\u00104\u0019So";
      k[11] = "\u000eM.c\u0017\u001aX\u0013q\tΌ}\n\u001edvJ\u001eZLi`";
      k[12] = "\u001eQ\u0007\u0011.\u0017H\u000fX{Ǳp\u001a\u0002M\u0004s\u0013JP@\u0012";
      k[13] = "\u001cd3fWmJ:l\f\u0000\n\u001c0e~\u00045H5ivi7\u001bdyaVc\u001ehq\f";
      k[14] = "R]U8\u0007]\u0000XI\"bηk\u001dQ}\u0006\u0007\u0015MJx\u000fl";
      k[15] = "\u0006KQ+Y@T\u001aD/>Ϫ=\u001fT&\u000eEC\u0012L![)";
      k[16] = "mv9m\r);(f\u0007ʊNi%sxP-9w~n";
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
               var12 = n(698365846253382L, 0L);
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
               var23 = n(698365846253382L, 0L);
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
               var23 = n(698365846253382L, 0L);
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
         if (var8 != 'O' && var8 != 202 && var8 != 'X' && var8 != 'I') {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 226) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 240) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'O') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 202) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'X') {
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
         throw new RuntimeException("org/rusherhack/client/api/events/client/input/EventMouse$Key" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
