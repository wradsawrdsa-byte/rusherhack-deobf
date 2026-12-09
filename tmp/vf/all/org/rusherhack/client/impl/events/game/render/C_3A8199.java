package org.rusherhack.client.impl.events.game.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_332;
import net.minecraft.class_303.class_7590;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.local.LocalAccess;

public final class C_3A8199 extends EventCancellable {
   private int ґ;
   private final class_332 ć;
   private int Ҷ;
   private final class_7590 ķ;
   private int ǉ;
   private int ԇ;
   private int Ձ;
   private static final long a = C_D10D50.a(-1981014274193703186L, -8130907278287220084L, MethodHandles.lookup().lookupClass()).a(194777092388921L);
   private static final Object[] b = new Object[12];
   private static final String[] e = new String[12];

   public int Ж() {
      long var1 = a ^ 60148087715554L;
      long var10001 = -2095912310411091681L;
      return this.ǉ;
   }

   public void Α(int var1) {
      long var2 = a ^ 30273362842788L;
      long var10002 = -4563020050822686572L;
      this.ґ = var1;
   }

   public int ӧ() {
      long var1 = a ^ 6271025833476L;
      long var10001 = 8218874050969080028L;
      return this.Ҷ;
   }

   public void Ȥ(int var1) {
      long var2 = a ^ 67615253705066L;
      long var10002 = -6529699317406538089L;
      this.ǉ = var1;
   }

   public class_332 é() {
      long var1 = a ^ 111355894291232L;
      long var10001 = -3519434713474888920L;
      return this.ć;
   }

   public int Ϙ() {
      long var1 = a ^ 123961957145517L;
      long var10001 = -3484222304415082595L;
      return this.ґ;
   }

   public C_3A8199(class_7590 var1, class_332 var2, int var3, int var4, int var5, int var6, int var7) {
      long var8 = a ^ 86097028150917L;
      super();
      this.ķ = var1;
      this.ć = var2;
      long var10010 = 7101589235505486484L;
      this.ԇ = var3;
      long var10008 = 7101849290833508171L;
      this.Ձ = var4;
      long var10006 = 7101526483573947061L;
      this.ґ = var5;
      long var10004 = 7101800725116985720L;
      this.ǉ = var6;
      long var10002 = 7101619836244131933L;
      this.Ҷ = var7;
   }

   public void Ţ(int var1) {
      long var2 = a ^ 22478175369401L;
      long var10002 = 7832427855238401633L;
      this.Ҷ = var1;
   }

   public void A(int var1) {
      long var2 = a ^ 109479734991074L;
      long var10002 = -3680914152802781965L;
      this.ԇ = var1;
   }

   public void Ɵ(int var1) {
      long var2 = a ^ 109846235647451L;
      long var10002 = 1860263603100306453L;
      this.Ձ = var1;
   }

   public class_7590 ϕ() {
      long var1 = a ^ 48336818191185L;
      long var10001 = -5811262726136247745L;
      return this.ķ;
   }

   public int ƥ() {
      long var1 = a ^ 102314983186672L;
      long var10001 = 8428762167833513185L;
      return this.ԇ;
   }

   public int Ћ() {
      long var1 = a ^ 114864801746340L;
      long var10001 = -7372409651611153302L;
      return this.Ձ;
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
               case 0 -> 28;
               case 1 -> 14;
               case 2 -> 44;
               case 3 -> 21;
               case 4 -> 51;
               case 5 -> 18;
               case 6 -> 9;
               case 7 -> 49;
               case 8 -> 33;
               case 9 -> 23;
               case 10 -> 24;
               case 11 -> 55;
               case 12 -> 37;
               case 13 -> 3;
               case 14 -> 41;
               case 15 -> 16;
               case 16 -> 57;
               case 17 -> 12;
               case 18 -> 59;
               case 19 -> 36;
               case 20 -> 25;
               case 21 -> 2;
               case 22 -> 26;
               case 23 -> 27;
               case 24 -> 35;
               case 25 -> 48;
               case 26 -> 53;
               case 27 -> 34;
               case 28 -> 40;
               case 29 -> 45;
               case 30 -> 52;
               case 31 -> 42;
               case 32 -> 62;
               case 33 -> 11;
               case 34 -> 38;
               case 35 -> 32;
               case 36 -> 63;
               case 37 -> 61;
               case 38 -> 19;
               case 39 -> 43;
               case 40 -> 8;
               case 41 -> 56;
               case 42 -> 0;
               case 43 -> 46;
               case 44 -> 39;
               case 45 -> 7;
               case 46 -> 17;
               case 47 -> 1;
               case 48 -> 20;
               case 49 -> 31;
               case 50 -> 15;
               case 51 -> 50;
               case 52 -> 58;
               case 53 -> 13;
               case 54 -> 4;
               case 55 -> 29;
               case 56 -> 22;
               case 57 -> 6;
               case 58 -> 47;
               case 59 -> 10;
               case 60 -> 30;
               case 61 -> 60;
               case 62 -> 54;
               default -> 5;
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
      b[0] = "wZ\u0014io\u001dk@\u00165u\t{C]$q\u0001}F\u0007it\u0005hD]\"k\rv\\\u0000iz\tuM]5x\u0006|M\u0001iԚ";
      b[1] = int.class;
      e[1] = "java/lang/Integer";
      b[2] = "[SXC\"=[SO\u001f.2A\u0018O\u0001.'Fi\u001f]|pVZM\u001e<\u000b\u0002\u0003\u0015]";
      b[3] = "sZpkcssZg7o|i\u0011g)oin`7v<";
      b[4] = "M1:8\u001dsF>+w|}M5/-";
      b[5] = "j\u0014>\u000eX\u0000m\u0015,3ũom\u001a4K\u0019^nE)S";
      b[6] = ":t\u0005;\u001fU=u\u0017\u0006Ҹ:|\"WxMT;$\t";
      b[7] = "\u001a\u0016\tQPi\u001d\u0017\u001blա\u0006\\@[\u0012\u0002h\u001bF\u0005";
      b[8] = "\"q\nX\u001fR%p\u0018eҟ=d'X\u001bMS#!\u0006";
      b[9] = "w\u0013\u0010}\u0019+p\u0012\u0002@ĘDs^F$E!zA\u0002?";
      b[10] = "#FLPo!$G^mƐNe\u0010\u001e\u0013= \"\u0016@";
      b[11] = ":\b6LGj=\t$q\u0530\u0005|^d\u000f\u0015k;X:";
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
               var12 = j(333085189354838L, 0L);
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
               var23 = j(333085189354838L, 0L);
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
               var23 = j(333085189354838L, 0L);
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
         if (var8 != 170 && var8 != 162 && var8 != 'e' && var8 != 205) {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'f') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'V') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 170) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 162) {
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
         throw new RuntimeException("org/rusherhack/client/impl/events/game/render/C_3A8199" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
