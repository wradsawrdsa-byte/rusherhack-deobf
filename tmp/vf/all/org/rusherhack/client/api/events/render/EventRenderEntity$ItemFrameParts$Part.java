package org.rusherhack.client.api.events.render;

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
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.local.LocalAccess;

public enum EventRenderEntity$ItemFrameParts$Part {
   ITEM,
   ENTITY;

   // $VF: synthetic field
   private static final EventRenderEntity$ItemFrameParts$Part[] ϳ;
   private static final long a = C_D10D50.a(2688814663533172907L, 3446789124363733855L, MethodHandles.lookup().lookupClass()).a(43968978268039L);
   private static final Object[] b = new Object[16];
   private static final String[] c = new String[16];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 78636534650888L;
      a();
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)((int)(var9 << var2 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var0 = new String[2];
      int var6 = 0;
      String var5 = "\u0087à\\#!WcÔ\b¯\u000b\u0095\u001c\u0015s¦\t";
      int var7 = "\u0087à\\#!WcÔ\b¯\u000b\u0095\u001c\u0015s¦\t".length();
      char var4 = '\b';
      int var3 = -1;

      while (true) {
         byte[] var8 = var1.doFinal(var5.substring(++var3, var3 + var4).getBytes("ISO-8859-1"));
         String var14 = a(var8).intern();
         byte var10001 = -1;
         var0[var6++] = var14;
         if ((var3 += var4) >= var7) {
            String var16 = var0[0];
            long var20 = 559257441712202799L;
            String var17 = PlayerMessage.$(var16);
            int var21 = 2 & 5;
            int var10005 = 1;
            ENTITY = new EventRenderEntity$ItemFrameParts$Part();
            String var18 = var0[1];
            long var22 = 559102406821377395L;
            String var19 = StringCapture.$(var18);
            var10005 = 5 >> 2;
            ITEM = new EventRenderEntity$ItemFrameParts$Part();
            long var12 = 559201665941627240L;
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
               case 0 -> 55;
               case 1 -> 36;
               case 2 -> 14;
               case 3 -> 7;
               case 4 -> 25;
               case 5 -> 49;
               case 6 -> 29;
               case 7 -> 10;
               case 8 -> 61;
               case 9 -> 53;
               case 10 -> 35;
               case 11 -> 2;
               case 12 -> 42;
               case 13 -> 18;
               case 14 -> 22;
               case 15 -> 26;
               case 16 -> 11;
               case 17 -> 58;
               case 18 -> 12;
               case 19 -> 54;
               case 20 -> 16;
               case 21 -> 39;
               case 22 -> 46;
               case 23 -> 31;
               case 24 -> 48;
               case 25 -> 44;
               case 26 -> 33;
               case 27 -> 8;
               case 28 -> 19;
               case 29 -> 52;
               case 30 -> 9;
               case 31 -> 4;
               case 32 -> 17;
               case 33 -> 59;
               case 34 -> 0;
               case 35 -> 1;
               case 36 -> 41;
               case 37 -> 24;
               case 38 -> 5;
               case 39 -> 51;
               case 40 -> 30;
               case 41 -> 37;
               case 42 -> 50;
               case 43 -> 20;
               case 44 -> 23;
               case 45 -> 3;
               case 46 -> 40;
               case 47 -> 56;
               case 48 -> 47;
               case 49 -> 13;
               case 50 -> 57;
               case 51 -> 60;
               case 52 -> 27;
               case 53 -> 43;
               case 54 -> 32;
               case 55 -> 15;
               case 56 -> 45;
               case 57 -> 62;
               case 58 -> 21;
               case 59 -> 38;
               case 60 -> 6;
               case 61 -> 28;
               case 62 -> 63;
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
      b[0] = "5\u000bg-N\u0016>\u0004vb%\u0014*\u0007";
      b[1] = "620hQ<==!'<<= 5";
      b[2] = "rpZ1C]y\u007fK~>EjxB7";
      b[3] = "_5Y*\u0003CC/[v\u0019WS,\u0010g\u001d_U)J*\u0010FYi[r\u0014XD4\u0010v\u0014XT\"L*4@U)JV\u0014XT\"LA\u001fBY3G 8BU*xv\u0010[U\u0017_v\u0005E\u0014\u0017_v\u0005";
      b[4] = "p\u00138W}\u0015Y*$M\u007fIC>4N4XG62Kn\u0015J/>\u000b\u007fMN1#V4IN13@h\u0015n)2KniN13@h~E+>Qc\u001fb+2H\\IJ22u{I_,su{I_d";
      b[5] = ")/%3f^55'o|J%6l~xB#363u[/s7i}G5s-\u007f~N%)13DG'$'oYN5.#zq";
      b[6] = "Elpz\u0003\u001bYvr&\u0019\u000fIu97\u001e\u001cO0t;\u001c\u0003Kpsz\u0010\u001cMkz1\u001f\u001a\u0004Mc&\u0018\u0000M]v$\u0005\u001bX{";
      b[7] = "\f|[&O,%EG<Mp?QW?\u0006a;YQ:\\,6@]zMt2^@'\u0006p2^P1Z,\u0012FQ:\\P2^P1ZG9D] Q&\u001eDQ9np6]Q\u0004Ip#C\u0010\u0004Ip#\u000b";
      b[8] = ",P\u0001O\bd'_\u0010\u0000ij,T\u0014Z";
      b[9] = "\u0001\r/\u0000a\u0001\u0000Qj\u0014Y/g%Ukc\u000b\u0004\u0003(\u0004bWA\u0017";
      b[10] = ">5vdW\u0013?i3po1B\f\bS>|>5vdW\u0013?i3p";
      b[11] = "\u001cOfDZz@M\u000bTHgPXLD!:\u0014Y6LQaJ[i*\u0018rMZ:CNoS\u0005\u000b\u001b[nCNrGY\u0003";
      b[12] = ")[na\t\u0000,F3*k\u0014\u0015\u001a\"s\u0004\t|L?m[8,R3|ZQzO-#k";
      b[13] = "Bg\u001f~\u0003vC;Zj;Ϣx?L|\n)\u001chDp\u0003";
      b[14] = "\ts5Hw\u0011C/#\u0016JM2+-\u0012%P[}0\fza\u000bc<\u001d{\b]~\"BJ";
      b[15] = "\u001bu@?\u0012\u0019\u001a)\u0005+*ғ!-\u0013=\u001bFEz\u001b1\u0012v";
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
               var12 = b(632239355469858L, 0L);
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
               var23 = b(632239355469858L, 0L);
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
               var23 = b(632239355469858L, 0L);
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
         if (var8 != 'd' && var8 != 238 && var8 != 'u' && var8 != 213) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 227) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'n') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'd') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 238) {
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
         throw new RuntimeException(
            "org/rusherhack/client/api/events/render/EventRenderEntity$ItemFrameParts$Part" + " : " + var1 + " : " + var2.toString(), var5
         );
      }
   }
}
