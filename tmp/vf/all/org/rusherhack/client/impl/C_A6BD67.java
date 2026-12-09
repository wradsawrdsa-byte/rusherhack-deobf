package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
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
import net.minecraft.class_1299;
import net.minecraft.class_2960;
import net.minecraft.class_7923;
import org.rusherhack.client.C_50E836;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.local.LocalAccess;

public record C_A6BD67() implements JsonSerializable {
   private final class_1299<?> ӎ;
   private static final long a = C_D10D50.a(-5087888308074102403L, 3167933924836530388L, MethodHandles.lookup().lookupClass()).a(84476305243222L);
   private static final String b;
   private static final Object[] c = new Object[20];
   private static final String[] d = new String[20];

   public C_A6BD67(class_1299<?> var1) {
      this.ӎ = var1;
   }

   public boolean ղ(JsonElement var1) {
      int var10000 = 3 ^ 3;
      boolean var10002 = true;
      return (boolean)var10000;
   }

   public JsonElement Ъ() {
      long var1 = a ^ 70821561856562L;
      JsonObject var10000 = new JsonObject();
      long var10003 = 4370553315131638704L;
      String var10002 = C_50E836.ˤ(b);
      var10003 = 4368710892073775050L;
      long var10005 = 4368495727793141022L;
      var10005 = 4368588178673268924L;
      class_2960 var4 = class_7923.field_41177.method_10221(this.ӎ);
      long var10004 = 4370625085803958419L;
      String var5 = var4.toString();
      var10004 = 4370742102344059648L;
      var10000.addProperty(var10002, var5);
      return var10000;
   }

   public class_1299<?> Ҧ() {
      long var1 = a ^ 139109608643990L;
      long var10001 = -7853084412577293638L;
      return this.ӎ;
   }

   static {
      a();
      long var0 = a ^ 58306638797556L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("x\u0098\u0017Oµ\u009bÀÓj7C\u0016à¯¶(".getBytes("ISO-8859-1"));
      String var5 = a(var4).intern();
      byte var10001 = -1;
      b = var5;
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
      if (d[var4] != null) {
         return var4;
      } else {
         Object var5 = c[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 32;
               case 1 -> 48;
               case 2 -> 9;
               case 3 -> 30;
               case 4 -> 13;
               case 5 -> 41;
               case 6 -> 39;
               case 7 -> 47;
               case 8 -> 42;
               case 9 -> 24;
               case 10 -> 37;
               case 11 -> 52;
               case 12 -> 27;
               case 13 -> 17;
               case 14 -> 4;
               case 15 -> 59;
               case 16 -> 57;
               case 17 -> 5;
               case 18 -> 10;
               case 19 -> 0;
               case 20 -> 61;
               case 21 -> 26;
               case 22 -> 62;
               case 23 -> 29;
               case 24 -> 40;
               case 25 -> 55;
               case 26 -> 2;
               case 27 -> 23;
               case 28 -> 11;
               case 29 -> 50;
               case 30 -> 33;
               case 31 -> 54;
               case 32 -> 6;
               case 33 -> 15;
               case 34 -> 25;
               case 35 -> 45;
               case 36 -> 60;
               case 37 -> 43;
               case 38 -> 49;
               case 39 -> 12;
               case 40 -> 56;
               case 41 -> 44;
               case 42 -> 21;
               case 43 -> 58;
               case 44 -> 38;
               case 45 -> 63;
               case 46 -> 53;
               case 47 -> 35;
               case 48 -> 34;
               case 49 -> 3;
               case 50 -> 7;
               case 51 -> 36;
               case 52 -> 1;
               case 53 -> 28;
               case 54 -> 8;
               case 55 -> 16;
               case 56 -> 22;
               case 57 -> 46;
               case 58 -> 31;
               case 59 -> 18;
               case 60 -> 20;
               case 61 -> 14;
               case 62 -> 19;
               default -> 51;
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

   private static void a() {
      c[0] = "!D@m\u007f(=^B1e<-]\t a4+XSmd0>Z\tĽ";
      c[1] = "\u0018{2N\u0014\u0006\u0014s3\u0005]\u000e\b{1N9\u001a\u0014z\u001a\f\u0016\u0004\u001ez+";
      c[2] = boolean.class;
      d[2] = "java/lang/Boolean";
      c[3] = "6j|\u001d4J6jkA8E,!k_8P+P9\u0001`\u001a";
      c[4] = "o%\n\u0007\u0018%o%\u001d[\u0014*un\u001dE\u0014?r\u001fI\u0010G~";
      c[5] = "w\u0015\u0019^c_|\u001a\b\u0011\u0002Qw\u0011\fK";
      c[6] = "\u001a4P\u0016Og\u001a4GJCh\u0000\u007fGTC}\u0007\u000e\u0016\u0001\u0014>";
      c[7] = "FN\n1_OFN\u001dmS@\\\u0005\u001dsSU[tI&\u0000\u0015";
      c[8] = "+\f\u001b\u0016<\u0005'\u0004\u001a]u\r;\f\u0018\u0016\u0011\u0019'\r9Z1\u000f+\u0017";
      c[9] = "\u0013!6B\u0003\u007f\u0018.'\r~g\u000b).D";
      c[10] = void.class;
      d[10] = "java/lang/Void";
      c[11] = "N\u000e_L}TR\u0014]\u0010g@B\u0017\u0016\u0001cHD\u0012LLϋ";
      c[12] = "s?k\u001dl\u00111}pWQ\u001d%\u007fpA=/q;*\u001chxt:a\u0016m\u0000tbr^QDw>u\u0016j\u0003pnk&";
      c[13] = "aR\\6s\n/\u0013_YӇ;e\u0003Y9o\u00019\u0014\u00046";
      c[14] = "zBbf\u0013\t/\u0000i+qZ'Paz&\b\u007f\u0004:)q\u000fzF>+\u0018M8]t";
      c[15] = "\u007fXKX\u001ab1\u0019H7ԒSx\u000b\u0003TR<8\n\u0013]hj\"\u000f\u000bMW#0\u0004J7";
      c[16] = "zcN|a\u0018*#Rw_ʈE%F-oU\"i\u0000#.d{a\r,n\u00037'\u0003m_";
      c[17] = "f\u0013;BhP(R8-иaa@sN \u000e!AcG\u001a";
      c[18] = "%\\g\u007f\u0007SrVd48\u0005t@R~_\u0014uVvu8Rb\u001d:5_\u001e$\u0013{\u0004\u0006\u0016)\u001c;cJP']\n;\u0005\u0000hJ2n\u0005\tu,";
      c[19] = "9t2\u000fp\u0013~sb\u0011@Tb\u0010s\u0010!NjK1\u0010q\u00184,}V\u007fY\u0005";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4]);
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = d[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               c[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     c[var4] = var13;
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
               var12 = b(411743016484837L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = d[var4];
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
               c[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(411743016484837L, 0L);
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
                     c[var4] = var19;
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
               var23 = b(411743016484837L, 0L);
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
         if (var8 != 'T' && var8 != 'x' && var8 != 'f' && var8 != 'n') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 214) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'q') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'T') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'x') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'f') {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_A6BD67" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
