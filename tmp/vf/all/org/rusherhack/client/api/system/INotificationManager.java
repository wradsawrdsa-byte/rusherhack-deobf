package org.rusherhack.client.api.system;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.local.LocalAccess;

public interface INotificationManager extends ILog {
   long a = C_D10D50.a(8931104712752490452L, 3261987110566991864L, MethodHandles.lookup().lookupClass()).a(150156672917467L);
   Object[] n = new Object[34];
   String[] o = new String[34];

   default void send(NotificationType var1, String var2, String var3) {
      long var4 = a ^ 95712717581500L;
      d<"d">(this, var1, var2, var3, d<"d">(var1, -1099599795245591945L, var4), -1099204434789894007L, var4);
   }

   default void send(NotificationType var1, class_2561 var2, int var3) {
      long var4 = a ^ 101426708013618L;
      d<"d">(this, var1, "", var2, var3, 4482111250388450549L, var4);
   }

   @Override
   default void debug(String var1) {
      long var2 = a ^ 44581797949505L;
      d<"d">(this, d<"e">(3189149109639043497L, var2), var1, 3189311928523390572L, var2);
   }

   default void chat(String var1, class_2583 var2) {
      long var3 = a ^ 134296776368015L;
      d<"d">(this, d<"d">(d<"Þ">(var1, -8967738715401835385L, var3), var2, -8966795918351107422L, var3), -8970530590640105665L, var3);
   }

   default void chat(String var1) {
      long var2 = a ^ 72534744548961L;
      d<"d">(this, var1, d<"e">(1901570777578897938L, var2), 1900538453703261608L, var2);
   }

   default void chat(class_2561 var1) {
      long var2 = a ^ 3362433998494L;
      int var5 = d<"d">(
         d<"d">(d<"d">(d<"Þ">(-4423080030666684166L, var2), -4423000963854872091L, var2), -4423106489976738240L, var2), -4422672036823880916L, var2
      );
      class_2583 var10003 = d<"d">(d<"e">(-4423380930960598291L, var2), var5, -4424600877966249336L, var2);
      int var10004 = 3 ^ 3;
      boolean var10006 = true;
      d<"d">(this, var1, var5, var10003, var10004, -4424781637284860229L, var2);
   }

   default void send(NotificationType var1, String var2) {
      long var3 = a ^ 111126132787021L;
      d<"d">(this, var1, "", var2, 6579181480402747284L, var3);
   }

   @Override
   default void error(String var1) {
      long var2 = a ^ 13074688519779L;
      d<"d">(this, d<"e">(-980120945809940768L, var2), var1, -981620732291342258L, var2);
   }

   @Override
   default void info(String var1) {
      long var2 = a ^ 121054989127395L;
      d<"d">(this, d<"e">(-3251226179815757659L, var2), var1, -3251334118644416306L, var2);
   }

   default void send(NotificationType var1, class_2561 var2) {
      long var3 = a ^ 50905583698137L;
      d<"d">(this, var1, "", var2, 2077364179084876021L, var3);
   }

   boolean shouldNotifyModuleToggles();

   default void send(NotificationType var1, String var2, int var3) {
      long var4 = a ^ 82201736094291L;
      d<"d">(this, var1, "", var2, var3, 9102279163034728038L, var4);
   }

   @Override
   default void warn(String var1) {
      long var2 = a ^ 63527558672108L;
      d<"d">(this, d<"e">(-5553376548099586915L, var2), var1, -5553036171142569791L, var2);
   }

   void send(NotificationType var1, String var2, class_2561 var3, int var4);

   void chat(class_2561 var1, int var2, class_2583 var3, int var4);

   default void send(NotificationType var1, String var2, class_2561 var3) {
      long var4 = a ^ 6270368331054L;
      d<"d">(this, var1, var2, var3, d<"d">(var1, 7579344252838136805L, var4), 7579542657477258217L, var4);
   }

   default void send(NotificationType var1, String var2, String var3, int var4) {
      long var5 = a ^ 82489965087336L;
      d<"d">(this, var1, var2, d<"Þ">(var3, -2996301107434358432L, var5), var4, -2996653699526781777L, var5);
   }

   static {
      b();
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (o[var4] != null) {
         return var4;
      } else {
         Object var5 = n[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 23;
               case 1 -> 30;
               case 2 -> 54;
               case 3 -> 13;
               case 4 -> 12;
               case 5 -> 43;
               case 6 -> 60;
               case 7 -> 31;
               case 8 -> 29;
               case 9 -> 40;
               case 10 -> 35;
               case 11 -> 27;
               case 12 -> 26;
               case 13 -> 57;
               case 14 -> 63;
               case 15 -> 8;
               case 16 -> 36;
               case 17 -> 52;
               case 18 -> 56;
               case 19 -> 28;
               case 20 -> 45;
               case 21 -> 0;
               case 22 -> 7;
               case 23 -> 37;
               case 24 -> 20;
               case 25 -> 10;
               case 26 -> 18;
               case 27 -> 48;
               case 28 -> 21;
               case 29 -> 49;
               case 30 -> 6;
               case 31 -> 11;
               case 32 -> 61;
               case 33 -> 2;
               case 34 -> 16;
               case 35 -> 33;
               case 36 -> 47;
               case 37 -> 5;
               case 38 -> 44;
               case 39 -> 51;
               case 40 -> 50;
               case 41 -> 15;
               case 42 -> 46;
               case 43 -> 22;
               case 44 -> 55;
               case 45 -> 14;
               case 46 -> 38;
               case 47 -> 3;
               case 48 -> 39;
               case 49 -> 53;
               case 50 -> 59;
               case 51 -> 32;
               case 52 -> 9;
               case 53 -> 41;
               case 54 -> 4;
               case 55 -> 24;
               case 56 -> 25;
               case 57 -> 1;
               case 58 -> 62;
               case 59 -> 58;
               case 60 -> 34;
               case 61 -> 42;
               case 62 -> 19;
               default -> 17;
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

            o[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      n[0] = "s$:5:^o>8i J\u007f=sx$By8)5)[ux.b;_y;sR\u0006Dh?;r+Jh?2u\u0005Jr7:~:";
      n[1] = "S^Ko4ZXQZ IBKVSi";
      n[2] = "ZspaQnZsg=]a@8g#]tGI6z\u00044";
      n[3] = void.class;
      o[3] = "java/lang/Void";
      n[4] = "3gT1nb/}Vmtv?~\u001d|se9;]ph~:|P~h~3{\u001dQsc5sZ|}c5z]Keg9";
      n[5] = int.class;
      o[5] = "java/lang/Integer";
      n[6] = "/^dF>?/^s\u001a205\u0015s\u00042%2d\"]eg";
      n[7] = "\"\u0001+n\r+\"\u0001<2\u0001$8J<,\u00011?;jrUr";
      n[8] = "x\u001cC\u0013#Me\t\u001b1b@}\u000f";
      n[9] = "\u0017,!\u0011W7\u000b6#MM#\u001b5h\\I+\u001d02\u0011D2\u0011p5FV6\u001d3h|J.\u0017,5";
      n[10] = "\u0015S{p;*\tIy,!>\u0019J2=%6\u001fOhp(/\u0013\u000fo;=+\u0013O{p\n0\u0016Nn\r,+\u000eHr9";
      n[11] = ".yV\u0000\u0001G2cT\\\u001bS\"`\u001fM\u001f[$eE\u0000\u0012B(%c[\u0000Z$yyO\u0010Y\u0000[x";
      n[12] = "-fx6pi&iiy\u0011g-bm#";
      n[13] = "\u001cXoj*%\u0010\u001fx\u0005.}\u0013X\u001e9u$\u0018\u0015a}?q\u0019$\"=*d\u0007\u001f\"9#\u007fz\u001d|a?dDX.f\"\u001dF\u001cq|8&F\u0018xgE'\u001a^te*}B\u0014&\u0005";
      n[14] = "\u0018iR4K+D?\u00011%\u001fy\\y\t%iLjY=\\5\u001a9\\";
      n[15] = "Xe|\n&<\u001d7{\u0017_g\f{x\u00173UZ9!Kn\u0002]?w\t\"9];~\u0012_;\u0003cb\ta~Qd\u007fp";
      n[16] = "\r\b\u001f\u000fK\u0019\u0001O\b`OA\u0002\bnYNC\bM\t\n\\\u001f\btW\u0002@[\u0012J\u0012PGFkN\u000e\u001aNA\u0004\u0014VP\u001c!";
      n[17] = "B\\]!G[\u001e\n\u000e$)M\u0014Om7QO8\u007f1z\u0011M\u0000N\nz\u0015D\u001b3";
      n[18] = "\b=5_\u0003\u0011\u0004z\"0\u0017D\b-D\u000b\u0003E\t/=WU\u0016\fA}Z\u000eJW&.HRJn}t\t\u000e\u0018\u00119>\\\u000f)Ry+I\u0011\u0012R}\"Rl\u0013\u000e;.P\u0003IVq|0";
      n[19] = "B4A\u001e%\u0013\u00189\u001b\u0015HC\u0012.y+\u0002,CjL\u001d5\u0017CnE\u0006H";
      n[20] = "f=~je\u000f5=3d\u0001\u0011\"%'d{\u0018\u0013#&j{ig{sac\u0002: +o\u0001";
      n[21] = "n)-Nt??!=K\n,9$0WqG`9kJn!39&D\n";
      n[22] = ">@R8R/x\u000f\u000e=juoC\f0\u0006G8\u0000RfT\u0010;]\b-\u0013.~\u000f\u000f0j,}\u0001\u0003oUj2]\u0006W";
      n[23] = "Qk\fch\u0012],\u001b\f|GQ{}7hFPy\u0004k>\u0015U\u0017DfeI\u000ep\u0017t9I7.\u0017nd\u0013P}\u00052d*\rw\u0007fgEW/M4\u0007";
      n[24] = "g\u0014\u0006p}\u0004#^SqL\u001e6X_u ,g\u001f\u0003-t{bN]qu\u001c1\\\u0001qLG$\u001aP*s\u0001kFU\u0012";
      n[25] = "vZ3q0)*\f`t^\u001c\u0000\u007f\u0002Y^k\"Y8x'7t\n=";
      n[26] = "\u0006'K:v}[|\u00134\u0014yTd ;}rgq\u001e+y\u0016\u0004~\u0018,y)^sB'\u0014";
      n[27] = ":\t$GD\u00176N3(PB:\u0019U\u0013DC;\u001b,O\u0012\u0010>ulBILe\u0012?P\u0015L\\O5RAO3\u0015m\u0018\u0013/";
      n[28] = "2n%\u00174+n8v\u0012Z\r@[\u000f1\u001c\u001d\t:&\u001c=<pfpO8";
      n[29] = "Iu\u000b*&~\u0015#X/HF4T Msh\u001e}\t4/>Mx";
      n[30] = "\u0010M\u001a^_BU\u001f\u001dC&\u0012HB\u001aHqF\u0015\u0014@\u001c&EKK\u0004]\u0018\u0000\u0019L\u0019";
      n[31] = "\u0003\u007f\u0007l\u001a-\u000f8\u0010\u0003\u000ex\u0003ov8\u001ay\u0002m\u000fdL*\u0007\u0003Oi\u0017v\\d\u001c{Kve:\u001ca\u0016,\u0002i\u000e=\u0016\u0015Y;\u0019z\b.Y?\u0010au/\u0005y\u001cc\u001au]3N\u0003";
      n[32] = "HL|\r\u001b-D\u000bkb\u000fxH\\\rY\u001byI^t\u0005M*L04\b\u0016v\u0017Wg\u001aJv.\f=[\u0016$QHw\u000e\u0017\u0015\u0014Pw\b\u0014zN\b=Zt";
      n[33] = "-X\u0003\u0001\u00121!\u001f\u0014n\u0016i\"XrRM0)\u0015\r\u0016\u0007e($H\u000e\u0007c+K\u0012VM1K";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = n[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(o[var4]);
            n[var4] = var5;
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
      Object var5 = n[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = o[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               n[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     n[var4] = var13;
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
               var12 = f(847662878014108L, 0L);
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
      Object var5 = n[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = o[var4];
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
               n[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(847662878014108L, 0L);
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
                     n[var4] = var19;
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
               var23 = f(847662878014108L, 0L);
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
         if (var8 != 'L' && var8 != 'b' && var8 != 'e' && var8 != 'H') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'd') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 222) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'L') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'b') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'e') {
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

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/system/INotificationManager" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
