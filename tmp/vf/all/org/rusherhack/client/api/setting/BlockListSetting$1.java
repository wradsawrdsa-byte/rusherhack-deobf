package org.rusherhack.client.api.setting;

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
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.local.LocalAccess;

public final class BlockListSetting$1 extends AbstractCommand {
   private static final long a = C_D10D50.a(4005319723676049143L, -6873827019182865955L, MethodHandles.lookup().lookupClass()).a(218220022095768L);
   private static final String b;
   private static final Object[] c = new Object[18];
   private static final String[] d = new String[18];

   public BlockListSetting$1(BlockListSetting var1, AbstractCommand var2, String var3, String var4) {
      super(var2, var3, var4);
      this.this$0 = var1;
   }

   @CommandExecutor
   @CommandExecutor$Argument({"block"})
   public String addBlock(BlockReference var1) {
      long var2 = a ^ 930054692157L;
      long var10001 = -2535309907353650648L;
      String var5 = var1.description();
      String var10000 = b;
      long var10002 = -2535525962217709761L;
      long var10003 = -2533499729366754611L;
      a<"w">(this.this$0, var1.blocks(), -2535428744827581796L, var2);
      var10001 = -2535064639944728246L;
      var10000 = BindManagerBase.$(var10000);
      boolean var9 = true;
      Object[] var8 = new Object[2];
      boolean var10 = true;
      int var11 = 5 >> 3;
      int var10005 = 1;
      var8[var11] = var5;
      int var12 = 5 >> 2;
      var10005 = 5 >> 2;
      long var14 = -2535525962217709761L;
      long var15 = -2533464772443588008L;
      var8[var12] = this.this$0.getDisplayString();
      return a<"n">(var10000, var8, -2535325328242495192L, var2);
   }

   static {
      a();
      long var0 = a ^ 112519934467928L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("X1ùì¯ý\u0013¼nÓ\u0082Ü\u0016\r\u0014É\u0094¿äñhå¾mð^PÊ2\u000fÁ\u0095".getBytes("ISO-8859-1"));
      String var5 = b(var4).intern();
      byte var10001 = -1;
      b = var5;
   }

   private static String b(byte[] var0) {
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
               case 0 -> 32;
               case 1 -> 40;
               case 2 -> 38;
               case 3 -> 11;
               case 4 -> 20;
               case 5 -> 34;
               case 6 -> 19;
               case 7 -> 55;
               case 8 -> 51;
               case 9 -> 33;
               case 10 -> 5;
               case 11 -> 37;
               case 12 -> 12;
               case 13 -> 49;
               case 14 -> 17;
               case 15 -> 62;
               case 16 -> 47;
               case 17 -> 42;
               case 18 -> 23;
               case 19 -> 45;
               case 20 -> 57;
               case 21 -> 46;
               case 22 -> 44;
               case 23 -> 28;
               case 24 -> 25;
               case 25 -> 15;
               case 26 -> 1;
               case 27 -> 41;
               case 28 -> 29;
               case 29 -> 31;
               case 30 -> 60;
               case 31 -> 35;
               case 32 -> 36;
               case 33 -> 43;
               case 34 -> 18;
               case 35 -> 6;
               case 36 -> 56;
               case 37 -> 8;
               case 38 -> 16;
               case 39 -> 2;
               case 40 -> 26;
               case 41 -> 53;
               case 42 -> 3;
               case 43 -> 9;
               case 44 -> 48;
               case 45 -> 14;
               case 46 -> 39;
               case 47 -> 61;
               case 48 -> 30;
               case 49 -> 58;
               case 50 -> 0;
               case 51 -> 10;
               case 52 -> 22;
               case 53 -> 21;
               case 54 -> 24;
               case 55 -> 27;
               case 56 -> 4;
               case 57 -> 59;
               case 58 -> 54;
               case 59 -> 7;
               case 60 -> 63;
               case 61 -> 50;
               case 62 -> 52;
               default -> 13;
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
      c[0] = "\u0007n\f\u0001Ek\u001bt\u000e]_\u007f\u000bwELXl\r2\u0018JCj\u0001r\f\u0001{w\u001bh8JCj\u0001r\f";
      c[1] = "\u0007/P\u000e+\u0011r\u000f[\u0001:^\u0013\u0001P\n>\u0004g";
      c[2] = boolean.class;
      d[2] = "java/lang/Boolean";
      c[3] = "<m\u0019UKF w\u001b\tQR0tP\u0018UZ6q\nUXC:1\r\u001eMG:q\u0019U{_<|\u00157P@'L\u001b\u000fMZ=xZJ";
      c[4] = "|vJ\u0017\rc`lHK\u0017wpo\u0003Z\u0013\u007fvjY\u0017\u001efz*^\\\u000bbzjJ\u0017=z|gFu\u0016egWHM\u000b\u007f}c";
      c[5] = "*6=,\u001di6,?p\u0007}&/ta\u0000n j8k\u0001xk\u00063l\u000bQ$*;e\nn\u0007%)g";
      c[6] = "c\u000byOq\u0014h\u0004h\u0000\f\f{\u0003aI";
      c[7] = ">qo d\u0002\"km|~\u00162h&mz\u001e4m| w\u00078-nkw\u0003$qm u\u0018<ni`rY0qo T\u001b>`c\\s\u00114qm`u\u0012";
      c[8] = "\u0005$zWn!p\u0004qX\u007fn\u0011\nzS{4e";
      c[9] = "5o~mMK\u0003J~mZ\u0017\u000fEd&Z\t\u000fPcW\u000bWZ\u001b+";
      c[10] = "\u001a\u00007\u0013c\u001d\u0011\u000f&\\\u0002\u0013\u001a\u0004\"\u0006";
      c[11] = "v~\u00034\u0001ru~Y2\u007f1M \tk\u0016w)\"\u001fq\u0018\u001dqp\u0002e\u0015ysf\u0018k\u007f";
      c[12] = "(4\u00011\u0011~a>X\t\u0014|\u007f\u0014\u0000m}-ic\u00034\u001ch\u007f2X\tDncm^fBz(\"d";
      c[13] = "\u0007.\u001a\u00167,F!@\u0017U6]&\n_mJ\u0006*H\u001c.4\u0003;L\u0001";
      c[14] = "~m\u0003(\u00180{2P!!3.+X5@'?1T)!c/7Z%Ea9-TO";
      c[15] = "YB\u0014U~P[T\u000e[\u0014Z\u0002T\u0016Uh4YB\u0014U~P[T\u000e[\u0014\t\u001f\u0010\u0014\u0001uL\tAO<(X\u0002G\u0019X*N\u0018Is";
      c[16] = ":|IwO\u000fsv\u0010OL\f}YM4[\u0005hdw3Y\u0000gz,sO\u0006h\u007fHqY\u001cf\u0015";
      c[17] = "4eG*\\\u00181:\u0014#e\u001dm?\u001c.\u001ew7<Mu]Mf4\u001d<e";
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
               var12 = b(771212645745966L, 0L);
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
               var23 = b(771212645745966L, 0L);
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
               var23 = b(771212645745966L, 0L);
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
         if (var8 != 193 && var8 != 'g' && var8 != 233 && var8 != 235) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'w') {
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
            if (var8 == 193) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'g') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 233) {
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
         throw new RuntimeException("org/rusherhack/client/api/setting/BlockListSetting$1" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
