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
import org.rusherhack.client.api.feature.command.arg.ItemReference;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.local.LocalAccess;

public final class ItemListSetting$1 extends AbstractCommand {
   private static final long a = C_D10D50.a(1734717449170023462L, -3238280924202793781L, MethodHandles.lookup().lookupClass()).a(48572453252572L);
   private static final String b;
   private static final Object[] c = new Object[18];
   private static final String[] d = new String[18];

   public ItemListSetting$1(ItemListSetting var1, AbstractCommand var2, String var3, String var4) {
      super(var2, var3, var4);
      this.this$0 = var1;
   }

   @CommandExecutor
   @CommandExecutor$Argument({"item"})
   public String add(ItemReference var1) {
      long var2 = a ^ 120009247233871L;
      long var10001 = -7783978876353293156L;
      String var5 = var1.description();
      String var10000 = b;
      long var10002 = -7784062984000706766L;
      long var10003 = -7784274309667487089L;
      a<"ø">(this.this$0, var1.items(), -7784122850557210128L, var2);
      var10001 = -7782741695347667274L;
      var10000 = WindowViewHandlerBase.$(var10000);
      boolean var9 = true;
      Object[] var8 = new Object[2];
      boolean var10 = true;
      int var11 = 2 & 5;
      int var10005 = 1;
      var8[var11] = var5;
      int var12 = 4 ^ 5;
      var10005 = 4 ^ 5;
      long var14 = -7784062984000706766L;
      long var15 = -7782684430302087168L;
      var8[var12] = this.this$0.getDisplayString();
      return a<"ä">(var10000, var8, -7784018260956444581L, var2);
   }

   static {
      a();
      long var0 = a ^ 91199874821402L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("º#¨¶`\u008bÝgt\u0094N¸¹hbÎÛ©};\bªZF&ÇuQl3\u00117".getBytes("ISO-8859-1"));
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
               case 0 -> 60;
               case 1 -> 59;
               case 2 -> 53;
               case 3 -> 35;
               case 4 -> 4;
               case 5 -> 45;
               case 6 -> 15;
               case 7 -> 52;
               case 8 -> 46;
               case 9 -> 31;
               case 10 -> 10;
               case 11 -> 44;
               case 12 -> 55;
               case 13 -> 41;
               case 14 -> 17;
               case 15 -> 14;
               case 16 -> 27;
               case 17 -> 48;
               case 18 -> 12;
               case 19 -> 1;
               case 20 -> 40;
               case 21 -> 19;
               case 22 -> 3;
               case 23 -> 43;
               case 24 -> 0;
               case 25 -> 50;
               case 26 -> 63;
               case 27 -> 9;
               case 28 -> 28;
               case 29 -> 33;
               case 30 -> 42;
               case 31 -> 8;
               case 32 -> 16;
               case 33 -> 7;
               case 34 -> 18;
               case 35 -> 29;
               case 36 -> 13;
               case 37 -> 25;
               case 38 -> 49;
               case 39 -> 62;
               case 40 -> 61;
               case 41 -> 32;
               case 42 -> 2;
               case 43 -> 20;
               case 44 -> 56;
               case 45 -> 21;
               case 46 -> 57;
               case 47 -> 39;
               case 48 -> 54;
               case 49 -> 11;
               case 50 -> 58;
               case 51 -> 26;
               case 52 -> 24;
               case 53 -> 51;
               case 54 -> 34;
               case 55 -> 22;
               case 56 -> 36;
               case 57 -> 37;
               case 58 -> 30;
               case 59 -> 5;
               case 60 -> 47;
               case 61 -> 38;
               case 62 -> 6;
               default -> 23;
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
      c[0] = "3z*^pw/`(\u0002jc?cc\u0013mp9&>\u0015vv5f*^Nk/|\u001e\u0015vv5f*";
      c[1] = "'t\u0015\t0ZRT\u001e\u0006!\u00153Z\u0015\r%OG";
      c[2] = boolean.class;
      d[2] = "java/lang/Boolean";
      c[3] = ",V\u0005)\u001310L\u0007u\t% OLd\r-&J\u0016)\u00004*\n\u0017nO3*J\u0006h\u0016j\u0014M\fc\u000e3\u0015M\u0007p)%-@\u000eb\u0013\u0006\"W\u0007";
      c[4] = "(&I\u0013(x#)X\\U`0.Q\u0015";
      c[5] = "(fm&(\\4|oz2H$\u007f$k6@\"z~&;Y.:lm;]2fo&9F*ykf>\u0007&fm&\u0013]\"yXm<L5qdk?";
      c[6] = "s[4\u00111~E~4\u0011&\"Iq.Z&<Id)+tg\u0011%a";
      c[7] = "2R\u0019[u$.H\u001b\u0007o0>KP\u0016k88N\n[f!4\u000e\r\u0010s%4N\u0019[N%8M2\u001ct%\u000eE\n\u0001n?:\u0004O";
      c[8] = "74HT};+.J\bg/;-\u0001\u0019c'=([Tn>1h\\\u001f{:1(HTF:=+c\u0013|:\u000b#[\u000ef ?";
      c[9] = "{H.p1!\u000eh%\u007f nof.t$4\u001b";
      c[10] = "K&D-=B@)Ub\\LK\"Q8";
      c[11] = "i}5RC39u<\u0002{/.r)D{r?.wO\u001e23m0?";
      c[12] = "l\u0004Bx@\"?\u0014\u001a):e0\u0014\u0001:\u0002\u0019m\f\u0005kC\u007fl\u0007Fw";
      c[13] = "Q\u0000\u000eoIuR\u000fR\u000b\u001df]xSot4_UF`\te\u000eQT\u000bMjT\u000e\u000bd\u00176QR7";
      c[14] = "\\}|>N#\fuunv2\ndn)\u0017&\u001b~b5vd\u0017xz1\u001bb\u001fzkS";
      c[15] = "}Hn\u0005Kn{@l\u0014)m Bl\u0013U\u0003}Hn\u0005Kn{@l\u0014)=)\\x\u0011TlxXjz\u0013s Gk\u0017\u0015{\"V\t";
      c[16] = "_D\u0004p}\u001c\\KX\u0014/\u000eC9\\o8\u0007V\u0004fh:\u0002Y\u001a=.0\u0004@\u0017P(8\u0006Qu";
      c[17] = " ,K\u00079w};U\u0012\u0000>\u001ayX\n\u007fpw\u007fP\bn\u0012 3O\u0012b\u007f&;M\u0003\u0000";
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
               var12 = b(762742318847043L, 0L);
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
               var23 = b(762742318847043L, 0L);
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
               var23 = b(762742318847043L, 0L);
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
         if (var8 != 'f' && var8 != 'p' && var8 != 211 && var8 != 236) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 248) {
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
            if (var8 == 'f') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'p') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 211) {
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
         throw new RuntimeException("org/rusherhack/client/api/setting/ItemListSetting$1" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
