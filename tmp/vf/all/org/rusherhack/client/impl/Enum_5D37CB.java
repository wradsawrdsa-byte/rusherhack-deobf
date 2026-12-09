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
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.event.subscribe.SubscriberBase;
import org.rusherhack.local.LocalAccess;

public enum Enum_5D37CB {
   ABOVE,
   TOP,
   BOTTOM;

   // $VF: synthetic field
   private static final Enum_5D37CB[] Ȭ;
   private static final long a = C_D10D50.a(6232828822231895329L, -8903013378244222650L, MethodHandles.lookup().lookupClass()).a(184873619519446L);
   private static final Object[] b = new Object[17];
   private static final String[] c = new String[17];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 87960271524916L;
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
      String var5 = "¯/\u0013\u0019³\u0093²\u0013\b@ï\u009c\u0098\u0016W\u0084º\b)nál\u000fc²7";
      int var7 = "¯/\u0013\u0019³\u0093²\u0013\b@ï\u009c\u0098\u0016W\u0084º\b)nál\u000fc²7".length();
      char var4 = '\b';
      int var3 = -1;

      while (true) {
         byte[] var8 = var1.doFinal(var5.substring(++var3, var3 + var4).getBytes("ISO-8859-1"));
         String var14 = a(var8).intern();
         byte var10001 = -1;
         var0[var6++] = var14;
         if ((var3 += var4) >= var7) {
            String var16 = var0[0];
            long var22 = 7047167905487950901L;
            String var17 = BindManagerBase.$(var16);
            int var23 = 3 & 4;
            int var10005 = 1;
            ABOVE = new Enum_5D37CB();
            String var18 = var0[2];
            long var24 = 7047432841642495985L;
            String var19 = SubscriberBase.$(var18);
            var10005 = 2 ^ 3;
            TOP = new Enum_5D37CB();
            String var20 = var0[1];
            long var25 = 7047167905487950901L;
            String var21 = BindManagerBase.$(var20);
            boolean var27 = true;
            BOTTOM = new Enum_5D37CB();
            long var12 = 7047053898279146357L;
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
               case 0 -> 29;
               case 1 -> 0;
               case 2 -> 44;
               case 3 -> 11;
               case 4 -> 60;
               case 5 -> 43;
               case 6 -> 21;
               case 7 -> 26;
               case 8 -> 35;
               case 9 -> 8;
               case 10 -> 22;
               case 11 -> 34;
               case 12 -> 49;
               case 13 -> 9;
               case 14 -> 54;
               case 15 -> 27;
               case 16 -> 45;
               case 17 -> 20;
               case 18 -> 7;
               case 19 -> 12;
               case 20 -> 4;
               case 21 -> 36;
               case 22 -> 62;
               case 23 -> 56;
               case 24 -> 2;
               case 25 -> 18;
               case 26 -> 24;
               case 27 -> 40;
               case 28 -> 63;
               case 29 -> 33;
               case 30 -> 31;
               case 31 -> 41;
               case 32 -> 19;
               case 33 -> 25;
               case 34 -> 37;
               case 35 -> 32;
               case 36 -> 48;
               case 37 -> 50;
               case 38 -> 6;
               case 39 -> 42;
               case 40 -> 3;
               case 41 -> 52;
               case 42 -> 51;
               case 43 -> 10;
               case 44 -> 57;
               case 45 -> 30;
               case 46 -> 5;
               case 47 -> 58;
               case 48 -> 38;
               case 49 -> 1;
               case 50 -> 23;
               case 51 -> 61;
               case 52 -> 15;
               case 53 -> 17;
               case 54 -> 39;
               case 55 -> 55;
               case 56 -> 46;
               case 57 -> 53;
               case 58 -> 47;
               case 59 -> 28;
               case 60 -> 14;
               case 61 -> 13;
               case 62 -> 59;
               default -> 16;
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
      b[0] = "a%^\u0001J$}?\\]P0m<\u0017LT8k9M\u0001Q<~;\u0017ã";
      b[1] = "4\u0011\u0012'\u000eH\u001d(\u000e=\f\u0014\u0007<\u001e>G\u0005\u00034\u0018;\u001dH\u00060\r9GªT";
      b[2] = "*h^E\u001e\u0005!gO\nu\u00075d";
      b[3] = "d i\u00115>o/x^X>o2l";
      b[4] = "8\u0002Ixt\u000e3\rX7\t\u0016 \nQ~";
      b[5] = "\u0012K;\u001bY(;r'\u0001[t!f7\u0002\u0010e%n1\u0007J( j$\u0005\u0010Êr";
      b[6] = ";E\u0010w#<'_\u0012+9(7\\Y:>;1\u0019\u00150?-zu\u001e75\u00045Y\u0016>4;\u0016V\u0004<";
      b[7] = "bl,NwY~v.\u0012mMnue\u0003j^h0.\u0016`By08\u0015g_nl\"\u0002`\u0002^k)\u0013f^d|.\u0012GM~{";
      b[8] = "\u001fgR\u0000\\)\u0014hCO='\u001fcG\u0015";
      b[9] = "/JF{Fl/E\u001b\u0002й\u000bvR\u0007oZ7r\u0011\u0014\u007f%";
      b[10] = "NP3|\u0014)N_n\u0005ɓN\u0017Hrh\br\u0013\u000bax";
      b[11] = "zo\u001d4Z/7?\u001a(>bF8\u0013gD\u007f*\u007fO?\\N}oB \u000f\":3\u001a8>";
      b[12] = "\u0005!Gl5XZ)\u0012eU\\U<\u0001n\u0012L<bGcoLY'Eo6\"\u00074AydN@h\u0019aU\u001bEc\u0013c/DM6\u001a\u0003";
      b[13] = "\u001a\u0013Y>w\u001d\u001a\u001c\u0004G]0?-(Gv\u001aD\n\u0006 v\u0015\u0019";
      b[14] = "\u0017b|\u001b\f%\u0017m!b3\u0005-\u0002\"\u0002S;\u0016e\"\r\u000e";
      b[15] = "`\u0011}\u00179K-\u00181\u0002G\u0016]A @=\u000b1\u0006|\u0018%:f\u0016q\u0007vV!J)\u001fG";
      b[16] = "\n@\u0000\u00021\u007f\nO]{\u0018_4|{>Rz\b\u001cE\u00185z\u0007A";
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
               var12 = b(617047124120054L, 0L);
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
               var23 = b(617047124120054L, 0L);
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
               var23 = b(617047124120054L, 0L);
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
         if (var8 != 'L' && var8 != 'Y' && var8 != 'u' && var8 != 'J') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'C') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 228) {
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
            } else if (var8 == 'Y') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'u') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Enum_5D37CB" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
