package org.rusherhack.client.api.events.player;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_243;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.local.LocalAccess;

public class EventMove extends EventCancellable {
   private double ʐ;
   private double ŝ;
   private double B;
   private static String ѿ;
   private static final long a = C_D10D50.a(-7796426314507117248L, 5397681329688782805L, MethodHandles.lookup().lookupClass()).a(225666044015854L);
   private static final Object[] e = new Object[18];
   private static final String[] i = new String[18];

   public double getX() {
      long var1 = a ^ 46745167102814L;
      long var10001 = 4542147752653757931L;
      return this.ʐ;
   }

   public void setY(double var1) {
      long var3 = a ^ 14177293554361L;
      long var10002 = 7993180468083894021L;
      this.B = var1;
   }

   public class_243 getMotion() {
      long var1 = a ^ 96479658355136L;
      long var10003 = 1555587316021671797L;
      long var10004 = 1554903036167675004L;
      long var10005 = 1555259609921603361L;
      return new class_243(this.ʐ, this.B, this.ŝ);
   }

   public void setX(double var1) {
      long var3 = a ^ 9582162799408L;
      long var10002 = 6297951357999019397L;
      this.ʐ = var1;
   }

   public void setMotion(class_243 var1) {
      long var2 = a ^ 130792984149152L;
      long var10002 = 4680705805951427395L;
      long var10003 = 4680485853334368190L;
      long var10004 = 4680514666712536411L;
      var10004 = 4680160648313590434L;
      this.setMotion(var1.field_1352, var1.field_1351, var1.field_1350);
   }

   public EventMove(class_243 var1) {
      long var2 = a ^ 126852630766630L;
      super();
      long var10002 = 6374014968033460633L;
      this.setMotion(var1);
   }

   public double getZ() {
      long var1 = a ^ 57608243213283L;
      long var10001 = -3479585159739663102L;
      return this.ŝ;
   }

   public void setMotion(double var1, double var3, double var5) {
      long var7 = a ^ 5814517925102L;
      long var10006 = 4087259218692151899L;
      this.ʐ = var1;
      long var10004 = 4087705935864557906L;
      this.B = var3;
      long var10002 = 4087921107349727759L;
      this.ŝ = var5;
   }

   public void setZ(double var1) {
      long var3 = a ^ 6411569115856L;
      long var10002 = 1046301912031091761L;
      this.ŝ = var1;
   }

   public double getY() {
      long var1 = a ^ 116997942672500L;
      long var10001 = 4620725951339104712L;
      return this.B;
   }

   @Override
   public Stage getPreferredStage() {
      long var1 = a ^ 124170611910298L;
      long var10000 = 6543676989938313673L;
      return Stage.PRE;
   }

   public static void x(String var0) {
      ѿ = var0;
   }

   public static String Ý() {
      return ѿ;
   }

   static {
      long var0 = a ^ 93273658385567L;
      c();
      long var10000 = -2825260485592427626L;
      if (Ý() != null) {
         long var10001 = -2824920135683693702L;
         x("LDlXFb");
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      } else {
         Object var5 = e[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 12;
               case 1 -> 38;
               case 2 -> 52;
               case 3 -> 37;
               case 4 -> 42;
               case 5 -> 14;
               case 6 -> 6;
               case 7 -> 40;
               case 8 -> 59;
               case 9 -> 54;
               case 10 -> 44;
               case 11 -> 2;
               case 12 -> 34;
               case 13 -> 60;
               case 14 -> 48;
               case 15 -> 33;
               case 16 -> 63;
               case 17 -> 62;
               case 18 -> 31;
               case 19 -> 0;
               case 20 -> 36;
               case 21 -> 58;
               case 22 -> 46;
               case 23 -> 23;
               case 24 -> 55;
               case 25 -> 29;
               case 26 -> 1;
               case 27 -> 61;
               case 28 -> 4;
               case 29 -> 53;
               case 30 -> 26;
               case 31 -> 43;
               case 32 -> 32;
               case 33 -> 28;
               case 34 -> 27;
               case 35 -> 19;
               case 36 -> 24;
               case 37 -> 5;
               case 38 -> 57;
               case 39 -> 50;
               case 40 -> 11;
               case 41 -> 15;
               case 42 -> 35;
               case 43 -> 17;
               case 44 -> 13;
               case 45 -> 30;
               case 46 -> 16;
               case 47 -> 45;
               case 48 -> 8;
               case 49 -> 49;
               case 50 -> 21;
               case 51 -> 7;
               case 52 -> 10;
               case 53 -> 22;
               case 54 -> 18;
               case 55 -> 41;
               case 56 -> 39;
               case 57 -> 25;
               case 58 -> 47;
               case 59 -> 51;
               case 60 -> 3;
               case 61 -> 56;
               case 62 -> 9;
               default -> 20;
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

            i[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      e[0] = "@+\"fXr\\1 :BfL2k+FnJ71fKwFw >Oi[*k8FfV<7foqJ71\u0005EqJ";
      e[1] = double.class;
      i[1] = "java/lang/Double";
      e[2] = "tG\u0005g+[tG\u0012;'Tn\f\u0012%'Ai}C}u";
      e[3] = void.class;
      i[3] = "java/lang/Void";
      e[4] = "\u0000[]\u0013\u0001#\u000bTL\\|;\u0018SE\u0015";
      e[5] = "b\u00107#M9~\n5\u007fW-n\t~nP>hL5{Z\"yL#y^+hL\u0003y^+h";
      e[6] = "\u001cy'O{'\u0017v6\u0000\u001a)\u001c}2Z";
      e[7] = "\u0015s?PK}\f :\"ʿDEp&\u001f\u001c#\u00060=\u0013";
      e[8] = "KHg\u0018`$R\u001bbjř\u001d\u001bK~W7zX\u000be[";
      e[9] = "{Kr\u0007)W8T8BOR#[&V\u0018\u0005y\u000bx:v\u00072\u000by]5G)\u0007";
      e[10] = "|<\u001b\u0018>\u0013:4\r\u0006Q'\u001d\u0000aY \u0005=\"\r\u001f(\u0013#";
      e[11] = "Yw\"/wj@$']ÎS\u000b#;1t*V06b\u001b";
      e[12] = "\u000f\u0018o;>XL\u0007%~X]W\b;j\u000f\n\rXf\u0006a\bFXda\"H]T";
      e[13] = "J(L]\u001d`S{I/;Y\u001a+U\u0012J>YkN\u001e";
      e[14] = ",\\|\u001b?'5\u000fyi#\u001e~\be\u0005<g#\u001bhVS$ _~\u0007i/:\nmi";
      e[15] = "B\u0018S\fy{\u0001\u0007\u0019I\u001f~\u001a\b\u0007]H)@X[1&+\u000bXXVek\u0010T";
      e[16] = "B3\u0017\tg\u0005[`\u0012{pQWN\u0019\u0007j[M\u000bG@{\u0001\u0010l\u0004\u0000`\r+2E\u000b6\u0007Lq\u0005\u0010:<\u00120\u000eF0[Qp\u0015J\u000b\u0006N0\u0015\u00151\rTe\u0006{";
      e[17] = "\\S\u0011.KUE\u0000\u0014\\\\\u0001I.\u001f F\u000bSkA!\u0017QS\u0000\u0002>]\u00145Q\u001dgL\u0002\u000fZ\u00072_l";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4]);
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               e[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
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
               var12 = j(480088994036201L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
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
               e[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j(480088994036201L, 0L);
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
               var23 = j(480088994036201L, 0L);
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
         if (var8 != 'H' && var8 != 'P' && var8 != 227 && var8 != 214) {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 220) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 's') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'H') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'P') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 227) {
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
         throw new RuntimeException("org/rusherhack/client/api/events/player/EventMove" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
