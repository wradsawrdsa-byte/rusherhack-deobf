package org.rusherhack.core.setting;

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
import org.rusherhack.client.impl.render.C_B3684F;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.local.LocalAccess;

public final class ListSetting$3 extends AbstractCommand {
   private static final long a = C_D10D50.a(-2096379349652955996L, 2015720531755895263L, MethodHandles.lookup().lookupClass()).a(154050180451088L);
   private static final String b;
   private static final Object[] c = new Object[13];
   private static final String[] d = new String[13];

   @CommandExecutor
   @CommandExecutor$Argument({"element"})
   public String add(T var1) {
      long var2 = a ^ 36292290404195L;
      String var6 = b;
      long var10002 = -4538003686259270077L;
      long var10003 = -4537604367680432852L;
      this.this$0.add(var1);
      long var10001 = -4537893329551457579L;
      var6 = C_B3684F.ȭ(var6);
      boolean var9 = true;
      Object[] var8 = new Object[2];
      boolean var10 = true;
      int var11 = 3 ^ 3;
      int var10005 = 1;
      long var13 = -4538003686259270077L;
      long var10006 = -4537861334285298659L;
      var8[var11] = this.this$0.getElementDisplayName(var1);
      int var12 = 3 & 5;
      var10005 = 3 & 5;
      long var15 = -4538003686259270077L;
      long var16 = -4537717467358542413L;
      var8[var12] = this.this$0.getDisplayString();
      return a<"L">(var6, var8, -4537731324017272833L, var2);
   }

   public ListSetting$3(ListSetting var1, AbstractCommand var2, String var3, String var4) {
      super(var2, var3, var4);
      this.this$0 = var1;
   }

   static {
      a();
      long var0 = a ^ 136740192938114L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("²Ù¨1L\u009b\u0016®DÈ\u0006&¥\u0004GÌx±\u0007(ïO\u0014~".getBytes("ISO-8859-1"));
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
               case 0 -> 7;
               case 1 -> 45;
               case 2 -> 62;
               case 3 -> 61;
               case 4 -> 40;
               case 5 -> 18;
               case 6 -> 2;
               case 7 -> 59;
               case 8 -> 42;
               case 9 -> 49;
               case 10 -> 51;
               case 11 -> 38;
               case 12 -> 5;
               case 13 -> 46;
               case 14 -> 12;
               case 15 -> 26;
               case 16 -> 27;
               case 17 -> 53;
               case 18 -> 1;
               case 19 -> 60;
               case 20 -> 16;
               case 21 -> 23;
               case 22 -> 52;
               case 23 -> 0;
               case 24 -> 30;
               case 25 -> 22;
               case 26 -> 19;
               case 27 -> 48;
               case 28 -> 39;
               case 29 -> 14;
               case 30 -> 9;
               case 31 -> 20;
               case 32 -> 47;
               case 33 -> 29;
               case 34 -> 56;
               case 35 -> 24;
               case 36 -> 28;
               case 37 -> 8;
               case 38 -> 17;
               case 39 -> 3;
               case 40 -> 54;
               case 41 -> 63;
               case 42 -> 55;
               case 43 -> 35;
               case 44 -> 6;
               case 45 -> 57;
               case 46 -> 41;
               case 47 -> 44;
               case 48 -> 43;
               case 49 -> 36;
               case 50 -> 37;
               case 51 -> 4;
               case 52 -> 21;
               case 53 -> 10;
               case 54 -> 58;
               case 55 -> 50;
               case 56 -> 15;
               case 57 -> 34;
               case 58 -> 33;
               case 59 -> 11;
               case 60 -> 31;
               case 61 -> 32;
               case 62 -> 13;
               default -> 25;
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
      c[0] = "\t!\u0010ItA\u0015;\u0012\u0015nU\u00058Y\u0004iF\u0003}\u0004\u0002r@\u000f=\u0010IJ]\u0015'$\u0002r@\u000f=\u0010C5";
      c[1] = "\u001dy:xx\u0005\u0001c8$b\u0011\u0011`s5e\u0002\u0017%.3~\u0004\u001be:xF\u0019\u0001\u007f\u000e3~\u0004\u001be:";
      c[2] = "pN2\u0019oDlT0EuP|W{TqXzR!\u0019t\\oP{Ex_{Y'\u0019ɰ";
      c[3] = "\r\bxt\u001a{\u0006\u0007i;gc\u0015\u0000`r";
      c[4] = ".K\u0010.;\u0010%D\u0001aZ\u001e.O\u0005;";
      c[5] = "2k5Ra\u0002GK>]pM&E5Vt\u0017R";
      c[6] = boolean.class;
      d[6] = "java/lang/Boolean";
      c[7] = "%P\u0015`X^!\u0005B\u0018@U.AU <J2\\\u0019dNZ6D";
      c[8] = "+]yi\f/~^dusɨ\u0012\u0004?4\r,yX~k\u0016M(\u0005=s\u0012&tDbhs";
      c[9] = "\u001cV{ugx\fRc\u0015tg\u001ffyx~g\u0005WQt`r\u0007BlSro\u000e+'j{3\u0005\u0016azv3c\u0011&,ek\bMgs~\n";
      c[10] = "\u001a.;Dc;Fod_\u0002>GogS~P\u001a.;Dc;Fod_\u0002kD)zGk>N(::8k\u0019kcQd*Fp\u0002";
      c[11] = "\u001a\u001fo(;\u0007\n\u001bwH(\u0018\u0019.h3?\u0011\f\u0013R4=\u0014\u0003\r\tr|L\u001b\u0003b.=\u0013\u0000b";
      c[12] = "%X\u000eS\n\u00045\\\u00163\u001f\u001a6%RL\u0016O<\u0018\u0014\\\u001bOZ\u0019\u0012C\b\u00179B\u000eM\u001dv";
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
               var12 = b(294731198441785L, 0L);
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
               var23 = b(294731198441785L, 0L);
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
               var23 = b(294731198441785L, 0L);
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
         if (var8 != 192 && var8 != 162 && var8 != 222 && var8 != 'k') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'd') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'L') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 192) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 162) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 222) {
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
         throw new RuntimeException("org/rusherhack/core/setting/ListSetting$3" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
