package org.rusherhack.core.event.type;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.event.stage.IStageable;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class Event implements IStageable {
   private Stage ɴ;
   private static Setting[] џ;
   private static final long c = C_D10D50.a(8304571985357312960L, 7199636018695195820L, MethodHandles.lookup().lookupClass()).a(224913826296090L);
   private static final Object[] f = new Object[10];
   private static final String[] h = new String[10];

   public void setStage(Stage var1) {
      long var2 = c ^ 131539022923037L;
      long var10002 = 8947847430423580153L;
      this.ɴ = var1;
   }

   public Event(Stage var1) {
      long var2 = c ^ 25065466606453L;
      super();
      long var10002 = -8483300952822121583L;
      this.ɴ = var1;
   }

   public Stage getPreferredStage() {
      long var1 = c ^ 9879096878079L;
      long var10000 = 6543518541564014989L;
      return Stage.ON;
   }

   @Override
   public Stage getStage() {
      long var1 = c ^ 7659313769729L;
      long var10001 = 1455034870917719525L;
      return this.ɴ;
   }

   public Event() {
      long var1 = c ^ 15580417157869L;
      super();
      long var10001 = -3180322374676416353L;
      long var10002 = -3180286405246148087L;
      this.ɴ = Stage.ON;
   }

   public static void Օ(Setting[] var0) {
      џ = var0;
   }

   public static Setting[] Ɂ() {
      return џ;
   }

   static {
      long var0 = c ^ 32844046174554L;
      a();
      long var10000 = -5734800223828603938L;
      if (Ɂ() == null) {
         a<"à">(new Setting[2], -5734873930322910736L, var0);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (h[var4] != null) {
         return var4;
      } else {
         Object var5 = f[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 27;
               case 1 -> 22;
               case 2 -> 16;
               case 3 -> 44;
               case 4 -> 10;
               case 5 -> 63;
               case 6 -> 46;
               case 7 -> 9;
               case 8 -> 5;
               case 9 -> 13;
               case 10 -> 50;
               case 11 -> 52;
               case 12 -> 29;
               case 13 -> 43;
               case 14 -> 35;
               case 15 -> 53;
               case 16 -> 32;
               case 17 -> 36;
               case 18 -> 12;
               case 19 -> 14;
               case 20 -> 0;
               case 21 -> 45;
               case 22 -> 54;
               case 23 -> 62;
               case 24 -> 28;
               case 25 -> 42;
               case 26 -> 57;
               case 27 -> 40;
               case 28 -> 15;
               case 29 -> 23;
               case 30 -> 20;
               case 31 -> 21;
               case 32 -> 18;
               case 33 -> 24;
               case 34 -> 47;
               case 35 -> 39;
               case 36 -> 11;
               case 37 -> 51;
               case 38 -> 49;
               case 39 -> 26;
               case 40 -> 8;
               case 41 -> 2;
               case 42 -> 48;
               case 43 -> 25;
               case 44 -> 31;
               case 45 -> 41;
               case 46 -> 60;
               case 47 -> 59;
               case 48 -> 17;
               case 49 -> 34;
               case 50 -> 33;
               case 51 -> 7;
               case 52 -> 3;
               case 53 -> 38;
               case 54 -> 37;
               case 55 -> 6;
               case 56 -> 61;
               case 57 -> 1;
               case 58 -> 19;
               case 59 -> 30;
               case 60 -> 58;
               case 61 -> 4;
               case 62 -> 55;
               default -> 56;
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

            h[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      f[0] = "J-=@\u0001\u0015V7?\u001c\u001b\u0001F4t\r\u001c\u0012@q?\u0018\u0016\u000eQq.\u0017\u0003\u0005\u000b\u001a,\u000b\u001d\u0014";
      f[1] = "\r\u0006\u001eh\u0016e$?\u0002r\u00149>+\u0012q_(98\u00144\u0002.\">\u0018t\u0016e\u0005/\u0005n\u0018%1q";
      f[2] = "/@L\\me\u0006yPFo9\u001cm@E$(\u001b~F\u0000y.\u0000xJ@me'iWZc%\u00137";
      f[3] = void.class;
      h[3] = "java/lang/Void";
      f[4] = "6\u0015ZpD2*\u000fX,^&:\f\u0013=Y5<IX(S)-IN*W <In*W <";
      f[5] = "b\u0016rSx\u000bi\u0019c\u001c\u0019\u0005b\u0012gF";
      f[6] = "!8]!`}\u007f4\u0015\u0011ȑ\u0007%9_+?d`#\u001c(X";
      f[7] = "\u0002\u0000h~2\u0005\\\f N\u0557\u007f\u0006\u0001jtm\u001cC\u001b)w\nE\u0004\\j54\u0000B\u0005(N";
      f[8] = "\u0002Hw\u0000n#\\D?0ȪY\u0005Q9S* G\u001e;\u000f";
      f[9] = "\u0011\u000f\tyBQS@\u000b%>omp\re\u0000KW\tO*\u0002\u0017";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4]);
            f[var4] = var5;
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = h[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               f[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     f[var4] = var13;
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
               var12 = b(418814125798908L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = h[var4];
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
               f[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(418814125798908L, 0L);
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
                     f[var4] = var19;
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
               var23 = b(418814125798908L, 0L);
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
         if (var8 != 216 && var8 != 211 && var8 != 'I' && var8 != 'i') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'U') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 224) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 216) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 211) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'I') {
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
         throw new RuntimeException("org/rusherhack/core/event/type/Event" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
