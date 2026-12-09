package org.rusherhack.client.impl.events.game;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_1011;
import net.minecraft.class_151;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class C_7701DF extends EventCancellable {
   private final class_1011 Í;
   private static Setting[] E;
   private static final long a = C_D10D50.a(-6279446675802614934L, -4469713802771632388L, MethodHandles.lookup().lookupClass()).a(190576106638506L);
   private static final Object[] b = new Object[14];
   private static final String[] e = new String[14];

   public C_7701DF(class_1011 var1) {
      long var2 = a ^ 127887513801709L;
      long var8 = -345083590554736093L;
      Ï();
      super();
      this.Í = var1;

      try {
         var8 = -345013687765782272L;
         if (!Setting.ϓ()) {
            c<"Á">(new Setting[2], -344652177182139143L, var2);
         }
      } catch (class_151 var5) {
         long var10001 = -344557502044885700L;
         throw a(var5);
      }
   }

   public class_1011 Ѩ() {
      long var1 = a ^ 91230686038624L;
      long var10001 = 7114047541169851629L;
      return this.Í;
   }

   public static void Ə(Setting[] var0) {
      E = var0;
   }

   public static Setting[] Ï() {
      return E;
   }

   static {
      long var0 = a ^ 103620687953230L;
      c();
      long var10000 = -3056486042955414400L;
      if (Ï() != null) {
         c<"Á">(new Setting[5], -3056634879683759526L, var0);
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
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
               case 0 -> 18;
               case 1 -> 42;
               case 2 -> 35;
               case 3 -> 34;
               case 4 -> 7;
               case 5 -> 43;
               case 6 -> 61;
               case 7 -> 19;
               case 8 -> 23;
               case 9 -> 33;
               case 10 -> 8;
               case 11 -> 39;
               case 12 -> 26;
               case 13 -> 36;
               case 14 -> 11;
               case 15 -> 24;
               case 16 -> 46;
               case 17 -> 17;
               case 18 -> 52;
               case 19 -> 32;
               case 20 -> 2;
               case 21 -> 62;
               case 22 -> 38;
               case 23 -> 59;
               case 24 -> 1;
               case 25 -> 27;
               case 26 -> 55;
               case 27 -> 47;
               case 28 -> 49;
               case 29 -> 57;
               case 30 -> 22;
               case 31 -> 31;
               case 32 -> 3;
               case 33 -> 40;
               case 34 -> 58;
               case 35 -> 14;
               case 36 -> 5;
               case 37 -> 44;
               case 38 -> 51;
               case 39 -> 30;
               case 40 -> 63;
               case 41 -> 48;
               case 42 -> 6;
               case 43 -> 10;
               case 44 -> 60;
               case 45 -> 56;
               case 46 -> 9;
               case 47 -> 54;
               case 48 -> 28;
               case 49 -> 16;
               case 50 -> 41;
               case 51 -> 12;
               case 52 -> 37;
               case 53 -> 50;
               case 54 -> 29;
               case 55 -> 25;
               case 56 -> 45;
               case 57 -> 0;
               case 58 -> 53;
               case 59 -> 20;
               case 60 -> 15;
               case 61 -> 4;
               case 62 -> 13;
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

            e[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      b[0] = "s\n4BGQo\u00106\u001e]E\u007f\u0013}\u000fYMy\u0016'B\\Il\u0014}\tCAr\f BREq\u001d}Ѝ";
      b[1] = "u,2%7bu,%y;mog%g;xh\u0016w;k:";
      b[2] = "1?+ey`\u0018\u00067\u007f{<\u0002\u0012'|0-\u0005\u0001!9m+\u001e\u0007-yy`9\u00160cw \rH";
      b[3] = ":\bRLwA\u00131NVu\u001d\t%^U>\f\u000e6X\u0010c\n\u00150TPwA2!IJy\u0001\u0006\u007f";
      b[4] = void.class;
      e[4] = "java/lang/Void";
      b[5] = "\u007f.\\oJ[c4^3POs7\u0015\"W\\urH$LZy2\\okKd(R/_";
      b[6] = boolean.class;
      e[6] = "java/lang/Boolean";
      b[7] = "h\u0014Q,c4h\u0014Fpo;r_Fno.u.\u00147?";
      b[8] = "}e-\u0016KXvj<Y*V}a8\u0003";
      b[9] = "X5_Q_IA>\u001d.æ,\u0003d\u0002\u0013YLW \\O";
      b[10] = "&LB+\r;?G\u0000T\u0018^y\u0019\u0011k\u0000d8G@9qc}LB%K\"#\u001d\u0010T";
      b[11] = "DhC!?%]c\u0001^Ǆ@\u001ceE%)1\u0019:FaC{K>\u0012?:)@y\u0000^";
      b[12] = "cCf1d\u001c6\\~:\u0001ϹX\u0004jix@aW>oz\"";
      b[13] = "e9h\u0007w\u001a|2*xÌ\u007f=4n\u0003a\u000e8kmG\u000b";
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
               var12 = j(604466709922645L, 0L);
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
               var23 = j(604466709922645L, 0L);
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
               var23 = j(604466709922645L, 0L);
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
         if (var8 != 'p' && var8 != 250 && var8 != 241 && var8 != 'j') {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'W') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 193) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'p') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 250) {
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
         throw new RuntimeException("org/rusherhack/client/impl/events/game/C_7701DF" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
