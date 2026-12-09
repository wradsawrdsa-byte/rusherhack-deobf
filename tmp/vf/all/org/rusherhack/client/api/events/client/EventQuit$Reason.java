package org.rusherhack.client.api.events.client;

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
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.event.subscribe.SubscriberBase;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.local.LocalAccess;

public enum EventQuit$Reason {
   GAME_QUIT,
   DISCONNECT;

   // $VF: synthetic field
   private static final EventQuit$Reason[] ɲ;
   private static final long a = C_D10D50.a(3691559687208041541L, 1300669386774426649L, MethodHandles.lookup().lookupClass()).a(14828583075575L);
   private static final Object[] b = new Object[16];
   private static final String[] c = new String[16];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 84715592321229L;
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
      String var5 = "\u008e\u0013Èº0cOÇÒRósüµó\u0092\u0010\u0082\t\u001f§'úti94dy¬\u0012\u0017õ";
      int var7 = "\u008e\u0013Èº0cOÇÒRósüµó\u0092\u0010\u0082\t\u001f§'úti94dy¬\u0012\u0017õ".length();
      char var4 = 16;
      int var3 = -1;

      while (true) {
         byte[] var8 = var1.doFinal(var5.substring(++var3, var3 + var4).getBytes("ISO-8859-1"));
         String var14 = a(var8).intern();
         byte var10001 = -1;
         var0[var6++] = var14;
         if ((var3 += var4) >= var7) {
            String var16 = var0[0];
            long var20 = 6236326438188009466L;
            String var17 = SubscriberBase.$(var16);
            int var21 = 3 >> 2;
            int var10005 = 1;
            GAME_QUIT = new EventQuit$Reason();
            String var18 = var0[1];
            long var22 = 6236249260953950905L;
            String var19 = MathUtils.$(var18);
            var10005 = 3 & 5;
            DISCONNECT = new EventQuit$Reason();
            long var12 = 6235905061128326177L;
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
               case 0 -> 26;
               case 1 -> 58;
               case 2 -> 42;
               case 3 -> 25;
               case 4 -> 61;
               case 5 -> 19;
               case 6 -> 30;
               case 7 -> 35;
               case 8 -> 56;
               case 9 -> 36;
               case 10 -> 6;
               case 11 -> 12;
               case 12 -> 10;
               case 13 -> 46;
               case 14 -> 45;
               case 15 -> 38;
               case 16 -> 29;
               case 17 -> 39;
               case 18 -> 60;
               case 19 -> 50;
               case 20 -> 3;
               case 21 -> 63;
               case 22 -> 62;
               case 23 -> 4;
               case 24 -> 15;
               case 25 -> 43;
               case 26 -> 54;
               case 27 -> 53;
               case 28 -> 1;
               case 29 -> 5;
               case 30 -> 49;
               case 31 -> 2;
               case 32 -> 33;
               case 33 -> 44;
               case 34 -> 9;
               case 35 -> 28;
               case 36 -> 8;
               case 37 -> 24;
               case 38 -> 41;
               case 39 -> 32;
               case 40 -> 31;
               case 41 -> 48;
               case 42 -> 22;
               case 43 -> 52;
               case 44 -> 14;
               case 45 -> 13;
               case 46 -> 0;
               case 47 -> 21;
               case 48 -> 23;
               case 49 -> 55;
               case 50 -> 18;
               case 51 -> 57;
               case 52 -> 20;
               case 53 -> 37;
               case 54 -> 11;
               case 55 -> 34;
               case 56 -> 27;
               case 57 -> 17;
               case 58 -> 16;
               case 59 -> 40;
               case 60 -> 59;
               case 61 -> 51;
               case 62 -> 47;
               default -> 7;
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
      b[0] = "=G8N\u001ct!]:\u0012\u0006`1^q\u0003\u0002h7[+N\u000fq;\u001b:\u0016\u000bo&Fq\u0003\u0002h7[+N+w7[+1\u001bh&\u0011\r\u0005\u000fr=[";
      b[1] = "\u0018vW\u007fsK\u0004lU#i_\u0014o\u001e2nL\u0012*E%hR\u0004*}0uV\"pY=r";
      b[2] = "Z\r,(\u0016\u0005Q\u0002=gk\u001dB\u00054.";
      b[3] = "\u0018jHhtS1STrv\u000f+GDq=\u001e/OBtgS\"VN4v\u000b&HSi=\u001e/OBtgS\u0006PBtg,6OS>A\u0018\"UHt(";
      b[4] = "Byy\u001bM-^c{GW9N`0VP*H%{CZ6Y%m@]+NywWZv~~|F\\*Di{G}9^n";
      b[5] = "Y\u001c\u0016t\t\u0016p%\nn\u000bJj1\u001am@[n9\u001ch\u001a\u0016c \u0010(\u000bNg>\ru@[n9\u001ch\u001a\u0016G&\u001ch\u001aiw9\r\"<]c#\u0016hU";
      b[6] = "8\u000eH@\u0017\u00013\u0001Y\u000f|\u0003'\u0002";
      b[7] = "*o\fWgi!`\u001d\u0018\ni!}\t";
      b[8] = "{vQ<,;py@sM5{rD)";
      b[9] = "Rt@.H\u0015HfTVɮ{\u0002|K<\u000b\u001eP\"W)w";
      b[10] = "\u007f\tPOu:e\u001bD7\u0005\u001dQ/hn\u0017\u0015HbT\\%,+\fNN1";
      b[11] = "\u001c\u0018\u001bXp\t\u0010Z\u001bT\u0019FI\u0006]T^V _\u0011\\xJ@\u0019KDd8\u0019\u0002X] \u0000\u001e][X\u0019\u0004ZYAP(\b\u0018YM9";
      b[12] = "rC_1u\u0013hQKIȰ}\"KT#6\u0018p\u0015H6";
      b[13] = "\u0001L}QY_\u001b^i)*p1lUo |!{\u0012B\r^\u0012\u0018|X\u001fJ";
      b[14] = "\bc\u000f@!SKs\u0001\u0015\u0018\r10^V|\u0018\t7\u0001Uy!\biFJ!\u0019\u000f6EO\u0018";
      b[15] = "MS$}yVO\u0013;,\u001aFw\u00145j~SO\u0013ji{jNM-v#RI\u0012.s\u001a";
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
               var12 = b(586188534319850L, 0L);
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
               var23 = b(586188534319850L, 0L);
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
               var23 = b(586188534319850L, 0L);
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
         if (var8 != 'P' && var8 != 243 && var8 != 'U' && var8 != 202) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'j') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'x') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'P') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 243) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'U') {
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
         throw new RuntimeException("org/rusherhack/client/api/events/client/EventQuit$Reason" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
