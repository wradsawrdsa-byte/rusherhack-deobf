package org.rusherhack.client.api.utils.objects;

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
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.impl.C_A4B63F;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.local.LocalAccess;

public record PlayerRelation() implements JsonSerializable {
   private final String Ѿ;
   private final PlayerRelation$State Ο;
   private final String Ӈ;
   private static final long a = C_D10D50.a(5518987949963732117L, -6804599380393452914L, MethodHandles.lookup().lookupClass()).a(206996813678350L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[19];
   private static final String[] f = new String[19];

   public PlayerRelation$State state() {
      long var1 = a ^ 23472583216704L;
      long var10001 = -9029216292045770636L;
      return this.Ο;
   }

   public String alias() {
      long var1 = a ^ 66407920502156L;
      long var10001 = -8539676008203157189L;
      return this.Ӈ;
   }

   public String username() {
      long var1 = a ^ 138054986098088L;
      long var10001 = 7591238275791984661L;
      return this.Ѿ;
   }

   public PlayerRelation(String var1, String var2, PlayerRelation$State var3) {
      this.Ѿ = var1;
      this.Ӈ = var2;
      this.Ο = var3;
   }

   public JsonElement serialize() {
      long var1 = a ^ 104291580737390L;
      JsonObject var4 = new JsonObject();
      short var10000 = 15915;
      long var10001 = 2409573220093481325L ^ var1;
      short var10004 = 3171;
      long var10005 = 5174551286193382183L ^ var1;
      short var10006 = 24279;
      long var10007 = 4899855275642630544L ^ var1;
      var10007 = -317357816479407400L;
      long var10008 = -315430469383058733L;
      var10008 = -317394300858611597L;
      var4.addProperty("username", this.Ѿ);
      var10005 = -317484826213282574L;
      String var6 = C_A4B63F.U("GsO~U");
      long var11 = -315644130732772391L;
      long var12 = -317394300858611597L;
      var4.addProperty(var6, this.Ӈ);
      long var10003 = -317357816479407400L;
      String var10002 = EnchantReference.$("1E#E'");
      long var7 = -315379395192534694L;
      long var8 = -315487464526678261L;
      String var5 = this.Ο.name();
      long var9 = -317394300858611597L;
      var4.addProperty(var10002, var5);
      return var4;
   }

   public boolean deserialize(JsonElement var1) {
      int var10000 = 5 >> 3;
      boolean var10002 = true;
      return (boolean)var10000;
   }

   static {
      a();
      long var0 = a ^ 13053638516598L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[3];
      int var7 = 0;
      String var6 = "æw¥õ\u0092*G\u0082D\u0092doÒÐW\u0091\u0018`ñµý\u009em1\u0001I{~\u008e\\\u0091i§zä\rWóû k\u0010\u0083ßÌ«!9õî\u0018\nR°ØÁ.m";
      int var8 = "æw¥õ\u0092*G\u0082D\u0092doÒÐW\u0091\u0018`ñµý\u009em1\u0001I{~\u008e\\\u0091i§zä\rWóû k\u0010\u0083ßÌ«!9õî\u0018\nR°ØÁ.m".length();
      char var5 = 16;
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = a(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            b = var9;
            c = new String[3];
            return;
         }

         var5 = var6.charAt(var4);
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 5338;
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])d.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/api/utils/objects/PlayerRelation", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = b[var5].getBytes("ISO-8859-1");
         c[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return c[var5];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/utils/objects/PlayerRelation" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      } else {
         Object var5 = e[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 58;
               case 1 -> 46;
               case 2 -> 61;
               case 3 -> 0;
               case 4 -> 49;
               case 5 -> 47;
               case 6 -> 51;
               case 7 -> 2;
               case 8 -> 37;
               case 9 -> 44;
               case 10 -> 43;
               case 11 -> 22;
               case 12 -> 45;
               case 13 -> 27;
               case 14 -> 57;
               case 15 -> 59;
               case 16 -> 9;
               case 17 -> 54;
               case 18 -> 63;
               case 19 -> 5;
               case 20 -> 7;
               case 21 -> 40;
               case 22 -> 1;
               case 23 -> 28;
               case 24 -> 17;
               case 25 -> 41;
               case 26 -> 4;
               case 27 -> 53;
               case 28 -> 8;
               case 29 -> 20;
               case 30 -> 60;
               case 31 -> 21;
               case 32 -> 13;
               case 33 -> 14;
               case 34 -> 39;
               case 35 -> 10;
               case 36 -> 23;
               case 37 -> 52;
               case 38 -> 6;
               case 39 -> 48;
               case 40 -> 50;
               case 41 -> 38;
               case 42 -> 32;
               case 43 -> 36;
               case 44 -> 62;
               case 45 -> 55;
               case 46 -> 24;
               case 47 -> 56;
               case 48 -> 33;
               case 49 -> 30;
               case 50 -> 11;
               case 51 -> 16;
               case 52 -> 25;
               case 53 -> 15;
               case 54 -> 26;
               case 55 -> 35;
               case 56 -> 42;
               case 57 -> 3;
               case 58 -> 34;
               case 59 -> 19;
               case 60 -> 29;
               case 61 -> 12;
               case 62 -> 31;
               default -> 18;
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

            f[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      e[0] = "w\u0018\u001aH`\u0000k\u0002\u0018\u0014z\u0014{\u0001S\u0005~\u001c}\u0004\tH{\u0018h\u0006SϏ";
      e[1] = "/F2%W\u0015$I#j*\r7N*#";
      e[2] = "\u0013\u0011\u0014$J\u000b\u001f\u0019\u0015o\u0003\u0003\u0003\u0011\u0017$g\u0017\u001f\u00106hG\u0001\u0013\n";
      e[3] = void.class;
      f[3] = "java/lang/Void";
      e[4] = "rH}^DEnR\u007f\u0002^Q~Q4\u0013ZYxTn^W@t\u0014o\u0004_\\n\u0014u\u0012\\U~Ni^f\\|C\u007f\u0002dUq[n\u0019Y^";
      e[5] = "<{%*s) a'vi=0blgm56g6*`,:'7ph0 '-fk90}1*Q02p'vS9?h6mn2wZ6eu9";
      e[6] = "gs$g*'{i&;03kjm*4;mo7g9\"a/%,9&}s&g;=el\"'<|is$g\u001d<ki\"',\u0000mg&;=<kd";
      e[7] = "rA1\u000b\b3~I0@A;bA2\u000b%/~@\u0019I\n1t@(";
      e[8] = boolean.class;
      f[8] = "java/lang/Boolean";
      e[9] = "\u001fUeH\u001e\u001b\u0014Zt\u0007\u007f\u0015\u001fQp]";
      e[10] = "o2@,\u000bV;#Y|dӦU2\u0005)\u0004J?3S0";
      e[11] = "CG\u001a\u0007\u001bd\u0017V\u0003Wt`\u0014F\u0006\u0000\u0010z\u000bQgTN`\u001fX\u000e\u000b\u000evB<";
      e[12] = "|x!\u0015.!&%$D\u001f{.}1$d%,x?Nes5\u0018";
      e[13] = "h@y'9<<Q`wVеR@<\"6 8Aj;";
      e[14] = "b\u0016UX*Y6\u0007L\bEαXVHKt\u0017d\f\u0015N%";
      e[15] = "!^>\u001768uO'GY+v^.\u00038.\u007fD1\u0014Yz!^%\u001d0%aHxyd$*\u001d*D;6f_C";
      e[16] = "\u00189\u000ew  \u0010a\u0018O\u0017JSg\u0018/) R1\u0001O1rC?\u0010%0$Z_";
      e[17] = "@b+wN1Akmf7&\u0015mLnP7\u0014{he74Ajtw]5\u0017s\u0014o\u000f$\u0019b~nY=y;(n\b%\u001c>)sKO";
      e[18] = "\n)i\u0019\u001d`Lse\u001d|\"6c:\u000e\u001cm\\bl\u0017|u\u000esb\u0006\u0016tXj\u0002";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4]);
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = f[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               e[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     e[var4] = var13;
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
               var12 = b(639222821679917L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = f[var4];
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
               e[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(639222821679917L, 0L);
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
                     e[var4] = var19;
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
               var23 = b(639222821679917L, 0L);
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
         if (var8 != 'L' && var8 != 'R' && var8 != 'c' && var8 != 216) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 210) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 223) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'L') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'R') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'c') {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/utils/objects/PlayerRelation" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
