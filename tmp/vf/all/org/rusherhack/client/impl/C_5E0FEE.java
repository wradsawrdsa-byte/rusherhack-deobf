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
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.core.command.CommandUtils;
import org.rusherhack.local.LocalAccess;

@Deprecated
public final class C_5E0FEE extends ʀ<C_5AF704> {
   private static final long c = C_D10D50.a(-8309632939028331127L, 6149948011700512292L, MethodHandles.lookup().lookupClass()).a(59241880466946L);
   private static final String[] n;
   private static final String[] o;
   private static final Map p = new HashMap(13);
   private static final Object[] q = new Object[20];
   private static final String[] r = new String[20];

   public C_5AF704 Ϗ(JsonElement var1) {
      long var2 = c ^ 62933338747177L;
      JsonObject var5;
      class_1299 var4 = (class_1299)e<"é">(
         e<"s">(
            e<"é">(
               e<"é">(
                  var5 = e<"é">(var1, -6375828850823586566L, var2),
                  e<"s">(d<"t">(30111, 47755729970878982L ^ var2), -6375891990053655600L, var2),
                  -6375739635399348388L,
                  var2
               ),
               -6376130269779570141L,
               var2
            ),
            -6376353157765262320L,
            var2
         ),
         -6376242296767509654L,
         var2
      );
      int var6 = e<"é">(
         e<"é">(var5, e<"s">(d<"t">(12811, 211035277502029201L ^ var2), -6375930908881300834L, var2), -6375739635399348388L, var2), -6376055591663506199L, var2
      );
      return new C_5AF704(var4, var6);
   }

   public C_5E0FEE() {
      long var1 = c ^ 60637757810698L;
      super(BlockReference.$(d<"t">(17657, 3229902487902401089L ^ var1)), CommandUtils.$(d<"t">(28371, 5106869561479403624L ^ var1)));
   }

   static {
      d();
      long var0 = c ^ 48352874415646L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[4];
      int var7 = 0;
      String var6 = "ä¯©\u0010\u0005E\u0086\u0097ÀÛ\u0005Êsà\u0094\u001d\u0010|\\x\u0091u6ðRxÈ¶ØðÅZ\u0097";
      int var8 = "ä¯©\u0010\u0005E\u0086\u0097ÀÛ\u0005Êsà\u0094\u001d\u0010|\\x\u0091u6ðRxÈ¶ØðÅZ\u0097".length();
      char var5 = 16;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = d(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     n = var9;
                     o = new String[4];
                     return;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var19;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label27;
                  }

                  var6 = "\u001e\u0006ß«\u009d«\u001dU_É;Î»$Rõ¯ýôm<ð\u001dÛ |\u0000¹2\u001dÂ|Ý\u0091\u0088D}ãxæ¢÷ë¦Iº\u0085©Í\u0004Þ½Jì8L/";
                  var8 = "\u001e\u0006ß«\u009d«\u001dU_É;Î»$Rõ¯ýôm<ð\u001dÛ |\u0000¹2\u001dÂ|Ý\u0091\u0088D}ãxæ¢÷ë¦Iº\u0085©Í\u0004Þ½Jì8L/".length();
                  var5 = 24;
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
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

   private static String d(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 2075;
      if (o[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])p.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               p.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_5E0FEE", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = n[var5].getBytes("ISO-8859-1");
         o[var5] = d(((Cipher)var4[0]).doFinal(var9));
      }

      return o[var5];
   }

   private static Object d(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = d(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_5E0FEE" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (r[var4] != null) {
         return var4;
      } else {
         Object var5 = q[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 31;
               case 1 -> 55;
               case 2 -> 53;
               case 3 -> 13;
               case 4 -> 56;
               case 5 -> 3;
               case 6 -> 4;
               case 7 -> 25;
               case 8 -> 58;
               case 9 -> 29;
               case 10 -> 0;
               case 11 -> 24;
               case 12 -> 14;
               case 13 -> 40;
               case 14 -> 33;
               case 15 -> 60;
               case 16 -> 12;
               case 17 -> 42;
               case 18 -> 16;
               case 19 -> 45;
               case 20 -> 49;
               case 21 -> 43;
               case 22 -> 10;
               case 23 -> 18;
               case 24 -> 27;
               case 25 -> 7;
               case 26 -> 15;
               case 27 -> 22;
               case 28 -> 41;
               case 29 -> 21;
               case 30 -> 62;
               case 31 -> 19;
               case 32 -> 9;
               case 33 -> 11;
               case 34 -> 51;
               case 35 -> 57;
               case 36 -> 38;
               case 37 -> 59;
               case 38 -> 48;
               case 39 -> 52;
               case 40 -> 39;
               case 41 -> 20;
               case 42 -> 30;
               case 43 -> 28;
               case 44 -> 46;
               case 45 -> 17;
               case 46 -> 23;
               case 47 -> 61;
               case 48 -> 50;
               case 49 -> 34;
               case 50 -> 2;
               case 51 -> 54;
               case 52 -> 47;
               case 53 -> 6;
               case 54 -> 8;
               case 55 -> 1;
               case 56 -> 44;
               case 57 -> 5;
               case 58 -> 26;
               case 59 -> 37;
               case 60 -> 35;
               case 61 -> 36;
               case 62 -> 63;
               default -> 32;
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

            r[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void d() {
      q[0] = "1?\u000f]h<-%\r\u0001r(=&F\u0010v ;#\u001c]s$.!Fº";
      q[1] = "D\u0001G\u001dj7H\tFV#?T\u0001D\u001dG+H\u0000o_h5B\u0000^";
      q[2] = "tp5\u0013$%hj7O>1xi|^:9~l&\u0013?=kn|ё";
      q[3] = "Sc-\nD\u0010Sc:VH\u001fI(:HH\nNYh\u0016\u0010@";
      q[4] = "0ugprv;zv?\u000fn(}\u007fv";
      q[5] = "\u007fDdu\u0012\u0016aL~:s\u0013aL}z]\u000f";
      q[6] = int.class;
      r[6] = "java/lang/Integer";
      q[7] = "T|/uT\u0004Hf-)N\u0010Xef8J\u0018^`<uG\u0001R .>G\u0005N|-uE\u001eVc)5B_Z|/ud\u001dTm#\tC\u0017^|-5E\u0014";
      q[8] = "\u00175@&g\b\u000b/Bz}\u001c\u001b,\tkz\u000f\u001diDgx\u0010\u0019)C&V\u0012\u0015*Ffq(\f.K{";
      q[9] = "3Wi\u0001\u001b(?_hJR #Wj\u000164?VKM\u0016\"3L";
      q[10] = "PPrp\u0018/[_c?y!PTge";
      q[11] = "(5\u001ezRW}g\u001ai0\f\u007f+\u001ep\\>/gO'0Rym\u001dwJ\u0013vn\u0013\u0017\u000b\u0018\u007ff\u001af\u0001\b*/~";
      q[12] = "\u001f\u0005h[\u0002'XM>QoxKC\u001eP4k\\^1Do,M\u00054K\u0015mB\u0006:+";
      q[13] = "P$ R*.Z4u\u001bN0\u0006)M\\-nTn#[s>QU";
      q[14] = "R\u0012X~g!AI\u001f\u0017σH\b\u0011ZgixOY\fm\u0004qL\u0015\f.m*R\u0010_\u0017";
      q[15] = "+v%\u000b\u0011\u007fl>s\u0001| \u007f0S\u0000=)nL&\u0002\u00112+}|\u0002\u0005v\u0012";
      q[16] = "*\u0018\t}8{n\u0005S4T0\u0017AY?7|m\u0000V<9\u001c,\u0011\bf4fm\u001e\u000bhT";
      q[17] = "\";v\u0018\u000e^y19W1I\u001ff-\u001cR\u0005e'\"\u001f\\e$6|EQ\u001fe9\u007fK1";
      q[18] = "CcgG\u0017;G{9\u001du/\u0010y\u0003C\u001ez\u001eey\u0002\u0011y\u0010\u0005:BJ0\u00105}\n\u001c:}";
      q[19] = "`\f~67n'D(<Z14J\b=\u0018%>P\u0006,832JAx<:fT:|$d<6";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = q[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(r[var4]);
            q[var4] = var5;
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
      Object var5 = q[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = r[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = g(var12, var10, var11);
            if (var13 != null) {
               q[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = h(var14[var15], var10, var11);
                  if (var13 != null) {
                     q[var4] = var13;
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
               var12 = n(768062616381146L, 0L);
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
      Object var5 = q[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = r[var4];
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
               q[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = n(768062616381146L, 0L);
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
                     q[var4] = var19;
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
               var23 = n(768062616381146L, 0L);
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
         if (var8 != 'W' && var8 != 254 && var8 != 244 && var8 != 230) {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 233) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 's') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'W') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 254) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 244) {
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

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_5E0FEE" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
