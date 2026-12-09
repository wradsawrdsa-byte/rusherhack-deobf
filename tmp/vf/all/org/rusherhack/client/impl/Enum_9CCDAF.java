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
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.core.notification.type.Notification;
import org.rusherhack.local.LocalAccess;

public enum Enum_9CCDAF {
   WHITELIST,
   BLACKLIST,
   TARGETS;

   // $VF: synthetic field
   private static final Enum_9CCDAF[] ɢ;
   private static final long a = C_D10D50.a(7699753365971987053L, 3047353232048473826L, MethodHandles.lookup().lookupClass()).a(217478546400727L);
   private static final Object[] b = new Object[17];
   private static final String[] c = new String[17];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 36843866401333L;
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
      String var5 = "O\u00826Ý4Ñ\u0096jK±B\u0085¸\u0094_ñ\b\u001dÛ\r]\u0015hÒ\u0092\u0010$=ßðX\u0084É\u0000´@^Á:\u001cü\u008d";
      int var7 = "O\u00826Ý4Ñ\u0096jK±B\u0085¸\u0094_ñ\b\u001dÛ\r]\u0015hÒ\u0092\u0010$=ßðX\u0084É\u0000´@^Á:\u001cü\u008d".length();
      char var4 = 16;
      int var3 = -1;

      while (true) {
         byte[] var8 = var1.doFinal(var5.substring(++var3, var3 + var4).getBytes("ISO-8859-1"));
         String var14 = a(var8).intern();
         byte var10001 = -1;
         var0[var6++] = var14;
         if ((var3 += var4) >= var7) {
            String var16 = var0[1];
            long var22 = 3027765151466630217L;
            String var17 = Notification.$(var16);
            int var23 = 2 & 5;
            int var10005 = 1;
            TARGETS = new Enum_9CCDAF();
            String var18 = var0[2];
            long var24 = 3027006420280780205L;
            String var19 = Scrollbar.$(var18);
            var10005 = 3 & 5;
            WHITELIST = new Enum_9CCDAF();
            String var20 = var0[0];
            long var25 = 3027765151466630217L;
            String var21 = Notification.$(var20);
            boolean var27 = true;
            BLACKLIST = new Enum_9CCDAF();
            long var12 = 3027739177682598586L;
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
               case 0 -> 36;
               case 1 -> 7;
               case 2 -> 38;
               case 3 -> 62;
               case 4 -> 31;
               case 5 -> 10;
               case 6 -> 37;
               case 7 -> 25;
               case 8 -> 24;
               case 9 -> 16;
               case 10 -> 13;
               case 11 -> 0;
               case 12 -> 42;
               case 13 -> 22;
               case 14 -> 52;
               case 15 -> 27;
               case 16 -> 44;
               case 17 -> 26;
               case 18 -> 59;
               case 19 -> 8;
               case 20 -> 17;
               case 21 -> 33;
               case 22 -> 12;
               case 23 -> 9;
               case 24 -> 53;
               case 25 -> 41;
               case 26 -> 23;
               case 27 -> 55;
               case 28 -> 51;
               case 29 -> 46;
               case 30 -> 50;
               case 31 -> 5;
               case 32 -> 54;
               case 33 -> 57;
               case 34 -> 11;
               case 35 -> 49;
               case 36 -> 58;
               case 37 -> 35;
               case 38 -> 47;
               case 39 -> 39;
               case 40 -> 61;
               case 41 -> 30;
               case 42 -> 34;
               case 43 -> 56;
               case 44 -> 63;
               case 45 -> 6;
               case 46 -> 15;
               case 47 -> 4;
               case 48 -> 60;
               case 49 -> 3;
               case 50 -> 18;
               case 51 -> 21;
               case 52 -> 43;
               case 53 -> 48;
               case 54 -> 14;
               case 55 -> 20;
               case 56 -> 28;
               case 57 -> 29;
               case 58 -> 45;
               case 59 -> 40;
               case 60 -> 32;
               case 61 -> 1;
               case 62 -> 19;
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

            c[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      b[0] = "{cJ(\"dgyHt8pwz\u0003e<xq\u007fY(9|d}\u0003Ŕ";
      b[1] = "Uur:_x|Ln ]$fX~#\u00165bPx&LxgTm$\u0016Ą5";
      b[2] = "P?^3~*L%\\od>\\&\u0017~c-ZcWrx6Y$Z|x6P#\u0017iu/Zcwrx6Y$Z|x6P#";
      b[3] = "\u001d\u0015h\u0012qG\u0016\u001ay]\f_\u0005\u001dp\u0014";
      b[4] = "A<VoT1]&T3N%M%\u001f\"J-K EoG4G`D5O(]`^#L!M:Bou'\\!]-D%\\";
      b[5] = "\u000e\remaq\u0005\u0002t\"\ns\u0011\u0001";
      b[6] = "z\u0018\u000f\u007f6Jq\u0017\u001e0[Jq\n\n";
      b[7] = "\r<y\r<\u0005$\u0005e\u0017>Y>\u0011u\u0014uH:\u0019s\u0011/\u0005?\u001df\u0013uŹm";
      b[8] = "\"\rLc6D)\u0002],WJ\"\tYv";
      b[9] = "\u001a\u0016n\u001b\u0016\u0005\b\u001aj+ɆiEI\u007fW\u0010\u001b\u0006\u0000w\u0014";
      b[10] = "o\u001efD$U}\u0012btу90Aw\b\"Ks\b\u007fK\u001e";
      b[11] = "^^YQ]]Y\u0004\u0019Ld\u000bd^\\\u0004XD\u0014\u0014\u0012^U'^ZX\u0002\u0007W\u0014\u0014\u0002\u000fd";
      b[12] = "\u001c/\u0011m`\u0002\u000e#\u0015]\u0005.?\u001c\"\u0019\u001b5\"@\r2$^D,\u001f> ";
      b[13] = "f^\u0002;Zz$_\\8'c4Y@*`s]\u0001_}]vf\u0000@zI\u001dg\u0003\u0007{Dm-M]v'&>\u0002A:@d?\\BG";
      b[14] = "W3Mch/E?IS\u0018\u0007|\u0017p\u0017\u0013\u0018i\\Q<,s\u000f0C0(";
      b[15] = "\u0003ZdiP\u0003\u0011V`Y6&;zW\u00051o\u0003ZdiP\u0003\u0011V`";
      b[16] = "}>=ujI-6gc\u0017\u000fF<2$+@6v|~&#|86\"tS6vl/\u0017";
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
               var12 = b(601434106533952L, 0L);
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
               var23 = b(601434106533952L, 0L);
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
               var23 = b(601434106533952L, 0L);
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
         if (var8 != 'u' && var8 != 'b' && var8 != 244 && var8 != 'E') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 227) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'f') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'u') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'b') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Enum_9CCDAF" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
