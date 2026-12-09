package org.rusherhack.client.impl;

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
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.local.LocalAccess;

public enum Enum_E8CB3A {
   SKY,
   PLAYER,
   CUSTOM,
   VOID;

   // $VF: synthetic field
   private static final Enum_E8CB3A[] ɢ;
   private static final long a = C_D10D50.a(-1632933241139787341L, 3653933088851540246L, MethodHandles.lookup().lookupClass()).a(158931241480369L);
   private static final Object[] b = new Object[18];
   private static final String[] c = new String[18];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 74019763461967L;
      a();
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)((int)(var9 << var2 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var0 = new String[4];
      int var6 = 0;
      String var5 = "i\u0010j\u008eCáÚÈ\b\u0098\u000fÝñº@y|";
      int var7 = "i\u0010j\u008eCáÚÈ\b\u0098\u000fÝñº@y|".length();
      char var4 = '\b';
      int var12 = -1;

      label28:
      while (true) {
         String var13 = var5.substring(++var12, var12 + var4);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var1.doFinal(var13.getBytes("ISO-8859-1"));
            String var20 = a(var8).intern();
            switch (var10001) {
               case 0:
                  var0[var6++] = var20;
                  if ((var12 += var4) >= var7) {
                     String var23 = var0[0];
                     long var31 = -5792984416611951111L;
                     String var24 = EnchantReference.$(var23);
                     int var32 = 3 & 4;
                     int var10005 = 1;
                     VOID = new Enum_E8CB3A();
                     String var25 = var0[2];
                     long var33 = -5792211383004271172L;
                     String var26 = RenderContext.$(var25);
                     var10005 = 3 & 5;
                     SKY = new Enum_E8CB3A();
                     String var27 = var0[3];
                     long var34 = -5792984416611951111L;
                     String var28 = EnchantReference.$(var27);
                     boolean var37 = true;
                     PLAYER = new Enum_E8CB3A();
                     String var29 = var0[1];
                     long var35 = -5792211383004271172L;
                     String var30 = RenderContext.$(var29);
                     var37 = true;
                     CUSTOM = new Enum_E8CB3A();
                     long var15 = -5792579390700815315L;
                     return;
                  }

                  var4 = var5.charAt(var12);
                  break;
               default:
                  var0[var6++] = var20;
                  if ((var12 += var4) < var7) {
                     var4 = var5.charAt(var12);
                     continue label28;
                  }

                  var5 = "á\u0098\u001eý!\u0007\u0086\u0090\báÝÞ\u0084Õ\b£\u001a";
                  var7 = "á\u0098\u001eý!\u0007\u0086\u0090\báÝÞ\u0084Õ\b£\u001a".length();
                  var4 = '\b';
                  var12 = -1;
            }

            var13 = var5.substring(++var12, var12 + var4);
            var10001 = 0;
         }
      }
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

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (c[var4] != null) {
         return var4;
      } else {
         Object var5 = b[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 3;
               case 1 -> 56;
               case 2 -> 42;
               case 3 -> 35;
               case 4 -> 60;
               case 5 -> 52;
               case 6 -> 38;
               case 7 -> 29;
               case 8 -> 37;
               case 9 -> 58;
               case 10 -> 9;
               case 11 -> 8;
               case 12 -> 1;
               case 13 -> 23;
               case 14 -> 24;
               case 15 -> 2;
               case 16 -> 10;
               case 17 -> 34;
               case 18 -> 39;
               case 19 -> 20;
               case 20 -> 47;
               case 21 -> 7;
               case 22 -> 63;
               case 23 -> 40;
               case 24 -> 14;
               case 25 -> 45;
               case 26 -> 44;
               case 27 -> 5;
               case 28 -> 22;
               case 29 -> 59;
               case 30 -> 30;
               case 31 -> 21;
               case 32 -> 26;
               case 33 -> 36;
               case 34 -> 62;
               case 35 -> 11;
               case 36 -> 16;
               case 37 -> 12;
               case 38 -> 61;
               case 39 -> 6;
               case 40 -> 18;
               case 41 -> 19;
               case 42 -> 4;
               case 43 -> 27;
               case 44 -> 55;
               case 45 -> 31;
               case 46 -> 57;
               case 47 -> 50;
               case 48 -> 32;
               case 49 -> 51;
               case 50 -> 0;
               case 51 -> 28;
               case 52 -> 13;
               case 53 -> 25;
               case 54 -> 54;
               case 55 -> 17;
               case 56 -> 43;
               case 57 -> 41;
               case 58 -> 33;
               case 59 -> 48;
               case 60 -> 49;
               case 61 -> 15;
               case 62 -> 46;
               default -> 53;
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

            c[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      b[0] = "\u0007I}Al\u001c\u001bS\u007f\u001dv\b\u000bP4\fr\u0000\rUnAw\u0004\u0018W4Ĭ";
      b[1] = "\u0003$7/\t\u000e\b+&`b\f\u001c(";
      b[2] = "B{1\u001b +It TM+Ii4";
      b[3] = "dq\u0013w]Io~\u00028 Q|y\u000bq";
      b[4] = "y\u001b;Ts\u001fe\u00019\bi\u000bu\u0002r\u0019m\u0003s\u0007(T`\u001a\u007fG.\u001fo\u000es\u001br(d\u0004r\f.9n\u0004b\f$\u000e";
      b[5] = "!>M[HT\b\u0007QAJ\b\u0012\u0013AB\u0001\u0019\u0016\u001bGG[T\u0013\u001fRE\u0001ĹA";
      b[6] = "8\u00060yU]$\u001c2%OI4\u001fy4KA2\u001a#yFX>Z12F\\\"\u00062yDG:\u001969C\u00066\u00060ybF4\u001c69Sz2\u00122%BF4\u0011";
      b[7] = ":\b0`,\u0003\u00131,z._\t%<yeN\r-:|?\u0003\b)/~eŮZ";
      b[8] = "}zI\u0010e-vuX_\u0004#}~\\\u0005";
      b[9] = "_\u00167zR_L\u00003Aif{(\u0014\u001b1O]\u0017b\"L\\K\u0013";
      b[10] = "*\u007f5i\u0001*~'2(|7\u0011{pk\u0017`|3 %M\u001b+\u007fr<\u0007vc/<f|";
      b[11] = "f*\fr+Xu<\bIȢ%6}\u001e#pU:8\u00039";
      b[12] = "_HHX~%L^LcF\u001bc'K\fscQZX\u001aw";
      b[13] = "a'\u0003\u0018&mdq\u000f\u001e\u0016t1|\u0010\tQdX!\u0000\u001c,51(\u0007\u0014z\nb&Q\u000fmg*v\u001fU\u00163gv\u0011Tq61z\u0017d";
      b[14] = "Sk\u0015x\u000e\u0019@}\u0011C3#\u007fH{.\u0002\n\u0005g\u0006=\u0014\u000e";
      b[15] = "\rQ\r\u0013\u0017r\u001eG\t(Ʃ\u000f]\u0006\u001fBL\u007fQC\u0002Xt";
      b[16] = "Tr{r $Gd\u007fI\b\u0004bAR\fC4Vs.*>'@w";
      b[17] = "T$\u0012aQ\u0003\u0011%@1=\u0013h{@1VD\u00053\u0010\u007f\f?R\u007fBfFR\u001a/\f<=";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4]);
            b[var4] = var5;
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = c[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               b[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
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
               var12 = b(626151385100761L, 0L);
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = c[var4];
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
               b[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(626151385100761L, 0L);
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
               var23 = b(626151385100761L, 0L);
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
         if (var8 != 'O' && var8 != 196 && var8 != 186 && var8 != 'k') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 245) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'T') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'O') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 196) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 186) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Enum_E8CB3A" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
