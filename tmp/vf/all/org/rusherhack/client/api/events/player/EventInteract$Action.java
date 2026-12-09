package org.rusherhack.client.api.events.player;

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
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.client.impl.render.C_B3684F;
import org.rusherhack.local.LocalAccess;

public enum EventInteract$Action {
   INTERACT,
   ATTACK,
   INTERACT_AT;

   // $VF: synthetic field
   private static final EventInteract$Action[] Р;
   private static final long a = C_D10D50.a(-5560569051319149851L, 1371511179554918958L, MethodHandles.lookup().lookupClass()).a(160103017116180L);
   private static final Object[] b = new Object[17];
   private static final String[] c = new String[17];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 95742369842055L;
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
      String var5 = "~²\u001c\u0000¥[Á\u0012\u0010´ÿ#ø\u009a1MØå¡*Êd\u0003¨/\u0010½À¬©º^\u000fá\u008e|`Ïu0_\u007f";
      int var7 = "~²\u001c\u0000¥[Á\u0012\u0010´ÿ#ø\u009a1MØå¡*Êd\u0003¨/\u0010½À¬©º^\u000fá\u008e|`Ïu0_\u007f".length();
      char var4 = '\b';
      int var3 = -1;

      while (true) {
         byte[] var8 = var1.doFinal(var5.substring(++var3, var3 + var4).getBytes("ISO-8859-1"));
         String var14 = a(var8).intern();
         byte var10001 = -1;
         var0[var6++] = var14;
         if ((var3 += var4) >= var7) {
            String var16 = var0[2];
            long var22 = 6945309530538626406L;
            String var17 = C_B3684F.ȭ(var16);
            int var23 = 5 >> 3;
            int var10005 = 1;
            INTERACT = new EventInteract$Action();
            String var18 = var0[0];
            long var24 = 6945541137729645707L;
            String var19 = ElementBase.$(var18);
            var10005 = 4 ^ 5;
            ATTACK = new EventInteract$Action();
            String var20 = var0[1];
            long var25 = 6945309530538626406L;
            String var21 = C_B3684F.ȭ(var20);
            boolean var27 = true;
            INTERACT_AT = new EventInteract$Action();
            long var12 = 6945181336401448468L;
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
               case 0 -> 16;
               case 1 -> 59;
               case 2 -> 22;
               case 3 -> 53;
               case 4 -> 47;
               case 5 -> 17;
               case 6 -> 45;
               case 7 -> 24;
               case 8 -> 23;
               case 9 -> 21;
               case 10 -> 62;
               case 11 -> 29;
               case 12 -> 27;
               case 13 -> 37;
               case 14 -> 54;
               case 15 -> 33;
               case 16 -> 28;
               case 17 -> 61;
               case 18 -> 8;
               case 19 -> 5;
               case 20 -> 2;
               case 21 -> 44;
               case 22 -> 11;
               case 23 -> 34;
               case 24 -> 51;
               case 25 -> 49;
               case 26 -> 56;
               case 27 -> 15;
               case 28 -> 9;
               case 29 -> 43;
               case 30 -> 42;
               case 31 -> 1;
               case 32 -> 7;
               case 33 -> 36;
               case 34 -> 55;
               case 35 -> 50;
               case 36 -> 20;
               case 37 -> 32;
               case 38 -> 12;
               case 39 -> 38;
               case 40 -> 41;
               case 41 -> 4;
               case 42 -> 13;
               case 43 -> 46;
               case 44 -> 19;
               case 45 -> 14;
               case 46 -> 31;
               case 47 -> 57;
               case 48 -> 52;
               case 49 -> 58;
               case 50 -> 48;
               case 51 -> 63;
               case 52 -> 3;
               case 53 -> 18;
               case 54 -> 39;
               case 55 -> 0;
               case 56 -> 26;
               case 57 -> 60;
               case 58 -> 35;
               case 59 -> 25;
               case 60 -> 40;
               case 61 -> 30;
               case 62 -> 6;
               default -> 10;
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
      b[0] = "E\\9g!gNS((JeZP";
      b[1] = "\u0003Od8#r\b@uwNr\b]a";
      b[2] = "'JM6\u000e\u0019,E\\ys\u0001?BU0";
      b[3] = "]D\u001c\u0007@LA^\u001e[ZXQ]UJ^PWX\u000f\u0007SI[\u0018\u001e_WWFEUY^XKS\t\u0007wOWX\u000f`\\MWD\u001aJF\u001dsU\u000f@]W";
      b[4] = "l4b:9IE\r~ ;\u0015_\u0019n#p\u0004[\u0011h&*IV\bdf;\u0011R\u0016y;p\u0017[\u0019t-,Ir\u000eh&*.Y\fh:?\u0004C\\L+*\u000eX\u00166";
      b[5] = "GN~0`w[T|lzcKW7}~kMRm0{oXP7lwlLYk0ɿ";
      b[6] = "\u0019(_tYv0\u0011Cn[**\u0005Sm\u0010;.\rUhJv#\u0014Y([.'\nDu\u0010(.\u0005IcLv\u0007\u0012UhJ\u0011,\u0010Ut_;6@qeJ1-\n\u000b";
      b[7] = ")B$\t=\u000b5X&U'\u001f%[mD#\u0017#^7\t.\u000e/\u001e6Na;*U.B!\n\u0004Q0B";
      b[8] = "r~]uQ\u0004yqL:0\nrzH`";
      b[9] = "Eb6K~P\u0015k;T\u0017ē\u007f&mIo\u000e\u001d~;Dh?";
      b[10] = "x\u001b\u0017b!\u0010(\u0012\u001a}H6\u001e?5D\u000b\u007fx\u001b\u0017b!\u0010(\u0012\u001a}";
      b[11] = "$a\u0007V\u001b`cg\u0000\\\"ɻ\u001f&\u001eP\u001c:e`\u0002D^^&{\u0010\u0004F$`g\u0004F\"";
      b[12] = "\u0001\u0016]M\n\u001c\u0006\u0003Z-I\u0013\b\u0015\u000fjYzU\u0002ZGJ\u0005\u0007\u0005\u000eN7C\b\u0002\\IM\u0005\u0014\u0016\u001e-Z\u0004S\b_K]\u0011Th";
      b[13] = "O\u0000\u00031q&\u001f\t\u000e.\u0018ѡuDX3`x\u0017\u001c\u000e>g";
      b[14] = "\u007f\u001d@&`0/\u0014M9\t\u001e\u00039f\u0011@\u0014\u0019e\u00113b2,\nA:o-";
      b[15] = "$x[l8\u0000){Wc\u0007E\u0019 Nv9\rcfRb{i }@\"c\u0013faT`\u0007";
      b[16] = "\rETgx\u0006]LYx\u0011(qarPX\"kjvV\u0011SOVRc~\u0003F[M";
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
               var12 = b(578812543916573L, 0L);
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
               var23 = b(578812543916573L, 0L);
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
               var23 = b(578812543916573L, 0L);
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
         if (var8 != 'Y' && var8 != 'W' && var8 != 227 && var8 != 213) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'p') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'Q') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'Y') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'W') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 227) {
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
         throw new RuntimeException("org/rusherhack/client/api/events/player/EventInteract$Action" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
