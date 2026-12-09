package org.rusherhack.client.api.utils.objects;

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
import org.rusherhack.client.api.utils.InputBuilder;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public enum PlayerRelation$State {
   NEUTRAL,
   ENEMY,
   FRIEND;

   // $VF: synthetic field
   private static final PlayerRelation$State[] à;
   private static final long a = C_D10D50.a(6965096223966268906L, -8344126810047337805L, MethodHandles.lookup().lookupClass()).a(25380960321967L);
   private static final Object[] b = new Object[17];
   private static final String[] c = new String[17];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 71576422711112L;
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
      String var5 = "\r£\u0007ëRÔ\u0092n\b\u0088;\u001eÄîv a\bCÛéáÞ\u001eaÙ";
      int var7 = "\r£\u0007ëRÔ\u0092n\b\u0088;\u001eÄîv a\bCÛéáÞ\u001eaÙ".length();
      char var4 = '\b';
      int var3 = -1;

      while (true) {
         byte[] var8 = var1.doFinal(var5.substring(++var3, var3 + var4).getBytes("ISO-8859-1"));
         String var14 = a(var8).intern();
         byte var10001 = -1;
         var0[var6++] = var14;
         if ((var3 += var4) >= var7) {
            String var16 = var0[2];
            long var22 = 8937817917295549272L;
            String var17 = InputBuilder.$(var16);
            int var23 = 2 & 5;
            int var10005 = 1;
            FRIEND = new PlayerRelation$State();
            String var18 = var0[0];
            long var24 = 8939085968226827995L;
            String var19 = Scrollbar.$(var18);
            var10005 = 4 ^ 5;
            ENEMY = new PlayerRelation$State();
            String var20 = var0[1];
            long var25 = 8937817917295549272L;
            String var21 = InputBuilder.$(var20);
            boolean var27 = true;
            NEUTRAL = new PlayerRelation$State();
            long var12 = 8937783624265738825L;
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
               case 0 -> 48;
               case 1 -> 21;
               case 2 -> 49;
               case 3 -> 4;
               case 4 -> 53;
               case 5 -> 50;
               case 6 -> 45;
               case 7 -> 35;
               case 8 -> 47;
               case 9 -> 0;
               case 10 -> 56;
               case 11 -> 51;
               case 12 -> 29;
               case 13 -> 7;
               case 14 -> 11;
               case 15 -> 31;
               case 16 -> 61;
               case 17 -> 32;
               case 18 -> 6;
               case 19 -> 27;
               case 20 -> 16;
               case 21 -> 46;
               case 22 -> 10;
               case 23 -> 23;
               case 24 -> 33;
               case 25 -> 15;
               case 26 -> 52;
               case 27 -> 37;
               case 28 -> 2;
               case 29 -> 62;
               case 30 -> 59;
               case 31 -> 9;
               case 32 -> 5;
               case 33 -> 60;
               case 34 -> 24;
               case 35 -> 41;
               case 36 -> 57;
               case 37 -> 22;
               case 38 -> 19;
               case 39 -> 14;
               case 40 -> 54;
               case 41 -> 43;
               case 42 -> 17;
               case 43 -> 58;
               case 44 -> 13;
               case 45 -> 44;
               case 46 -> 8;
               case 47 -> 20;
               case 48 -> 63;
               case 49 -> 25;
               case 50 -> 42;
               case 51 -> 40;
               case 52 -> 1;
               case 53 -> 12;
               case 54 -> 26;
               case 55 -> 30;
               case 56 -> 55;
               case 57 -> 39;
               case 58 -> 36;
               case 59 -> 38;
               case 60 -> 18;
               case 61 -> 3;
               case 62 -> 34;
               default -> 28;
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
      b[0] = "J/\t*\u007f?V5\u000bve+F6@ga#@3\u001a*l:Ls\u001bpd&Vs'j}?Q\u001f\u001bma.@/";
      b[1] = "&\u001e\u0002(hV-\u0011\u0013g\u0015N>\u0016\u001a.";
      b[2] = "~$U\u0019W'b>WEM3r=\u001cTI;t8F\u0019D\"xxGCL>bx]UO7r\"A\u0019u>p/WEw7}7F^J<5\u0005FVQ7";
      b[3] = "-7/1y\b\u0004\u000e3+{T\u001e\u001a#(0E\u001a\u0012%-j\b\u0017\u000b)mkR\u001f\u00173mqD\u001c\u001e#7m\b&\u0017!:{T$\u001e,\"jO\u0019\u0015d\u0010jG\u0002\u001e{";
      b[4] = "M\u000b(~1\u0010Q\u0011*\"+\u0004A\u0012a3/\fG\u0017;~\"\u0015KW:$*\tQW 2)\u0000A\r<~\u0010\u0006P\u0016#<!\u0004P";
      b[5] = "\nMUc_!\u0001BD,4#\u0015A";
      b[6] = "pA;|\u0010o{N*3}o{S>";
      b[7] = "=\u0006`F'\u0019\u0014?|\\%E\u000e+l_nT\n#jZ4\u0019\u0007:f\u001a5C\u000f&|\u001a/U\f/l@3\u00196&nM%E4/cU4^\t$+g4V\u0012/4";
      b[8] = "O1\u001ajQDD>\u000b%0JO5\u000f\u007f";
      b[9] = "|\u001596m\u001a \u000f/2\u0015d\u001f(\u000b\u001eY*|\u001596m\u001a \u000f/2";
      b[10] = "0\u0007_\u00071\u0015{\n\u001eNO\u0011b\u0007\u0018\u0018\b\u0001\u000b_\u000fH3\u0017{\u001a\u0004J oq\u001f\u0007\u0007u\u000fa\u0004\fut\u000b1\u0011\u001b\u000f?\u0006pXe";
      b[11] = "\u001e4NqW<B.Xu/Aa\u0005tN/5[7_g\u001fiA![";
      b[12] = "\u0014{\u00008\u007fLHa\u0016<\u0007:`Z#\fN8->\u0003)i\u0004\u001db\u0019?m";
      b[13] = "<\u001a-1|\u001b`\u0000;5\u0004Ϝ\u0005[=b|\u001be_(4}+";
      b[14] = "m?a,JE9ej\u0013\u0007/~(za\u0011On3q\u0013QSf&\"sAHmT";
      b[15] = ":${\t8{f>m\r@£\u0003ekZ8{ca~\f9";
      b[16] = "/,Xet`wd@l\ru\u0014gUa\u007fctwNj\r#h\u007f[9m3st)";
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
               var12 = b(603825383866280L, 0L);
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
               var23 = b(603825383866280L, 0L);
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
               var23 = b(603825383866280L, 0L);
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
         if (var8 != 230 && var8 != 'S' && var8 != 234 && var8 != 211) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'W') {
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
            if (var8 == 230) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'S') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 234) {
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
         throw new RuntimeException("org/rusherhack/client/api/utils/objects/PlayerRelation$State" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
