package org.rusherhack.client.api.events.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_332;
import net.minecraft.class_437;
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.local.LocalAccess;

public final class EventRenderScreen extends EventCancellable {
   private final class_437 Ϙ;
   private int ϕ;
   private final class_332 ϩ;
   private int Ȟ;
   private final float ɲ;
   private static final long a = C_D10D50.a(-1000017465437905997L, 1479918333338155654L, MethodHandles.lookup().lookupClass()).a(35960203558163L);
   private static final Object[] b = new Object[15];
   private static final String[] e = new String[15];

   public int getMouseX() {
      long var1 = a ^ 68287640745974L;
      long var10001 = -7949574513769778410L;
      return this.ϕ;
   }

   public class_437 getScreen() {
      long var1 = a ^ 55124670371539L;
      long var10001 = 8109257014590802074L;
      return this.Ϙ;
   }

   public int getMouseY() {
      long var1 = a ^ 76315277890246L;
      long var10001 = -5432189691222745502L;
      return this.Ȟ;
   }

   @Override
   public Stage getPreferredStage() {
      long var1 = a ^ 61087228656789L;
      long var10000 = 6543221487710144466L;
      return Stage.POST;
   }

   public void setMouseX(int var1) {
      long var2 = a ^ 35457896346903L;
      long var10002 = -3221078421102546441L;
      this.ϕ = var1;
   }

   public class_332 getGraphics() {
      long var1 = a ^ 124867675313896L;
      long var10001 = 8121007113421270672L;
      return this.ϩ;
   }

   public Matrix3x2fStack getMatrixStack() {
      long var1 = a ^ 132083383932498L;
      long var10001 = 3461461896621026858L;
      var10001 = 3461151752707620604L;
      return this.ϩ.method_51448();
   }

   public void setMouseY(int var1) {
      long var2 = a ^ 29291777761353L;
      long var10002 = 437873415595273453L;
      this.Ȟ = var1;
   }

   public EventRenderScreen(class_437 var1, class_332 var2, int var3, int var4, float var5) {
      long var6 = a ^ 74705545560227L;
      super();
      this.Ϙ = var1;
      this.ϩ = var2;
      long var10006 = -6415362327997004733L;
      this.ϕ = var3;
      long var10004 = -6414820386266477561L;
      this.Ȟ = var4;
      this.ɲ = var5;
   }

   public float getPartialTick() {
      long var1 = a ^ 61146126229713L;
      long var10001 = 471541064122385530L;
      return this.ɲ;
   }

   @Override
   public Stage getStage() {
      return super.getStage();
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
               case 0 -> 51;
               case 1 -> 52;
               case 2 -> 62;
               case 3 -> 36;
               case 4 -> 53;
               case 5 -> 50;
               case 6 -> 17;
               case 7 -> 55;
               case 8 -> 54;
               case 9 -> 61;
               case 10 -> 32;
               case 11 -> 10;
               case 12 -> 56;
               case 13 -> 49;
               case 14 -> 34;
               case 15 -> 13;
               case 16 -> 16;
               case 17 -> 20;
               case 18 -> 33;
               case 19 -> 35;
               case 20 -> 59;
               case 21 -> 27;
               case 22 -> 24;
               case 23 -> 25;
               case 24 -> 26;
               case 25 -> 4;
               case 26 -> 28;
               case 27 -> 1;
               case 28 -> 45;
               case 29 -> 2;
               case 30 -> 15;
               case 31 -> 21;
               case 32 -> 11;
               case 33 -> 7;
               case 34 -> 31;
               case 35 -> 58;
               case 36 -> 40;
               case 37 -> 37;
               case 38 -> 60;
               case 39 -> 42;
               case 40 -> 6;
               case 41 -> 47;
               case 42 -> 23;
               case 43 -> 29;
               case 44 -> 48;
               case 45 -> 46;
               case 46 -> 0;
               case 47 -> 14;
               case 48 -> 3;
               case 49 -> 44;
               case 50 -> 19;
               case 51 -> 8;
               case 52 -> 41;
               case 53 -> 38;
               case 54 -> 5;
               case 55 -> 18;
               case 56 -> 12;
               case 57 -> 43;
               case 58 -> 57;
               case 59 -> 22;
               case 60 -> 9;
               case 61 -> 30;
               case 62 -> 39;
               default -> 63;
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
      b[0] = "G=O\u0005Pg['MYJsK$\u0006HN{M!\\\u0005CbAaM]G|\\<\u0006YG|L*Z\u0005gdM!\\yG|L*ZxA`M*F";
      b[1] = int.class;
      e[1] = "java/lang/Integer";
      b[2] = "V\u0007Q(<aV\u0007Ft0nLLFj0{K=\u00165c";
      b[3] = "O[P\u0000^AME\u0019cUZR@O\u001dL\u001cFzCOWE";
      b[4] = float.class;
      e[4] = "java/lang/Float";
      b[5] = ":Wo3CS:WxoO\\ \u001cxqOI'm/.\u0019";
      b[6] = "\u0018J\"p\u001dU\u0004P ,\u0007A\u0014Sk=\u0000R\u0012\u0016 (\nN\u0003\u00166*\u000eG\u0012\u0016\u0016*\u000eG\u0012";
      b[7] = "V\rT*~\u0010]\u0002Ee\u001f\u001eV\tA?";
      b[8] = "+N=\u0010\u000b\u000bqMztȊn,I}\u0017O\u0007wN|\u0016";
      b[9] = "-\u0018SB\u0005#rLD\u001et8y\tKB\u0018\n)L\u0017\u0019D].\u0018@Z\u0014=o\u000bDJt";
      b[10] = "\u0016Qy\b2\u000fLR>lΙj\u0011E?\u0001-[T]yQ";
      b[11] = "D\u000bQ\u0015?\u001e\u001e\b\u0016qɒ{A\f\u0003A;A@\u001f\u0007K";
      b[12] = "\\~iEbi\u0006}.!τ\fYy;\u0011f6Xj?\u001b";
      b[13] = "V(>by\u000f\u0015.55\u001f,-\u001a\u0013X#\u001d\u001b{)#`\u001b\u0010,";
      b[14] = "u[\u0018j~\u001c/X_\u000eϤypZXit\u0007/\u000eO5";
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
               var12 = j(547760087837829L, 0L);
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
               var23 = j(547760087837829L, 0L);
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
               var23 = j(547760087837829L, 0L);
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
         if (var8 != 'C' && var8 != 164 && var8 != 'r' && var8 != 231) {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'N') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'B') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'C') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 164) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'r') {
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
         throw new RuntimeException("org/rusherhack/client/api/events/render/EventRenderScreen" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
