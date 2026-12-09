package org.rusherhack.client.impl;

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
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_8F57E9 extends ToggleableModule {
   public static Module_8F57E9 Ƚ;
   public static final NumberSetting<Integer> ɱ;
   private static final long a = C_D10D50.a(7910992954110459909L, -11313965795640571L, MethodHandles.lookup().lookupClass()).a(28423196336762L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[18];
   private static final String[] g = new String[18];

   static {
      long var20 = a ^ 58801524582069L;
      b();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)((int)(var20 << var12 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[3];
      int var16 = 0;
      String var15 = "©9Ö\u0097Ùý Y\u0097¹\thôT\u0016d \u009d¤²U\u001b®\t|ãîÓ\u00983Þ®\u0002»ÒL\u0003}ô\u001f\u0014\u0091ÒÒ«ÃQO XK\u0005cæ8\u0000ièìÎ\u008d+\u0094\u0019Ht\u0092-Wv\\h\u000bÁq\u008f\u0091Ðö`[ø\u0005X%G\u0082#R\u009cbHp\u009f-Ø8\u0088ë\r=åÖY\u0014í\u0087{¯¨`µVor9\u001eª<¾&«#·\u0093%o»;Ì\u0087\u0091IÙÑÉ|\u0017";
      int var17 = "©9Ö\u0097Ùý Y\u0097¹\thôT\u0016d \u009d¤²U\u001b®\t|ãîÓ\u00983Þ®\u0002»ÒL\u0003}ô\u001f\u0014\u0091ÒÒ«ÃQO XK\u0005cæ8\u0000ièìÎ\u008d+\u0094\u0019Ht\u0092-Wv\\h\u000bÁq\u008f\u0091Ðö`[ø\u0005X%G\u0082#R\u009cbHp\u009f-Ø8\u0088ë\r=åÖY\u0014í\u0087{¯¨`µVor9\u001eª<¾&«#·\u0093%o»;Ì\u0087\u0091IÙÑÉ|\u0017"
         .length();
      char var14 = 16;
      int var13 = -1;

      while (true) {
         byte[] var19 = var11.doFinal(var15.substring(++var13, var13 + var14).getBytes("ISO-8859-1"));
         String var29 = a(var19).intern();
         int var10001 = -1;
         var18[var16++] = var29;
         if ((var13 += var14) >= var17) {
            b = var18;
            c = new String[3];
            Cipher var1;
            var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

            for (int var2 = 1; var2 < 8; var2++) {
               var10003[var2] = (byte)((int)(var20 << var2 * 8 >>> 56));
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var0 = new long[2];
            int var4 = 0;
            String var5 = "Aé\u0001}17½\u0012]n2È¶ùæ\u008e";
            int var6 = "Aé\u0001}17½\u0012]n2È¶ùæ\u008e".length();
            byte var3 = 0;

            do {
               var10001 = var3;
               var3 += 8;
               byte[] var7 = var5.substring(var10001, var3).getBytes("ISO-8859-1");
               var10001 = var4++;
               long var8 = ((long)var7[0] & 255L) << 56
                  | ((long)var7[1] & 255L) << 48
                  | ((long)var7[2] & 255L) << 40
                  | ((long)var7[3] & 255L) << 32
                  | ((long)var7[4] & 255L) << 24
                  | ((long)var7[5] & 255L) << 16
                  | ((long)var7[6] & 255L) << 8
                  | (long)var7[7] & 255L;
               byte[] var10 = var1.doFinal(
                  new byte[]{
                     (byte)((int)(var8 >>> 56)),
                     (byte)((int)(var8 >>> 48)),
                     (byte)((int)(var8 >>> 40)),
                     (byte)((int)(var8 >>> 32)),
                     (byte)((int)(var8 >>> 24)),
                     (byte)((int)(var8 >>> 16)),
                     (byte)((int)(var8 >>> 8)),
                     (byte)((int)var8)
                  }
               );
               long var10004 = ((long)var10[0] & 255L) << 56
                  | ((long)var10[1] & 255L) << 48
                  | ((long)var10[2] & 255L) << 40
                  | ((long)var10[3] & 255L) << 32
                  | ((long)var10[4] & 255L) << 24
                  | ((long)var10[5] & 255L) << 16
                  | ((long)var10[6] & 255L) << 8
                  | (long)var10[7] & 255L;
               byte var34 = -1;
               var0[var10001] = var10004;
            } while (var3 < var6);

            short var32 = 2731;
            long var35 = 221609520284017396L ^ var20;
            long var36 = 4046528679800295619L;
            int var37 = (int)var0[0];
            int var10005 = 1;
            long var39 = 4048566250011935306L;
            Integer var38 = var37;
            boolean var10006 = true;
            long var41 = 4048566250011935306L;
            Integer var40 = 5;
            var10005 = (int)var0[1];
            boolean var10007 = true;
            long var43 = 4048566250011935306L;
            NumberSetting var24 = new NumberSetting<>("FpsCap", var38, var40, var10005);
            long var28 = 4046608841934219167L;
            ɱ = var24.clampMin();
            return;
         }

         var14 = var15.charAt(var13);
      }
   }

   public Module_8F57E9() {
      long var1 = a ^ 103342462318349L;
      int var10001 = 3 & 5;
      short var10004 = 13848;
      long var10005 = 2270013657261445118L ^ var1;
      short var8 = 24063;
      long var10006 = 4537280882291008538L ^ var1;
      var10006 = -6226315499568042485L;
      super("LagReducer", "Limits your FPS when you are not tabbed into the game", ModuleCategory.MISC);
      long var10003 = -6226595382122035760L;
      Ƚ = this;
      boolean var4 = true;
      Setting[] var3 = new Setting[var10001];
      boolean var5 = true;
      int var6 = 3 ^ 3;
      boolean var9 = true;
      long var7 = -6226287438663854154L;
      var3[var6] = ɱ;
      d<"z">(this, var3, -6226406381571561264L, var1);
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

   private static String c(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 4211;
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/Module_8F57E9", var10);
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = c(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Module_8F57E9" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      } else {
         Object var5 = f[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 57;
               case 1 -> 9;
               case 2 -> 63;
               case 3 -> 40;
               case 4 -> 45;
               case 5 -> 53;
               case 6 -> 51;
               case 7 -> 17;
               case 8 -> 44;
               case 9 -> 49;
               case 10 -> 15;
               case 11 -> 46;
               case 12 -> 61;
               case 13 -> 12;
               case 14 -> 5;
               case 15 -> 25;
               case 16 -> 33;
               case 17 -> 31;
               case 18 -> 48;
               case 19 -> 42;
               case 20 -> 10;
               case 21 -> 7;
               case 22 -> 50;
               case 23 -> 37;
               case 24 -> 2;
               case 25 -> 52;
               case 26 -> 11;
               case 27 -> 27;
               case 28 -> 41;
               case 29 -> 54;
               case 30 -> 59;
               case 31 -> 3;
               case 32 -> 21;
               case 33 -> 34;
               case 34 -> 4;
               case 35 -> 29;
               case 36 -> 35;
               case 37 -> 56;
               case 38 -> 8;
               case 39 -> 60;
               case 40 -> 24;
               case 41 -> 18;
               case 42 -> 20;
               case 43 -> 43;
               case 44 -> 58;
               case 45 -> 30;
               case 46 -> 47;
               case 47 -> 22;
               case 48 -> 23;
               case 49 -> 36;
               case 50 -> 14;
               case 51 -> 62;
               case 52 -> 1;
               case 53 -> 55;
               case 54 -> 32;
               case 55 -> 6;
               case 56 -> 38;
               case 57 -> 0;
               case 58 -> 19;
               case 59 -> 16;
               case 60 -> 39;
               case 61 -> 13;
               case 62 -> 28;
               default -> 26;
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

            g[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      f[0] = "\u0017\r3Ipy\u000b\u00171\u0015jm\u001b\u0014z\u0004ne\u001d\u0011 Ic|\u0011Q2\u0002cx\r\r1Ioc\u001c\n8\u0002,A\u0017\u001b!\u000bgO\u0019\u000b1\u0000m~\u0001";
      f[1] = "8Ik80\u0016$Sid*\u00024P\"u.\n2Ux8+\u000e'W\"Ą";
      f[2] = "\u0013RjAY1\u000fHh\u001dC%\u001fK#\fG-\u0019NyAJ4\u0015\u000ek\nJ0\tRhAF+\u0018Ua\n\u0005\t\u0013Dx\u0003N";
      f[3] = "}&\u0001b}|T\u001f\u001dx\u007f N\u000b\r{41I\u0018\u000b>i7R\u001e\u0007~}|u\u000f\u001ads<AQ";
      f[4] = void.class;
      g[4] = "java/lang/Void";
      f[5] = "z@\u0018;EofZ\u001ag_{vYQvXhp\u001c\fpCn|\\\u0018;yoxP\u001agd\u007faF\u0016{P";
      f[6] = "Qf\u0018\u0000P\u0019Zi\tO7\u001bOb\t\u0004\f";
      f[7] = int.class;
      g[7] = "java/lang/Integer";
      f[8] = "\b\\EMT\u0000\u0014FG\u0011N\u0014\u0004E\f\u0000J\u001c\u0002@VMG\u0005\u000e\u0000W\n\b\u0002\u000e@F\fQ[0GL\u0007I\u0002$AL\u0017C\u001b\u0013fC\rB\u0019\u0002\\`\u0002U\u0010";
      f[9] = "irtE%,b}e\nX4qzlC";
      f[10] = " /(\u0000\u0010b+ 9Oql +=\u0015";
      f[11] = "c\u0001jO?\u0003b\u0015o-ɷ>c\u0001jO?\u0003b\u0015o";
      f[12] = "D7SD%uG+\u0018CYa\u00105\t\\%v\u0007\u0001\u0005[%z\u001b5\u0013'cc\u0012>\bF0}\u001d#h\u001cbq\u0012(\u0005M2$DZ";
      f[13] = "anz\u007fGW3?}p6F44b`qV]m \u007fJG;<}q[8anz\u007fGW3?}p6";
      f[14] = "\n\u001eaQ7]\u000b\nd3ȳ`M\u001dc\u000e5QL\u0002<X";
      f[15] = "%!:G7Xu&g.\u0015!G\t^\u00173\u0004u%fG4Y";
      f[16] = "\u0004\u0017x]&\bYD7^DN9K`\u000f4\u001d[\u00165_6b\u0007\u001cf\u0010;\u0000ZI6\u0012D";
      f[17] = "\"hV)J\b#w\t\u007f5R}d\rlpX\u007f\rSq\u000b\u0004f<RnTR\u0019";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4]);
            f[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field o(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field p(Class var0, String var1, Class var2) {
      Field var3 = o(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = p(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field E(long var0, long var2) {
      int var4 = C(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               f[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
                  if (var13 != null) {
                     f[var4] = var13;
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
               var12 = D(764464712379948L, 0L);
            }
         }
      }
   }

   private static Method o(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method p(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = o(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = p(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method F(long var0, long var2) {
      int var4 = C(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = D(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = o(var23, var10, var15, var13, var14);
            if (var26 != null) {
               f[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(764464712379948L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = p(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     f[var4] = var19;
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
               var23 = D(764464712379948L, 0L);
            }
         }
      }
   }

   private static MethodHandle h(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 230 && var8 != 234 && var8 != 'a' && var8 != 212) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'z') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 254) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 230) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 234) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'a') {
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

   private static Object h(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = h(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("h".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Module_8F57E9" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
