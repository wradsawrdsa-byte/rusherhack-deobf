package org.rusherhack.client.api.events.network;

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
import org.rusherhack.client.impl.C_86EDD6;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.utils.StringUtils;
import org.rusherhack.local.LocalAccess;

public enum EventPlayerConnection$Action {
   JOIN,
   LEAVE;

   // $VF: synthetic field
   private static final EventPlayerConnection$Action[] ʄ;
   private static final long a = C_D10D50.a(-3296737480301056225L, 9056613446799189850L, MethodHandles.lookup().lookupClass()).a(121798824528456L);
   private static final Object[] b = new Object[16];
   private static final String[] c = new String[16];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 22197552621947L;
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
      String var5 = "`\b\u0000§@òrÐ\bXz!VðUP\u008d";
      int var7 = "`\b\u0000§@òrÐ\bXz!VðUP\u008d".length();
      char var4 = '\b';
      int var3 = -1;

      while (true) {
         byte[] var8 = var1.doFinal(var5.substring(++var3, var3 + var4).getBytes("ISO-8859-1"));
         String var14 = a(var8).intern();
         byte var10001 = -1;
         var0[var6++] = var14;
         if ((var3 += var4) >= var7) {
            String var16 = var0[0];
            long var20 = 6958956312181093623L;
            String var17 = C_86EDD6.p(var16);
            int var21 = 3 ^ 3;
            int var10005 = 1;
            JOIN = new EventPlayerConnection$Action();
            String var18 = var0[1];
            long var22 = 6959010032177976629L;
            String var19 = StringUtils.$(var18);
            var10005 = 2 ^ 3;
            LEAVE = new EventPlayerConnection$Action();
            long var12 = 6959125880182540740L;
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
               case 0 -> 41;
               case 1 -> 19;
               case 2 -> 52;
               case 3 -> 58;
               case 4 -> 26;
               case 5 -> 5;
               case 6 -> 63;
               case 7 -> 23;
               case 8 -> 57;
               case 9 -> 11;
               case 10 -> 20;
               case 11 -> 7;
               case 12 -> 56;
               case 13 -> 32;
               case 14 -> 4;
               case 15 -> 60;
               case 16 -> 28;
               case 17 -> 48;
               case 18 -> 30;
               case 19 -> 34;
               case 20 -> 25;
               case 21 -> 27;
               case 22 -> 36;
               case 23 -> 45;
               case 24 -> 37;
               case 25 -> 53;
               case 26 -> 3;
               case 27 -> 62;
               case 28 -> 38;
               case 29 -> 17;
               case 30 -> 47;
               case 31 -> 42;
               case 32 -> 24;
               case 33 -> 39;
               case 34 -> 14;
               case 35 -> 46;
               case 36 -> 6;
               case 37 -> 35;
               case 38 -> 0;
               case 39 -> 15;
               case 40 -> 50;
               case 41 -> 13;
               case 42 -> 43;
               case 43 -> 40;
               case 44 -> 44;
               case 45 -> 51;
               case 46 -> 16;
               case 47 -> 12;
               case 48 -> 18;
               case 49 -> 61;
               case 50 -> 49;
               case 51 -> 2;
               case 52 -> 59;
               case 53 -> 22;
               case 54 -> 55;
               case 55 -> 21;
               case 56 -> 29;
               case 57 -> 8;
               case 58 -> 9;
               case 59 -> 33;
               case 60 -> 31;
               case 61 -> 10;
               case 62 -> 54;
               default -> 1;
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
      b[0] = "\u001cM^\u001a:\f\u0000W\\F \u0018\u0010T\u0017W$\u0010\u0016QM\u001a)\t\u001a\u0011\\B-\u0017\u0007L\u0017Z-\r\u0004PK_f<\u0005ZW@\u0018\u0015\u0012F\\F\u000b\u0016\u001dQ\\W<\u0010\u001cQ\u001du+\r\u001aPW";
      b[1] = "\u001ce\u000eR\u0001R5\\\u0012H\u0003\u000e/H\u0002KH\u001f+@\u0004N\u0012R&Y\b\u000e\u0003\n\"G\u0015SH\u0012\"]\u0016O\u0014\u0017il\u0017E\b\b\u0017E\u0000Y\u0003\u000e\u0004F\u000fN\u0003\u001f3@\u000eNB=$]\bO\bG";
      b[2] = "\u0010*6W\"\u0019\f04\u000b8\r\u001c3\u007f\u001a<\u0005\u001a6%W9\u0001\u000f4\u007fϱ";
      b[3] = "d\u00112JW\\o\u001e#\u0005*D|\u0019*L";
      b[4] = "&5n\u0012\u001a2:/lN\u0000&*,'_\u00075,i|H\u0001+:iZH\u001a.' \\H\u0001+:";
      b[5] = "(D\u001f\u0002L|\u0001}\u0003\u0018N \u001bi\u0013\u001b\u00051\u001fa\u0015\u001e_|\u0012x\u0019^N$\u0016f\u0004\u0003\u0005<\u0016|\u0007\u001fY9]M\u0006\u0015E&#d\u0011\tN 0g\u001e\u001eN1\u0007a\u001f\u001e\u000f\u0013\u0010|\u0019\u001fEi";
      b[6] = "g\u0007;\u0018`\"l\b*W\u000b x\u000b";
      b[7] = "7\fpY;\u0013<\u0003a\u0016V\u0013<\u001eu";
      b[8] = "xk\u0012vBFsd\u00039#Hxo\u0007c";
      b[9] = "u\u001d\f\u0019Xe6\u0005Dcs\u001c\u000f?uXU\"4\u0010K\u001bMj";
      b[10] = "T\ndC6b\u0017\u0012,9˓\\T\u001frI8<P\u0012oZ";
      b[11] = "E* b7)\u00062h\u0018\u001aZ7\u0010\u0014\u0018es\u000740&&kO";
      b[12] = "\u0013\u0001Eg,\u0006\u0011\u0011\u001a9JX)DKx1\u000f\u0010@Lj*t\u0013\u0010Y\u007f1M\u0017\u0017KdJ";
      b[13] = "9p|zs\">w4a\n1\u0000-`oq29)g}jI:yrhqp>~`s\n";
      b[14] = "]@tDN\u0007\u001eX<>ү9]UbN@YYX\u007f]'";
      b[15] = "?\u0011a+_Vb\u0013%i8HjJa=\u007fX\u0003\u0012l/Q_cNg>[69@`+C\u000f=Gr08\n<Sg7XW>\u0017%P";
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
               var12 = b(603534674934709L, 0L);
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
               var23 = b(603534674934709L, 0L);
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
               var23 = b(603534674934709L, 0L);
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
         if (var8 != 251 && var8 != 'n' && var8 != 'x' && var8 != 'U') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'o') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'K') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 251) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'n') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'x') {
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
         throw new RuntimeException("org/rusherhack/client/api/events/network/EventPlayerConnection$Action" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
