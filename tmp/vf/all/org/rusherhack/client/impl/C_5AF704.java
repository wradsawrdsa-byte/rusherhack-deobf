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
import net.minecraft.class_1299;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.local.LocalAccess;

@Deprecated
public record C_5AF704() implements JsonSerializable {
   private final int ӡ;
   private final class_1299<?> Ԝ;
   private static final long a = C_D10D50.a(2644120570583453252L, 103681004024113241L, MethodHandles.lookup().lookupClass()).a(11843287481927L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[28];
   private static final String[] f = new String[28];

   public boolean Ű(JsonElement var1) {
      int var10000 = 3 ^ 3;
      boolean var10002 = true;
      return (boolean)var10000;
   }

   public JsonElement ķ() {
      long var1 = a ^ 9833435699981L;
      JsonObject var4 = new JsonObject();
      short var10000 = 2065;
      long var10001 = 8669224067276253609L ^ var1;
      short var10004 = 20025;
      long var10005 = 7185739282985906048L ^ var1;
      b<"º">(
         var4,
         b<"î">("entityType", 7996390783161567784L, var1),
         b<"º">(b<"º">(b<"é">(7997146158616063288L, var1), b<"É">(this, 7997249025109758999L, var1), 7996712758722477590L, var1), 7996291494761175606L, var1),
         7996164259070676575L,
         var1
      );
      b<"º">(
         var4,
         b<"î">("i*f*x", 7997001224259656681L, var1),
         b<"î">(b<"É">(this, 7996898319709352488L, var1), 7997066739915010160L, var1),
         7996936402727104609L,
         var1
      );
      return var4;
   }

   public class_1299<?> ï() {
      long var1 = a ^ 4179531619064L;
      long var10001 = 3390898951259411938L;
      return this.Ԝ;
   }

   public int Ŝ() {
      long var1 = a ^ 132075949617289L;
      long var10001 = 395965240531999148L;
      return this.ӡ;
   }

   public C_5AF704(class_1299<?> var1, int var2) {
      this.Ԝ = var1;
      this.ӡ = var2;
   }

   static {
      a();
      long var0 = a ^ 119537997711316L;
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
      String var6 = "\u008c¶e6ÈË\u0099ÆFDDNT\u009düÿ \u00ad²rã\u0019Yxö\"¾ÄÙdËe\u0016b§\u0001uÐ{ÙyGþT\u0000á)>0";
      int var8 = "\u008c¶e6ÈË\u0099ÆFDDNT\u009düÿ \u00ad²rã\u0019Yxö\"¾ÄÙdËe\u0016b§\u0001uÐ{ÙyGþT\u0000á)>0".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 20294;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_5AF704", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_5AF704" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 11;
               case 1 -> 27;
               case 2 -> 16;
               case 3 -> 57;
               case 4 -> 22;
               case 5 -> 17;
               case 6 -> 24;
               case 7 -> 4;
               case 8 -> 10;
               case 9 -> 48;
               case 10 -> 31;
               case 11 -> 19;
               case 12 -> 43;
               case 13 -> 63;
               case 14 -> 6;
               case 15 -> 23;
               case 16 -> 38;
               case 17 -> 7;
               case 18 -> 53;
               case 19 -> 54;
               case 20 -> 13;
               case 21 -> 37;
               case 22 -> 25;
               case 23 -> 46;
               case 24 -> 8;
               case 25 -> 39;
               case 26 -> 51;
               case 27 -> 5;
               case 28 -> 0;
               case 29 -> 29;
               case 30 -> 1;
               case 31 -> 21;
               case 32 -> 45;
               case 33 -> 3;
               case 34 -> 12;
               case 35 -> 62;
               case 36 -> 26;
               case 37 -> 15;
               case 38 -> 56;
               case 39 -> 18;
               case 40 -> 33;
               case 41 -> 9;
               case 42 -> 47;
               case 43 -> 55;
               case 44 -> 58;
               case 45 -> 28;
               case 46 -> 60;
               case 47 -> 40;
               case 48 -> 61;
               case 49 -> 34;
               case 50 -> 49;
               case 51 -> 32;
               case 52 -> 2;
               case 53 -> 35;
               case 54 -> 30;
               case 55 -> 52;
               case 56 -> 41;
               case 57 -> 59;
               case 58 -> 36;
               case 59 -> 50;
               case 60 -> 44;
               case 61 -> 20;
               case 62 -> 14;
               default -> 42;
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
      e[0] = "[X4=\btGB6a\u0012`WA}p\u0016hQD'=\u0013lDF}ѿ";
      e[1] = "#\u0010U\u001dSs/\u0018TV\u001a{3\u0010V\u001d~o/\u0011}_Qq%\u0011L";
      e[2] = boolean.class;
      f[2] = "java/lang/Boolean";
      e[3] = int.class;
      f[3] = "java/lang/Integer";
      e[4] = "8WA\u0010{\u00108WVLw\u001f\"\u001cVRw\n%m\u0004\f/@";
      e[5] = "?v]ee\u0011?vJ9i\u001e%=J'i\u000b\"L\u001er:J";
      e[6] = "HA6G\u0018\\CN'\byRHE#R";
      e[7] = "\bEY\u001aSl\bENF_c\u0012\u000eNX_v\u0015\u007f\u001f\r\b5";
      e[8] = "0\u0016A)zh<\u001e@b3` \u0016B)Wt<\u0017cewb0\r";
      e[9] = "\u0006Sr\u0019\u0001}\r\\cV|e\u001e[j\u001f";
      e[10] = "R\u00167cQtY\u0019&,1mU\u0015$p";
      e[11] = void.class;
      f[11] = "java/lang/Void";
      e[12] = "QJ}lOWMP\u007f0UC]S4!QK[Vnl\\RW\u0016h'SF[J4\u0010XLZ]h\u0001RLJ]b6";
      e[13] = "0\r;E\t@;\u0002*\nnB.\t*AU";
      e[14] = "M^p0 5M^gl,:W\u0015gr,/Pd3'\u007fo";
      e[15] = ">l>Vh\u0000\"v<\nr\u00142uw\u001bv\u001c4p-V{\u000580,\fs\u0019\"06\u001ap\u00102j*VI\u0016#q5\u0014x\u0014#";
      e[16] = " \"s@/na%.\r\u001e0v?-\u0017r\u0002\"{wJ'U'?<\u001cw4e?p\u0013\u001eh!\")At9* }p";
      e[17] = ".!CS*|14L.Ĵ\u0017s/DAp-*,^\u0017L.%9\u0016Pp*:yC.";
      e[18] = "6\u001e\u001ansY)\u000b\u0015\u0013Ӽ2hI\nz+])\u0000\u001fz";
      e[19] = "^ps?}\b\\+r`\u0012\u001d\f$I\u007fu\f\r2mt\u0012J\u001apmyb\b\u001b%l\u0005-M\f3.yo\u0011\u000b+\u00115+\u001f\u0002(mz#\u001f\u0019H";
      e[20] = "-k\u0006\u0007k>xqSAR#\u001d>C@.sm|B\u0015/\u000f#z\u0001\u0004.\u007fa{T\u0005R";
      e[21] = "\u001b2\n\u000e}oNb\u0014T\u000f.Ci\r\u0004H>*7@\u0015fnEv\t\u0000fP\u001b2\n\u000e}oNb\u0014T\u000f";
      e[22] = "-\u0000IS\nZd\u0002\fEpQ}\u0013\u0017@'\u0003%GL\u0013p\u0004}@C\u001dKEz\u001d\u000e";
      e[23] = "\u0001\u0011K&?&\u001e\u0004D[ՍM_\rV>8,\u0002\u000eK$";
      e[24] = "\u001aHc=L\u007f\u0018\u0013bb#jH\u001cY}D{I\n}v#=^H}{S\u007f_\u001d|\u0007\u001dy\u001c\f}w_xI\r\u00017\u001ahF\u0010}x\u0012h]p";
      e[25] = "|FzF\u0016rcSu;ŏ\u0019!H}TL#xKg\u0002p";
      e[26] = "\u0002t9\u001d\u0012hS\u007f;I#~X\u0015$\u0003BdPNf\u0003\u001b~C>$\u0002N\u007f?";
      e[27] = ")\u0012\u0007<do.\u0010\u0017>\u0006?@A\u0016<zo0\u0003\u0017i{\u0013~\u0005Txzc<\u0004\u0001y\u0006";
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
               var12 = b(490745330118488L, 0L);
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
               var23 = b(490745330118488L, 0L);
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
               var23 = b(490745330118488L, 0L);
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
         if (var8 != 201 && var8 != 'o' && var8 != 233 && var8 != 'V') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 186) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 238) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 201) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'o') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 233) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_5AF704" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
