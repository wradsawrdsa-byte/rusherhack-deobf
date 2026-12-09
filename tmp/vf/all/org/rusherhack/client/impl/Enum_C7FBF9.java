package org.rusherhack.client.impl;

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
import org.rusherhack.core.command.exceptions.CommandException;
import org.rusherhack.core.event.subscribe.SubscriberBase;
import org.rusherhack.local.LocalAccess;

public enum Enum_C7FBF9 {
   JUMP,
   NEW_GRIM,
   VANILLA,
   GRIM;

   // $VF: synthetic field
   private static final Enum_C7FBF9[] ҹ;
   private static final long a = C_D10D50.a(-5718598664829382408L, -2083163280975379448L, MethodHandles.lookup().lookupClass()).a(113158380442068L);
   private static final Object[] b = new Object[18];
   private static final String[] c = new String[18];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 86822202605070L;
      a();
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)((int)(var9 << var2 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var0 = new String[4];
      int var6 = 0;
      String var5 = "\fJò\u001c\u0014\u0097 4\u0010Õ\u0084\u0012!¸O½¥ßg=g@\u008f\\_";
      int var7 = "\fJò\u001c\u0014\u0097 4\u0010Õ\u0084\u0012!¸O½¥ßg=g@\u008f\\_".length();
      char var4 = '\b';
      int var12 = -1;

      label28:
      while (true) {
         String var13 = var5.substring(++var12, var12 + var4);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var1.doFinal(var13.getBytes("ISO-8859-1"));
            String var20 = a(var8).intern();
            switch (var10001) {
               case 0:
                  var0[var6++] = var20;
                  if ((var12 += var4) >= var7) {
                     String var23 = var0[2];
                     long var31 = 7862178019833700481L;
                     String var24 = CommandException.$(var23);
                     int var32 = 2 & 5;
                     int var10005 = 1;
                     VANILLA = new Enum_C7FBF9();
                     String var25 = var0[0];
                     long var33 = 7862323119523972754L;
                     String var26 = SubscriberBase.$(var25);
                     var10005 = 3 & 5;
                     GRIM = new Enum_C7FBF9();
                     String var27 = var0[1];
                     long var34 = 7862178019833700481L;
                     String var28 = CommandException.$(var27);
                     boolean var37 = true;
                     NEW_GRIM = new Enum_C7FBF9();
                     String var29 = var0[3];
                     long var35 = 7862323119523972754L;
                     String var30 = SubscriberBase.$(var29);
                     var37 = true;
                     JUMP = new Enum_C7FBF9();
                     long var15 = 7861988653664218439L;
                     return;
                  }

                  var4 = var5.charAt(var12);
                  break;
               default:
                  var0[var6++] = var20;
                  if ((var12 += var4) < var7) {
                     var4 = var5.charAt(var12);
                     continue label28;
                  }

                  var5 = "}É\u0095´?°à&\b\u0081]c;\u0090Ì§}";
                  var7 = "}É\u0095´?°à&\b\u0081]c;\u0090Ì§}".length();
                  var4 = '\b';
                  var12 = -1;
            }

            var13 = var5.substring(++var12, var12 + var4);
            var10001 = 0;
         }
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
               case 0 -> 39;
               case 1 -> 61;
               case 2 -> 36;
               case 3 -> 15;
               case 4 -> 26;
               case 5 -> 49;
               case 6 -> 44;
               case 7 -> 9;
               case 8 -> 30;
               case 9 -> 28;
               case 10 -> 20;
               case 11 -> 42;
               case 12 -> 57;
               case 13 -> 25;
               case 14 -> 38;
               case 15 -> 63;
               case 16 -> 13;
               case 17 -> 37;
               case 18 -> 4;
               case 19 -> 16;
               case 20 -> 11;
               case 21 -> 5;
               case 22 -> 0;
               case 23 -> 60;
               case 24 -> 54;
               case 25 -> 55;
               case 26 -> 27;
               case 27 -> 32;
               case 28 -> 6;
               case 29 -> 14;
               case 30 -> 48;
               case 31 -> 31;
               case 32 -> 33;
               case 33 -> 1;
               case 34 -> 2;
               case 35 -> 41;
               case 36 -> 29;
               case 37 -> 10;
               case 38 -> 12;
               case 39 -> 50;
               case 40 -> 52;
               case 41 -> 19;
               case 42 -> 43;
               case 43 -> 23;
               case 44 -> 24;
               case 45 -> 3;
               case 46 -> 58;
               case 47 -> 18;
               case 48 -> 62;
               case 49 -> 56;
               case 50 -> 53;
               case 51 -> 47;
               case 52 -> 59;
               case 53 -> 51;
               case 54 -> 7;
               case 55 -> 35;
               case 56 -> 45;
               case 57 -> 46;
               case 58 -> 17;
               case 59 -> 22;
               case 60 -> 8;
               case 61 -> 21;
               case 62 -> 40;
               default -> 34;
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
      b[0] = "\t@HUo8\u0002OY\u001a\u0004:\u0016L";
      b[1] = "\u0012\u00186xcC\u0019\u0017'7\u000eC\u0019\n3";
      b[2] = "\u0002[O{o\u0002\tT^4\u0012\u001a\u001aSW}";
      b[3] = "\u0019\u0003%8\u0018\"\u0005\u0019'd\u00026\u0015\u001alu\u0005%\u0013_!y\u0007:\u0017\u001f&8\u000f/\u0015\u00142b\u00038\u0018\u0002lU\u0005:\u001b\u0010,r//\u0015\u00142b\u00038\u0018";
      b[4] = "'h\u001bbC\u0018;r\u0019>Y\f+qR/^\u001f-4\u0019:T\u0003<4\u000f9S\u001e+h\u0015.TC\u001bo\u001e?R\u001f!x\u0019>s\f;\u007f";
      b[5] = "\u00147\u00102aY\b-\u0012n{M\u0018.Y\u007f\u007fE\u001e+\u00032zA\u000b)Yΐ";
      b[6] = "$1z$&d\r\bf>$8\u0017\u001cv=o)\u0013\u0014p85d\u0016\u0010e:oφD";
      b[7] = "d+Pv\u0000oM\u0012Ll\u00023W\u0006\\oI\"S\u000eZj\u0013oV\nOhIύ\u0004";
      b[8] = "M]\u0003\u001fRIFR\u0012P3GMY\u0016\n";
      b[9] = "7f\u000b'_As\u007f\u001c\"2qVC#\u001e\tZa;\u000baMCv>";
      b[10] = "O5:;o'\u000b,->\u0002\u001a)\u0014\u000f\u00029<\u0019h:}}%\u000em";
      b[11] = "Rd^K>X\u0016}INSa$_d=\tf,\u0000\b\u0016>\u001e\u0004\u007fL\u000f)\u001b";
      b[12] = "w(Ww8kz(PL}c#l]\u000bm\n6 L0je'!\fL:k.o]+>1 n0|:m|*Qq:jG";
      b[13] = "\u0017\nVsn~K\u0003O5\u001f>-S^ea\u007fJW\u0004k`\u0012\u0014\u000bVrru\u0010QXs\u001f";
      b[14] = "wp\u0001#Mz3i\u0016& [\u0005R-^dLL/\bw\u0019h3k\u0011`\u001c";
      b[15] = "D\u0004 &\u00118\u0018X'7 z\u007f\u0000!4^;\u0018\u0004{:_VFX)#M1B\u0002'\" ";
      b[16] = "Q/\u001b\r$n\u00156\f\bIͤjv\u001b\n2}T3M[1\u0011";
      b[17] = "f]G)g \"DP,\nӮ]\u0004G.q3cA\u0011\u007fr";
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
               var12 = b(627194668323147L, 0L);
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
               var23 = b(627194668323147L, 0L);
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
               var23 = b(627194668323147L, 0L);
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
         if (var8 != 205 && var8 != 199 && var8 != 237 && var8 != 'O') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'H') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'F') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 205) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 199) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 237) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Enum_C7FBF9" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
