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
import org.rusherhack.client.C_50E836;
import org.rusherhack.core.notification.type.Notification;
import org.rusherhack.local.LocalAccess;

public enum Enum_DA7866 {
   PULLING,
   PUTTING,
   IDLING;

   // $VF: synthetic field
   private static final Enum_DA7866[] Ʌ;
   private static final long a = C_D10D50.a(-7675812159160541732L, 1059597055416579030L, MethodHandles.lookup().lookupClass()).a(161449135842665L);
   private static final Object[] b = new Object[17];
   private static final String[] c = new String[17];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 30830362983712L;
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
      String var5 = "[Ò´º±\\Hÿ\b:ï\u0017Û:\u0095\u0005È\bH|PÙÀo\u0089F";
      int var7 = "[Ò´º±\\Hÿ\b:ï\u0017Û:\u0095\u0005È\bH|PÙÀo\u0089F".length();
      char var4 = '\b';
      int var3 = -1;

      while (true) {
         byte[] var8 = var1.doFinal(var5.substring(++var3, var3 + var4).getBytes("ISO-8859-1"));
         String var14 = a(var8).intern();
         byte var10001 = -1;
         var0[var6++] = var14;
         if ((var3 += var4) >= var7) {
            String var16 = var0[1];
            long var22 = -5839511112119122427L;
            String var17 = Notification.$(var16);
            int var23 = 3 >> 2;
            int var10005 = 1;
            IDLING = new Enum_DA7866();
            String var18 = var0[2];
            long var24 = -5840318106941992971L;
            String var19 = C_50E836.ˤ(var18);
            var10005 = 3 & 5;
            PUTTING = new Enum_DA7866();
            String var20 = var0[0];
            long var25 = -5839511112119122427L;
            String var21 = Notification.$(var20);
            boolean var27 = true;
            PULLING = new Enum_DA7866();
            long var12 = -5839925300873284664L;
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
               case 0 -> 47;
               case 1 -> 6;
               case 2 -> 57;
               case 3 -> 23;
               case 4 -> 58;
               case 5 -> 16;
               case 6 -> 22;
               case 7 -> 15;
               case 8 -> 40;
               case 9 -> 63;
               case 10 -> 20;
               case 11 -> 49;
               case 12 -> 54;
               case 13 -> 12;
               case 14 -> 24;
               case 15 -> 26;
               case 16 -> 60;
               case 17 -> 44;
               case 18 -> 0;
               case 19 -> 14;
               case 20 -> 4;
               case 21 -> 43;
               case 22 -> 28;
               case 23 -> 56;
               case 24 -> 7;
               case 25 -> 5;
               case 26 -> 29;
               case 27 -> 35;
               case 28 -> 21;
               case 29 -> 48;
               case 30 -> 37;
               case 31 -> 17;
               case 32 -> 41;
               case 33 -> 11;
               case 34 -> 30;
               case 35 -> 50;
               case 36 -> 33;
               case 37 -> 10;
               case 38 -> 1;
               case 39 -> 13;
               case 40 -> 27;
               case 41 -> 42;
               case 42 -> 32;
               case 43 -> 25;
               case 44 -> 51;
               case 45 -> 3;
               case 46 -> 9;
               case 47 -> 55;
               case 48 -> 59;
               case 49 -> 52;
               case 50 -> 46;
               case 51 -> 45;
               case 52 -> 39;
               case 53 -> 8;
               case 54 -> 36;
               case 55 -> 53;
               case 56 -> 34;
               case 57 -> 18;
               case 58 -> 61;
               case 59 -> 2;
               case 60 -> 31;
               case 61 -> 62;
               case 62 -> 38;
               default -> 19;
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
      b[0] = "\u001bKi*Ta\u0007QkvNu\u0017R gJ}\u0011Wz*Oy\u0004U ſ";
      b[1] = "\u0011~\u001dw\u001f98G\u0001m\u001de\"S\u0011nVt&[\u0017k\f9#_\u0002iVŬq";
      b[2] = "/<y\t%>\u0006\u0005e\u0013'b\u001c\u0011u\u0010ls\u0018\u0019s\u00156>\u001d\u001df\u0017lūO";
      b[3] = "c$p\u000b~\u001d\u007f>rWd\to=9Fc\u001aixyJx\u0001j?tDx\u0001c89Qu\u0018ixYJx\u0001j?tDx\u0001c8";
      b[4] = "Y5V\u00068[R:GIECA=N\u0000";
      b[5] = "<|ei;\u001c fg5!\b0e,$%\u00006`vi\u038d";
      b[6] = "\u0019\"Vz^\u0002\u0012-G55\u0000\u0006.";
      b[7] = "\u0017\u0014\u001d\n\u0006Z\u001c\u001b\fEkZ\u001c\u0006\u0018";
      b[8] = "Ilp+00BcadQ>Ihe>";
      b[9] = "\"pq|\u001f\u000f?i;\u001d/%\u0002C\u0006Rn\r43!l\b\u0010-y";
      b[10] = "\u000fH\\7d(\u0012Q\u0016VM\u00137f,\u0010ZN\u000fH\\7d(\u0012Q\u0016";
      b[11] = "\u0003B=H\u001d%PB3K#h9\u0018p\u0013Ix\u0005GsP\u001aD\u0003_4@\u001fx\\\\w\u0013#";
      b[12] = "\u0013wldc\u0013Lx?x\u0001\u001fFx,gF\u000f/ .pc\u0007O$*s;a\u0015ah`=]Jb+3\u0001]D!?hs\u0002Kr#\n";
      b[13] = "\b{S\u001a\\D\u0015b\u0019{ϲ\"UdR\u0002Q\u0019\f1\u001c\u0007-";
      b[14] = "D#\r0\t1Y:GQȵW\u0019<\f(\u0004l@iB-";
      b[15] = "ZQI>\u00108GH\u0003_9\u0003zg9\u0019.^ZQI>\u00108GH\u0003";
      b[16] = "6G*ZP\u0016kGoS;ʗ\nAo\u000fQG6\u001elL\u0002{0\u0006+\\\u0007Go\u0005h\u000f;";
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
               var12 = b(595461827614443L, 0L);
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
               var23 = b(595461827614443L, 0L);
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
               var23 = b(595461827614443L, 0L);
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
         if (var8 != 202 && var8 != 'O' && var8 != 208 && var8 != 'z') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'u') {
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
            if (var8 == 202) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'O') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 208) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Enum_DA7866" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
