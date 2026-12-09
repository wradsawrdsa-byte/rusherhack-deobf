package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.rusherhack.client.api.ui.window.content.ListItemContent;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.local.LocalAccess;

public final class C_E592AA extends ListItemContent {
   private final T ϯ;
   private static final long c = C_D10D50.a(-5877480868415746473L, 2205993424125699804L, MethodHandles.lookup().lookupClass()).a(267064446749992L);
   private static final Object[] d = new Object[16];
   private static final String[] e = new String[16];

   @Override
   public String getAsString(ListView$Column var1) {
      long var2 = c ^ 77795827740013L;
      long var10001 = -7766204157743855291L;
      var10001 = -7766170178759848096L;
      var10001 = -7766404436202183093L;
      ListSetting var10000 = (ListSetting)this.ɦ.ǩ.Ց();
      long var10002 = -7766091699869615749L;
      var10002 = -7766312404827921508L;
      return var10000.getElementDisplayName(this.ϯ);
   }

   public C_E592AA(T var1, ListView<C_E592AA> var2, ListView var3) {
      super(this.ɦ = var1, var3);
      this.ϯ = (T)var2;
   }

   @Override
   public void onDoubleClick() {
      long var1 = c ^ 32757308406145L;
      long var10001 = -4551804980615291479L;
      var10001 = -4551628128503473268L;
      var10001 = -4551895282208410969L;
      ListSetting var10000 = (ListSetting)this.ɦ.ǩ.Ց();
      long var10002 = -4551705780096651881L;
      var10002 = -4551467779323680145L;
      var10000.add(this.ϯ);
      var10002 = -4551804980615291479L;
      int var7 = 3 & 5;
      int var10004 = 3 & 5;
      long var10003 = -4551584784545590585L;
      this.ɦ.Ԕ = (boolean)var7;
   }

   static {
      c();
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (e[var4] != null) {
         return var4;
      } else {
         Object var5 = d[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 56;
               case 1 -> 45;
               case 2 -> 40;
               case 3 -> 52;
               case 4 -> 17;
               case 5 -> 21;
               case 6 -> 24;
               case 7 -> 62;
               case 8 -> 31;
               case 9 -> 13;
               case 10 -> 3;
               case 11 -> 27;
               case 12 -> 33;
               case 13 -> 48;
               case 14 -> 43;
               case 15 -> 61;
               case 16 -> 2;
               case 17 -> 29;
               case 18 -> 38;
               case 19 -> 34;
               case 20 -> 35;
               case 21 -> 20;
               case 22 -> 42;
               case 23 -> 51;
               case 24 -> 37;
               case 25 -> 28;
               case 26 -> 59;
               case 27 -> 39;
               case 28 -> 9;
               case 29 -> 10;
               case 30 -> 49;
               case 31 -> 26;
               case 32 -> 12;
               case 33 -> 63;
               case 34 -> 23;
               case 35 -> 16;
               case 36 -> 44;
               case 37 -> 36;
               case 38 -> 11;
               case 39 -> 22;
               case 40 -> 1;
               case 41 -> 19;
               case 42 -> 14;
               case 43 -> 8;
               case 44 -> 41;
               case 45 -> 50;
               case 46 -> 15;
               case 47 -> 6;
               case 48 -> 18;
               case 49 -> 5;
               case 50 -> 54;
               case 51 -> 58;
               case 52 -> 46;
               case 53 -> 7;
               case 54 -> 25;
               case 55 -> 4;
               case 56 -> 0;
               case 57 -> 55;
               case 58 -> 53;
               case 59 -> 57;
               case 60 -> 32;
               case 61 -> 30;
               case 62 -> 60;
               default -> 47;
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

            e[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      d[0] = "\u001fJ\u0019\u0004Zp\u0003P\u001bX@d\u0013SPIDl\u0015V\n\u0004Ah\u0000TPҼ";
      d[1] = "\n\u0001\b(\u00185\u0016\u001b\nt\u0002!\u0006\u0018Ae\u0006)\u0000\u001d\u001b(\u0003-\u0015\u001fAȥ";
      d[2] = "\u000f\u007f\n_^\u007f\u0013e\b\u0003Dk\u0003fC\u0012Cx\u0005#\u001e\u0014X~\tc\n_`c\u0013y>\u0014X~\tc\n";
      d[3] = "$2)\u0014gJ/=8[\u0006D$6<\u0001";
      d[4] = "f:|L\u000fkm5m\u0003rs~2dJ";
      d[5] = "\u0012R}5Mh\u000eH\u007fiW|\u001eK4xSt\u0018Nn5Vp\rL4Ԛ";
      d[6] = "cD#jxa\u007f^!6buo]j'efi\u00187!~`eX#jYqxB-*m";
      d[7] = "hg+K6\u000et})\u0017,\u001ad~b\u0006(\u0012b{8K-\u0016wybЊ";
      d[8] = boolean.class;
      e[8] = "java/lang/Boolean";
      d[9] = "_H\\kT\u000e\u0004Q^xjԾd\rF\"\u0014\f\u0003Z\u0002z\u0012g";
      d[10] = "o_q\u0011 )a^<rɰS7\u00153\u0011\u007f=w\u00160N";
      d[11] = "w\u001e6\u0003+\u007f7\u0011 HYo#\u001d\u0012\u00164e#\u0007#>8{6\u00056\u0003\u001fi+\f_Hdr?Yd\u0010+rvadC4y5\u000fbIeqN";
      d[12] = "_`s\u0005+vQa>fϲ\f\u0004-1\u0017-7\\b1^";
      d[13] = "ttguE64wd*$ƹMs|f@h-/ov_";
      d[14] = "\u00047SmuoD4P2\u0014ԝ=3\u001ekx8_1@py";
      d[15] = "Vi\u000fMFW\u0016f\u0019\u00064A\u0003zf\u0006\tZ\u001e.]^FZW\u0016X\u0003QDVtZ]JEo";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = d[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(e[var4]);
            d[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = f(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = e[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               d[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
                  if (var13 != null) {
                     d[var4] = var13;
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
               var12 = j(220042225188828L, 0L);
            }
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = f(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = e[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = e(var23, var10, var15, var13, var14);
            if (var26 != null) {
               d[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j(220042225188828L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = f(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     d[var4] = var19;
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
               var23 = j(220042225188828L, 0L);
            }
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 197 && var8 != 217 && var8 != 'P' && var8 != 'H') {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'w') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 218) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 197) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 217) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'P') {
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_E592AA" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
