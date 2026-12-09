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
import net.minecraft.class_1792;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.local.LocalAccess;

@Deprecated
public record C_745ACA() implements JsonSerializable {
   private final int Ǧ;
   private final class_1792 Ҝ;
   private static final long a = C_D10D50.a(151477530104112770L, 6463703150462752292L, MethodHandles.lookup().lookupClass()).a(116041637772789L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[28];
   private static final String[] f = new String[28];

   public C_745ACA(class_1792 var1, int var2) {
      this.Ҝ = var1;
      this.Ǧ = var2;
   }

   public class_1792 է() {
      long var1 = a ^ 17190410056502L;
      long var10001 = 4520208972401355450L;
      return this.Ҝ;
   }

   public JsonElement ɶ() {
      long var1 = a ^ 123656180089443L;
      JsonObject var4 = new JsonObject();
      short var10000 = 11432;
      long var10001 = 5703628786526960418L ^ var1;
      short var10004 = 19858;
      long var10005 = 6894473617772632601L ^ var1;
      b<"á">(
         var4,
         b<"È">("item", -8075639734574391903L, var1),
         b<"á">(
            b<"á">(b<"L">(-8075541197280230739L, var1), b<"D">(this, -8075378779712873489L, var1), -8076058224661217064L, var1), -8075255839818809437L, var1
         ),
         -8075336309966619968L,
         var1
      );
      b<"á">(
         var4,
         b<"È">("eejet", -8075503618553575670L, var1),
         b<"È">(b<"D">(this, -8075676274633488538L, var1), -8075742742675370596L, var1),
         -8075867143186441704L,
         var1
      );
      return var4;
   }

   public boolean ͺ(JsonElement var1) {
      int var10000 = 3 & 4;
      boolean var10002 = true;
      return (boolean)var10000;
   }

   public int ρ() {
      long var1 = a ^ 90640162676692L;
      long var10001 = 1322454301446593233L;
      return this.Ǧ;
   }

   static {
      a();
      long var0 = a ^ 118582544714875L;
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
      String var6 = "2Í\u008fx\u0006\u008e\u001eÕD:\u008dÐe\u0095K+\u00105\u008d`\u0005cãb\u007fë\b*Æ4\u0085\u000f¥";
      int var8 = "2Í\u008fx\u0006\u008e\u001eÕD:\u008dÐe\u0095K+\u00105\u008d`\u0005cãb\u007fë\b*Æ4\u0085\u000f¥".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 6243;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_745ACA", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_745ACA" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 30;
               case 1 -> 58;
               case 2 -> 56;
               case 3 -> 42;
               case 4 -> 49;
               case 5 -> 28;
               case 6 -> 12;
               case 7 -> 4;
               case 8 -> 0;
               case 9 -> 62;
               case 10 -> 51;
               case 11 -> 46;
               case 12 -> 50;
               case 13 -> 21;
               case 14 -> 17;
               case 15 -> 19;
               case 16 -> 5;
               case 17 -> 57;
               case 18 -> 26;
               case 19 -> 29;
               case 20 -> 13;
               case 21 -> 39;
               case 22 -> 25;
               case 23 -> 3;
               case 24 -> 33;
               case 25 -> 27;
               case 26 -> 24;
               case 27 -> 63;
               case 28 -> 20;
               case 29 -> 22;
               case 30 -> 44;
               case 31 -> 60;
               case 32 -> 45;
               case 33 -> 16;
               case 34 -> 23;
               case 35 -> 35;
               case 36 -> 1;
               case 37 -> 52;
               case 38 -> 34;
               case 39 -> 61;
               case 40 -> 31;
               case 41 -> 40;
               case 42 -> 11;
               case 43 -> 37;
               case 44 -> 53;
               case 45 -> 7;
               case 46 -> 18;
               case 47 -> 2;
               case 48 -> 8;
               case 49 -> 55;
               case 50 -> 47;
               case 51 -> 38;
               case 52 -> 15;
               case 53 -> 9;
               case 54 -> 10;
               case 55 -> 6;
               case 56 -> 43;
               case 57 -> 41;
               case 58 -> 48;
               case 59 -> 14;
               case 60 -> 54;
               case 61 -> 32;
               case 62 -> 59;
               default -> 36;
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
      e[0] = "\u0011q\"\"c\u000f\rk ~y\u001b\u001dhko}\u0013\u001bm1\"x\u0017\u000eok`";
      e[1] = "1\u0003/[^e=\u000b.\u0010\u0017m!\u0003,[sy=\u0002\u0007\u0019\\g7\u00026";
      e[2] = boolean.class;
      f[2] = "java/lang/Boolean";
      e[3] = "{9Yl\u0016J{9N0\u001aEarN.\u001aPf\u0003\u001a{I\u0011";
      e[4] = "Q\u0000xBFtZ\u000fi\r'zQ\u0004mW";
      e[5] = "|\u001a\u001dRd\f|\u001a\n\u000eh\u0003fQ\n\u0010h\u0016a [E?U";
      e[6] = "-\u0010?8\f6!\u0018>sE>=\u0010<8!*!\u0011\u001dt\u0001<-\u000b";
      e[7] = "Eu~p\u0006'Nzo?{?]}fv";
      e[8] = "K\u007foKTH@p~\u00044QL||X";
      e[9] = void.class;
      f[9] = "java/lang/Void";
      e[10] = "]\u007f\u0007i?\u0012Vp\u0016&X\u0010C{\u0016mc";
      e[11] = int.class;
      f[11] = "java/lang/Integer";
      e[12] = "!\u001c,_\u001d =\u0006.\u0003\u00074-\u0005e\u0012\u0003<+\u0000?_\u000e%'@>\u0005\u00069=@\u0002\u0005\n8\u001b\u001a\"\u001d\u001c";
      e[13] = "\u0006C\u0010\u0004t=\u001aY\u0012Xn)\nZYIj!\f_\u0003\u0004g8\u0000\u001f\u0002C(?\u0000_\u0013Eqf\n^\u0019^c0\u001d\u001f4Eh<\fI\u0003ke<\u0000^\u0019";
      e[14] = ".4em\u0005s.4r1\t|4\u007fr/\ti3\u000e&zZ)";
      e[15] = "i\u0018*;\u0012\u0019i\u0018=g\u001e\u0016sS=y\u001e\u0003t\"o\"FB";
      e[16] = "*k\u0013\u007fxV/p\u0001\u007f\u0016]}|\u0010|zo)8J!/8+?\u0019&uYbf\u001er\u0016\u0003a}\u0000`q\u0004uy\u000b\u001b";
      e[17] = "\u001f\u001f[\u000b<~\u0006\u001cDdȠ\u0019F@X\u00041%\u0018\u0011NY^";
      e[18] = "\nC'xmt\u0013@8\u0017ͽ\u0013S\u001c$w`/\rM2*\u000f*\u0016Djoe}\u0007\\6\u0017";
      e[19] = "/\tw\u001cM\tw\u000f,\f}[\u007f\u0018\u0017\u001c\u001aJ~\u000e3\u0017}\u000fs\r~\u001f\fX\u007fJ2f@Ti\u001fw\u0019\u0006\b*\u0013OX\u0001Jb\u000fu\u0003\u001b\rlt";
      e[20] = "+3\rA\b9jg\u000f\\n }<\u0015T)0\u0014hP\u0004\u0004nk5\u0013ES^+3\rA\b9jg\u000f\\n";
      e[21] = "iE/\u0015ddpF0zǨ\u00039\u001an\u00106|dY/G";
      e[22] = "u\"6od\\=; n\r\u000eEm)/<[4:%hp\"x00gtS/<w+\r";
      e[23] = "w&Rl!Y\"+V9\u0018]\u007f \u000feO\u000f'tT9\u0018\tu.\u000fgv\fn<\u000f";
      e[24] = "k\u001c|JN=%\u0017=SvkZ\u0011-PG>+F!\u0017\u000bGgL4\u0018\u000f60@sTv";
      e[25] = "VZMla\u0005OYR\u0003җb_X\f<|Z\b\u0007@c";
      e[26] = "\u000fo<T\u000eGWigD>\u0015_~\\TY\u0004^hx_>ASk5WO\u0016_,y.\u0003\u001cJ#}_T\u0010\ro\u0004\u0010B\u0004Bi>KXCL\u0012";
      e[27] = "x0Ci)*\u007f$GbR1$\u001aBc3+,A\u0003y+|:0Tul0C";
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
               var12 = b(325223406130006L, 0L);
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
               var23 = b(325223406130006L, 0L);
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
               var23 = b(325223406130006L, 0L);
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
         if (var8 != 'D' && var8 != 'H' && var8 != 'L' && var8 != 's') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 225) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 200) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'D') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'H') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'L') {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_745ACA" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
