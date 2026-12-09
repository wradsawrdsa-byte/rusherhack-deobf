package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import java.io.File;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1299;
import org.rusherhack.local.LocalAccess;

public final class C_BAE75E extends ʀ<C_A6BD67> {
   private static final long c = C_D10D50.a(-4530231502809557445L, 582382121620754367L, MethodHandles.lookup().lookupClass()).a(208788289234630L);
   private static final String n;
   private static final Object[] o = new Object[32];
   private static final String[] p = new String[32];

   public C_BAE75E(String var1, String var2) {
      super(var1, var2);
   }

   public void Ԉ(class_1299<?> var1) {
      long var2 = c ^ 11534097266560L;
      d<"S">(this, var1, -7840478188059819791L, var2);
      d<"S">(d<"S">(this, -7840154559735331649L, var2), new C_A6BD67(var1), -7840246194152188397L, var2);
   }

   public C_BAE75E(String var1, File var2) {
      super(var1, var2);
   }

   public C_A6BD67 ͷ(JsonElement var1) {
      long var2 = c ^ 60661323306813L;
      class_1299 var4 = (class_1299)d<"S">(
         d<"ä">(
            d<"S">(
               d<"S">(d<"S">(var1, 3715012412697942376L, var2), d<"ä">(n, 3714534134101735405L, var2), 3715329018541793725L, var2), 3714842328169312195L, var2
            ),
            3714706676504551052L,
            var2
         ),
         3714950032283742477L,
         var2
      );
      return new C_A6BD67(var4);
   }

   public boolean ƿ(class_1299<?> var1) {
      long var2 = c ^ 130012740401342L;
      String[] var10000 = d<"ä">(-7202179914296640418L, var2);
      Iterator var6 = d<"S">(d<"S">(this, -7202292969844438143L, var2), -7201956054097476421L, var2);
      String[] var4 = var10000;

      while (d<"S">(var6, -7201886062948296607L, var2)) {
         int var7 = d<"Í">((C_A6BD67)d<"S">(var6, -7202349487119444665L, var2), -7201570116097203450L, var2).equals(var1);

         while (var7 != 0) {
            var7 = 2 ^ 3;
            int var10002 = 2 ^ 3;
            if (var4 != null) {
               return (boolean)var7;
            }
         }
      }

      boolean var8 = true;
      return false;
   }

   public boolean Ҭ(class_1299<?> var1) {
      long var2 = c ^ 3261402646443L;
      return d<"S">(d<"S">(this, -6694279249040558956L, var2), (Predicate<C_A6BD67>)var1x -> {
         long var2x = c ^ 119293372017295L;
         return d<"Í">(var1x, -8196559691215523529L, var2x).equals(var1);
      }, -6693898520932979508L, var2);
   }

   static {
      d();
      long var0 = c ^ 8025440666096L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("k\u0082Q¶Y´\u0001ÿ¾@÷Ã\u0004ægÐ".getBytes("ISO-8859-1"));
      String var5 = d(var4).intern();
      byte var10001 = -1;
      n = var5;
   }

   private static String d(byte[] var0) {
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

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (p[var4] != null) {
         return var4;
      } else {
         Object var5 = o[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 7;
               case 1 -> 63;
               case 2 -> 18;
               case 3 -> 62;
               case 4 -> 59;
               case 5 -> 41;
               case 6 -> 51;
               case 7 -> 22;
               case 8 -> 26;
               case 9 -> 5;
               case 10 -> 10;
               case 11 -> 45;
               case 12 -> 49;
               case 13 -> 23;
               case 14 -> 60;
               case 15 -> 44;
               case 16 -> 31;
               case 17 -> 30;
               case 18 -> 1;
               case 19 -> 42;
               case 20 -> 29;
               case 21 -> 43;
               case 22 -> 34;
               case 23 -> 52;
               case 24 -> 17;
               case 25 -> 13;
               case 26 -> 39;
               case 27 -> 50;
               case 28 -> 56;
               case 29 -> 12;
               case 30 -> 58;
               case 31 -> 55;
               case 32 -> 3;
               case 33 -> 16;
               case 34 -> 53;
               case 35 -> 28;
               case 36 -> 35;
               case 37 -> 24;
               case 38 -> 47;
               case 39 -> 61;
               case 40 -> 40;
               case 41 -> 4;
               case 42 -> 48;
               case 43 -> 8;
               case 44 -> 33;
               case 45 -> 57;
               case 46 -> 0;
               case 47 -> 19;
               case 48 -> 46;
               case 49 -> 9;
               case 50 -> 21;
               case 51 -> 38;
               case 52 -> 36;
               case 53 -> 27;
               case 54 -> 20;
               case 55 -> 54;
               case 56 -> 37;
               case 57 -> 14;
               case 58 -> 15;
               case 59 -> 6;
               case 60 -> 25;
               case 61 -> 11;
               case 62 -> 32;
               default -> 2;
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

            p[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void d() {
      o[0] = "tn$/,/tn3s  n%3m 5iTa3x\u007f";
      o[1] = "o\u0006\u001a9\u001aJd\t\u000bvgRw\u000e\u0002?";
      o[2] = "t-\"@aWj%8\u000f\u0000Rj%;O.N";
      o[3] = "G&\u0007uf8K.\u0006>/0W&\u0004uK$K'/7d:A'\u001e";
      o[4] = "px\\?.dlb^c4p|a\u0015r0xzdO?=av$Ne5}l$Ts6t|~H?\f}~s^c\u0011tlyZv9";
      o[5] = "{O_[?KwG^\u0010vCkO\\[\u0012WwN}\u00172A{T";
      o[6] = "b\u000f[7x&i\u0000Jx\u0019(b\u000bN\"";
      o[7] = "\u001ee/9p\\\u0002\u007f-ejH\u0012|ftn@\u0014y<9kD\u0001{fϢ";
      o[8] = boolean.class;
      p[8] = "java/lang/Boolean";
      o[9] = "+\u0007W#q\u001e5\u000fMl\u0013\u00022\u0012";
      o[10] = "h9dE\u0000rt#f\u0019\u001afd -\b\u001enb%wE\u001bjw'-˫";
      o[11] = "i\t\u000fhJvu\u0013\r4Pbe\u0010F%Tjc\u0015\u001chQnv\u0017Fĸ";
      o[12] = "\u0019&\u001c\u00027/\u0007.\u0006MP.\u00165\u000b\u0017v(";
      o[13] = ":N\\%g\u0007&T^y}\u00136W\u0015hy\u001b0RO%|\u001f%P\u0015ρ";
      o[14] = ")Ox+,@\\os$=\u000f!w`#4FI";
      o[15] = "X#m*/PF+wegP\\!o\"nK\u001c\u0012i.eLQ#o.";
      o[16] = " \u0014;ZNmv\u0013|$D16\u0015dHvazD3$\\crD=\u001bB!-u9\u001c\u001af8\u00168FQ1J";
      o[17] = "^\u0010a`T\u0017\r\u0007a6/̔cCe \u001e\u0014\u0002\u0001.3WkSG#'D\u0007\u0007\u001ba,/";
      o[18] = ">*BmR^|aQ$-Pimv'vC~pY3-B;)\u000eb\u0012\\yv?";
      o[19] = "xi\u0000\f\t\u001c,5B\u0007bҶH=\u001cN\u001c\u001fyk\u001b\t";
      o[20] = "\u0016M\u0003-V\u0011DP\u001a fPEV\u00182\u000bkF3\u0016\"\r\u0013J\b\u0001s\u001eT(\u000e\u0007'\u000fD\u0017S\u0013,\u0007*";
      o[21] = "\u0018/\u0014n{RK8\u00148\u0000Ҋ%,Jk~A\u0014zM,\u0000\u0013]-B=?NI&JS";
      o[22] = "YU\rguY\u000bH\u0014jE\u000b\u000bGq:)\u001f\u0007W\u001e8.R]+L~.\u000b\t\u0014\u0011j%\u0003g";
      o[23] = "E&RM\u0014{\u0005sWFem~4W\u000eT\u007fA*\u0015Qe<AqY\bZ\"\u0003.h";
      o[24] = "\fi\u001c1t,[mS>\u0005&Q}]^9,Am]1;+\f7!";
      o[25] = "hF\u0002h9\n(\u001e\u001b(\u0000ȲWB\u001eoa\\l\u0010\u0003vll";
      o[26] = "}x\u0007@\u0016H}jDE,պL#FB\u0010L}|\\R]0";
      o[27] = " 6V\u001bszyqH\u000e\fsv15\f3$*s\n\u0012q{\u001bw\u000e\f=cz5E\u001ft\u001c";
      o[28] = "L4\u0002`UG\u000e\u007f\u0011)*I\u001bs6*h]\u0011i8;HK\u001ds\u007fjQE\u001cp\u00193\u0016[\t\u000f";
      o[29] = "\u0017w1r+;\u0016-z%Y7@3\nt5%M3ev2h\u0017O";
      o[30] = "B(F\u0000\t\u0002\u00105_\r9X\u0000;@\bE^\u0006V\n\u0005\u0004V\r:]\u0001KY|";
      o[31] = "\u0011PrD\u0011/FT=K`#HO\tF\u0010?!\t7@\t-\u001eT#K\u0001C";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = o[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(p[var4]);
            o[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field g(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field h(Class var0, String var1, Class var2) {
      Field var3 = g(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = h(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field o(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = o[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = p[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = g(var12, var10, var11);
            if (var13 != null) {
               o[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = h(var14[var15], var10, var11);
                  if (var13 != null) {
                     o[var4] = var13;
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
               var12 = n(445303966381922L, 0L);
            }
         }
      }
   }

   private static Method g(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method h(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = g(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = h(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method p(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = o[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = p[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = n(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = g(var23, var10, var15, var13, var14);
            if (var26 != null) {
               o[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = n(445303966381922L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = h(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     o[var4] = var19;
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
               var23 = n(445303966381922L, 0L);
            }
         }
      }
   }

   private static MethodHandle d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 205 && var8 != 'T' && var8 != 202 && var8 != 'w') {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'S') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 228) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 205) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'T') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 202) {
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

   private static Object d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = d(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_BAE75E" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
