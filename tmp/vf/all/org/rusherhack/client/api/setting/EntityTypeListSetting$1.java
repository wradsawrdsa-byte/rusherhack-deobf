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
import net.minecraft.class_1299;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class EntityTypeListSetting$1 extends AbstractCommand {
   private static final long a = C_D10D50.a(6444599280215155361L, -661582166042485847L, MethodHandles.lookup().lookupClass()).a(253769847228785L);
   private static final String b;
   private static final Object[] c = new Object[15];
   private static final String[] d = new String[15];

   public EntityTypeListSetting$1(EntityTypeListSetting var1, AbstractCommand var2, String var3, String var4) {
      super(var2, var3, var4);
      this.this$0 = var1;
   }

   @CommandExecutor
   @CommandExecutor$Argument({"entity type"})
   public String add(class_1299<?> var1) {
      long var2 = a ^ 14933726586197L;
      long var10001 = 1881471691818242585L;
      long var10002 = 1881773721021975556L;
      this.this$0.add(var1);
      var10002 = 1881471691818242585L;
      long var10003 = 1881697500290972434L;
      String var5 = this.this$0.getElementDisplayName(var1);
      var10001 = 1881840237391267623L;
      String var7 = Timer.$(b);
      boolean var11 = true;
      Object[] var9 = new Object[2];
      boolean var12 = true;
      int var13 = 3 ^ 3;
      int var10005 = 1;
      var9[var13] = var5;
      int var14 = 5 >> 2;
      var10005 = 5 >> 2;
      long var16 = 1881471691818242585L;
      long var17 = 1881599439194748231L;
      var9[var14] = this.this$0.getDisplayString();
      return a<"Á">(var7, var9, 1881582697681941858L, var2);
   }

   static {
      a();
      long var0 = a ^ 118401400026887L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("2zìÍo\u0084Â\u009b&È\u0086µÿK\u009f¨mÄÒN-\u0090ÕÿLÝ·x\u009cQ\t!ÚúÙ\u009dõÀö\u0010".getBytes("ISO-8859-1"));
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
               case 0 -> 47;
               case 1 -> 45;
               case 2 -> 43;
               case 3 -> 51;
               case 4 -> 40;
               case 5 -> 15;
               case 6 -> 4;
               case 7 -> 55;
               case 8 -> 58;
               case 9 -> 3;
               case 10 -> 1;
               case 11 -> 10;
               case 12 -> 9;
               case 13 -> 25;
               case 14 -> 57;
               case 15 -> 44;
               case 16 -> 36;
               case 17 -> 18;
               case 18 -> 60;
               case 19 -> 30;
               case 20 -> 59;
               case 21 -> 34;
               case 22 -> 35;
               case 23 -> 32;
               case 24 -> 49;
               case 25 -> 11;
               case 26 -> 26;
               case 27 -> 38;
               case 28 -> 61;
               case 29 -> 37;
               case 30 -> 12;
               case 31 -> 24;
               case 32 -> 41;
               case 33 -> 54;
               case 34 -> 46;
               case 35 -> 16;
               case 36 -> 21;
               case 37 -> 56;
               case 38 -> 19;
               case 39 -> 8;
               case 40 -> 48;
               case 41 -> 31;
               case 42 -> 23;
               case 43 -> 17;
               case 44 -> 6;
               case 45 -> 13;
               case 46 -> 5;
               case 47 -> 62;
               case 48 -> 28;
               case 49 -> 33;
               case 50 -> 22;
               case 51 -> 52;
               case 52 -> 7;
               case 53 -> 42;
               case 54 -> 2;
               case 55 -> 0;
               case 56 -> 20;
               case 57 -> 63;
               case 58 -> 14;
               case 59 -> 29;
               case 60 -> 27;
               case 61 -> 50;
               case 62 -> 53;
               default -> 39;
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
      c[0] = "?E\u0016\u000e\u0004<#_\u0014R\u001e(3\\_C\u001a 5Y\u0005\u000e\u001799\u0019\u0002E\u0002=9Y\u0016\u000e3'$^\u0005Y\"0 R=I\u0005=\u0003R\u0005T\u001f'7\u0013@";
      c[1] = "y\u00156akze\u000f4=qnu\f\u007f,ufs\t%ax\u007f\u007fI\"*m{\u007f\t6a\\ab\u000e%6Mvf\u0002\u001d&j{E\u0002%;paq";
      c[2] = "Ic*.ugBl;a\b\u007fQk2(";
      c[3] = "D\u001f27\tv1?98\u00189P123\u001cc$";
      c[4] = "\u0019\u001b\u000b[f\u0016\u0005\u0001\t\u0007|\u0002\u0015\u0002B\u0016{\u0011\u0013G\u001f\u0010`\u0017\u001f\u0007\u000b[X\n\u0005\u001d?\u0010`\u0017\u001f\u0007\u000b";
      c[5] = "a2_U\u0010\ta2H\t\u001c\u0006{yH\u0017\u001c\u0013|\b\u001aIDY";
      c[6] = "b@)\u000ec>iO8A\u00020bD<\u001b";
      c[7] = boolean.class;
      d[7] = "java/lang/Boolean";
      c[8] = "\u0017C<\u001ei\u000b\u000bY>Bs\u001f\u001bZuSt\f\u001d\u001f.Dr\u0012\u000b\u001f\u000fYv\u001b\n";
      c[9] = "\u0010J a^\b\u0017\u001cv\\\u001a\r\u001b\tfdf\u0010KO1m_\n\u0019\u000e";
      c[10] = "\u0014\u0019\u0006\u0012o\u0016V\u0001D\u001fQ\u0011J\u0012\u001a\u001d-\u007f\u0014\u0019\u0006\u0012o\u0016V\u0001D\u001fQEN\u0010\u000e\u0012<F\u001cR\u0004th\u000eT\u000eA\u001d*\u0016\u0016\u0003\u007f";
      c[11] = "N\u0017\u00021\u007f,D\u001f\u0010;@$\u0019\u001a\"4;3\u0010\u000f\u001f\u000e<1\u0015\u0000\u0001Uy:\r\u0000P<;\"O\rn";
      c[12] = "\u000bm\tp1c\u0011?H\u000bo7\n\u0011Pfe7\u0010 xj{\"\u00125EMi?\u001b\\\u000fm}'\tcN6d<veErfd\u001f']0kZ";
      c[13] = "eb|)\u0016`ojn#)n3\u007f\u0010q@b +rqV96\u0013-&M;!|p.L9_";
      c[14] = "tUn\u0017|sz\u00149\u0003\u0002-JV.\u0010d?#\u00146Ri\u0001s\u001e&\u000f<h1\u0006d\u0002\u0002";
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
               var12 = b(436244626534114L, 0L);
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
               var23 = b(436244626534114L, 0L);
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
               var23 = b(436244626534114L, 0L);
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
         if (var8 != 'M' && var8 != 'J' && var8 != 'N' && var8 != 225) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 219) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 193) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'M') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'J') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'N') {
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
         throw new RuntimeException("org/rusherhack/client/api/setting/EntityTypeListSetting$1" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
