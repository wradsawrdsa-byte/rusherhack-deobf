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
import net.minecraft.class_1792;
import net.minecraft.class_2960;
import net.minecraft.class_7923;
import org.rusherhack.client.impl.render.C_1F2043;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.local.LocalAccess;

public record C_F7B658() implements JsonSerializable {
   private final class_1792 ո;
   private static final long a = C_D10D50.a(414847585765608069L, -4995910586320517042L, MethodHandles.lookup().lookupClass()).a(128548765304070L);
   private static final String b;
   private static final Object[] c = new Object[20];
   private static final String[] d = new String[20];

   public JsonElement Ԓ() {
      long var1 = a ^ 139959829363051L;
      JsonObject var10000 = new JsonObject();
      long var10003 = -6043474640391715995L;
      String var10002 = C_1F2043.ӭ(b);
      var10003 = -6043273867362862154L;
      long var10005 = -6042063779194060418L;
      var10005 = -6043503571138660136L;
      class_2960 var4 = class_7923.field_41178.method_10221(this.ո);
      long var10004 = -6041860691040496622L;
      String var5 = var4.toString();
      var10004 = -6041967499517177226L;
      var10000.addProperty(var10002, var5);
      return var10000;
   }

   public boolean ё(JsonElement var1) {
      int var10000 = 5 >> 3;
      boolean var10002 = true;
      return (boolean)var10000;
   }

   public class_1792 ɗ() {
      long var1 = a ^ 139664630024970L;
      long var10001 = -2429895075461713121L;
      return this.ո;
   }

   public C_F7B658(class_1792 var1) {
      this.ո = var1;
   }

   static {
      a();
      long var0 = a ^ 53727228519029L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("oJ\"ßàPx\u00ad".getBytes("ISO-8859-1"));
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
               case 0 -> 40;
               case 1 -> 20;
               case 2 -> 35;
               case 3 -> 51;
               case 4 -> 24;
               case 5 -> 25;
               case 6 -> 4;
               case 7 -> 49;
               case 8 -> 48;
               case 9 -> 2;
               case 10 -> 59;
               case 11 -> 0;
               case 12 -> 8;
               case 13 -> 43;
               case 14 -> 42;
               case 15 -> 12;
               case 16 -> 53;
               case 17 -> 36;
               case 18 -> 63;
               case 19 -> 50;
               case 20 -> 3;
               case 21 -> 57;
               case 22 -> 11;
               case 23 -> 26;
               case 24 -> 1;
               case 25 -> 47;
               case 26 -> 10;
               case 27 -> 27;
               case 28 -> 9;
               case 29 -> 30;
               case 30 -> 45;
               case 31 -> 16;
               case 32 -> 55;
               case 33 -> 7;
               case 34 -> 31;
               case 35 -> 61;
               case 36 -> 15;
               case 37 -> 56;
               case 38 -> 21;
               case 39 -> 22;
               case 40 -> 60;
               case 41 -> 33;
               case 42 -> 38;
               case 43 -> 29;
               case 44 -> 58;
               case 45 -> 19;
               case 46 -> 17;
               case 47 -> 37;
               case 48 -> 28;
               case 49 -> 14;
               case 50 -> 5;
               case 51 -> 6;
               case 52 -> 39;
               case 53 -> 41;
               case 54 -> 62;
               case 55 -> 32;
               case 56 -> 46;
               case 57 -> 44;
               case 58 -> 54;
               case 59 -> 34;
               case 60 -> 18;
               case 61 -> 23;
               case 62 -> 52;
               default -> 13;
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
      c[0] = "Dq1X\u0006jDq&\u0004\ne^:&\u001a\npYKrOY1";
      c[1] = "!)*|)(*&;3H&!-?i";
      c[2] = "4|'Qu\f4|0\ry\u0003.70\u0013y\u0016)FaF.U";
      c[3] = "unZ,\\\u0000itXpF\u0014yw\u0013aB\u001c\u007frI,G\u0018jp\u0013pK\u001b~yO,ķ";
      c[4] = "Z\"\u0004G\u000f;Q-\u0015\br#B*\u001cA";
      c[5] = "\u0004K>\u001ap>\u0018Q<Fj*\bRwWn\"\u000eW-\u001ak&\u001bUwƪ";
      c[6] = ":p84\u0015H:p/h\u0019G ;/v\u0019R'J}-A\u0013";
      c[7] = "sg!H[\r\u007fo \u0003\u0012\u0005cg\"Hv\u0011\u007ff\u0003\u0004V\u0007s|";
      c[8] = void.class;
      d[8] = "java/lang/Void";
      c[9] = "eOu\u0013V?eObOZ0\u007f\u0004bQZ%xu6\u0004\te";
      c[10] = "\u007fHLW\u0013is@M\u001cZaoHOW>usId\u0015\u0011kyIU";
      c[11] = boolean.class;
      d[11] = "java/lang/Boolean";
      c[12] = "M|\u0017E6$G/Uuk2UvK\u0019Yf\u0011,\u0016L\u000ef\u0010-C\u001a7-EpMu7 Tv\u0016\u0018w4St,";
      c[13] = "?*hUj ?\"a\u000bUҫ\u0005s;Zh*<*f\nlN>vk\t1wg+;\rU";
      c[14] = "MHh?\u0011\u0010N^k\"xѷv\u0007ze\u0004\u001f\u0015E|c\n.F\u0003\u007f;EH\fXn8x";
      c[15] = "MKJ^\u00047HK^Jy0\u0012AEY.bJ\u0015\u001e\u0005y:\u0019\u0017\u0011\r\u00020JU";
      c[16] = "\u0007YR@x\u0015\u0004OQ]\u0011Ա<\u0016@\u001am\u001a_TF\u001cc+";
      c[17] = "V%mMJ\u001bU3nP#Օmix\u0013^B\u00041-\u0019X";
      c[18] = "4qtQ!FfdaX_NeqU\u001a8_dgq\u0011_\u001c7s0\u0004fEj#4`d\u0019g iY=D7$\r]'\\e}h\u001f;Lc\u001d";
      c[19] = "S(\bDbu\u0013<\u000fFXd\r\f\t^9~\u0005WN\u001a6%\u000en\u0017Gf!j";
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
               var12 = b(104651958374622L, 0L);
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
               var23 = b(104651958374622L, 0L);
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
               var23 = b(104651958374622L, 0L);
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
         if (var8 != 'a' && var8 != 'f' && var8 != 228 && var8 != 'L') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'K') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'E') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'a') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'f') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 228) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_F7B658" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
