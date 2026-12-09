package org.rusherhack.client.api.events.player;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_241;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.local.LocalAccess;

public final class EventTravel extends Event {
   private float ʆ;
   private float Ŵ;
   private final EventTravel$Action g;
   private static final long a = C_D10D50.a(-4532782292805059820L, 2694132622665406758L, MethodHandles.lookup().lookupClass()).a(55201836476367L);
   private static final Object[] b = new Object[12];
   private static final String[] d = new String[12];

   public class_241 getRotationVector() {
      long var1 = a ^ 20013695329959L;
      long var10004 = -8170700764513982636L;
      var10004 = -8171539210041359560L;
      return new class_241(this.ʆ, this.Ŵ);
   }

   public float getYaw() {
      long var1 = a ^ 128416435250329L;
      long var10001 = 5523307166028382470L;
      return this.Ŵ;
   }

   public EventTravel(class_241 var1, EventTravel$Action var2) {
      long var3 = a ^ 51384884263509L;
      super();
      long var10006 = 1327059447348214853L;
      var10006 = 1327120336406814666L;
      this.Ŵ = var1.field_1342;
      long var10004 = 1326961965664063680L;
      var10004 = 1326849374169807782L;
      this.ʆ = var1.field_1343;
      this.g = var2;
   }

   public EventTravel$Action getAction() {
      long var1 = a ^ 123814402844960L;
      long var10001 = 80913616122316159L;
      return this.g;
   }

   public void setYaw(float var1) {
      long var2 = a ^ 120015574955648L;
      long var10002 = -7007702765450685665L;
      this.Ŵ = var1;
   }

   @Override
   public Stage getPreferredStage() {
      long var1 = a ^ 6036719907568L;
      long var10000 = 6542813829314210014L;
      return Stage.PRE;
   }

   public void setPitch(float var1) {
      long var2 = a ^ 39510693479918L;
      long var10002 = 7913641677393970205L;
      this.ʆ = var1;
   }

   public float getPitch() {
      long var1 = a ^ 17568835440536L;
      long var10001 = -1755054510299885973L;
      return this.ʆ;
   }

   static {
      b();
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (d[var4] != null) {
         return var4;
      } else {
         Object var5 = b[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 2;
               case 1 -> 33;
               case 2 -> 6;
               case 3 -> 4;
               case 4 -> 13;
               case 5 -> 29;
               case 6 -> 48;
               case 7 -> 61;
               case 8 -> 39;
               case 9 -> 44;
               case 10 -> 63;
               case 11 -> 7;
               case 12 -> 27;
               case 13 -> 62;
               case 14 -> 40;
               case 15 -> 51;
               case 16 -> 15;
               case 17 -> 3;
               case 18 -> 0;
               case 19 -> 12;
               case 20 -> 43;
               case 21 -> 25;
               case 22 -> 52;
               case 23 -> 50;
               case 24 -> 32;
               case 25 -> 10;
               case 26 -> 11;
               case 27 -> 47;
               case 28 -> 21;
               case 29 -> 19;
               case 30 -> 20;
               case 31 -> 5;
               case 32 -> 1;
               case 33 -> 57;
               case 34 -> 16;
               case 35 -> 46;
               case 36 -> 37;
               case 37 -> 56;
               case 38 -> 35;
               case 39 -> 30;
               case 40 -> 28;
               case 41 -> 24;
               case 42 -> 60;
               case 43 -> 8;
               case 44 -> 36;
               case 45 -> 9;
               case 46 -> 49;
               case 47 -> 58;
               case 48 -> 34;
               case 49 -> 14;
               case 50 -> 55;
               case 51 -> 17;
               case 52 -> 22;
               case 53 -> 59;
               case 54 -> 18;
               case 55 -> 38;
               case 56 -> 26;
               case 57 -> 42;
               case 58 -> 53;
               case 59 -> 31;
               case 60 -> 23;
               case 61 -> 45;
               case 62 -> 41;
               default -> 54;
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

            d[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      b[0] = "UL\u0002#\u001cwIV\u0000\u007f\u0006cYUKn\u0002k_P\u0011#\u000frS\u0010\u0000{\u000blNMK}\u0002cC[\u0017#+t_P\u0011Y\u001ccL[\t";
      b[1] = float.class;
      d[1] = "java/lang/Float";
      b[2] = "HILo7\nTSN3-\u001eDP\u0005\"*\rB\u0015N7 \u0011S\u0015X5$\u0018B\u0015x5$\u0018B";
      b[3] = "\u000br\u0004\u001f\u0002\"\u000br\u0013C\u000e-\u00119\u0013]\u000e8\u0016HB\u0005^";
      b[4] = "A\u0010K\u0010\u0002`]\nIL\u0018tM\t\u0002]\u001c|K\fX\u0010\u0011eGLIH\u0015{Z\u0011\u0002N\u001ctW\u0007^\u00105cK\fXj\u0002tX\u0007@\u001a1vZ\u000bCP";
      b[5] = "*]Ruo\u001a!RC:\u000e\u0014*YG`";
      b[6] = "S3#iibY'q\nʟ\u001c\u001a6*;+|\u0011=1";
      b[7] = "j|81z\u001f!l4<J!\tQ_k*\u001e0,9 :\u0012=";
      b[8] = "\u001a \u0013\u0004TvB#U\u001blaA,\u000e\u0014;6\u001b}Qx\u001euKpP\u0018\u0015~P";
      b[9] = "\u000f\u0007|&s+\u0005\u0013.EdU\u000fCl?r.\t\u0004#(";
      b[10] = "\fO\u001d\u0016bo\u0006[OuŦ\u0011EJ\u0014D qNA\u000f";
      b[11] = "\u001c(nN\u0016\u0006D+(Q.\u0011G$s^yF\u001du-2\\\u0005Mx-RW\u000eV";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4]);
            b[var4] = var5;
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = d[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               b[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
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
               var12 = f(376914915847439L, 0L);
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = d[var4];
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
               b[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(376914915847439L, 0L);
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
               var23 = f(376914915847439L, 0L);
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
         if (var8 != 204 && var8 != 'x' && var8 != 'T' && var8 != 248) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'F') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 198) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 204) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'x') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'T') {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/events/player/EventTravel" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
