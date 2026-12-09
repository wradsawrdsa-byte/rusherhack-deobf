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
import net.minecraft.class_5498;
import org.rusherhack.core.notification.type.Notification;
import org.rusherhack.core.utils.Version;
import org.rusherhack.local.LocalAccess;

public enum Enum_7A6A94 {
   FIRST_PERSON,
   THIRD_PERSON,
   DYNAMIC;

   public final class_5498 cameraType;
   // $VF: synthetic field
   private static final Enum_7A6A94[] ѧ;
   private static final long a = C_D10D50.a(5666419154550963561L, -2625868553086461031L, MethodHandles.lookup().lookupClass()).a(197024575443618L);
   private static final Object[] b = new Object[20];
   private static final String[] c = new String[20];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 99992450564397L;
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
      String var5 = "%dz#ÿÚXÍ\u0010íªüê{ÿ±\u0005x²\u0084ÛT\u0090²Y\u0010îsÎ\u000fè¡ÚZZÍ.V¾Qñõ";
      int var7 = "%dz#ÿÚXÍ\u0010íªüê{ÿ±\u0005x²\u0084ÛT\u0090²Y\u0010îsÎ\u000fè¡ÚZZÍ.V¾Qñõ".length();
      char var4 = '\b';
      int var3 = -1;

      while (true) {
         byte[] var8 = var1.doFinal(var5.substring(++var3, var3 + var4).getBytes("ISO-8859-1"));
         String var14 = a(var8).intern();
         byte var10001 = -1;
         var0[var6++] = var14;
         if ((var3 += var4) >= var7) {
            String var16 = var0[2];
            long var22 = 8986806321106344607L;
            String var17 = Notification.$(var16);
            int var23 = 3 & 4;
            int var10005 = 1;
            long var10004 = 8984720308981095381L;
            FIRST_PERSON = new Enum_7A6A94(class_5498.field_26664);
            String var18 = var0[1];
            long var24 = 8984913884050452262L;
            String var19 = Version.$(var18);
            int var25 = 5 >> 2;
            var10005 = 5 >> 2;
            var10004 = 8984801731463391307L;
            THIRD_PERSON = new Enum_7A6A94(class_5498.field_26665);
            String var20 = var0[0];
            long var26 = 8986806321106344607L;
            String var21 = Notification.$(var20);
            boolean var29 = true;
            DYNAMIC = new Enum_7A6A94(null);
            long var12 = 8986534205638399620L;
            return;
         }

         var4 = var5.charAt(var3);
      }
   }

   private Enum_7A6A94(class_5498 var3) {
      this.cameraType = var3;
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
               case 0 -> 24;
               case 1 -> 23;
               case 2 -> 56;
               case 3 -> 58;
               case 4 -> 6;
               case 5 -> 13;
               case 6 -> 46;
               case 7 -> 41;
               case 8 -> 12;
               case 9 -> 38;
               case 10 -> 28;
               case 11 -> 47;
               case 12 -> 27;
               case 13 -> 21;
               case 14 -> 48;
               case 15 -> 14;
               case 16 -> 60;
               case 17 -> 39;
               case 18 -> 18;
               case 19 -> 53;
               case 20 -> 49;
               case 21 -> 5;
               case 22 -> 22;
               case 23 -> 31;
               case 24 -> 45;
               case 25 -> 36;
               case 26 -> 32;
               case 27 -> 17;
               case 28 -> 54;
               case 29 -> 35;
               case 30 -> 51;
               case 31 -> 1;
               case 32 -> 37;
               case 33 -> 55;
               case 34 -> 26;
               case 35 -> 25;
               case 36 -> 2;
               case 37 -> 9;
               case 38 -> 15;
               case 39 -> 50;
               case 40 -> 57;
               case 41 -> 10;
               case 42 -> 29;
               case 43 -> 4;
               case 44 -> 59;
               case 45 -> 42;
               case 46 -> 20;
               case 47 -> 0;
               case 48 -> 19;
               case 49 -> 44;
               case 50 -> 61;
               case 51 -> 63;
               case 52 -> 3;
               case 53 -> 43;
               case 54 -> 40;
               case 55 -> 16;
               case 56 -> 8;
               case 57 -> 7;
               case 58 -> 11;
               case 59 -> 62;
               case 60 -> 52;
               case 61 -> 34;
               case 62 -> 33;
               default -> 30;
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
      b[0] = "L=5Q\u0005$P'7\r\u001f0@$|\u001c\u001b8F!&Q\u001e<S#|Ǵ";
      b[1] = "{\u001b{l\u0017BR\"gv\u0015\u001eH6wu^\u000fL>qp\u0004BI:dr^ǧ\u001b";
      b[2] = "#\u000fR}0[(\u0000C2[Y<\u0003";
      b[3] = "\u0012\u000e\u0011>U\u001f\u0019\u0001\u0000q8\u001f\u0019\u001c\u0014";
      b[4] = "U\u00187:y[^\u0017&u\u0004CM\u0010/<";
      b[5] = ")n\"uo\u0001\u0000W>om]\u001aC.l&L\u001eK(i|\u0001\u001bO=k&ƤI";
      b[6] = "8\tg&y]8\tpzuR\"BpduG%3&<-\f";
      b[7] = "WbF|*!KxD 05[{\u000f17&]>T&18K>w7*'Q\u007fO";
      b[8] = "H5\u00197?)T/\u001bk%=D,Pz\".Bi\u0010v95A.\u001dx95H)Pm4,Bi0v95A.\u001dx95H)";
      b[9] = "=f\u000e^\u001a\f6i\u001f\u0011{\u0002=b\u001bK";
      b[10] = "WO>\u001a\u0017m\u0010G1'χ\u0003WBa\u0017W8\u001b\u0007>\u0017'";
      b[11] = "2d$>R\ful+\u0003.3H\u001d_B)b2d$>R\ful+";
      b[12] = "\n\u0013o#u\u0000M\u001b`\u001e\u000b/lx\rI\u001d#lx\u0016XER\u0006\u001dl.+\u0015\u000e\u0012";
      b[13] = "W\u001a!\u001a[(\u000e\u001a(Vfj\u0007\u001b;\u0007!znE/\t\u001f%\u001eA)\u0011X\u0014U\u0010}\u000b\u001e/\f@,[f-\u000b\u00186WZt\u000b\u0011zj";
      b[14] = "\u001f/\u001ftO,^lIw58!/J.Tl\u001av\u001a\u007f\u0004\u0014\u001a{\u001etM/C+O$5";
      b[15] = "5_~=0\u0004rWq\u0000ѯj5R!0pQy\u0017~0";
      b[16] = "~x\u000eB\t:;;\u0017\u00001*#n\u0011\u0017f~|=KG1x9xLCO=za\u000e";
      b[17] = "^dcqF:\u001b'z3~*\u0003r|$)~\\!&u~x\u0019d!p\u0000=Z}c";
      b[18] = "Wx\u007f8\bM\u0010pp\u0005dc*\u0012\rR`n1\u0013\u0006C8\u001f[v|5VXSy";
      b[19] = "\u0004}+m\t\u000e_o%-sB9*{k\u0012\u0016\u0002s+:Bn\u0002~/1\u000bU[.~as";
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
               var12 = b(663460003538294L, 0L);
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
               var23 = b(663460003538294L, 0L);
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
               var23 = b(663460003538294L, 0L);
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
         if (var8 != 'C' && var8 != 250 && var8 != 232 && var8 != 248) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'T') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 243) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'C') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 250) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 232) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Enum_7A6A94" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
