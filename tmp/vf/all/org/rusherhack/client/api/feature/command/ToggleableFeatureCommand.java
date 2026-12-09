package org.rusherhack.client.api.feature.command;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.interfaces.IToggleable;
import org.rusherhack.local.LocalAccess;

public class ToggleableFeatureCommand extends FeatureCommand {
   private static final long c = C_D10D50.a(3827627358816791376L, -1387282748827255231L, MethodHandles.lookup().lookupClass()).a(158548776598463L);
   private static final String[] j;
   private static final String[] k;
   private static final Map l = new HashMap(13);
   private static final Object[] y = new Object[17];
   private static final String[] z = new String[17];

   @CommandExecutor
   private String ʙ() {
      long var1 = c ^ 31400547444460L;
      long var10000 = -359841194207965911L;
      String var3 = Command.Ӌ();
      long var10001 = -359870574346805393L;
      IFeatureConfigurable var7;
      IFeatureConfigurable var8 = var7 = this.getFeature();

      label22: {
         label21: {
            try {
               if (var3 == null) {
                  break label21;
               }

               if (var8 instanceof IToggleable) {
                  break label22;
               }
            } catch (class_151 var6) {
               var10001 = -360079447877952529L;
               throw d(var6);
            }

            var8 = var7;
         }

         var10001 = -358521022554151002L;
         String var10 = var8.getName();
         short var15 = 18556;
         long var18 = 76493931071791459L ^ var1;
         short var19 = 15460;
         long var21 = 464306251342058873L ^ var1;
         return "Feature " + var10 + " is not toggleable";
      }

      IToggleable var5 = (IToggleable)var7;
      long var10002 = -360006302598002482L;
      var5.toggle();
      var10001 = -358521022554151002L;
      String var9 = var7.getName();
      var10002 = -359780728521337158L;
      boolean var13 = var5.isToggled();
      short var17 = 28792;
      long var10003 = 3050277933104191846L ^ var1;
      short var20 = 3839;
      long var10004 = 7379897951117256675L ^ var1;
      return "Toggled " + var9 + " to " + var13;
   }

   public ToggleableFeatureCommand(IFeatureConfigurable var1) {
      super(var1);
   }

   static {
      f();
      long var0 = c ^ 117402345332362L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[4];
      int var7 = 0;
      String var6 = "£'ô£[\u0015täJ\u0013\u0011´¨\u0099¡¯\u0013´Ð\u0088m\b²ØÄ%\u0093Äòâw\f\u0018q\u008b0ôFx\u009b\"àîE\u0099ÑÏ6Ü$\u000e\u008d ¸Ñ´ç";
      int var8 = "£'ô£[\u0015täJ\u0013\u0011´¨\u0099¡¯\u0013´Ð\u0088m\b²ØÄ%\u0093Äòâw\f\u0018q\u008b0ôFx\u009b\"àîE\u0099ÑÏ6Ü$\u000e\u008d ¸Ñ´ç".length();
      char var5 = ' ';
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = c(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     j = var9;
                     k = new String[4];
                     return;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var19;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label27;
                  }

                  var6 = "\u008a\u001a]ô\u008eÕ\u001b°;_ÔdU\u0098æb(èó£IÍ\u009aJï1\u007fþói_\u0080á\\\u008aTÛ\u0007$bO&Ts¶±(l\"â\u0005b\u0090\u0011O\u0097\u0011";
                  var8 = "\u008a\u001a]ô\u008eÕ\u001b°;_ÔdU\u0098æb(èó£IÍ\u009aJï1\u007fþói_\u0080á\\\u008aTÛ\u0007$bO&Ts¶±(l\"â\u0005b\u0090\u0011O\u0097\u0011"
                     .length();
                  var5 = 16;
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

   private static class_151 d(class_151 var0) {
      return var0;
   }

   private static String c(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            char var6 = (char)((char)(var5 & 31) << 6);
            byte var8 = var0[++var4];
            var6 = (char)(var6 | (char)(var8 & 63));
            var3[var1++] = var6;
         } else if (var4 < var2 - 2) {
            char var12 = (char)((char)(var5 & 15) << '\f');
            byte var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63) << 6);
            var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63));
            var3[var1++] = var12;
         }
      }

      return new String(var3, 0, var1);
   }

   private static String b(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 21020;
      if (k[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])l.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               l.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/api/feature/command/ToggleableFeatureCommand", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = j[var5].getBytes("ISO-8859-1");
         k[var5] = c(((Cipher)var4[0]).doFinal(var9));
      }

      return k[var5];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/feature/command/ToggleableFeatureCommand" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int u(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (z[var4] != null) {
         return var4;
      } else {
         Object var5 = y[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 42;
               case 1 -> 5;
               case 2 -> 16;
               case 3 -> 34;
               case 4 -> 19;
               case 5 -> 3;
               case 6 -> 30;
               case 7 -> 45;
               case 8 -> 54;
               case 9 -> 6;
               case 10 -> 40;
               case 11 -> 48;
               case 12 -> 10;
               case 13 -> 63;
               case 14 -> 2;
               case 15 -> 18;
               case 16 -> 12;
               case 17 -> 9;
               case 18 -> 29;
               case 19 -> 58;
               case 20 -> 55;
               case 21 -> 46;
               case 22 -> 38;
               case 23 -> 0;
               case 24 -> 21;
               case 25 -> 43;
               case 26 -> 62;
               case 27 -> 37;
               case 28 -> 20;
               case 29 -> 47;
               case 30 -> 56;
               case 31 -> 31;
               case 32 -> 61;
               case 33 -> 36;
               case 34 -> 1;
               case 35 -> 13;
               case 36 -> 25;
               case 37 -> 50;
               case 38 -> 14;
               case 39 -> 51;
               case 40 -> 28;
               case 41 -> 57;
               case 42 -> 17;
               case 43 -> 49;
               case 44 -> 7;
               case 45 -> 44;
               case 46 -> 52;
               case 47 -> 4;
               case 48 -> 24;
               case 49 -> 59;
               case 50 -> 53;
               case 51 -> 27;
               case 52 -> 32;
               case 53 -> 15;
               case 54 -> 26;
               case 55 -> 8;
               case 56 -> 35;
               case 57 -> 41;
               case 58 -> 22;
               case 59 -> 60;
               case 60 -> 39;
               case 61 -> 11;
               case 62 -> 33;
               default -> 23;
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

            z[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void f() {
      y[0] = "{\u000b/o_\u0019g\u0011-3E\rw\u0012f\"B\u001eqW!/Y\tf\u001f)\"H\u001f:0\u001c.J\u000bx\u001c)#A\t";
      y[1] = void.class;
      z[1] = "java/lang/Void";
      y[2] = "|k$\u0002\u0012:`q&^\b.prmO\f&vw7\u0002\u0001?z7%I\u0001;fk&\u0002\u0003 ~t\"B\u0004aPv.A\u0001!w";
      y[3] = "QQ8++0Z^)dV(IY -";
      y[4] = "vw\u0015tL9jm\u0017(V-zn\\9Q>|+\u001b4J)kc\u00139[?7L<;S)}";
      y[5] = "0i\u000be,m,s\t96y<pB(2q:u\u0018e?h65\n.?l*i\te=w2v\r%:6\u000bt\u000b,2}>y\u0000.\u0018}>o\u00199;[0v\u0001*0|";
      y[6] = "98\u00137\u001d+98\u0004k\u0011$#s\u0004u\u00111$\u0002V,A";
      y[7] = "\u0018\u001a[\u001dm7\u0004\u0000YAw#\u0014\u0003\u0012Ps+\u0012\u0006H\u001d~2\u001eFZV~6\u0002\u001aY\u001d|-\u001a\u0005]]{l1\r]Gj0\u0012+S^r#\u0019\f";
      y[8] = "\u0012%pLO}\u000e?r\u0010Ui\u001e<9\u0001Rz\u0018yq\u0007\\|\b%rLtN\u00186c\u0017Om>8y\u0004To\b%v\u0000Qm";
      y[9] = boolean.class;
      z[9] = "java/lang/Boolean";
      y[10] = "4\u0011A v\u0012?\u001ePo\u0017\u001c4\u0015T5";
      y[11] = ")c+},4~|os\u0012\"\u0012\"-hh0+r4kcN.f$clw~\u007f'h\u0012";
      y[12] = "s\u000ekMbJwD0\u0013\u0001I\"\u0000D\u001ahZ2\u0006gw<A*A:\u000eg_ \u0015\n";
      y[13] = "Q>w+\\v\u000e7-OY}Q;u\"%#\u0006o) H$G2sO";
      y[14] = "E2\u001e\u0001o\u001f\u001a;Dew\bv?\u0017\nr\u001eFXF\u001f*\t@?B\u0019l\u0016*";
      y[15] = "\u0014|\u0004I=`AeFTZӚ-=\u001cV<eB<\u0007@8\u0019";
      y[16] = "7g'e\u001c'tfdg!s`g\u00193Dq\r!:#G`b !5C\u001c";
   }

   private static Class v(long var0, long var2) {
      Class var5 = null;
      int var4 = u(var0, var2);
      Object var6 = y[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(z[var4]);
            y[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field k(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field l(Class var0, String var1, Class var2) {
      Field var3 = k(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = l(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field w(long var0, long var2) {
      int var4 = u(var0, var2);
      Object var5 = y[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = z[var4];
         int var7 = var6.indexOf(8);
         Class var8 = v(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = v(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = k(var12, var10, var11);
            if (var13 != null) {
               y[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = l(var14[var15], var10, var11);
                  if (var13 != null) {
                     y[var4] = var13;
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
               var12 = v(761213369401898L, 0L);
            }
         }
      }
   }

   private static Method k(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method l(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = k(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = l(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method x(long var0, long var2) {
      int var4 = u(var0, var2);
      Object var5 = y[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = z[var4];
         int var7 = var6.indexOf(8);
         Class var8 = v(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = v(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = k(var23, var10, var15, var13, var14);
            if (var26 != null) {
               y[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = v(761213369401898L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = l(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     y[var4] = var19;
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
               var23 = v(761213369401898L, 0L);
            }
         }
      }
   }

   private static MethodHandle f(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 246 && var8 != 'y' && var8 != 216 && var8 != 248) {
            var11 = x(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 162) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'L') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = w(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 246) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'y') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 216) {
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

   private static Object f(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = f(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite i(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("f".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/feature/command/ToggleableFeatureCommand" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
