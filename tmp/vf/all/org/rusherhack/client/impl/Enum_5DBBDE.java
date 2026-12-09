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
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.core.utils.Version;
import org.rusherhack.local.LocalAccess;

public enum Enum_5DBBDE {
   NORMAL,
   REPEL,
   BUBBLE,
   GRAB;

   private static final long a = C_D10D50.a(-2121294053806366208L, -2863923840876317219L, MethodHandles.lookup().lookupClass()).a(128566290006828L);
   private static final Object[] b = new Object[18];
   private static final String[] c = new String[18];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 12941921399748L;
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
      String var5 = "E·\u0007o\u0007\u0091\u001bÂ\bÃ\u000en°ç\u008eµ©";
      int var7 = "E·\u0007o\u0007\u0091\u001bÂ\bÃ\u000en°ç\u008eµ©".length();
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
                     long var31 = 8266839710429666308L;
                     String var24 = WindowViewHandlerBase.$(var23);
                     int var32 = 2 & 5;
                     int var10005 = 1;
                     NORMAL = new Enum_5DBBDE();
                     String var25 = var0[0];
                     long var33 = 8266897416937316547L;
                     String var26 = Version.$(var25);
                     var10005 = 3 & 5;
                     REPEL = new Enum_5DBBDE();
                     String var27 = var0[1];
                     long var34 = 8266839710429666308L;
                     String var28 = WindowViewHandlerBase.$(var27);
                     boolean var37 = true;
                     GRAB = new Enum_5DBBDE();
                     String var29 = var0[3];
                     long var35 = 8266897416937316547L;
                     String var30 = Version.$(var29);
                     var37 = true;
                     BUBBLE = new Enum_5DBBDE();
                     long var15 = 8268088172025032560L;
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

                  var5 = "º\u000b\u009c\\Å!õ1\b\u0005Úv+Xz´z";
                  var7 = "º\u000b\u009c\\Å!õ1\b\u0005Úv+Xz´z".length();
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
               case 0 -> 19;
               case 1 -> 34;
               case 2 -> 31;
               case 3 -> 26;
               case 4 -> 54;
               case 5 -> 38;
               case 6 -> 50;
               case 7 -> 7;
               case 8 -> 23;
               case 9 -> 1;
               case 10 -> 30;
               case 11 -> 35;
               case 12 -> 11;
               case 13 -> 17;
               case 14 -> 29;
               case 15 -> 33;
               case 16 -> 41;
               case 17 -> 45;
               case 18 -> 21;
               case 19 -> 61;
               case 20 -> 20;
               case 21 -> 32;
               case 22 -> 15;
               case 23 -> 2;
               case 24 -> 22;
               case 25 -> 18;
               case 26 -> 5;
               case 27 -> 10;
               case 28 -> 43;
               case 29 -> 52;
               case 30 -> 58;
               case 31 -> 51;
               case 32 -> 46;
               case 33 -> 16;
               case 34 -> 0;
               case 35 -> 37;
               case 36 -> 42;
               case 37 -> 13;
               case 38 -> 12;
               case 39 -> 39;
               case 40 -> 47;
               case 41 -> 48;
               case 42 -> 59;
               case 43 -> 40;
               case 44 -> 14;
               case 45 -> 36;
               case 46 -> 57;
               case 47 -> 44;
               case 48 -> 62;
               case 49 -> 55;
               case 50 -> 9;
               case 51 -> 28;
               case 52 -> 27;
               case 53 -> 56;
               case 54 -> 24;
               case 55 -> 25;
               case 56 -> 63;
               case 57 -> 4;
               case 58 -> 3;
               case 59 -> 60;
               case 60 -> 53;
               case 61 -> 49;
               case 62 -> 6;
               default -> 8;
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
      b[0] = "gP\u001elS'{J\u001c0I3kIW!M;mL\rl@\"a\f\f+\u000f%aL\u001d-V|_K\u0017&N%^K\u001c5i3fF\u0015'S\u0010iQ\u001c";
      b[1] = "\u0010,dXk]\u001b#u\u0017\u0016E\b$|^";
      b[2] = "\u0010@I/8K\fZKs\"_\u001cY\u0000b%L\u001a\u001c[u#R\f\u001cxd8M\u0016]@";
      b[3] = "On\u0003s~9St\u0001/d-CwJ>`%Er\u0010se!PpJѼ";
      b[4] = "K2\u0011*Jyb\u000b\r0H%x\u001f\u001d3\u00034|\u0017\u001b6Yyy\u0013\u000e4\u0003Ѷ+";
      b[5] = "\u001el;VC\r7U'LAQ-A7O\n@)I1JP\r,M$H\nЂ~";
      b[6] = "B*\u0012)\u00108I%\u0003f{:]&";
      b[7] = "bG\u0018_F\niH\t\u0010+\niU\u001d";
      b[8] = "$m\u0015DC\f/b\u0004\u000b\"\u0002$i\u0000Q";
      b[9] = "vo\u001b)\u000e\u00113#E8rτLnH}\u0011\u0013!<I)\u001e";
      b[10] = "\\w\n?\u0018\u0003\u0019;T.d.;\u0000/\u0014)d\\w\n?\u0018\u0003\u0019;T.";
      b[11] = "F\u0000l\u00140\\\u0011\t4BB\u001e\u0013\nw\u001f\u0005\u000ezS1L9\u0018\u0010\u0011wB?`C^6Ix^\u0010Qd\u001dB\\\u0014\bl\u0000~\u000b\u001dP:r";
      b[12] = "@TD\u0000\u001e6\u0005\u0018\u001a\u0011b\u001e  aoXl\u0015\u0006W\b\u001d K\u0017";
      b[13] = "\f!T\u0010\u0005{Im\n\u0001yF{Dv;y&\u000bsT\u0003\u001ecG-E";
      b[14] = "_vs?\u001ca\u0004j(M\u0000\r\u00009vv\u00163S6$\",4\t5qw\u0012g\u0006g%M";
      b[15] = "f\u0017AZB\u001a$JE\u0001(Q_J\f_\u0013Ga\u0019\u0003\rG}fC\u0000X\u0012C5LR\f(";
      b[16] = "o/-\\iC*csM\u0015ˈU.~\bvA8|\u007f\\y$";
      b[17] = "\u001f\u001awF|\tZV)W\u0000(b}]`Dn\u001f\u001awF|\tZV)W";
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
               var12 = b(588939357505926L, 0L);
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
               var23 = b(588939357505926L, 0L);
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
               var23 = b(588939357505926L, 0L);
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
         if (var8 != 202 && var8 != 198 && var8 != 220 && var8 != 'I') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'z') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 233) {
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
            } else if (var8 == 198) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 220) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Enum_5DBBDE" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
