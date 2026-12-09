package org.rusherhack.client.api.render.graphic;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.client.impl.render.C_B3684F;
import org.rusherhack.local.LocalAccess;

public abstract class AbstractGraphic implements IGraphic {
   private final int ɻ;
   private final int ռ;
   private final int ɒ;
   private final byte[] ű;
   private final int Ǜ;
   private static boolean ɂ;
   private static final long a = C_D10D50.a(-91416899593700434L, 2680255410317485396L, MethodHandles.lookup().lookupClass()).a(109783375216700L);
   private static final String d;
   private static final Object[] g = new Object[22];
   private static final String[] h = new String[22];

   @Override
   public int getWidth() {
      long var1 = a ^ 122902406716797L;
      long var10001 = -650783548641546999L;
      return this.ɒ;
   }

   @Override
   public int getHeight() {
      long var1 = a ^ 101357411848440L;
      long var10001 = -328100449003068711L;
      return this.ɻ;
   }

   @Override
   public int getYOffset() {
      long var1 = a ^ 75363801975680L;
      long var10001 = -2302635154447051569L;
      return this.ռ;
   }

   @Override
   public InputStream openInputStream() {
      long var1 = a ^ 35110451901126L;
      long var10003 = -2789237622336346692L;
      return new ByteArrayInputStream(this.ű);
   }

   @Override
   public int getXOffset() {
      long var1 = a ^ 15372905938470L;
      long var10001 = 6173672168197637376L;
      return this.Ǜ;
   }

   public AbstractGraphic(InputStream var1, int var2, int var3, int var4, int var5) {
      long var6 = a ^ 66827158517259L;
      AbstractGraphic var8 = this;
      super();
      if (var1 == null) {
         long var10003 = -2484250524416994788L;
         throw new IOException(C_B3684F.ȭ(d));
      } else {
         InputStream var12 = var1;

         try {
            long var14 = -2484037448793196857L;
            var8.ű = var1.readAllBytes();
         } catch (Throwable var11) {
            if (var1 != null) {
               try {
                  long var10001 = -2485602201216714889L;
                  var12.close();
               } catch (Throwable var10) {
                  long var10002 = -2485430270649328076L;
                  var11.addSuppressed(var10);
                  throw var11;
               }

               throw var11;
            }

            throw var11;
         }

         AbstractGraphic var13;
         if (var1 != null) {
            var13 = this;
            long var15 = -2485602201216714889L;
            var1.close();
         } else {
            var13 = this;
         }

         var13.ɒ = var2;
         this.ɻ = var3;
         this.Ǜ = var4;
         this.ռ = var5;
      }
   }

   public static void Á(boolean var0) {
      ɂ = var0;
   }

   public static boolean ԝ() {
      return ɂ;
   }

   public static boolean Ⱦ() {
      boolean var0 = ԝ();

      try {
         return !var0;
      } catch (class_151 var1) {
         throw a(var1);
      }
   }

   static {
      long var3 = a ^ 29940742541739L;
      b();
      long var10000 = 8801907057662750523L;
      if (!ԝ()) {
         long var10001 = 8801849911441273792L;
         Á(true);
      }

      Cipher var0;
      Cipher var5 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var3 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var3 << var1 * 8 >>> 56));
      }

      var5.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var2 = var0.doFinal(";:à0øï\u0085¾\u00035Ò\u008d\u009dþâ\u0089²\u0087q\u008fÐ\r\u0018E".getBytes("ISO-8859-1"));
      String var7 = a(var2).intern();
      byte var6 = -1;
      d = var7;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static String a(byte[] var0) {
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

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (h[var4] != null) {
         return var4;
      } else {
         Object var5 = g[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 62;
               case 1 -> 3;
               case 2 -> 61;
               case 3 -> 9;
               case 4 -> 12;
               case 5 -> 10;
               case 6 -> 53;
               case 7 -> 1;
               case 8 -> 0;
               case 9 -> 35;
               case 10 -> 8;
               case 11 -> 51;
               case 12 -> 30;
               case 13 -> 48;
               case 14 -> 31;
               case 15 -> 40;
               case 16 -> 2;
               case 17 -> 39;
               case 18 -> 23;
               case 19 -> 26;
               case 20 -> 49;
               case 21 -> 36;
               case 22 -> 14;
               case 23 -> 33;
               case 24 -> 11;
               case 25 -> 45;
               case 26 -> 5;
               case 27 -> 54;
               case 28 -> 55;
               case 29 -> 7;
               case 30 -> 47;
               case 31 -> 32;
               case 32 -> 28;
               case 33 -> 13;
               case 34 -> 57;
               case 35 -> 4;
               case 36 -> 18;
               case 37 -> 38;
               case 38 -> 52;
               case 39 -> 25;
               case 40 -> 63;
               case 41 -> 58;
               case 42 -> 22;
               case 43 -> 24;
               case 44 -> 17;
               case 45 -> 44;
               case 46 -> 50;
               case 47 -> 34;
               case 48 -> 37;
               case 49 -> 20;
               case 50 -> 15;
               case 51 -> 56;
               case 52 -> 21;
               case 53 -> 42;
               case 54 -> 43;
               case 55 -> 46;
               case 56 -> 60;
               case 57 -> 59;
               case 58 -> 19;
               case 59 -> 27;
               case 60 -> 6;
               case 61 -> 29;
               case 62 -> 41;
               default -> 16;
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

   private static void b() {
      g[0] = "\tZ@9uh\u0015@Beo|\u0005C\ttkt\u0003FS9fm\u000f\u0006Uriy\u0003Z\tpu|\u0016@Nt)\\\u0004[Sef~\u0012oUvwu\u000fK";
      g[1] = int.class;
      h[1] = "java/lang/Integer";
      g[2] = "Dd)K|DX~+\u0017fPH}`\u0006bXNx:Kg\\[z`\u0017k_Os<Kɣ";
      g[3] = "f\u0003xI\u0011&m\fi\u0006l>~\u000b`O";
      g[4] = ")&\u001d\u00060 ,i\"\tn<7\u0014\u001f\u0015{(.";
      g[5] = void.class;
      h[5] = "java/lang/Void";
      g[6] = "\u0000e";
      g[7] = "\u0004M|5c,\u000fBmz\u0019(\u001cC}5/,\u000b";
      g[8] = "as";
      g[9] = boolean.class;
      h[9] = "java/lang/Boolean";
      g[10] = "$~\t1\\U/q\u0018~=[$z\u001c$";
      g[11] = "\u0012\u001f3q<'C\u001f2\u0018ġCBFab;,@D+z";
      g[12] = "\u0014\u001c\u00185\f^E\u001c\u0019\\¡:GK\t=RU\u0018A\f$h\u0001\t\u001f\u001b&\u0006\u0002\u0004YL\\";
      g[13] = ")\t\rF\u0016\u0012i\u0005JLfɅ\u0010OZKV\u0010aHN@\u0001`*\u001fY\u0012\u0016\u0011-\u000bREf";
      g[14] = "n\u0017:\u0014EqoQbQ8n8Alg\\p\u001fY|CC\u0014hL8T[{jNrL8";
      g[15] = "\u0019(\u00010m\u0019H(\u0000YԜ}J\u007f\u001083\u0012\u0015u\u0015!\t";
      g[16] = "HI8\u0005G\"I\u000f`@:,\u0017\u0011yR:|\u0003HkET\u007f\u000e\u000e<?";
      g[17] = "\n|%^]A[|$7Ɋ%\u0016 pQA\u001e]1w";
      g[18] = "{\u0018\u0007)\u0001-#\u0016B&ct*Ead\u001be<DAb\u000eqF\u0014\u000b$S\u007fvL\u0005a\\\u001d}Y\u0004p\u0019s~TB'c";
      g[19] = "k6^R`#:6_;ɞGwj\u000b]||<{\f";
      g[20] = "`gt\u0011\u000f\u00061guxƸb|;!\u001e\u0013Y7*&";
      g[21] = "\tv7pPxXv6\u0019Հ\u001c\u0015*b\u007fL'^;e";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4]);
            g[var4] = var5;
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = h[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               g[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     g[var4] = var13;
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
               var12 = f(765281939001963L, 0L);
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = h[var4];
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
               g[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(765281939001963L, 0L);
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
                     g[var4] = var19;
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
               var23 = f(765281939001963L, 0L);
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
         if (var8 != 'T' && var8 != 231 && var8 != 163 && var8 != 'h') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 251) {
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
            if (var8 == 'T') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 231) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 163) {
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
         throw new RuntimeException("org/rusherhack/client/api/render/graphic/AbstractGraphic" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
