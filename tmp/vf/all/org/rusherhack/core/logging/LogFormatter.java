package org.rusherhack.core.logging;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.logging.Formatter;
import java.util.logging.LogRecord;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public final class LogFormatter extends Formatter {
   public static LogFormatter INSTANCE;
   private static final long a = C_D10D50.a(2302919356988488075L, 2866167984916488161L, MethodHandles.lookup().lookupClass()).a(280806090812722L);
   private static final String b;
   private static final Object[] c = new Object[19];
   private static final String[] d = new String[19];

   @Override
   public String format(LogRecord var1) {
      long var2 = a ^ 57550454909242L;
      long var10002 = 568539479474738505L;
      String var7 = this.formatMessage(var1);
      String var5 = "";
      long var10001 = 569126378580573424L;
      if (var1.getThrown() != null) {
         StringWriter var8 = new StringWriter();
         PrintWriter var4 = new PrintWriter(var8);
         long var10003 = 568493657269233489L;
         var4.println();
         var10002 = 569126378580573424L;
         Throwable var13 = var1.getThrown();
         long var10004 = 568230064709584064L;
         var13.printStackTrace(var4);
         var10002 = 568975773443108841L;
         var4.close();
         var10001 = 568176208123267810L;
         var5 = var8.toString();
      }

      var10001 = 568919453675306529L;
      String var10000 = ElementBase.$(b);
      int var15 = 1;
      Object[] var11 = new Object[2];
      var15 = (boolean)1;
      var15 = 2 & 5;
      int var10005 = 1;
      var11[var15] = var7;
      var10005 = 3 >> 1;
      var11[3 >> 1] = var5;
      return a<"H">(var10000, var11, 568019195386435528L, var2);
   }

   @Override
   public String formatMessage(LogRecord var1) {
      return super.formatMessage(var1);
   }

   static {
      long var3 = a ^ 87035446687272L;
      a();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var3 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var3 << var1 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var2 = var0.doFinal("Ñ½Vê¤÷\u009c\u0013".getBytes("ISO-8859-1"));
      String var7 = a(var2).intern();
      byte var10001 = -1;
      b = var7;
      LogFormatter var5 = new LogFormatter();
      long var6 = 1797004965578843222L;
      INSTANCE = var5;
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
      if (d[var4] != null) {
         return var4;
      } else {
         Object var5 = c[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 42;
               case 1 -> 7;
               case 2 -> 35;
               case 3 -> 25;
               case 4 -> 22;
               case 5 -> 2;
               case 6 -> 18;
               case 7 -> 33;
               case 8 -> 14;
               case 9 -> 29;
               case 10 -> 45;
               case 11 -> 12;
               case 12 -> 3;
               case 13 -> 32;
               case 14 -> 23;
               case 15 -> 0;
               case 16 -> 31;
               case 17 -> 28;
               case 18 -> 26;
               case 19 -> 46;
               case 20 -> 40;
               case 21 -> 21;
               case 22 -> 54;
               case 23 -> 11;
               case 24 -> 38;
               case 25 -> 19;
               case 26 -> 53;
               case 27 -> 59;
               case 28 -> 61;
               case 29 -> 55;
               case 30 -> 20;
               case 31 -> 24;
               case 32 -> 52;
               case 33 -> 15;
               case 34 -> 44;
               case 35 -> 5;
               case 36 -> 39;
               case 37 -> 56;
               case 38 -> 10;
               case 39 -> 30;
               case 40 -> 41;
               case 41 -> 27;
               case 42 -> 34;
               case 43 -> 8;
               case 44 -> 49;
               case 45 -> 36;
               case 46 -> 58;
               case 47 -> 16;
               case 48 -> 47;
               case 49 -> 57;
               case 50 -> 37;
               case 51 -> 51;
               case 52 -> 62;
               case 53 -> 60;
               case 54 -> 4;
               case 55 -> 13;
               case 56 -> 50;
               case 57 -> 43;
               case 58 -> 1;
               case 59 -> 9;
               case 60 -> 17;
               case 61 -> 6;
               case 62 -> 48;
               default -> 63;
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

            d[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      c[0] = "w-:\u0006'Zk78Z=N{4sK:]}q1G2Hq1:\u0006\u0019@\u007f\u00192Z8Nl+8Z";
      c[1] = "?#>\nt5!+$E6/2%!\u0005=n\u0019-/9?#:0,";
      c[2] = "`KV#=\u0018kDGl@\u0000xCN%";
      c[3] = "wCKJd\u0005r\fmY#\u0002iuOB>\to";
      c[4] = void.class;
      d[4] = "java/lang/Void";
      c[5] = "WG6\t\u000bFR\b\u0013\u001cWFSA\u0017\u001aL[XT";
      c[6] = "\b)\u001d9m\u0001}\t\u00166|N\u001c\u0007\u001d=x\u0014h";
      c[7] = "N+r\u001c`kE$cS\u001aoV%s\u001c,kA";
      c[8] = "L:`\u00024\u0004P b^.\u0010@#)O*\u0018F&s\u0002'\u0001JfrEh4O-jI(\u0005a)tI";
      c[9] = "\u0000\u0013\u000bUU?\u000b\u001c\u001a\u001a41\u0000\u0017\u001e@";
      c[10] = "\u00150X\u001a\u0017\u0005I-Vv\u0017\u001b\f$U\n<\u0011\r:U\u0019\u0014|\u0007xPJ\u0010E\n1Lv@\u001a\u0016$Z\t\u001e\u001b\u0011<<";
      c[11] = "JG\u001b%6\u0018\u0002\u0017\u001f&H_\nF\u0004$,Ap\u001d\u001e*9\u0019\n^\u001bf7'";
      c[12] = ".t\u0007]>uri\t1\u0011J\u0016Y*w\u001bAMf\u0012U<b4:\u000f[";
      c[13] = "c\u0007=a\u0004\u0004=\u0006:yb\u0015=\u001b8m\u001e{c\u0007=a\u0004\u0004=\u0006:ybG5\\%v\u0013\u001ae_,\u0004[\u001d:\u0004;{\u0005\u001c=\u001c]";
      c[14] = "BO+.\f`\u0000\u0011zmtg\u0005\u0016&+/c\u0016\u001c#\u000b\u000ev\u0014\u001a@m\u0014f\u0002\t\u007f%Db\u0001wz+\u0006nA\r9.J`\u007f";
      c[15] = "z~\n\u0018G.;a\u001a\u0003}*&_\u0016\t\u001c0.\u0004S\u0015\u001d3'{\r\u0014\u001a+A";
      c[16] = "wo|D;2??xGEf)h~TE71}t\u0007?t41z9";
      c[17] = "\u0010V MB2DQpM0!.Q}\u001dUkQ\u000f|\u001aM\r\u0017\u000e{\u0018VrI\u000f|\u00000";
      c[18] = "0qe\u00075^=8y;3\n=\u0014iA;\u0018'H4\u00037\u001e97v]f]A";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4]);
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = d[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               c[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     c[var4] = var13;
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
               var12 = b(668158684808030L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = d[var4];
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
               c[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(668158684808030L, 0L);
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
                     c[var4] = var19;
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
               var23 = b(668158684808030L, 0L);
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
         if (var8 != 211 && var8 != 'Z' && var8 != 194 && var8 != 242) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 229) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'H') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 211) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'Z') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 194) {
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
         throw new RuntimeException("org/rusherhack/core/logging/LogFormatter" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
