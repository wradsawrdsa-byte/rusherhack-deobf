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
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_2248;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.local.LocalAccess;

@Deprecated
public record C_7E79E8() implements JsonSerializable {
   private final int ˣ;
   private final class_2248 ӟ;
   private static final long a = C_D10D50.a(-6107231812638084707L, -3518145674084214676L, MethodHandles.lookup().lookupClass()).a(112815937615495L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[28];
   private static final String[] f = new String[28];

   public boolean Е(JsonElement var1) {
      int var10000 = 3 & 4;
      boolean var10002 = true;
      return (boolean)var10000;
   }

   public int Ơ() {
      long var1 = a ^ 134508460549960L;
      long var10001 = 8012210559624324094L;
      return this.ˣ;
   }

   public class_2248 ҩ() {
      long var1 = a ^ 41434858105162L;
      long var10001 = 7004098578503041134L;
      return this.ӟ;
   }

   public C_7E79E8(class_2248 var1, int var2) {
      this.ӟ = var1;
      this.ˣ = var2;
   }

   public JsonElement σ() {
      long var1 = a ^ 97876888849522L;
      JsonObject var4 = new JsonObject();
      short var10000 = 15127;
      long var10001 = 4882934434428793037L ^ var1;
      short var10004 = 5411;
      long var10005 = 3650619791791824632L ^ var1;
      b<"à">(
         var4,
         b<"$">("ehhgl", -4320977380533042083L, var1),
         b<"à">(
            b<"à">(b<"A">(-4320203872685933970L, var1), b<"Õ">(this, -4320093164729752234L, var1), -4320551568766632339L, var1), -4321045941405578212L, var1
         ),
         -4321082824088475135L,
         var1
      );
      b<"à">(
         var4,
         b<"$">("w*x*f", -4321184750395988952L, var1),
         b<"$">(b<"Õ">(this, -4320301844632368956L, var1), -4320449989887151934L, var1),
         -4320388909396119695L,
         var1
      );
      return var4;
   }

   static {
      a();
      long var0 = a ^ 26812286075685L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[2];
      int var7 = 0;
      String var6 = "©ç\t½ÑÛ \u008a!Tºz·÷4Ý\u00105Â]Á:.ÛÈ\u0085(\u008f?ÆxÆ ";
      int var8 = "©ç\t½ÑÛ \u008a!Tºz·÷4Ý\u00105Â]Á:.ÛÈ\u0085(\u008f?ÆxÆ ".length();
      char var5 = 16;
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = a(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            b = var9;
            c = new String[2];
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 20436;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_7E79E8", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_7E79E8" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 10;
               case 1 -> 21;
               case 2 -> 57;
               case 3 -> 11;
               case 4 -> 12;
               case 5 -> 35;
               case 6 -> 43;
               case 7 -> 39;
               case 8 -> 15;
               case 9 -> 26;
               case 10 -> 60;
               case 11 -> 63;
               case 12 -> 28;
               case 13 -> 5;
               case 14 -> 48;
               case 15 -> 23;
               case 16 -> 59;
               case 17 -> 4;
               case 18 -> 50;
               case 19 -> 42;
               case 20 -> 14;
               case 21 -> 24;
               case 22 -> 3;
               case 23 -> 13;
               case 24 -> 2;
               case 25 -> 27;
               case 26 -> 30;
               case 27 -> 55;
               case 28 -> 56;
               case 29 -> 0;
               case 30 -> 6;
               case 31 -> 29;
               case 32 -> 38;
               case 33 -> 47;
               case 34 -> 37;
               case 35 -> 45;
               case 36 -> 40;
               case 37 -> 1;
               case 38 -> 61;
               case 39 -> 25;
               case 40 -> 32;
               case 41 -> 8;
               case 42 -> 49;
               case 43 -> 9;
               case 44 -> 36;
               case 45 -> 17;
               case 46 -> 20;
               case 47 -> 62;
               case 48 -> 46;
               case 49 -> 7;
               case 50 -> 34;
               case 51 -> 52;
               case 52 -> 41;
               case 53 -> 44;
               case 54 -> 19;
               case 55 -> 51;
               case 56 -> 54;
               case 57 -> 31;
               case 58 -> 22;
               case 59 -> 58;
               case 60 -> 18;
               case 61 -> 16;
               case 62 -> 53;
               default -> 33;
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
      e[0] = " \\1%/f<F3y5r,Exh1z*@\"%4~?Bxѯ";
      e[1] = int.class;
      f[1] = "java/lang/Integer";
      e[2] = "z\u00134\u0018Q@z\u0013#D]O`X#Z]Zg)r\u0004\b\u0011";
      e[3] = "a|#6\u000e$mt\"}G,q| 6#8m}\u000bt\f&g}:";
      e[4] = boolean.class;
      f[4] = "java/lang/Boolean";
      e[5] = "?]/PL\\?]8\f@S%\u00168\u0012@F\"glG\u0013\u0007";
      e[6] = "BQlKxLI^}\u0004\u0019BBUy^";
      e[7] = "h\u0011vo2dh\u0011a3>krZa->~u+0xi=";
      e[8] = "\u0019#\u00185Ex\u0015+\u0019~\fp\t#\u001b5hd\u0015\":yHr\u00198";
      e[9] = "/Z\u0016\u001dM\b$U\u0007R0\u00107R\u000e\u001b";
      e[10] = "^;\u000f'AeU4\u001eh!|Y8\u001c4";
      e[11] = void.class;
      f[11] = "java/lang/Void";
      e[12] = "eqcq~un~r>\u0019w{uru\"";
      e[13] = "+&\b\u001fN>+&\u001fCB11m\u001f]B$6\u001cK\b\u0011d";
      e[14] = "=\u0007Qu\u001f%!\u001dS)\u000511\u001e\u00188\u000197\u001bBu\f ;[C2C\u0015>\u0010[>\u0003$\u0010\u0014E>";
      e[15] = "a^4F\u0014=}D6\u001a\u000e)mG}\u000b\n!kB'F\u00078g\u0002!\r\b,k^},\u0014)ya<\f\u0003";
      e[16] = "@\u0019\u0016f3<\u0019\nWhU!\u0016\u001fMd9\u0013B[\u00179lDG\u000f\\gh\u007f\u0015\u0003\u0010\u007fUx\u0004\b\u0014c(<\u0007\u000eF\u0003";
      e[17] = "y\"*=ys#51VΊ\u001a%.b01dyu33A";
      e[18] = "Ul\u0012\u001bA/\u0000h\u0014\u00179;\u0007?w\f^*\u0006)S\u00079l\b>T\u0007]m\u00000_v\u0006o\u0015-I\u001c\u0006-\r>/F\u0000,[)IOT0TS";
      e[19] = "H\t#>\boD\u0013o>3h\u0011\u0017#jtxx\u0001:x\n&\u0019\u0012&x3&\u0002\u000eg<J*\u0018Bg\u0007";
      e[20] = "Xg\u0011E>Y\u0002p\n.Л0\u0004kYHvNX0\bK\u0006\u000b\u0004p\n^{T\u000fu\u0004.";
      e[21] = "M~^\u0007&&\u0017iEl˵OYvXU..JjX";
      e[22] = ">udK\u0019^db\u007f Ӷ7az`]@E=$b\u0019";
      e[23] = "tK#\u00150Xu\u0011*\\NL$\u001c?\u000b\u0019\u001e|HdZN\u0019?J>\u00016@,\u000b0";
      e[24] = "Sg%D\"p\u0006c#HZd\u00014@S=u\u0000\"dXZ3\u000e5cX>2\u0006;h)dn\u0000#iMef\u000e(\u0018\u0019cs]\"~\u00107oRX";
      e[25] = "\b\t?rJ0[\f`w+-a^;zPp\u0005_3t[\u0001_\u00035lZe^\u000b;g+";
      e[26] = "\u0012wsEU]\u001bz \\h\u0017{4.T\u0013J\u001f5&Z\u0018;Ei B\u0019_Da.Ih";
      e[27] = "\u001c(Yz2)X+_(R(G\fN932OW\f ?/Q3\r(1$ ";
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
               var12 = b(445624657570721L, 0L);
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
               var23 = b(445624657570721L, 0L);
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
               var23 = b(445624657570721L, 0L);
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
         if (var8 != 213 && var8 != 'a' && var8 != 'A' && var8 != 242) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 224) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == '$') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 213) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'a') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'A') {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_7E79E8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
