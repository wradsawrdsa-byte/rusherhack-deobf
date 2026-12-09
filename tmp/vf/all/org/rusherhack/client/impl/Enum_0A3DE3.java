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
import org.rusherhack.client.api.ui.window.WindowContentHandlerBase;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.local.LocalAccess;

public enum Enum_0A3DE3 {
   SLIDE_RIGHT,
   SLIDE_UP,
   OFF;

   private static final long a = C_D10D50.a(-2846320121601197540L, 8779954059323937072L, MethodHandles.lookup().lookupClass()).a(161911006512803L);
   private static final Object[] b = new Object[17];
   private static final String[] c = new String[17];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 125468672071195L;
      a();
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)((int)(var9 << var2 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var0 = new String[3];
      int var6 = 0;
      String var5 = "\u0088gÎ\u0085Ë\u0011\u001e\u000e=Jóå0\u0093Pý\bÇû\u0085\u0001{\u008c\u0093\u009b\u0010nAÎ}\r\u009c\u0093\u0000Ý9¢ñº\u0098\u0084\u0082";
      int var7 = "\u0088gÎ\u0085Ë\u0011\u001e\u000e=Jóå0\u0093Pý\bÇû\u0085\u0001{\u008c\u0093\u009b\u0010nAÎ}\r\u009c\u0093\u0000Ý9¢ñº\u0098\u0084\u0082"
         .length();
      char var4 = 16;
      int var3 = -1;

      while (true) {
         byte[] var8 = var1.doFinal(var5.substring(++var3, var3 + var4).getBytes("ISO-8859-1"));
         String var14 = a(var8).intern();
         byte var10001 = -1;
         var0[var6++] = var14;
         if ((var3 += var4) >= var7) {
            String var16 = var0[1];
            long var22 = -3182604506135396945L;
            String var17 = WindowContentHandlerBase.$(var16);
            int var23 = 3 & 4;
            int var10005 = 1;
            OFF = new Enum_0A3DE3();
            String var18 = var0[2];
            long var24 = -3182977823460988443L;
            String var19 = ItemUtils.$(var18);
            var10005 = 2 ^ 3;
            SLIDE_UP = new Enum_0A3DE3();
            String var20 = var0[0];
            long var25 = -3182604506135396945L;
            String var21 = WindowContentHandlerBase.$(var20);
            boolean var27 = true;
            SLIDE_RIGHT = new Enum_0A3DE3();
            long var12 = -3183108354600391635L;
            return;
         }

         var4 = var5.charAt(var3);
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
               case 0 -> 31;
               case 1 -> 26;
               case 2 -> 57;
               case 3 -> 18;
               case 4 -> 2;
               case 5 -> 53;
               case 6 -> 55;
               case 7 -> 6;
               case 8 -> 50;
               case 9 -> 46;
               case 10 -> 11;
               case 11 -> 13;
               case 12 -> 17;
               case 13 -> 62;
               case 14 -> 37;
               case 15 -> 58;
               case 16 -> 0;
               case 17 -> 34;
               case 18 -> 52;
               case 19 -> 35;
               case 20 -> 51;
               case 21 -> 60;
               case 22 -> 19;
               case 23 -> 56;
               case 24 -> 9;
               case 25 -> 4;
               case 26 -> 43;
               case 27 -> 38;
               case 28 -> 15;
               case 29 -> 49;
               case 30 -> 22;
               case 31 -> 44;
               case 32 -> 33;
               case 33 -> 5;
               case 34 -> 10;
               case 35 -> 23;
               case 36 -> 40;
               case 37 -> 30;
               case 38 -> 61;
               case 39 -> 48;
               case 40 -> 32;
               case 41 -> 14;
               case 42 -> 29;
               case 43 -> 28;
               case 44 -> 20;
               case 45 -> 42;
               case 46 -> 63;
               case 47 -> 54;
               case 48 -> 24;
               case 49 -> 16;
               case 50 -> 36;
               case 51 -> 39;
               case 52 -> 45;
               case 53 -> 7;
               case 54 -> 59;
               case 55 -> 3;
               case 56 -> 1;
               case 57 -> 41;
               case 58 -> 8;
               case 59 -> 12;
               case 60 -> 25;
               case 61 -> 27;
               case 62 -> 47;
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

            c[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      b[0] = "bw\u0011iqw~m\u00135kcnnX$okhk\u0002ibrd+\u00033jn~+?3foXq\u001f+p";
      b[1] = "i5\u0019t\u0016Kb:\b;kSq=\u0001r";
      b[2] = "\u0016{\u0012\u0002J\u0001\na\u0010^P\u0015\u001ab[OT\u001d\u001cg\u0001\u0002Q\u0019\te[ѥ";
      b[3] = "i71nfq@\u000e-td-Z\u001a=w/<^\u0012;ruq[\u0016.p/Ж\t";
      b[4] = "\u001dYNr\u0010p\u0001CL.\nd\u0011@\u0007?\u000el\u0017E]r\u0003u\u001b\u0005\\5Lr\u001bEM3\u0015+%BG8\rr1DG(\u0007k\u0006cH2\u0006i\u0017Yk=\u0011`";
      b[5] = "\u0000\rLs\u00166\u000b\u0002]<}4\u001f\u0001";
      b[6] = "+6CgSs 9R(>s $F";
      b[7] = "3}%^o\u001a\u001aD9DmF\u0000P)G&W\u0004X/B|\u001a\u0001\\:@&ѽS";
      b[8] = "%\u001b\u0016J\u0000*.\u0014\u0007\u0005a$%\u001f\u0003_";
      b[9] = "!\"l^{pt=n_KŚ\u0018cyE:7|\")@'H";
      b[10] = "9\"4\u001cO\u0006l=6\u001d\u007fyN\u0010MT\u0003Gqnu\u0001\u001cEp";
      b[11] = "v\u0016[\u001b&8%\u0006P{i\u00059\u001b\u0018\u0019|f2\u001c\u0005{4f0\u001aY\u0018?a-x";
      b[12] = "\u000fv\u000f\n53\u000f&\u0004\u0000[0]s\u001c\u000e\u001c 4+\u001c\u0003$$HqP\u001bbNEt\u0019\u0001b-Ns\u0004c`/Z~\u000f\u001e`\u007fQta";
      b[13] = "{ShT)V.LjU\u00195\u0006n]hN4\u0003`Qy\u0019W>V`\u0015!\u0002!Ta";
      b[14] = "OI.`$H\u001aV,a\u0014+2t\u001b\\C-.5nmm\u0001F\r;ro\u0000";
      b[15] = "\u001a\bDp@2O\u0017Fqpϊ#IQk\u0001uG\b\u0001n\u001c";
      b[16] = "\u000e\u0000\u0014%\u0012-\u000b\u0005Dh-c5\u0018\u0017aOvV\u0013\u0010|->V\u0011\u0016 N5Q\ft";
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
               var12 = b(579480448884824L, 0L);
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
               var23 = b(579480448884824L, 0L);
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
               var23 = b(579480448884824L, 0L);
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
         if (var8 != 237 && var8 != '$' && var8 != 'b' && var8 != 'x') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 198) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'v') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 237) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == '$') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'b') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Enum_0A3DE3" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
